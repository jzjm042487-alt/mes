package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 落料单自动焊
 */
public class DgMomLxBlankingSheetZdh {
    /**
     * 自动焊id
     */
    private String id;
    /**
     * 落料单id
     */
    private String parentid;
    /**
     * 版本
     */
    private Date version;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 部件名称
     */
    private String mompartdrawingname;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 所需长度
     */
    private BigDecimal momrequiredlength;
    /**
     * 所需数量
     */
    private BigDecimal momrequirednumber;
    /**
     * 小屏形式
     */
    private String momsmallscreenform;
    /**
     * 拼屏形式
     */
    private String momsplicingscreenform;
    /**
     * 扁钢长度
     */
    private BigDecimal momflatsteellength;
    /**
     * 扁钢宽度
     */
    private BigDecimal momflatsteelwidth;
    /**
     * 焊接长度
     */
    private BigDecimal momweldlength;
    /**
     * 节距
     */
    private BigDecimal momsectiondistance;
    /**
     * 气割形式
     */
    private String momgascuttingform;
    /**
     * 简图编号
     */
    private String momsketchno;
    /**
     * 简图id
     */
    private String momsketchid;
    /**
     * 是否成排弯
     */
    private String momisbending;
    /**
     * 合并长度
     */
    private BigDecimal mommergelength;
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
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     *  弯曲方向
     */
    private String mombendingdirection;
    /**
     * 边沿扁钢
     */
    private String momedgeflatsteel;
    /**
     * 转序
     */
    private String momreorder;
    /**
     * 转序数量
     */
    private BigDecimal momreordernumber;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 零件名称
     */
    private String mompartname;
    /**
     * 拼屏组
     */
    private String momsplicingscreengroup;
    /**
     * 拼屏顺序
     */
    private BigDecimal momsplicingscreenorder;
    /**
     * 首扁钢
     */
    private BigDecimal momheadflatsteel;
    /**
     * 尾扁钢
     */
    private BigDecimal momtailflatsteel;
    /**
     * 屏数
     */
    private BigDecimal momscreennumber;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 手工装焊
     */
    private String momhandwelding;
    /**
     * 右节距
     */
    private BigDecimal momrightsectiondistance;
    /**
     * 备注
     */
    private String momremark;
    /**
     * 扁钢方位
     */
    private String momflatsteelbearing;
    /**
     * 扁钢位置1
     */
    private BigDecimal momflatsteelposition1;
    /**
     * 扁钢位置2
     */
    private BigDecimal momflatsteelposition2;
    /**
     * 焊接位置1
     */
    private BigDecimal momweldingposition1;
    /**
     * 焊接位置2
     */
    private BigDecimal momweldingposition2;
    /**
     * 焊接位置3
     */
    private BigDecimal momweldingposition3;
    /**
     * 焊接位置4
     */
    private BigDecimal momweldingposition4;
    /**
     * 斜率
     */
    private BigDecimal momslope;
    /**
     * 装配简图
     */
    private String momassemblysketch;
    /**
     * 基准端
     */
    private String momdatumterminal;
    /**
     * 成排弯端
     */
    private String mombendingend;
    /**
     *合并下料
     */
    private String mommergematerials;
    /**
     *合并数量
     */
    private BigDecimal mommergenumber;

    /**
     *合并前长度
     */
    private String momby3;
    private String momweldingattachmentid;
    private String momassemblyattachmentid;
    /**
     * 装配简图id
     */
    private String momassemblysketchid;
    private String diagramfileup;
    private String zpdiagramfileup;
    /**
     * 行号
     */
    private BigDecimal momlinenumber;
    /**
     * 列号
     */
    private BigDecimal momcolumnnumber;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    /**
     * 左侧倾斜方向
     */
    private String momlefttiltdirection;
    /**
     * 右侧倾斜方向
     */
    private String momrighttiltdirection;
    /**
     * 挖孔数量
     */
    private BigDecimal momholenumber;
    /**
     * 添加来源（0：画图  1：行添加）
     */
    private String source;
    /**
     * 打孔信息
     */
    private String momholeinfo;
    /**
     * 编制状态
     *
     */
    private String momcompilationstatus;
    /**
     * 气割扁钢1
     */
    private BigDecimal momgascuttingflatsteel1;
    /**
     * 气割扁钢2
     */
    private BigDecimal momgascuttingflatsteel2;

