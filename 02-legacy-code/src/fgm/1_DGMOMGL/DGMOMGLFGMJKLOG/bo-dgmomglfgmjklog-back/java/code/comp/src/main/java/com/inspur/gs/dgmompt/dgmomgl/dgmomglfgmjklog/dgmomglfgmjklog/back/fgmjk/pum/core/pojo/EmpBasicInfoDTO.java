package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author: liuzhengjian
 * @date: 2020/9/29 2:23 下午
 * @description: 行政人员基本信息RPC数据传输对象
 */
public class EmpBasicInfoDTO {

    /**
     * ID
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 人员编码
     * MDM下发数据时，增加前缀U
     */
    @JSONField(name = "CODE")
    private String code;

    /**
     * 系统用户ID
     * MDM下发数据时，增加前缀U
     */
    @JSONField(name = "SYSUSERID")
    private String sysUserId;

    /**
     * 人员名称
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     * 显示名称
     * [人员编码]+姓名作为显示名称
     */
    @JSONField(name = "DISPLAYNAME")
    private String displayName;

    /**
     * 所属行政组织ID
     */
    @JSONField(name = "ORGANIZATION")
    private String organization;

    /**
     * 证件类型
     * <p>
     * IGIX字典定义为：IdentityCard：身份证、OrdinaryPassport：因私护照、ServicePassport：因公护照、HongKongAndMacaoPass：港澳通行证
     * TaiwanPass：台湾通行证、OtherPrivateDocuments：其他因私出国境证件、TemporaryResidencePermit：暂住证
     * 映射规则为：
     * （1）111 映射 IdentityCard：身份证
     * （2）414 映射 OrdinaryPassport：因私护照
     * （3）412、413 映射 ServicePassport：因公护照
     * （4）513 映射 HongKongAndMacaoPass：港澳通行证
     * （5）517 映射 TaiwanPass：台湾通行证
     * （6）其它 映射 OtherPrivateDocuments：其他因私出国境证件
     * （7）116 映射 TemporaryResidencePermit：暂住证
     */
    @JSONField(name = "IDENTITYTYPE")
    private String identityType;

    /**
     * 证件编号
     */
    @JSONField(name = "IDNUMBER")
    private String idNumber;

    /**
     * 联系方式（手机号）
     */
    @JSONField(name = "CONTACTINFO")
    private String contactInfo;

    /**
     * 电子邮箱
     */
    @JSONField(name = "EMAIL")
    private String eMail;

    /**
     * 排序号
     */
    @JSONField(name = "DISPLAYORDER")
    private String displayOrder;

    /**
     * 性别
     * IGIX字典定义为：Male、Undefined、Female、Unknown，映射关系为：
     * （1）1对应为Male
     * （2）9对应Undefined
     * （3）2对应Female
     * （4）0对应为Unknown
     * 如MDM为空值，映射为Unkown
     */
    @JSONField(name = "GENDER")
    private String gender;

    /**
     * 民族
     */
    @JSONField(name = "ZRACKYTEXT")
    private String zrackyText;

    /**
     * 国籍
     */
    @JSONField(name = "NATXT")
    private String naTxt;

    /**
     * 人事范围
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 人事范围描述
     */
    @JSONField(name = "WERKSTXT")
    private String werksTxt;

    /**
     * 成本中心代码（工资）
     */
    @JSONField(name = "KST01")
    private String kst01;

    /**
     * 成本中心代码（工资）描述
     */
    @JSONField(name = "KST01TXT")
    private String kst01Txt;

    /**
     * 成本中心对应公司代码（工资）
     */
    @JSONField(name = "KBU01")
    private String kbu01;

    /**
     * 成本中心对应公司代码（工资）描述
     */
    @JSONField(name = "KBU01TXT")
    private String kbu01Txt;

    /**
     * 成本中心代码（差旅）
     */
    @JSONField(name = "KST02")
    private String kst02;

    /**
     * 成本中心代码（差旅）描述
     */
    @JSONField(name = "KST02TXT")
    private String kst02Txt;

    /**
     * 成本中心对应公司代码（差旅）
     */
    @JSONField(name = "KBU02")
    private String kbu02;

    /**
     * 成本中心对应公司代码（差旅）描述
     */
    @JSONField(name = "KBU02TXT")
    private String kbu02Txt;

    /**
     * 专家级别id
     */
    @JSONField(name = "ZZJJB")
    private String zzjjb;

    /**
     * 专家级别
     */
    @JSONField(name = "ZZJJBTEXT")
    private String zzjjbText;

    /**
     * 专家大类id
     */
    @JSONField(name = "ZZJLB")
    private String zzjlb;

