package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @projectName code
 * @date 2023年11月14日 14:38
 */
@Data
public class PartsProcessLoadSubVo {
    /**
     * 开始时间
     */
    private Date currentDate;
    /**
     * 负荷时间
     */
    private Integer loadTime;
    /**
     * 负荷量
     */
    private Integer loadCapacity;
}
