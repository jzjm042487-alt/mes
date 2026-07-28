package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;

/**
 * DGMOMPTMOMDGFGMPLMGYKMX(工艺流转卡明细表)
 */

@Data
@TableName(value = "DGMOMPTMOMDGFGMPLMGYKMX")
public class DgMomFgmPLMgykmx {



    private static final long serialVersionUID = 1L;

    /**
     * 工序序号（排序使用）
     */
    @TableField(exist = false)
    private Integer GXXHPX;


    /**
     * 部件BB
     */
    @TableField(exist = false)
    private String SSBJBB;


    /**
     * 部件代号
     */
    @TableField(exist = false)
    private String SSBJDH;


    /**
     * 部件GUID
     */
    @TableField(exist = false)
    private String SSBJGUID;
    /**
     * 零件清单ID
     */
    @TableField(exist = false)
    private String LJQDID;
    /**
     * 文件号
     */
    @TableField(exist = false)
    private String WJH;

    /**
     * 主键
     */
    private String ID;

    /**
     * 工艺流转卡ID
     */
    private String CARDFILEID;

    /**
     * 工艺流转卡版本
     */
    private String CARDFILEVERSION;

    /**
     * 控制点
     */
    private String CONTROLPOINT;

    /**
     * 单件工时
     */
    private String DJGS;

    /**
     * 设备
     */
    private String EQUIPMENT;

    /**
     * 支撑文件号及焊材
     */
    private String FILENO;

    /**
     * 合计工时
     */
    private String HJGS;

    /**
     * 母材范围
     */
    private String MCFW;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段3
     */
    private String MOMBY3;

    /**
     * 备用字段4
     */
    private String MOMBY4;

    /**
     * 备用字段5
     */
    private String MOMBY5;

    /**
     * 备用字段6
     */
    private String MOMBY6;

    /**
     * 备用字段7
     */
    private String MOMBY7;

    /**
     * 备用字段8
     */
    private String MOMBY8;

    /**
     * 备用字段9
     */
    private String MOMBY9;

    /**
     * null
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * null
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 是否必须执行
     */
    private String MUSTCARRYOUT;

    /**
     * 上级对象主键
     */
    private String PARENTID;

    /**
     * 后置工序
     */
    private String POSTPOSITIONPROCESS;

    /**
     * 工序内容
     */
    private String PROCESSCONTENT;

    /**
     * 工序ID
     */
    private String PROCESSID;

    /**
     * 工序名称
     */
    private String PROCESSNAME;

    /**
     * 工序号
     */
    private String PROCESSNUMBER;

    /**
     * 工序类型
     */
    private String PROCESSTYPE;

    /**
     * 工序版本
     */
    private String PROCESSVERSION;

    /**
     * 实动单件
     */
    private String SDDJ;

    /**
     * 实动合计
     */
    private String SDHJ;

    /**
     * 实动准结
     */
    private String SDZJ;

    /**
     * 排序号
     */
    private String SERIALNUMBER;

    /**
     * 工装图号
     */
    private String TOOLCADCODE;

    /**
     * 单位
     */
    private String UNIT;

    /**
     * 工作量
     */
    private String WORKLOAD;

    /**
     * 历史工作量
     */
    private String LSWORKLOAD;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 车间
     */
    private String WORKSPACE;

    /**
     * 工种
     */
    private String WORKTYPE;

    /**
     * 准结工时
     */
    private String ZJGS;


    /**
     * 文件号
     */
    private String CARDNAME;


    /**
     * 控制点  controlQAQC
     */
    @JsonProperty("controlQAQC")
    private String CONTROLQAQC;


    /**
     * 原工序序号
     *
     */
    private String YTHGXXH;


}
