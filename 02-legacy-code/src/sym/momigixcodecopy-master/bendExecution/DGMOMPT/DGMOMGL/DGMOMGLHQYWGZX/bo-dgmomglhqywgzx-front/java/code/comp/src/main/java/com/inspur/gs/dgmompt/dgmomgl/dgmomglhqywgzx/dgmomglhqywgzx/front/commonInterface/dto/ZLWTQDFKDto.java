package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto;

import lombok.Data;

import java.util.List;

@Data
public class ZLWTQDFKDto {

    //车间id
    private String MomWorkshopId;
    //工号
    private String MomJobNumber;
    //部件号
    private String MomPartNumber;
    //检查工序
    private String InspectionProcess;
    //问题描述
    private String ProblemDescription;
    //检查人
    private String MomChecker;
    //检查时间
    private String MomCheckTime;
    //处理情况
    private String HandlingSituation;
    //车间短名
    private String CJShortName;
    //整改措施
    private String RectificationMeasures;
    //整改前图片
    private List<FileInfoDto> childList;
}
