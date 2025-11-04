export const handleResponse = (res, data, status = 200, message = "OK") => {
  res.status(status).json({
    success: status >= 200 && status < 300,
    data,
    message,
    statusCode: status,
  });
};
