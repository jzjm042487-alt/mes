package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name KCDataVo
 * @title null.java
 * @Date 2024:08:02 16:43:48
 **/
@Data
public class KCDataVo {
    //基础数据ID
    private String JID;
    //工具编码
    private String MOMMATERIALCODE;
    //工具名称
    private String MOMMATERIALNAME;
    //工具类型
    private String MOMMATERIALTYPE;
    //模型号
    private String MOMMODELNUMBER;
    //规格
    private String MOMSPECIFICATION;
    //分类
    private String MOMTYPE;
    //单位
    private String MOMUNIT;
    //库存
    private BigDecimal MOMPHYSICALINVENTORY;
    //货位ID
    private String HWID;
    //货位
    private String MOMGOODSALLOCATION;
    //仓库ID
    private String MOMWAREHOUSEID;
    //库区ID
    private String MOMRESERVOIRAREAID;
    //库区名称
    private String MOMRESERVOIRAREANAME;
    //最新入库时间
    private String MOMZXRKDOCUMENTTIME;
    //最新入库数量
    private BigDecimal MOMZXRKNUMBER;
    //最新出库时间
    private String MOMZXCKDOCUMENTTIME;
    //最新出库数量
    private BigDecimal MOMZXCKNUMBER;
    //库存ID
    private String KID;
    //经手人
    private String LASTCHANGEDBY;
    //类型（0：工具工装 1：劳保）
    private String MOMTYPENEW;
    //待发放数量
    private BigDecimal DISTRIBUTEDNUMBER;
    //累计入库
    private BigDecimal MOMLJRKNUMBER;
    //累计出库
    private BigDecimal MOMLJCKNUMBER;
    //库存预警值
    private BigDecimal MOMINVENTORYALERT;
}
