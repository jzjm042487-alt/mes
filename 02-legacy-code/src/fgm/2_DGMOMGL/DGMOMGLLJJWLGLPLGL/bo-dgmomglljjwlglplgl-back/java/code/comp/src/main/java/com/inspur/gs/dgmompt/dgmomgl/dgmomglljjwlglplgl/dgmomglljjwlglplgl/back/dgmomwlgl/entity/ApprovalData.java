package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/8/1$
 * @see
 */
@Data
public class ApprovalData {
    private String id;//排料明细表id
    private String pid;//拼法id
    private String mids;//拼法明细ids
    private String mompljlbid;//排料主表id
    private String batcompid;//分批id
    private BigDecimal nocount;//段数
    private String collectno;//集箱编号
    private String topseam;
    private BigDecimal totallength;//总长
    private String lengths;//段长
    private BigDecimal momtotalweight;
    private String momweights;
    private String drawtime;//绘制时间
    private ProcessTemplate tjprocessTemplate;
    private ProcessTemplate tsprocessTemplate;
    private String drawworker;//绘制人
    private String codes;
    /**
     * 左端
     */
    private String leftend;
    /**
     * 右端
     */
    private String rightend;
    /**
     * 备注
     */
    private String momnotes;
    /**
     * 是否合并下料
     */
    private String momishpxl;
    /**
     * 合并编制
     */
    private String mombhbzmxid1;
    /**
     * 编制号
     */
    private String mombhbzmxid;
    private String momcomponentdrawingno;
    private String momjobnumber;
    private String mompartdrawingno;
    private String material;
    private String spe;
    private String momcodenumber;
    private BigDecimal qty;
    private String momapprover;//审批人
    private String momapproverdate;//审批时间
    private String momtjtypes;//筒节类型
    private String momtypes;//焊缝类型
}
