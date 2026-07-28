package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author: liuzhengjian
 * @date: 2020/9/29 9:40 上午
 * @description: 行政人员基本信息REST接口参数抽象为实体类
 */
public class EmpBasicInfoDisDataStrDTO {
    /**
     * 默认字段-分发记录唯一标识
     */
    @JsonProperty(value = "_ID")
    private String defaultFieldId;
    /**
     * 默认字段-主表主键ID
     */
    @JsonProperty(value = "_MAINID")
    private String defaultFieldMainid;
    /**
     * 默认字段-数据状态
     * 1-标识活动 0-标识冻结
     */
    @JsonProperty(value = "_STATUS")
    private String defaultFieldStatus;
    /**
     * 默认字段-数据版本
     */
    @JsonProperty(value = "_VERSION")
    private Integer defaultFieldVersion;
    /**
     * 默认字段-创建人创建账号
     */
    @JsonProperty(value = "_CREATOR_ACCOUNT")
    private String defaultFieldCreatorAccount;
    /**
     * 默认字段-创建人所在组织机构CODE
     */
    @JsonProperty(value = "_CREATOR_ORG_CODE")
    private String defaultFieldCreatorOrgCode;
    /**
     * 默认字段-创建人所在组织机构名称
     */
    @JsonProperty(value = "_CREATOR_ORG_NAME")
    private String defaultFieldCreatorOrgName;
    /**
     * 默认字段-创建人名称
     */
    @JsonProperty(value = "_CREATOR_NAME")
    private String defaultFieldCreatorName;
    /**
     * 默认字段-创建时间
     * 毫秒级时间戳
     */
    @JsonProperty(value = "_CREATE_TIME")
    private Long defaultFieldCreatorTime;
    /**
     * 默认字段-对应主表ID
     */
    @JsonProperty(value = "_ORIGIN_ID")
    private String defaultFieldOriginId;
    /**
     * 默认字段-操作类型
     * 0-标识手动分发 1-标识新增 2-标识修改
     * 3-启用 4-停用(该字段仅供参考，具体看自己
     * 业务系统判断)
     */
    @JsonProperty(value = "_OPER_TYPE")
    private String defaultFieldOperType;
    /**
     * 默认字段-写入分发时间
     * 毫秒级时间戳
     */
    @JsonProperty(value = "_INS_TIME")
    private Long defaultFieldInsTime;

    /**
     * 人员基本信息-人员代码-必填 - code-必填
     * <p>
     * MDM下发数据时，增加前缀U
     */
    @JsonProperty(value = "EMP_ID")
    private String empId;

    /**
     * 人员基本信息-姓名-必填 - name-必填
     * - displayName-必填
     * <p>
     * [人员编码]+姓名作为显示名称
     */
    @JsonProperty(value = "EMP_NAME")
    private String empName;

    /**
     * 人员基本信息-所属组织机构代码-必填 - orgID-必填
     */
    @JsonProperty(value = "ORG_ID")
    private String orgId;

    /**
     * 人员基本信息-证件类型代码-必填 - identityTypeID-必填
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
     * TODO 这个地方的字段名称是否是IDTYP
     */
    @JsonProperty(value = "ICTYP")
    private String icTyp;

    /**
     * 人员基本信息-民族代码-必填 - idNumber-必填
     */
    @JsonProperty(value = "EMP_CARDENO")
    private String empCardEno;

    /**
     * 人员基本信息-移动电话-必填 - contactinfo-必填
     */
    @JsonProperty(value = "EMP_MOBILENUMBER")
    private String empMobileNumber;

    /**
     * 人员基本信息-电子邮箱 - email
     */
    @JsonProperty(value = "Emp_Email")
    private String empEmail;

    /**
     * 人员基本信息-排序号 - displayorder
     */
    @JsonProperty(value = "Emp_Sort")
    private String empSort;

