package com.nutech.renaldyhidayatt.simsppob.service;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.balance.BalanceResponse;

public interface BalanceService {
    ApiResponse<BalanceResponse> findBalance();
}
