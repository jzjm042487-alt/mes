package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto;

import lombok.Data;

import java.util.List;

/**
 * 题库主表
 */
@Data
public class QuestionBankDto {
    //id题库id
    private String id;
    //刷题记录id
    private String stJLId;
    //刷题记录明细id
    private String stJLMxId;
    //题目
    private String topic;
    //题目类型
    private String topicType;
    //等级
    private String grade;
    //知识点
    private String knowledgePoints;
    //本次选择答案(刷题记录回显)
    private String bcChooseAnswer;
    //题库明细记录
    private List<QuestionBankMXDto> childList;

}
