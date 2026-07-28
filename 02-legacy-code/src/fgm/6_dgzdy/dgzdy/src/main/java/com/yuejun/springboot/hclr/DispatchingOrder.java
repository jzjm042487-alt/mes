package com.yuejun.springboot.hclr;

import java.util.Date;

/**
 * 派工单
 * @author 袁宗迪
 * @version 2016年1月14日
 */
public class DispatchingOrder {




    private String BATCHCOMPONENTORDERID;
    private String JOBNUMBER;
    private String PARTSDRAWINGNUMBER;
    private String PROCESSNO;
    private String PROCESSNAME;
    private String MOMPARTSDRAWINGNAME;
    private String LJLB;
    /**
     * 搜索的开始--时间
     */
    private String searchtime1;
    /**
     * 搜索的结束--时间
     */
    private String searchtime2;
    private String gzcbm;
    private double dz;

    /**
     * 产品状态码
     */
    private Double pbomcount;

    public Double getPbomcount() {
        return pbomcount;
    }

    public void setPbomcount(Double pbomcount) {
        this.pbomcount = pbomcount;
    }

    private String productortypemask;

    public String getProductortypemask() {
        return productortypemask;
    }

    public void setProductortypemask(String productortypemask) {
        this.productortypemask = productortypemask;
    }

    /**
     * 生产订单工序状态
     */
    private Integer linestatus;
    /**
     * number
     * @return
     */
    private Double number;

    private String pproductorid;


    private Double pwidth;

    private String pshortname;

    private Double pheight;

    public Double getNumber() {
        return number;
    }

    public Double getPheight() {
        return pheight;
    }

    private String yproductorid;


    private Double ywidth;

    private String yshortname;

    private Double yheight;

    private String color;
    private String pcolor;
    private String ycolor;


    /*surplusnumber
     * 质检模板名称
     */
    private String checkname;
    /*
     * 质检模板id
     */
    private String checkmouldid;

    /**
     * 走势图
     */
    private String trendpicture;


    /**
     * 雇员
     */
    private String customer;

    /**
     * 型号
     */
    private String model;

    private String shortname;

    public String getShortname() {
        return shortname;
    }

    public void setShortname(String shortname) {
        this.shortname = shortname;
    }

    /**
     * 派工单
     */
    private String orderid;

    /**
     * 工作中心id
     */
    private String centerid;

    /**
     * 人工工作中心
     */
    private String personcenterid;
    //下序工作中心名称
    private String lowercentername;

    /*最早开始时间*/
    private Date estarttime;

    /*最晚结束时间*/
    private Date eendtime;
    private Integer processorscount;


    private String runtime01;

    private String planruntime02;


    private String calendarid;

    /**
     * 0复工   1停产
     */
    private String stopstatus;
    /**
     * 复工时间
     */
    private Date againtime;

    /**
     * 工作中心组组
     */
    private String groupname;

    private String groupshortname;

    /**
     * 设备编号
     */
    private String equipmentid;

    /**
     * 条形码
     */
    private String barcode;

    /**
     * 模具id
     */
    private String mouldid;

    /**
     * 模具台账id
     */
    private String ledgerid;

    /**
     * 公司编号
     */
    private String compid;

    /**
     * 生产订单id
     */
    private String productionorderid;

    /**
     * 计量单位
     */
    private String unitsid;

    /**
     * 工序编号
     */
    private String procedureid;

    /**
     * 生产订单行号
     */
    private int productionorderline;

    /**
     * 计量单位名称
     */
    private String unitsname;

    /**
     * 管理单位
     */
    private int managerunit;

    /**
     * 加工数量
     */
    private double count;

    /**
     * 计划数总和
     */
    private double sumcount;

    /**
     * 完工数总和
     */
    private double sumcompleted;

    /**
     * 剩余数量
     */
    private Double surplusnumber;

    /**
     * 未分配数量
     */
    private Double unconfirmnumber;

    /**
     * 再制数
     */
    private Double workingnumber;

    /**
     * 修改用户
     */
    private String modifyuser;

    /**
     * 修改日期
     */
    private Date modifydate;

    /**
     * 创建日期
     */
    private Date createtime;

    /**
     * 创建用户
     */
    private String createuser;

//    private long sort;
    /**
     * 收料状台0：初始状态，1：待收料；2已收料
     */
    private Integer receiptstatus;
    /**
     * 确认收料的人
     */
    private String receiptuser;

    /**
     * 可以开工
     */
    private Integer canStart;
    private String comments;
    /**
     * 需返工不合格数量
     */
    private Double unqualifiedcount;

    /**
     * 生产订单条码
     */
    private String productionorderbarcode;
    private Double receiptcount;
    /**
     * 收料数，只用于显示
     */
    private Double receiptcounta;
    /**
     * 收料地址
     */
    private String receiptplace;
    //未收料数量
    private double unreceiptcount;
    //完工数量
    private double completecount;
    //可收料的派工单条数
    private int ordercount;

    private String productorshortname;

    /**
     * 初始化设备
     */
    private String initequipmentid;

    private String salesorderid;
    private String salesorderdetailid;


