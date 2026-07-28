package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2024/6/14$
 * @see
 */
@Data
public class ScanCode {

   private String MOMTUBECOILTAILCODE;//头码
   private String MOMTUBECOILTOPCODE;//尾码
   private String MOMJOBNUMBER;//工号
   private String MOMCOMPONENTDRAWINGNO;//部件图号
   private String MOMPARTDRAWINGNUMBER;//零件图号
   private String MOMNONUMBER;//no号
   private String MOMNOS;//连续段号
   private String MOMCREATEEDIT_CREATEDON;//机焊时间
   private String MOMCREATEEDIT_CREATEDBY;//机焊报工人
   private String MOMMATERIALFORM;
   private String MOMMATERIALSTATE;//使用状态
   private String WORKERS;//弯管人
   private String WORKERTIME; //弯管时间
   private String MOMISFULLTURN;//焊接方式
}