    /**
     * 专家大类
     */
    @JSONField(name = "ZZJLBTEXT")
    private String zzjlbText;

    /**
     * 专家小类id
     */
    @JSONField(name = "ZZJXL")
    private String zzjxl;

    /**
     * 专家小类
     */
    @JSONField(name = "ZZJXLTEXT")
    private String zzjxlText;

    /**
     * 银行账号
     */
    @JSONField(name = "BKREF")
    private String bkRef;

    /**
     * 开户银行代码
     */
    @JSONField(name = "BANKL")
    private String bankL;

    /**
     * 开户银行名称
     */
    @JSONField(name = "BANKA")
    private String bankA;

    /**
     * 管理层级代码
     */
    @JSONField(name = "ZGLCJ")
    private String zglcj;

    /**
     * 管理层级名称
     */
    @JSONField(name = "ZGLCJTEXT")
    private String zglcjText;

    /**
     * 管理类别代码
     */
    @JSONField(name = "ZGLLB")
    private String zgllb;

    /**
     * 管理类别名称
     */
    @JSONField(name = "ZGLLBTEXT")
    private String zgllbText;

    /**
     * 干部职务类型分类
     */
    @JSONField(name = "ZZWFLTXT")
    private String zzwflTxt;

    /**
     * 干部层级代码
     */
    @JSONField(name = "ZZWCJ")
    private String zzwcj;

    /**
     * 干部层级名称
     */
    @JSONField(name = "ZZWCJTXT")
    private String zzwcjTxt;

    /**
     * 政治面貌代码
     */
    @JSONField(name = "PCODE")
    private String pCode;

    /**
     * 政治面貌
     */
    @JSONField(name = "PCODETXT")
    private String pCodeTxt;

    /**
     * 员工组代码
     */
    @JSONField(name = "PERSG")
    private String persg;

    /**
     * 员工组
     */
    @JSONField(name = "PTEXT")
    private String pText;

    /**
     * 员工子组代码
     */
    @JSONField(name = "PERSK")
    private String persk;

    /**
     * 员工子组
     */
    @JSONField(name = "PERSKTXT")
    private String perskTxt;

    /**
     * 出生日期
     */
    @JSONField(name = "GBDAT")
    private String gbDat;

    /**
     * 职位代码
     */
    @JSONField(name = "PLANS")
    private String plans;

    /**
     * 职位全称
     */
    @JSONField(name = "PLSTX")
    private String plstx;

    /**
     * 专业技术职务系列id
     */
    @JSONField(name = "ZZWXL")
    private String zzwxl;

    /**
     * 专业技术职务系列
     */
    @JSONField(name = "ZZWXLTEXT")
    private String zzwxlText;

    /**
     * 专业技术职务任职资格id
     */
    @JSONField(name = "ZZGMC")
    private String zzgmc;

    /**
     * 专业技术职务任职资格
     */
    @JSONField(name = "ZZGMCTEXT")
    private String zzgmcText;

    /**
     * 专业技术职务级别
     */
    @JSONField(name = "ZJB")
    private String zjb;

    /**
     * 职务代码
     */
    @JSONField(name = "STELL")
    private String stell;

    /**
     * 职务名称
     */
    @JSONField(name = "ZZW")
    private String zzw;

    /**
     * 婚姻状况id
     */
    @JSONField(name = "FAMST")
    private String famst;

    /**
     * 婚姻状况描述
     */
    @JSONField(name = "FAMSTTXT")
    private String famstTxt;

    /**
     * 参加工作日期
     */
    @JSONField(name = "DAT01")
    private String dat01;

    /**
     * 入本企业日期
     */
    @JSONField(name = "DAT03")
    private String dat03;

    /**
     * 入集团日期
     */
    @JSONField(name = "DAT02")
    private String dat02;

    /**
     * 连续工龄计算日期
     */
    @JSONField(name = "DAT04")
    private String dat04;

    /**
     * 办公电话
     */
    @JSONField(name = "USRID01")
    private String usrId01;

    /**
     * 家庭地址
     */
    @JSONField(name = "ORT01")
    private String ort01;

    /**
     * 邮政编码
     */
    @JSONField(name = "PSTLZ")
    private String pstlz;

    /**
     * 学历
     */
    @JSONField(name = "STEXT")
    private String sText;

    /**
     * 学位
     */
    @JSONField(name = "SLABSTXT")
    private String slabsTxt;

    /**
     * 毕业院校
     */
    @JSONField(name = "INSTI")
    private String insti;

    /**
     * 职业技能等级id
     */
    @JSONField(name = "ZZYJNDJ")
    private String zzyjndj;

