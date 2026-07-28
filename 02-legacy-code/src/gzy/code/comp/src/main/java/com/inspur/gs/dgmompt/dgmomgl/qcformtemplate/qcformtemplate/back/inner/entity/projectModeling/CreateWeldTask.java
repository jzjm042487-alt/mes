package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

/**
 * @author guozy
 * @date 2023年10月28日 10:55
 */
@Data
public class CreateWeldTask {
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
    /**
     * 探伤节点名称(如：热处理前 热处理后1、热处理后2、水压后)
     */
    private String weldNodeName;
    /**
     * 比例描述
     */
    private String samplingProportion;
}
