package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/5/16$
 * @see
 */
@Data
public class PiggingDetail {
  private String id;
  private String momDiameter;//通球直径
  private String momDiameterBend;//弯头通球直径
  private String momDiameterDock;//对接通球直径
  private String momMimDiameter;//最小通球直径
  private String momPipeBend;//管子有无弯头
  private String momPipeDock;//管子有无对接
  private String momResult;//计算结果
  private String parentId;
  /**
   * 实际选用钢球
   */
  private String momSelectBall;
}
