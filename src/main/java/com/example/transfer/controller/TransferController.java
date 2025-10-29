package com.example.transfer.controller;

import com.example.transfer.service.TransferService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @GetMapping("/run")
    public String runTransfer() {
        return transferService.transferData();
    }
}