    /**
     * 是否拆分
     */
    private String split;

    /**
     * 上序完成数
     */
    private double lastCount;

    /**
     * 领料数
     */
    private double getCount;

    /**
     * 下序工序名称
     */
    private String lowerShortname;

    /**
     * 下序设备台帐
     */
    private String lowerEquipmentname;
    /**
     * 本序设备台帐
     */
    private String nowEquipmentname;
    /**
     * 需返工不合格数量
     */
    private Double lastunqualifiedcount;
    /**
     * 乘以100之后
     */
    private Double rate;
    /**
     * 是否已经生成备料计划
     */
    private Integer iscreatebomtrack;
    /**
     * 是否为最后一序
     */
    private Integer lastLine;
    /**
     * 客户名称
     */
    private String companioname;
    /**
     * 流转数量（鲁泰）
     */
    private Double circulationcount;
    /**
     * 序列号绑定的设备id
     */
    private String equipmentids;
    /**
     * 配方产品名称
     */
    private String formulaproductordesc;


    public String getStopstatus() {
        return stopstatus;
    }

    public void setStopstatus(String stopstatus) {
        this.stopstatus = stopstatus;
    }

    public Date getAgaintime() {
        return againtime;
    }

    public void setAgaintime(Date againtime) {
        this.againtime = againtime;
    }

    public Date getEendtime() {
        return eendtime;
    }

    public void setEendtime(Date eendtime) {
        this.eendtime = eendtime;
    }

    public Date getEstarttime() {
        return estarttime;
    }

    public void setEstarttime(Date estarttime) {
        this.estarttime = estarttime;
    }

    public String getPproductorid() {
        return pproductorid;
    }

    public void setPproductorid(String pproductorid) {
        this.pproductorid = pproductorid;
    }


    public String getPshortname() {
        return pshortname;
    }

    public void setPshortname(String pshortname) {
        this.pshortname = pshortname;
    }


    public Integer getLinestatus() {
        return linestatus;
    }

