package com.nutech.renaldyhidayatt.simsppob.service;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.LoginRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.RegisterRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.auth.TokenResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.user.UserResponse;

public interface AuthService {
    public ApiResponse<TokenResponse> login(LoginRequest loginRequest);

    public ApiResponse<UserResponse> register(RegisterRequest registerRequest);
}
