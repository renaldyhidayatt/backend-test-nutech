package com.nutech.renaldyhidayatt.simsppob.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nutech.renaldyhidayatt.simsppob.utils.HttpStatusHelper;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.LoginRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.RegisterRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserImageProfile;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserProfile;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.auth.TokenResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.user.UserResponse;
import com.nutech.renaldyhidayatt.simsppob.service.AuthService;
import com.nutech.renaldyhidayatt.simsppob.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("")
@Tag(name = "Module Membership", description = "API untuk Autentikasi dan Manajemen Profil Pengguna")
public class ModuleMemberShipController {
        private final AuthService authService;
        private final UserService userService;

        @Operation(summary = "Registrasi Pengguna Baru", description = "Mendaftarkan pengguna baru ke dalam sistem.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Registrasi berhasil silahkan login", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(value = """
                                        {
                                           "status": 0,
                                           "message": "Registrasi berhasil silahkan login",
                                           "data": {
                                                "email": "user@example.com",
                                                "first_name": "Renaldy",
                                                "last_name": "Hidayat",
                                           }
                                        }
                                                """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Paramater email tidak sesuai format", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(value = """
                                        {
                                                "status": 102,
                                                "message": "Paramter email tidak sesuai format",
                                                "data": null
                                        }
                                        """)))
        })
        @PostMapping("/register")
        public ResponseEntity<ApiResponse<UserResponse>> register(
                        @Parameter(description = "Data registrasi pengguna", required = true) @Valid @RequestBody RegisterRequest registerRequest) {
                ApiResponse<UserResponse> response = authService.register(registerRequest);
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Login Pengguna", description = "Melakukan autentikasi pengguna dan mengembalikan token JWT.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Login Sukses", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Berhasil Login", value = """
                                        {
                                              "status": 200,
                                              "message": "Login Sukses",
                                              "data": {
                                                  "email": "user@example.com",
                                                  "first_name": "Renaldy",
                                                  "last_name": "Hidayat",
                                                  "profile_image": "https://nutech-integrasi.app/dummy.jpg"
                                           }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Paramater email tidak sesuai format", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Bad Request", value = """
                                        {
                                           "status": 102,
                                           "message": "Paramater email tidak sesuai format",
                                           "data": null
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak valid atau kadaluarsa", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                            "status": 103,
                                            "message": "Token tidak valid atau kadaluarsa",
                                            "data": null
                                        }
                                        """)))

        })

        @PostMapping("/login")
        public ResponseEntity<ApiResponse<TokenResponse>> login(
                        @Parameter(description = "Data login pengguna", required = true) @Valid @RequestBody LoginRequest loginRequest) {
                ApiResponse<TokenResponse> response = authService.login(loginRequest);
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Ambil Profil Pengguna", description = "Mengambil data profil pengguna yang sedang login.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Profil pengguna berhasil diambil", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(value = """
                                        {
                                                "status": 200,
                                                "message": "Foto profil berhasil diperbarui",
                                                "data": {
                                                "email": "user@example.com",
                                                "first_name": "Renaldy",
                                                "last_name": "Hidayat",
                                                "profile_image": "https://nutech-integrasi.app/dummy.jpg"
                                                }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak valid atau kadaluarsa", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                            "status": 103,
                                            "message": "Token tidak valid atau kadaluarsa",
                                            "data": null
                                        }
                                        """)))
        })
        @GetMapping("/profile")
        public ResponseEntity<ApiResponse<UserResponse>> profile() {
                ApiResponse<UserResponse> response = userService.findProfile();
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Perbarui Data Profil", description = "Memperbarui nama depan dan nama belakang pengguna yang sedang login.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Berhasil memperbarui profile pengguna", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Berhasil memperbarui profile pengguna", value = """
                                        {
                                                "status": 200,
                                                "message": "Berhasil memperbarui profile pengguna",
                                                "data": {
                                                   "token":"eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJTSU1TUFBPQiIsInN1YiI6InJlbmFsZHloaWRheWF0dEBnbWFpbC5jb20iLCJpYXQiOjE3NjIxMzI3ODIsImV4cCI6MTc2MjIxOTE4Mn0.RJ-oUudh7IadWeQFDWWPpd3J5mV5c914ciOrTOonmEWQdTJCBqNpPmB8_4vvjtkzIsiRSVLJ9cS4doHJntestw"
                                                }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Format gambar tidak sesuai atau file kosong", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Bad Request", value = """
                                        {
                                           "status": 102,
                                           "message": "Format gambar tidak sesuai atau file kosong",
                                           "data": null
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak valid atau kadaluarsa", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                            "status": 103,
                                            "message": "Token tidak valid atau kadaluarsa",
                                            "data": null
                                        }
                                        """)))
        })
        @PutMapping("/profile/update")
        public ResponseEntity<ApiResponse<UserResponse>> updateUserProfile(
                        @Parameter(description = "Data profil yang akan diperbarui", required = true) @Valid @RequestBody UpdateUserProfile userProfile) {
                ApiResponse<UserResponse> response = userService.updateUserProfile(userProfile);
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Perbarui Foto Profil", description = "Mengunggah dan memperbarui foto profil pengguna yang sedang login. Hanya menerima file JPG/JPEG.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Foto profil berhasil diperbarui", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class, oneOf = {
                                        UserResponse.class }), examples = @ExampleObject(name = "Berhasil perbarui foto profile", value = """
                                                        {
                                                            "status": 200,
                                                            "message": "Foto profil berhasil diperbarui",
                                                            "data": {
                                                                "email": "user@example.com",
                                                                "first_name": "Renaldy",
                                                                "last_name": "Hidayat",
                                                                "profile_image": "https://nutech-integrasi.app/dummy.jpg"
                                                            }
                                                        }
                                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "File tidak ada, kosong, atau format tidak didukung", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Bad Request", value = """
                                        {
                                           "status": 102,
                                           "message": "Format gambar tidak sesuai atau file kosong",
                                           "data": null
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak valid atau kadaluarsa", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                            "status": 103,
                                            "message": "Token tidak valid atau kadaluarsa",
                                            "data": null
                                        }
                                        """)))
        })
        @PutMapping(path = "/profile/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
        public ResponseEntity<ApiResponse<UserResponse>> updateUserImage(
                        @Parameter(description = "File gambar (JPG/JPEG) untuk foto profil", required = true) @RequestPart("image") MultipartFile image) {
                UpdateUserImageProfile imageRequest = new UpdateUserImageProfile(image);
                ApiResponse<UserResponse> response = userService.updateUserImage(imageRequest);

                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);

        }
}
