package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;

public class DgMomLxBlankingSheetWg {
    /**
     * 弯管id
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
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 管屏图号
     */
    private String momtubepaneldrawingno;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 生产类型
     */
    private String momproductiontype;
    /**
     * 孔组件编号
     */
    private String momholeassemblyno;
    /**
     * 弯管图号
     */
    private String mombenddrawingno;
    /**
     * 管子长度
     */
    private BigDecimal momrequiredlength;
    /**
     * 需求数量
     */
    private BigDecimal momrequirednumber;
    /**
     * 左侧直管段长度
     */
    private BigDecimal momleftstraightlength;
    /**
     * 右侧直管段长度
     */
    private BigDecimal momrightstraightlength;
    /**
     * 弯管头数量
     */
    private BigDecimal momelbowheadnumber;
    /**
     * 合并长度
     */
    private BigDecimal mommergelength;
    /**
     * 弯曲半径
     */
    private String mombendingradius;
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
    private BigDecimal length;
    /**
     * 分页使用
     */
    private BigDecimal rn;
    /**
     * 上侧直管段长度
     */
    private BigDecimal momupperstraightlength;
    /**
     * 下侧直管段长度
     */
    private BigDecimal momlowerstraightlength;
    /**
     * 简图编号
     */
    private String momschematicno;
    /**
     * 已排料数量
     */
    private BigDecimal momlayoutednumber;
    /**
     * 排料主表id
     */
    private String momby1;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 零件名称
     */
    private String mompartname;
    /**
     * 落料长度
     */
    private BigDecimal momblankinglength;
    /**
     * 转序
     */
    private String momreorder;
    /**
     * 转序数量
     */
    private BigDecimal momreordernumber;
    /**
     * 正反各半
     */
    private String momhalffrontandback;
    /**
     * 管组编号
     */
    private String momtubenumber;
    /**
     * 备注
     */
    private String momremark;
    /**
     * 直段长度1
     */
    private String momstraightlength1;
    /**
     * 直段长度2
     */
    private String momstraightlength2;
    /**
     * 直段长度3
     */
    private String momstraightlength3;
    /**
     * 直段长度4
     */
    private String momstraightlength4;
    /**
     * 装配简图
     */
    private String momassemblysketch;
    /**
     * 简图附件id
     */
    private String momwgattachmentid;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    /**
     * 简图id
     */
    private String momsketchid;
    /**
     * 弯曲半径R1
     */
    private String mombendingradiusr1;
    /**
     * 弯曲半径R2
     */
    private String mombendingradiusr2;
    /**
     * 展开长度
     */
    private BigDecimal momunfoldedlength;
    /**
     * 上(A)端
     */
    private String momupperend;
    /**
     * 下(B)端
     */
    private String momlowerend;
    /**
     * 单根弯管头数量
     */
    private BigDecimal momsingleelbowheadnumber;
    /**
     * C端长度
     */
    private String momcend;
    /**
     * L1端长度
     */
    private BigDecimal moml1length;
    /**
     * L2长度
     */
    private BigDecimal moml2length;
    /**
     * L3长度
     */
    private BigDecimal moml3length;
    /**
     * L4长度
     */
    private BigDecimal moml4length;
    /**
     * X长度
     */
    private BigDecimal momxlength;
    /**
     * Y长度
     */
    private BigDecimal momylength;
    /**
     * Z长度
     */
    private BigDecimal momzlength;
    /**
     * 弯管图号2
     */
    private String mombenddrawingno2;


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

    public String getMomtubepaneldrawingno() {
        return momtubepaneldrawingno;
    }

