package com.it211_ss08_03.service;

import com.it211_ss08_03.annotation.RequireManagerApproval;
import com.it211_ss08_03.annotation.RequireOtp;
import com.it211_ss08_03.model.dto.PaymentRequest;
import com.it211_ss08_03.model.dto.RefundRequest;
import com.it211_ss08_03.model.entity.Transaction;
import com.it211_ss08_03.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(PaymentRequest request) {
        return saveTransaction(request.getAmount(), request.getCurrency(), "DOMESTIC");
    }

    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {
        return saveTransaction(request.getAmount(), request.getCurrency(), "INTERNATIONAL");
    }

    @RequireManagerApproval
    public Transaction processRefund(RefundRequest request) {
        return saveTransaction(request.getAmount(), "VND", "REFUND");
    }

    private Transaction saveTransaction(Double amount, String currency, String type) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode("TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType(type);
        return transactionRepository.save(transaction);
    }
}