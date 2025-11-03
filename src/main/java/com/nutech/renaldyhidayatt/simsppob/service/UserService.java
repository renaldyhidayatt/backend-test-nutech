package com.nutech.renaldyhidayatt.simsppob.service;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserImageProfile;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserProfile;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.user.UserResponse;

public interface UserService {
    ApiResponse<UserResponse> findProfile();

    ApiResponse<UserResponse> updateUserProfile(UpdateUserProfile updateUserProfile);

    ApiResponse<UserResponse> updateUserImage(UpdateUserImageProfile image);
}
