package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.utils;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

/**
 * @Description: 通用数据返回
 * @Author tx
 * @Date 2022/6/9 14:08
 */
@Data
public class Result<T> {
    /**
     * 成功标志
     */
    private boolean success = true;

    /**
     * 返回处理消息
     */
    private String message = "";

    /**
     * 返回代码
     */

    private Integer code = 0;

    /**
     * 返回代码
     */

    private Integer total;

    /**
     * 返回数据对象 data
     */
    private T result;

    public static <T> Result<T> OK() {
        Result<T> r = new Result<T>();
        r.setSuccess(true);
        r.setCode(200);
        return r;
    }

    /**
     * 此方法是为了兼容升级所创建
     *
     * @param msg
     * @param <T>
     * @return
     */
    public static <T> Result<T> OK(String msg) {
        Result<T> r = new Result<T>();
        r.setSuccess(true);
        r.setCode(200);
        r.setMessage(msg);
        //Result OK(String msg)方法会造成兼容性问题 issues/I4IP3D
        //r.setResult((T) msg);
        return r;
    }

    public static <T> Result<T> OK(T data) {
        Result<T> r = new Result<T>();
        r.setSuccess(true);
        r.setCode(200);
        r.setResult(data);
        return r;
    }
    public static <T> Result<T> OK(T data,String msg) {
        Result<T> r = new Result<T>();
        r.setSuccess(true);
        r.setCode(200);
        r.setResult(data);
        r.setMessage(msg);
        return r;
    }

    public static <T> Result<T> OK(T data, String msg, Integer total) {
        Result<T> r = new Result<T>();
        r.setSuccess(true);
        r.setCode(200);
        r.setResult(data);
        r.setMessage(msg);
        r.setTotal(total);
        return r;
    }

    public static <T> Result<T> OK(String msg, T data) {
        Result<T> r = new Result<T>();
        r.setSuccess(true);
        r.setCode(200);
        r.setMessage(msg);
        r.setResult(data);
        return r;
    }

    public static <T> Result<T> error(String msg, T data) {
        Result<T> r = new Result<T>();
        r.setSuccess(false);
        r.setCode(500);
        r.setMessage(msg);
        r.setResult(data);
        return r;
    }

    public static <T> Result<T> error(String msg) {
        Result<T> r = new Result<T>();
        r.setCode(500);
        r.setMessage(msg);
        r.setSuccess(false);
        r.setTotal(0);
        r.setResult(null);
        return r;
    }

    public static <T> Result<T> error(int code, String msg) {
        Result<T> r = new Result<T>();
        r.setCode(code);
        r.setMessage(msg);
        r.setSuccess(false);
        r.setTotal(0);
        r.setResult(null);
        return r;
    }

    public static <T> Result<T> success(String msg) {
       Result<T> r = new Result<T>();
        r.setCode(200);
        r.setMessage(msg);
        r.setResult(null);
        return r;
    }

    public JSONObject ToJson() {
        JSONObject oJSONObject = new JSONObject();
        oJSONObject.put("code", code);
        oJSONObject.put("msg", message);
        oJSONObject.put("data", result);
        oJSONObject.put("total", total);
        return oJSONObject;
    }

}