    public void setLinestatus(Integer linestatus) {
        this.linestatus = linestatus;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    //拆分数量比例
    private double scaleCount;

    public double getScaleCount() {
        return scaleCount;
    }

    public void setScaleCount(double scaleCount) {
        this.scaleCount = scaleCount;
    }

    public String getNowEquipmentname() {
        return nowEquipmentname;
    }

    public void setNowEquipmentname(String nowEquipmentname) {
        this.nowEquipmentname = nowEquipmentname;
    }


    /**
     * @return the split
     */
    public String getSplit() {
        return split;
    }

    /**
     * @param split the split to set
     */
    public void setSplit(String split) {
        this.split = split;
    }


    /**
     * @return the salesorderid
     */
    public String getSalesorderid() {
        return salesorderid;
    }

    /**
     * @param salesorderid the salesorderid to set
     */
    public void setSalesorderid(String salesorderid) {
        this.salesorderid = salesorderid;
    }

    /**
     * @return the salesorderdetailid
     */
    public String getSalesorderdetailid() {
        return salesorderdetailid;
    }

    /**
     * @param salesorderdetailid the salesorderdetailid to set
     */
    public void setSalesorderdetailid(String salesorderdetailid) {
        this.salesorderdetailid = salesorderdetailid;
    }

    /**
     * @return the initequipmentid
     */
    public String getInitequipmentid() {
        return initequipmentid;
    }

    /**
     * @param initequipmentid the initequipmentid to set
     */
    public void setInitequipmentid(String initequipmentid) {
        this.initequipmentid = initequipmentid;
    }

    public int getOrdercount() {
        return ordercount;
    }

    public void setOrdercount(int ordercount) {
        this.ordercount = ordercount;
    }

    public double getUnreceiptcount() {
        return unreceiptcount;
    }

    public void setUnreceiptcount(double unreceiptcount) {
        this.unreceiptcount = unreceiptcount;
    }

    public double getCompletecount() {
        return completecount;
    }

    public void setCompletecount(double completecount) {
        this.completecount = completecount;
    }


    public String getReceiptplace() {
        return receiptplace;
    }

    public void setReceiptplace(String receiptplace) {
        this.receiptplace = receiptplace;
    }

    public Double getReceiptcount() {
        return receiptcount == null ? 0d : receiptcount;
    }

    public void setReceiptcount(Double receiptcount) {
        this.receiptcount = receiptcount;
    }

    /**
     * @return the productionorderbarcode
     */
    public String getProductionorderbarcode() {
        return productionorderbarcode;
    }

    /**
     * @param productionorderbarcode the productionorderbarcode to set
     */
    public void setProductionorderbarcode(String productionorderbarcode) {
        this.productionorderbarcode = productionorderbarcode;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Integer getCanStart() {
        return canStart;
    }

    public void setCanStart(Integer canStart) {
        this.canStart = canStart;
    }


    public Integer getReceiptstatus() {
        return receiptstatus;
    }

    public void setReceiptstatus(Integer receiptstatus) {
        this.receiptstatus = receiptstatus;
    }

    public String getReceiptuser() {
        return receiptuser;
    }

    public void setReceiptuser(String receiptuser) {
        this.receiptuser = receiptuser;
    }

//    public long getSort() {
//        return sort;
//    }
//
//    public void setSort(long sort) {
//        this.sort = sort;
//    }

    /**
     * 状态
     */
    private int status;

    /**
     * 备料状态 0：默认值，1：已备料，2：已领料，3：领完
     */
    private int preparestatus;

    /**
     * 开始日期
     */
    private Date starttime;

    /**
     * 结束日期
     */
    private Date endtime;

    /**
     * 调整开始日期
     */
    private Date adjuststarttime;

    /**
     * 调整结束日期
     */
    private Date adjustendtime;

    /**
     * 实际开始日期
     */
    private Date practicalstarttime;

    /**
     * 实际结束日期
     */
    private Date practicalendtime;

    /**
     * 换模开始时间
     */
    private Date changestarttime;

    /**
     * 换模结束日期
     */
    private Date changeendtime;

    /**
     * 派工状态
     * 0待确认
     * 1已确认
     * 2已开工
     * 3已完工
     * 5暂停
     * 6已关闭
     */
    private int dispatchingstatus;

    /**
     * 派工号
     */
    private String dispatchingnumber;

    /**
     * 工作中心名称
     */
    private String centername;

    /**
     * 人工工作中心
     */
    private String personcentername;

    /**
     * 设备台帐
     */
    private String equipmentname;

    /**
     * 模具名称
     */
    private String mouldname;

    /**
     * 模具描述
     */
    private String moulddesc;

    /**
     * 模具台帐
     */
    private String ledgername;

    /**
     * 工序行号
     */
    private int line;

    /**
     * 雇员名称
     */
    private String employeename;

    /**
     * 生产查询号
     */
    private String productionsearchno;

    /**
     * 生产订单号
     */
    private String productionnumber;

    /**
     * 运行时间
     */
    private double runtime;

    /**
     * 运行时间
     */
    private double planruntime;

    /**
     * 锁定状态，0：不锁定，1：锁定
     */
    private Integer lockstatus;

    /**
     * -1：虚拟件派工单，其他：可生产产品的派工单
     */
    private int orderstatus;

    /**
     * 批次分组号
     */
    private String groupnumber;

    /**
     * 产品名称
     */
    private String productorname;

    /**
     * 产品代号/图号
     */
    private String drawcode;

    /**
     * 子查询号
     */
    private String productionchildsearchno;

    /**
     * 根据Bom生成的层级码
     */
    private String levels;

    /**
     * 产品描述
     * @author 祝海丹
     * @version 2016年5月13日
     */
    private String productordesc;
    /**
     * 原材料
     * @author 祝海丹
     * @version 2016年5月13日
     */
    private String meterial;
    /**
     * 原材料数量
     * @author 祝海丹
     * @version 2016年5月13日
     */
    private Double meterialcount;
    /**
     * 下发时间
     * @author 祝海丹
     * @version 2016年5月14日
     */
    private Date senddate;
    /**
     * 工艺路线运行时间
     * @author 祝海丹
     * @version 2016年5月30日
     */
    private Double standardtime;
    /**
     * 时间单位
     * @author 祝海丹
     * @version 2016年5月30日
     */
    private String timeunit;

    /**
     * 生产订单工序运行时间
     */
    private Double ppruntime;
    /**
     * 生成订单工序排程方式  0：时间 * 数量，1：时间
     */
    private Integer pptimenumber;

    /**
     * 工时预警百分比
     * @author 祝海丹
     * @version 2016年5月30日
     */
    private Double timewarnpercent;
    /**
     * 组件工序lineid
     */
    private String moduleidprocedure;
    /**
     * 工序名称
     * @author 祝海丹
     * @version 2016年7月15日
     */
    private String procedurename;
    /**
     * 产品id
     * @author 吕霞
     * @version 2016年7月18日
     */
    private String productorid;

    /**
     * 版本ID
     */
    private String versionid;

    /**
     * 工艺路线行id
     * @author 吕霞
     * @version 2016年7月18日
     */
    private String lineid;
    private String serialnumber;
    /**
     * 优先级
     */
    private Integer prioritylevels;
    private String procedureshortname;
    /**
     * 打印状态
     */
    private Integer printstatus;

    /**
     * 前序派工单id
     */
    private String preorderid;

    /**
     * 负荷残余
     */
    private Double loadResidual;


    /**
     * 准备时间
     */
    private Double procedurepreparetime;
    /**
     * 运行时间
     */
    private Double procedureruntime;
    /**
     * 等待时间
     */
    private Double procedurewaittingtime;
    /**
     * 搬运时间
     */
    private Double procedurehandingtime;

    /**
     * 已调的延迟时间
     */
    private Double exceptiontime;

    /**
     * 总缓冲时间
     */
    private Double countwaittime;

    // 产供销关系
    private Integer sale;
    private Integer production;
    private Integer purchase;
    //材料规格
    private String material;

    /**
     * 销售订单材料规格
     */
    private String rootmaterial;

    private String contractnumber;

    /**
     * 库存量
     */
    private Double stocknumber;
    /**
     * 收料时间
     */
    private Date receiptdate;
    /**
     * 合同号
     */
    private String code;
    /**
     * 销售订单号
     */
    private String serialno;
    private String employeenames;

    /**
     * 0:销售订单，1：预销售订单，2：采购订单 ，3:普通，4： 加急:5：补件
     */
    private Integer orderkind;
    /**
     * 是否生成序列号    0：否    1：是
     */
    private Integer createnumber;
    /**
     * 料车id
     */
    private String skipcarid;
    /**
     * 料车号
     */
    private String skipcarno;
    /**
     * 已开工数量（鲁泰成型堆垛工序）
     */
    private Double startednumber;
    /**
     * 料车条码
     */
    private String skipcarbarcode;
    /**
     * 标准工序id
     */
    private String standerprocedureid;
    /**
     * 设备编码
     */
    private String equipmentnum;
    /**
     * 0：原始，1：追加，3：实验
     */
    private Integer productionordertype;
    /**
     * 0：时间 * 数量，1：时间   2：时间 * 数量 / 人数
     */
    private Integer timenumber;
    /**
     * 是否已换班（1:是，0：否）
     */
    private Integer isshift;

    public Date getReceiptdate() {
        return receiptdate;
    }

    public void setReceiptdate(Date receiptdate) {
        this.receiptdate = receiptdate;
    }

    public DispatchingOrder() {

    }

    /**
     * @return the stocknumber
     */
    public Double getStocknumber() {
        if (stocknumber == null) {
            stocknumber = 0.0;
        }
        return stocknumber;
    }

    /**
     * @param stocknumber the stocknumber to set
     */
    public void setStocknumber(Double stocknumber) {
        this.stocknumber = stocknumber;
    }

    /**
     * @return the contractnumber
     */
    public String getContractnumber() {
        return contractnumber;
    }

    /**
     * @param contractnumber the contractnumber to set
     */
    public void setContractnumber(String contractnumber) {
        this.contractnumber = contractnumber;
    }

    /**
     * @return the rootmaterial
     */
    public String getRootmaterial() {
        return rootmaterial;
    }

    /**
     * @param rootmaterial the rootmaterial to set
     */
    public void setRootmaterial(String rootmaterial) {
        this.rootmaterial = rootmaterial;
    }


    public Double getReceiptcounta() {
        return receiptcounta;
    }

    public void setReceiptcounta(Double receiptcounta) {
        this.receiptcounta = receiptcounta;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    /**
     * @return the exceptiontime
     */
    public Double getExceptiontime() {
        if (exceptiontime == null) {
            exceptiontime = 0.0;
        }
        return exceptiontime;
    }

    /**
     * @param exceptiontime the exceptiontime to set
     */
    public void setExceptiontime(Double exceptiontime) {
        this.exceptiontime = exceptiontime;
    }

    /**
     * @return the countwaittime
     */
    public Double getCountwaittime() {
        if (countwaittime == null) {
            countwaittime = 0.0;
        }
        return countwaittime;
    }

    /**
     * @param countwaittime the countwaittime to set
     */
    public void setCountwaittime(Double countwaittime) {
        this.countwaittime = countwaittime;
    }

    /**
     * @return the sale
     */
    public Integer getSale() {
        if (sale == null) {
            sale = 0;
        }
        return sale;
    }

    /**
     * @param sale the sale to set
     */
    public void setSale(Integer sale) {
        this.sale = sale;
    }

    /**
     * @return the production
     */
    public Integer getProduction() {
        if (production == null) {
            production = 0;
        }
        return production;
    }

    /**
     * @param production the production to set
     */
    public void setProduction(Integer production) {
        this.production = production;
    }

    /**
     * @return the purchase
     */
    public Integer getPurchase() {
        if (purchase == null) {
            purchase = 0;
        }
        return purchase;
    }

    /**
     * @param purchase the purchase to set
     */
    public void setPurchase(Integer purchase) {
        this.purchase = purchase;
    }

    /**
     * @return the procedurepreparetime
     */
    public Double getProcedurepreparetime() {
        if (procedurepreparetime == null) {
            procedurepreparetime = 0.0;
        }
        return procedurepreparetime;
    }

    /**
     * @param procedurepreparetime the procedurepreparetime to set
     */
    public void setProcedurepreparetime(Double procedurepreparetime) {
        this.procedurepreparetime = procedurepreparetime;
    }

    /**
     * @return the procedureruntime
     */
    public Double getProcedureruntime() {
        return procedureruntime;
    }

    /**
     * @param procedureruntime the procedureruntime to set
     */
    public void setProcedureruntime(Double procedureruntime) {
        this.procedureruntime = procedureruntime;
    }

    /**
     * @return the procedurewaittingtime
     */
    public Double getProcedurewaittingtime() {
        if (procedurewaittingtime == null) {
            procedurewaittingtime = 0.0;
        }
        return procedurewaittingtime;
    }

    /**
     * @param procedurewaittingtime the procedurewaittingtime to set
     */
    public void setProcedurewaittingtime(Double procedurewaittingtime) {
        this.procedurewaittingtime = procedurewaittingtime;
    }

    /**
     * @return the procedurehandingtime
     */
    public Double getProcedurehandingtime() {
        if (procedurehandingtime == null) {
            procedurehandingtime = 0.0;
        }
        return procedurehandingtime;
    }

    /**
     * @param procedurehandingtime the procedurehandingtime to set
     */
    public void setProcedurehandingtime(Double procedurehandingtime) {
        this.procedurehandingtime = procedurehandingtime;
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getCenterid() {
        return centerid;
    }

    public void setCenterid(String centerid) {
        this.centerid = centerid;
    }

    public String getEquipmentid() {
        return equipmentid;
    }

    public void setEquipmentid(String equipmentid) {
        this.equipmentid = equipmentid;
    }

    public String getMouldid() {
        return mouldid;
    }

    public void setMouldid(String mouldid) {
        this.mouldid = mouldid;
    }

    public String getLedgerid() {
        return ledgerid;
    }

    public void setLedgerid(String ledgerid) {
        this.ledgerid = ledgerid;
    }

    public String getCompid() {
        return compid;
    }

    public void setCompid(String compid) {
        this.compid = compid;
    }

    public String getProductionorderid() {
        return productionorderid;
    }

    public void setProductionorderid(String productionorderid) {
        this.productionorderid = productionorderid;
    }

    public String getUnitsid() {
        return unitsid;
    }

    public void setUnitsid(String unitsid) {
        this.unitsid = unitsid;
    }

    public String getProcedureid() {
        return procedureid;
    }

    public void setProcedureid(String procedureid) {
        this.procedureid = procedureid;
    }

    public int getProductionorderline() {
        return productionorderline;
    }

    public void setProductionorderline(int productionorderline) {
        this.productionorderline = productionorderline;
    }

    public String getUnitsname() {
        return unitsname;
    }

    public void setUnitsname(String unitsname) {
        this.unitsname = unitsname;
    }

    public int getManagerunit() {
        return managerunit;
    }

    public void setManagerunit(int managerunit) {
        this.managerunit = managerunit;
    }

    public String getModifyuser() {
        return modifyuser;
    }

    public void setModifyuser(String modifyuser) {
        this.modifyuser = modifyuser;
    }

    public Date getModifydate() {
        return modifydate;
    }

    public void setModifydate(Date modifydate) {
        this.modifydate = modifydate;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getCreateuser() {
        return createuser;
    }

    public void setCreateuser(String createuser) {
        this.createuser = createuser;
    }


    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Date getStarttime() {
        return starttime;
    }

    public void setStarttime(Date starttime) {
        this.starttime = starttime;
    }

    public Date getEndtime() {
        return endtime;
    }

    public void setEndtime(Date endtime) {
        this.endtime = endtime;
    }

    public Date getAdjuststarttime() {
        return adjuststarttime;
    }

    public void setAdjuststarttime(Date adjuststarttime) {
        this.adjuststarttime = adjuststarttime;
    }

    public Date getAdjustendtime() {
        return adjustendtime;
    }

    public void setAdjustendtime(Date adjustendtime) {
        this.adjustendtime = adjustendtime;
    }

    public Date getPracticalstarttime() {
        return practicalstarttime;
    }

    public void setPracticalstarttime(Date practicalstarttime) {
        this.practicalstarttime = practicalstarttime;
    }

    public Date getPracticalendtime() {
        return practicalendtime;
    }

    public void setPracticalendtime(Date practicalendtime) {
        this.practicalendtime = practicalendtime;
    }

    public Date getChangestarttime() {
        return changestarttime;
    }

    public void setChangestarttime(Date changestarttime) {
        this.changestarttime = changestarttime;
    }

    public Date getChangeendtime() {
        return changeendtime;
    }

    public void setChangeendtime(Date changeendtime) {
        this.changeendtime = changeendtime;
    }

    public double getCount() {
        return count;
    }

    public void setCount(double count) {
        this.count = count;
    }

    public int getDispatchingstatus() {
        return dispatchingstatus;
    }

    public void setDispatchingstatus(int dispatchingstatus) {
        this.dispatchingstatus = dispatchingstatus;
    }

    public String getDispatchingnumber() {
        return dispatchingnumber;
    }

    public void setDispatchingnumber(String dispatchingnumber) {
        this.dispatchingnumber = dispatchingnumber;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public String getCentername() {
        return centername;
    }

    public void setCentername(String centername) {
        this.centername = centername;
    }

    public String getEquipmentname() {
        return equipmentname;
    }

    public void setEquipmentname(String equipmentname) {
        this.equipmentname = equipmentname;
    }

    public String getMouldname() {
        return mouldname;
    }

    public void setMouldname(String mouldname) {
        this.mouldname = mouldname;
    }

    public String getLedgername() {
        return ledgername;
    }

    public void setLedgername(String ledgername) {
        this.ledgername = ledgername;
    }

    public String getEmployeename() {
        return employeename;
    }

    public void setEmployeename(String employeename) {
        this.employeename = employeename;
    }

    public Double getSurplusnumber() {
        return surplusnumber;
    }

    public void setSurplusnumber(Double surplusnumber) {
        this.surplusnumber = surplusnumber;
    }

    public String getProductionsearchno() {
        return productionsearchno;
    }

    public void setProductionsearchno(String productionsearchno) {
        this.productionsearchno = productionsearchno;
    }

    public String getProductionnumber() {
        return productionnumber;
    }

    public void setProductionnumber(String productionnumber) {
        this.productionnumber = productionnumber;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public double getRuntime() {
        return runtime;
    }

    public void setRuntime(double runtime) {
        this.runtime = runtime;
    }

    public String getProductorname() {
        return productorname;
    }

    public void setProductorname(String productorname) {
        this.productorname = productorname;
    }


    public String getGroupnumber() {
        return groupnumber;
    }

    public void setGroupnumber(String groupnumber) {
        this.groupnumber = groupnumber;
    }

    public double getPlanruntime() {
        return planruntime;
    }

    public void setPlanruntime(double planruntime) {
        this.planruntime = planruntime;
    }

    public String getProductionchildsearchno() {
        return productionchildsearchno;
    }

    public void setProductionchildsearchno(String productionchildsearchno) {
        this.productionchildsearchno = productionchildsearchno;
    }

    public String getProductordesc() {
        return productordesc;
    }

    public void setProductordesc(String productordesc) {
        this.productordesc = productordesc;
    }

    public String getMeterial() {
        return meterial;
    }

    public void setMeterial(String meterial) {
        this.meterial = meterial;
    }

    public Double getMeterialcount() {
        return meterialcount;
    }

    public void setMeterialcount(Double meterialcount) {
        this.meterialcount = meterialcount;
    }

    public int getPreparestatus() {
        return preparestatus;
    }

    public void setPreparestatus(int preparestatus) {
        this.preparestatus = preparestatus;
    }

    public int getOrderstatus() {
        return orderstatus;
    }

    public void setOrderstatus(int orderstatus) {
        this.orderstatus = orderstatus;
    }

    public Date getSenddate() {
        return senddate;
    }

    public void setSenddate(Date senddate) {
        this.senddate = senddate;
    }

    public Double getStandardtime() {
        return standardtime;
    }

    public void setStandardtime(Double standardtime) {
        this.standardtime = standardtime;
    }

    public String getTimeunit() {
        return timeunit;
    }

    public void setTimeunit(String timeunit) {
        this.timeunit = timeunit;
    }

    public Double getTimewarnpercent() {
        return timewarnpercent;
    }

    public void setTimewarnpercent(Double timewarnpercent) {
        this.timewarnpercent = timewarnpercent;
    }

    public String getModuleidprocedure() {
        return moduleidprocedure;
    }

    public void setModuleidprocedure(String moduleidprocedure) {
        this.moduleidprocedure = moduleidprocedure;
    }

    public String getGroupname() {
        return groupname;
    }

    public void setGroupname(String groupname) {
        this.groupname = groupname;
    }

    public String getPersoncenterid() {
        return personcenterid;
    }

    public void setPersoncenterid(String personcenterid) {
        this.personcenterid = personcenterid;
    }

    public String getPersoncentername() {
        return personcentername;
    }

    public void setPersoncentername(String personcentername) {
        this.personcentername = personcentername;
    }

    public String getProcedurename() {
        return procedurename;
    }

    public void setProcedurename(String procedurename) {
        this.procedurename = procedurename;
    }

    public String getProductorid() {
        return productorid;
    }

    public void setProductorid(String productorid) {
        this.productorid = productorid;
    }

    public String getLineid() {
        return lineid;
    }

    public void setLineid(String lineid) {
        this.lineid = lineid;
    }

    public Integer getPrioritylevels() {
        return prioritylevels;
    }

    public void setPrioritylevels(Integer prioritylevels) {
        this.prioritylevels = prioritylevels;
    }

    public String getProcedureshortname() {
        return procedureshortname;
    }

    public void setProcedureshortname(String procedureshortname) {
        this.procedureshortname = procedureshortname;
    }

    public Integer getPrintstatus() {
        return printstatus;
    }

    public void setPrintstatus(Integer printstatus) {
        this.printstatus = printstatus;
    }

    public String getPreorderid() {
        return preorderid;
    }

    public void setPreorderid(String preorderid) {
        this.preorderid = preorderid;
    }

    public String getSerialnumber() {
        return serialnumber;
    }

    public void setSerialnumber(String serialnumber) {
        this.serialnumber = serialnumber;
    }

    public String getLevels() {
        return levels;
    }

    public void setLevels(String levels) {
        this.levels = levels;
    }

    public Integer getLockstatus() {
        return lockstatus;
    }

    public void setLockstatus(Integer lockstatus) {
        this.lockstatus = lockstatus;
    }

    public String getGroupshortname() {
        return groupshortname;
    }

    public void setGroupshortname(String groupshortname) {
        this.groupshortname = groupshortname;
    }

    public String getDrawcode() {
        if (drawcode == null) {
            drawcode = "";
        }
        return drawcode;
    }

    public void setDrawcode(String drawcode) {
        this.drawcode = drawcode;
    }

    public Double getUnqualifiedcount() {
        return unqualifiedcount == null ? 0d : unqualifiedcount;
    }

    public void setUnqualifiedcount(Double unqualifiedcount) {
        this.unqualifiedcount = unqualifiedcount;
    }

    /**
     * @return the unconfirmnumber
     */
    public Double getUnconfirmnumber() {
        return unconfirmnumber;
    }

    /**
     * @param unconfirmnumber the unconfirmnumber to set
     */
    public void setUnconfirmnumber(Double unconfirmnumber) {
        this.unconfirmnumber = unconfirmnumber;
    }

    /**
     * @return the workingnumber
     */
    public Double getWorkingnumber() {
        return workingnumber;
    }

    /**
     * @param workingnumber the workingnumber to set
     */
    public void setWorkingnumber(Double workingnumber) {
        this.workingnumber = workingnumber;
    }

    /**
     * @return the versionid
     */
    public String getVersionid() {
        return versionid;
    }

    /**
     * @param versionid the versionid to set
     */
    public void setVersionid(String versionid) {
        this.versionid = versionid;
    }

    /**
     * @return the ppruntime
     */
    public Double getPpruntime() {
        return ppruntime;
    }

    /**
     * @param ppruntime the ppruntime to set
     */
    public void setPpruntime(Double ppruntime) {
        this.ppruntime = ppruntime;
    }

    /**
     * @return the pptimenumber
     */
    public Integer getPptimenumber() {
        if (pptimenumber == null) {
            pptimenumber = 0;
        }
        return pptimenumber;
    }

    /**
     * @param pptimenumber the pptimenumber to set
     */
    public void setPptimenumber(Integer pptimenumber) {
        this.pptimenumber = pptimenumber;
    }

    public double getLastCount() {
        return lastCount;
    }

    public void setLastCount(double lastCount) {
        this.lastCount = lastCount;
    }

    public double getGetCount() {
        return getCount;
    }

    public void setGetCount(double getCount) {
        this.getCount = getCount;
    }

    public Double getLastunqualifiedcount() {
        return lastunqualifiedcount;
    }

    public void setLastunqualifiedcount(Double lastunqualifiedcount) {
        this.lastunqualifiedcount = lastunqualifiedcount;
    }

    public String getMoulddesc() {
        return moulddesc;
    }

    public void setMoulddesc(String moulddesc) {
        this.moulddesc = moulddesc;
    }

    public String getLowerShortname() {
        return lowerShortname;
    }

    public void setLowerShortname(String lowerShortname) {
        this.lowerShortname = lowerShortname;
    }

    public String getLowerEquipmentname() {
        return lowerEquipmentname;
    }

    public void setLowerEquipmentname(String lowerEquipmentname) {
        this.lowerEquipmentname = lowerEquipmentname;
    }

    public String getProductorshortname() {
        return productorshortname;
    }

    public void setProductorshortname(String productorshortname) {
        this.productorshortname = productorshortname;
    }

    public double getSumcount() {
        return sumcount;
    }

    public void setSumcount(double sumcount) {
        this.sumcount = sumcount;
    }

    public double getSumcompleted() {
        return sumcompleted;
    }

    public void setSumcompleted(double sumcompleted) {
        this.sumcompleted = sumcompleted;
    }

    public Double getLoadResidual() {
        return loadResidual;
    }

    public void setLoadResidual(Double loadResidual) {
        this.loadResidual = loadResidual;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSerialno() {
        return serialno;
    }

    public void setSerialno(String serialno) {
        this.serialno = serialno;
    }

    public Integer getIscreatebomtrack() {
        return iscreatebomtrack;
    }

    public void setIscreatebomtrack(Integer iscreatebomtrack) {
        this.iscreatebomtrack = iscreatebomtrack;
    }

    public Integer getLastLine() {
        return lastLine;
    }

    public void setLastLine(Integer lastLine) {
        this.lastLine = lastLine;
    }

    public String getCompanioname() {
        return companioname;
    }

    public void setCompanioname(String companioname) {
        this.companioname = companioname;
    }

    public String getEmployeenames() {
        return employeenames;
    }

    public void setEmployeenames(String employeenames) {
        this.employeenames = employeenames;
    }

    public String getCheckname() {
        return checkname;
    }

    public void setCheckname(String checkname) {
        this.checkname = checkname;
    }

    public String getCheckmouldid() {
        return checkmouldid;
    }

    public void setCheckmouldid(String checkmouldid) {
        this.checkmouldid = checkmouldid;
    }

    public Integer getOrderkind() {
        return orderkind;
    }

    public void setOrderkind(Integer orderkind) {
        this.orderkind = orderkind;
    }

    public String getRuntime01() {
        return runtime01;
    }

    public void setRuntime01(String runtime01) {
        this.runtime01 = runtime01;
    }

    public String getPlanruntime02() {
        return planruntime02;
    }

    public void setPlanruntime02(String planruntime02) {
        this.planruntime02 = planruntime02;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getLowercentername() {
        return lowercentername;
    }

    public void setLowercentername(String lowercentername) {
        this.lowercentername = lowercentername;
    }

    public Integer getProcessorscount() {
        return processorscount;
    }

    public void setProcessorscount(Integer processorscount) {
        this.processorscount = processorscount;
    }

    public String getCalendarid() {
        return calendarid;
    }

    public void setCalendarid(String calendarid) {
        this.calendarid = calendarid;
    }

    public Integer getCreatenumber() {
        return createnumber;
    }

    public void setCreatenumber(Integer createnumber) {
        this.createnumber = createnumber;
    }

    public String getSkipcarid() {
        return skipcarid;
    }

    public void setSkipcarid(String skipcarid) {
        this.skipcarid = skipcarid;
    }

    public String getTrendpicture() {
        return trendpicture;
    }

    public void setTrendpicture(String trendpicture) {
        this.trendpicture = trendpicture;
    }

    public String getSkipcarno() {
        return skipcarno;
    }

    public void setSkipcarno(String skipcarno) {
        this.skipcarno = skipcarno;
    }

    public String getYproductorid() {
        return yproductorid;
    }

    public void setYproductorid(String yproductorid) {
        this.yproductorid = yproductorid;
    }


    public String getYshortname() {
        return yshortname;
    }

    public void setYshortname(String yshortname) {
        this.yshortname = yshortname;
    }


    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPcolor() {
        return pcolor;
    }

    public void setPcolor(String pcolor) {
        this.pcolor = pcolor;
    }

    public String getYcolor() {
        return ycolor;
    }

    public void setYcolor(String ycolor) {
        this.ycolor = ycolor;
    }

    public void setNumber(Double number) {
        this.number = number;
    }


    public Double getPwidth() {
        return pwidth;
    }

    public void setPwidth(Double pwidth) {
        this.pwidth = pwidth;
    }

    public void setPheight(Double pheight) {
        this.pheight = pheight;
    }


    public Double getYwidth() {
        return ywidth;
    }

    public void setYwidth(Double ywidth) {
        this.ywidth = ywidth;
    }

    public Double getYheight() {
        return yheight;
    }

    public void setYheight(Double yheight) {
        this.yheight = yheight;
    }

    public Double getCirculationcount() {
        return circulationcount;
    }

    public void setCirculationcount(Double circulationcount) {
        this.circulationcount = circulationcount;
    }

    public String getEquipmentids() {
        return equipmentids;
    }

    public void setEquipmentids(String equipmentids) {
        this.equipmentids = equipmentids;
    }

    public String getFormulaproductordesc() {
        return formulaproductordesc;
    }

    public void setFormulaproductordesc(String formulaproductordesc) {
        this.formulaproductordesc = formulaproductordesc;
    }

    public Double getStartednumber() {
        return startednumber;
    }

    public void setStartednumber(Double startednumber) {
        this.startednumber = startednumber;
    }

    public String getSkipcarbarcode() {
        return skipcarbarcode;
    }

    public void setSkipcarbarcode(String skipcarbarcode) {
        this.skipcarbarcode = skipcarbarcode;
    }

    public String getStanderprocedureid() {
        return standerprocedureid;
    }

    public void setStanderprocedureid(String standerprocedureid) {
        this.standerprocedureid = standerprocedureid;
    }

    public String getEquipmentnum() {
        return equipmentnum;
    }

    public void setEquipmentnum(String equipmentnum) {
        this.equipmentnum = equipmentnum;
    }

    public Integer getProductionordertype() {
        return productionordertype;
    }

    public void setProductionordertype(Integer productionordertype) {
        this.productionordertype = productionordertype;
    }

    public Integer getTimenumber() {
        return timenumber;
    }

    public void setTimenumber(Integer timenumber) {
        this.timenumber = timenumber;
    }

    public Integer getIsshift() {
        return isshift;
    }

    public void setIsshift(Integer isshift) {
        this.isshift = isshift;
    }

    public double getDz() {
        return dz;
    }

    public void setDz(double dz) {
        this.dz = dz;
    }

    public String getGzcbm() {
        return gzcbm;
    }

    public void setGzcbm(String gzcbm) {
        this.gzcbm = gzcbm;
    }

    public String getSearchtime1() {
        return searchtime1;
    }

    public void setSearchtime1(String searchtime1) {
        this.searchtime1 = searchtime1;
    }

    public String getSearchtime2() {
        return searchtime2;
    }

    public void setSearchtime2(String searchtime2) {
        this.searchtime2 = searchtime2;
    }

    public String getBATCHCOMPONENTORDERID() {
        return BATCHCOMPONENTORDERID;
    }

    public void setBATCHCOMPONENTORDERID(String BATCHCOMPONENTORDERID) {
        this.BATCHCOMPONENTORDERID = BATCHCOMPONENTORDERID;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getPROCESSNO() {
        return PROCESSNO;
    }

    public void setPROCESSNO(String PROCESSNO) {
        this.PROCESSNO = PROCESSNO;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }
}

