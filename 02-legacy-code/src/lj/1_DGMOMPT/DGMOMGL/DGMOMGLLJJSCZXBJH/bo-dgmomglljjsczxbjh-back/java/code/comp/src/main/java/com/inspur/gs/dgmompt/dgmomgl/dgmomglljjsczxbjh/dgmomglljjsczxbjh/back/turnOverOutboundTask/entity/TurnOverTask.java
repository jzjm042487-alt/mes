package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.turnOverOutboundTask.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
@Data
public class TurnOverTask {
    /**
     * id
     */
    private String ID;

    /**
     * null
     */
    private String MOMBY1;

    /**
     * null
     */
    private String MOMBY10;

    /**
     * null
     */
    private String MOMBY2;

    /**
     * null
     */
    private String MOMBY3;

    /**
     * null
     */
    private String MOMBY4;

    /**
     * null
     */
    private String MOMBY5;

    /**
     * null
     */
    private String MOMBY6;

    /**
     * null
     */
    private String MOMBY7;

    /**
     * null
     */
    private String MOMBY8;

    /**
     * null
     */
    private String MOMBY9;

    /**
     * 创建人
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * 创建时间
     */
    private String MOMCREATEEDIT_CREATEDON;

    /**
     * 更新人
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * 更新时间
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 启用状态
     */
    private String MOMLSABANDON;

    /**
     * 材质
     */
    private String MOMMATERIAL;

    /**
     * 部件图号
     */
    private String MOMPARTDRAWNO;

    /**
     * 工序
     */
    private String MOMPROCESS;

    /**
     * 下发json
     */
    private String MOMRESULT;

    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;

    /**
     * 类型
     */
    private String MOMTYPE;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 车间
     */
    private String WORKSHOPLD;
    /**
     * 下发状态
     */
    private String MOMSTATUS;

    /**
     * 零件图号
     */
    private String MOMCOMPDRAWNOS;

    private List<TurnOverTaskDetail> details;
    private BigDecimal R;
}
