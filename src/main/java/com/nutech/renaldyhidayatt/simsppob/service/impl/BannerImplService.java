package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.banner.BannerResponse;
import com.nutech.renaldyhidayatt.simsppob.repository.banner.BannerRepository;
import com.nutech.renaldyhidayatt.simsppob.service.BannerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class BannerImplService implements BannerService {
    private final BannerRepository bannerRepository;

    @Override
    public ApiResponse<List<BannerResponse>> findAllBanners() {
        try {
            log.info("Fetching all banners");

            var banners = bannerRepository.findAllBanners();

            List<BannerResponse> responseList = banners.stream()
                    .map(BannerResponse::from)
                    .toList();

            return ApiResponse.<List<BannerResponse>>builder()
                    .status(0)
                    .message("Berhasil mengambil data banner")
                    .data(responseList)
                    .build();

        } catch (Exception e) {
            log.error("Gagal mengambil daftar banner: {}", e.getMessage(), e);

            return ApiResponse.<List<BannerResponse>>builder()
                    .status(500)
                    .message("Terjadi kesalahan internal pada server.")
                    .data(null)
                    .build();
        }
    }
}