    private List<HoleInfo> holeInfoList;
    /**
     * 方向  0：横向 1：纵向
     */
    private String momdirection;
    /**
     * 左余量
     */
    private BigDecimal momleftmargin;
    /**
     * 右余量
     */
    private BigDecimal momrightmargin;
    /**
     * 上余量
     */
    private BigDecimal momuppermargin;
    /**
     * 下余量
     */
    private BigDecimal momlowermargin;
    /**
     * 设计长度
     */
    private BigDecimal momdesignlength;
    /**
     * 孔组件编号
     */
    private String momholeassemblyno;
    /**
     * 装配管 0或者null:否   1：是
     */
    private String isAssemblyPipe;
    /**
     * 缩进距离
     */
    private  String momindentationdistance;
    /**
     * 是否孔组件 0或者null:否   1：是
     */
    private String isholecomponent;
    /**
     * 复制次大屏数据
     */
    private List<ZdhCopy> copydata;
    private String momrootid;
    /**
     * 旋转
     */
    private BigDecimal rotate;
    /**
     *  图形是否翻转
     */
    private String flip;
    /**
     * 备注
     */
    private String comments;
    /**
     * 向（左/右）偏移
     */
    private String momoffsetdirection;
    /**
     * 间距值标记侧（左/右）
     */
    private String momspacingside;
    /**
     * 编组编号
     */
    private String momformationnumber;
    /**
     * 编组编码
     */
    private String momformationcode;
    /**
     * 创建时间
     */
    private String create_date;
    /**
     * 图形数据 MOMKZJSKETCHID
     */
    private String momgraphdata;
    /**
     * 异种钢备料数据
     */
    private List<DgMomLxBlankingSheetBl> blList;

    /**
     * 孔组件图片id
     */
    private String momkzjsketchid;
    /**
     * 管屏装配焊缝记录列表
     */
    private List<AssemblyWeldingRecord> weldingRecordList;
    /**
     * 数据项列表
     */
    private List<DgMomLxBlankingSheetBl> dataItemList;

    /**
     * 关联的自动焊数据
     */
    private List<DgMomLxBlankingSheetZdh> childList;
    /**
     * 关联的自动焊ID
     */
    private String momby4;
    /**
     * 总对接焊口数
     */
    private BigDecimal totalbuttwelds;
    /**
     * 对接焊口数
     *
     */
    private BigDecimal buttweldjointcount;
    /**
     * 自动焊图片id
     */
    private String zdhImageId;
    /**
     * 总图图片id
     */
    private String generalImageId;
    /**
     * 规格形式（拼接后的FORM信息）
     */
    private String momform;
    /**
     * 是否共用段  0：否  1：是
     */
    private String iscommonsection;
    /**
     * 借用部件计划id
     */
    private String borrowweldid;
    private String isborrow;
    /**
     *  借用零件图号
     */
    private String momby5;
    /**
     * 是否合并下料  0：否  1：是
     */
    private String momby6;
    /**
     * 是否接长  0：否  1：是
     */
    private String isExtended;

    public String getMomby3() {
        return momby3;
    }

    public void setMomby3(String momby3) {
        this.momby3 = momby3;
    }

    public String getMommergematerials() {
        return mommergematerials;
    }

    public void setMommergematerials(String mommergematerials) {
        this.mommergematerials = mommergematerials;
    }

    public BigDecimal getMommergenumber() {
        return mommergenumber;
    }

