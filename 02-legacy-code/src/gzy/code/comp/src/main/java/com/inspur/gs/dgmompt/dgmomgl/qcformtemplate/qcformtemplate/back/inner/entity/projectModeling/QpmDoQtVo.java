package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: ProjectModeling
 * @projectName code
 * @Description 部件质检建模关联-派工单-质检模板(子)
 * @date 2023年10月19日 16:41
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QpmDoQtVo {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 工序序号
     */
    private String serialNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 工序编码
     */
    private String processCode;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 质检点类型 0:H/1:W
     */
    private String qcPointType;
    /**
     * 是否匹配(0:未匹配;1:匹配)
     */
    private String hasMatch;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 专检质检表单id
     */
    private String specialQcTemplateId;
    /**
     * 互检质检表单id
     */
    private String mutualQcTemplateId;
    /**
     * 抽检质检表单id
     */
    private String spotQcTemplateId;
    /**
     * 自检质检表单id
     */
    private String selfQcTemplateId;
    /**
     * 首检质检表单id
     */
    private String firstQcTemplateId;

    /**
     * 部件质检建模关联(主)ID
     */
    private String qcProjectModelId;
    /**
     * 流程号
     */
    private String codeNumber;

}
