package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Materials
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:01
 */
@Data
public class Materials {
    /**
     * 	订单id列表
     */
    @JSONField(serialize = false)
    private String partOrderIds;
    /**
     * 	订单id列表
     */
    private List<String> orderIdList;
    /**
     * 	规格
     */
    @JSONField(serialize = false)
    private String spec;

    /**
     * 	识别码	Varchar(50)
     */
    private String identificationCode;

    /**
     * 	材料直径(mm)	double(50)
     */
    private Double materialDiameter;

    /**
     * 	材料壁厚(mm)	double(50)
     */
    private Double materialWallThickness;

    /**
     * 	材质	Varchar(50)
     */
    private String materialQuality;

    /**
     * 	材料长度	Integer(10)
     */
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer materialQualityLength;

    /**
     * 	材料根数	Integer(10)
     */
    @TypeConversion(source = String.class,target = Integer.class)
    private Integer materialNumber;

    /**
     * 	材料段（数组）	list
     */
    private List<String> paragraphList;
    /**
     * 	材料段（数组） str
     */
    @JSONField(serialize = false)
    private String paragraphStr;

}
