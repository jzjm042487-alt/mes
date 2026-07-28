package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert;

import com.alibaba.fastjson.JSON;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.CustomTaxInfoStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.PartnerDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository.*;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.*;

@Slf4j
public class PartnerConvert {
    // 是否集团供应 是
    private static final String S = "0";
    // 是否集团供应 否
    private static final String F = "1";

    private static final String Q = "2";

    private static final BfnationRepository bfnationRepository = SpringBeanUtils.getBean(BfnationRepository.class);

    private static final BfpartnerTypeRepository bfpartnerTypeRepository = SpringBeanUtils.getBean(BfpartnerTypeRepository.class);

    private static final BfadmindivisionRepository bfadmindivisionRepository = SpringBeanUtils.getBean(BfadmindivisionRepository.class);

    private static final BfNationalAndRegionalDictRepository bfNationalAndRegionalDictRepository = SpringBeanUtils.getBean(BfNationalAndRegionalDictRepository.class);

    private static final DecBfcodeitemsRepository decBfcodeitemsRepository = SpringBeanUtils.getBean(DecBfcodeitemsRepository.class);

    public static PartnerDTO restTaxConvertParam(CustomTaxInfoStrDTO taxParam) {
        PartnerDTO partnerDTO = new PartnerDTO();
        String khPartnerId = bfnationRepository.queryKhByCode(taxParam.getC_PAR_ID());
        if (khPartnerId != null && !StringUtils.isBlank(khPartnerId)) {
            // 存在客户信息
            partnerDTO.setId(khPartnerId);
            partnerDTO.setTaxpayer(taxParam.getC_COMPANY_NAME());  // 企业名称
            partnerDTO.setTaxIdNumber(taxParam.getC_COMPANY_CODE()); // 纳税人识别号
            partnerDTO.setTypeoftaxpayer(taxParam.getC_NSR_TYPE()); //纳税人类型
            //  partnerDTO.setTelforinvoice(taxParam.getC_TEL_NUM());
            partnerDTO.setPlaintext1(taxParam.getC_BANK_NAME() + taxParam.getC_BANK_ACCOUNT()); // 开户行及账号（仅开发票用）
            partnerDTO.setPlaintext2(taxParam.getC_KP_ADDRESS() + taxParam.getC_TEL_NUM());  //地址及电话（仅开发票用）
            return partnerDTO;
        } else {
            return null;
        }
    }

