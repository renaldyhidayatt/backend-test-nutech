package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.LoginRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.RegisterRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.auth.TokenResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.user.UserResponse;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;
import com.nutech.renaldyhidayatt.simsppob.repository.user.UserRepository;
import com.nutech.renaldyhidayatt.simsppob.security.JwtProvider;
import com.nutech.renaldyhidayatt.simsppob.security.UserDetailsImpl;
import com.nutech.renaldyhidayatt.simsppob.service.AuthService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class AuthImplService implements AuthService {

        private final AuthenticationManager authenticationManager;
        private final UserRepository userRepository;
        private final JwtProvider jwtProvider;
        private final PasswordEncoder passwordEncoder;

        @Override
        public ApiResponse<TokenResponse> login(LoginRequest loginRequest) {
                try {
                        Authentication authentication = authenticationManager.authenticate(
                                        new UsernamePasswordAuthenticationToken(
                                                        loginRequest.getEmail(),
                                                        loginRequest.getPassword()));

                        SecurityContextHolder.getContext().setAuthentication(authentication);
                        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

                        User user = userRepository.findByEmail(userDetails.getUsername()).orElse(null);
                        if (user == null) {
                                log.warn("Pengguna dengan email {} tidak ditemukan di database setelah autentikasi berhasil.",
                                                userDetails.getUsername());
                                return ApiResponse.<TokenResponse>builder()
                                                .status(404)
                                                .message("Pengguna tidak ditemukan")
                                                .data(null)
                                                .build();
                        }

                        String accessToken = jwtProvider.generateToken(user.getEmail());
                        TokenResponse tokenResponse = TokenResponse.builder()
                                        .token(accessToken)
                                        .build();

                        log.info("Pengguna {} berhasil login.", user.getEmail());

                        return ApiResponse.<TokenResponse>builder()
                                        .status(0)
                                        .message("Login berhasil")
                                        .data(tokenResponse)
                                        .build();

                } catch (BadCredentialsException e) {
                        log.warn("Gagal login untuk pengguna {}: email atau kata sandi salah.",
                                        loginRequest.getEmail());
                        return ApiResponse.<TokenResponse>builder()
                                        .status(103)
                                        .message("Email atau password salah")
                                        .data(null)
                                        .build();
                } catch (Exception e) {
                        log.error("Terjadi kesalahan tidak terduga saat proses login untuk pengguna {}",
                                        loginRequest.getEmail(), e);
                        return ApiResponse.<TokenResponse>builder()
                                        .status(500)
                                        .message("Terjadi kesalahan internal pada server")
                                        .data(null)
                                        .build();
                }
        }

        @Override
        public ApiResponse<UserResponse> register(RegisterRequest registerRequest) {
                try {
                        if (!registerRequest.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                                log.warn("Format email tidak valid: {}", registerRequest.getEmail());
                                return ApiResponse.<UserResponse>builder()
                                                .status(102)
                                                .message("Paramater email tidak sesuai format")
                                                .data(null)
                                                .build();
                        }

                        Optional<User> existingUser = userRepository.findByEmail(registerRequest.getEmail());
                        if (existingUser.isPresent()) {
                                log.warn("Pendaftaran gagal: email {} sudah terdaftar.", registerRequest.getEmail());
                                return ApiResponse.<UserResponse>builder()
                                                .status(104)
                                                .message("Email sudah terdaftar")
                                                .data(null)
                                                .build();
                        }

                        User newUser = new User();
                        newUser.setFirstName(registerRequest.getFirstName());
                        newUser.setLastName(registerRequest.getLastName());
                        newUser.setEmail(registerRequest.getEmail());
                        newUser.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
                        newUser.setProfileImage("https://nutech-integrasi.app/dummy.jpg");
                        newUser.setBalance(0);

                        newUser = userRepository.save(newUser);

                        log.info("Pengguna dengan email {} berhasil didaftarkan.", newUser.getEmail());

                        return ApiResponse.<UserResponse>builder()
                                        .status(0)
                                        .message("Registrasi berhasil silahkan login")
                                        .data(UserResponse.fromRegister(newUser))
                                        .build();

                } catch (Exception e) {
                        log.error("Gagal mendaftarkan pengguna dengan email {}", registerRequest.getEmail(), e);
                        return ApiResponse.<UserResponse>builder()
                                        .status(500)
                                        .message("Terjadi kesalahan internal saat mendaftarkan pengguna")
                                        .data(null)
                                        .build();
                }
        }
}
