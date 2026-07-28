package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;

/**
 * @author fgm
 * @create 2023-01-11 9:26
 * 资料齐套
 */
@TableName(value = "MOM_PARTPLAN_DATA_SET")
public class DataSet extends BasePL {

    private String COMPID;
    /**
     * 主键id(资料齐套记录ID)
     */
    private String DATA_SET_ID;
    /**
     * 资料齐套类型
     */
    private String TYPE;
    /**
     * 资料齐套消息
     */
    private String MESSAGE;
    /**
     * 部件图号
     */
    private String PARTDRAWNUM;
    /**
     * 资料齐套节点
     */
    private String NODNAME;
    /**
     * 节点完成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date NODECOMPLETIONTIME;

    public String getCOMPID() {
        return COMPID;
    }

    public void setCOMPID(String COMPID) {
        this.COMPID = COMPID;
    }

    public String getDATA_SET_ID() {
        return DATA_SET_ID;
    }

    public void setDATA_SET_ID(String DATA_SET_ID) {
        this.DATA_SET_ID = DATA_SET_ID;
    }

    public String getTYPE() {
        return TYPE;
    }

    public void setTYPE(String TYPE) {
        this.TYPE = TYPE;
    }

    public String getMESSAGE() {
        return MESSAGE;
    }

    public void setMESSAGE(String MESSAGE) {
        this.MESSAGE = MESSAGE;
    }

    public String getPARTDRAWNUM() {
        return PARTDRAWNUM;
    }

    public void setPARTDRAWNUM(String PARTDRAWNUM) {
        this.PARTDRAWNUM = PARTDRAWNUM;
    }

    public String getNODNAME() {
        return NODNAME;
    }

    public void setNODNAME(String NODNAME) {
        this.NODNAME = NODNAME;
    }

    public Date getNODECOMPLETIONTIME() {
        return NODECOMPLETIONTIME;
    }

    public void setNODECOMPLETIONTIME(Date NODECOMPLETIONTIME) {
        this.NODECOMPLETIONTIME = NODECOMPLETIONTIME;
    }
}
