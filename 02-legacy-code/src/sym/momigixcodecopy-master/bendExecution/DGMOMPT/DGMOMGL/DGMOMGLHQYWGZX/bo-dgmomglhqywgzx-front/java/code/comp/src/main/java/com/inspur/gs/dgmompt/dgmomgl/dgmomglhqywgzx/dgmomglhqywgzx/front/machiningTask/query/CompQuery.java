package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 机加零件查询
 *
 * @Title: CompQuery.java
 * @Description:
 * @author: sym
 * @date: 2025/12/16 14:35
 */
@Data
public class CompQuery {

    //部件图号
    @NotNull
    private String assemblyDrawingNo;
    //零件图号
    private String partDrawingNo;
    //零件类别
    private String partCategory;
}
