package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 零件拼法表明细
 */
public class DgMomLxComponentSpellingDetail {
    /**
     * id
     */
    private String id;
    /**
     * 表头id
     */
    private String parentid;
    /**
     * 顺序号
     */
    private String momserialnumber;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 长度
     */
    private BigDecimal momlength;
    /**
     * 左抛光
     */
    private String momleftpolish;
    /**
     * 左倒角
     */
    private String momleftchamfer;
    /**
     * 左内镗
     */
    private String momleftinsideboring;
    /**
     * 左焊口
     */
    private String momleftweld;
    /**
     * 右抛光
     */
    private String momrightpolish;
    /**
     * 右倒角
     */
    private String momrightchamfer;
    /**
     * 右内镗
     */
    private String momrightinsideboring;
    /**
     * 右焊口
     */
    private String momrightweld;
    /**
     * WI文件
     */
    private String momwifile;
    /**
     * 定向
     */
    private String momorientation;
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
     * 是否余料（0：否，1：是）
     */
    private String momissurplus;
    /**
     * 使用原料id
     */
    private String momrawmaterialid;
    /**
     * 左缩口
     */
    private String momleftnecking;
    /**
     * 右缩口
     */
    private String momrightnecking;
    /**
     * 是否基准段（0：否，1：是）
     */
    private String momisstandardend;
    /**
     * 原料使用数量
     */
    private BigDecimal momusenumber;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 零件类别
     */
    private String ljlb;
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
     * 部件类型id
     */
    private String partstypeid;
    /**
     * 是否生成生产订单(0:否，1: 是)
     */
    private String momisgenerateorder;
    /**
     * 是否生成订单分批(0:否，1: 是)
     */
    private String momisgenerateorderbatch;
    /**
     * 是否生成派工单(0:否，1: 是)
     */
    private String momisgeneratedispatchorder;
    private String momworkshopld;
    /**
     * 根数
     */
    private BigDecimal momrootnumber;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 零件编码
     */
    private String compcode;
    /**
     * 弯管头
     */
    private BigDecimal mombendnumber;
    /**
     * 挤压数
     */
    private BigDecimal momextrusionnumber;
    /**
     * 备注
     */
    private String momremark;
    private BigDecimal serialnumber;
    /**
     * 弯管半径
     */
    private String mombendradius;
    /**
        是否手弯
     */
    private String momishandbend;

    private String factoryarea;
    /**
     * 分批订单id
     */
    private String momcomponentbatchid;
    private String momHBCompBatId;
    /**
     * 标准工序模板id
     */
    private String momprocesstemplateid;
    /**
     * 项目名称
     */
    private String momprojectname;
    /**
     * 部件名称
     */
    private String mompartsdrawingname;
    /**
     * 流程号编制明细id
     */
    private String mombhbzmxid;
    /**
     * 合并下料流程号编制明细id
     */
    private String mombhbzmxid1;
    /**
     * 编号
     */
    private String momcodenumber;
    /**
     * 流程号编制id
     */
    private String bhid;
    /**
     * 1筒身、0筒节
     */
    private String momtype;

    private BigDecimal momweight;
    private String ssbjid;
    private String momtjtype;
    private String momTSBMIds;
    /**
     * 左倒角单件工时
     */
    private BigDecimal momleftchamferdj;
    /**
     * 右倒角单件工时
     */
    private BigDecimal momrightchamferdj;
    /**
     * 左倒角设定工时
     */
    private BigDecimal momleftchamfersd;
    /**
     * 右倒角设定工时
     */
    private BigDecimal momrightchamfersd;
    /**
     * 左内镗单件工时
     */
    private BigDecimal momleftinsideboringdj;
    /**
     * 右内镗单件工时
     */
    private BigDecimal momrightinsideboringdj;
    /**
     * 左内镗设定工时
     */
    private BigDecimal momleftinsideboringsd;
    /**
     * 右内镗设定工时
     */
    private BigDecimal momrightinsideboringsd;
    /**
     * 左抛光单件工时
     */
    private BigDecimal momleftpolishdj;
    /**
     * 右抛光单件工时
     */
    private BigDecimal momrightpolishdj;
    /**
     * 左抛光设定工时
     */
    private BigDecimal momleftpolishsd;
    /**
     * 右抛光设定工时
     */
    private BigDecimal momrightpolishsd;
    /**
     * 机弯单件工时
     */
    private BigDecimal mommachinebenddj;
    /**
     * 机弯设定工时
     */
    private BigDecimal mommachinebendsd;
    /**
     * 机弯单根工时
     */
    private BigDecimal mommachinebenddg;
    /**
     * 手弯单件工时
     */
    private BigDecimal momhandbenddj;
    /**
     * 手弯设定工时
     */
    private BigDecimal momhandbendsd;
    /**
     * 手弯单根工时
     */
    private BigDecimal momhandbenddg;
    /**
     * 导入类型(0:整体导入，1: 单材质规格导入)
     */
    private String importType;

