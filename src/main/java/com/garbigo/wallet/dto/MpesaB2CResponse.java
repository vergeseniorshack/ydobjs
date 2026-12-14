// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MpesaB2CResponse {
    private boolean success;
    private String message;
    private String conversationId;
    private String originatorConversationId;
}