    public void setMommergenumber(BigDecimal mommergenumber) {
        this.mommergenumber = mommergenumber;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public Date getVersion() {
        return version;
    }

    public void setVersion(Date version) {
        this.version = version;
    }

    public String getMompartorderplanid() {
        return mompartorderplanid;
    }

    public void setMompartorderplanid(String mompartorderplanid) {
        this.mompartorderplanid = mompartorderplanid;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }

    public String getMompartdrawingno() {
        return mompartdrawingno;
    }

    public void setMompartdrawingno(String mompartdrawingno) {
        this.mompartdrawingno = mompartdrawingno;
    }

    public String getMompartdrawingname() {
        return mompartdrawingname;
    }

    public void setMompartdrawingname(String mompartdrawingname) {
        this.mompartdrawingname = mompartdrawingname;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }
    public String getMomsmallscreenform() {
        return momsmallscreenform;
    }

    public void setMomsmallscreenform(String momsmallscreenform) {
        this.momsmallscreenform = momsmallscreenform;
    }

    public String getMomsplicingscreenform() {
        return momsplicingscreenform;
    }

    public void setMomsplicingscreenform(String momsplicingscreenform) {
        this.momsplicingscreenform = momsplicingscreenform;
    }

    public String getMomgascuttingform() {
        return momgascuttingform;
    }

    public void setMomgascuttingform(String momgascuttingform) {
        this.momgascuttingform = momgascuttingform;
    }

    public String getMomsketchno() {
        return momsketchno;
    }

    public void setMomsketchno(String momsketchno) {
        this.momsketchno = momsketchno;
    }

    public String getMomsketchid() {
        return momsketchid;
    }

    public void setMomsketchid(String momsketchid) {
        this.momsketchid = momsketchid;
    }

    public String getMomlsabandon() {
        return momlsabandon;
    }

    public void setMomlsabandon(String momlsabandon) {
        this.momlsabandon = momlsabandon;
    }

    public String getMomdatastate() {
        return momdatastate;
    }

    public void setMomdatastate(String momdatastate) {
        this.momdatastate = momdatastate;
    }

    public String getWorkshopid() {
        return workshopid;
    }

    public void setWorkshopid(String workshopid) {
        this.workshopid = workshopid;
    }

    public String getMomcreateedit_createdby() {
        return momcreateedit_createdby;
    }

    public void setMomcreateedit_createdby(String momcreateedit_createdby) {
        this.momcreateedit_createdby = momcreateedit_createdby;
    }

    public Date getMomcreateedit_createdon() {
        return momcreateedit_createdon;
    }

    public void setMomcreateedit_createdon(Date momcreateedit_createdon) {
        this.momcreateedit_createdon = momcreateedit_createdon;
    }

    public String getMomisbending() {
        return momisbending;
    }

    public void setMomisbending(String momisbending) {
        this.momisbending = momisbending;
    }

    public BigDecimal getMomrequiredlength() {
        return momrequiredlength;
    }

    public void setMomrequiredlength(BigDecimal momrequiredlength) {
        this.momrequiredlength = momrequiredlength;
    }

    public BigDecimal getMomrequirednumber() {
        return momrequirednumber;
    }

    public void setMomrequirednumber(BigDecimal momrequirednumber) {
        this.momrequirednumber = momrequirednumber;
    }

    public BigDecimal getMomflatsteellength() {
        return momflatsteellength;
    }

    public void setMomflatsteellength(BigDecimal momflatsteellength) {
        this.momflatsteellength = momflatsteellength;
    }

    public BigDecimal getMomweldlength() {
        return momweldlength;
    }

    public void setMomweldlength(BigDecimal momweldlength) {
        this.momweldlength = momweldlength;
    }

    public BigDecimal getMomsectiondistance() {
        return momsectiondistance;
    }

    public void setMomsectiondistance(BigDecimal momsectiondistance) {
        this.momsectiondistance = momsectiondistance;
    }

    public BigDecimal getMommergelength() {
        return mommergelength;
    }

    public void setMommergelength(BigDecimal mommergelength) {
        this.mommergelength = mommergelength;
    }

    public String getMombendingdirection() {
        return mombendingdirection;
    }

    public void setMombendingdirection(String mombendingdirection) {
        this.mombendingdirection = mombendingdirection;
    }

    public String getMomedgeflatsteel() {
        return momedgeflatsteel;
    }

    public void setMomedgeflatsteel(String momedgeflatsteel) {
        this.momedgeflatsteel = momedgeflatsteel;
    }

    public String getMomreorder() {
        return momreorder;
    }

    public void setMomreorder(String momreorder) {
        this.momreorder = momreorder;
    }

    public BigDecimal getMomreordernumber() {
        return momreordernumber;
    }

    public void setMomreordernumber(BigDecimal momreordernumber) {
        this.momreordernumber = momreordernumber;
    }

    public String getMomcomponentid() {
        return momcomponentid;
    }

    public void setMomcomponentid(String momcomponentid) {
        this.momcomponentid = momcomponentid;
    }

    public String getMompartname() {
        return mompartname;
    }

    public void setMompartname(String mompartname) {
        this.mompartname = mompartname;
    }

    public String getMomsplicingscreengroup() {
        return momsplicingscreengroup;
    }

    public void setMomsplicingscreengroup(String momsplicingscreengroup) {
        this.momsplicingscreengroup = momsplicingscreengroup;
    }

    public BigDecimal getMomsplicingscreenorder() {
        return momsplicingscreenorder;
    }

    public void setMomsplicingscreenorder(BigDecimal momsplicingscreenorder) {
        this.momsplicingscreenorder = momsplicingscreenorder;
    }

    public BigDecimal getMomheadflatsteel() {
        return momheadflatsteel;
    }

    public void setMomheadflatsteel(BigDecimal momheadflatsteel) {
        this.momheadflatsteel = momheadflatsteel;
    }

    public BigDecimal getMomtailflatsteel() {
        return momtailflatsteel;
    }

    public void setMomtailflatsteel(BigDecimal momtailflatsteel) {
        this.momtailflatsteel = momtailflatsteel;
    }

    public BigDecimal getMomscreennumber() {
        return momscreennumber;
    }

    public void setMomscreennumber(BigDecimal momscreennumber) {
        this.momscreennumber = momscreennumber;
    }

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
    }

