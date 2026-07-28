package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: IssuesOrder
 * @projectName code
 * @Description TODO
 * @date 2023年11月06日 10:31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssuesOrder {
    private String idR;
    private String momProjectName;
    private String momJobNumber;
    private String momPartsDrawingNumber;
    private String momPartsDrawingName;
    private String momWorkshopld;
    private int momPlanQty;
}
