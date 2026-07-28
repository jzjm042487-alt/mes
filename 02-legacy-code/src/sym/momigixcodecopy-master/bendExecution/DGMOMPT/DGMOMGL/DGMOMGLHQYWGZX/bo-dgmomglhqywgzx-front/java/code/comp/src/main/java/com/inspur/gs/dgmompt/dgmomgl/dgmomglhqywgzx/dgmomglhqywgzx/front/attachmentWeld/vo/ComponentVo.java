package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 零件信息返回VO
 * 对应SQL查询字段：
 */
@Data
public class ComponentVo {

    /**
     * 主键ID
     */
    private String id;

    /**
     * 零件名称
     */
    @JsonProperty("compName")
    private String compName;

    /**
     * 零件图号
     */
    private String drawing;

    /**
     * 数量
     */
    private String qty;

    /**
     * 材质
     */
    private String mrl;

    /**
     * 壁厚
     */
    private String wallthick;

    /**
     * 直径
     */
    private String diameter;

    /**
     * 序号
     */
    private String seqno;
}