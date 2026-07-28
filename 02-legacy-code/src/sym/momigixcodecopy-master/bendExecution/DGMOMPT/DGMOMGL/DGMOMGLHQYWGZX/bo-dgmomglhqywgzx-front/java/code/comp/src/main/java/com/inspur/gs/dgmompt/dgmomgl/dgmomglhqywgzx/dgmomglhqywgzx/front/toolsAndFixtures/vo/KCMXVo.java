package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class KCMXVo {
    //库存明细id
    private String ID;
    //唯一编号
    private String MOMUNIQUENUMBER;
    //数量
    private BigDecimal MOMNUMBER;
    //出入库明细id
    private String CRKMXID;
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

}
