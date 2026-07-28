package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection;

import lombok.Data;

/**
 * @author guozy
 * @title: Hk
 * @projectName code
 * @Description TODO
 * @date 2023年12月28日 11:33
 */
@Data
public class Hk {
    /**
     * 工段计划ID
     */
    private String id;
    /**
     * 是否挖孔(0:否,1:是)
     */
    private String holeDigging;
    /**
     * 是否对接(0:否,1:是)
     */
    private String buttJoint;
    /**
     * 挖孔数
     */
    private Integer holeDiggingNum = 0;
    /**
     * 对接数
     */
    private Integer buttJointNum = 0;
    /**
     * 总焊口数
     */
    private Integer weldingJointTotalNum = 0;
}
