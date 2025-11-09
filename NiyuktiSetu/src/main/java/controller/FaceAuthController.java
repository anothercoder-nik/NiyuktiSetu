package niyuktisetu.com.controller;

import niyuktisetu.com.dto.FaceVerificationRequest;
import niyuktisetu.com.dto.FaceVerificationResponse;
import niyuktisetu.com.service.FaceAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/face-auth")
public class FaceAuthController {

    @Autowired
    private FaceAuthService faceAuthService;

    @PostMapping("/verify")
    public ResponseEntity<FaceVerificationResponse> verifyFace(@RequestBody FaceVerificationRequest request){
        return ResponseEntity.ok(faceAuthService.verifyFace(request));
    }
}
