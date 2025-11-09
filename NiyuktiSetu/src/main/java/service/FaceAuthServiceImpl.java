package niyuktisetu.com.service;

import niyuktisetu.com.dto.FaceVerificationRequest;
import niyuktisetu.com.dto.FaceVerificationResponse;
import niyuktisetu.com.entity.User;
import niyuktisetu.com.repository.UserRepository;
import niyuktisetu.com.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FaceAuthServiceImpl implements FaceAuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public FaceVerificationResponse verifyFace(FaceVerificationRequest request) {
        Optional<User> userOpt = userRepository.findByRfidAndRollNumber(request.getRfid(), request.getRollNumber());
        if(userOpt.isEmpty()) throw new RuntimeException("User not found");

        User user = userOpt.get();

        // TODO: integrate AI face verification using liveImage
        boolean faceVerified = true; // assume true for demo
        if(!faceVerified) throw new RuntimeException("Face verification failed");

        user.setFaceVerified(true);
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail());

        FaceVerificationResponse response = new FaceVerificationResponse();
        response.setToken(token);
        response.setMessage("Face verified successfully");

        return response;
    }
}
