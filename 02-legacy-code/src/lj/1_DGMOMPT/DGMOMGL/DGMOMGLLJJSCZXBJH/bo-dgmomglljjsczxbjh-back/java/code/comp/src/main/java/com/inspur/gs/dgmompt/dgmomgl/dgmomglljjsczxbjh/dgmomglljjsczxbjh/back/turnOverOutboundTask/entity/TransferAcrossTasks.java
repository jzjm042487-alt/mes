package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/10/23$
 * @see
 */
@Data
public class TransferAcrossTasks {
  private String id;
    /**
     * 左倒角
     */
  private BigDecimal boove1;
    /**
     * 右倒角
     */
  private BigDecimal boove2;
    /**
     * 需求数量
     */
  private BigDecimal demandqty;
    /**
     * 理论长度
     */
  private BigDecimal materialLength;
    /**
     * 管子数量
     */
  private BigDecimal materialnumber;
    /**
     * 材质
     */
  private String materialquality;
    /**
     * 实际长度
     */
  private BigDecimal materialRealLength;

    /**
     * 外径
     */
  private BigDecimal outsideDiameter;
    /**
     * 部件图号
     */
  private String partdrawingno;
    /**
     * 工号
     */
  private String partno;
    /**
     * 返库数
     */
  private BigDecimal returnqty;
    /**
     * 接长形式
     */
  private String splicing;
    /**
     * 停靠点
     */
  private String stops;
    /**
     * 任务id
     */
  private String taskid;
    /**
     * 壁厚
     */
  private BigDecimal wallthickness;
    /**
     * 到达状态
     */
  private String momarrivalstatus;

    /**
   * 订单状态
   */
  private String momstate;

    /**
   * 打印时间
   */
  private String printtime;

  /**
   *光电信号
   */
  private String momphotoelectricsignal;
  /**
   * 物料名称
   */
  private String mommaterialname;
}