    public String getMomspecification() {
        return momspecification;
    }

    public void setMomspecification(String momspecification) {
        this.momspecification = momspecification;
    }

    public String getMomhandwelding() {
        return momhandwelding;
    }

    public void setMomhandwelding(String momhandwelding) {
        this.momhandwelding = momhandwelding;
    }

    public BigDecimal getMomrightsectiondistance() {
        return momrightsectiondistance;
    }

    public void setMomrightsectiondistance(BigDecimal momrightsectiondistance) {
        this.momrightsectiondistance = momrightsectiondistance;
    }

    public String getMomremark() {
        return momremark;
    }

    public void setMomremark(String momremark) {
        this.momremark = momremark;
    }

    public String getMomflatsteelbearing() {
        return momflatsteelbearing;
    }

    public void setMomflatsteelbearing(String momflatsteelbearing) {
        this.momflatsteelbearing = momflatsteelbearing;
    }

    public BigDecimal getMomflatsteelposition1() {
        return momflatsteelposition1;
    }

    public void setMomflatsteelposition1(BigDecimal momflatsteelposition1) {
        this.momflatsteelposition1 = momflatsteelposition1;
    }

    public BigDecimal getMomflatsteelposition2() {
        return momflatsteelposition2;
    }

    public void setMomflatsteelposition2(BigDecimal momflatsteelposition2) {
        this.momflatsteelposition2 = momflatsteelposition2;
    }

