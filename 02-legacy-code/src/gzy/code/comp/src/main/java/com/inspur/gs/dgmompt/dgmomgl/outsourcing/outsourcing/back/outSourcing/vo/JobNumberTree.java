package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.*;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class JobNumberTree {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 部件图号集合
     */
    @TypeConversion(query = @Query(association = @Association(propertyType = PropertyType.COLLECTION))
    )
    private List<PartsDrawingNumberTree> childrens;
}
