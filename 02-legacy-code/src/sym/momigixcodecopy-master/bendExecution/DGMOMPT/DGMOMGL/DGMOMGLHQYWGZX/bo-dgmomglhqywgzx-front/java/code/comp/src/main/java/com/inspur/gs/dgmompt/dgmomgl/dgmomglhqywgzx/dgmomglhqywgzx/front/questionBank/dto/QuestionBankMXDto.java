package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto;

import lombok.Data;

/**
 * 题库明细表
 */
@Data
public class QuestionBankMXDto {

    //id
    private String id;
    //题库主表id
    private String PARENTID;
    //选项
    private String MomOption;
    //正确答案
    private String correctAnswer;
    //解析
    private String analysis;



}
