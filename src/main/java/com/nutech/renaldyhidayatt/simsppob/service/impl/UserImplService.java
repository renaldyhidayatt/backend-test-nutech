package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.io.File;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserImageProfile;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserProfile;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.user.UserResponse;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;
import com.nutech.renaldyhidayatt.simsppob.repository.user.UserRepository;
import com.nutech.renaldyhidayatt.simsppob.security.UserDetailsImpl;
import com.nutech.renaldyhidayatt.simsppob.service.FileService;
import com.nutech.renaldyhidayatt.simsppob.service.FolderService;
import com.nutech.renaldyhidayatt.simsppob.service.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserImplService implements UserService {
    private final UserRepository userRepository;
    private final FileService fileService;
    private final FolderService folderService;

    @Value("${app.profile.image-base-url}")
    private String imageBaseUrl;

    @Value("${app.profile.image-upload-path}")
    private String uploadPath;

    @Override
    public ApiResponse<UserResponse> findProfile() {
        Optional<User> currentUserOpt = checkCurrentUser();
        if (currentUserOpt.isEmpty()) {
            return ApiResponse.<UserResponse>builder()
                    .status(103)
                    .message("Token tidak tidak valid atau kadaluwarsa")
                    .build();
        }
        User currentUser = currentUserOpt.get();

        return ApiResponse.<UserResponse>builder()
                .status(0)
                .message("Sukses")
                .data(UserResponse.from(currentUser))
                .build();
    }

    @Override
    @Transactional
    public ApiResponse<UserResponse> updateUserProfile(UpdateUserProfile req) {
        Optional<User> currentUserOpt = checkCurrentUser();
        if (currentUserOpt.isEmpty()) {
            return ApiResponse.<UserResponse>builder()
                    .status(103)
                    .message("Token tidak tidak valid atau kadaluwarsa")
                    .build();
        }
        User currentUser = currentUserOpt.get();

        try {
            currentUser.setFirstName(req.getFirstName());
            currentUser.setLastName(req.getLastName());
            userRepository.save(currentUser);

            log.info("Profil user {} berhasil diperbarui", currentUser.getEmail());

            return ApiResponse.<UserResponse>builder()
                    .status(0)
                    .message("Profil berhasil diperbarui")
                    .data(UserResponse.from(currentUser))
                    .build();
        } catch (Exception e) {
            log.error("Gagal memperbarui profil untuk user {}: {}", currentUser.getEmail(), e.getMessage(), e);
            return ApiResponse.<UserResponse>builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Terjadi kesalahan saat memperbarui profil.")
                    .build();
        }
    }

    @Override
    @Transactional
    public ApiResponse<UserResponse> updateUserImage(UpdateUserImageProfile imageRequest) {
        Optional<User> currentUserOpt = checkCurrentUser();
        if (currentUserOpt.isEmpty()) {
            return ApiResponse.<UserResponse>builder()
                    .status(103)
                    .message("Token tidak tidak valid atau kadaluwarsa")
                    .build();
        }
        User currentUser = currentUserOpt.get();

        try {
            MultipartFile image = imageRequest.getImage();

            if (image == null || image.isEmpty()) {
                return ApiResponse.<UserResponse>builder()
                        .status(102)
                        .message("File gambar wajib diunggah.")
                        .build();
            }

            String contentType = image.getContentType();
            if (contentType == null ||
                    !(contentType.equalsIgnoreCase("image/jpeg") || contentType.equalsIgnoreCase("image/jpg"))) {
                return ApiResponse.<UserResponse>builder()
                        .status(102)
                        .message("Format Image tidak sesuai")
                        .build();
            }

            String folderPath = folderService.createFolder(uploadPath, "profiles");
            String fileName = "profile-" + UUID.randomUUID() + ".jpeg";
            String filePath = folderPath + File.separator + fileName;

            fileService.createFileImage(image, filePath);

            String imageUrl = imageBaseUrl + "/profiles/" + fileName;

            currentUser.setProfileImage(imageUrl);
            userRepository.save(currentUser);

            log.info("Foto profil user {} berhasil diupdate: {}", currentUser.getEmail(), imageUrl);

            return ApiResponse.<UserResponse>builder()
                    .status(0)
                    .message("Foto profil berhasil diperbarui")
                    .data(UserResponse.from(currentUser))
                    .build();
        } catch (Exception e) {
            log.error("Gagal memperbarui foto profil untuk user {}: {}", currentUser.getEmail(), e.getMessage(), e);
            return ApiResponse.<UserResponse>builder()
                    .status(500)
                    .message("Terjadi kesalahan saat memperbarui foto profil.")
                    .build();
        }
    }

    private Optional<User> checkCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            log.warn("Token tidak tidak valid atau kadaluwarsa.");
            return Optional.empty();
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof UserDetailsImpl userDetails) {
            return userRepository.findByEmail(userDetails.getEmail());
        } else {
            log.warn("Principal user tidak valid: {}", principal.getClass().getName());
            return Optional.empty();
        }
    }

}