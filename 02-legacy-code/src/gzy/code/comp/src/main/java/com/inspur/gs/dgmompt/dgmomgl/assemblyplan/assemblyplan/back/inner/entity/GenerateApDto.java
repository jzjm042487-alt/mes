package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchDetail
 * @projectName code
 * @Description TODO
 * @date 2023年09月16日 17:57
 */
@Data
public class GenerateApDto {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;

    /**
     * 产线ID
     */
    private String lineId = "76b54625-f9dd-4d27-bba6-7a2187365a8b";
    /**
     * 产线名称
     */
    private String lineName = "102车间3跨装配线";
    /**
     * 开始日期(yyyy-MM-dd)
     */
    private Date beginDate = Date.from(LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
    /**
     * 结束日期(yyyy-MM-dd)
     */
    private Date endDate = Date.from(LocalDate.now().plusDays(2).atStartOfDay(ZoneId.systemDefault()).toInstant());
}
