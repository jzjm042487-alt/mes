package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/6/14$
 * @see
 */
@Data
public class ScanCode103 {
   private String ID;
   private String MOMJOBNUMBER;//工号
   private String MOMCOMPONENTDRAWINGNO;//部件图号
   private String MOMPARTDRAWINGNUMBER;//零件图号
   private String MOMTUBECOILCODE;//条码
   private String EXTENSIONTYPE;//接长形式
   private String MOMCREATEEDIT_CREATEDON;//报工时间
   private String MOMCREATEEDIT_CREATEDBY;//报工人
   private String MOMPRODUCTIONLINE;//生产产线
   private BigDecimal MOMWELDNUMBER;//焊口数
   private String MOMPASSBALLSTATUS; //通球状态
   private List<Flawdetection> flawdetections;
}