    /**
     * 人员基本信息-性别代码-必填 - gender-必填
     * <p>
     * IGIX字典定义为：Male、Undefined、Female、Unknown，映射关系为：
     * （1）1对应为Male
     * （2）9对应Undefined
     * （3）2对应Female
     * （4）0对应为Unknown
     * 如MDM为空值，映射为Unkown
     */
    @JsonProperty(value = "GESCH")
    private String gesch;

    /**
     * 人员基本信息-民族代码-必填 - zrackytext
     */
    @JsonProperty(value = "ZRACKY")
    private String zracky;

    /**
     * 人员基本信息-国家代码-必填 - natxt
     */
    @JsonProperty(value = "NATIO")
    private String natio; //确认这个地方是不是应该为NATION

    /**
     * 人员基本信息-人事范围-必填 - werks-必填
     */
    @JsonProperty(value = "WERKS")
    private String werks;

    /**
     * 人员基本信息-人事范围描述-必填 - werkstxt-必填
     */
    @JsonProperty(value = "werkstxt")
    private String werksTxt;

    /**
     * 人员基本信息-成本中心代码（工资） - kst01
     */
    @JsonProperty(value = "kst01")
    private String kst01;

    /**
     * 人员基本信息-成本中心代码（工资）描述 - kst01txt
     */
    @JsonProperty(value = "kst01txt")
    private String kst01Txt;

    /**
     * 人员基本信息-成本中心对应公司代码（工资） - kbu01
     */
    @JsonProperty(value = "kbu01")
    private String kbu01;

    /**
     * 人员基本信息-成本中心对应公司代码（工资）描述 - kbu01txt
     */
    @JsonProperty(value = "kbu01txt")
    private String kbu01Txt;

    /**
     * 人员基本信息-成本中心代码（差旅）-必填 - kst02-必填
     */
    @JsonProperty(value = "kst02")
    private String kst02;

    /**
     * 人员基本信息-成本中心代码（差旅）描述-必填 - kst02txt-必填
     */
    @JsonProperty(value = "kst02txt")
    private String kst02Txt;

    /**
     * 人员基本信息-成本中心对应公司代码（差旅）-必填 - kbu02-必填
     */
    @JsonProperty(value = "kbu02")
    private String kbu02;

    /**
     * 人员基本信息-成本中心对应公司代码（差旅）描述-必填 - kbu02txt-必填
     */
    @JsonProperty(value = "kbu02txt")
    private String kbu02Txt;

    /**
     * 人员基本信息-专家级别id-必填 - zzjjb-必填
     */
    @JsonProperty(value = "zzjjb")
    private String zzjjb;

    /**
     * 人员基本信息-专家级别-必填 - zzjjbtext-必填
     */
    @JsonProperty(value = "zzjjbtext")
    private String zzjjbText;

    /**
     * 人员基本信息-专家大类id-必填 - zzjlb-必填
     */
    @JsonProperty(value = "zzjlb")
    private String zzjlb;

    /**
     * 人员基本信息-专家大类-必填 - zzjlbtext-必填
     */
    @JsonProperty(value = "zzjlbtext")
    private String zzjlbText;

    /**
     * 人员基本信息-专家小类id-必填 - zzjxl-必填
     */
    @JsonProperty(value = "zzjxl")
    private String zzjxl;

    /**
     * 人员基本信息-专家小类-必填 - zzjxltext-必填
     */
    @JsonProperty(value = "zzjxltext")
    private String zzjxlText;

    /**
     * 人员基本信息-银行账号-必填 - bkref-必填
     */
    @JsonProperty(value = "bkref")
    private String bkRef;

    /**
     * 人员基本信息-开户银行代码-必填 - bankl-必填
     */
    @JsonProperty(value = "bankl")
    private String bankL;

    /**
     * 人员基本信息-开户银行名称-必填 - banka-必填
     */
    @JsonProperty(value = "banka")
    private String bankA;

    /**
     * 人员基本信息-管理层级代码-必填 - zglcj-必填
     */
    @JsonProperty(value = "zglcj")
    private String zglcj;

    /**
     * 人员基本信息-管理层级名称-必填 - zglcjtext-必填
     */
    @JsonProperty(value = "zglcjtext")
    private String zglcjText;

