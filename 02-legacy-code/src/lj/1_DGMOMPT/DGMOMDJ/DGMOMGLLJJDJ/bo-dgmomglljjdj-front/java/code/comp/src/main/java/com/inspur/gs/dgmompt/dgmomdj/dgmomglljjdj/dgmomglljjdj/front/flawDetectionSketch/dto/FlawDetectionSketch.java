package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto;

import com.alibaba.druid.VERSION;
import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/25$
 * @see
 */
@Data
public class FlawDetectionSketch {
   private String id;
   private String momcreateedit_createdby;
   private String momcreateedit_createdbyid;
   private String momcreateedit_createdon;
   private String momcreateedit_lastchangedby;
   private String momcreateedit_lastchangedbyid;
   private String momcreateedit_lastchangedon;
    /**
     * 简图
     */
   private String momDiagram;
   /**
     * 简图编号
     */
   private String momDiagramCode;
   /**
     * 简图名称
     */
   private String momDiagramName;
   /**
     * 简图类型
     */
   private String momDiagramType;
   /**
     * 工厂
     */
   private String workShopLd;

   /**
    * 工厂名称
    */
   private String workShopName;
   /**
    * 部件订单id
    */
   private String momPartOrderId;
}
