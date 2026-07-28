package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: JhTeamPlan
 * @projectName code
 * @Description 机焊班计划
 * @date 2024年01月02日 15:31
 */
@Data
public class JhTeamPlan {
    private String id;
    private Integer MomOneWeldJunction;
    private String MomNos;
    /**
     *  分批ID
     */
    private String MomBatchProductionOrderId;
    private String MomDispatchingDetailOrderId;
    private String MomDispatchListDetailId;
    private String MomDispatchListId;
    private String momPartId;
    /**
     *   排料主表ID
     */
    private String MomBlankingListId;
    private String MomIsFullTurn = "1";
    /**
     *    date
     */
    private Date MomPlanEndTime;
    /**
     *    计划数量
     */
    private Integer MomPlanQuantity;
    /**
     *   date
     */
    private Date MomPlanStartTime;
    /**
     *  产线ID
     */
    private String MomProductionLinesId;
    /**
     *  拼法明细 根据排料主表ID及NO号、零件图号查询拼法主表，获取拼法主表ID--》根据拼法主表ID查询拼法明细，将拼法明细按照 左坡口 长度 右坡口形式进行拼接
     */
    private String MomSpellingDetail;
    /**
     *  拼法主表ID
     */
    private String MomSpellingId;
    /**
     *  （拼法明细表数据条数-1）*数量
     */
    private Integer MomTotalWeldJunction;
    private Integer MomWaveNumber;
    /**
     *  班组ID
     */
    private String MomUnitId;
    private String MomIssued = "1";
    /**
     *  车间
     */
    private String Workshopld;
}
