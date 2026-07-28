package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

/**
 * 待升版订单列表
 * @author guozy
 * @title: UpGradedOrder
 * @date 2025年04月02日 15:44
 */
@Data
public class UpGradedOrder {
    /**
     * 部件订单ID
     */
    private String orderId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 计划时间
     */
    private String projectPlanDate;
    /**
     * 数据来源
     */
    private String sourceData;
    /**
     * 原始版本
     */
    private String originalVersion;
    /**
     * 当前版本
     */
    private String curVersion;

    public String getCurVersion() {
        return StringUtils.isBlank(curVersion) ? originalVersion : curVersion;
    }

    /**
     * 版本详情列表
     */
    private List<VersionDetails> versionDetailsList;

    public String getSourceData() {
        return StringUtils.isBlank(sourceData) ? "T5" : sourceData;
    }
}
