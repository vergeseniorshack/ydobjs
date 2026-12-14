// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SavedCardResponse {
    private String paymentMethodId;
    private String brand;
    private String last4;
    private boolean isDefault;
}