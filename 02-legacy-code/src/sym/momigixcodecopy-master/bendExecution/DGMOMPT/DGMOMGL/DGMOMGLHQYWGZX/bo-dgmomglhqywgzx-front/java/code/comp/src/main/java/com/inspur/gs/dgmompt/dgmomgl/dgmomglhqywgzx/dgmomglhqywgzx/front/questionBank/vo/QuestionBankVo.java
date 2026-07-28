package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.vo;

import lombok.Data;

@Data
public class QuestionBankVo {
    //题库id
    private String ID;
    //题库明细id
    private String tkmxId;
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
    private String knowledgePoint;
    //选项
    private String MOMOPTION;
    //正确答案
    private String CORRECTANSWER;
    //解析
    private String ANALYSIS;
    //本次选择答案
    private String bcChooseAnswer;
}
