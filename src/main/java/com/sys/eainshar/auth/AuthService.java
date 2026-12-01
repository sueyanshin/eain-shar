package com.sys.eainshar.auth;

import com.sys.eainshar.security.JwtService;
import com.sys.eainshar.user.User;
import com.sys.eainshar.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponseDTO register(RegisterRequestDTO request) {
        User user = new User();
        user.setFullName(request.fullName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setPhoneNumber(request.phoneNumber());
        user.setRole(request.role());
        user.setStatus(User.UserStatus.ACTIVE);

        User saved = userRepository.save(user);
        String token = jwtService.generateToken(saved);

        return new AuthResponseDTO(token, user.getId(), user.getFullName(), user.getRole());

    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new RuntimeException("User not found"));
        String token = jwtService.generateToken(user);

        return new AuthResponseDTO(token, user.getId(), user.getFullName(), user.getRole());
    }
}