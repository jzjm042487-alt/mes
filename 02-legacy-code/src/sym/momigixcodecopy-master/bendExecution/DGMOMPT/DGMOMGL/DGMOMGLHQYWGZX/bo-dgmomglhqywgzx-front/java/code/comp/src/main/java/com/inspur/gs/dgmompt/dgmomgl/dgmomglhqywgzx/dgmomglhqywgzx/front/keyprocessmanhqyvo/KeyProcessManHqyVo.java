package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.keyprocessmanhqyvo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name KeyProcessManhqyVo
 * @title null.java
 * @Date 2024:06:03 16:54:21
 **/
@Data
public class KeyProcessManHqyVo {
    private String ID;
    private String MOMJOBNUMBER;
    private String MOMPARTSDRAWINGNUMBER;
    private String COMPONENTDRAWINGNUMBER;
    private String MOMCODENUMBER;
    private String MOMPLANTNAME;
    private String MOMPROCESSNAME;
    private String PRODUCTIONSTATUS;
    private String MOMENDTIME;
    private String MRL;
    private String PLMGUIGE;
    private String SUMWEIGHT;
    private String LEN;
    //工序完成数
    private BigDecimal COMPLETECOUNT;
    //总工序数量
    private BigDecimal GROUPCOUNT;
    //下料
    private String CuttingMaterials;
    //坡口加工
    private String BevelingProcessing;
    //拼焊
    private String SplicingWelding;
    //划孔线
    private String DrawHoleLines;
    //钻镗孔
    private String DrillBorHoles;
    //环焊
    private String CircumferentialWeld;
    //装耳板
    private String InstallEarPlates;
    //装大管
    private String InstallLargePipes;
    //装小管
    private String InstallSmallPipes;
    //装附件
    private String InstallAccessories;
    //装水压端盖
    private String InstallWaterPressureCover;
    //热处理
    private String HeatTreatment;
    //水压实验
    private String WaterPressureTest;
}
