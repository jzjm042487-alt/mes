package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 部件计划表
 *
 */
@Data
@TableName(value = "DGMOMPTDGMOMGLCLFSCGL")
public class DgMomLgPartPlan {

    private static final long serialVersionUID = 1L;
    /**
     * 滚动计划日期；
     */
    private String ROLLINGPLANDATE;

    /**
     * 区域ID
     */
    private String QYID;

    /**
     * 主键
     */
    private String ID;

    private String MOMTOWERDATESTR;

    private String SCROLLPLANDATESTR;

    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     * 是否排产
     */
    private String HASTYPESETTING;

    /**
     * 生产状态(1:未开工,2:已开工,3:已完工)-1: 未开工,2: 已开工,3: 已完工,
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段11
     */
    private String MOMBY11;

    /**
     * 备用字段12
     */
    private String MOMBY12;

    /**
     * 备用字段13
     */
    private String MOMBY13;

    /**
     * 备用字段14
     */
    private String MOMBY14;

    /**
     * 备用字段15
     */
    private String MOMBY15;

    /**
     * 备用字段16
     */
    private String MOMBY16;

    /**
     * 备用字段17
     */
    private String MOMBY17;

    /**
     * 备用字段18
     */
    private String MOMBY18;

    /**
     * 备用字段19
     */
    private String MOMBY19;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段20
     */
    private String MOMBY20;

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
     * null
     */
    private String MOMDATASTATE;

    /**
     * null
     */
    private String MOMFOUNDER;

    /**
     * 原材料是否齐套(0:未齐套,1:已齐套)-0: 未齐套,1: 已齐套,
     */
    private String MOMFULLSET;

    /**
     * 外购件是否齐套(0:未齐套,1:已齐套)-0: 未齐套,1: 已齐套,
     */
    private String MOMISCOMPLETEBUY;

    /**
     * 是否暂缓(0:否,1:是)-0: 否,1: 是,
     */
    private String MOMISSUSPEND;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * null
     */
    private String MOMLSABANDON;

    /**
     * 资料是否齐套(0:未齐套,1:已齐套)-0: 未齐套,1: 已齐套,
     */
    private String MOMMATERIAL;

    /**
     * 商品月度
     */
    private String MOMMONTHLY;

    /**
     * 下发状态(1:未下发,2:生产订单下发,3:派工单下发)-1: 未下发,2: 生产订单下发,3: 派工单下发,
     */
    private String MOMORDERSTATUS;

    /**
     * 外委厂家
     */
    private String MOMOUTSIDEFACTORY;

    /**
     * 外委收货进度
     */
    private String MOMOUTSIDEPER;

    /**
     * 外协厂家
     */
    private String MOMOUTSOURCINGFACTORY;

    /**
     * 外协进货进度
     */
    private String MOMOUTSOURCINGPER;

    /**
     * 部件名称
     */
    private String MOMPARTSDRAWINGNAME;

    /**
     * 部件图号
     */
    private String MOMPARTSDRAWINGNUMBER;

    /**
     * 项目计划月度
     */
    private String MOMPLANMONTHLY;

    /**
     * 计划数量
     */
    private String MOMPLANQTY;

    /**
     * 项目计划季度
     */
    private String MOMPLANQUARTER;

    /**
     * 项目计划年度
     */
    private String MOMPLANYEAR;

    /**
     * 执行进度
     */
    private String MOMPRODUCTIONPER;

    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;

    /**
     * 项目计划
     */
    private String MOMPROJECTPLAN;

    /**
     * 备注
     */
    private String MOMREMARK;

    /**
     * 已报工时
     */
    private String MOMREPORTHOURS;

    /**
     * 报交重量
     */
    private String MOMREPORTWEIGHT;

    /**
     * 发包量
     */
    private String MOMSENDPACKAGE;

    /**
     * 结算重量
     */
    private String MOMSETTLEMENTWEIGHT;

    /**
     * 总包数
     */
    private String MOMTOTALPACKAGE;

    /**
     * 总重量
     */
    private String MOMTOTALWEIGHT;

    /**
     * 总工时
     */
    private String MOMTOTALWORKHOURS;

    /**
     * 成台日期
     */
    private Date MOMTOWERDATE;

    /**
     * 车间工时
     */
    private String MOMWORKSHOPHOURS;

    /**
     * 数据所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 作业组(关联GCJMHQYGZZXGL : 工作中心管理 的ID)
     */
    private String OPERATIONGROUP;

    /**
     * 作业计划类型-1: 商品,2: 争商,
     */
    private String OPERATIONTYPE;

    /**
     * 生产车间
     */
    private String PRODUCTIONWORKSHOP;

    /**
     * 滚动计划日期
     */
    private Date SCROLLPLANDATE;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 排料计划
     */
    private Date LAYOUTPLANDATE;

    /**
     * 是否完成滚动计划-0: 未完成,1: 已完成,
     */
    private String HASSCROLLPLAN;

    /**
     * null
     */
    private String MOMSCROLLPLAN;

    /**
     * 排料状态-0: 未排料,1: 部分排料,2: 已完成排料,
     */
    private String LAYOUTSTATUS;

    /**
     * 落料单导入-0: 否,1: 是,
     */
    private String BLANKINGIMPORT;

    /**
     * 原料批次
     */
    private String MOMRAWBATCH;

    /**
     * 工段计划状态-0: 未计划,1: 已计划,
     */
    private String WORKSHOPSECTION;

    /**
     * 所属部件guid
     */
    private String SSBJID;

    /**
     * 油包完成量
     */
    private BigDecimal OILDRUMFINISHSUM;

    /**
     * 油包计划量
     */
    private BigDecimal OILDRUMPLANSUM;

    /**
     * 油包总数量
     */
    private BigDecimal OILDRUMTOTAL;

    /**
     * 水压完成量
     */
    private BigDecimal PRESSUREFINISHSUM;

    /**
     * 水压计划量
     */
    private BigDecimal PRESSUREPLANSUM;

    /**
     * 水压总数量
     */
    private BigDecimal PRESSURETOTAL;

    /**
     * 热处理完成量
     */
    private BigDecimal TREATMENTFINISHSUM;

    /**
     * 热处理计划量
     */
    private BigDecimal TREATMENTPLANSUM;

    /**
     * 热处理总数量
     */
    private BigDecimal TREATMENTTOTAL;

    /**
     * 部件生产类型
     */
    private String PARTPRODUCTIONTYPE;

    /**
     * 部件质量类型
     */
    private String PARTQUALITYTYPE;

    /**
     * 是否生成落料单订单-0: 未生成,1: 已生成,
     */
    private String HASCREATEBLANKING;

    /**
     * 部件质检建模关联(主)ID(关联QcProjectModel : 部件质检建模关联 的ID)
     */
    private String QCPROJECTMODELID;

    /**
     * 是否质检项目关联-0: 未关联,1: 已关联,
     */
    private String HASMODELRELATION;

    /**
     * 弯管计划状态-0: 未派发,1: 部分派发,2: 已派发,3: 已完成,
     */
    private String ELBOWPLANSTATUS;

    /**
     * 是否重点项目-0: 否,1: 是,
     */
    private String KEYNOTE;

    /**
     * 优先级
     */
    private String PRIORITY;

    /**
     * 孔组件派发状态-0: 未派发,1: 已派发,2: 已完成,
     */
    private String HOLEASSEMBLYSTATUS;

    /**
     * 是否水压()-0: 否,1: 是,
     */
    private String HASHYDRAULIC;

    /**
     * 原料导入状态-0: 未导入,1: 部分导入,2: 已导入,
     */
    private String MATERIALIMPORTSTATUS;



}
