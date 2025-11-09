package niyuktisetu.com.controller;

import niyuktisetu.com.dto.*;
import niyuktisetu.com.service.OtpAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/otp-auth")
public class OtpAuthController {

    @Autowired
    private OtpAuthService otpAuthService;

    @PostMapping("/send")
    public ResponseEntity<OtpResponse> sendOtp(@RequestBody OtpRequest request){
        return ResponseEntity.ok(otpAuthService.sendOtp(request));
    }

    @PostMapping("/verify")
    public ResponseEntity<LoginResponse> verifyOtp(@RequestBody LoginRequest request){
        return ResponseEntity.ok(otpAuthService.verifyOtp(request));
    }
}
