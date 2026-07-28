package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.util;

public class BaseException extends Exception {
    private int errorCode;
    /**
     *
     */
    private static final long  serialVersionUID     = -1423465428972886368L;

    public static final String EXCEPTION_ARG_MISSIN = "请求参数错误,请重试,或联系管理员!";
    public static final String EXCEPTION_LOGIN_MISS = "登录过期或系统异常,请重新登录!";
    public static final String EXCEPTION_SQL        = "数据库异常,请联系管理员!";
    public static final String EXCEPTION_ADD        = "新增失败!请重试,或联系管理员!";
    public static final String EXCEPTION            = "修改失败!请重试,或联系管理员!";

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
