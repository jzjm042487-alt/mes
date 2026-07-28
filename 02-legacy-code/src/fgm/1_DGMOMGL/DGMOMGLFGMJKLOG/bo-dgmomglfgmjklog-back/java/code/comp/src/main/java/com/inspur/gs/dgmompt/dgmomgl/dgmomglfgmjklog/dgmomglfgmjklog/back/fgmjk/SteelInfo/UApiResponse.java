package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.SteelInfo;


import java.util.List;

/**
 * 接收可用库存的信息
 **/

public class UApiResponse {
    private long timestamp;
    private String code;
    private String message;
    private Integer total;
    private List<USteelplate> rows;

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

    public List<USteelplate> getRows() {
        return rows;
    }

    public void setRows(List<USteelplate> rows) {
        this.rows = rows;
    }
}