    public void setMomtubepaneldrawingno(String momtubepaneldrawingno) {
        this.momtubepaneldrawingno = momtubepaneldrawingno;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public String getMomproductiontype() {
        return momproductiontype;
    }

    public void setMomproductiontype(String momproductiontype) {
        this.momproductiontype = momproductiontype;
    }

    public String getMomholeassemblyno() {
        return momholeassemblyno;
    }

    public void setMomholeassemblyno(String momholeassemblyno) {
        this.momholeassemblyno = momholeassemblyno;
    }

    public String getMombenddrawingno() {
        return mombenddrawingno;
    }

    public void setMombenddrawingno(String mombenddrawingno) {
        this.mombenddrawingno = mombenddrawingno;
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

    public BigDecimal getMomleftstraightlength() {
        return momleftstraightlength;
    }

    public void setMomleftstraightlength(BigDecimal momleftstraightlength) {
        this.momleftstraightlength = momleftstraightlength;
    }

    public BigDecimal getMomrightstraightlength() {
        return momrightstraightlength;
    }

    public void setMomrightstraightlength(BigDecimal momrightstraightlength) {
        this.momrightstraightlength = momrightstraightlength;
    }

    public BigDecimal getMomelbowheadnumber() {
        return momelbowheadnumber;
    }

    public void setMomelbowheadnumber(BigDecimal momelbowheadnumber) {
        this.momelbowheadnumber = momelbowheadnumber;
    }

    public BigDecimal getMommergelength() {
        return mommergelength;
    }

    public void setMommergelength(BigDecimal mommergelength) {
        this.mommergelength = mommergelength;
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

    public String getMombendingradius() {
        return mombendingradius;
    }

    public void setMombendingradius(String mombendingradius) {
        this.mombendingradius = mombendingradius;
    }

    public BigDecimal getLength() {
        return length;
    }

    public void setLength(BigDecimal length) {
        this.length = length;
    }

    public BigDecimal getRn() {
        return rn;
    }

    public void setRn(BigDecimal rn) {
        this.rn = rn;
    }

    public BigDecimal getMomupperstraightlength() {
        return momupperstraightlength;
    }

    public void setMomupperstraightlength(BigDecimal momupperstraightlength) {
        this.momupperstraightlength = momupperstraightlength;
    }

    public BigDecimal getMomlowerstraightlength() {
        return momlowerstraightlength;
    }

    public void setMomlowerstraightlength(BigDecimal momlowerstraightlength) {
        this.momlowerstraightlength = momlowerstraightlength;
    }

    public String getMomschematicno() {
        return momschematicno;
    }

    public void setMomschematicno(String momschematicno) {
        this.momschematicno = momschematicno;
    }

    public BigDecimal getMomlayoutednumber() {
        return momlayoutednumber;
    }

    public void setMomlayoutednumber(BigDecimal momlayoutednumber) {
        this.momlayoutednumber = momlayoutednumber;
    }

    public String getMomby1() {
        return momby1;
    }

    public void setMomby1(String momby1) {
        this.momby1 = momby1;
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

    public BigDecimal getMomblankinglength() {
        return momblankinglength;
    }

    public void setMomblankinglength(BigDecimal momblankinglength) {
        this.momblankinglength = momblankinglength;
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

    public String getMomhalffrontandback() {
        return momhalffrontandback;
    }

    public void setMomhalffrontandback(String momhalffrontandback) {
        this.momhalffrontandback = momhalffrontandback;
    }

    public String getMomtubenumber() {
        return momtubenumber;
    }

    public void setMomtubenumber(String momtubenumber) {
        this.momtubenumber = momtubenumber;
    }

    public String getMomremark() {
        return momremark;
    }

    public void setMomremark(String momremark) {
        this.momremark = momremark;
    }

    public String getMomstraightlength1() {
        return momstraightlength1;
    }

    public void setMomstraightlength1(String momstraightlength1) {
        this.momstraightlength1 = momstraightlength1;
    }

    public String getMomstraightlength3() {
        return momstraightlength3;
    }

    public void setMomstraightlength3(String momstraightlength3) {
        this.momstraightlength3 = momstraightlength3;
    }

    public String getMomstraightlength2() {
        return momstraightlength2;
    }

    public void setMomstraightlength2(String momstraightlength2) {
        this.momstraightlength2 = momstraightlength2;
    }

    public String getMomstraightlength4() {
        return momstraightlength4;
    }

    public void setMomstraightlength4(String momstraightlength4) {
        this.momstraightlength4 = momstraightlength4;
    }

    public String getMomassemblysketch() {
        return momassemblysketch;
    }

    public void setMomassemblysketch(String momassemblysketch) {
        this.momassemblysketch = momassemblysketch;
    }

    public String getMomwgattachmentid() {
        return momwgattachmentid;
    }

    public void setMomwgattachmentid(String momwgattachmentid) {
        this.momwgattachmentid = momwgattachmentid;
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

    public String getMomsketchid() {
        return momsketchid;
    }

    public void setMomsketchid(String momsketchid) {
        this.momsketchid = momsketchid;
    }

    public String getMombendingradiusr1() {
        return mombendingradiusr1;
    }

    public void setMombendingradiusr1(String mombendingradiusr1) {
        this.mombendingradiusr1 = mombendingradiusr1;
    }

    public String getMombendingradiusr2() {
        return mombendingradiusr2;
    }

    public void setMombendingradiusr2(String mombendingradiusr2) {
        this.mombendingradiusr2 = mombendingradiusr2;
    }

    public BigDecimal getMomunfoldedlength() {
        return momunfoldedlength;
    }

    public void setMomunfoldedlength(BigDecimal momunfoldedlength) {
        this.momunfoldedlength = momunfoldedlength;
    }

    public String getMomupperend() {
        return momupperend;
    }

    public void setMomupperend(String momupperend) {
        this.momupperend = momupperend;
    }

    public String getMomlowerend() {
        return momlowerend;
    }

    public void setMomlowerend(String momlowerend) {
        this.momlowerend = momlowerend;
    }

    public BigDecimal getMomsingleelbowheadnumber() {
        return momsingleelbowheadnumber;
    }

    public void setMomsingleelbowheadnumber(BigDecimal momsingleelbowheadnumber) {
        this.momsingleelbowheadnumber = momsingleelbowheadnumber;
    }

    public BigDecimal getMoml2length() {
        return moml2length;
    }

    public void setMoml2length(BigDecimal moml2length) {
        this.moml2length = moml2length;
    }

    public String getMomcend() {
        return momcend;
    }

    public void setMomcend(String momcend) {
        this.momcend = momcend;
    }

    public BigDecimal getMoml1length() {
        return moml1length;
    }

    public void setMoml1length(BigDecimal moml1length) {
        this.moml1length = moml1length;
    }

    public BigDecimal getMoml3length() {
        return moml3length;
    }

    public void setMoml3length(BigDecimal moml3length) {
        this.moml3length = moml3length;
    }

    public BigDecimal getMoml4length() {
        return moml4length;
    }

    public void setMoml4length(BigDecimal moml4length) {
        this.moml4length = moml4length;
    }

    public BigDecimal getMomxlength() {
        return momxlength;
    }

    public void setMomxlength(BigDecimal momxlength) {
        this.momxlength = momxlength;
    }

    public BigDecimal getMomylength() {
        return momylength;
    }

    public void setMomylength(BigDecimal momylength) {
        this.momylength = momylength;
    }

    public BigDecimal getMomzlength() {
        return momzlength;
    }

    public void setMomzlength(BigDecimal momzlength) {
        this.momzlength = momzlength;
    }

    private static final Pattern NO_PATTERN = Pattern.compile("(?:NO\\.?|№)(\\d+)$");

    public static Comparator<DgMomLxBlankingSheetWg> compareByBendDrawingNo() {
        return (w1, w2) -> {
            String d1 = w1.getMombenddrawingno();
            String d2 = w2.getMombenddrawingno();
            if (d1 == null && d2 == null) return 0;
            if (d1 == null) return 1;
            if (d2 == null) return -1;

            Matcher m1 = NO_PATTERN.matcher(d1);
            Matcher m2 = NO_PATTERN.matcher(d2);

            boolean hasNo1 = m1.find();
            boolean hasNo2 = m2.find();

            String prefix1 = hasNo1 ? d1.substring(0, m1.start()) : d1;
            String prefix2 = hasNo2 ? d2.substring(0, m2.start()) : d2;

            int prefixCmp = prefix1.compareTo(prefix2);
            if (prefixCmp != 0) return prefixCmp;

            if (hasNo1 && hasNo2) {
                return Integer.compare(Integer.parseInt(m1.group(1)), Integer.parseInt(m2.group(1)));
            }
            if (hasNo1) return 1;
            if (hasNo2) return -1;
            return 0;
        };
    }

    public static List<DgMomLxBlankingSheetWg> sortByBendDrawingNo(List<DgMomLxBlankingSheetWg> list) {
        if (list == null || list.isEmpty()) return list;
        List<DgMomLxBlankingSheetWg> sorted = new ArrayList<>(list);
        sorted.sort(compareByBendDrawingNo());
        return sorted;
    }

    public String getMombenddrawingno2() {
        return mombenddrawingno2;
    }

    public void setMombenddrawingno2(String mombenddrawingno2) {
        this.mombenddrawingno2 = mombenddrawingno2;
    }
}
