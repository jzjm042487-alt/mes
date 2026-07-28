package com.yuejun.springboot.fgmjk.util;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.Data;

import java.io.Serializable;

/**
 * 操作消息提醒
 * @author fgm
 */

@ApiModel(description = "统一响应结果")
@Data
public class AjaxResult<T> implements Serializable {

    @ApiModelProperty(value = "总记录数(分页查询时使用)", required = false, example = "100")
    public Integer totality;

    private static final long serialVersionUID = 1L;

    /**
     * 状态码code = 200,  message = "成功"  code = 5000, message = "失败"
     */
    @ApiModelProperty(value = "状态码(200:成功, 5000:失败, 301:警告)", required = true, example = "200")
    public Integer code;

    /**
     * 返回内容
     */
    @ApiModelProperty(value = "返回消息", required = true, example = "操作成功")
    public String msg;

    /**
     * 数据对象
     */
    @ApiModelProperty(value = "数据对象(查询操作时返回查询结果数据，保存/更新/删除操作时通常为null)", required = false)
    public T data;


    /**
     * 状态类型
     */
    public enum Type {
        /**
         * 成功
         */
        SUCCESS(200),
        /**
         * 警告
         */
        WARN(301),
        /**
         * 错误
         */
        ERROR(5000);

        private final int value;

        Type(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }


    /**
     * 初始化一个新创建的 AjaxResult 对象
     * @param type 状态类型
     * @param msg  返回内容
     */
    public AjaxResult(Type type, String msg) {
        this.code = type.value;
        this.msg = msg;

    }


    /**
     * 初始化一个新创建的 AjaxResult 对象
     * @param type 状态类型
     * @param msg  返回内容
     * @param data 数据对象
     */
    public AjaxResult(Type type, String msg, T data) {
        this.code = type.value;
        this.msg = msg;
        if (data != null) {
            this.data = data;
        }
    }


    public AjaxResult(Type type, String msg, T data, Integer totality) {
        this.totality = totality;
        this.code = type.value;
        this.msg = msg;
        if (data != null) {
            this.data = data;
        }
    }


    /**
     * 返回成功消息
     * @param msg  返回内容
     * @param data 数据对象
     * @return 成功消息
     */
    public static AjaxResult success(String msg, Object data, Integer totality) {
        return new AjaxResult(Type.SUCCESS, msg, data, totality);
    }


    /**
     * 返回成功消息
     * @return 成功消息
     */
    public static AjaxResult success() {
        return AjaxResult.success("操作成功");
    }


    /**
     * 返回成功数据
     * @return 成功消息
     */
    public static AjaxResult success(Object data) {
        return AjaxResult.success("操作成功", data);
    }

    /**
     * 返回成功消息
     * @param msg 返回内容
     * @return 成功消息
     */
    public static AjaxResult success(String msg) {
        return AjaxResult.success(msg, null);
    }

    /**
     * 返回成功消息
     * @param msg  返回内容
     * @param data 数据对象
     * @return 成功消息
     */
    public static AjaxResult success(String msg, Object data) {
        return new AjaxResult(Type.SUCCESS, msg, data);
    }

    /**
     * 返回警告消息
     * @param msg 返回内容
     * @return 警告消息
     */
    public static AjaxResult warn(String msg) {
        return AjaxResult.warn(msg, null);
    }

    /**
     * 返回警告消息
     * @param msg  返回内容
     * @param data 数据对象
     * @return 警告消息
     */
    public static AjaxResult warn(String msg, Object data) {
        return new AjaxResult(Type.WARN, msg, data);
    }

    /**
     * 返回错误消息
     * @return
     */
    public static AjaxResult error() {
        return AjaxResult.error("操作失败");
    }

    /**
     * 返回错误消息
     * @param msg 返回内容
     * @return 警告消息
     */
    public static AjaxResult error(String msg) {
        return AjaxResult.error(msg, null);
    }

    /**
     * 返回错误消息
     * @param msg  返回内容
     * @param data 数据对象
     * @return 警告消息
     */
    public static AjaxResult error(String msg, Object data) {
        return new AjaxResult(Type.ERROR, msg, data);
    }


}