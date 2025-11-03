package com.nutech.renaldyhidayatt.simsppob.service;

import java.util.List;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction.CreateTransactionRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction.FindAllTransactionRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponsePagination;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction.TransactionListResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction.TransactionResponse;

public interface TransactionService {
    ApiResponsePagination<List<TransactionListResponse>> findTransactionHistory(
            FindAllTransactionRequest request);

    ApiResponse<TransactionResponse> createTransaction(CreateTransactionRequest createTransactionRequest);
}
