// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.exception;

public class DuplicateTransactionException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DuplicateTransactionException(String message) {
        super(message);
    }
}