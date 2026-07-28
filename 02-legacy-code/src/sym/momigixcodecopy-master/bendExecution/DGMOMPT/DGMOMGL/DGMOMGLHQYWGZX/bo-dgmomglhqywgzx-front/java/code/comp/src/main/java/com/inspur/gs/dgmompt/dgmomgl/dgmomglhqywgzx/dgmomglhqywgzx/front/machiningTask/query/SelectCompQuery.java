package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query;

import lombok.Data;

@Data
public class SelectCompQuery {
    //部件图号
    private String partNumber;
    //零件图号
    private String compNumber;
    //工艺路线
    private String routeLine;
}