    public BigDecimal getMomweldingposition1() {
        return momweldingposition1;
    }

    public void setMomweldingposition1(BigDecimal momweldingposition1) {
        this.momweldingposition1 = momweldingposition1;
    }

    public BigDecimal getMomweldingposition2() {
        return momweldingposition2;
    }

    public void setMomweldingposition2(BigDecimal momweldingposition2) {
        this.momweldingposition2 = momweldingposition2;
    }

    public BigDecimal getMomslope() {
        return momslope;
    }

    public void setMomslope(BigDecimal momslope) {
        this.momslope = momslope;
    }

    public String getMomassemblysketch() {
        return momassemblysketch;
    }

    public void setMomassemblysketch(String momassemblysketch) {
        this.momassemblysketch = momassemblysketch;
    }

    public String getMomdatumterminal() {
        return momdatumterminal;
    }

    public void setMomdatumterminal(String momdatumterminal) {
        this.momdatumterminal = momdatumterminal;
    }

    public String getMombendingend() {
        return mombendingend;
    }

    public void setMombendingend(String mombendingend) {
        this.mombendingend = mombendingend;
    }

    public String getMomweldingattachmentid() {
        return momweldingattachmentid;
    }

    public void setMomweldingattachmentid(String momweldingattachmentid) {
        this.momweldingattachmentid = momweldingattachmentid;
    }

    public String getMomassemblyattachmentid() {
        return momassemblyattachmentid;
    }

    public void setMomassemblyattachmentid(String momassemblyattachmentid) {
        this.momassemblyattachmentid = momassemblyattachmentid;
    }

    public String getMomassemblysketchid() {
        return momassemblysketchid;
    }

    public void setMomassemblysketchid(String momassemblysketchid) {
        this.momassemblysketchid = momassemblysketchid;
    }

    public String getDiagramfileup() {
        return diagramfileup;
    }

    public void setDiagramfileup(String diagramfileup) {
        this.diagramfileup = diagramfileup;
    }

    public String getZpdiagramfileup() {
        return zpdiagramfileup;
    }

    public void setZpdiagramfileup(String zpdiagramfileup) {
        this.zpdiagramfileup = zpdiagramfileup;
    }

    public BigDecimal getMomlinenumber() {
        return momlinenumber;
    }

    public void setMomlinenumber(BigDecimal momlinenumber) {
        this.momlinenumber = momlinenumber;
    }

    public BigDecimal getMomcolumnnumber() {
        return momcolumnnumber;
    }

