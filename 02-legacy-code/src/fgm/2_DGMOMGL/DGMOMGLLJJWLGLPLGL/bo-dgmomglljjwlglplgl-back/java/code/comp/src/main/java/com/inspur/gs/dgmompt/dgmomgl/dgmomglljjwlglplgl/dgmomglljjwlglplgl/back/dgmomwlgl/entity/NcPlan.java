package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 数控计划
 */
@Data
public class NcPlan {
    private String id;
    /**
     * 排班图号
     */
    private String pbth;
    /**
     * 切割文件
     */
    private String wjmc1;
    /**
     * 套料文件
     */
    private String wjmc2;
    /**
     * 设备类型
     */
    private String sblx;
    /**
     * 原材料信息
     */
    private String yclxx;
    /**
     * 原料编号
     */
    private String yclbh;
    /**
     * 板材规格
     */
    private String bcgg;
    /**
     * 材质
     */
    private String yclcz;
    /**
     * 厚度
     */
    private String thickness;
    private String weight;
    /**
     * 零件种类
     */
    private String ljzl;
    /**
     * 排版人
     */
    private String momcreateedit_createdby;
    /**
     * 排版时间
     */
    private String createdon;
    /**
     * 下发人
     */
    private String momby1;
    /**
     * 下发状态
     */
    private String momby2;
    /**
     * 排料记录组
     */
    private String pljl;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingnumber;
    /**
     * 下发时间
     */
    private Date momxftime;
    private String xftime;
    /**
     * 厚度
     */
    private String momby3;
    /**
     * 下料尺寸
     */
    private String momby4;
    /**
     * 规格
     */
    private String momby5;
    /**
     * 原料数量
     */
    private String yclplnumber;
    /**
     * 切割文件id
     */
    private String wjid1;
    /**
     * 套料文件id
     */
    private String wjid2;
    private String partorderplanid;
    private String mommaterial;
    /**
     * 原材料数量
     */
    private String yclsl;
}
