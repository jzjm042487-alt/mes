package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.vo;

import lombok.Data;

/**
 * 问题清单处理结果回传
 * @Author sym
 * @name ResultFeedback
 * @title null.java
 * @Date 2025:07:15 14:51:34
 **/
@Data
public class ResultFeedback {
      //问题清单号
      private String problemNumber;
      //责任部门
      private String department;
      //责任人
      private String PersonResponsible;
      //处理时间
      private String processingTime;
      //处理意见（0：处理未解决 1：处理已解决）
      private String handlingSuggestions;
      //处理结果
      private String processingResults;
      //更改单号
      private String changeOrderNumber;
      //处理备注
      private String handlingNotes;

}
