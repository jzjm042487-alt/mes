package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: ProceduresProportion
 * @projectName code
 * @Description TODO
 * @date 2023年11月02日 15:01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProceduresProportion {
    public ProceduresProportion(String columnName) {
        this.columnName = columnName;
    }
    /**
     * 列名
     */
    private String columnName;
    /**
     * ID
     */
    private String procedureId;
    /**
     * 名称
     */
    private String procedureName;
    /**
     * 检验标准ID
     */
    private String standardId;
    /**
     * 派工单ID
     */
    private String dispatchId;
    /**
     * 检验标准名称
     */
    private String standardName;
    /**
     * 编码
     */
    private String procedureCode;
    /**
     * 比例
     */
    private Integer procedureSamplingProportion;
    /**
     * 是否可修改
     */
    private Boolean procedureEdit = true;

}
