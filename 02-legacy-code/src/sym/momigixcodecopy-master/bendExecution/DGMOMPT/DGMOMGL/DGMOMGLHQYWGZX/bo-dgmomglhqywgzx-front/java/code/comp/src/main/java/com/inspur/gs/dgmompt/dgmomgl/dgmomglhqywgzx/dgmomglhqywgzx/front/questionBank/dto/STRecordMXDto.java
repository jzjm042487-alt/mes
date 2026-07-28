package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.dto;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class STRecordMXDto {
    //id
    private String id;
    //本次刷题答案
    private String bcChooseAnswer;
    //题库子表id
    private String tkChildId;
    //题库主表id
    private String tkMainId;
    //刷题次数
    private BigDecimal stNumber;
    //是否正确
    private String isCorrect;

}
