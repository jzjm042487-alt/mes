package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity.Wlqtjl;
import lombok.Data;

/**
 * @author guozy
 * @title: UpGradedVersionLog
 * @projectName code
 * @Description TODO
 * @date 2025年04月03日 10:28
 */
@Data
public class WlqtVo {
    /**
     * 图号
     */
    private String drawing;
    /**
     * 图号名称
     */
    private String drawingName;
    /**
     * 物料编码
     */
    private String wlbm;
    /**
     * 物料名称
     */
    private String wlbmMc;
    /**
     * 规格型号
     */
    private String ggxh;
    /**
     * 材质牌号
     */
    private String czph;
    /**
     * 单位
     */
    private String dw;
    /**
     * 单位2
     */
    private String dw2;
    /**
     * 数量2
     */
    private String yql2;

    /**
     * 库存量
     */
    private String kcl;
    /**
     * 库存量2
     */
    private String kcl2;
    /**
     * 要求量
     */
    private String yql;


    /**
     * 齐套状态
     */
    private String qtzt;

    /**
     * 车间要求时间
     */
    private String cjyqsj;
    /**
     * 商品计划时间
     */
    private String spjhsj;
    /**
     * 齐套记录
     */
    private Wlqtjl wlqtjl;
}
