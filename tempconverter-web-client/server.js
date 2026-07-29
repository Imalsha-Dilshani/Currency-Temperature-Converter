const express = require("express");
const path = require("path");
const axios = require("axios");
const mongoose = require("mongoose");

const app = express();
const PORT = 3001;


// ===============================
// Environment Variables
// ===============================
const springBootHost = process.env.SPRING_BOOT_HOST || "temperature-backend";
const springBootPort = 8082;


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


// ===============================
// Middleware
// ===============================
app.use(express.json());
app.use(express.urlencoded({ extended: true }));


// ===============================
// Serve Frontend
// ===============================
app.use(express.static(path.join(__dirname)));


// ===============================
// MongoDB Connection
// ===============================
mongoose.connect("mongodb://mongodb:27017/tempconverter")

.then(() => {

    console.log(" Connected to MongoDB successfully!");

})

.catch((err) => {

    console.error(
        " MongoDB Connection Error:",
        err.message
    );

});


// ===============================
// MongoDB Schema
// ===============================
const tempLogSchema = new mongoose.Schema({

    inputTemperature: {
        type: Number,
        required: true
    },


    inputUnit: {
        type: String,
        required: true
    },


    outputTemperature: {
        type: Number,
        required: true
    },


    outputUnit: {
        type: String,
        required: true
    },


    timestamp: {

        type: Date,
        default: Date.now

    }

});



const TempLog = mongoose.model(
    "TemperatureLog",
    tempLogSchema,
    "temperatureLog"
);



// ===============================
// Home Route
// ===============================
app.get("/", (req, res) => {

    res.sendFile(
        path.join(__dirname, "index.html")
    );

});



// ===============================
// Temperature Convert API
// ===============================
app.post("/api/convert", async (req, res) => {


    const value = req.body.value;
    const unit = req.body.unit;



    // API Key Validation

    const apiKey = req.headers["x-api-key"];


    if (!apiKey || apiKey !== "12345") {


        return res.status(401).json({

            error: "Unauthorized: Invalid API Key"

        });

    }



    // Input Validation

    if (
        value === undefined ||
        value === null ||
        !unit
    ) {


        return res.status(400).json({

            error: "Missing temperature value or unit"

        });

    }



    try {


        // ===============================
        // Spring Boot API Call
        // ===============================


        const springBootUrl =
        `http://${springBootHost}:${springBootPort}/api/temperatures/convert?value=${encodeURIComponent(value)}&unit=${encodeURIComponent(unit)}`;



        console.log(
            "Calling Spring Boot:",
            springBootUrl
        );



        const response = await axios.post(
    springBootUrl,
    {},
    {
        headers: {
            "x-api-key": apiKey
        }
    }
);



        const data = response.data;



        // ===============================
        // Save MongoDB
        // ===============================

        try {


            const newLog = new TempLog(data);

            await newLog.save();


            console.log(
                "Temperature log saved!"
            );


        }

        catch(dbError) {


            console.error(
                " MongoDB Save Error:",
                dbError.message
            );


        }



        // Response

        res.status(200).json({

            success: true,

            result: data

        });



    }


    catch(error) {


        console.error(
            "Spring Boot Error:",
            error.message
        );



        if(error.response){


            return res.status(
                error.response.status
            )
            .json({

                error: "Spring Boot API Error",

                message: error.response.data

            });


        }



        res.status(500).json({

            error: "Server Error",

            message: error.message

        });
        
async function loadHistory(){

    const history = document.getElementById("historyArea");

    try{

        const response = await fetch("/api/currency/history");

        const data = await response.json();

        let text = "Conversion History\n\n";

        data.forEach(item => {

            text += `${item.inputAmount} ${item.inputUnit} ➡️ ${item.outputAmount} ${item.outputUnit}\n`;
            text += `Date: ${item.timestamp}\n\n`;

        });

        history.innerText = text;

    }
    catch(error){

        history.innerText = "Error loading history";

    }

}


    }


});
// ===============================
// Temperature History API
// ===============================
app.get("/api/history", async (req, res) => {

    try {

        const response = await axios.get(
            `http://${springBootHost}:${springBootPort}/api/temperatures/history`
        );

        res.json(response.data);

    } catch (error) {

        console.error(error.message);

        res.status(500).json({
            error: "Cannot load history"
        });

    }

});

// ===============================
// Start Server
// ===============================

app.listen(PORT, () => {


    console.log(
        `🚀 Node Server running on port ${PORT}`
    );


});
