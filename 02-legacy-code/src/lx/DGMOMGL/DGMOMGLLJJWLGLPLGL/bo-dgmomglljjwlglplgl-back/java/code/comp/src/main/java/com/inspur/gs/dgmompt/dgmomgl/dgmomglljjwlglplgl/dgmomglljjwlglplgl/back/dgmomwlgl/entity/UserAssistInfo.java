package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class UserAssistInfo {
    /**
     * id
     */
    private String id;
    /**
     * 编码
     */
    private String code;
    /**
     * 姓名
     */
    private String name;
    /**
     * 备注
     */
    private String remark;
    /**
     * 车间id
     */
    private String momfactoryid;
    /**
     * 车间短名
     */
    private String momfactoryshortname;
    /**
     * 工种id
     */
    private String momtypeworkid;
    /**
     * 工种名称
     */
    private String momtypeworkname;
    /**
     * 版本
     */
    private Date version;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 仓库id
     */
    private String momwarehouseid;
    /**
     * 仓库名称
     */
    private String momwarehousename;
    /**
     * ids
     */
    private String ids;
    /**
     * 电子签名
     */
    private String momesignature;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 组织名称
     */
    private String name_chs;

}
