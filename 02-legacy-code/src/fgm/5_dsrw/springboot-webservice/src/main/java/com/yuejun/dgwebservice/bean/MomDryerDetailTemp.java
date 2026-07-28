package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author LJ
 * @date 2023-6-19$
 * @see
 */
@Data
@TableName(value = "MOM_DRYER_DETAIL_TEMP")
public class MomDryerDetailTemp {
    private static final long serialVersionUID = 1L;

    /**
     * 条码
     */
    private String BARCODE;

    /**
     * null
     */
    private Date CREATETIME;

    /**
     * 格号
     */
    private String GRID;

    /**
     * null
     */
    private String MODIFYUSER;

    /**
     * 烘机明细id
     */
    private String DRYER_DETAIL_ID;

    /**
     * 层号
     */
    private String LAYER;

    /**
     * null
     */
    private Double STATUS;

    /**
     * 烘机id
     */
    private String DRYER_ID;

    /**
     * null
     */
    private String CREATEUSER;

    /**
     * 烘培量
     */
    private Float DRYERNUM;

    /**
     * null
     */
    private String COMPID;

    /**
     * null
     */
    private Date MODIFYDATE;

    /**
     * 位置(0:上 1:中 2:下)
     */
    private String LOCATION;
}
