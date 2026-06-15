package com.vx.vxbank.controllers;

import com.vx.vxbank.dtos.FundRequestDTO;
import com.vx.vxbank.dtos.TransactionRequestDTO;
import com.vx.vxbank.services.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransactionRequestDTO transactionRequestDTO) {
        try {
            transactionService.transfer(transactionRequestDTO.sourceAccountId(), transactionRequestDTO.destinationAccountId(), transactionRequestDTO.amount());

            return new ResponseEntity<>("Transfer Successful", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Transfer Failed", HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/fund")
    public ResponseEntity<String> fund(@RequestBody FundRequestDTO fundRequestDTO) {
        try {
            transactionService.fund(fundRequestDTO.destinationAccountId(), fundRequestDTO.amount());

            return new ResponseEntity<>("Fund Successful", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Fund Failed", HttpStatus.BAD_REQUEST);
        }
    }
}
