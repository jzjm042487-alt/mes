package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class SpecialFinalQcValueDto {
    /**
     * 检查项
     */
    private String itemName;
    /**
     * 检查值(用户id)
     */
    private String itemValue;

}
