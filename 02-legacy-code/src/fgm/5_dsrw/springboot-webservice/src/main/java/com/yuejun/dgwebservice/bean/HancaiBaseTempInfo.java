package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "MOM_HANCAI_BASEINFOTEMP")
public class HancaiBaseTempInfo {
    private static final long serialVersionUID = 1L;

    /**
     * null
     */
    private Double SAFETY_STOCK_QTY;

    /**
     * null
     */
    private String FACTORY;

    /**
     * null
     */
    private Double STATUS;

    /**
     * null
     */
    private String HANCAI_SPEC;

    /**
     * null
     */
    private String CREATEUSER;

    /**
     * null
     */
    private String REMARK;

    /**
     * null
     */
    private String HANCAI_MATERIAL;

    /**
     * 核电最大烘焙次数
     */
    private Double HDMAXBAKECOUNT;

    /**
     * null
     */
    private String HANCAI_NAME;

    /**
     * null
     */
    @TableId(value = "HANCAIID",type = IdType.AUTO)
    private String HANCAIID;

    /**
     * null
     */
    private Double RECEIVE_QTY_LIMIT;

    /**
     * null
     */
    private String COMPID;
    /**
     * null
     */
    private String ISCOPY;

    /**
     * 是否是核电(0否;1是)
     */
    private Double NUCLEAR_POWER;

    /**
     * null
     */
    private Date MODIFYDATE;

    /**
     * null
     */
    private Date CREATETIME;

    /**
     * null
     */
    private String WUPIN_CODE;

    /**
     * null
     */
    private String MODIFYUSER;

    /**
     * 常规最大烘焙次数
     */
    private Double NORMALMAXBAKECOUNT;
}
