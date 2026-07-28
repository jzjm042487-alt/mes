package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

@Data
public class CompDrawingDto extends QueryParamsParentDTO {
    //零件图号
    private String compDrawing;
    //零件名称
    private String compName;
}
