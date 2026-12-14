// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.exception;

public class WalletFrozenException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public WalletFrozenException(String message) {
        super(message);
    }
}