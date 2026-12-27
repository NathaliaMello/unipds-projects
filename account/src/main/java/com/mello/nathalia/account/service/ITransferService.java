package com.mello.nathalia.account.service;

import com.mello.nathalia.account.dto.TransferRequest;
import com.mello.nathalia.account.model.Transaction;

public interface ITransferService {
    public Transaction transferValues(TransferRequest transferRequest);
}
