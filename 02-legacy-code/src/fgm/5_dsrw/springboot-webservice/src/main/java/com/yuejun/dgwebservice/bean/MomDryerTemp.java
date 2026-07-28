package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author LJ
 * @date $
 * @see
 */
@Data
@TableName(value = "MOM_DRYER_TEMP")
public class MomDryerTemp {
    private static final long serialVersionUID = 1L;

    /**
     * 烘机名称
     */
    private String DRYER_NAME;

    /**
     * 烘机id
     */
    @TableId(value = "DRYER_ID",type = IdType.AUTO)
    private String DRYER_ID;

    /**
     * null
     */
    private Double STATUS;

    /**
     * 备注
     */
    private String REMARK;

    /**
     * null
     */
    private String CREATEUSER;

    /**
     * 烘机状态（0-空闲、1-烘焙中,2-停炉中）
     */
    private Double DRYERSTATUS;

    /**
     * 场所ID
     */
    private String WORKGROUP;

    /**
     * 烘机编码
     */
    private String DRYER_CODE;

    /**
     * null
     */
    private String COMPID;

    /**
     * null
     */
    private Date MODIFYDATE;

    /**
     * 条码
     */
    private String BARCODE;

    /**
     * null
     */
    private Date CREATETIME;

    /**
     * null
     */
    private String MODIFYUSER;

    /**
     * 烘机类型（0-常规、1-核电、2-保温）
     */
    private Double DRYERTYPE;
}
