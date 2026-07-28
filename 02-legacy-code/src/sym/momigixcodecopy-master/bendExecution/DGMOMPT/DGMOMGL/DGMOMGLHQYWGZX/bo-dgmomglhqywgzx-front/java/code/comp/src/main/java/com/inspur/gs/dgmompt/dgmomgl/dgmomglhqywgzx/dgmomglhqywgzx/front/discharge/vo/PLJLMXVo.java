package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name PLJLMXVo
 * @title null.java
 * @Date 2024:12:06 11:01:28
 **/
@Data
public class PLJLMXVo {

    //明细ID
   private String  ID;
   //工号
   private String  MOMJOBNUMBER;
   //部件号
   private String  MOMPARTDRAWINGNO;
   //零件分批ID
   private String  MOMCOMPONENTBATCHID;
   //零件图号
   private String  MOMCOMPONENTDRAWINGNO;
   //材质
   private String  MOMMATERIAL;
   //规格
   private String  MOMSPECIFICATION;
   //筒节编号
   private String  MOMTUBESECTIONNUMBER;
   //纵缝数量
   private BigDecimal ZFNUMBER;
   //宽度
   private BigDecimal  MOMWIDTH;
   //长度
   private BigDecimal  MOMLENGTH;
   //零件ID
   private String LJID;
   //零件图号
   private String DRAWING;
   //零件名称
   private String COMPNAME;
   //材质
   private String MRL;
   //壁厚
   private String WALLTHICK;
   //外径
   private String DIAMETER;
   //单重
   private String SINGLEWEIGHT;
   //零件类别
   private String LJLB;
   // 筒节长度 (右侧长度)
   private BigDecimal MOMRIGHTTUBELEN;
   // 锥节宽度
   private BigDecimal MOMCONEJOINTWIDTH;
}
