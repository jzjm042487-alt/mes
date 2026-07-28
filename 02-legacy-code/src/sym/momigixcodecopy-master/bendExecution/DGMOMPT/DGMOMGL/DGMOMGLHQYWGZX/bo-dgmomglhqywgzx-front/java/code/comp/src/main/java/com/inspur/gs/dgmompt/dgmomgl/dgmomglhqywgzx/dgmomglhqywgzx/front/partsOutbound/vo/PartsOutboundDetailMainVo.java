package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.TypeConversion;

import java.util.Date;
import java.util.List;

/**
 * @Author sym
 * @Date 2024:01:03 18:18:38
 **/
public class PartsOutboundDetailMainVo {
    //id
    private String ID;
    //出库单据编号
    private String MOMOUTCODE;
    //单据时间
    @TypeConversion(source = Date.class ,target = String.class,conversionRule = @ConversionRule(type = "date",regular = "yyyy-MM-dd HH:mm:ss"))
    private String MOMDOCUMENTTIME;
    //工号
    private String MOMJOBNUMBER;
    //部件图号
    private String MOMPARTSDRAWINGNUMBER;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //单据状态
    private String MOMDOCUMENTSTATE;
    //申请人
    private String NAME_CHS;
    //班组
    private String MOMTEAMNAME;
    //班组id
    private String TEAMID;
    //生产订单id
    private String PRODUCTIONORDERID;

    private List<PartsOutboundDetailChildVo> detailChildVos;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMOUTCODE() {
        return MOMOUTCODE;
    }

    public void setMOMOUTCODE(String MOMOUTCODE) {
        this.MOMOUTCODE = MOMOUTCODE;
    }

    public String getMOMDOCUMENTTIME() {
        return MOMDOCUMENTTIME;
    }

    public void setMOMDOCUMENTTIME(String MOMDOCUMENTTIME) {
        this.MOMDOCUMENTTIME = MOMDOCUMENTTIME;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

    public String getMOMDOCUMENTSTATE() {
        return MOMDOCUMENTSTATE;
    }

    public void setMOMDOCUMENTSTATE(String MOMDOCUMENTSTATE) {
        this.MOMDOCUMENTSTATE = MOMDOCUMENTSTATE;
    }

    public String getNAME_CHS() {
        return NAME_CHS;
    }

    public void setNAME_CHS(String NAME_CHS) {
        this.NAME_CHS = NAME_CHS;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getTEAMID() {
        return TEAMID;
    }

    public void setTEAMID(String TEAMID) {
        this.TEAMID = TEAMID;
    }

    public String getPRODUCTIONORDERID() {
        return PRODUCTIONORDERID;
    }

    public void setPRODUCTIONORDERID(String PRODUCTIONORDERID) {
        this.PRODUCTIONORDERID = PRODUCTIONORDERID;
    }

    public List<PartsOutboundDetailChildVo> getDetailChildVos() {
        return detailChildVos;
    }

    public void setDetailChildVos(List<PartsOutboundDetailChildVo> detailChildVos) {
        this.detailChildVos = detailChildVos;
    }
}
