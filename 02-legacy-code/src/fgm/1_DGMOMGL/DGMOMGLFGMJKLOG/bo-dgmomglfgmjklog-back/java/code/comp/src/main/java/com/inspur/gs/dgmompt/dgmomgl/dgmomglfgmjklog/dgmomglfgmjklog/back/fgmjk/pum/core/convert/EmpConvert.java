package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.EmpBasicInfoDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.EmpLevelInfoDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.EmpOutsideInfoDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.EmpBasicInfoDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.EmpLevelInfoDTO;
import org.apache.commons.lang3.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author: liuzhengjian
 * @date: 2020/9/29 6:55 下午
 * @description:
 */
public class EmpConvert {

    /**
     * 常量-用户证件类型代码映射键值对 为了实现数据传输对象转换的时候的映射关系
     */
    private final static Map<String, String> USER_FIELD_ID_TYPE_MAPPING = new HashMap() {{
        put("111", "IdentityCard");
        put("414", "OrdinaryPassport");
        put("412", "ServicePassport");
        put("413", "ServicePassport");
        put("513", "HongKongAndMacaoPass");
        put("517", "TaiwanPass");
        put("116", "TemporaryResidencePermit");
    }};

    /**
     * 常量-性别代码映射键值对 为了实现数据传输对象转换的时候的映射关系
     */
    private final static Map<String, String> USER_FIELD_GENDER_MAPPING = new HashMap() {{
        put("1", "Male");
        put("9", "Undefined");
        put("2", "Female");
        put("0", "Unknown");
    }};

    /**
     * 常量-职级代码映射键值对 为了实现数据传输对象转换的时候的映射关系
     */
    private final static Map<String, String> USER_FIELD_EMPLOYEE_LEVEL_MAPPING = new HashMap() {{
        put("L1", "8b4a73a8-ae6a-8644-2cea-f9eb5635b7ba");
        put("L2", "47f37e6b-d552-e9c0-5d3b-7cf0f03063e0");
        put("L3", "3e56ff93-8da1-5dc9-1f65-19b17e1f00ca");
        put("L4", "601cc9d0-c248-7930-4932-ec4dc56d067c");
        put("L5", "ac793c37-b863-20cc-4b67-bd5bf2e3f891");
        put("L6", "1fadc2d5-f296-8100-cbd4-0448e4951483");
        put("L7", "a0749433-60cc-3b7b-f87e-03f445b1a076");
        put("L8", "0a65b3e0-bd7e-1d88-3027-0e7a81ad0153");
        put("L98", "686a188d-dc2f-516e-666b-c07c9a640730");
        put("L9", "44b869bc-2c98-244d-10c2-9898c84a9c05");
        put("L10", "13b7a70e-6b3c-38dd-6a57-5fb6be6b2baf");
        put("L97", "4323dbb0-64d3-a2c9-436e-e14bb046592f");
    }};

    RpcClientManager rpcClientManager=new RpcClientManager();

