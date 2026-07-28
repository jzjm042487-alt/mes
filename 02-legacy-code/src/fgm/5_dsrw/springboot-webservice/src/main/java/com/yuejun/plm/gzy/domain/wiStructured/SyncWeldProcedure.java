package com.yuejun.plm.gzy.domain.wiStructured;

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
 * @title: SyncWeldProcedure
 * @projectName springboot-webservice
 */
@Data
@TableName(value = "DGMOMPTSYNCWELDPROCEDURE")
public class SyncWeldProcedure {
    @NotEmpty
    private String id;
    /**
     * 系统版本
     */
    @JsonProperty(value = "version")
    private String sysversion;
    /**
     * 焊缝名称
     */
    @NotEmpty
    private String weldname;
    /**
     * 文件名
     */
    @NotEmpty
    private String filename;
    /**
     * 车间
     */
    @NotEmpty
    private String farm;
    /**
     * 部件图号
     */
    @NotEmpty
    private String partdraw;
    /**
     * WI编号
     */
    @NotEmpty
    private String wino;
    /**
     * 版本号
     */
    private String wiversion;
    /**
     * 焊缝代号
     */
    private String hfbm;
    /**
     * 流程图编号
     */
    private String lctbh;
    /**
     * WPS编号
     */
    private String wpsno;
    /**
     * WPS版本号
     */
    private String wpsversion;
    /**
     * 接头型式
     */
    private String jointtype;
    /**
     * 焊接方法
     */
    private String weldmethod;
    /**
     * 焊接位置
     */
    private String weldlocation;
    /**
     * 焊工资质
     */
    private String weldqualifications;
    /**
     * 母材1牌号
     */
    private String parentmrl;
    /**
     * 母材2牌号
     */
    private String submrl;
    /**
     * 母材1规格
     */
    private String parentspec;
    /**
     * 母材2规格
     */
    private String subspec;
    /**
     * 焊后热处理
     */
    private String isheat;
    /**
     * 焊接线能量
     */
    private String heatinput;
    /**
     * 备注1名称
     */
    private String remark1;
    /**
     * 备注2名称
     */
    private String remark2;
    /**
     * 备注3名称
     */
    private String remark3;
    /**
     * 是否挂接
     */
    private String sfgj;
    /**
     * 总页数
     */
    private String pagetotal;
    /**
     * 第几页
     */
    private String pagenow;
    /**
     * 所属部件
     */
    private String ssbjguid;
    private String ssbjbb;
    /**
     * 最低预热温度
     */
    private String lowesttep;
    /**
     * 最高层间温度
     */
    private String highesttep;
    /**
     * 后热规范
     */
    private String hrgf;
    /**
     * 焊材烘干
     */
    private String isdry;
    /**
     * 焊工资格
     */
    private String isqualified;
    /**
     * 装配尺寸
     */
    private String zpcc;
    /**
     * 坡口清理
     */
    private String pkql;
    /**
     * 焊缝外形要求
     */
    private String wxyq;
    /**
     * 清根
     */
    private String qg;
    /**
     * 反面清根后检查
     */
    private String fmqghjc;
    /**
     * 焊工钢印
     */
    private String hggy;
    /**
     * 焊缝表面质量
     */
    private String bmzl;
    /**
     * 焊缝硬度
     */
    private String hfyd;
    /**
     * 手动维护字段1
     */
    private String uda1name;
    /**
     * 手动维护字段1值
     */
    private String uda1value;
    /**
     * 手动维护字段2
     */
    private String uda2name;
    /**
     * 手动维护字段2值
     */
    private String uda2value;
    /**
     * 手动维护字段3
     */
    private String uda3name;
    /**
     * 手动维护字段3值
     */
    private String uda3value;
    /**
     * 手动维护字段4
     */
    private String uda4name;
    /**
     * 手动维护字段4值
     */
    private String uda4value;
    /**
     * 工步
     */
    private String process;
    /**
     * 备注值
     */
    private String remarks;
    @TableField(value = "Version")
    private Date igixVersion = new Date();
    @TableField(exist = false)
    @NotEmpty
    @Valid
    private List<SyncWeldProcedureSub> rclmx;
}
