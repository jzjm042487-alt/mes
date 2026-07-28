package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.entity;

import com.alibaba.druid.VERSION;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/2/19$
 * @see
 */
@Data
public class SpectrumInspect {

  private String ID;// 主键
  private String MOMCHECKNO;// 检验编号
  private String MOMCOMPDRAWNO;//零件图号
  private String MOMCOMPDRAWNOP;//父级零件图号
  private String MOMCOMPID;//零件ID
  private String MOMCOMPNAME;//零件名称
  private String MOMCOMPORDERID;//零件订单id
  private String MOMCOMPORDERPID;//父级零件订单id
  private String MOMCREATEEDIT_CREATEDBY;//创建人
  private String MOMCREATEEDIT_CREATEDON;//创建时间
  private String MOMCREATEEDIT_LASTCHANGEDBY;//最后修改人
  private String MOMCREATEEDIT_LASTCHANGEDON;//最后修改时间
  private String MOMDATASTATE;//数据状态
  private String MOMJOBNUMBER;//工单号
  private String MOMMATERIAL;//材质
  private BigDecimal MOMNUMBER;//数量
  private String MOMPARTDRAWNO;//部件图号
  private String MOMPARTNAME;//部件名称
  private String MOMPROCESSNUMBER;//流程号
  private String MOMSPECIFICATION;//规格
  private String VERSION;//版本
  private String WORKSHOPLD;//车间
}
