package com.yuejun.plm.gzy.domain.wiStructured;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

/**
 * @author guozy
 * @title: SyncWeldProcedureSub
 * @projectName springboot-webservice
 */
@Data
@TableName(value = "DGMOMPTSYNCWELDPROCEDURESUB")
public class SyncWeldProcedureSub {
    @NotEmpty
    private String id;
    /**
     * 子表版本(version)
     */
    @JsonProperty(value = "version")
    private String subversion;
    /**
     * 焊接方法
     */
    private String hjff;
    /**
     * 牌号
     */
    private String mrl;
    /**
     * 规格
     */
    private String spec;
    /**
     * 电流(curent)
     */
    private String electric;
    /**
     * 电压
     */
    private String voltage;
    /**
     * 速度
     */
    private String speed;
    /**
     * 焊接线能量
     */
    private String heatinput;
    /**
     * 采购规范
     */
    private String purchasespecifica;
    /**
     * 是否专用
     */
    private String isdedicated;
    /**
     * 备注1
     */
    private String remark1;
    /**
     * 备注2
     */
    private String remark2;
    /**
     * 备注3
     */
    private String remark3;
    /**
     * 主表ID
     */
    private String parentid;
    @TableField(value = "Version")
    private Date igixVersion = new Date();
}