    /**
     * @param restParam: rest接口参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.OrganizationDTO
     * @author: liuzhengjian
     * @date: 2020/9/22 2:23 下午
     * @description: 将rest接口参数对象转换为RPC接口参数对象 适用于往来单位基本信息进行转换
     */
    public static PartnerDTO restParamConvertRpcParam(PartnerDisDataStrDTO restParam) {
        // 声明RPC调用参数对象
        PartnerDTO partnerDTO = new PartnerDTO();

        // 使用范围：空组织范围
        // 单位编号（后需要改成SAP编号   C_PAR_ERPSUPCODE  赋值  ）
        String code = StringUtils.EMPTY;
        // 供应商
        String gys = restParam.getC_PAR_ERPSUPCODE();

        // 判断是 供应商：KOO 开始
        // ERP供应商代码
        if (StringUtils.isNotBlank(gys)) {
            code = codeCover(gys, restParam.getC_PAR_CN(), "K");
            partnerDTO.setCode(code);
        } else {
            // 查询 P码对应的编码 有没有
            String s = bfnationRepository.queryByCode(restParam.getC_PAR_ID());
            partnerDTO.setCode(StringUtils.isBlank(s) ? restParam.getC_PAR_ID() : s);
        }


        //// 判断是 客户：D00 开始
        //if (StringUtils.equals("0", restParam.getC_PAR_SN())) {
        //    // ERP客户代码
        //    if (StringUtils.isNotBlank(kh)) {
        //        code = codeCover(kh, restParam.getC_PAR_SN(), "D");
        //        partnerDTO.setCode(code);
        //    } else {
        //        // 查询 P码对应的编码 有没有
        //        String s = bfnationRepository.queryByCode(restParam.getC_PAR_ID());
        //        partnerDTO.setCode(StringUtils.isBlank(s) ? restParam.getC_PAR_ID() : s);
        //    }
        //}

        // 0 0

        // ERP客户代码
        //partnerDTO.setPlaintext2(restParam.getC_PAR_ERPCUSCODE());

        //合作伙伴编码
        partnerDTO.setReferid1(restParam.getC_PAR_ID());

        // 企业性质NM
        partnerDTO.setUNITNATURE(decBfcodeitemsRepository.queryByCode(restParam.getC_PAR_DWXZNM()));
        //企业规模NM
        partnerDTO.setREFERID5(restParam.getC_PAR_QYGMNM());
        //企业规模
        partnerDTO.setPlaintext5(restParam.getC_PAR_QYGM());

        //所属集团
        partnerDTO.setEXTC_ZDECTXT1(restParam.getC_ZSSJTCD());
        //行业大类编码
        partnerDTO.setEXTC_ZDECTXT2(restParam.getC_HYDL());
        //行业大类名称
        partnerDTO.setEXTC_ZDECTXT3(restParam.getC_HYDLCD());
        //行业中类编码
        partnerDTO.setEXTC_ZDECTXT4(restParam.getC_HYZL());
        //行业中类名称
        partnerDTO.setEXTC_ZDECTXT5(restParam.getC_HYZLCD());

        //单位名称
        partnerDTO.setName(restParam.getC_PAR_FULLCNAME());
        //单位名称
        partnerDTO.setNameChs(restParam.getC_PAR_FULLCNAME());
        // partnerDTO.setNameLanguages(restParam.getC_PAR_FULLCNAME());

        //往来单位类别(******************需要改成正式环境的类别)
        //获取往来单位分类ID(默认取编号为0001的)
        RpcClientManager rpcClientManager = new RpcClientManager();
        String partnerTypeID;
        if (StringUtils.equals("0", restParam.getC_SFGL())) {
            partnerTypeID = rpcClientManager.queryPartnerTypeID("0001");
        } else {
            partnerTypeID = rpcClientManager.queryPartnerTypeID("0002");
        }
        partnerDTO.setType(partnerTypeID);

        //社会统一信用代码
        partnerDTO.setOrganizationcode(restParam.getC_PAR_ENPXCODE());

        //组织机构类型
        String parType = restParam.getC_PAR_TYPE();

        //是否内部关联单位 MDM: 0-是 1-否   IGIX: 0-否 1-是
        String sfgl = restParam.getC_SFGL();
        List<BfpartnertypeEntity> list = bfpartnerTypeRepository.findAll();
        if (StringUtils.equals(sfgl, "1")) { // 非内部单位
            partnerDTO.setInteriorcompany("0");
            // 往来单位类别 修改为内部单位
            for (BfpartnertypeEntity b : list) {
                // MDM：境内企业
                if (StringUtils.equals("1", parType)) {
                    if (StringUtils.equals("0002", b.getCode())) {
                        partnerDTO.setType(b.getId());
                        break;
                    }
                } else
                    // MDM：境外企业
                    if (StringUtils.equals("2", parType)) {
                        if (StringUtils.equals("0003", b.getCode())) {
                            partnerDTO.setType(b.getId());
                            break;
                        }
                    } else {
                        if (StringUtils.equals("0002", b.getCode())) {
                            partnerDTO.setType(b.getId());
                            break;
                        }
                    }
            }
        } else if (StringUtils.equals(sfgl, "0")) {
            //勾选内部单位
            partnerDTO.setInteriorcompany("1");
            // 往来单位类别 修改为内部单位
            for (BfpartnertypeEntity b : list) {
                if (StringUtils.equals("0001", b.getCode())) {
                    partnerDTO.setType(b.getId());
                    break;
                }
            }
        } else {
            partnerDTO.setInteriorcompany("0");
            for (BfpartnertypeEntity b : list) {
                // MDM：境内企业
                if (StringUtils.equals("1", parType)) {
                    if (StringUtils.equals("0002", b.getCode())) {
                        partnerDTO.setType(b.getId());
                        break;
                    }
                } else
                    // MDM：境外企业
                    if (StringUtils.equals("2", parType)) {
                        if (StringUtils.equals("0003", b.getCode())) {
                            partnerDTO.setType(b.getId());
                            break;
                        }
                    } else {
                        if (StringUtils.equals("0002", b.getCode())) {
                            partnerDTO.setType(b.getId());
                            break;
                        }
                    }
            }
        }

        //中文简称
        partnerDTO.setShortname(restParam.getC_PAR_SIMPLECNAME());

        //是否供应商
        String sfgys = restParam.getC_PAR_CN();
        if (StringUtils.equals(sfgys, "0")) {
            partnerDTO.setIsvender("1");
        } else {
            partnerDTO.setIsvender("0");
        }
        partnerDTO.setIscustomer("0");

        //法人代表
        partnerDTO.setRepresentative(restParam.getC_PAR_ENPLAWPERSON());

        //注册资金
        partnerDTO.setRegisteredcapital(restParam.getC_PAR_ENPREGCAPITAL());

        //电子邮箱
        partnerDTO.setEmail(restParam.getC_PAR_EMAIL());

        //自定义字段
        // partnerDTO.setPlaintext1(restParam.getC_PAR_ERPSUPCODE());

        partnerDTO.setPlaintext3(restParam.getC_PAR_ERPSUPCODE_FZ());
        partnerDTO.setPlaintext4(restParam.getC_PAR_ERPCUSCODE_FZ());
        if (restParam.getC_PAR_DATE() != null && !"".equals(restParam.getC_PAR_DATE())) {
            String timestampstr = restParam.getC_PAR_DATE().trim();
            long timestamp = Long.parseLong(timestampstr);
            java.util.Date date = new java.util.Date(timestamp);
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = sdf.format(date);
            partnerDTO.setREGISTEREDTIME(formattedDate);
        }
        // DOMAINTYPE 收到0存0 收到1存2 收到空存2
        // 使用范围，新增默认公有，0公有 1组织私有 2组织范围
        // 如果是集团供应商：0 首次申请供应商公司代码
        // 如果不是集团供应商：1 走首次申请供应商公司代码
        String sn = restParam.getC_PAR_JT_SN();
        if (StringUtils.equals("0", sn)) {
            partnerDTO.setDomaintype("0");
        }
        // OWNERDOMAIN 组织范围
        if (StringUtils.equals("1", sn) || StringUtils.isBlank(sn)) {
            partnerDTO.setDomaintype("2");
            // erpGysCode ERP供应商代码
            String nullDoMain = bfnationRepository.queryByBfDfDoMain("NULLDOMAIN");
            if (StringUtils.isBlank(gys)) {
                if (StringUtils.isBlank(nullDoMain)) {
                    partnerDTO.setOwnerdomain("不存在编号为NULLDOMAIN的组织范围！");
                } else {
                    partnerDTO.setOwnerdomain(nullDoMain);
                }
            } else {
                // 首次申请供应商公司代码 50027326
                String s1 = restParam.getC_SUP_ERPCOMPCODE();
                // 判断 供应商、客户公司代码 是否为空
                if (StringUtils.equals("0", sfgys) && StringUtils.isNotBlank(s1)) {
                    // 赋值 组织范围主表ID
                    String doMainId = rpcClientManager.queryAdminOrgId(s1); // G50222788
                    partnerDTO.setOwnerdomain(doMainId);
                } else if (StringUtils.equals("0", sfgys) && StringUtils.isBlank(s1)) {
                    partnerDTO.setOwnerdomain(nullDoMain);
                }
            }
        }
        //在用停用状态同步
        log.error("restParam.getDefaultFieldSTATUS():" + restParam.getDefaultFieldSTATUS());
        if (restParam.getDefaultFieldSTATUS() != null &&
                !restParam.getDefaultFieldSTATUS().equals("")) {
            partnerDTO.setStateIsenable(restParam.getDefaultFieldSTATUS());
        } else {
            partnerDTO.setStateIsenable("1");
        }
        // 加入省份
        String enpregProvince = restParam.getC_PAR_ENPREGPROVINCE();
        if (enpregProvince != null || !"".equals(enpregProvince)) {
            while (enpregProvince.length() < 6) {
                enpregProvince += "0";
            }
            partnerDTO.setReferid2(enpregProvince);
        }
        // 加入城市
        String enpregcity = restParam.getC_PAR_ENPREGCITY();
        if (enpregcity != null || !"".equals(enpregcity)) {
            while (enpregcity.length() < 6) {
                enpregcity += "0";
            }
            partnerDTO.setReferid3(enpregcity);
        }

        //电子签章默认给1 （张进文需求）
        partnerDTO.setENABLEESIGN("1");

        // 返回RPC接口参数对象
        return partnerDTO;
    }

