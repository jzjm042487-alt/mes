package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class JobNumberWeldVo {
    /**
     * 升版版本号
     */
    private String upGradedVersion;
    /**
     * 当前版本号
     */
    private String curVersion;
    /**
     * 新版的：所属部件guid
     */
    private String ssbjguid;
    private String MomWorkshopld;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 显示
     */
    private String label;
    /**
     * 子集
     */
    private List<TopPartsDrawingWeldVo> children;

    public String getLabel() {
        return this.jobNumber + "【"+ this.projectName +"】";
    }
}
