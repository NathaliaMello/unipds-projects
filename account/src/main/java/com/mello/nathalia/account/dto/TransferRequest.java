package com.mello.nathalia.account.dto;

public record TransferRequest(
        Integer debitAccountNumber,
        Integer creditAccountNumber,
        Double amount
) { }
