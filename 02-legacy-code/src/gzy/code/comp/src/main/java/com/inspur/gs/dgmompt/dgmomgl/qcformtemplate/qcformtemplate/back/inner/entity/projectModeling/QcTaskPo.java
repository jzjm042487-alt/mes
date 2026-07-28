package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.Data;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class QcTaskPo {
    private String jobNumber;
    private String projectName;
    private String partTypeName;
    private String partDrawingNumber;
    private String partDrawingName;
    private String batchNo;
    private String componentDrawingNumber;
    private String componentDrawingName;
    private String qcStandardId;
    private String qcStandardName;
    private String qcFormTemplateName;
    private String inspectTemlateId;
    private String processContent;
    private String taskId;
}
