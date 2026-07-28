package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class ComponentGroupVo {
    /**
     * 零件+批次号
     */
    private String componentNameAndBatchNo;
    /**
     * 派工单分组
     */
    private List<QpmDoQtVo> qpmDoQts;
}
