package com.yuejun.framework.exception;

public class BaseException extends Exception {
    private int errorCode;

    public BaseException() {
        super();
    }

    public BaseException(String exceptionMsg) {
        super(exceptionMsg);
    }

    public BaseException(Throwable throwable) {
        super(throwable);
    }

    public BaseException(Exception exception) {
        super(exception);
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }
}
