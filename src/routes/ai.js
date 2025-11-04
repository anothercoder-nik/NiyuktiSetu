import express from "express";
import axios from "axios";
import dotenv from "dotenv";
dotenv.config();

const router = express.Router();

/**
 * FastAPI Proxy Route
 * --------------------
 * Forwards all /ai/* requests to the FastAPI microservice.
 * Keeps JWT header intact for secure session forwarding.
 * Works in Express v4/v5 using :path* pattern.
 */
router.all(/^\/ai\//, async (req, res) => {
  try {
    // Construct the target FastAPI endpoint
    const targetURL = `${process.env.FASTAPI_URL}${req.originalUrl}`;
    const token = req.headers["authorization"];

    // Forward the incoming request to FastAPI
    const response = await axios({
      method: req.method,
      url: targetURL,
      data: req.body,
      headers: { Authorization: token },
    });

    // Return FastAPI’s response back to the frontend
    res.status(response.status).json(response.data);
  } catch (err) {
    console.error("[FastAPI Proxy Error]", err.message);
    res.status(500).json({
      success: false,
      message: "FastAPI service unavailable",
      error: err.message,
    });
  }
});

export default router;
