package niyuktisetu.com.service;

import niyuktisetu.com.dto.LoginRequest;
import niyuktisetu.com.dto.LoginResponse;
import niyuktisetu.com.dto.OtpRequest;
import niyuktisetu.com.dto.OtpResponse;

public interface OtpAuthService {
    OtpResponse sendOtp(OtpRequest request);
    LoginResponse verifyOtp(LoginRequest request);
}
