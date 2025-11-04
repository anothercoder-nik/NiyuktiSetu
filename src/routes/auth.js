import express from "express";
import axios from "axios";
import dotenv from "dotenv";
dotenv.config();

const router = express.Router();

// Forward /auth/* and /candidate/* to Spring Boot
router.all(/^\/(auth|candidate)\//, async (req, res) => {
  try {
    const targetURL = `${process.env.SPRINGBOOT_URL}${req.originalUrl}`;
    const token = req.headers["authorization"];

    const response = await axios({
      method: req.method,
      url: targetURL,
      data: req.body,
      headers: { Authorization: token },
    });

    res.status(response.status).json(response.data);
  } catch (err) {
    console.error("[Spring Boot Proxy Error]", err.message);
    res.status(500).json({
      success: false,
      message: "Spring Boot service unavailable",
      error: err.message,
    });
  }
});

export default router;
