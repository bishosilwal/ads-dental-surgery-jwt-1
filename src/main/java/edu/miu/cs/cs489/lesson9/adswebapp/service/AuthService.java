package edu.miu.cs.cs489.lesson9.adswebapp.service;

import edu.miu.cs.cs489.lesson9.adswebapp.dto.LoginRequest;
import edu.miu.cs.cs489.lesson9.adswebapp.dto.LoginResponse;
import edu.miu.cs.cs489.lesson9.adswebapp.dto.RegisterRequest;
import edu.miu.cs.cs489.lesson9.adswebapp.model.Role;
import edu.miu.cs.cs489.lesson9.adswebapp.model.User;
import edu.miu.cs.cs489.lesson9.adswebapp.repository.UserRepository;
import edu.miu.cs.cs489.lesson9.adswebapp.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    public LoginResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.username(),
                loginRequest.password()
            )
        );

        User user = userRepository.findByUsername(loginRequest.username())
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String token = jwtUtil.generateToken(user);

        return new LoginResponse(
            token,
            user.getUsername(),
            user.getEmail(),
            user.getRole(),
            "Login successful"
        );
    }

    public User register(RegisterRequest registerRequest) {
        if (userRepository.existsByUsername(registerRequest.username())) {
            throw new RuntimeException("Username is already taken!");
        }

        if (userRepository.existsByEmail(registerRequest.email())) {
            throw new RuntimeException("Email is already in use!");
        }

        User user = new User();
        user.setUsername(registerRequest.username());
        user.setPassword(passwordEncoder.encode(registerRequest.password()));
        user.setEmail(registerRequest.email());
        user.setRole(registerRequest.role());
        user.setEnabled(true);

        return userRepository.save(user);
    }
}