    public static PartnerDTO restParamConvertRpcParamKh(PartnerDisDataStrDTO restParam) {
        // 声明RPC调用参数对象
        PartnerDTO partnerDTO = new PartnerDTO();

        // 使用范围：空组织范围
        // 单位编号（后需要改成SAP编号   C_PAR_ERPSUPCODE  赋值  ）
        String code = StringUtils.EMPTY;
        // 客户
        String kh = restParam.getC_PAR_ERPCUSCODE();
        // 判断是 客户：DOO 开始
        // ERP客户diamagnetic
//        if (StringUtils.isNotBlank(kh)) {
        code = codeCover(kh, restParam.getC_PAR_SN(), "D");
        partnerDTO.setCode(code);
//        } else {
//            // 查询 P码对应的编码 有没有
//            String s = bfnationRepository.queryByCode(restParam.getC_PAR_ID());
//            partnerDTO.setCode(StringUtils.isBlank(s) ? restParam.getC_PAR_ID() : s);
//        }
        // ERP客户代码
        //partnerDTO.setPlaintext2(restParam.getC_PAR_ERPCUSCODE());

        //合作伙伴编码
        partnerDTO.setReferid1(restParam.getC_PAR_ID());

        // 企业性质NM
        partnerDTO.setUNITNATURE(decBfcodeitemsRepository.queryByCode(restParam.getC_PAR_DWXZNM()));
        //企业规模NM
        partnerDTO.setREFERID5(restParam.getC_PAR_QYGMNM());
        //企业规模
        partnerDTO.setPlaintext5(restParam.getC_PAR_QYGM());

        //所属集团
        partnerDTO.setEXTC_ZDECTXT1(restParam.getC_ZSSJTCD());
        //行业大类编码
        partnerDTO.setEXTC_ZDECTXT2(restParam.getC_HYDL());
        //行业大类名称
        partnerDTO.setEXTC_ZDECTXT3(restParam.getC_HYDLCD());
        //行业中类编码
        partnerDTO.setEXTC_ZDECTXT4(restParam.getC_HYZL());
        //行业中类名称
        partnerDTO.setEXTC_ZDECTXT5(restParam.getC_HYZLCD());

        //单位名称
        partnerDTO.setName(restParam.getC_PAR_FULLCNAME());
        //单位名称
        partnerDTO.setNameChs(restParam.getC_PAR_FULLCNAME());
        partnerDTO.setNameLanguages(restParam.getC_PAR_FULLCNAME());
        //往来单位类别(******************需要改成正式环境的类别)
        //获取往来单位分类ID(默认取编号为0001的)
        //社会统一信用代码
        partnerDTO.setOrganizationcode(restParam.getC_PAR_ENPXCODE());
        //组织机构类型
        String parType = restParam.getC_PAR_TYPE();
        //是否内部关联单位 MDM: 0-是 1-否   IGIX: 0-否 1-是
        String sfgl = restParam.getC_SFGL();
        List<BfpartnertypeEntity> list = bfpartnerTypeRepository.findAll();
        if (StringUtils.equals(sfgl, "1")) {
            //不勾选内部单位
            partnerDTO.setInteriorcompany("0");
            // 往来单位类别 修改为内部单位
            for (BfpartnertypeEntity b : list) {
                // MDM：境内企业
                if (StringUtils.equals("1", parType)) {
                    if (StringUtils.equals("0002", b.getCode())) {
                        partnerDTO.setType(b.getId());
                        break;
                    }
                } else
                    // MDM：境外企业
                    if (StringUtils.equals("2", parType)) {
                        if (StringUtils.equals("0003", b.getCode())) {
                            partnerDTO.setType(b.getId());
                            break;
                        }
                    } else {
                        if (StringUtils.equals("0002", b.getCode())) {
                            partnerDTO.setType(b.getId());
                            break;
                        }
                    }
            }
        } else if (StringUtils.equals(sfgl, "0")) {
            //勾选内部单位
            partnerDTO.setInteriorcompany("1");
            // 往来单位类别 修改为内部单位
            for (BfpartnertypeEntity b : list) {
                if (StringUtils.equals("0001", b.getCode())) {
                    partnerDTO.setType(b.getId());
                    break;
                }
            }
        } else {
            partnerDTO.setInteriorcompany("0");
            for (BfpartnertypeEntity b : list) {
                // MDM：境内企业
                if (StringUtils.equals("1", parType)) {
                    if (StringUtils.equals("0002", b.getCode())) {
                        partnerDTO.setType(b.getId());
                        break;
                    }
                } else if (StringUtils.equals("2", parType)) {
                    if (StringUtils.equals("0003", b.getCode())) {
                        partnerDTO.setType(b.getId());
                        break;
                    }
                } else {
                    if (StringUtils.equals("0002", b.getCode())) {
                        partnerDTO.setType(b.getId());
                        break;
                    }
                }
            }
        }

        //中文简称
        partnerDTO.setShortname(restParam.getC_PAR_SIMPLECNAME());

        //是否客户
        partnerDTO.setIscustomer("1");
        partnerDTO.setIsvender("0");

        //法人代表
        partnerDTO.setRepresentative(restParam.getC_PAR_ENPLAWPERSON());

        //注册资金
        partnerDTO.setRegisteredcapital(restParam.getC_PAR_ENPREGCAPITAL());

        //电子邮箱
        partnerDTO.setEmail(restParam.getC_PAR_EMAIL());

        //自定义字段
        //partnerDTO.setPlaintext1(restParam.getC_PAR_ERPSUPCODE());
        partnerDTO.setPlaintext3(restParam.getC_PAR_ERPSUPCODE_FZ());
        partnerDTO.setPlaintext4(restParam.getC_PAR_ERPCUSCODE_FZ());
        if (restParam.getC_PAR_DATE() != null && !"".equals(restParam.getC_PAR_DATE())) {
            String timestampstr = restParam.getC_PAR_DATE().trim();
            long timestamp = Long.parseLong(timestampstr);
            java.util.Date date = new java.util.Date(timestamp);
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = sdf.format(date);
            partnerDTO.setREGISTEREDTIME(formattedDate);
        }

        RpcClientManager rpcClientManager = new RpcClientManager();
        // DOMAINTYPE 收到0存0 收到1存2 收到空存2
        // 使用范围，新增默认公有，0公有 1组织私有 2组织范围
        // 如果是集团供应商：0 首次申请供应商公司代码
        // 如果不是集团供应商：1 走首次申请供应商公司代码
        String jtsn = "1";
        //       restParam.getC_PAR_JT_SN(); //没有集团级客户的概念
        if (StringUtils.equals("0", jtsn)) {
            partnerDTO.setDomaintype("0");
        }
        // OWNERDOMAIN 组织范围
        if (StringUtils.equals("1", jtsn) || StringUtils.isBlank(jtsn)) {
            partnerDTO.setDomaintype("2");
            // erpGysCode ERP供应商代码
            String nullDoMain = bfnationRepository.queryByBfDfDoMain("NULLDOMAIN");
            if (StringUtils.isBlank(kh)) {
                if (StringUtils.isBlank(nullDoMain)) {
                    partnerDTO.setOwnerdomain("不存在编号为NULLDOMAIN的组织范围！");
                } else {
                    partnerDTO.setOwnerdomain(nullDoMain);
                }
            } else {
                // 首次申请供应商公司代码
//                String s1 = restParam.getC_SUP_ERPCOMPCODE();
                // 首次申请客户公司代码
                String s2 = restParam.getC_CUS_ERPCOMPCODE();
                // 判断 供应商、客户公司代码 是否为空
                if (StringUtils.isNotBlank(s2)) {
                    // 赋值 组织范围主表ID
                    String doMainId = rpcClientManager.queryAdminOrgId(s2);
                    partnerDTO.setOwnerdomain(doMainId);
                } else if (StringUtils.isBlank(s2)) {
                    partnerDTO.setOwnerdomain(nullDoMain);
                }
            }
        }
        // 返回RPC接口参数对象
        log.error("restParam.getDefaultFieldSTATUS():" + restParam.getDefaultFieldSTATUS());
        if (restParam.getDefaultFieldSTATUS() != null &&
                !restParam.getDefaultFieldSTATUS().equals("")) {
            partnerDTO.setStateIsenable(restParam.getDefaultFieldSTATUS());
        } else {
            partnerDTO.setStateIsenable("1");
        }
        // 加入省份
        String enpregProvince = restParam.getC_PAR_ENPREGPROVINCE();
        if (enpregProvince != null || !"".equals(enpregProvince)) {
            while (enpregProvince.length() < 6) {
                enpregProvince += "0";
            }
            partnerDTO.setReferid2(enpregProvince);
        }
        // 加入城市
        String enpregcity = restParam.getC_PAR_ENPREGCITY();
        if (enpregcity != null || !"".equals(enpregcity)) {
            while (enpregcity.length() < 6) {
                enpregcity += "0";
            }
            partnerDTO.setReferid3(enpregcity);
        }

        //电子签章默认给1 （张进文需求）
        //partnerDTO.setENABLEESIGN("1");

        log.error("客户数据处理：" + partnerDTO);
        return partnerDTO;
    }

