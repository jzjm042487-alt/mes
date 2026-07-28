package com.yuejun.plm.zhz.domain.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * DGMOMPTMOMDGFGMPLMLJQDXGZS(PLM零件清单修改后正式表)
 */

@Data
@TableName(value = "DGMOMPTMOMDGFGMPLMLJQDXGZS")
public class DgMomFgmPLMljqdXgZs {
    private static final long serialVersionUID = 1L;


    /**
     * 设计压力
     */

    private String DESIGNPRESSURE;

    /**
     * 工作压力
     */

    private String WORKPRESSURE;

    /**
     * 水压压力
     */

    private String WATERPRESSURE;




    /**
     * 零件清单行ID
     */

    private String PROCESSPARTOID;



    /**
     * 记录序号
     */
    private Integer ZJLXH;

    /**
     * 所属部件图号
     */
    private String BJTH;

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
     * 所属部件版本
     */
    private String SSBJBB;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 主键
     */
    private String ID;

    /**
     * 所属部件
     */
    private String BEPART;

    /**
     * 部件物料ID
     */
    private String BJID;

    /**
     * 部件版本
     */
    private String BJVERSION;

    /**
     * BOM行消耗定额1
     */
    private String BOMEXPENDQUOTAONE;

    /**
     * BOM行消耗定额2
     */
    private String BOMEXPENDQUOTATWO;

    /**
     * 零件类型
     */
    private String BOMPARTTYPE;

    /**
     * 图号
     */
    private String CADCODE;

    /**
     * 总净重
     */
    private String COLLECTWEIGHT;

    /**
     * 设计序号对应BOM层级结构
     */
    private String DESIGNNUMBER;

    /**
     * 设计备注
     */
    private String DESIGNREMARK;

    /**
     * 设计规格
     */
    private String DESIGNSIZE;

    /**
     * 消耗定额1
     */
    private String EXPENDQUOTAONE;

    /**
     * 消耗定额2
     */
    private String EXPENDQUOTATWO;

    /**
     * 零件清单的热处理标识
     */
    private String HOTDEAL;

    /**
     * 虚拟件
     */
    private String IFVIRTUAL;

    /**
     * 材料备注
     */
    private String MATERIALREMARK;

    /**
     * 物料编码
     */
    private String MATERIELCODE;

    /**
     * 材料
     */
    private String MATERIELMARK;

    /**
     * 材料名称
     */
    private String MATERIELNAME;

    /**
     * 材料规格
     */
    private String MATERIELSIZE;

    /**
     * 计量单位1
     */
    private String MEASUREUNITONE;

    /**
     * 计量单位2
     */
    private String MEASUREUNITTWO;

    /**
     * 名称
     */
    private String NAME;

    /**
     * 数量_对应当前QTY字段
     */
    private String NUM;

    /**
     * 出产车间
     */
    private String OUTWORKSHOP;

    /**
     * 零件清单的编号
     */
    private String PARTCODE;

    /**
     * 工艺余量
     */
    private String PROCESSMARGIN;

    /**
     * 工艺序号对应BOM层级结构
     */
    private String PROCESSNUMBER;

    /**
     * 工艺清单ID
     */
    private String PROCESSPARTDETAILOID;

    /**
     * 工艺备注
     */
    private String PROCESSREMARK;

    /**
     * 工艺路线
     */
    private String PROCESSROUTE;

    /**
     * 来源
     */
    private String SOURCE;

    /**
     * 总重
     */
    private String TOTALWEIGHT;

    /**
     * 下料直径
     */
    private String USEMATERIALDIAMETER;

    /**
     * 下料长度
     */
    private String USEMATERIALLENGTH;

    /**
     * 合并数量
     */
    private String USEMATERIALMERGE;

    /**
     * 下料数量
     */
    private String USEMATERIALNUM;

    /**
     * 下料尺寸
     */
    private String USEMATERIALSIZE;

    /**
     * 下料厚度
     */
    private String USEMATERIALTHICKNESS;

    /**
     * 下料宽度
     */
    private String USEMATERIALWIDTH;



    /**
     * 利用率
     */
    private String USERATE;

    /**
     * 版本
     */

    @TableField(exist = false)
    private String VERSION;

    /**
     * 版本
     */

    @TableField("VERSION")
    private Date LCVERSION;

    /**
     * 单重
     */
    private String WEIGHT;

    /**
     * 车间
     */
    private String WORKSHOP;

    /**
     * 关联工作令
     */
    private String LinkWorkOrder;

    /**
     * 原部件号
     */
    private String OlePartNumber;

    /**
     * 原部件版本
     */
    private String OlePartVersion;

    /**
     * MIS临改单号
     */
    @TableField("MISLGCODE")
    private String MislgCode;

    /**
     * 是否补全(0.没有 ，1.补全)
     */
    @TableField("ISBUQUAN")
    private String isBuQuan;

}
