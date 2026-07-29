const express = require("express");
const path = require("path");
const axios = require("axios");

const app = express();
const PORT = 3002; 

// ===============================
// CORS Configuration
// ===============================
app.use((req, res, next) => {
    res.header("Access-Control-Allow-Origin", "*");
    res.header(
        "Access-Control-Allow-Headers",
        "Origin, X-Requested-With, Content-Type, Accept, x-api-key"
    );
    res.header(
        "Access-Control-Allow-Methods",
        "GET, POST, OPTIONS"
    );

    if (req.method === "OPTIONS") {
        return res.sendStatus(200);
    }
    next();
});

// Middleware
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

// Serve HTML, CSS, JS files
app.use(express.static(path.join(__dirname)));

const springBootHost = process.env.SPRING_BOOT_HOST || "currency-backend";
const springBootPort = process.env.BACKEND_PORT || 8081;
// ===============================
// Home Route 
// ===============================
app.get("/", (req, res) => {
    res.sendFile(path.join(__dirname, "index.html"));
});

// ===============================
// Currency Convert API
// ===============================
app.post("/api/currency/convert", async (req, res) => {
    const amount = req.body.amount;
    const type = req.body.type;

    // Validate Input
    if (amount === undefined || amount === null || !type) {
        return res.status(400).json({
            error: "Missing amount or currency type"
        });
    }

    try {
        
        const springBootUrl = `http://${springBootHost}:8081/api/currency/convert?amount=${encodeURIComponent(amount)}&type=${encodeURIComponent(type)}`;
        
        console.log("Calling Spring Boot (Currency):", springBootUrl);

        const response = await axios.post(springBootUrl, {}, {
            headers: {
                "x-api-key": "12345" 
            }
        });

        const data = response.data;

        res.status(200).json({
            success: true,
            result: data
        });

    } catch (error) {
        console.error(" Spring Boot Error:", error.message);

        if (error.response) {
            return res.status(error.response.status).json({
                error: "Spring Boot API Error",
                message: error.response.data
            });
        }

        res.status(500).json({
            error: "Server Error",
            message: error.message
        });
    }
});

// ===============================
// Start Node Server
// ===============================
app.listen(PORT, '0.0.0.0', () => {
    console.log(`🚀 Currency Client Node Server running inside Docker on Port ${PORT}`);
});
// ===============================
// Currency History API
// ===============================
app.get("/api/currency/history", async (req,res)=>{

    try{

        const response = await axios.get(
            `http://${springBootHost}:8081/api/currency/history`
        );

        res.json(response.data);

    }catch(error){

        res.status(500).json({
            error:"Cannot load history"
        });

    }

});