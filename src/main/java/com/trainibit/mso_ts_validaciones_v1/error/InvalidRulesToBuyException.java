package com.trainibit.mso_ts_validaciones_v1.error;

public class InvalidRulesToBuyException extends RuntimeException{
    public InvalidRulesToBuyException() {
        super();
    }

    public InvalidRulesToBuyException(String message) {
        super(message);
    }

    public InvalidRulesToBuyException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidRulesToBuyException(Throwable cause) {
        super(cause);
    }
}
