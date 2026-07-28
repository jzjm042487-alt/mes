package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

import java.io.Serializable;

public class PfPageReq implements Serializable {
    /**
     * 请求id
     */
    private String id;


    /**
     * 原始长度
     */
    private Integer momlength;
    /**
     * 下料长度
     */
    private Integer nextLength;
    /**
     * 当前页数
     */
    private Integer pageNum;
    /**
     * 每页条数
     */
    private Integer pageSize;

    public PfPageReq() {
    }

    public PfPageReq(String id, Integer momlength, Integer nextLength, Integer pageNum, Integer pageSize) {
        this.id = id;
        this.momlength = momlength;
        this.nextLength = nextLength;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "PfPageReq{" +
                "id='" + id + '\'' +
                ", momlength=" + momlength +
                ", nextLength=" + nextLength +
                ", pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                '}';
    }

    public Integer getMomlength() {
        return momlength;
    }

    public void setMomlength(Integer momlength) {
        this.momlength = momlength;
    }

    public Integer getNextLength() {
        return nextLength;
    }

    public void setNextLength(Integer nextLength) {
        this.nextLength = nextLength;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

}
