package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.util;

public class BaseRuntimeException extends RuntimeException {

    /**
     *
     */
    private static final long serialVersionUID = -1423465428972886368L;

    /**
     * 添加、删除、修改返回结果值
     */
    private int errorCode = 0;

    /**
     * 错误提示消息
     */
    private String alterErrMessage = null;

    /**
     * 设置添加、删除、修改返回结果值
     *
     * @param  添加、删除、修改返回结果值
     * @throws @author 袁宗迪
     * @version 2015-12-3
     */
    public void setErrorCode(int errorCode) {

        this.errorCode = errorCode;
    }

    /**
     * 获取添加、删除、修改返回结果值
     *
     * @return 添加、删除、修改返回结果值
     * @throws @author 袁宗迪
     * @version 2015-12-3
     */
    public int getErrorCode() {

        return errorCode;
    }

    /**
     * 设置错误提示消息
     *
     * @param argAlterErrMessage 错误提示消息
     * @throws @author 袁宗迪
     * @version 2015-12-3
     */
    public void setAlterErrMessage(String argAlterErrMessage) {

        alterErrMessage = argAlterErrMessage;
    }

    /**
     * 获取错误提示消息
     *
     * @return 错误提示消息
     * @throws @author 袁宗迪
     * @version 2015-12-3
     */
    public String getAlterErrMessage() {

        return alterErrMessage;
    }
    public BaseRuntimeException() {
		super();
	}
    public BaseRuntimeException(String message) {
		super(message);
	}

}