    /**
     * 人员基本信息-管理类别代码-必填 - zgllb-必填
     */
    @JsonProperty(value = "zgllb")
    private String zgllb;

    /**
     * 人员基本信息-管理类别名称-必填 - zgllbtext-必填
     */
    @JsonProperty(value = "zgllbtext")
    private String zgllbText;

    /**
     * 人员基本信息-干部职务类型分类-必填 - zzwfltxt-必填
     */
    @JsonProperty(value = "zzwfltxt")
    private String zzwflTxt;

    /**
     * 人员基本信息-干部层级代码-必填 - zzwcj-必填
     */
    @JsonProperty(value = "zzwcj")
    private String zzwcj;

    /**
     * 人员基本信息-干部层级名称-必填 - zzwcjtxt-必填
     */
    @JsonProperty(value = "zzwcjtxt")
    private String zzwcjTxt;

    /**
     * 人员基本信息-政治面貌代码 - pcode
     */
    @JsonProperty(value = "PCODE")
    private String pCode;

    /**
     * 人员基本信息-政治面貌 - pcodetxt
     */
    @JsonProperty(value = "EMP_POLITICALSTATUS")
    private String empPoliticalStatus;

    /**
     * 人员基本信息-员工组代码-必填 - persg-必填
     */
    @JsonProperty(value = "PERSG")
    private String persg;

    /**
     * 人员基本信息-员工组-必填 - ptext-必填
     * <p>
     * 1 劳动合同制在岗员工
     * 2 劳动合同制不在岗员工
     * 3 劳务派遣
     * 4 聘用人员
     * 5 退休人员
     * 6 离职人员
     * 7 实习生
     * 8 外部人员
     * 9 其他人员
     */
    @JsonProperty(value = "EMP_GROUP")
    private String empGroup;

    /**
     * 人员基本信息-员工子组代码-必填 - persk-必填
     */
    @JsonProperty(value = "PERSK")
    private String persk;

    /**
     * 人员基本信息-员工子组-必填 - persktxt-必填
     * <p>
     * 10 集团领导人员
     * 14 见习生
     * 19 党组管理领导人员
     * 1A 中层领导人员
     * 1B 非领导职务
     * 1C 退二线领导人员
     * 1D 员工
     * 21 内退人员
     * 22 提前离岗休息
     * 23 因病离岗休息
     * 24 退养人员
     * 25 待岗
     * 26 生育女工离岗休息
     * 27 停工学习-公派
     * 28 停工学习-自费
     * 29 因工伤残离岗休息
     * 2A 离岗挂编
     * 2B 停薪人员
     * 2C 特殊疾病离岗休息
     * 2D 因改制离岗休息
     * 2E 停工学习-培训
     * 2F 计划怀孕期离岗休养
     * 31 劳务工1
     * 32 劳务工2
     * 33 劳务工3
     * 34 劳务工4
     * 35 劳务工5
     * 39 劳务工女休
     * 41 退休返聘
     * 42 外部聘用
     * 43 其他聘用
     * 44 港澳台聘用
     * 45 外籍聘用
     * 51 离休
     * 52 正常退休
     * 53 延期退休
     * 54 特殊工种退休
     * 55 工伤退休
     * 56 因病退休
     * 57 退职
     * 58 退休死亡
     * 59 离休死亡
     * 61 在册离职
     * 62 劳务工离职
     * 63 聘用离职
     * 64 实习生离职
     * 65 其他离职
     * 71 实习生
     * 81 外部董事
     * 82 外部监事
     * 89 其他外部人员
     */
    @JsonProperty(value = "EMP_SUBGROUP")
    private String empSubGroup;

    /**
     * 人员基本信息-出生日期-必填 - gbdat
     */
    @JsonProperty(value = "EMP_BIRTHDAY")
    private String empBirthday;

    /**
     * 人员基本信息-职位代码-必填 - plans
     */
    @JsonProperty(value = "EMP_JOBID")
    private String empJobId;

