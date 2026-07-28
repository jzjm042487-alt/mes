package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class TubeStatisticsQo {
    /**
     * 班组ID
     */
    private String teamId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 年度
     */
    private String planYear;
    /**
     * 月度(多个)
     */
    private List<String> planMonthly;

    @LcpIgnore
    @TypeConversion(ignore = true)
    private Pagination pagination;

}
