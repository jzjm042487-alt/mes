package com.yuejun.springboot.lj.turnOverOutboundTask.entity;

import io.swagger.annotations.ApiModel;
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
     * 备用1
     */
    private String MOMBY1;

    /**
     * 备用10
     */
    private String MOMBY10;

    /**
     * 备用2
     */
    private String MOMBY2;

    /**
     * 备用3
     */
    private String MOMBY3;

    /**
     * 备用4
     */
    private String MOMBY4;

    /**
     * 备用5
     */
    private String MOMBY5;

    /**
     * 备用6
     */
    private String MOMBY6;

    /**
     * 备用7
     */
    private String MOMBY7;

    /**
     * 备用8
     */
    private String MOMBY8;

    /**
     * 备用9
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
     * 零件图号
     */
    private String MOMCOMPDRAWNOS;

    /**
     * 下发状态
     */
    private String MOMSTATUS;

    /**
     * 转跨明细
     */
    private List<TurnOverTaskDetail> details;
    /**
     * 行
     */
    private BigDecimal R;
}