    /**
     * 将 REST 接口接收到的行政人员基本信息参数（EmpBasicInfoDisDataStrDTO）转换为 RPC 接口参数（EmpBasicInfoDTO）。
     *
     * <p><b>必填字段（为空直接抛出 IllegalArgumentException）：</b>
     * <ul>
     *   <li>EMP_ID  — 人员编码（同时作为 id / code / sysUserId，需以 U 开头）</li>
     *   <li>EMP_NAME — 姓名（同时组成 displayName）</li>
     *   <li>ORG_ID  — 所属组织机构代码</li>
     * </ul>
     *
     * <p>其余字段均为可选，为空时赋空串或跳过，不影响转换流程。
     *
     * @param restParam REST 请求参数对象
     * @return 转换后的 RPC 参数对象 EmpBasicInfoDTO
     * @throws IllegalArgumentException 人员编码/姓名/组织任一为空时抛出
     */
    public EmpBasicInfoDTO basicInfoConvert(EmpBasicInfoDisDataStrDTO restParam) {

        // ---- 必填字段校验：人员编码、姓名、组织不能为空 ----
        if (StringUtils.isBlank(restParam.getEmpId())) {
            throw new IllegalArgumentException("人员编码（EMP_ID）不能为空");
        }
        if (StringUtils.isBlank(restParam.getEmpName())) {
            throw new IllegalArgumentException("姓名（EMP_NAME）不能为空，EMP_ID=" + restParam.getEmpId());
        }
        if (StringUtils.isBlank(restParam.getOrgId())) {
            throw new IllegalArgumentException("所属组织（ORG_ID）不能为空，EMP_ID=" + restParam.getEmpId());
        }

        // 声明调用RPC参数对象
        EmpBasicInfoDTO basicInfoDTO = new EmpBasicInfoDTO();

        // 人员编码：MDM 规范要求以 U 开头（如 00201938 → U00201938）
        String restParamEmpId = restParam.getEmpId().trim();
        String empCode = restParamEmpId.startsWith("U") ? restParamEmpId : "U" + restParamEmpId;
        basicInfoDTO.setId(empCode);
        basicInfoDTO.setCode(empCode);
        basicInfoDTO.setSysUserId(empCode);

        basicInfoDTO.setName(restParam.getEmpName());
        // 显示名称格式：[人员编码]姓名
        basicInfoDTO.setDisplayName("[" + empCode + "]" + restParam.getEmpName());

        basicInfoDTO.setOrganization(restParam.getOrgId());

        // 获取证件类型的映射后的值
        String restParamIdType = USER_FIELD_ID_TYPE_MAPPING.get(restParam.getIcTyp());
        // 如果映射后的值为空 直接赋值其他因私出国境证件的值
        if (restParamIdType == null) {
            basicInfoDTO.setIdentityType("OtherPrivateDocuments");
        }
        // 否则赋值映射后的值
        else {
            basicInfoDTO.setIdentityType(restParamIdType);
        }
        // 以下所有可选字段均通过 StringUtils.defaultString() 做 null → "" 保护，
        // 防止 getter 返回 null 后下游 RPC 代码调用字符串方法时产生 NPE。
        basicInfoDTO.setIdNumber(StringUtils.defaultString(restParam.getEmpCardEno()));
        basicInfoDTO.setContactInfo(StringUtils.defaultString(restParam.getEmpMobileNumber()));
        // 邮箱：为空传空串，不为空统一转小写
        basicInfoDTO.seteMail(StringUtils.isBlank(restParam.getEmpEmail())
                ? "" : restParam.getEmpEmail().toLowerCase());
        basicInfoDTO.setDisplayOrder(StringUtils.defaultString(restParam.getEmpSort()));

        // 性别代码映射；映射不到时默认 Unknown
        String restParamGesch = USER_FIELD_GENDER_MAPPING.get(restParam.getGesch());
        basicInfoDTO.setGender(restParamGesch != null ? restParamGesch : "Unknown");

        basicInfoDTO.setZrackyText(StringUtils.defaultString(restParam.getZracky()));
        basicInfoDTO.setNaTxt(StringUtils.defaultString(restParam.getNatio()));
        basicInfoDTO.setWerks(StringUtils.defaultString(restParam.getWerks()));
        basicInfoDTO.setWerksTxt(StringUtils.defaultString(restParam.getWerksTxt()));

        // 成本中心相关（工资 / 差旅）
        basicInfoDTO.setKst01(StringUtils.defaultString(restParam.getKst01()));
        basicInfoDTO.setKst01Txt(StringUtils.defaultString(restParam.getKst01Txt()));
        basicInfoDTO.setKbu01(StringUtils.defaultString(restParam.getKbu01()));
        basicInfoDTO.setKbu01Txt(StringUtils.defaultString(restParam.getKbu01Txt()));
        basicInfoDTO.setKst02(StringUtils.defaultString(restParam.getKst02()));
        basicInfoDTO.setKst02Txt(StringUtils.defaultString(restParam.getKst02Txt()));
        basicInfoDTO.setKbu02(StringUtils.defaultString(restParam.getKbu02()));
        basicInfoDTO.setKbu02Txt(StringUtils.defaultString(restParam.getKbu02Txt()));

        // 专家相关
        basicInfoDTO.setZzjjb(StringUtils.defaultString(restParam.getZzjjb()));
        basicInfoDTO.setZzjjbText(StringUtils.defaultString(restParam.getZzjjbText()));
        basicInfoDTO.setZzjlb(StringUtils.defaultString(restParam.getZzjlb()));
        basicInfoDTO.setZzjlbText(StringUtils.defaultString(restParam.getZzjlbText()));
        basicInfoDTO.setZzjxl(StringUtils.defaultString(restParam.getZzjxl()));
        basicInfoDTO.setZzjxlText(StringUtils.defaultString(restParam.getZzjxlText()));

        // 银行账号
        basicInfoDTO.setBkRef(StringUtils.defaultString(restParam.getBkRef()));
        basicInfoDTO.setBankL(StringUtils.defaultString(restParam.getBankL()));
        basicInfoDTO.setBankA(StringUtils.defaultString(restParam.getBankA()));

        // 职务资格 / 工作资历
        basicInfoDTO.setZglcj(StringUtils.defaultString(restParam.getZglcj()));
        basicInfoDTO.setZglcjText(StringUtils.defaultString(restParam.getZglcjText()));
        basicInfoDTO.setZgllb(StringUtils.defaultString(restParam.getZgllb()));
        basicInfoDTO.setZgllbText(StringUtils.defaultString(restParam.getZgllbText()));
        basicInfoDTO.setZzwflTxt(StringUtils.defaultString(restParam.getZzwflTxt()));
        basicInfoDTO.setZzwcj(StringUtils.defaultString(restParam.getZzwcj()));
        basicInfoDTO.setZzwcjTxt(StringUtils.defaultString(restParam.getZzwcjTxt()));

        // 政治面貌
        basicInfoDTO.setpCode(StringUtils.defaultString(restParam.getpCode()));
        basicInfoDTO.setpCodeTxt(StringUtils.defaultString(restParam.getEmpPoliticalStatus()));

        // 员工组 / 子组
        basicInfoDTO.setPersg(StringUtils.defaultString(restParam.getPersg()));
        basicInfoDTO.setpText(StringUtils.defaultString(restParam.getEmpGroup()));
        basicInfoDTO.setPersk(StringUtils.defaultString(restParam.getPersk()));
        basicInfoDTO.setPerskTxt(StringUtils.defaultString(restParam.getEmpSubGroup()));

        // 岗位
        basicInfoDTO.setPlans(StringUtils.defaultString(restParam.getEmpJobId()));
        basicInfoDTO.setPlstx(StringUtils.defaultString(restParam.getEmpJobFullName()));
        basicInfoDTO.setZzwxl(StringUtils.defaultString(restParam.getZzwxl()));
        basicInfoDTO.setZzwxlText(StringUtils.defaultString(restParam.getEmpPostSeries()));
        basicInfoDTO.setZzgmc(StringUtils.defaultString(restParam.getZzgmc()));
        basicInfoDTO.setZzgmcText(StringUtils.defaultString(restParam.getEmpPost()));
        basicInfoDTO.setZjb(StringUtils.defaultString(restParam.getPostSeriesName()));
        basicInfoDTO.setStell(StringUtils.defaultString(restParam.getStell()));
        basicInfoDTO.setZzw(StringUtils.defaultString(restParam.getZzw()));

        // 婚姻状况
        basicInfoDTO.setFamst(StringUtils.defaultString(restParam.getFamst()));
        basicInfoDTO.setFamstTxt(StringUtils.defaultString(restParam.getFamstTxt()));

        // 日期字段均为可选，先判空再解析时间戳，避免 null/空串 解析时报错
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (StringUtils.isNotBlank(restParam.getEmpBirthday())) {
            basicInfoDTO.setGbDat(sdf.format(new Date(Long.parseLong(restParam.getEmpBirthday().trim()))));
        }
        if (StringUtils.isNotBlank(restParam.getEmpWorkDate())) {
            basicInfoDTO.setDat01(sdf.format(new Date(Long.parseLong(restParam.getEmpWorkDate().trim()))));
        }
        if (StringUtils.isNotBlank(restParam.getEmpGroupDate())) {
            basicInfoDTO.setDat02(sdf.format(new Date(Long.parseLong(restParam.getEmpGroupDate().trim()))));
        }
        if (StringUtils.isNotBlank(restParam.getEmpCompanyDate())) {
            basicInfoDTO.setDat03(sdf.format(new Date(Long.parseLong(restParam.getEmpCompanyDate().trim()))));
        }
        if (StringUtils.isNotBlank(restParam.getEmpSeniorityDate())) {
            basicInfoDTO.setDat04(sdf.format(new Date(Long.parseLong(restParam.getEmpSeniorityDate().trim()))));
        }

        // 联系方式 / 地址
        basicInfoDTO.setUsrId01(StringUtils.defaultString(restParam.getEmpOfficeNumber()));
        basicInfoDTO.setOrt01(StringUtils.defaultString(restParam.getEmpFamilyAddress()));
        basicInfoDTO.setPstlz(StringUtils.defaultString(restParam.getEmpZipCode()));

        // 学历 / 学位 / 院校
        basicInfoDTO.setsText(StringUtils.defaultString(restParam.getEmpDegree()));
        basicInfoDTO.setSlabsTxt(StringUtils.defaultString(restParam.getEmpEducation()));
        basicInfoDTO.setInsti(StringUtils.defaultString(restParam.getEmpSchoolName()));

        // 职业技能等级
        basicInfoDTO.setZzyjndj(StringUtils.defaultString(restParam.getZzyjndj()));
        basicInfoDTO.setZzyjndjTxt(StringUtils.defaultString(restParam.getEmpProSkillsLevel()));

        // 员工职级：map 查不到时传空串，不传 null
        String employeeLevel = USER_FIELD_EMPLOYEE_LEVEL_MAPPING.get(restParam.getEmpExtRankLevel());
        basicInfoDTO.setEmployeeLevel(employeeLevel != null ? employeeLevel : "");

        return basicInfoDTO;
    }

