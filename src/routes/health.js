import express from "express";
import axios from "axios";
import dotenv from "dotenv";
dotenv.config();

const router = express.Router();

/**
 * Health Check Route
 * -------------------
 * This route confirms that the Node Gateway is running.
 * Later, we’ll enhance it to also check connectivity with
 * the Spring Boot and FastAPI microservices.
 */
router.get("/", async (req, res) => {
  try {
    // Optional: Ping dependent services
    const services = {
      nodeGateway: "✅ Running",
      springBoot: "🔄 Unchecked",
      fastAPI: "🔄 Unchecked",
    };

    // Optional health ping checks
    try {
      const sb = await axios.get(`${process.env.SPRINGBOOT_URL}/health`);
      if (sb.status === 200) services.springBoot = "✅ Healthy";
    } catch (e) {
      services.springBoot = "❌ Unreachable";
    }

    try {
      const ai = await axios.get(`${process.env.FASTAPI_URL}/health`);
      if (ai.status === 200) services.fastAPI = "✅ Healthy";
    } catch (e) {
      services.fastAPI = "❌ Unreachable";
    }

    res.json({
      success: true,
      message: "Node Gateway health check successful",
      services,
      timestamp: new Date().toISOString(),
    });
  } catch (err) {
    res.status(500).json({
      success: false,
      message: "Health check failed",
      error: err.message,
    });
  }
});

export default router;
