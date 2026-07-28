package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: IncomingInventoryCapacity
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:01
 */
@Data
public class IncomingInventoryCapacity {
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
     * 	长度	double(10)
     */
    private Double length;

    /**
     * 	根数	Integer(10)
     */
    private Integer piecesNumber;

    /**
     * 	库存类型（线边库,立库）	Integer(50)
     */
    private Integer stockType;

}
