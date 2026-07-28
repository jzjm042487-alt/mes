package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * 通球直径录入
 *
 * @author guozy
 */
@Data
public class BallDiameterTypeIn {
    /**
     * 通球检查Id
     */
    private String ballDiameterQcId;
    /**
     * 通球检查详情Id(多个)
     */
    private List<String> bdQcDetailIds;
    /**
     * 管圈直径录入详情
     */
    private List<BdTypeInDetail> bdTypeInDetails;

}