    /**
     * @param restParam: 接到的REST请求参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.EmpLevelInfoDTO
     * @author: liuzhengjian
     * @date: 2020/10/8 11:18 上午
     * @description: 实现行政人员职级信息 将REST接口接收到的参数转换为RPC接口参数
     */
    public EmpLevelInfoDTO levelInfoConvert(EmpLevelInfoDisDataStrDTO restParam) {
        // 声明调用RPC参数对象
        EmpLevelInfoDTO levelInfoDTO = new EmpLevelInfoDTO();
        // 参数映射 这个地方除非有特殊逻辑否则不再赘述
        // 获取REST参数中的人员编码 方便后续调用
        String restParamEmpId = restParam.getEmpId();
        // 如果人员编码以U开头
        if (restParamEmpId.startsWith("U")) {
            levelInfoDTO.setId(restParamEmpId);
            levelInfoDTO.setCode(restParamEmpId);
        }
        // 否则在人员编码开头增加U作为ID和编码
        else {
            levelInfoDTO.setId("U" + restParamEmpId);
            levelInfoDTO.setCode("U" + restParamEmpId);
        }
        levelInfoDTO.setName(restParam.getEmpName());
        if (restParam.getEmpExtIsLeader() == null || restParam.getEmpExtIsLeader().length() == 0) {
            levelInfoDTO.setIsLeader("否");
        } else {
            if ("0".equals(restParam.getEmpExtIsLeader())) {
                levelInfoDTO.setIsLeader("是");
            } else {
                levelInfoDTO.setIsLeader("否");
            }
        }
        if (restParam.getEmpExtWhetherRecord() == null || restParam.getEmpExtWhetherRecord().length() == 0) {
            levelInfoDTO.setWhetherRecord("否");
        } else {
            if ("0".equals(restParam.getEmpExtWhetherRecord())) {
                levelInfoDTO.setWhetherRecord("是");
            } else {
                levelInfoDTO.setWhetherRecord("否");
            }
        }
        return levelInfoDTO;
    }

