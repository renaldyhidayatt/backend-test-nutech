package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.service_ppob.ServicePPOBResponse;
import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;
import com.nutech.renaldyhidayatt.simsppob.repository.service_ppob.ServicePPOBRepository;
import com.nutech.renaldyhidayatt.simsppob.service.ServicePPOBService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServicePPOBImplService implements ServicePPOBService {

    private final ServicePPOBRepository servicePPOBRepository;

    @Override
    public ApiResponse<List<ServicePPOBResponse>> findAllServicePPOB() {
        try {
            log.info("Fetching all Service PPOB");

            List<ServicePPOB> services = servicePPOBRepository.findAllServicePPOB();

            List<ServicePPOBResponse> responseList = services.stream()
                    .map(ServicePPOBResponse::from)
                    .toList();

            return ApiResponse.<List<ServicePPOBResponse>>builder()
                    .status(0)
                    .message("Berhasil mengambil data layanan")
                    .data(responseList)
                    .build();

        } catch (Exception e) {
            log.error("Gagal mengambil daftar layanan PPOB: {}", e.getMessage(), e);

            return ApiResponse.<List<ServicePPOBResponse>>builder()
                    .status(500)
                    .message("Terjadi kesalahan internal pada server")
                    .data(null)
                    .build();
        }
    }
}