package com.yuejun.plm.zhz.domain.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * (工艺流转卡临时修改主表)
 * DGMOMPTMOMDGFGMPLMGYKLG
 */
@Data
@TableName(value = "DGMOMPTMOMDGFGMPLMGYKLG")
public class DgMomFgmPLMgykLG {

    private static final long serialVersionUID = 1L;

    /**
     * 是否参数化
     */
    private String SFCSH;

    /**
     * 工艺升版时间
     */
    private String SSGYSBSJ;

    /**
     * 主键
     */
    private String ID;

    /**
     * 所属部件
     */
    private String BEPART;

    /**
     * 部件图号
     */
    private String BJTH;

    /**
     * 工艺流转卡ID
     */
    private String CARDFILEID;

    /**
     * 工艺流转卡版本
     */
    private String CARDFILEVERSION;

    /**
     * 材料牌号
     */
    private String CLPH;

    /**
     * 产品名称
     */
    private String CPMC;

    /**
     * 文件名
     */
    private String FILENAME;

    /**
     * 工时标准ID
     */
    private String GSBZID;

    /**
     * 产品工作令
     */
    private String JOBNUMBER;

    /**
     * 零件代号
     */
    private String LJDH;

    /**
     * 零件名称
     */
    private String LJMC;

    /**
     * 零件清单图号
     */
    private String LJQDTH;

    /**
     * 零件图号
     */
    private String LJTH;

    /**
     * 材料规格
     */
    private String MATERIELSIZE;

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
     * 数量
     */
    private String NUM;

    /**
     * 对象类型
     */
    private String OBJECTTYPE;

    /**
     * 上级对象主键
     */
    private String PARENTID;

    /**
     * 部件名称
     */
    private String PARTNAME;

    /**
     * 件号
     */
    private String PIECENUMBER;

    /**
     * 工艺规程文档ID
     */
    private String PROCESSDOCUMENTID;

    /**
     * 工艺余量
     */
    private String PROCESSMARGIN;

    /**
     * 工艺路线
     */
    private String PROCESSROUTE;

    /**
     * 工艺路线ID
     */
    private String PROCESSROUTEID;

    /**
     * 工艺路线版本
     */
    private String PROCESSROUTEVERSION;

    /**
     * 所属部件版本
     */
    private String SSBJBB;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;

    /**
     * 下料尺寸
     */
    private String USEMATERIALSIZE;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    @TableField(exist = false)
    private List<DgMomFgmPLMgykmxLG> processinfo;

    /**
     * 所属工艺版本
     */
    private String SSGYBB;

    /**
     * 旧工艺卡ID
     */
    @TableField("SOURCEPROCESSCARDID")
    private String sourceProcessCardID;

    /**
     * 旧工艺卡版本
     */
    @TableField("SOURCEPROCESSCARDVERSION")
    private String sourceProcessCardVersion;

    /**
     * 是否处理（0.未处理 1.已处理）
     */
    @TableField("ISHANDLE")
    private String ISHandle;

    /**
     * 所属零件ID
     */
    @TableField("SSLJID")
    private String  SSLJID;
}
