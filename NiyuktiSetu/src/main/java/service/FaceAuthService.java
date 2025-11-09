package niyuktisetu.com.service;

import niyuktisetu.com.dto.FaceVerificationRequest;
import niyuktisetu.com.dto.FaceVerificationResponse;

public interface FaceAuthService {
    FaceVerificationResponse verifyFace(FaceVerificationRequest request);
}
