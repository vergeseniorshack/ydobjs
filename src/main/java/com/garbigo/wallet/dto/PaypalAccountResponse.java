// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaypalAccountResponse {
    private boolean connected;
    private String connectedEmail;
}