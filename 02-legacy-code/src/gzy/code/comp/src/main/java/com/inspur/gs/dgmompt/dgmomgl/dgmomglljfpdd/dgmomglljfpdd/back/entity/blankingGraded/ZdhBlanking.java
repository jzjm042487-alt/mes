package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.blankingGraded;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ZdhBlanking
 * @projectName code
 * @Description TODO
 * @date 2024年03月19日 14:56
 */
@Data
public class ZdhBlanking {
    /**
     * 零件订单ID
     */
    private String componentOrderId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 自动焊拼屏形式详情
     */
    private List<ZdhBlankingDetail> zdhBlankingDetails;
}
