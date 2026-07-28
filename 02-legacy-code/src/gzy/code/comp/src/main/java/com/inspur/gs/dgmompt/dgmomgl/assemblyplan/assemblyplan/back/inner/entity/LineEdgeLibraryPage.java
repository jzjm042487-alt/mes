package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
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
public class LineEdgeLibraryPage {
    /**
     * 条码集合
     */
    private List<LineEdgeLibrary> lineEdgeLibraries;
    /**
     * 分页参数
     */
    private Pagination pagination;
}
