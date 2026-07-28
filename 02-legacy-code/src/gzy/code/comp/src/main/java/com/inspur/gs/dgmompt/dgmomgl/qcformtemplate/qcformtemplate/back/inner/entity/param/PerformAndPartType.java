package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.param;

import lombok.Data;

/**
 * @author guozy
 * @title: PerformAndPartType
 * @projectName code
 * @date 2023年10月04日 11:30
 */
@Data
public class PerformAndPartType {
    /**
     * 执行类型(1:检查,2:探伤,3:生产,4:缺陷,5:评片)
     */
    private String performType;
    /**
     * 部件类型IDS,多个用逗号隔开
     */
    private String partTypeIds;

}
