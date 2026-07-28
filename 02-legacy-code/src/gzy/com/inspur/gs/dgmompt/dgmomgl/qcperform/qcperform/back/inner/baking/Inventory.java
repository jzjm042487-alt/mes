package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存
 * @date 2024年04月09日 20:08
 */
@Data
public class Inventory {
    /**
     * 库存ID
     */
    private String inventoryId;
    /**
     * 是否可下发(0:可烘焙,1:不能烘焙)
     */
    private String hasGrant;
    /**
     * 基础数据ID
     */
    private String materialId;
    private String materialName;
    /**
     * 牌号
     */
    private String brand;

    /**
     * 规格
     */
    private String spec;

    /**
     * 检验编码
     */
    private String inspectCode;

    /**
     * 是否专用
     */
    private String dedicated;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 仓库
     */
    private String wareHouseName;
    /**
     * 库区
     */
    private String reservoirAreaName;
    /**
     * 货位
     */
    private String goodsLocationName;
    /**
     * 烘焙次数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer bakingFrequency;
    /**
     * 库存量
     */
    private BigDecimal inventoryNum;

    @LcpIgnore
    @TypeConversion(ignore = true)
    private Pagination pagination;

}
