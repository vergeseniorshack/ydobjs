// free signals: https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.exception;

public class WalletNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public WalletNotFoundException(String message) {
        super(message);
    }
}