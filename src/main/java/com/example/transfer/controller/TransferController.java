package com.example.transfer.controller;

import com.example.transfer.service.TransferResult;
import com.example.transfer.service.TransferService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfers")
    public TransferResult startTransfer() {
        return transferService.transferAll();
    }
}