    /**
     * 人员基本信息-职位全称-必填 - plstx
     */
    @JsonProperty(value = "EMP_JOBFULLNAME")
    private String empJobFullName;

    /**
     * 人员基本信息-专业技术职务系列代码 - zzwxl
     */
    @JsonProperty(value = "ZZWXL")
    private String zzwxl;

    /**
     * 人员基本信息-专业技术职务系列 - zzwxltext
     */
    @JsonProperty(value = "EMP_POSTSERIES")
    private String empPostSeries;

    /**
     * 人员基本信息-专业技术职务任职资格代码 - zzgmc
     */
    @JsonProperty(value = "ZZGMC")
    private String zzgmc;

    /**
     * 人员基本信息-专业技术职务任职资格 - zzgmctext
     */
    @JsonProperty(value = "EMP_POST")
    private String empPost;

    /**
     * 人员基本信息-专业技术职务级别 - zjb
     */
    @JsonProperty(value = "POSTSERIESNAME")
    private String postSeriesName;

    /**
     * 人员基本信息-职务代码 - stell
     */
    @JsonProperty(value = "stell")
    private String stell;

    /**
     * 人员基本信息-职务名称 - zzw
     */
    @JsonProperty(value = "zzw")
    private String zzw;

    /**
     * 人员基本信息-婚姻状况id - famst
     */
    @JsonProperty(value = "famst")
    private String famst;

    /**
     * 人员基本信息-婚姻状况描述 - famsttxt
     */
    @JsonProperty(value = "famsttxt")
    private String famstTxt;

    /**
     * 人员基本信息-参加工作日期 - dat01
     */
    @JsonProperty(value = "EMP_WORKDATE")
    private String empWorkDate;

    /**
     * 人员基本信息-入本企业日期 - dat03
     */
    @JsonProperty(value = "EMP_COMPANYDATE")
    private String empCompanyDate;

    /**
     * 人员基本信息-入集团日期 - dat02
     */
    @JsonProperty(value = "EMP_GROUPDATE")
    private String empGroupDate;

    /**
     * 人员基本信息-连续工龄计算日期 - dat04
     */
    @JsonProperty(value = "EMP_SENIORITYDATE")
    private String empSeniorityDate;

    /**
     * 人员基本信息-办公电话 - usrid01
     */
    @JsonProperty(value = "Emp_OfficeNumber")
    private String empOfficeNumber;

    /**
     * 人员基本信息-家庭地址 - ort01
     */
    @JsonProperty(value = "EMP_FAMILYADDRESS")
    private String empFamilyAddress;

    /**
     * 人员基本信息-邮政编码 - pstlz
     */
    @JsonProperty(value = "EMP_ZIPCODE")
    private String empZipCode;

    /**
     * 人员基本信息-学历 - stext
     */
    @JsonProperty(value = "EMP_DEGREE")
    private String empDegree;

    /**
     * 人员基本信息-学位 - slabstxt
     */
    @JsonProperty(value = "EMP_EDUCATION")
    private String empEducation;

    /**
     * 人员基本信息-毕业院校 - insti
     */
    @JsonProperty(value = "EMP_SCHOOLNAME")
    private String empSchoolName;

    /**
     * 人员基本信息-职业技能等级代码 - zzyjndj
     */
    @JsonProperty(value = "ZZYJNDJ")
    private String zzyjndj;

    /**
     * 人员基本信息-职业技能等级 - zzyjndjtxt
     */
    @JsonProperty(value = "EMP_PROSKILLSLEVEL")
    private String empProSkillsLevel;

    /**
     * 人员扩展信息-员工职级 - rankLevevl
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
     * TODO 这个地方的字段名称确认一下是不是 EMP_EXT_rankLevel 是不是多了一个v
     */
    @JsonProperty(value = "EMP_EXT_RANKLEVEVL")
    private String empExtRankLevel;

    public String getDefaultFieldId() {
        return defaultFieldId;
    }

