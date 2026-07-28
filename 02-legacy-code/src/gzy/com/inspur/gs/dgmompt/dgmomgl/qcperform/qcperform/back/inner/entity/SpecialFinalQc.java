package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * 完工特殊检查dto
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class SpecialFinalQc {

    /**
     * id
     */
    private String id;
    /**
     * 质检任务id
     */
    private String weldQcTaskId;
    /**
     * 检查项
     */
    private String itemName;
    /**
     * 检查值(用户ID)
     */
    private String itemValue;
    /**
     * 用户名
     */
    private String userName;
}
