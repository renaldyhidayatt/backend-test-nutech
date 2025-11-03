package com.nutech.renaldyhidayatt.simsppob.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.banner.BannerResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.service_ppob.ServicePPOBResponse;
import com.nutech.renaldyhidayatt.simsppob.service.BannerService;
import com.nutech.renaldyhidayatt.simsppob.service.ServicePPOBService;
import com.nutech.renaldyhidayatt.simsppob.utils.HttpStatusHelper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("")
@Tag(name = "Module Information", description = "API untuk mengambil data informasi modul seperti banner dan daftar layanan")
public class ModuleInformationController {

    private final BannerService bannerService;
    private final ServicePPOBService servicePPOBService;

    @Operation(summary = "Ambil Semua Banner", description = "Mengambil daftar semua banner yang aktif.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Berhasil mengambil data banner", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Berhasil mengambil data banner", value = """
                    {
                      "status": 0,
                      "message": "Berhasil mengambil data banner",
                      "data": [
                        {
                          "banner_name": "Banner 1",
                          "banner_image": "https://nutech-integrasi.app/dummy.jpg",
                          "description": "Lerem Ipsum Dolor sit amet"
                        },
                        {
                          "banner_name": "Banner 2",
                          "banner_image": "https://nutech-integrasi.app/dummy.jpg",
                          "description": "Lerem Ipsum Dolor sit amet"
                        }
                      ]
                    }
                    """))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan internal pada server", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Kesalahan interval server", value = """
                    {
                      "status": 500,
                      "message": "Terjadi kesalahan internal pada server",
                      "data": null
                    }
                    """)))
    })
    @GetMapping("/banners")
    public ResponseEntity<ApiResponse<List<BannerResponse>>> findBanners() {
        ApiResponse<List<BannerResponse>> response = bannerService.findAllBanners();
        HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

        return ResponseEntity
                .status(httpStatusHelper)
                .body(response);
    }

    @Operation(summary = "Ambil Semua Layanan PPOB", description = "Mengambil daftar semua layanan PPOB yang tersedia.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Daftar layanan berhasil diambil", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "ServiceExample", value = """
                    {
                      "status": 0,
                      "message": "Berhasil mengambil data layanan",
                      "data": [
                        {
                          "service_code": "PLN",
                          "service_name": "Listrik",
                          "service_icon": "https://nutech-integrasi.app/dummy.jpg",
                          "service_tariff": 10000
                        },
                        {
                          "service_code": "PDAM",
                          "service_name": "PDAM Berlangganan",
                          "service_icon": "https://nutech-integrasi.app/dummy.jpg",
                          "service_tariff": 40000
                        },
                        {
                          "service_code": "PULSA",
                          "service_name": "Pulsa",
                          "service_icon": "https://nutech-integrasi.app/dummy.jpg",
                          "service_tariff": 40000
                        }
                      ]
                    }
                    """))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Terjadi kesalahan internal pada server", content = @Content(schema = @Schema(implementation = ApiResponse.class), examples = @ExampleObject(name = "Kesalahan internal server", value = """
                    {
                      "status": 500,
                      "message": "Terjadi kesalahan internal pada server",
                      "data": null
                    }
                    """)))
    })
    @GetMapping("/services")
    public ResponseEntity<ApiResponse<List<ServicePPOBResponse>>> findServices() {
        ApiResponse<List<ServicePPOBResponse>> response = servicePPOBService.findAllServicePPOB();
        HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

        return ResponseEntity
                .status(httpStatusHelper)
                .body(response);
    }
}