    public static String codeCover(String code, String wlxz, String gk) { // 001321321 0
        int num = 11;
        String gys = "K";
        String kh = "D";
        String str = StringUtils.EMPTY;
        if (code.length() != 0 && num > code.length()) {
            int i = num - code.length();
            for (int j = 0; j < i - 1; j++) {
                str += "0";
            }
            if (StringUtils.equals(gk, gys) && StringUtils.equals(wlxz, "0")) {
                // 是供应商
                return gys + str + code;
            }
            if (StringUtils.equals(gk, kh) && StringUtils.equals(wlxz, "0")) {
                // 是客户
                return kh + str + code;
            }
        }
        return StringUtils.EMPTY;
    }

    /**
     * @param restParam: rest接口参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.OrganizationDTO
     * @author: liuzhengjian
     * @date: 2020/9/22 2:23 下午
     * @description: 将rest接口参数对象转换为RPC接口参数对象 适用于往来单位地址信息进行转换
     */
    public static PartnerAddressDTO restParamConvertPartnerAddressDTO(PartnerDisDataStrDTO restParam) {
        // 声明RPC调用参数对象
        PartnerAddressDTO partnerAddressDTO = new PartnerAddressDTO();
        //ID
        partnerAddressDTO.setId("");
        //编号
        partnerAddressDTO.setCode("001");

        //国家地区（018中国）从国家地区字典里查
        String TWOCHARCODE = restParam.getC_PAR_ENPREGCOUNTRY().trim();
        String countryorregion = "";
        if (TWOCHARCODE == null || "".equals(TWOCHARCODE)) {
            partnerAddressDTO.setCountryorregion("7daf073a-30fd-4c91-8e11-8c20d8d87d85");
        } else {
            countryorregion = bfNationalAndRegionalDictRepository.queryIdByTwocharcode(TWOCHARCODE);
            if (countryorregion == null || "".equals(countryorregion)) {
                partnerAddressDTO.setCountryorregion("7daf073a-30fd-4c91-8e11-8c20d8d87d85");
            } else {
                partnerAddressDTO.setCountryorregion(countryorregion);
            }
        }
        log.error("同步往来单位--国家地区ID：" + countryorregion);

        //地址类型，默认一个
        partnerAddressDTO.setAddrtype("");
        //是否默认
        partnerAddressDTO.setIsmain("1");
        //详细地址
        partnerAddressDTO.setStreetno(restParam.getC_PAR_ENPREGADDRESS());
        //联系电话
        partnerAddressDTO.setContactnum(restParam.getC_PAR_CONTACTNUMBER());

        Map<String, Object> addrStructMap = new HashMap<String, Object>();
        handleAddr(restParam);

        String enpregProvince = restParam.getC_PAR_ENPREGPROVINCE();
        String lookup1ID = "";
        String lookup1Name = "";
        if (enpregProvince != null || !"".equals(enpregProvince)) {
            lookup1ID = bfadmindivisionRepository.queryIdByCode(enpregProvince);
            lookup1Name = bfadmindivisionRepository.queryNameByCode(enpregProvince);
        }
        Map<String, String> lookup1 = new HashMap<String, String>();
        if (lookup1ID != null && !lookup1ID.isEmpty()) {
            lookup1.put("Value", lookup1ID);
        } else {
            lookup1.put("Value", "");
        }
        if (lookup1Name != null && !lookup1Name.isEmpty()) {
            lookup1.put("Display", lookup1Name);
        } else {
            lookup1.put("Display", "");
        }
        addrStructMap.put("addressLookup1", lookup1);

        String enpregCity = restParam.getC_PAR_ENPREGCITY();
        String lookup2ID = "";
        String lookup2Name = "";
        if (enpregCity != null && !"".equals(enpregCity)) {
            lookup2ID = bfadmindivisionRepository.queryIdByCode(enpregCity);
            lookup2Name = bfadmindivisionRepository.queryNameByCode(enpregCity);
        }
        Map<String, String> lookup2 = new HashMap<String, String>();
        if (lookup2ID != null && !"".equals(lookup2ID)) {
            lookup2.put("Value", lookup2ID);
        } else {
            lookup2.put("Value", "");
        }
        if (lookup2Name != null && !"".equals(lookup2Name)) {
            lookup2.put("Display", lookup2Name);
        } else {
            lookup2.put("Display", "");
        }
        addrStructMap.put("addressLookup2", lookup2);

        String enpDistrict = restParam.getC_PAR_ENPDISTRICT();
        String lookup3ID = "";
        String lookup3Name = "";
        if (enpDistrict != null && !"".equals(enpDistrict)) {
            lookup3ID = bfadmindivisionRepository.queryIdByCode(enpDistrict);
            lookup3Name = bfadmindivisionRepository.queryNameByCode(enpDistrict);
        }
        Map<String, String> lookup3 = new HashMap<String, String>();
        if (lookup3ID != null && !"".equals(lookup3ID)) {
            lookup3.put("Value", lookup3ID);
        } else {
            lookup3.put("Value", "");
        }
        if (lookup3Name != null && !"".equals(lookup3Name)) {
            lookup3.put("Display", lookup3Name);
        } else {
            lookup3.put("Display", "");
        }
        addrStructMap.put("addressLookup3", lookup3);

        Map<String, String> lookup4 = new HashMap<>();
        lookup4.put("Value", restParam.getC_PAR_ENPREGADDRESS());
        addrStructMap.put("addressInput1", lookup4);

        partnerAddressDTO.setADDRSTRUCT(JSON.toJSONString(addrStructMap));

        log.error("addrStructMap-->" + JSON.toJSONString(addrStructMap));
        // 返回RPC接口参数对象
        return partnerAddressDTO;
    }