    public void setDefaultFieldId(String defaultFieldId) {
        this.defaultFieldId = defaultFieldId;
    }

    public String getDefaultFieldMainid() {
        return defaultFieldMainid;
    }

    public void setDefaultFieldMainid(String defaultFieldMainid) {
        this.defaultFieldMainid = defaultFieldMainid;
    }

    public String getDefaultFieldStatus() {
        return defaultFieldStatus;
    }

    public void setDefaultFieldStatus(String defaultFieldStatus) {
        this.defaultFieldStatus = defaultFieldStatus;
    }

    public Integer getDefaultFieldVersion() {
        return defaultFieldVersion;
    }

    public void setDefaultFieldVersion(Integer defaultFieldVersion) {
        this.defaultFieldVersion = defaultFieldVersion;
    }

    public String getDefaultFieldCreatorAccount() {
        return defaultFieldCreatorAccount;
    }

    public void setDefaultFieldCreatorAccount(String defaultFieldCreatorAccount) {
        this.defaultFieldCreatorAccount = defaultFieldCreatorAccount;
    }

    public String getDefaultFieldCreatorOrgCode() {
        return defaultFieldCreatorOrgCode;
    }

    public void setDefaultFieldCreatorOrgCode(String defaultFieldCreatorOrgCode) {
        this.defaultFieldCreatorOrgCode = defaultFieldCreatorOrgCode;
    }

    public String getDefaultFieldCreatorOrgName() {
        return defaultFieldCreatorOrgName;
    }

    public void setDefaultFieldCreatorOrgName(String defaultFieldCreatorOrgName) {
        this.defaultFieldCreatorOrgName = defaultFieldCreatorOrgName;
    }

    public String getDefaultFieldCreatorName() {
        return defaultFieldCreatorName;
    }

    public void setDefaultFieldCreatorName(String defaultFieldCreatorName) {
        this.defaultFieldCreatorName = defaultFieldCreatorName;
    }

    public Long getDefaultFieldCreatorTime() {
        return defaultFieldCreatorTime;
    }

    public void setDefaultFieldCreatorTime(Long defaultFieldCreatorTime) {
        this.defaultFieldCreatorTime = defaultFieldCreatorTime;
    }

    public String getDefaultFieldOriginId() {
        return defaultFieldOriginId;
    }

    public void setDefaultFieldOriginId(String defaultFieldOriginId) {
        this.defaultFieldOriginId = defaultFieldOriginId;
    }

    public String getDefaultFieldOperType() {
        return defaultFieldOperType;
    }

    public void setDefaultFieldOperType(String defaultFieldOperType) {
        this.defaultFieldOperType = defaultFieldOperType;
    }

    public Long getDefaultFieldInsTime() {
        return defaultFieldInsTime;
    }