    public String getMomTSBMIds() {
        return momTSBMIds;
    }

    public void setMomTSBMIds(String momTSBMIds) {
        this.momTSBMIds = momTSBMIds;
    }

    public String getMomtjtype() {
        return momtjtype;
    }

    public void setMomtjtype(String momtjtype) {
        this.momtjtype = momtjtype;
    }
    public BigDecimal getMomweight() {
        return momweight;
    }

    public String getMomHBCompBatId() {
        return momHBCompBatId;
    }

    public void setMomHBCompBatId(String momHBCompBatId) {
        this.momHBCompBatId = momHBCompBatId;
    }

    public void setMomweight(BigDecimal momweight) {
        this.momweight = momweight;
    }

    public String getMombhbzmxid1() {
        return mombhbzmxid1;
    }

    public void setMombhbzmxid1(String mombhbzmxid1) {
        this.mombhbzmxid1 = mombhbzmxid1;
    }

    public String getMomtype() {
        return momtype;
    }

    public void setMomtype(String momtype) {
        this.momtype = momtype;
    }

    public String getFactoryarea() {
        return factoryarea;
    }

    public void setFactoryarea(String factoryarea) {
        this.factoryarea = factoryarea;
    }

    public String getMombendradius() {
        return mombendradius;
    }

    public void setMombendradius(String mombendradius) {
        this.mombendradius = mombendradius;
    }

    public String getMomishandbend() {
        return momishandbend;
    }