    public void setMomcolumnnumber(BigDecimal momcolumnnumber) {
        this.momcolumnnumber = momcolumnnumber;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getMomlefttiltdirection() {
        return momlefttiltdirection;
    }

    public void setMomlefttiltdirection(String momlefttiltdirection) {
        this.momlefttiltdirection = momlefttiltdirection;
    }

    public String getMomrighttiltdirection() {
        return momrighttiltdirection;
    }

    public void setMomrighttiltdirection(String momrighttiltdirection) {
        this.momrighttiltdirection = momrighttiltdirection;
    }

    public BigDecimal getMomholenumber() {
        return momholenumber;
    }

    public void setMomholenumber(BigDecimal momholenumber) {
        this.momholenumber = momholenumber;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getMomholeinfo() {
        return momholeinfo;
    }

    public void setMomholeinfo(String momholeinfo) {
        this.momholeinfo = momholeinfo;
    }

    public List<HoleInfo> getHoleInfoList() {
        return holeInfoList;
    }

    public void setHoleInfoList(List<HoleInfo> holeInfoList) {
        this.holeInfoList = holeInfoList;
    }

    public BigDecimal getMomflatsteelwidth() {
        return momflatsteelwidth;
    }

    public void setMomflatsteelwidth(BigDecimal momflatsteelwidth) {
        this.momflatsteelwidth = momflatsteelwidth;
    }

    public String getMomcompilationstatus() {
        return momcompilationstatus;
    }

    public void setMomcompilationstatus(String momcompilationstatus) {
        this.momcompilationstatus = momcompilationstatus;
    }

    public BigDecimal getMomgascuttingflatsteel1() {
        return momgascuttingflatsteel1;
    }

    public void setMomgascuttingflatsteel1(BigDecimal momgascuttingflatsteel1) {
        this.momgascuttingflatsteel1 = momgascuttingflatsteel1;
    }

    public BigDecimal getMomgascuttingflatsteel2() {
        return momgascuttingflatsteel2;
    }

    public void setMomgascuttingflatsteel2(BigDecimal momgascuttingflatsteel2) {
        this.momgascuttingflatsteel2 = momgascuttingflatsteel2;
    }

    public String getMomdirection() {
        return momdirection;
    }

    public void setMomdirection(String momdirection) {
        this.momdirection = momdirection;
    }

    public BigDecimal getMomleftmargin() {
        return momleftmargin;
    }

    public void setMomleftmargin(BigDecimal momleftmargin) {
        this.momleftmargin = momleftmargin;
    }

    public BigDecimal getMomrightmargin() {
        return momrightmargin;
    }

    public void setMomrightmargin(BigDecimal momrightmargin) {
        this.momrightmargin = momrightmargin;
    }

    public BigDecimal getMomuppermargin() {
        return momuppermargin;
    }

    public void setMomuppermargin(BigDecimal momuppermargin) {
        this.momuppermargin = momuppermargin;
    }

    public BigDecimal getMomlowermargin() {
        return momlowermargin;
    }

    public void setMomlowermargin(BigDecimal momlowermargin) {
        this.momlowermargin = momlowermargin;
    }

    public BigDecimal getMomdesignlength() {
        return momdesignlength;
    }

    public void setMomdesignlength(BigDecimal momdesignlength) {
        this.momdesignlength = momdesignlength;
    }

    public String getMomholeassemblyno() {
        return momholeassemblyno;
    }

    public void setMomholeassemblyno(String momholeassemblyno) {
        this.momholeassemblyno = momholeassemblyno;
    }

    public String getIsAssemblyPipe() {
        return isAssemblyPipe;
    }

    public void setIsAssemblyPipe(String isAssemblyPipe) {
        this.isAssemblyPipe = isAssemblyPipe;
    }

    public String getMomindentationdistance() {
        return momindentationdistance;
    }

    public void setMomindentationdistance(String momindentationdistance) {
        this.momindentationdistance = momindentationdistance;
    }

    public String getIsholecomponent() {
        return isholecomponent;
    }

    public void setIsholecomponent(String isholecomponent) {
        this.isholecomponent = isholecomponent;
    }

    public List<ZdhCopy> getCopydata() {
        return copydata;
    }

    public void setCopydata(List<ZdhCopy> copydata) {
        this.copydata = copydata;
    }

    public String getMomrootid() {
        return momrootid;
    }

    public void setMomrootid(String momrootid) {
        this.momrootid = momrootid;
    }

    public BigDecimal getRotate() {
        return rotate;
    }

    public void setRotate(BigDecimal rotate) {
        this.rotate = rotate;
    }

    public BigDecimal getMomweldingposition3() {
        return momweldingposition3;
    }

    public void setMomweldingposition3(BigDecimal momweldingposition3) {
        this.momweldingposition3 = momweldingposition3;
    }

    public BigDecimal getMomweldingposition4() {
        return momweldingposition4;
    }

    public void setMomweldingposition4(BigDecimal momweldingposition4) {
        this.momweldingposition4 = momweldingposition4;
    }

    public String getFlip() {
        return flip;
    }

    public void setFlip(String flip) {
        this.flip = flip;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getMomoffsetdirection() {
        return momoffsetdirection;
    }

    public void setMomoffsetdirection(String momoffsetdirection) {
        this.momoffsetdirection = momoffsetdirection;
    }

    public String getMomspacingside() {
        return momspacingside;
    }

    public void setMomspacingside(String momspacingside) {
        this.momspacingside = momspacingside;
    }

    public String getMomformationnumber() {
        return momformationnumber;
    }

    public void setMomformationnumber(String momformationnumber) {
        this.momformationnumber = momformationnumber;
    }

    public String getMomformationcode() {
        return momformationcode;
    }

    public void setMomformationcode(String momformationcode) {
        this.momformationcode = momformationcode;
    }

    public String getCreate_date() {
        return create_date;
    }

    public void setCreate_date(String create_date) {
        this.create_date = create_date;
    }

    public String getMomgraphdata() {
        return momgraphdata;
    }

    public void setMomgraphdata(String momgraphdata) {
        this.momgraphdata = momgraphdata;
    }

    public List<DgMomLxBlankingSheetBl> getBlList() {
        return blList;
    }

    public void setBlList(List<DgMomLxBlankingSheetBl> blList) {
        this.blList = blList;
    }

    public String getMomkzjsketchid() {
        return momkzjsketchid;
    }

    public void setMomkzjsketchid(String momkzjsketchid) {
        this.momkzjsketchid = momkzjsketchid;
    }

    public List<AssemblyWeldingRecord> getWeldingRecordList() {
        return weldingRecordList;
    }

    public void setWeldingRecordList(List<AssemblyWeldingRecord> weldingRecordList) {
        this.weldingRecordList = weldingRecordList;
    }

    public List<DgMomLxBlankingSheetBl> getDataItemList() {
        return dataItemList;
    }

    public void setDataItemList(List<DgMomLxBlankingSheetBl> dataItemList) {
        this.dataItemList = dataItemList;
    }

    public List<DgMomLxBlankingSheetZdh> getChildList() {
        return childList;
    }

    public void setChildList(List<DgMomLxBlankingSheetZdh> childList) {
        this.childList = childList;
    }

    public String getMomby4() {
        return momby4;
    }

    public void setMomby4(String momby4) {
        this.momby4 = momby4;
    }

    public BigDecimal getTotalbuttwelds() {
        return totalbuttwelds;
    }

    public void setTotalbuttwelds(BigDecimal totalbuttwelds) {
        this.totalbuttwelds = totalbuttwelds;
    }

    public BigDecimal getButtweldjointcount() {
        return buttweldjointcount;
    }

    public void setButtweldjointcount(BigDecimal buttweldjointcount) {
        this.buttweldjointcount = buttweldjointcount;
    }

    public String getZdhImageId() {
        return zdhImageId;
    }

    public void setZdhImageId(String zdhImageId) {
        this.zdhImageId = zdhImageId;
    }

    public String getGeneralImageId() {
        return generalImageId;
    }

    public void setGeneralImageId(String generalImageId) {
        this.generalImageId = generalImageId;
    }

    public String getMomform() {
        return momform;
    }

    public void setMomform(String momform) {
        this.momform = momform;
    }

    public String getIscommonsection() {
        return iscommonsection;
    }

    public void setIscommonsection(String iscommonsection) {
        this.iscommonsection = iscommonsection;
    }

    public String getBorrowweldid() {
        return borrowweldid;
    }

    public void setBorrowweldid(String borrowweldid) {
        this.borrowweldid = borrowweldid;
    }

    public String getIsborrow() {
        return isborrow;
    }

    public void setIsborrow(String isborrow) {
        this.isborrow = isborrow;
    }

    public String getMomby5() {
        return momby5;
    }

    public void setMomby5(String momby5) {
        this.momby5 = momby5;
    }

    public String getMomby6() {
        return momby6;
    }

    public void setMomby6(String momby6) {
        this.momby6 = momby6;
    }

    public String getIsExtended() {
        return isExtended;
    }

    public void setIsExtended(String isExtended) {
        this.isExtended = isExtended;
    }
}


