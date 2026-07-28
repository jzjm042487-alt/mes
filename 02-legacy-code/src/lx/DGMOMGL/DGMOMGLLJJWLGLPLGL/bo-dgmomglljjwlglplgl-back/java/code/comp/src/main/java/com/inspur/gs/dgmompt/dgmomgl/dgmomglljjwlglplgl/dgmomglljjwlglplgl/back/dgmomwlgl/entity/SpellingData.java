package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2024/8/21$
 * @see
 */
@Data
public class SpellingData {
    /**
     * 拼法id
     */
    private String id;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 流程号
     */
    private String momcodenumber;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 是否生成派工单
     */
    private String momisgeneratedispatchorder;
    /**
     * 是否生成订单
     */
    private String momisgenerateorder;
    /**
     * 是否生成分批
     */
    private String momisgenerateorderbatch;
    /**
     * 分批id
     */
    private String momcomponentbatchid;
    /**
     * 是否生成焊缝
     */
    private String momissynchf;
    /**
     * 排料状态
     */
    private String layoutstatus;
    /**
     * 排料人
     */
    private String nester;
    /**
     * 排料时间
     */
    private String nesttime;

    private String momapprover;//审批人

    private String momapproverdate;//审批时间
}
