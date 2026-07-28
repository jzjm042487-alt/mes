package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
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
public class TubeStatisticsPage {
    /**
     * 工段计划统计
     */
    private List<TubeStatistics> tubeStatistics;
    /**
     * 分页
     */
    @TypeConversion(ignore = true)
    private Pagination pagination;
}
