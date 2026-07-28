package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author guozy
 * @title: PartOrder
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:00
 */
@Data
public class PartOrder {
    /**
     * 	创建人	Varchar(50)	是
     */
    private String createBy;

    /**
     * 	创建日期	datetime	是
     */
    private Date createTime;

    /**
     * 	车间编码	Varchar(50)	是
     */
    private String orgCode;

    /**
     * 	订单单号	Varchar(50)	是
     */
    private String orderNumber;

    /**
     * 	产品工号	Varchar(50)	是
     */
    private String productNumber;

    /**
     * 	部件号	Varchar(10)	是
     */
    private String componentNumber;

    /**
     * 	是否重点项目	Integer(50)	是
     */
    private Integer keynote = 0;

    /**
     * 	优先级	Integer(5)	是
     */
    private Integer priority = 9;

    /**
     * 	交付日期	datetime	是
     */
    private Date deliveryDate;

    /**
     * 	备注	Varchar(50)	否
     */
    private String notes;
    /**
     * 订单所需零件
     */
    private List<ComponentOrder> partsRequired;
}