    public void setMomishandbend(String momishandbend) {
        this.momishandbend = momishandbend;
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

    public String getMomserialnumber() {
        return momserialnumber;
    }

    public void setMomserialnumber(String momserialnumber) {
        this.momserialnumber = momserialnumber;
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

    public BigDecimal getMomlength() {
        return momlength;
    }

    public void setMomlength(BigDecimal momlength) {
        this.momlength = momlength;
    }

    public String getMomleftpolish() {
        return momleftpolish;
    }

    public void setMomleftpolish(String momleftpolish) {
        this.momleftpolish = momleftpolish;
    }

    public String getMomleftchamfer() {
        return momleftchamfer;
    }

    public void setMomleftchamfer(String momleftchamfer) {
        this.momleftchamfer = momleftchamfer;
    }

    public String getMomleftinsideboring() {
        return momleftinsideboring;
    }

    public void setMomleftinsideboring(String momleftinsideboring) {
        this.momleftinsideboring = momleftinsideboring;
    }

    public String getMomleftweld() {
        return momleftweld;
    }

    public void setMomleftweld(String momleftweld) {
        this.momleftweld = momleftweld;
    }

    public String getMomrightpolish() {
        return momrightpolish;
    }

    public void setMomrightpolish(String momrightpolish) {
        this.momrightpolish = momrightpolish;
    }

    public String getMomrightchamfer() {
        return momrightchamfer;
    }

    public void setMomrightchamfer(String momrightchamfer) {
        this.momrightchamfer = momrightchamfer;
    }

    public String getMomrightinsideboring() {
        return momrightinsideboring;
    }

    public void setMomrightinsideboring(String momrightinsideboring) {
        this.momrightinsideboring = momrightinsideboring;
    }

    public String getMomrightweld() {
        return momrightweld;
    }

    public void setMomrightweld(String momrightweld) {
        this.momrightweld = momrightweld;
    }

    public String getMomwifile() {
        return momwifile;
    }

    public void setMomwifile(String momwifile) {
        this.momwifile = momwifile;
    }

    public String getMomorientation() {
        return momorientation;
    }

    public void setMomorientation(String momorientation) {
        this.momorientation = momorientation;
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

    public String getMomissurplus() {
        return momissurplus;
    }

    public void setMomissurplus(String momissurplus) {
        this.momissurplus = momissurplus;
    }

    public String getMomrawmaterialid() {
        return momrawmaterialid;
    }

    public void setMomrawmaterialid(String momrawmaterialid) {
        this.momrawmaterialid = momrawmaterialid;
    }

    public String getMomleftnecking() {
        return momleftnecking;
    }

    public void setMomleftnecking(String momleftnecking) {
        this.momleftnecking = momleftnecking;
    }

    public String getMomrightnecking() {
        return momrightnecking;
    }

    public void setMomrightnecking(String momrightnecking) {
        this.momrightnecking = momrightnecking;
    }

    public String getMomisstandardend() {
        return momisstandardend;
    }

    public void setMomisstandardend(String momisstandardend) {
        this.momisstandardend = momisstandardend;
    }

    public BigDecimal getMomusenumber() {
        return momusenumber;
    }

    public void setMomusenumber(BigDecimal momusenumber) {
        this.momusenumber = momusenumber;
    }

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }

    public String getLjlb() {
        return ljlb;
    }

    public void setLjlb(String ljlb) {
        this.ljlb = ljlb;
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

    public String getPartstypeid() {
        return partstypeid;
    }

    public void setPartstypeid(String partstypeid) {
        this.partstypeid = partstypeid;
    }

    public String getMomisgenerateorder() {
        return momisgenerateorder;
    }

    public void setMomisgenerateorder(String momisgenerateorder) {
        this.momisgenerateorder = momisgenerateorder;
    }

    public String getMomisgenerateorderbatch() {
        return momisgenerateorderbatch;
    }

    public void setMomisgenerateorderbatch(String momisgenerateorderbatch) {
        this.momisgenerateorderbatch = momisgenerateorderbatch;
    }

    public String getMomisgeneratedispatchorder() {
        return momisgeneratedispatchorder;
    }

    public void setMomisgeneratedispatchorder(String momisgeneratedispatchorder) {
        this.momisgeneratedispatchorder = momisgeneratedispatchorder;
    }

    public String getMomworkshopld() {
        return momworkshopld;
    }

    public void setMomworkshopld(String momworkshopld) {
        this.momworkshopld = momworkshopld;
    }

    public BigDecimal getMomrootnumber() {
        return momrootnumber;
    }

    public void setMomrootnumber(BigDecimal momrootnumber) {
        this.momrootnumber = momrootnumber;
    }

    public String getMomcomponentid() {
        return momcomponentid;
    }

    public void setMomcomponentid(String momcomponentid) {
        this.momcomponentid = momcomponentid;
    }

    public String getMompartorderplanid() {
        return mompartorderplanid;
    }

    public void setMompartorderplanid(String mompartorderplanid) {
        this.mompartorderplanid = mompartorderplanid;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public String getCompcode() {
        return compcode;
    }

    public void setCompcode(String compcode) {
        this.compcode = compcode;
    }

    public BigDecimal getMombendnumber() {
        return mombendnumber;
    }

    public void setMombendnumber(BigDecimal mombendnumber) {
        this.mombendnumber = mombendnumber;
    }

    public BigDecimal getMomextrusionnumber() {
        return momextrusionnumber;
    }

    public void setMomextrusionnumber(BigDecimal momextrusionnumber) {
        this.momextrusionnumber = momextrusionnumber;
    }

    public String getMomremark() {
        return momremark;
    }

    public void setMomremark(String momremark) {
        this.momremark = momremark;
    }

    public BigDecimal getSerialnumber() {
        return serialnumber;
    }

    public void setSerialnumber(BigDecimal serialnumber) {
        this.serialnumber = serialnumber;
    }

    public String getMomcomponentbatchid() {
        return momcomponentbatchid;
    }

    public void setMomcomponentbatchid(String momcomponentbatchid) {
        this.momcomponentbatchid = momcomponentbatchid;
    }

    public String getMomprocesstemplateid() {
        return momprocesstemplateid;
    }

    public void setMomprocesstemplateid(String momprocesstemplateid) {
        this.momprocesstemplateid = momprocesstemplateid;
    }

    public String getMomprojectname() {
        return momprojectname;
    }

    public void setMomprojectname(String momprojectname) {
        this.momprojectname = momprojectname;
    }

    public String getMompartsdrawingname() {
        return mompartsdrawingname;
    }

    public void setMompartsdrawingname(String mompartsdrawingname) {
        this.mompartsdrawingname = mompartsdrawingname;
    }

    public String getMombhbzmxid() {
        return mombhbzmxid;
    }

    public void setMombhbzmxid(String mombhbzmxid) {
        this.mombhbzmxid = mombhbzmxid;
    }

    public String getMomcodenumber() {
        return momcodenumber;
    }

    public void setMomcodenumber(String momcodenumber) {
        this.momcodenumber = momcodenumber;
    }

    public String getBhid() {
        return bhid;
    }

    public void setBhid(String bhid) {
        this.bhid = bhid;
    }

    public String getSsbjid() {
        return ssbjid;
    }

    public void setSsbjid(String ssbjid) {
        this.ssbjid = ssbjid;
    }

    public BigDecimal getMomleftchamferdj() {
        return momleftchamferdj;
    }

    public void setMomleftchamferdj(BigDecimal momleftchamferdj) {
        this.momleftchamferdj = momleftchamferdj;
    }

    public BigDecimal getMomrightchamferdj() {
        return momrightchamferdj;
    }

    public void setMomrightchamferdj(BigDecimal momrightchamferdj) {
        this.momrightchamferdj = momrightchamferdj;
    }

    public BigDecimal getMomleftchamfersd() {
        return momleftchamfersd;
    }

    public void setMomleftchamfersd(BigDecimal momleftchamfersd) {
        this.momleftchamfersd = momleftchamfersd;
    }

    public BigDecimal getMomrightchamfersd() {
        return momrightchamfersd;
    }

    public void setMomrightchamfersd(BigDecimal momrightchamfersd) {
        this.momrightchamfersd = momrightchamfersd;
    }

    public BigDecimal getMomleftinsideboringdj() {
        return momleftinsideboringdj;
    }

    public void setMomleftinsideboringdj(BigDecimal momleftinsideboringdj) {
        this.momleftinsideboringdj = momleftinsideboringdj;
    }

    public BigDecimal getMomrightinsideboringdj() {
        return momrightinsideboringdj;
    }

    public void setMomrightinsideboringdj(BigDecimal momrightinsideboringdj) {
        this.momrightinsideboringdj = momrightinsideboringdj;
    }

    public BigDecimal getMomleftinsideboringsd() {
        return momleftinsideboringsd;
    }

    public void setMomleftinsideboringsd(BigDecimal momleftinsideboringsd) {
        this.momleftinsideboringsd = momleftinsideboringsd;
    }

    public BigDecimal getMomrightinsideboringsd() {
        return momrightinsideboringsd;
    }

    public void setMomrightinsideboringsd(BigDecimal momrightinsideboringsd) {
        this.momrightinsideboringsd = momrightinsideboringsd;
    }

    public BigDecimal getMomleftpolishdj() {
        return momleftpolishdj;
    }

    public void setMomleftpolishdj(BigDecimal momleftpolishdj) {
        this.momleftpolishdj = momleftpolishdj;
    }

    public BigDecimal getMomrightpolishdj() {
        return momrightpolishdj;
    }

    public void setMomrightpolishdj(BigDecimal momrightpolishdj) {
        this.momrightpolishdj = momrightpolishdj;
    }

    public BigDecimal getMomleftpolishsd() {
        return momleftpolishsd;
    }

    public void setMomleftpolishsd(BigDecimal momleftpolishsd) {
        this.momleftpolishsd = momleftpolishsd;
    }

    public BigDecimal getMomrightpolishsd() {
        return momrightpolishsd;
    }

    public void setMomrightpolishsd(BigDecimal momrightpolishsd) {
        this.momrightpolishsd = momrightpolishsd;
    }

    public BigDecimal getMommachinebenddj() {
        return mommachinebenddj;
    }

    public void setMommachinebenddj(BigDecimal mommachinebenddj) {
        this.mommachinebenddj = mommachinebenddj;
    }

    public BigDecimal getMommachinebendsd() {
        return mommachinebendsd;
    }

    public void setMommachinebendsd(BigDecimal mommachinebendsd) {
        this.mommachinebendsd = mommachinebendsd;
    }

    public BigDecimal getMommachinebenddg() {
        return mommachinebenddg;
    }

    public void setMommachinebenddg(BigDecimal mommachinebenddg) {
        this.mommachinebenddg = mommachinebenddg;
    }

    public BigDecimal getMomhandbenddj() {
        return momhandbenddj;
    }

    public void setMomhandbenddj(BigDecimal momhandbenddj) {
        this.momhandbenddj = momhandbenddj;
    }

    public BigDecimal getMomhandbendsd() {
        return momhandbendsd;
    }

    public void setMomhandbendsd(BigDecimal momhandbendsd) {
        this.momhandbendsd = momhandbendsd;
    }

    public BigDecimal getMomhandbenddg() {
        return momhandbenddg;
    }

    public void setMomhandbenddg(BigDecimal momhandbenddg) {
        this.momhandbenddg = momhandbenddg;
    }

    public String getImportType() {
        return importType;
    }

    public void setImportType(String importType) {
        this.importType = importType;
    }
}
