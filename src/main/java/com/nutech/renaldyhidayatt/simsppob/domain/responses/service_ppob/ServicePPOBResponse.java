package com.nutech.renaldyhidayatt.simsppob.domain.responses.service_ppob;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Respons yang berisi informasi layanan PPOB yang tersedia.")
public class ServicePPOBResponse {

    @JsonProperty("service_code")
    @Schema(description = "Kode unik untuk setiap layanan PPOB.", example = "PLN001")
    private String serviceCode;

    @JsonProperty("service_name")
    @Schema(description = "Nama layanan PPOB.", example = "Token Listrik PLN")
    private String serviceName;

    @JsonProperty("service_icon")
    @Schema(description = "URL ikon yang mewakili layanan PPOB.", example = "https://cdn.example.com/icons/pln.png")
    private String serviceIcon;

    @JsonProperty("service_tarif")
    @Schema(description = "Biaya atau tarif untuk layanan PPOB (dalam rupiah).", example = "2500")
    private Integer serviceTarif;

    public static ServicePPOBResponse from(ServicePPOB service) {
        return ServicePPOBResponse.builder()
                .serviceCode(service.getServiceCode())
                .serviceName(service.getServiceName())
                .serviceIcon(service.getServiceIcon())
                .serviceTarif(service.getServiceTarif())
                .build();
    }
}