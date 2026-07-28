package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 部件计划表
 */
@Data
@TableName(value = "DGMOMPTDGMOMGLCLFSCGL")
public class DgMomGlclfscgl {
    /**
     * id
     */
    private String id;

    /**
     * 版本
     */
    private Date Version;

    /**
     * 创建人
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * 创建时间
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * 更新人
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * 更新时间
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 是否删除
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
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     * 创始人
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
     *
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
     * 是否完成滚动计划-0: 未完成,1: 已完成,
     */
    private String HASSCROLLPLAN;

    /**
     *
     */
    private String MOMSCROLLPLAN;

    /**
     * 排料计划
     */
    private Date LAYOUTPLANDATE;

    /**
     * 排料状态-0: 未排料,1: 部分排料,2: 已完成排料,
     */
    private String LAYOUTSTATUS;

    /**
     * 落料单导入-0: 否,1: 是,
     */
    private String BLANKINGIMPORT;

    /**
     *
     */
    private String MOMRAWBATCH;

    /**
     *
     */
    private String WORKSHOPSECTION;

    /**
     *
     */
    private String SSBJID;

    /**
     *
     */
    private String MATERIALIMPORTSTATUS;

    /**
     *
     */
    private Integer OILDRUMFINISHSUM;

    /**
     *
     */
    private Integer OILDRUMPLANSUM;

    /**
     *
     */
    private Integer OILDRUMTOTAL;

    /**
     *
     */
    private Integer PRESSUREFINISHSUM;

    /**
     *
     */
    private Integer PRESSUREPLANSUM;

    /**
     *
     */
    private Integer PRESSURETOTAL;

    /**
     *
     */
    private Integer TREATMENTFINISHSUM;

    /**
     *
     */
    private Integer TREATMENTPLANSUM;

    /**
     *
     */
    private Integer TREATMENTTOTAL;

    /**
     *
     */
    private String PARTPRODUCTIONTYPE;

    /**
     *
     */
    private String PARTQUALITYTYPE;
}
