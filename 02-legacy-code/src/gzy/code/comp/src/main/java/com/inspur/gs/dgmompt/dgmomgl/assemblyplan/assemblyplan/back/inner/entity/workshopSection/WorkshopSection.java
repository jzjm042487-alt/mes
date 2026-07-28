package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: Hk
 * @projectName code
 * @Description TODO
 * @date 2023年12月28日 11:33
 */
@Data
public class WorkshopSection {
    /**
     * 工段计划ID
     */
    @TypeConversion(dataPropertyName = "ID")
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
     * 工段计划下发状态(0:未,1:已,2:完成)
     */
    private String issuedStatus;
    /**
     * 班组名称
     */
    private String workGroupNames;
    /**
     * 挖孔数
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer holeDiggingNum;
    /**
     * 对接数
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer buttJointNum;
    /**
     * 总焊口数
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer weldingJointTotalNum;
    /**
     * 总下发数
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer issuedNum;
}