    /**
     * 职业技能等级
     */
    @JSONField(name = "ZZYJNDJTXT")
    private String zzyjndjTxt;

    /**
     * 人员扩展信息-员工职级 - rankLevevl
     * <p>
     * L1 集团公司主要领导
     * L2 集团公司其他领导
     * L3 股份公司领导
     * L4 集团总经理助理
     * L5 集团公司职能部门正部长级及相应管理层级人员
     * L6 集团公司职能部门副部长级及相应管理层级人员
     * L7 集团公司部门中层领导人员及相应管理层级人员
     * L8 内设机构负责人
     * L98 一般员工
     * L9 中层管理人员
     * L10 基层管理人员
     * L97 服务处人员
     * TODO 这个地方的字段名称确认一下是不是 RANKLEVEVL 是不是多了一个v  2、这个地方对应的是bfemployeelevel的ID字段并不是code编码字段
     */
    @JSONField(name = "EMPLOYEELEVEL")
    private String employeeLevel;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSysUserId() {
        return sysUserId;
    }

    public void setSysUserId(String sysUserId) {
        this.sysUserId = sysUserId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getIdentityType() {
        return identityType;
    }

    public void setIdentityType(String identityType) {
        this.identityType = identityType;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String geteMail() {
        return eMail;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    public String getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(String displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getZrackyText() {
        return zrackyText;
    }

    public void setZrackyText(String zrackyText) {
        this.zrackyText = zrackyText;
    }

    public String getNaTxt() {
        return naTxt;
    }

    public void setNaTxt(String naTxt) {
        this.naTxt = naTxt;
    }

    public String getWerks() {
        return werks;
    }

    public void setWerks(String werks) {
        this.werks = werks;
    }

    public String getWerksTxt() {
        return werksTxt;
    }

    public void setWerksTxt(String werksTxt) {
        this.werksTxt = werksTxt;
    }

    public String getKst01() {
        return kst01;
    }

    public void setKst01(String kst01) {
        this.kst01 = kst01;
    }

    public String getKst01Txt() {
        return kst01Txt;
    }

    public void setKst01Txt(String kst01Txt) {
        this.kst01Txt = kst01Txt;
    }

    public String getKbu01() {
        return kbu01;
    }

    public void setKbu01(String kbu01) {
        this.kbu01 = kbu01;
    }

    public String getKbu01Txt() {
        return kbu01Txt;
    }

    public void setKbu01Txt(String kbu01Txt) {
        this.kbu01Txt = kbu01Txt;
    }

    public String getKst02() {
        return kst02;
    }

    public void setKst02(String kst02) {
        this.kst02 = kst02;
    }

    public String getKst02Txt() {
        return kst02Txt;
    }

    public void setKst02Txt(String kst02Txt) {
        this.kst02Txt = kst02Txt;
    }

    public String getKbu02() {
        return kbu02;
    }

    public void setKbu02(String kbu02) {
        this.kbu02 = kbu02;
    }

    public String getKbu02Txt() {
        return kbu02Txt;
    }

    public void setKbu02Txt(String kbu02Txt) {
        this.kbu02Txt = kbu02Txt;
    }

    public String getZzjjb() {
        return zzjjb;
    }

    public void setZzjjb(String zzjjb) {
        this.zzjjb = zzjjb;
    }

    public String getZzjjbText() {
        return zzjjbText;
    }

    public void setZzjjbText(String zzjjbText) {
        this.zzjjbText = zzjjbText;
    }

    public String getZzjlb() {
        return zzjlb;
    }

    public void setZzjlb(String zzjlb) {
        this.zzjlb = zzjlb;
    }

    public String getZzjlbText() {
        return zzjlbText;
    }

    public void setZzjlbText(String zzjlbText) {
        this.zzjlbText = zzjlbText;
    }

    public String getZzjxl() {
        return zzjxl;
    }

    public void setZzjxl(String zzjxl) {
        this.zzjxl = zzjxl;
    }

    public String getZzjxlText() {
        return zzjxlText;
    }

    public void setZzjxlText(String zzjxlText) {
        this.zzjxlText = zzjxlText;
    }

    public String getBkRef() {
        return bkRef;
    }

    public void setBkRef(String bkRef) {
        this.bkRef = bkRef;
    }

    public String getBankL() {
        return bankL;
    }

    public void setBankL(String bankL) {
        this.bankL = bankL;
    }

    public String getBankA() {
        return bankA;
    }

    public void setBankA(String bankA) {
        this.bankA = bankA;
    }

    public String getZglcj() {
        return zglcj;
    }

    public void setZglcj(String zglcj) {
        this.zglcj = zglcj;
    }

    public String getZglcjText() {
        return zglcjText;
    }

    public void setZglcjText(String zglcjText) {
        this.zglcjText = zglcjText;
    }

    public String getZgllb() {
        return zgllb;
    }

    public void setZgllb(String zgllb) {
        this.zgllb = zgllb;
    }

    public String getZgllbText() {
        return zgllbText;
    }

    public void setZgllbText(String zgllbText) {
        this.zgllbText = zgllbText;
    }

    public String getZzwflTxt() {
        return zzwflTxt;
    }

    public void setZzwflTxt(String zzwflTxt) {
        this.zzwflTxt = zzwflTxt;
    }

    public String getZzwcj() {
        return zzwcj;
    }

    public void setZzwcj(String zzwcj) {
        this.zzwcj = zzwcj;
    }

    public String getZzwcjTxt() {
        return zzwcjTxt;
    }

    public void setZzwcjTxt(String zzwcjTxt) {
        this.zzwcjTxt = zzwcjTxt;
    }

    public String getpCode() {
        return pCode;
    }

    public void setpCode(String pCode) {
        this.pCode = pCode;
    }

    public String getpCodeTxt() {
        return pCodeTxt;
    }

    public void setpCodeTxt(String pCodeTxt) {
        this.pCodeTxt = pCodeTxt;
    }

    public String getPersg() {
        return persg;
    }

    public void setPersg(String persg) {
        this.persg = persg;
    }

    public String getpText() {
        return pText;
    }

    public void setpText(String pText) {
        this.pText = pText;
    }

    public String getPersk() {
        return persk;
    }

    public void setPersk(String persk) {
        this.persk = persk;
    }

    public String getPerskTxt() {
        return perskTxt;
    }

    public void setPerskTxt(String perskTxt) {
        this.perskTxt = perskTxt;
    }

    public String getGbDat() {
        return gbDat;
    }

    public void setGbDat(String gbDat) {
        this.gbDat = gbDat;
    }

    public String getPlans() {
        return plans;
    }

    public void setPlans(String plans) {
        this.plans = plans;
    }

    public String getPlstx() {
        return plstx;
    }

    public void setPlstx(String plstx) {
        this.plstx = plstx;
    }

    public String getZzwxl() {
        return zzwxl;
    }

    public void setZzwxl(String zzwxl) {
        this.zzwxl = zzwxl;
    }

    public String getZzwxlText() {
        return zzwxlText;
    }

    public void setZzwxlText(String zzwxlText) {
        this.zzwxlText = zzwxlText;
    }

    public String getZzgmc() {
        return zzgmc;
    }

    public void setZzgmc(String zzgmc) {
        this.zzgmc = zzgmc;
    }

    public String getZzgmcText() {
        return zzgmcText;
    }

    public void setZzgmcText(String zzgmcText) {
        this.zzgmcText = zzgmcText;
    }

    public String getZjb() {
        return zjb;
    }

    public void setZjb(String zjb) {
        this.zjb = zjb;
    }

    public String getStell() {
        return stell;
    }

    public void setStell(String stell) {
        this.stell = stell;
    }

    public String getZzw() {
        return zzw;
    }

    public void setZzw(String zzw) {
        this.zzw = zzw;
    }

    public String getFamst() {
        return famst;
    }

    public void setFamst(String famst) {
        this.famst = famst;
    }

    public String getFamstTxt() {
        return famstTxt;
    }

    public void setFamstTxt(String famstTxt) {
        this.famstTxt = famstTxt;
    }

    public String getDat01() {
        return dat01;
    }

    public void setDat01(String dat01) {
        this.dat01 = dat01;
    }

    public String getDat03() {
        return dat03;
    }

    public void setDat03(String dat03) {
        this.dat03 = dat03;
    }

    public String getDat02() {
        return dat02;
    }

    public void setDat02(String dat02) {
        this.dat02 = dat02;
    }

    public String getDat04() {
        return dat04;
    }

    public void setDat04(String dat04) {
        this.dat04 = dat04;
    }

    public String getUsrId01() {
        return usrId01;
    }

    public void setUsrId01(String usrId01) {
        this.usrId01 = usrId01;
    }

    public String getOrt01() {
        return ort01;
    }

    public void setOrt01(String ort01) {
        this.ort01 = ort01;
    }

    public String getPstlz() {
        return pstlz;
    }

    public void setPstlz(String pstlz) {
        this.pstlz = pstlz;
    }

    public String getsText() {
        return sText;
    }

    public void setsText(String sText) {
        this.sText = sText;
    }

    public String getSlabsTxt() {
        return slabsTxt;
    }

    public void setSlabsTxt(String slabsTxt) {
        this.slabsTxt = slabsTxt;
    }

    public String getInsti() {
        return insti;
    }

    public void setInsti(String insti) {
        this.insti = insti;
    }

    public String getZzyjndj() {
        return zzyjndj;
    }

    public void setZzyjndj(String zzyjndj) {
        this.zzyjndj = zzyjndj;
    }

    public String getZzyjndjTxt() {
        return zzyjndjTxt;
    }

    public void setZzyjndjTxt(String zzyjndjTxt) {
        this.zzyjndjTxt = zzyjndjTxt;
    }

    @Override
    public String toString() {
        return "EmpBasicInfoDTO{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", displayName='" + displayName + '\'' +
                ", organization='" + organization + '\'' +
                ", identityType='" + identityType + '\'' +
                ", idNumber='" + idNumber + '\'' +
                ", contactInfo='" + contactInfo + '\'' +
                ", eMail='" + eMail + '\'' +
                ", displayOrder='" + displayOrder + '\'' +
                ", gender='" + gender + '\'' +
                ", zrackyText='" + zrackyText + '\'' +
                ", naTxt='" + naTxt + '\'' +
                ", werks='" + werks + '\'' +
                ", werksTxt='" + werksTxt + '\'' +
                ", kst01='" + kst01 + '\'' +
                ", kst01Txt='" + kst01Txt + '\'' +
                ", kbu01='" + kbu01 + '\'' +
                ", kbu01Txt='" + kbu01Txt + '\'' +
                ", kst02='" + kst02 + '\'' +
                ", kst02Txt='" + kst02Txt + '\'' +
                ", kbu02='" + kbu02 + '\'' +
                ", kbu02Txt='" + kbu02Txt + '\'' +
                ", zzjjb='" + zzjjb + '\'' +
                ", zzjjbText='" + zzjjbText + '\'' +
                ", zzjlb='" + zzjlb + '\'' +
                ", zzjlbText='" + zzjlbText + '\'' +
                ", zzjxl='" + zzjxl + '\'' +
                ", zzjxlText='" + zzjxlText + '\'' +
                ", bkRef='" + bkRef + '\'' +
                ", bankL='" + bankL + '\'' +
                ", bankA='" + bankA + '\'' +
                ", zglcj='" + zglcj + '\'' +
                ", zglcjText='" + zglcjText + '\'' +
                ", zgllb='" + zgllb + '\'' +
                ", zgllbText='" + zgllbText + '\'' +
                ", zzwflTxt='" + zzwflTxt + '\'' +
                ", zzwcj='" + zzwcj + '\'' +
                ", zzwcjTxt='" + zzwcjTxt + '\'' +
                ", pCode='" + pCode + '\'' +
                ", pCodeTxt='" + pCodeTxt + '\'' +
                ", persg='" + persg + '\'' +
                ", pText='" + pText + '\'' +
                ", persk='" + persk + '\'' +
                ", perskTxt='" + perskTxt + '\'' +
                ", gbDat='" + gbDat + '\'' +
                ", plans='" + plans + '\'' +
                ", plstx='" + plstx + '\'' +
                ", zzwxl='" + zzwxl + '\'' +
                ", zzwxlText='" + zzwxlText + '\'' +
                ", zzgmc='" + zzgmc + '\'' +
                ", zzgmcText='" + zzgmcText + '\'' +
                ", zjb='" + zjb + '\'' +
                ", stell='" + stell + '\'' +
                ", zzw='" + zzw + '\'' +
                ", famst='" + famst + '\'' +
                ", famstTxt='" + famstTxt + '\'' +
                ", dat01='" + dat01 + '\'' +
                ", dat03='" + dat03 + '\'' +
                ", dat02='" + dat02 + '\'' +
                ", dat04='" + dat04 + '\'' +
                ", usrId01='" + usrId01 + '\'' +
                ", ort01='" + ort01 + '\'' +
                ", pstlz='" + pstlz + '\'' +
                ", sText='" + sText + '\'' +
                ", slabsTxt='" + slabsTxt + '\'' +
                ", insti='" + insti + '\'' +
                ", zzyjndj='" + zzyjndj + '\'' +
                ", zzyjndjTxt='" + zzyjndjTxt + '\'' +
                ", employeeLevel='" + employeeLevel + '\'' +
                '}';
    }

    public String getEmployeeLevel() {
        return employeeLevel;
    }

    public void setEmployeeLevel(String employeeLevel) {
        this.employeeLevel = employeeLevel;
    }

}
