package com.mello.nathalia.account.controller;

import com.mello.nathalia.account.dto.TransferRequest;
import com.mello.nathalia.account.model.Transaction;
import com.mello.nathalia.account.service.ITransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {

    private final ITransferService transferService;

    public TransferController(ITransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transferValues(@RequestBody TransferRequest request) {
        return ResponseEntity.status(201).body(transferService.transferValues(request));
    }

}
