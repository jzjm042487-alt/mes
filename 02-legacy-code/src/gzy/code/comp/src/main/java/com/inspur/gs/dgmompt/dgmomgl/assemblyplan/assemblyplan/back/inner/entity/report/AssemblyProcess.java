package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyProcess
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyProcess {
    /**
     * ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 工序组名称
     */
    private String processGroupName;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer processSerialNumber;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date reportTime;
    private String batchOrderId;
    private String reporterName;
    /**
     * 工序组编码
     */
    private String processGroupCode;
    /**
     * 工序名称(多个)
     */
    private String processName;
    /**
     * 工序编码(多个)
     */
    private String processCode;
    /**
     * 派工单ID(多个)
     */
    private String dispatchOrderId;
    /**
     * 派工单明细ID(多个)
     */
    private String dodId;
    /**
     * 是否完工(0:否,1:是)
     */
    private String hasFinishReport = "0";
    /**
     * 装配计划批次号ID
     */
    private String assemblyBatchNoId;
    /**
     * 工序组报工(0:否,1:是)
     */
    private String processGroupReport = "1";
}
