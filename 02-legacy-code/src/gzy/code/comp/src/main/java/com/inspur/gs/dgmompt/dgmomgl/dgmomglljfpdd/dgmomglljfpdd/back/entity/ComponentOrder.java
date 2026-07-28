package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.util.Arrays;
import java.util.List;

/**
 * @author guozy
 * @title: PartOrder
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:00
 */
@Data
public class ComponentOrder {

    /**
     * 	车间编码	Varchar(50)	是
     */
    @JSONField(serialize = false)
    private String orgCode;
    /**
     * 	订单单号	Varchar(50)	是
     */
    @JSONField(serialize = false)
    private String orderNumber;
    /**
     * 	产品工号	Varchar(50)	是
     */
    @JSONField(serialize = false)
    private String productNumber;
    /**
     * 	部件号	Varchar(10)	是
     */
    @JSONField(serialize = false)
    private String componentNumber;


    /**  -----------------
     * 	零件图号	Varchar(50)
     */
    private String partDrawingNumber;
    /**
     * 	是否紧急插单	Integer(50)
     */
    private Integer emergencyOrderInsertion = 0;
    /**
     * 	零件订单号 零件订单分批ID	Varchar(50)
     */
    private String partsOrderCode;
    /**
     * (使用APS 临时数据)	零件使用工序id	List
     */
    private List<String> procedureJsonList;

    /**
     * 	材料直径	double(50)
     */
    @TypeConversion(source = String.class,target = Double.class)
    private Double materialDiameter;
    /**
     * 	材料壁厚	double(50)
     */
    @TypeConversion(source = String.class,target = Double.class)
    private Double materialWallThickness;
    /**
     * 	零件类型	Int 0：长管 2：大管 1：短管(输入参数)
     */
    private Integer pipelineType;
    /**
     * 	材质	Varchar(50)
     */
    private String materialQuality;
    /**
     * 	零件类型
     */
    @JSONField(serialize = false)
    private String pipelineTypeStr;
    /**
     * 	零件需要数量	Integer(10)
     */
    private Integer quantityRequired;
    /**
     * 	展开长度	Integer(10)
     */
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer length;
    /**
     * 	弯管半径	Varchar(10)
     */
    private String bendRadius;
    /**
     * 	产线ID	Varchar(255)
     */
    private String lineId;
    /**
     * 	弯管数量	Integer(10)
     */
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer bendNumber;
    /**
     * 	落料长度	Integer(10)
     */
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer blankingLength;

}