    public void setDefaultFieldInsTime(Long defaultFieldInsTime) {
        this.defaultFieldInsTime = defaultFieldInsTime;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getIcTyp() {
        return icTyp;
    }

    public void setIcTyp(String icTyp) {
        this.icTyp = icTyp;
    }

    public String getEmpCardEno() {
        return empCardEno;
    }

    public void setEmpCardEno(String empCardEno) {
        this.empCardEno = empCardEno;
    }

    public String getEmpMobileNumber() {
        return empMobileNumber;
    }

    public void setEmpMobileNumber(String empMobileNumber) {
        this.empMobileNumber = empMobileNumber;
    }

    public String getEmpEmail() {
        return empEmail;
    }

    public void setEmpEmail(String empEmail) {
        this.empEmail = empEmail;
    }

    public String getEmpSort() {
        return empSort;
    }

    public void setEmpSort(String empSort) {
        this.empSort = empSort;
    }

    public String getGesch() {
        return gesch;
    }

    public void setGesch(String gesch) {
        this.gesch = gesch;
    }

    public String getZracky() {
        return zracky;
    }

    public void setZracky(String zracky) {
        this.zracky = zracky;
    }

    public String getNatio() {
        return natio;
    }

    public void setNatio(String natio) {
        this.natio = natio;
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

    public String getEmpPoliticalStatus() {
        return empPoliticalStatus;
    }

    public void setEmpPoliticalStatus(String empPoliticalStatus) {
        this.empPoliticalStatus = empPoliticalStatus;
    }

    public String getPersg() {
        return persg;
    }

    public void setPersg(String persg) {
        this.persg = persg;
    }

    public String getEmpGroup() {
        return empGroup;
    }

    public void setEmpGroup(String empGroup) {
        this.empGroup = empGroup;
    }

    public String getPersk() {
        return persk;
    }

    public void setPersk(String persk) {
        this.persk = persk;
    }

    public String getEmpSubGroup() {
        return empSubGroup;
    }

    public void setEmpSubGroup(String empSubGroup) {
        this.empSubGroup = empSubGroup;
    }

    public String getEmpBirthday() {
        return empBirthday;
    }

    public void setEmpBirthday(String empBirthday) {
        this.empBirthday = empBirthday;
    }

    public String getEmpJobId() {
        return empJobId;
    }

    public void setEmpJobId(String empJobId) {
        this.empJobId = empJobId;
    }

    public String getEmpJobFullName() {
        return empJobFullName;
    }

    public void setEmpJobFullName(String empJobFullName) {
        this.empJobFullName = empJobFullName;
    }

    public String getZzwxl() {
        return zzwxl;
    }

    public void setZzwxl(String zzwxl) {
        this.zzwxl = zzwxl;
    }

    public String getEmpPostSeries() {
        return empPostSeries;
    }

    public void setEmpPostSeries(String empPostSeries) {
        this.empPostSeries = empPostSeries;
    }

    public String getZzgmc() {
        return zzgmc;
    }

    public void setZzgmc(String zzgmc) {
        this.zzgmc = zzgmc;
    }

    public String getEmpPost() {
        return empPost;
    }

    public void setEmpPost(String empPost) {
        this.empPost = empPost;
    }

    public String getPostSeriesName() {
        return postSeriesName;
    }

    public void setPostSeriesName(String postSeriesName) {
        this.postSeriesName = postSeriesName;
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

    public String getEmpWorkDate() {
        return empWorkDate;
    }

    public void setEmpWorkDate(String empWorkDate) {
        this.empWorkDate = empWorkDate;
    }

    public String getEmpCompanyDate() {
        return empCompanyDate;
    }

    public void setEmpCompanyDate(String empCompanyDate) {
        this.empCompanyDate = empCompanyDate;
    }

    public String getEmpGroupDate() {
        return empGroupDate;
    }

    public void setEmpGroupDate(String empGroupDate) {
        this.empGroupDate = empGroupDate;
    }

    public String getEmpSeniorityDate() {
        return empSeniorityDate;
    }

    public void setEmpSeniorityDate(String empSeniorityDate) {
        this.empSeniorityDate = empSeniorityDate;
    }

    public String getEmpOfficeNumber() {
        return empOfficeNumber;
    }

    public void setEmpOfficeNumber(String empOfficeNumber) {
        this.empOfficeNumber = empOfficeNumber;
    }

    public String getEmpFamilyAddress() {
        return empFamilyAddress;
    }

    public void setEmpFamilyAddress(String empFamilyAddress) {
        this.empFamilyAddress = empFamilyAddress;
    }

    public String getEmpZipCode() {
        return empZipCode;
    }

    public void setEmpZipCode(String empZipCode) {
        this.empZipCode = empZipCode;
    }

    public String getEmpDegree() {
        return empDegree;
    }

    public void setEmpDegree(String empDegree) {
        this.empDegree = empDegree;
    }

    public String getEmpEducation() {
        return empEducation;
    }

    public void setEmpEducation(String empEducation) {
        this.empEducation = empEducation;
    }

    public String getEmpSchoolName() {
        return empSchoolName;
    }

    public void setEmpSchoolName(String empSchoolName) {
        this.empSchoolName = empSchoolName;
    }

    public String getZzyjndj() {
        return zzyjndj;
    }

    public void setZzyjndj(String zzyjndj) {
        this.zzyjndj = zzyjndj;
    }

    public String getEmpProSkillsLevel() {
        return empProSkillsLevel;
    }

    public void setEmpProSkillsLevel(String empProSkillsLevel) {
        this.empProSkillsLevel = empProSkillsLevel;
    }

    @Override
    public String toString() {
        return "EmpBasicInfoDisDataStrDTO{" +
                "defaultFieldId='" + defaultFieldId + '\'' +
                ", defaultFieldMainid='" + defaultFieldMainid + '\'' +
                ", defaultFieldStatus='" + defaultFieldStatus + '\'' +
                ", defaultFieldVersion=" + defaultFieldVersion +
                ", defaultFieldCreatorAccount='" + defaultFieldCreatorAccount + '\'' +
                ", defaultFieldCreatorOrgCode='" + defaultFieldCreatorOrgCode + '\'' +
                ", defaultFieldCreatorOrgName='" + defaultFieldCreatorOrgName + '\'' +
                ", defaultFieldCreatorName='" + defaultFieldCreatorName + '\'' +
                ", defaultFieldCreatorTime=" + defaultFieldCreatorTime +
                ", defaultFieldOriginId='" + defaultFieldOriginId + '\'' +
                ", defaultFieldOperType='" + defaultFieldOperType + '\'' +
                ", defaultFieldInsTime=" + defaultFieldInsTime +
                ", empId='" + empId + '\'' +
                ", empName='" + empName + '\'' +
                ", orgId='" + orgId + '\'' +
                ", icTyp='" + icTyp + '\'' +
                ", empCardEno='" + empCardEno + '\'' +
                ", empMobileNumber='" + empMobileNumber + '\'' +
                ", empEmail='" + empEmail + '\'' +
                ", empSort='" + empSort + '\'' +
                ", gesch='" + gesch + '\'' +
                ", zracky='" + zracky + '\'' +
                ", natio='" + natio + '\'' +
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
                ", empPoliticalStatus='" + empPoliticalStatus + '\'' +
                ", persg='" + persg + '\'' +
                ", empGroup='" + empGroup + '\'' +
                ", persk='" + persk + '\'' +
                ", empSubGroup='" + empSubGroup + '\'' +
                ", empBirthday='" + empBirthday + '\'' +
                ", empJobId='" + empJobId + '\'' +
                ", empJobFullName='" + empJobFullName + '\'' +
                ", zzwxl='" + zzwxl + '\'' +
                ", empPostSeries='" + empPostSeries + '\'' +
                ", zzgmc='" + zzgmc + '\'' +
                ", empPost='" + empPost + '\'' +
                ", postSeriesName='" + postSeriesName + '\'' +
                ", stell='" + stell + '\'' +
                ", zzw='" + zzw + '\'' +
                ", famst='" + famst + '\'' +
                ", famstTxt='" + famstTxt + '\'' +
                ", empWorkDate='" + empWorkDate + '\'' +
                ", empCompanyDate='" + empCompanyDate + '\'' +
                ", empGroupDate='" + empGroupDate + '\'' +
                ", empSeniorityDate='" + empSeniorityDate + '\'' +
                ", empOfficeNumber='" + empOfficeNumber + '\'' +
                ", empFamilyAddress='" + empFamilyAddress + '\'' +
                ", empZipCode='" + empZipCode + '\'' +
                ", empDegree='" + empDegree + '\'' +
                ", empEducation='" + empEducation + '\'' +
                ", empSchoolName='" + empSchoolName + '\'' +
                ", zzyjndj='" + zzyjndj + '\'' +
                ", empProSkillsLevel='" + empProSkillsLevel + '\'' +
                ", empExtRankLevel='" + empExtRankLevel + '\'' +
                '}';
    }

    public String getEmpExtRankLevel() {
        return empExtRankLevel;
    }

    public void setEmpExtRankLevel(String empExtRankLevel) {
        this.empExtRankLevel = empExtRankLevel;
    }
}
