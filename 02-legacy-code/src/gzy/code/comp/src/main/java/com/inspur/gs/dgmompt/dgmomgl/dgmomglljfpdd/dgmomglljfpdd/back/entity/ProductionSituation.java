package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: Materials
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:01
 */
@Data
public class ProductionSituation {
    /**
     * 	材料直径	double(50)
     */
    private Double materialDiameter;

    /**
     * 	材料壁厚	double(50)
     */
    private Double materialWallThickness;

    /**
     * 	材质	Varchar(50)
     */
    private String materialQuality;

    /**
     * 	产线ID	Varchar(50)
     */
    private String lineId;

    /**
     * 	长度	Integer(10)
     */
    private Integer lineLength;

    /**
     * 	切料长度	Integer(10)
     */
    private Integer outtingLength;

    /**
     * 	弯管半径	Varchar(50)
     */
    private String bendRadius;

}
