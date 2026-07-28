package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @date 2023年11月13日 19:27
 */
@Data
public class ReportRecordVo {
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 报工量
     */
    private String reportQty;
    /**
     * 报工量
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date reportDate;
    /**
     * 用户名
     */
    private String userName;
}
