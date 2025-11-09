package niyuktisetu.com.NiyuktiSetu.model;

public class FaceVerificationRequest {
    private String userId;       // Or email
    private String faceImage;    // Base64 encoded string

    // Default constructor
    public FaceVerificationRequest() {}

    // Getters and Setters
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getFaceImage() {
        return faceImage;
    }
    public void setFaceImage(String faceImage) {
        this.faceImage = faceImage;
    }
}
