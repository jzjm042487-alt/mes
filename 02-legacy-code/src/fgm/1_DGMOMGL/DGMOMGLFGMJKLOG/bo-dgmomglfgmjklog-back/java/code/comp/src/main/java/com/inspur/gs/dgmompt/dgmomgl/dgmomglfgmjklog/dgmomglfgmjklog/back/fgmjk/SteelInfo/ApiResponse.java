package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;

import java.util.List;

/**
 * 接收现库存的信息
 **/
public class ApiResponse {
    private long timestamp;
    private String code;
    private String message;
    private Integer total;
    private List<Steelplate> rows;


    public ApiResponse() {
    }

    public ApiResponse(long timestamp, String code, String message, Integer total, List<Steelplate> rows) {
        this.timestamp = timestamp;
        this.code = code;
        this.message = message;
        this.total = total;
        this.rows = rows;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public List<Steelplate> getRows() {
        return rows;
    }

    public void setRows(List<Steelplate> rows) {
        this.rows = rows;
    }
}
