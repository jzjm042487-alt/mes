package com.yuejun.plm.gzy.domain.heatTreatmentComponent;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

/**
 * @author guozy
 * @title: SyncHtComponentSub
 * @projectName springboot-webservice
 */
@Data
@TableName(value = "DGMOMPTSYNCHTCOMPONENTSUB")
public class SyncHtComponentSub {
    @NotEmpty
    private String id;
    /**
     * 主表ID
     */
    @NotEmpty
    private String parentid;
    /**
     * 子表版本
     */
    @NotEmpty
    private String sysversion;
    /**
     * 装配件类型
     */
    private String ljlb;
    /**
     * 零件图号
     */
    private String drawing;
    /**
     * 名称
     */
    private String compname;
    /**
     * 数量
     */
    private String qty;
    /**
     * 规格
     */
    private String spec;
    /**
     * 材料牌号
     */
    private String mrl;
    /**
     * 工序
     */
    private String process;
    /**
     * 工艺卡编号
     */
    private String htlcardno;
    /**
     * 页数
     */
    private String pagenum;
    /**
     * 版本2
     */
    @JsonProperty(value = "version")
    private String subversion;
    @TableField(value = "Version")
    private Date igixVersion = new Date();
}
