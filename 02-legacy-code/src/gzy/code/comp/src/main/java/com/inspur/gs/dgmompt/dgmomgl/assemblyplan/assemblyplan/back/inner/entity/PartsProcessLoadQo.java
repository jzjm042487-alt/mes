package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @projectName code
 * @date 2023年11月14日 14:38
 */
@Data
public class PartsProcessLoadQo {
    /**
     * 开始时间
     */
    private Date beginDate ;
    /**
     * 结束时间
     */
    private Date endDate;
    /**
     * 工序名称
     */
    private String processName;
}