    /**
     * @param restParam: 接到的REST请求参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.EmpBasicInfoDTO
     * @author: liuzhengjian
     * @date: 2020/10/10 2:32 下午
     * @description: 实现外部人员信息 将REST接口接收到的参数转换为RPC接口参数
     */
    public EmpBasicInfoDTO outsideInfoConvert(EmpOutsideInfoDisDataStrDTO restParam) {
        // 声明调用RPC参数对象
        EmpBasicInfoDTO basicInfoDTO = new EmpBasicInfoDTO();
        // 参数映射 这个地方除非有特殊逻辑否则不再赘述
        // 获取REST参数中的人员编码 方便后续调用
        String restParamEmpId = restParam.getEpId();
        // 如果人员编码以U开头
        if (restParamEmpId.startsWith("L")) {
            basicInfoDTO.setId(restParamEmpId);
            basicInfoDTO.setCode(restParamEmpId);
        }
        // 否则在人员编码开头增加U作为ID和编码
        else {
            basicInfoDTO.setId("L" + restParamEmpId);
            basicInfoDTO.setCode("L" + restParamEmpId);
        }
        basicInfoDTO.setName(restParam.getEpUserName());
        // 这里全称为 {[人员编码]姓名} 作为显示名称
        basicInfoDTO.setDisplayName("[" + basicInfoDTO.getCode() + "]" + restParam.getEpUserName());
        basicInfoDTO.setOrganization(restParam.getEpPartner());
        // 获取证件类型的映射后的值
        String restParamIdType = USER_FIELD_ID_TYPE_MAPPING.get(restParam.getEpCardType());
        // 如果映射后的值为空 直接赋值其他因私出国境证件的值
        if (restParamIdType == null) {
            basicInfoDTO.setIdentityType("OtherPrivateDocuments");
        }
        // 否则赋值映射后的值
        else {
            basicInfoDTO.setIdentityType(restParamIdType);
        }
        basicInfoDTO.setIdNumber(restParam.getEpCardEno());
        basicInfoDTO.setContactInfo(restParam.getEpMobileNumber());
        basicInfoDTO.setDisplayOrder("1000");
        basicInfoDTO.seteMail(restParam.getEpEmail().toLowerCase());
        String restParamGesch = USER_FIELD_GENDER_MAPPING.get(restParam.getEpSex());
        // 如果映射后的值为空 直接赋值未知的值
        if (restParamGesch == null) {
            basicInfoDTO.setGender("Unknown");
        }
        // 否则赋值映射后的值
        else {
            basicInfoDTO.setGender(restParamGesch);
        }
        return basicInfoDTO;
    }
}
