import express from "express";
import dotenv from "dotenv";
import cors from "cors";
import helmet from "helmet";
import morgan from "morgan";
import { logRequests } from "./middleware/logger.js";
import healthRoute from "./routes/health.js";
import authRoute from "./routes/auth.js";
import aiRoute from "./routes/ai.js";
import { verifyToken } from "./middleware/auth.js";

dotenv.config();
const app = express();

app.use(express.json());
app.use(cors({ origin: true, credentials: true }));
app.use(helmet());
app.use(morgan("dev"));
app.use(logRequests);
// Routes
app.use("/api/health", healthRoute);
app.use("/api", authRoute);
app.use("/api", aiRoute);

app.get("/api/test-protected", verifyToken, (req, res) => {
  res.json({ message: `Authorized as ${req.user.email}` });
});

const PORT = process.env.PORT || 8080;
app.listen(PORT, () => console.log(`🚀 Node Gateway running on port ${PORT}`));