    private static void handleAddr(PartnerDisDataStrDTO restParam) {
        if (restParam.getC_PAR_ENPREGPROVINCE() != null && restParam.getC_PAR_ENPREGPROVINCE().length() != 0) {
            if (restParam.getC_PAR_ENPREGPROVINCE().length() == 2) {
                restParam.setC_PAR_ENPREGPROVINCE(restParam.getC_PAR_ENPREGPROVINCE() + "0000");
                ;
            }
        }
        if (restParam.getC_PAR_ENPREGCITY() != null && restParam.getC_PAR_ENPREGCITY().length() != 0) {
            if (restParam.getC_PAR_ENPREGCITY().length() == 4) {
                restParam.setC_PAR_ENPREGCITY(restParam.getC_PAR_ENPREGCITY() + "00");
            }
        }

    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.OrganizationDTO
     * @author: liuzhengjian
     * @date: 2020/9/22 2:23 下午
     * @description: 将rest接口参数对象转换为RPC接口参数对象 适用于往来单位银行账号信息进行转换
     */
    public static List<PartnerBankAccountsDTO> restParamConvertPartnerBankAccountsDTO(Map<String, Object> map) {
        List<PartnerBankAccountsDTO> bankAccountsDTOList = new ArrayList<>();
        PartnerDisDataStrRepository repository = SpringBeanUtils.getBean(PartnerDisDataStrRepository.class);
        BfnationRepository bfnationRepository = SpringBeanUtils.getBean(BfnationRepository.class);
        // PartnerDisDataStrDTO 往来单位类
        String cParId = map.get("C_PAR_ID").toString(); // P 码
        List<String> list = null;
        list = repository.queryByPartnerId(cParId);
        // todo  map.get("FROMSOURCE")  //FROMSOURCE   值：CRM/SRM  CRM = D SRM = K
//        if("CRM".equals(map.get("FROMSOURCE").toString())) {
//            list = repository.queryDByPartnerId(cParId);
//        } else {
//            list =  repository.queryKByPartnerId(cParId);
//        }
//        if (null == list || list.size() <= 0) {
//            return null;
//        }
        list.forEach(partnerId -> {
            PartnerBankAccountsDTO partnerBankAccountsDTO = new PartnerBankAccountsDTO();
            partnerBankAccountsDTO.setPartnerid(partnerId);
            //ID
            partnerBankAccountsDTO.setId(UUID.randomUUID().toString());
            //账号
            partnerBankAccountsDTO.setAccountcode(map.get("C_PAR_BANKACCOUNT").toString());
            //账号名称
            partnerBankAccountsDTO.setAccountname(map.get("C_PAR_ACCOUNTNAME").toString());
            //所属银行id(根据联行号查询)
            String bankID = queryBankID(map.get("C_PAR_BANKCODE").toString());
            partnerBankAccountsDTO.setInbank(bankID);
            // 往来单位ID 同步银行行号子表 需要通过 合作伙伴P码	C_PAR_ID 查询出来 往来单位的ID
            //两个
            //是否默认
            String c_iddft = map.get("C_IDDFT").toString();
            if (StringUtils.equals(c_iddft, "0")) {
                partnerBankAccountsDTO.setIsmain("1");
            } else {
                partnerBankAccountsDTO.setIsmain("0");
            }
            String c_ccy = map.get("C_CCY") != null ? map.get("C_CCY").toString() : "";
            // 临时日志
            log.error("c_ccy-->" + c_ccy);
            if (c_ccy != "") {
                Map<String, String> map1 = queryBz(map.get("C_CCY").toString());
                if (map1 != null && !map1.isEmpty()) {
                    // 账号币种
                    partnerBankAccountsDTO.setCurrencylist(map1.get("ID"));
                    partnerBankAccountsDTO.setCurrencylist_name(map1.get("NAME"));
                }
            }
            //国家或地区
            String code = map.get("C_PAR_BANGKCOUNTRY").toString();
            if (StringUtils.isNotBlank(code)) {
                // 二字符代码 查找对应ID
                partnerBankAccountsDTO.setCountry(bfnationRepository.queryByTwoCharCode(code));
            } else {
                partnerBankAccountsDTO.setCountry(StringUtils.EMPTY);
            }
            //账号状态
            String status = map.get("_STATUS").toString();
            if (StringUtils.equals(status, "1")) {
                partnerBankAccountsDTO.setAccountstate("0");
            } else if (StringUtils.equals(status, "0")) {
                partnerBankAccountsDTO.setAccountstate("1");
            } else {
                partnerBankAccountsDTO.setAccountstate("2");
            }

            //省份
            String province = bfnationRepository.queryPROVINCE(bankID);
            partnerBankAccountsDTO.setProvince(province != null ? province : StringUtils.EMPTY);

            //城市 先不传
            String city = bfnationRepository.queryCity(bankID);
            partnerBankAccountsDTO.setCity(city != null ? city : StringUtils.EMPTY);
            //账户类型 传编码，01-电票，02-电汇，03-电票/电汇
            String accountCode = map.get("C_PAR_ACCOUNTTYPE").toString();
            partnerBankAccountsDTO.setRemark(accountType(accountCode));
            bankAccountsDTOList.add(partnerBankAccountsDTO);
        });
        // 返回RPC接口参数对象
        return bankAccountsDTOList;
    }

    private static String accountType(String code) {
        // S 成功,F 失败
        switch (code) {
            case "01":
                return "1";
            case "02":
                return "2";
            case "03":
                return "3";
            default:
                return "4";
        }
    }


    /**
     * @param bankidentifier: 联行号
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2022/01/12 7:02 下午
     * @description: 根据联行号查询所属银行id
     */
    public static String queryBankID(String bankidentifier) {
        String sql = String.format("SELECT ID AS \"result\" FROM BFBANK WHERE BANKIDENTIFIER = '%s' ", bankidentifier);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }

        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    public static Map<String, String> queryBz(String bzcode) {
        String sql = String.format("SELECT ID AS ID, NAME_CHS AS NAME FROM BFCURRENCY where code = '%s' ", bzcode);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return null;
        }
        Object o1 = Optional.ofNullable(resultList.get(0).get("ID")).orElse("");
        Object o2 = Optional.ofNullable(resultList.get(0).get("NAME")).orElse("");
        Map<String, String> o = new HashMap<>();
        o.put("ID", o2.toString());
        o.put("NAME", o1.toString());
        return o;
    }

    public static String queryNullDomain() {
        String nullDoMain = "";
        nullDoMain = bfnationRepository.queryByBfDfDoMain("NULLDOMAIN") + "";
        return nullDoMain;

    }


}
