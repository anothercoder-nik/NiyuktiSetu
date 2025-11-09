package niyuktisetu.com.service;

import niyuktisetu.com.dto.*;
import niyuktisetu.com.entity.User;
import niyuktisetu.com.repository.UserRepository;
import niyuktisetu.com.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class OtpAuthServiceImpl implements OtpAuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public OtpResponse sendOtp(OtpRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElse(new User());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        // generate OTP
        String otp = String.valueOf(new Random().nextInt(999999));
        user.setOtp(otp);
        user.setVerified(false);

        userRepository.save(user);

        // TODO: send OTP via email

        OtpResponse response = new OtpResponse();
        response.setMessage("OTP sent successfully");
        return response;
    }

    @Override
    public LoginResponse verifyOtp(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if(userOpt.isEmpty()) throw new RuntimeException("User not found");

        User user = userOpt.get();
        if(!user.getOtp().equals(request.getOtp())) throw new RuntimeException("Invalid OTP");

        user.setVerified(true);
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }
}
