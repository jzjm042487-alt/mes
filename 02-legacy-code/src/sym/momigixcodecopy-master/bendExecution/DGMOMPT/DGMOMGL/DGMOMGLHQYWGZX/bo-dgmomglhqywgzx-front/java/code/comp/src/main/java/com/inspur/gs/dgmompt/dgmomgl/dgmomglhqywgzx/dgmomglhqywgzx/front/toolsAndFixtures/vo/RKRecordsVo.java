package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name RKRecordsVo
 * @title null.java
 * @Date 2025:05:06 10:10:21
 **/

@Data
public class RKRecordsVo {
    //明细id
    private  String  ID;
    //单据编码
    private  String  momCodeNumber;
    //仓库名称
    private  String  MOMWAREHOUSENAME;
    //单据类型
    private  String  MomDocumentType;
    //单据时间
    private  String  MomDocumentTime;
    //物料编码
    private  String  MomMaterialCode;
    //物料名称
    private  String  MomMaterialName;
    //物料类型
    private  String  MomMaterialType;
    //模型号
    private  String  MomModelNumber;
    //规格
    private  String  MomSpecification;
    //单位
    private  String  MOMUNIT;
    //物料分类
    private  String  MomType;
    //入库数量
    private BigDecimal MomNumber;
    //备注
    private  String  MOMNOTES;
    //统一编号
    private  String  MOMUNIQUENUMBER;
}
