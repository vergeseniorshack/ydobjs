// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MpesaB2CRequest {
    private String phoneNumber;
    private BigDecimal amount;
    private String remarks = "Garbigo Wallet Disbursement";
}