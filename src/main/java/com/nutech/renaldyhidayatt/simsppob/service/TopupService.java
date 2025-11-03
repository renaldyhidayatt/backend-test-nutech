package com.nutech.renaldyhidayatt.simsppob.service;

import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.topup.CreateTopupRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.balance.BalanceResponse;

@Service
public interface TopupService {
    ApiResponse<BalanceResponse> createTopup(CreateTopupRequest createTopupRequest);
}
