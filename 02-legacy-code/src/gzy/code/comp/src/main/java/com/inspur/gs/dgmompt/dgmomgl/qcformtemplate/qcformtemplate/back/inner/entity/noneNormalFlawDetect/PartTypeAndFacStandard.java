package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect;

import lombok.Data;

/**
 * @author guozy
 * @title: FlawDetectConfig
 * @projectName code
 * @Description 非探伤配置
 * @date 2024年06月25日 12:18
 */
@Data
public class PartTypeAndFacStandard {
    /**
     * 所属车间
     */
    private String workshopId;
    /**
     * 部件类型
     */
    private String partsTypeId;
    /**
     * 部件类型名称
     */
    private String partsTypeName;
    /**
     * 制造标准ID
     */
    private String facStandardId;
    /**
     * 制造标准名称
     */
    private String facStandardName;
    private String ssbjId;
}
