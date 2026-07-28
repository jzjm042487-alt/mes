package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "MOM_HONGBEI_RULE_TEMP")
public class MomHongbeiRuleTemp {
    private static final long serialVersionUID = 1L;

    /**
     * 标准烘焙温度
     */
    private Double STANDARD_TEMPERATURE;

    /**
     * 焊材烘焙下限时间（分）
     */
    private Double HONGBEI_LOWER_LIMIT_TIME;

    /**
     * 创建时间
     */
    private Date CREATETIME;

    /**
     * 修改人
     */
    private String MODIFYUSER;

    /**
     * 有效期（天）
     */
    private Double EFFECTIVE_TIME;

    /**
     * 所属工厂
     */
    private String FACTORY;

    /**
     * 数据状态
     */
    private Double STATUS;

    /**
     * 下限烘焙温度
     */
    private Double LOWER_LIMIT_TEMPERATURE;

    /**
     * 焊材出库时长限制（时）
     */
    private Double OUT_STOCK_TIME_LIMIT;

    /**
     * 备注
     */
    private String REMARK;

    /**
     * 创建人
     */
    private String CREATEUSER;

    /**
     * 焊材材质
     */
    private String HANCAI_MATERIAL;

    /**
     * 上限烘焙温度
     */
    private Double UPPER_LIMIT_TEMPERATURE;

    /**
     * 焊材名称
     */
    private String HANCAI_NAME;

    /**
     * 所属公司
     */
    private String COMPID;

    /**
     * 焊材烘焙上限时间（分）
     */
    private Double HONGBEI_UPPER_LIMIT_TIME;

    /**
     * 修改时间
     */
    private Date MODIFYDATE;

    /**
     * 烘焙规则id
     */
    private String HONGBEI_ID;

}
