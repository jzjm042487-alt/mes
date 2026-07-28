package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

/**
 * 通球直径
 *
 * @author guozy
 */
@Data
public class WeldModelConfigParam {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 所属部件guid
     */
    private String ssbjguid;
    /**
     * 焊缝比例配置ids
     */
    private String weldModelConfigIds;



}
