package com.nutech.renaldyhidayatt.simsppob.service;

import java.util.List;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.service_ppob.ServicePPOBResponse;

public interface ServicePPOBService {
    ApiResponse<List<ServicePPOBResponse>> findAllServicePPOB();
}
