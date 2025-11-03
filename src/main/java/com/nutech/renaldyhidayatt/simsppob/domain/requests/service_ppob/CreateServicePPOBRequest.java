package com.nutech.renaldyhidayatt.simsppob.domain.requests.service_ppob;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateServicePPOBRequest {
    private String serviceCode;
    private String serviceName;
    private String serviceIcon;
    private Integer serviceTarif;
}
