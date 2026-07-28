package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

public class PfDetailResp implements Serializable {

    /**
     * id
     */
    private String id;
    /**
     * 工号
     */
    private String MomJobNumber;
    /**
     * 部件图号
     */
    private String MomPartDrawingNo;
    /**
     * 零件图号
     */
    private String MomComponentDrawingNo;
    /**
     * 长度
     */
    private BigDecimal MomBlankingLength;
    /**
     * 数量
     */
    private BigDecimal MomRootNumber;
    /**
     * 审批状态 0-待审批 1-已审批
     */
    private String MomApproveStatus;

    /**
     * 排料员
     */
    private String createdby;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMomJobNumber() {
        return MomJobNumber;
    }

    public void setMomJobNumber(String momJobNumber) {
        MomJobNumber = momJobNumber;
    }

    public String getMomPartDrawingNo() {
        return MomPartDrawingNo;
    }

    public void setMomPartDrawingNo(String momPartDrawingNo) {
        MomPartDrawingNo = momPartDrawingNo;
    }

    public String getMomComponentDrawingNo() {
        return MomComponentDrawingNo;
    }

    public void setMomComponentDrawingNo(String momComponentDrawingNo) {
        MomComponentDrawingNo = momComponentDrawingNo;
    }

    public BigDecimal getMomBlankingLength() {
        return MomBlankingLength;
    }

    public void setMomBlankingLength(BigDecimal momBlankingLength) {
        MomBlankingLength = momBlankingLength;
    }

    public BigDecimal getMomRootNumber() {
        return MomRootNumber;
    }

    public void setMomRootNumber(BigDecimal momRootNumber) {
        MomRootNumber = momRootNumber;
    }

    public String getMomApproveStatus() {
        return MomApproveStatus;
    }

    public void setMomApproveStatus(String momApproveStatus) {
        MomApproveStatus = momApproveStatus;
    }


    public String getCreatedby() {
        return createdby;
    }

    public void setCreatedby(String createdby) {
        this.createdby = createdby;
    }

    public PfDetailResp() {
    }

}
