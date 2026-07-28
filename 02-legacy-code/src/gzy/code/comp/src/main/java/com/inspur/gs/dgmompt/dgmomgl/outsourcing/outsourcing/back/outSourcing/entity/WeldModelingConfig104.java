package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;

/**
 * @author guozy
 * @date 2023年11月10日 10:43
 */
@Data
public class WeldModelingConfig104 {
    /**
     * id
     */
    private String id;

    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 母材名称
     */
    private String pName;
    /**
     * 子材名称
     */
    private String sName;
    private String caftFileNos;
    /**
     * 焊接方法
     */
    private String weldMethod;
    /**
     * 坡口形式
     */
    private String pkxs;

    /**
     * 焊缝编号
     */
    private String weldNo;
    private String weldNos;

    /**
     * 母材图号
     */
    private String pDrawing;

    /**
     * 母材材质
     */
    private String pMrl;

    /**
     * 母材规格
     */
    private String pSpec;

    /**
     * 子材图号
     */
    private String sDrawing;

    /**
     * 子材材质
     */
    private String sMrl;

    /**
     * 子材规格
     */
    private String sSpec;

    /**
     * 焊缝数量
     */
    @TypeConversion(query = @Query(target = Integer.class, source = BigDecimal.class))
    private Integer weldsNumber;
    private BigDecimal momlength;
    /**
     * 焊缝类型
     */
    private String weldTypeName;
    /**
     * 母材序号
     */
    private String pSeqNo;
    /**
     * 子材序号
     */
    private String sSeqNo;
    /**
     * 焊缝内容
     */
    private String weldContext;
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
    /**
     * 热处理前比例配置
     */
    private String beforeHtDesc;
    /**
     * 热处理后1比例配置
     */
    private String afterHt1Desc;
    /**
     * 热处理后2比例配置
     */
    private String afterHt2Desc;
    /**
     * 热处理后3比例配置
     */
    private String afterHt3Desc;
    /**
     * 热处理后4比例配置
     */
    private String afterHt4Desc;
    /**
     * 热处理后5比例配置
     */
    private String afterHt5Desc;
    /**
     * 水压后比例配置
     */
    private String afterWpDesc;

    /**
     * 热处理前json
     */
    private String beforeHtDescJson;
    /**
     * 热处理后1json
     */
    private String afterHt1DescJson;
    /**
     * 热处理后2json
     */
    private String afterHt2DescJson;
    /**
     * 热处理后3json
     */
    private String afterHt3DescJson;
    /**
     * 热处理后4json
     */
    private String afterHt4DescJson;
    /**
     * 热处理后5json
     */
    private String afterHt5DescJson;
    /**
     * 水压后json
     */
    private String afterWpDescJson;

    public String getWeldContext() {
        if (StringUtils.isNotEmpty(weldContext)) {
            return weldContext;
        } else {
            return (StringUtils.isNotEmpty(pName) ? pName : "") + "-" + (StringUtils.isNotEmpty(sName) ? sName : "");
        }
    }
}
