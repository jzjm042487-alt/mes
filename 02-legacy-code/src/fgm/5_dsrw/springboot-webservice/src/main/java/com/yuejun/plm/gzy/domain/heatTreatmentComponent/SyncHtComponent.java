package com.yuejun.plm.gzy.domain.heatTreatmentComponent;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.Date;
import java.util.List;

/**
 * @author guozy
 * @title: SyncHtComponent
 * @projectName springboot-webservice
 */
@Data
@TableName(value = "DGMOMPTSYNCHTCOMPONENT")
public class SyncHtComponent {
    @NotEmpty
    private String id;
    /**
     * 所属部件GUID
     */
    private String ssbjguid;
    /**
     * 所属部件版本
     */
    private String ssbjbb;

    /**
     * 页码
     */
    private String pagenum;

    /**
     * 产品工号
     */
    private String jobnum;
    /**
     * 产品名称
     */
    private String jobname;
    /**
     * 文件名
     */
    //@NotEmpty
    private String filename;
    /**
     * 编号
     */
    //@NotEmpty
    private String filenum;
    /**
     * 卡片类型
     */
    //@NotEmpty
    private String cardtype;
    /**
     * 零件清单图号
     */
    //@NotEmpty
    private String ljqdth;
    /**
     * 部件名称
     */
    //@NotEmpty
    private String partname;
    /**
     * 车间
     */
    //@NotEmpty
    private String farm;
    /**
     * 工艺卡版本
     */
    //@NotEmpty
    @JsonProperty(value = "cardversion")
    private String cardversion;
    /**
     * 工艺卡修订号
     */
    private String revisenum;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 卡片版本
     */
    @JsonProperty(value = "version")
    @TableField(value = "SYNCVERSION")
    private String sysVersion;
    /**
     * 热处理零件明细表子表
     */
    @TableField(exist = false)
    //@NotEmpty
    @Valid
    private List<SyncHtComponentSub> heatdetail;

    @TableField(value = "Version")
    private Date igixVersion = new Date();
}
