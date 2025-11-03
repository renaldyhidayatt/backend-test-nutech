package com.nutech.renaldyhidayatt.simsppob.repository.service_ppob;

import java.util.List;
import java.util.Optional;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.service_ppob.CreateServicePPOBRequest;
import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;

public interface ServicePPOBRepositoryCustom {
    void createBatch(List<CreateServicePPOBRequest> services);

    Optional<ServicePPOB> findByServiceCode(String serviceCode);

    List<ServicePPOB> findAllServicePPOB();
}