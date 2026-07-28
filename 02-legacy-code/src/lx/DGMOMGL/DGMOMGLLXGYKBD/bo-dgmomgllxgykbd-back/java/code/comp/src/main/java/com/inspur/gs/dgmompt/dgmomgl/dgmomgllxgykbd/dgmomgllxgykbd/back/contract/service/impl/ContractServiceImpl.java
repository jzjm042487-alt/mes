package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.service.impl;

import cn.hutool.core.lang.Singleton;
import cn.hutool.core.net.url.UrlBuilder;
import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.config.ConfigUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.ApproveDetailVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.FactoryVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.addSignerByFile.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtil;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.*;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.FileMaintenance;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.sql.FileMaintenanceSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.service.impl.ManHourServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.constant.ApiUrl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.constant.ParamConstant;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.account.AccountTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.account.CertificateTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.contract.FilePathTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.contract.LastFileTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.enterprise.EnterpriseTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.intention.IntentionPurposeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.intention.IntentionTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.intention.IntentionWayEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.bean.Factory;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.bean.Person;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.realName.OrgAuthTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.service.ContractService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.CreateByFileApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.CreateByFileReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.AddSignerByFileApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.AddSignerReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.contract.AddSignerApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.account.UserTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.ControlTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.CreateOrgApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.BindLegalReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.QueryEnterpriseReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.UpdateOrgApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.intention.LaunchIntentionApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.intention.VerifyIntentionApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.person.QueryPersonReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.realName.AuthEnterpriseApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.realName.AuthUserApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.realName.OrgRealNameApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.enterprise.CreateOrgApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.contract.ContractApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.contract.ApproveInfoVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.enterprise.QueryEnterpriseResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.enterprise.UpdateOrgApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.intention.LaunchIntentionApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.intention.VerifyIntentionApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.realName.AuthEnterpriseApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.realName.AuthUserApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.template.create.WaterMarkBaseVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.sql.ContractSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.UUIDUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.utils.http.PostUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.user.CreatePersonReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.user.JoinOrgReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.user.UpdatePersonReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.SignSignerApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.SignSignerFileApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.ControlValueApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.SealTimestampApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.TimestampStyleApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.TextControlsFontVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.BindApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.BindClientReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.BuildApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.GetSignDataApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.GetSignDataReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.SignByKeyReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.DownloadContractReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.DownloadApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.contract.DownloadResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.contract.AddSignerApiResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.ukey.BindClientResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.ukey.GetSignDataResultResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.view.DocumentHashVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.view.HashVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.cert.CertTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.contract.ContractDownloadTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.AlphaEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.ColorEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.CreateSignetTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.CreateTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.FontTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.OperationModeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.SealForm;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.SealShapeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.SealStatusEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.signet.WidthEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.signet.CreateSealMultipartReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.signet.CreateSealReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.signet.CreateSealResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.ukey.UkeyBindOperationEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.enums.ukey.SignatureTypeEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.BaseResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.user.PersonResp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.sql.ProcessCardBindingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.BaseUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.activation.DataHandler;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.QueryParam;
import java.math.BigDecimal;
import java.security.PrivateKey;
import java.security.Signature;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import cn.hutool.core.codec.Base64;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class ContractServiceImpl implements ContractService {

    public static ConfigUtil configUtil = Singleton.get(ConfigUtil.class);

    private Logger logger = LoggerFactory.getLogger(ContractServiceImpl.class);

    @Override
    public JSONObject createPerson(CreatePersonReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "新增成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 根据 idCardNum、phone、account 任一字段判断是否已存在
            StringBuilder checkSql = ContractSql.queryPersonByConditionSql();
            if (StringUtils.isNotEmpty(req.getIdCardNum())) {
                checkSql.append(" and IDCARDNUM = '" + req.getIdCardNum() + "'");
            }
            if (StringUtils.isNotEmpty(req.getPhone())) {
                checkSql.append(" or PHONE = '" + req.getPhone() + "'");
            }
            if (StringUtils.isNotEmpty(req.getAccount())) {
                checkSql.append(" or ACCOUNT = '" + req.getAccount() + "'");
            }
            String checkSqlStr = checkSql.toString().replace("where 1=1 and", "where 1=1 and (");
            checkSqlStr = checkSqlStr + ")";
            Person existPerson = JDBCUtils.getInstance(conn, Person.class, checkSqlStr);
            if (existPerson != null) {
                throw new RuntimeException("该用户已存在（证件号码、手机号或账号重复）！");
            }

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

//            req.setDisplayName(new ChineseName().toString());
            req.setIdCardType(CertificateTypeEnum.IDENTITY_CARD.getCode());
//            req.setIdCardNum(new IdCardNum().toString());
//            req.setOtherCardName(ParamConstant.OTHER_CARD_NAME);
            req.setType(AccountTypeEnum.PHONE.getIndex());
//            req.setPhone(new Mobile().toString());
//            req.setAccount(RandomUtil.randomString(32));
//            req.setEmail(new Now() + ParamConstant.MAIL_SUFFIX);
//            req.setPasswd(RandomUtil.randomString(16));
            req.setUserLabel(ParamConstant.USER_LABEL);
//            req.setThirdDataId("134456");
            logger.error("用户新增参数：" + JSON.toJSONString(req));
            BaseResp<PersonResp> resp = PostUtil.sendPost(ApiUrl.CREATE_PERSON, JSONUtil.parseObj(req), new PersonResp());
            logger.error("用户新增返回参数：" + JSON.toJSONString(resp));
            if (PostUtil.isOk(resp)) {
                PersonResp data = resp.getData();
                StringBuilder sql = ContractSql.saveUser();
                int updateCount = JDBCUtils.update(conn,sql.toString(), UUID.randomUUID().toString(),new Timestamp(new Date().getTime()),data.getUserId(),req.getDisplayName(),req.getIdCardType(),req.getIdCardNum(),
                        req.getType(),req.getPhone(),req.getAccount(),req.getEsignature(),workShop.getMOMWORKSHOPLD(),"0","0",curSession.getUserName(),new Timestamp(new Date().getTime()));
                if (updateCount == 0) {
                    throw new RuntimeException("新增数据失败！");
                }
            }else{
                throw new RuntimeException(resp.getMessage());
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    @Override
    public JSONObject updatePerson(CreatePersonReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            logger.error("用户修改参数：" + JSON.toJSONString(req));
            BaseResp<PersonResp> resp = PostUtil.sendPost(ApiUrl.CREATE_PERSON, JSONUtil.parseObj(req), new PersonResp());
            logger.error("用户修改返回参数：" + JSON.toJSONString(resp));
            if (PostUtil.isOk(resp)) {
                StringBuilder sql = ContractSql.updateUser();
                int updateCount = JDBCUtils.update(conn,sql.toString(), req.getDisplayName(),req.getIdCardNum(),
                        req.getPhone(),req.getAccount(),req.getEsignature(),req.getUserId());
                if (updateCount == 0) {
                    throw new RuntimeException("修改数据失败！");
                }
            }else{
                throw new RuntimeException(resp.getMessage());
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    @Override
    public JSONObject queryPersonList(QueryPersonReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = ContractSql.queryPersonSql();
            StringBuilder queryCountSql = ContractSql.queryPersonCountSql();

            if (StringUtils.isNotEmpty(req.getDisplayName())) {
                sql.append(" and qz.DISPLAYNAME like '%" + req.getDisplayName() + "%'");
                queryCountSql.append(" and qz.DISPLAYNAME like '%" + req.getDisplayName() + "%'");
            }
            if (StringUtils.isNotEmpty(req.getIdCardNum())) {
                sql.append(" and qz.IDCARDNUM like '%" + req.getIdCardNum() + "%'");
                queryCountSql.append(" and qz.IDCARDNUM like '%" + req.getIdCardNum() + "%'");
            }
            if (StringUtils.isNotEmpty(req.getPhone())) {
                sql.append(" and qz.PHONE like '%" + req.getPhone() + "%'");
                queryCountSql.append(" and qz.PHONE like '%" + req.getPhone() + "%'");
            }
            if (StringUtils.isNotEmpty(req.getAccount())) {
                sql.append(" and qz.ACCOUNT like '%" + req.getAccount() + "%'");
                queryCountSql.append(" and qz.ACCOUNT like '%" + req.getAccount() + "%'");
            }

            sql.append(" ORDER BY qz.MOMCREATEEDIT_CREATEDON DESC ");
            List<Person> personList = JDBCUtils.getForList(conn, Person.class, StringUtils.getPageSqlByOracle(
                    sql.toString(), req.getLimitlength(), req.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

            JS.put("data", personList);
            if (StringUtil.isEmpty(personList) || personList.size() == 0) {
                JS.put("count", new BigDecimal(0));
            } else {
                JS.put("count", count);
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject launchIntention(LaunchIntentionApiReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "发起意愿认证成功!");
        JS.put("status", 200);
        JS.put("data", null);
        try {
//            req.setIntentionPurpose(IntentionPurposeEnum.PERSON_REAL_NAME.getIndex());
//            req.setIntentionWay(IntentionWayEnum.PHONE.getIndex());
//            req.setType(IntentionTypeEnum.USER_ID.getIndex());

            logger.error("发起意愿认证参数：" + JSON.toJSONString(req));
            BaseResp<LaunchIntentionApiResp> resp = PostUtil.sendPost(ApiUrl.INTENTION_LAUNCH, JSONUtil.parseObj(req), new LaunchIntentionApiResp());
            logger.error("发起意愿认证返回参数：" + JSON.toJSONString(resp));

            if (PostUtil.isOk(resp)) {
                LaunchIntentionApiResp data = resp.getData();
                JS.put("data", data);
            } else {
                throw new RuntimeException(resp.getMessage());
            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
        }
        return JS;
    }

    @Override
    public JSONObject verifyIntention(VerifyIntentionApiReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "验证意愿认证成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

//            req.setIntentionPurpose(IntentionPurposeEnum.PERSON_REAL_NAME.getIndex());
//            req.setIntentionWay(IntentionWayEnum.PHONE.getIndex());
            logger.error("验证意愿认证参数：" + JSON.toJSONString(req));
            BaseResp<VerifyIntentionApiResp> resp = PostUtil.sendPost(ApiUrl.INTENTION_VERIFY, JSONUtil.parseObj(req), new VerifyIntentionApiResp());
            logger.error("验证意愿认证返回参数：" + JSON.toJSONString(resp));

            if (PostUtil.isOk(resp)) {
                VerifyIntentionApiResp intentionData = resp.getData();
                JS.put("data", intentionData);

                // 意愿认证成功后，调用个人实名接口
                String userId = req.getUserId();
                if (StringUtils.isNotEmpty(userId)) {
                    StringBuilder personSql = ContractSql.queryPersonByConditionSql();
                    personSql.append(" and USERID = '").append(userId).append("'");
                    Person person = JDBCUtils.getInstance(conn, Person.class, personSql.toString());

                    if (person != null) {
                        AuthUserApiReq realNameReq = new AuthUserApiReq();
                        realNameReq.setUserId(userId);
                        realNameReq.setIntentionId(intentionData.getIntentionId());
                        realNameReq.setDisplayName(person.getDisplayName());
                        realNameReq.setIdCardType(person.getIdCardType());
                        realNameReq.setIdCardNum(person.getIdCardNum());
                        realNameReq.setPhone(person.getPhone());

                        logger.error("个人实名认证参数：" + JSON.toJSONString(realNameReq));
                        BaseResp<AuthUserApiResp> realNameResp = PostUtil.sendPost(ApiUrl.USER_REAL_NAME, JSONUtil.parseObj(realNameReq), new AuthUserApiResp());
                        logger.error("个人实名认证返回参数：" + JSON.toJSONString(realNameResp));

                        if (!PostUtil.isOk(realNameResp)) {
                            throw new RuntimeException("个人实名认证失败：" + realNameResp.getMessage());
                        }

                        // 实名认证成功后，更新认证类型和认证结果
                        StringBuilder updateAuthSql = ContractSql.updateAuthInfo();
                        JDBCUtils.update(conn, updateAuthSql.toString(), "1", "1", userId);
                        logger.error("更新用户认证信息成功，userId: " + userId);
                    } else {
                        throw new RuntimeException("未找到用户信息，userId: " + userId);
                    }
                }

                conn.commit();
            } else {
                throw new RuntimeException(resp.getMessage());
            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject createEnterprise(CreateOrgApiReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "创建企业成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            logger.error("创建企业参数：" + JSON.toJSONString(req));
            BaseResp<CreateOrgApiResp> resp = PostUtil.sendPost(ApiUrl.CREATE_ENTERPRISE, JSONUtil.parseObj(req), new CreateOrgApiResp());
            logger.error("创建企业返回参数：" + JSON.toJSONString(resp));

            if (PostUtil.isOk(resp)) {
                CreateOrgApiResp data = resp.getData();
                JS.put("data", data);
//                StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set UNITCODE=?,REGISTEREDNO=?,LEGALPERSONNAME=?,LEGALIDCARDNUM=?,LEGALPHONE=?,SOCIALCODE=?,ELECTRONICSEAL=?,ENTERPRISEID = ? where ID = ?");
//                return updateSql;
                // 创建企业成功后，根据factoryId更新工厂表
                String factoryId = req.getFactoryId();
                if (StringUtils.isNotEmpty(factoryId)) {
                    StringBuilder updateFactorySql = ContractSql.updateFactoryEnterpriseInfo();
                    JDBCUtils.update(conn, updateFactorySql.toString(),
                            req.getOrgCode(),          // UNITCODE - 组织机构代码
                            req.getOrgCode(),          // REGISTEREDNO - 工商注册号
                            req.getLegalName(),        // LEGALPERSONNAME - 法定代表人姓名
                            req.getLegalIdCard(),      // LEGALIDCARDNUM - 法定代表人身份证号
                            req.getLegalPhone(),       // LEGALPHONE - 法定代表人手机号
                            req.getSocialCode(),       // SOCIALCODE - 统一社会信用代码
                            req.getElectronicSeal(),   // ELECTRONICSEAL - 电子印章
                            data.getEnterpriseId(),    //注册企业enterpriseId
                            factoryId                  // FACTORYID - 工厂ID
                    );
                    logger.error("更新工厂企业信息成功，factoryId: " + factoryId);

                    // 企业创建成功后，更新用户表的企业ID
                    StringBuilder updateUserEnterpriseIdSql = ContractSql.updateUserEnterpriseId();
                    JDBCUtils.update(conn, updateUserEnterpriseIdSql.toString(), data.getEnterpriseId(), req.getUserId());
                    logger.error("更新用户企业ID成功，userId: " + req.getUserId() + ", enterpriseId: " + data.getEnterpriseId());

                    // 将userId更新到工厂表的LEGALUSERID
                    StringBuilder updateSql = ContractSql.updateFactoryLegalUserId();
                    JDBCUtils.update(conn,updateSql.toString(), req.getUserId(), req.getFactoryId());
                    logger.error("更新本地数据库LEGALUSERID成功，legalUserId: " + req.getUserId() + ", enterpriseId: " + req.getFactoryId());
                }

                conn.commit();
            } else {
                throw new RuntimeException(resp.getMessage());
            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject updateEnterprise(UpdateOrgApiReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "更新企业成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            logger.error("更新企业参数：" + JSON.toJSONString(req));
            BaseResp<UpdateOrgApiResp> resp = PostUtil.sendPost(ApiUrl.UPDATE_ENTERPRISE, JSONUtil.parseObj(req), new UpdateOrgApiResp());
            logger.error("更新企业返回参数：" + JSON.toJSONString(resp));

            if (PostUtil.isOk(resp)) {
                UpdateOrgApiResp data = resp.getData();
                JS.put("data", data);

                // 更新企业成功后，根据enterpriseId更新工厂表
                String enterpriseId = req.getEnterpriseId();
                if (StringUtils.isNotEmpty(enterpriseId)) {
                    StringBuilder updateFactorySql = ContractSql.updateFactoryByEnterpriseId();
                    JDBCUtils.update(conn, updateFactorySql.toString(),
                            req.getUnitCode(),           // UNITCODE - 组织机构代码
                            req.getRegisteredNo(),       // REGISTEREDNO - 工商注册号
                            req.getLegalPersonName(),    // LEGALPERSONNAME - 法定代表人姓名
                            req.getLegalIdCardNum(),     // LEGALIDCARDNUM - 法定代表人身份证号
                            req.getLegalPhone(),         // LEGALPHONE - 法定代表人手机号
                            req.getSocialCode(),         // SOCIALCODE - 统一社会信用代码
                            req.getElectronicSeal(),      // ELECTRONICSEAL - 电子印章
                            enterpriseId                 // ENTERPRISEID - 企业ID
                    );
                    logger.error("更新工厂企业信息成功，enterpriseId: " + enterpriseId);
                }

                conn.commit();
            } else {
                throw new RuntimeException(resp.getMessage());
            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject verifyEnterpriseIntention(VerifyIntentionApiReq param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "企业验证意愿认证成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            VerifyIntentionApiReq request = new VerifyIntentionApiReq();
            request.setIntentionPurpose(param.getIntentionPurpose());
            request.setIntentionWay(param.getIntentionWay());
            request.setIntentionId(param.getIntentionId());
            request.setVerifyCode(param.getVerifyCode());
            request.setUserId(param.getUserId());

            logger.error("企业验证意愿认证参数：" + JSON.toJSONString(request));
            BaseResp<VerifyIntentionApiResp> resp = PostUtil.sendPost(ApiUrl.INTENTION_VERIFY, JSONUtil.parseObj(request), new VerifyIntentionApiResp());
            logger.error("企业验证意愿认证返回参数：" + JSON.toJSONString(resp));

            if (PostUtil.isOk(resp)) {
                VerifyIntentionApiResp intentionData = resp.getData();
                JS.put("data", intentionData);

                // 意愿认证成功后，根据enterpriseId查询工厂表获取认证信息
                String enterpriseId = param.getEnterpriseId();
                if (StringUtils.isNotEmpty(enterpriseId)) {
                    // 查询工厂信息
                    StringBuilder factorySql = ContractSql.queryFactoryByEnterpriseId();
                    factorySql.append(" and ENTERPRISEID = '").append(enterpriseId).append("'");
                    Factory factory = JDBCUtils.getInstance(conn, Factory.class, factorySql.toString());

                    if (factory == null) {
                        throw new RuntimeException("未找到企业信息，enterpriseId: " + enterpriseId);
                    }

                    // 调用企业实名接口，使用查询到的数据
                    OrgRealNameApiReq req = new OrgRealNameApiReq();
                    req.setEnterpriseId(enterpriseId);
                    req.setAgentUserId(param.getUserId());
                    req.setIntentionId(param.getIntentionId());
                    req.setAuthType(1); // 1-法定代表人手机号验证
                    req.setInOneType(true);
                    req.setSocialCode(factory.getSocialCode());
                    req.setLegalPersonName(factory.getLegalPersonName());
                    req.setLegalIdCardNum(factory.getLegalIdCardNum());
                    req.setLegalPhone(factory.getLegalPhone());

                    logger.error("企业实名认证参数：" + JSON.toJSONString(req));
                    BaseResp<AuthEnterpriseApiResp> authEnterpriseResp = PostUtil.sendPost(ApiUrl.ENTERPRISE_REAL_NAME, JSONUtil.parseObj(req), new AuthEnterpriseApiResp());
                    logger.error("企业实名认证返回参数：" + JSON.toJSONString(authEnterpriseResp));

                    if (!PostUtil.isOk(authEnterpriseResp)) {
                        throw new RuntimeException("企业实名认证失败：" + authEnterpriseResp.getMessage());
                    }

                    // 企业实名认证成功后，更新认证类型和认证结果（1-法定代表人手机号验证）、意愿编号
                    StringBuilder updateFactoryAuthSql = ContractSql.updateFactoryAuthInfo();
                    JDBCUtils.update(conn, updateFactoryAuthSql.toString(), "4", "1",authEnterpriseResp.getData().getIntentionId(), enterpriseId);
                    logger.error("更新企业认证信息成功，enterpriseId: " + enterpriseId);
                }

                conn.commit();
            } else {
                throw new RuntimeException(resp.getMessage());
            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryEnterpriseList(QueryEnterpriseReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询企业列表成功!");
        JS.put("status", 200);
        JS.put("data", new ArrayList<>());
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = ContractSql.queryEnterpriseListSql();
            StringBuilder queryCountSql = ContractSql.queryEnterpriseCountSql();

            // 动态拼接查询条件
            if (StringUtils.isNotEmpty(req.getEnterpriseId())) {
                sql.append(" and ENTERPRISEID = '").append(req.getEnterpriseId()).append("'");
                queryCountSql.append(" and ENTERPRISEID = '").append(req.getEnterpriseId()).append("'");
            }
            if (StringUtils.isNotEmpty(req.getSocialCode())) {
                sql.append(" and SOCIALCODE = '").append(req.getSocialCode()).append("'");
                queryCountSql.append(" and SOCIALCODE = '").append(req.getSocialCode()).append("'");
            }
            if (StringUtils.isNotEmpty(req.getAuthResult())) {
                sql.append(" and AUTH_RESULT = '").append(req.getAuthResult()).append("'");
                queryCountSql.append(" and AUTH_RESULT = '").append(req.getAuthResult()).append("'");
            }

            sql.append(" ORDER BY ID DESC ");
            List<Factory> factoryList = JDBCUtils.getForList(conn, Factory.class, StringUtils.getPageSqlByOracle(
                    sql.toString(), req.getLimitlength(), req.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

            List<QueryEnterpriseResp> respList = new ArrayList<>();
            if (factoryList != null && !factoryList.isEmpty()) {
                for (Factory factory : factoryList) {
                    QueryEnterpriseResp resp = new QueryEnterpriseResp();
                    resp.setId(factory.getId());
                    resp.setFactoryId(factory.getFactoryId());
                    resp.setMomFactoryCode(factory.getMomFactoryCode());
                    resp.setMomFactoryNameChs(factory.getMomFactoryNameChs());
                    resp.setAuthResult(factory.getAuthResult());
                    resp.setSocialCode(factory.getSocialCode());
                    resp.setElectronicSeal(factory.getElectronicSeal());
                    respList.add(resp);
                }
            }

            JS.put("data", respList);
            if (factoryList == null || factoryList.isEmpty()) {
                JS.put("count", new BigDecimal(0));
            } else {
                JS.put("count", count);
            }
            logger.error("查询企业列表成功，数量：" + respList.size());

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject inviteUserToEnterprise(JoinOrgReq joinOrgReq) {
        JSONObject JS = new JSONObject();
        JS.put("info", "邀请用户加入企业成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 参数校验
            if (StringUtils.isEmpty(joinOrgReq.getUserId()) || StringUtils.isEmpty(joinOrgReq.getInviteUserId()) || StringUtils.isEmpty(joinOrgReq.getEnterpriseId())) {
                throw new RuntimeException("邀请人用户ID、受邀人用户ID和企业ID不能为空");
            }

            logger.error("邀请用户加入企业参数：" + JSON.toJSONString(joinOrgReq));

            // 调用e签宝接口邀请用户加入企业（无 data 体，不能用泛型 sendPost 的第三个参数推断 Void）
            logger.error("e签宝邀请用户加入企业参数：" + JSON.toJSONString(joinOrgReq));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.JOIN_ENTERPRISE, JSONUtil.parseObj(joinOrgReq));
            BaseResp<Void> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<Void>>() {}, false);
            logger.error("e签宝邀请用户加入企业返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("邀请用户加入企业失败：" + resp.getMessage());
            }

            // 接口调用成功后，更新用户表的企业信息
            StringBuilder updateUserEnterpriseSql = ContractSql.updateUserEnterpriseInfo();
            JDBCUtils.update(conn, updateUserEnterpriseSql.toString(),
                    joinOrgReq.getUserId(),       // INVITEUSERID - 邀请人用户ID
                    joinOrgReq.getEnterpriseId(), // ENTERPRISEID - 企业ID
                    joinOrgReq.getInviteUserId()  // WHERE USERID = 受邀人用户ID
            );
            logger.error("更新用户企业信息成功，inviteUserId: " + joinOrgReq.getInviteUserId());

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject createByFile(MultipartBody multipartBody) {
        JSONObject JS = new JSONObject();
        JS.put("info", "创建合同成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (multipartBody == null) {
                throw new RuntimeException("请求参数不能为空");
            }

            List<Attachment> attachments = multipartBody.getAllAttachments();
            if (attachments == null || attachments.isEmpty()) {
                throw new RuntimeException("请求参数不能为空");
            }

            CreateByFileReq req = null;
            String base64 = null;
            String fileName = null;

            for (Attachment attachment : attachments) {
                String contentType = attachment.getContentType() != null ? attachment.getContentType().toString() : "";
                String partName = attachment.getContentDisposition().getParameter("name");

                if ("req".equals(partName) && (contentType.contains("application/json") || contentType.contains("text/plain"))) {
                    // JSON参数
                    InputStream inputStream = attachment.getDataHandler().getInputStream();
                    String jsonStr = cn.hutool.core.io.IoUtil.read(inputStream, "UTF-8");
                    req = JSON.parseObject(jsonStr, CreateByFileReq.class);
                } else if ("approveId".equals(partName)) {
                    // approveId 参数
                    InputStream inputStream = attachment.getDataHandler().getInputStream();
                    String approveIdStr = cn.hutool.core.io.IoUtil.read(inputStream, "UTF-8");
                    if (req == null) {
                        req = new CreateByFileReq();
                    }
                    req.setApproveId(approveIdStr);
                } else if ("signCount".equals(partName)) {
                    // signCount 参数
                    InputStream inputStream = attachment.getDataHandler().getInputStream();
                    String signCountStr = cn.hutool.core.io.IoUtil.read(inputStream, "UTF-8");
                    if (req == null) {
                        req = new CreateByFileReq();
                    }
                    if (StringUtils.isNotEmpty(signCountStr)) {
                        req.setSignCount(Integer.parseInt(signCountStr));
                    }
                } else if ("file".equals(partName) || contentType.contains("application/pdf") || contentType.contains("pdf")) {
                    // PDF文件
                    DataHandler dataHandler = attachment.getDataHandler();
                    InputStream inputStream = dataHandler.getInputStream();
                    fileName = dataHandler.getDataSource().getName();
                    // 处理中文文件名乱码：尝试URL解码，如果失败则尝试UTF-8直接解码
                    if (fileName != null) {
                        try {
                            // 先尝试URL解码
                            fileName = java.net.URLDecoder.decode(fileName, "UTF-8");
                        } catch (Exception e1) {
                            // URL解码失败，尝试直接使用UTF-8
                            try {
                                fileName = new String(fileName.getBytes("ISO-8859-1"), "UTF-8");
                            } catch (Exception e2) {
                                // 如果还是失败，保持原值
                            }
                        }
                    }
                    byte[] bytes = cn.hutool.core.io.IoUtil.readBytes(inputStream);
                    base64 = cn.hutool.core.codec.Base64.encode(bytes);
                }
            }

            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
            if (StringUtils.isEmpty(req.getApproveId())) {
                throw new RuntimeException("结算审批主表ID不能为空");
            }
            if (StringUtils.isEmpty(base64)) {
                throw new RuntimeException("合同文件不能为空");
            }
            String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
            if (!"pdf".equalsIgnoreCase(fileType)) {
                throw new RuntimeException("仅支持pdf文件格式");
            }

            // 检查是否已创建合同且添加签署人
            StringBuilder queryApproveSql = ContractSql.queryApproveInfoById();
            ApproveInfoVO existingApproveInfo = JDBCUtils.getInstance(conn, ApproveInfoVO.class, queryApproveSql.toString(), req.getApproveId());
            if (existingApproveInfo != null && StringUtils.isNotEmpty(existingApproveInfo.getSigners())) {
                throw new RuntimeException("该审批已创建合同并添加签署人，不允许再次创建");
            }

            CreateByFileApiReq apiReq = new CreateByFileApiReq();
//            apiReq.setCode(new cn.hutool.core.date.DateUtil().now().toString("yyyyMMddHHmmss"));
            apiReq.setName(fileName);
            if(StringUtil.isEmpty(req.getSignCount())){
                apiReq.setSignCount(1);
            }else{
                apiReq.setSignCount(req.getSignCount());
            }
//            apiReq.setSignValidDays(180);
//            apiReq.setSignSortable(false);
//            apiReq.setSend(true);
            apiReq.setCreator(configUtil.getSuperManagerId());
            apiReq.setEnterpriseId(configUtil.getCompanyUuid());
//            apiReq.setBizCode(ParamConstant.CONTRACT_SYS_TYPE);
//            apiReq.setLastFileType(LastFileTypeEnum.PDF.getIndex());
//            apiReq.setSyncUrl(ParamConstant.CONTRACT_SYNC_URL);
//            apiReq.setAsyncUrl(ParamConstant.CONTRACT_ASYNC_URL);
//            apiReq.setCheckSysBizType(true);
//            apiReq.setDocName(fileName);
//            apiReq.setBase64(base64);

            FileApiVO fileApiVO = new FileApiVO();
            fileApiVO.setDocName(fileName);
            fileApiVO.setBase64(base64);
//            fileApiVO.setFilePath("");
//            fileApiVO.setPathType(FilePathTypeEnum.FTP.getIndex());
//            fileApiVO.setWaterMarkOff(true);
//            fileApiVO.setWaterMarkParams(null);

            List<FileApiVO> files = new ArrayList<>();
            files.add(fileApiVO);
            apiReq.setFiles(files);

            logger.error("创建合同参数：" + JSON.toJSONString(apiReq));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.CONTRACT_CREATE_BY_FILE, JSONUtil.parseObj(apiReq));
            BaseResp<ContractApiVO> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<ContractApiVO>>() {}, false);
            logger.error("创建合同返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("创建合同失败：" + resp.getMessage());
            }

            ContractApiVO data = resp.getData();
            JS.put("data", data);
            logger.error("创建合同成功，contractId: " + data.getContractId());

            // 更新 DGMOMPTDGMOMGLLXJSSPB 表的 CONTRACTID 和 CREATERESPONSE 字段
            String contractIdStr = data.getContractId() != null ? String.valueOf(data.getContractId()) : null;
            String createResponse = JSON.toJSONString(data);
            logger.error("createResponse长度: " + (createResponse != null ? createResponse.length() : "null"));
            StringBuilder updateSql = ContractSql.updateContractInfoByApproveId();
            logger.error("开始更新数据库...");
            JDBCUtils.update(conn, updateSql.toString(), contractIdStr, createResponse, req.getApproveId());
            logger.error("更新结算审批表成功，approveId: " + req.getApproveId() + ", contractId: " + contractIdStr);

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject addSigner(AddSignerReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "添加签署人成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
            if (StringUtils.isEmpty(req.getApproveId())) {
                throw new RuntimeException("结算审批主表ID不能为空");
            }
            if (req.getSigners() == null || req.getSigners().isEmpty()) {
                throw new RuntimeException("签署人信息不能为空");
            }

            // 根据 approveId 查询对应的 contractId
            StringBuilder querySql = ContractSql.queryApproveInfoById();
            ApproveInfoVO approveInfo = JDBCUtils.getInstance(conn, ApproveInfoVO.class, querySql.toString(), req.getApproveId());
            if (approveInfo == null) {
                throw new RuntimeException("未找到结算审批记录");
            }
            String contractId = approveInfo.getContractId();
            if (StringUtils.isEmpty(contractId)) {
                throw new RuntimeException("未找到结算审批记录对应的合同ID");
            }

            // 从 createResponse 中解析和 docId
            Long docId = null;
            if (approveInfo.getCreateResponse() != null && !approveInfo.getCreateResponse().isEmpty()) {
                try {
                    JSONObject createResponseJson = JSON.parseObject(approveInfo.getCreateResponse());
                    if (createResponseJson != null) {
                        docId = createResponseJson.getLong("docId");
                    }
                } catch (Exception e) {
                    logger.error("解析 createResponse 失败", e);
                }
            }
            if (docId == null || docId == 0) {
                throw new RuntimeException("未找到合同文档ID");
            }

            // 构建添加签署人请求
            AddSignerByFileApiReq apiReq = new AddSignerByFileApiReq();
            apiReq.setContractId(Long.valueOf(contractId));

            // 构建签署人列表
            List<AddSignerApiVO> signers = new ArrayList<>();
            for (AddSignerReq.SignerControl signerControl : req.getSigners()) {
                AddSignerApiVO signer = new AddSignerApiVO();
                signer.setSignerType(signerControl.getSignerType() != null ? signerControl.getSignerType() : UserTypeEnum.ENTERPRISE.getIndex());
                if(1==signerControl.getSequence()){
                    signer.setUserId(configUtil.getSuperManagerId());
                    signer.setEnterpriseId(configUtil.getCompanyUuid());
                }
                //后续改成从结算单换取
                if(2==signerControl.getSequence()){
                    // 根据approveId查询DGMOMPTDGMOMGLLXJSSPMXB表的FACTORYID
                    StringBuilder queryDetailSql = ContractSql.queryApproveDetailByParentId();
                    ApproveDetailVO approveDetail = JDBCUtils.getInstance(conn, ApproveDetailVO.class, queryDetailSql.toString(), req.getApproveId());
                    if (approveDetail == null || StringUtils.isEmpty(approveDetail.getFactoryId())) {
                        throw new RuntimeException("未找到审批明细记录对应的工厂ID，approveId: " + req.getApproveId());
                    }
                    String factoryId = approveDetail.getFactoryId();
                    logger.error("根据approveId查询到factoryId: " + factoryId);

                    // 根据FACTORYID查询DGMOMPTGCJMSYMGCGL表的ENTERPRISEID和LEGALUSERID
                    StringBuilder queryFactorySql = new StringBuilder("select ENTERPRISEID, LEGALUSERID from DGMOMPTGCJMSYMGCGL where ID = ?");
                    FactoryVO factoryInfo = JDBCUtils.getInstance(conn, FactoryVO.class, queryFactorySql.toString(), factoryId);
                    if (factoryInfo == null) {
                        throw new RuntimeException("未找到工厂记录，factoryId: " + factoryId);
                    }
                    if (StringUtils.isEmpty(factoryInfo.getEnterpriseId()) || StringUtils.isEmpty(factoryInfo.getLegalUserId())) {
                        throw new RuntimeException("工厂还未进行注册，factoryId: " + factoryId);
                    }
                    signer.setUserId(factoryInfo.getLegalUserId());
                    signer.setEnterpriseId(factoryInfo.getEnterpriseId());
                    logger.error("根据factoryId查询到userId: " + factoryInfo.getLegalUserId() + ", enterpriseId: " + factoryInfo.getEnterpriseId());
                }
                signer.setSequence(signerControl.getSequence());
                signer.setSendMsg(false);
                signer.setSetting(true);
                signer.setControlsType(ControlTypeEnum.getCodeSet());
                // 坐标轴控件
                List<XYControlApiVO> xySignControls = new ArrayList<>();
                if (signerControl.getXyControls() != null) {
                    for (XYControlApiVO xy : signerControl.getXyControls()) {
//                        xy.setId(signerControl.getSequence());
                        xySignControls.add(xy);
                    }
                }
                //骑缝章控件
                List<CrossControlApiVO> crossSignControls = new ArrayList<>();
                if (signerControl.getCrossControls() != null) {
                    for (CrossControlApiVO cross : signerControl.getCrossControls()) {
//                        cross.setId(signerControl.getSequence());
                        crossSignControls.add(cross);
                    }
                }

                List<KeywordControlApiVO> keywordSignControls = new ArrayList<KeywordControlApiVO>();
                if (signerControl.getKeywordControls() != null) {
                    for (KeywordControlApiVO keyword : signerControl.getKeywordControls()) {
//                        cross.setId(signerControl.getSequence());
                        keywordSignControls.add(keyword);
                    }
                }
                // //关键字控件
                // List<KeywordControlApiVO> keywordSignControls = new ArrayList<KeywordControlApiVO>() {{
                // //            add(new KeywordControlApiVO(5, ControlTypeEnum.SIGNET.getCode(), "1", "乙方", null, null));
                //             }};

                // 签署文件信息
                List<SignFileApiVO> signFiles = new ArrayList<>();
                signFiles.add(new SignFileApiVO(docId, xySignControls, keywordSignControls, crossSignControls));
                signer.setSignFiles(signFiles);

                signers.add(signer);
            }
            apiReq.setSigners(signers);

            logger.error("添加签署人参数：" + JSON.toJSONString(apiReq));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.CONTRACT_ADD_SIGNER_BY_FILE, JSONUtil.parseObj(apiReq));
            BaseResp<AddSignerApiResp> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<AddSignerApiResp>>() {}, false);
            logger.error("添加签署人返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("添加签署人失败：" + resp.getMessage());
            }

            AddSignerApiResp data = resp.getData();
            JS.put("data", data);
            logger.error("添加签署人成功，signerId: " + data.getSigners().get(0).getSignerId());

            // 更新 DGMOMPTDGMOMGLLXJSSPB 表的 SIGNERS 字段
            String signersJson = JSON.toJSONString(data);
            StringBuilder updateSignersSql = ContractSql.updateSignersByApproveId();
            JDBCUtils.update(conn, updateSignersSql.toString(), JSON.toJSONString(apiReq),signersJson, req.getApproveId());
            logger.error("更新签署人信息成功，approveId: " + req.getApproveId());

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject bindLegal(BindLegalReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "绑定法定代表人成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
            if (StringUtils.isEmpty(req.getLegalUserId())) {
                throw new RuntimeException("法定代表人用户ID不能为空");
            }
            if (StringUtils.isEmpty(req.getEnterpriseId())) {
                throw new RuntimeException("企业ID不能为空");
            }
            conn = JDBCUtils.getConnection();
            logger.error("绑定法定代表人参数：" + JSON.toJSONString(req));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.BIND_LEGAL, JSONUtil.parseObj(req));
            BaseResp<Void> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<Void>>() {}, false);
            logger.error("绑定法定代表人返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("绑定法定代表人失败：" + resp.getMessage());
            }

            logger.error("绑定法定代表人成功，enterpriseId: " + req.getEnterpriseId());

            // 绑定成功后，更新本地数据库的LEGALUSERID
            StringBuilder updateSql = ContractSql.updateFactoryLegalUserId();
            JDBCUtils.update(conn,updateSql.toString(), req.getLegalUserId(), req.getEnterpriseId());
            logger.error("更新本地数据库LEGALUSERID成功，legalUserId: " + req.getLegalUserId() + ", enterpriseId: " + req.getEnterpriseId());

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject changeLegal(BindLegalReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "变更法定代表人成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
            if (StringUtils.isEmpty(req.getLegalUserId())) {
                throw new RuntimeException("法定代表人用户ID不能为空");
            }
            if (StringUtils.isEmpty(req.getEnterpriseId())) {
                throw new RuntimeException("企业ID不能为空");
            }
            conn = JDBCUtils.getConnection();
            logger.error("变更法定代表人参数：" + JSON.toJSONString(req));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.CHANGE_LEGAL, JSONUtil.parseObj(req));
            BaseResp<Void> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<Void>>() {}, false);
            logger.error("变更法定代表人返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("变更法定代表人失败：" + resp.getMessage());
            }

            logger.error("变更法定代表人成功，enterpriseId: " + req.getEnterpriseId());

            // 变更成功后，更新本地数据库的LEGALUSERID
            StringBuilder updateSql = ContractSql.updateFactoryLegalUserId();
            JDBCUtils.update(conn,updateSql.toString(), req.getLegalUserId(), req.getEnterpriseId());
            logger.error("更新本地数据库LEGALUSERID成功，legalUserId: " + req.getLegalUserId() + ", enterpriseId: " + req.getEnterpriseId());

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject bindClient(BindClientReq req,HttpServletRequest request) {
        JSONObject JS = new JSONObject();
        JS.put("info", "绑定客户端成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }

            String userId = req.getUserId();
            String enterpriseId = req.getEnterpriseId();

            // 如果传入了factoryCode，则根据factoryCode查询工厂表的ENTERPRISEID和LEGALUSERID
            String factoryCode = req.getFactoryCode();
            if(StringUtils.isEmpty(factoryCode)){
                request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
                factoryCode = request.getHeader("factoryCode");
                if (StringUtil.isEmpty(factoryCode)) {
                    logger.error("参数 factoryCode 为空！");
                    throw new RuntimeException("参数 factoryCode 为空！");
                }
            }
            if (StringUtils.isNotEmpty(factoryCode)) {
                StringBuilder queryFactorySql = new StringBuilder("select ENTERPRISEID, LEGALUSERID from DGMOMPTGCJMSYMGCGL where MOMFACTORYCODE = ? and MOMDATASTATE = '0' ");
                FactoryVO factoryInfo = JDBCUtils.getInstance(conn, FactoryVO.class, queryFactorySql.toString(), factoryCode);
                if (factoryInfo == null) {
                    throw new RuntimeException("未找到工厂编码对应的记录，factoryCode: " + req.getFactoryCode());
                }
                if(StringUtils.isEmpty(factoryInfo.getEnterpriseId()) || StringUtils.isEmpty(factoryInfo.getLegalUserId())){
                    throw new RuntimeException("编码为" + req.getFactoryCode() + "的工厂还未进行注册!");
                }
                if (StringUtils.isNotEmpty(factoryInfo.getEnterpriseId())) {
                    enterpriseId = factoryInfo.getEnterpriseId();
                    logger.error("根据factoryCode查询到enterpriseId: " + enterpriseId);
                }
                if (StringUtils.isNotEmpty(factoryInfo.getLegalUserId())) {
                    userId = factoryInfo.getLegalUserId();
                    logger.error("根据factoryCode查询到userId(LEGALUSERID): " + userId);
                }
            }

            if (StringUtils.isEmpty(userId)) {
                throw new RuntimeException("用户ID不能为空");
            }
            if (StringUtils.isEmpty(enterpriseId)) {
                throw new RuntimeException("企业ID不能为空");
            }
            if (StringUtils.isEmpty(req.getPublicKey())) {
                throw new RuntimeException("公钥不能为空");
            }

            // 如果certType=2且operation=1，先查询CERTID是否已存在
            Integer certType = req.getCertType() != null ? req.getCertType() : CertTypeEnum.ENTERPRISE.getIndex();
            Integer operation = req.getOperation() != null ? req.getOperation() : UkeyBindOperationEnum.BIND.getIndex();
            if (certType == 2 && operation == 1) {
                StringBuilder queryCertIdSql = new StringBuilder("select CERTID from DGMOMPTGCJMSYMGCGL where ENTERPRISEID = ?");
                BigDecimal existingCertId = JDBCUtils.getValue(conn, queryCertIdSql.toString(), enterpriseId);
                if (StringUtil.isNotEmpty(existingCertId) || BigDecimal.ZERO.compareTo(existingCertId) == 0) {
                    logger.error("企业" + enterpriseId + "的CERTID已存在，跳过绑定客户端操作，certId: " + existingCertId);
                    JS.put("info", "该企业已绑定证书，无需重复绑定");
                    JS.put("status", 200);
                    conn.commit();
                    return JS;
                }
                logger.error("企业" + enterpriseId + "的CERTID为空，继续执行绑定操作");
            }

            BindApiReq bindReq = new BindApiReq();
            bindReq.setUserId(userId);
            bindReq.setEnterpriseId(enterpriseId);
            bindReq.setCertType(req.getCertType() != null ? req.getCertType() : CertTypeEnum.ENTERPRISE.getIndex());
            bindReq.setOperation(UkeyBindOperationEnum.BIND.getIndex());
            bindReq.setPublicKey(req.getPublicKey());

            logger.error("绑定客户端参数：" + JSON.toJSONString(bindReq));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.BIND, JSONUtil.parseObj(bindReq));
            BaseResp<BindClientResp> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<BindClientResp>>() {}, false);
            logger.error("绑定客户端返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                if("绑定客户端失败：用户已经绑定过此UKEY".equals(resp.getMessage())){
                    JS.put("info", resp.getMessage());
                    JS.put("status", 200);
                    return JS;
                }else{
                    throw new RuntimeException("绑定客户端失败：" + resp.getMessage());
                }
            }

            BindClientResp data = resp.getData();
            if (data != null && StringUtils.isNotEmpty(data.getId())) {
                String certId = data.getId();

                // 更新工厂证书ID
                StringBuilder updateCertIdSql = ContractSql.updateFactoryCertId();
                JDBCUtils.update(conn, updateCertIdSql.toString(), certId, enterpriseId);
                logger.error("更新工厂证书ID成功，enterpriseId: " + enterpriseId + ", certId: " + certId);

                logger.error("绑定客户端成功，userId: " + userId + ", enterpriseId: " + enterpriseId);
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getSignData(GetSignDataReq req, HttpServletRequest request) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取待签名原文成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
            if (StringUtils.isEmpty(req.getApproveId())) {
                throw new RuntimeException("结算审批主表ID不能为空");
            }
            if (StringUtils.isEmpty(req.getPublicKey())) {
                throw new RuntimeException("公钥不能为空");
            }

            // 根据 approveId 查询 contractId、signersParam、signers
            StringBuilder querySql = ContractSql.queryApproveInfoById();
            ApproveInfoVO approveInfo = JDBCUtils.getInstance(conn, ApproveInfoVO.class, querySql.toString(), req.getApproveId());
            if (approveInfo == null) {
                throw new RuntimeException("未找到结算审批记录");
            }
            String contractIdStr = approveInfo.getContractId();
            if (StringUtils.isEmpty(contractIdStr)) {
                throw new RuntimeException("未找到结算审批记录对应的合同ID");
            }

            // 解析 createResponse 获取 docId（使用String避免大数字精度丢失）
            String docIdStr = null;
            if (approveInfo.getCreateResponse() != null && !approveInfo.getCreateResponse().isEmpty()) {
                try {
                    JSONObject createResponseJson = JSON.parseObject(approveInfo.getCreateResponse());
                    if (createResponseJson != null) {
                        docIdStr = createResponseJson.getString("docId");
                    }
                } catch (Exception e) {
                    logger.error("解析 createResponse 失败", e);
                }
            }
            if (StringUtils.isEmpty(docIdStr)) {
                throw new RuntimeException("未找到合同文档ID");
            }
            Long docId = Long.parseLong(docIdStr);

            // 如果传入了factoryCode，则根据factoryCode查询工厂表获取ENTERPRISEID、LEGALUSERID、MOMBY1
            String enterpriseId = null;
            String userId = null;
            String sealId = null;
            String factoryCode = req.getFactoryCode();
            if(StringUtils.isEmpty(factoryCode)){
                request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
                factoryCode = request.getHeader("factoryCode");
                if (StringUtil.isEmpty(factoryCode)) {
                    logger.error("参数 factoryCode 为空！");
                    throw new RuntimeException("参数 factoryCode 为空！");
                }
            }
            if (StringUtils.isNotEmpty(factoryCode)) {
                StringBuilder queryFactorySql = new StringBuilder("select ENTERPRISEID, LEGALUSERID, MOMBY1 from DGMOMPTGCJMSYMGCGL where MOMFACTORYCODE = ?");
                FactoryVO factoryInfo = JDBCUtils.getInstance(conn, FactoryVO.class, queryFactorySql.toString(), factoryCode);
                if (factoryInfo == null) {
                    throw new RuntimeException("未找到工厂编码对应的记录，factoryCode: " + factoryCode);
                }
                enterpriseId = factoryInfo.getEnterpriseId();
                userId = factoryInfo.getLegalUserId();
                sealId = factoryInfo.getMomby1();
                logger.error("根据factoryCode查询到enterpriseId: " + enterpriseId + ", userId: " + userId + ", sealId: " + sealId);
            }

            // 从SIGNERSPARAM中匹配enterpriseId和userId，获取控件ID和印章ID
            Long sealIdLong = null;
            Long signerIdFromDb = null; // 从SIGNERS中获取的signerId
            List<SignSignerFileApiVO> signFilesList = new ArrayList<>();
            if (StringUtils.isNotEmpty(enterpriseId) && StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(approveInfo.getSignersParam())) {
                try {
                    JSONObject signersParamJson = JSON.parseObject(approveInfo.getSignersParam());
                    if (signersParamJson != null && signersParamJson.containsKey("signers")) {
                        JSONArray signersArray = signersParamJson.getJSONArray("signers");
                        if (signersArray != null && !signersArray.isEmpty()) {
                            for (int i = 0; i < signersArray.size(); i++) {
                                JSONObject signerJson = signersArray.getJSONObject(i);
                                String signerEnterpriseId = signerJson.getString("enterpriseId");
                                String signerUserId = signerJson.getString("userId");
                                // 匹配enterpriseId和userId
                                if (enterpriseId.equals(signerEnterpriseId) && userId.equals(signerUserId)) {
                                    logger.error("匹配到签署人，enterpriseId: " + enterpriseId + ", userId: " + userId);
                                    // 获取signFiles
                                    if (signerJson.containsKey("signFiles")) {
                                        JSONArray signFilesArray = signerJson.getJSONArray("signFiles");
                                        if (signFilesArray != null && !signFilesArray.isEmpty()) {
                                            // 遍历所有signFiles
                                            for (int j = 0; j < signFilesArray.size(); j++) {
                                                JSONObject signFileJson = signFilesArray.getJSONObject(j);
                                                SignSignerFileApiVO signFileVO = new SignSignerFileApiVO();
                                                
                                                // 获取docId（使用String避免大数字精度丢失）
                                                String signFileDocIdStr = signFileJson.getString("docId");
                                                if (StringUtils.isNotEmpty(signFileDocIdStr) && !signFileDocIdStr.equals(docIdStr)) {
                                                    docIdStr = signFileDocIdStr;
                                                    docId = Long.parseLong(docIdStr);
                                                    logger.error("更新docId: " + docId);
                                                }
                                                signFileVO.setDocId(Long.parseLong(signFileDocIdStr));
                                                
                                                // 遍历xySignControls，为每个控件创建controlValue
                                                List<ControlValueApiVO> controlValues = new ArrayList<>();
                                                if (signFileJson.containsKey("xySignControls")) {
                                                    JSONArray xySignControlsArray = signFileJson.getJSONArray("xySignControls");
                                                    if (xySignControlsArray != null && !xySignControlsArray.isEmpty()) {
                                                        for (int k = 0; k < xySignControlsArray.size(); k++) {
                                                            JSONObject controlJson = xySignControlsArray.getJSONObject(k);
                                                            ControlValueApiVO controlValue = new ControlValueApiVO();
                                                            
                                                            // 获取控件ID
                                                            Long controlsId = controlJson.getLong("id");
                                                            if (req.getControlsId() != null) {
                                                                controlsId = req.getControlsId();
                                                            }
                                                            if (controlsId != null) {
                                                                controlValue.setControlsId(controlsId);
                                                                logger.error("获取到控件ID: " + controlsId);
                                                            }
                                                            
                                                            // 印章ID
                                                            if (StringUtils.isNotEmpty(sealId)) {
                                                                try {
                                                                    sealIdLong = Long.parseLong(sealId);
                                                                    controlValue.setSealId(sealIdLong);
                                                                } catch (NumberFormatException e) {
                                                                    logger.error("印章ID格式转换失败: " + sealId, e);
                                                                }
                                                            }
                                                            controlValues.add(controlValue);
                                                        }
                                                    }
                                                }
                                                
                                                // 处理crossSignControls
                                                if (signFileJson.containsKey("crossSignControls")) {
                                                    JSONArray crossSignControlsArray = signFileJson.getJSONArray("crossSignControls");
                                                    if (crossSignControlsArray != null && !crossSignControlsArray.isEmpty()) {
                                                        for (int k = 0; k < crossSignControlsArray.size(); k++) {
                                                            JSONObject controlJson = crossSignControlsArray.getJSONObject(k);
                                                            ControlValueApiVO controlValue = new ControlValueApiVO();
                                                            
                                                            // 获取控件ID
                                                            Long controlsId = controlJson.getLong("id");
                                                            if (req.getControlsId() != null) {
                                                                controlsId = req.getControlsId();
                                                            }
                                                            if (controlsId != null) {
                                                                controlValue.setControlsId(controlsId);
                                                                logger.error("从crossSignControls获取到控件ID: " + controlsId);
                                                            }
                                                            
                                                            // 印章ID
                                                            if (StringUtils.isNotEmpty(sealId)) {
                                                                try {
                                                                    sealIdLong = Long.parseLong(sealId);
                                                                    controlValue.setSealId(sealIdLong);
                                                                } catch (NumberFormatException e) {
                                                                    logger.error("印章ID格式转换失败: " + sealId, e);
                                                                }
                                                            }
                                                            controlValues.add(controlValue);
                                                        }
                                                    }
                                                }

                                                // 处理keywordSignControls
                                                if (signFileJson.containsKey("keywordSignControls")) {
                                                    JSONArray keywordSignControlsArray = signFileJson.getJSONArray("keywordSignControls");
                                                    if (keywordSignControlsArray != null && !keywordSignControlsArray.isEmpty()) {
                                                        for (int k = 0; k < keywordSignControlsArray.size(); k++) {
                                                            JSONObject controlJson = keywordSignControlsArray.getJSONObject(k);
                                                            ControlValueApiVO controlValue = new ControlValueApiVO();

                                                            // 获取控件ID
                                                            Long controlsId = controlJson.getLong("id");
                                                            if (req.getControlsId() != null) {
                                                                controlsId = req.getControlsId();
                                                            }
                                                            if (controlsId != null) {
                                                                controlValue.setControlsId(controlsId);
                                                                logger.error("从keywordSignControls获取到控件ID: " + controlsId);
                                                            }

                                                            // 印章ID
                                                            if (StringUtils.isNotEmpty(sealId)) {
                                                                try {
                                                                    sealIdLong = Long.parseLong(sealId);
                                                                    controlValue.setSealId(sealIdLong);
                                                                } catch (NumberFormatException e) {
                                                                    logger.error("印章ID格式转换失败: " + sealId, e);
                                                                }
                                                            }
                                                            controlValues.add(controlValue);
                                                        }
                                                    }
                                                }
                                                
                                                signFileVO.setControlValues(controlValues);
                                                signFilesList.add(signFileVO);
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    logger.error("解析 signersParam 失败", e);
                }
            }

            // 从SIGNERS字段中匹配enterpriseId和userId，获取signerId
            if (StringUtils.isNotEmpty(enterpriseId) && StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(approveInfo.getSigners())) {
                try {
                    JSONObject signersJson = JSON.parseObject(approveInfo.getSigners());
                    if (signersJson != null && signersJson.containsKey("signers")) {
                        JSONArray signersArray = signersJson.getJSONArray("signers");
                        if (signersArray != null && !signersArray.isEmpty()) {
                            for (int i = 0; i < signersArray.size(); i++) {
                                JSONObject signerItemJson = signersArray.getJSONObject(i);
                                String signerEnterpriseId = signerItemJson.getString("enterpriseId");
                                String signerUserId = signerItemJson.getString("userId");
                                // 匹配enterpriseId和userId
                                if (enterpriseId.equals(signerEnterpriseId) && userId.equals(signerUserId)) {
                                    String signerIdStr = signerItemJson.getString("signerId");
                                    if (StringUtils.isNotEmpty(signerIdStr)) {
                                        signerIdFromDb = Long.parseLong(signerIdStr);
                                    }
                                    logger.error("从SIGNERS匹配到signerId: " + signerIdFromDb);
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    logger.error("解析 signers 失败", e);
                }
            }

            // 构建获取待签名原文请求
            GetSignDataApiReq signDataReq = new GetSignDataApiReq();
            signDataReq.setContractId(Long.parseLong(contractIdStr));

            SignSignerApiVO signer = new SignSignerApiVO();
            // 优先使用前端传入的signerId，否则使用从SIGNERS匹配到的值
            if (StringUtils.isNotEmpty(req.getSignerId())) {
                signer.setSignerId(Long.parseLong(req.getSignerId()));
            } else if (signerIdFromDb != null) {
                signer.setSignerId(signerIdFromDb);
            }

            // 如果没有从数据库获取到signFiles，使用默认值
            if (signFilesList.isEmpty()) {
                SignSignerFileApiVO signFile = new SignSignerFileApiVO();
                signFile.setDocId(docId);
                List<ControlValueApiVO> controlValues = new ArrayList<>();
                ControlValueApiVO controlValue = new ControlValueApiVO();
                if (req.getControlsId() != null) {
                    controlValue.setControlsId(req.getControlsId());
                }
                if (sealIdLong != null) {
                    controlValue.setSealId(sealIdLong);
                }
                controlValues.add(controlValue);
                signFile.setControlValues(controlValues);
                signFilesList.add(signFile);
            }

            signer.setSignFiles(signFilesList);
            signDataReq.setSigner(signer);
            signDataReq.setPublicKey(req.getPublicKey());

            logger.error("获取待签名原文参数：" + JSON.toJSONString(signDataReq));
            cn.hutool.json.JSONObject signDataResponseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.GET_SIGN_DATA, JSONUtil.parseObj(signDataReq));
            BaseResp<GetSignDataResultResp> signDataResp = JSONUtil.toBean(signDataResponseJson, new TypeReference<BaseResp<GetSignDataResultResp>>() {}, false);
            logger.error("获取待签名原文返回参数：" + JSON.toJSONString(signDataResp));

            if (!PostUtil.isOk(signDataResp)) {
                throw new RuntimeException("获取待签名原文失败：" + signDataResp.getMessage());
            }

            if (signDataResp.getData() != null) {
                GetSignDataResultResp signDataResult = signDataResp.getData();
                List<DocumentHashVO> ukeyHashList = signDataResult.getUkeyHashList();
                if (ukeyHashList != null && !ukeyHashList.isEmpty()) {
                    List<HashVO> hashDataList = new ArrayList<>();
                    for (DocumentHashVO documentHashVO : ukeyHashList) {
                        HashVO ukeyHash = documentHashVO.getUkeyHash();
                        if (ukeyHash != null) {
                            HashVO hashData = new HashVO();
                            hashData.setHash(ukeyHash.getHash());
                            hashData.setIntermediateData(ukeyHash.getIntermediateData());
                            hashData.setSignerId(String.valueOf(signer.getSignerId()));
                            hashData.setDocId(docIdStr);
                            hashData.setContractId(contractIdStr);
                            hashDataList.add(hashData);
                        }
                    }
                    JS.put("data", hashDataList);
                    logger.error("获取待签名原文成功，数量：" + hashDataList.size());
                }
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject createSeal(MultipartBody multipartBody) {
        JSONObject JS = new JSONObject();
        JS.put("info", "创建印章成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (multipartBody == null) {
                throw new RuntimeException("请求参数不能为空");
            }

            List<Attachment> attachments = multipartBody.getAllAttachments();
            if (attachments == null || attachments.isEmpty()) {
                throw new RuntimeException("请求参数不能为空");
            }

            String userId = null;
            String enterpriseId = null;
            String sealName = null;
            String base64 = null;

            for (Attachment attachment : attachments) {
                String contentType = attachment.getContentType() != null ? attachment.getContentType().toString() : "";
                String partName = attachment.getContentDisposition().getParameter("name");

                if ("userId".equals(partName)) {
                    // userId 参数
                    InputStream inputStream = attachment.getDataHandler().getInputStream();
                    userId = cn.hutool.core.io.IoUtil.read(inputStream, "UTF-8");
                } else if ("enterpriseId".equals(partName)) {
                    // enterpriseId 参数
                    InputStream inputStream = attachment.getDataHandler().getInputStream();
                    enterpriseId = cn.hutool.core.io.IoUtil.read(inputStream, "UTF-8");
                } else if ("sealName".equals(partName)) {
                    // sealName 参数
                    InputStream inputStream = attachment.getDataHandler().getInputStream();
                    sealName = cn.hutool.core.io.IoUtil.read(inputStream, "UTF-8");
                } else if ("file".equals(partName) || contentType.contains("image") || contentType.contains("png") || contentType.contains("jpg") || contentType.contains("jpeg")) {
                    // 印章图片文件
                    DataHandler dataHandler = attachment.getDataHandler();
                    InputStream inputStream = dataHandler.getInputStream();
                    byte[] bytes = cn.hutool.core.io.IoUtil.readBytes(inputStream);
                    base64 = cn.hutool.core.codec.Base64.encode(bytes);
                }
            }

            if (StringUtils.isEmpty(userId)) {
                throw new RuntimeException("注册用户ID不能为空");
            }
            if (StringUtils.isEmpty(enterpriseId)) {
                throw new RuntimeException("企业ID不能为空");
            }
            if (StringUtils.isEmpty(base64)) {
                throw new RuntimeException("印章图片不能为空");
            }

            CreateSealReq sealReq = new CreateSealReq();
            sealReq.setUserId(userId);
            sealReq.setEnterpriseId(enterpriseId);
            sealReq.setSealType(CreateTypeEnum.IMAGE.getIndex());
            sealReq.setCreateSealType(CreateSignetTypeEnum.ORDINARY.getIndex());
            sealReq.setOperationMode(OperationModeEnum.CREATE.getIndex());
            sealReq.setStatus(SealStatusEnum.ENABLE.getIndex());
            sealReq.setSealBase64(base64);
            sealReq.setShape(SealShapeEnum.CIRCULAR.getIndex());
            sealReq.setSealName(sealName);
            sealReq.setHorizontalText(SealForm.OFFICIAL.getDescription());
            sealReq.setLowerText(RandomUtil.randomNumbers(16));
            sealReq.setColor(ColorEnum.RED.getIndex());
            sealReq.setAlpha(AlphaEnum.A10.getIndex());
            sealReq.setAlphaDeal(true);
            sealReq.setSealForm(SealForm.OTHER.getIndex());
            sealReq.setFontType(FontTypeEnum.SONG.getIndex());
            sealReq.setReturnBase64(false);

            logger.error("创建印章参数：" + JSON.toJSONString(sealReq));
            BaseResp<CreateSealResp> resp = PostUtil.sendPost(ApiUrl.CREATE_SEAL, JSONUtil.parseObj(sealReq), new CreateSealResp());
            logger.error("创建印章返回参数：" + JSON.toJSONString(resp));

            if (PostUtil.isOk(resp)) {
                CreateSealResp data = resp.getData();
                JS.put("data", data);
                logger.error("创建印章成功，sealId: " + data.getSealId());

                // 根据enterpriseId更新DGMOMPTGCJMSYMGCGL表的MOMBY1字段
                if (StringUtil.isNotEmpty(enterpriseId) && StringUtil.isNotEmpty(data.getSealId())) {
                    StringBuilder updateSealSql = ContractSql.updateSealIdByEnterpriseId();
                    JDBCUtils.update(conn, updateSealSql.toString(), data.getSealId(), enterpriseId);
                    logger.error("更新印章ID到企业信息表成功，enterpriseId: " + enterpriseId + ", sealId: " + data.getSealId());
                }
            } else {
                throw new RuntimeException(resp.getMessage());
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject signByKey(SignByKeyReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "签名值合成成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
//            if (StringUtils.isEmpty(req.getApproveId())) {
//                throw new RuntimeException("结算审批主表ID不能为空");
//            }
            if (StringUtil.isEmpty(req.getHash())) {
                throw new RuntimeException("hash值不能为空");
            }
            if (StringUtil.isEmpty(req.getIntermediateData())) {
                throw new RuntimeException("缓存值不能为空");
            }
            if (StringUtil.isEmpty(req.getSignedHash())) {
                throw new RuntimeException("签名后的hash值不能为空");
            }

            if (StringUtil.isEmpty(req.getSignerId())) {
                throw new RuntimeException("签署人ID不能为空");
            }

            if (StringUtil.isEmpty(req.getContractId())) {
                throw new RuntimeException("合同ID不能为空");
            }

            if (StringUtil.isEmpty(req.getDocId())) {
                throw new RuntimeException("文档ID不能为空");
            }

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

//            // 根据approveId查询CREATERESPONSE，获取contractId、signerId、docId
//            StringBuilder querySql = ContractSql.queryApproveInfoById();
//            ApproveInfoVO approveInfo = JDBCUtils.getInstance(conn, ApproveInfoVO.class, querySql.toString(), req.getApproveId());
//            if (approveInfo == null) {
//                throw new RuntimeException("未找到结算审批记录");
//            }
//            String createResponse = approveInfo.getCreateResponse();
//            if (StringUtils.isEmpty(createResponse)) {
//                throw new RuntimeException("未找到合同创建响应数据");
//            }
//
//            // 解析CREATERESPONSE获取contractId和docId
//            Long contractId = null;
//            Long docId = null;
//            try {
//                JSONObject createResponseJson = JSON.parseObject(createResponse);
//                if (createResponseJson != null) {
//                    JSONObject dataJson = createResponseJson.getJSONObject("data");
//                    if (dataJson != null) {
//                        contractId = dataJson.getLong("contractId");
//                        docId = dataJson.getLong("docId");
//                    }
//                }
//            } catch (Exception e) {
//                logger.error("解析CREATERESPONSE失败", e);
//                throw new RuntimeException("解析合同创建响应数据失败");
//            }
//
//            if (contractId == null || contractId == 0) {
//                throw new RuntimeException("未找到合同ID");
//            }
//            if (docId == null || docId == 0) {
//                throw new RuntimeException("未找到合同文档ID");
//            }

//            // 如果传入了factoryCode，则根据factoryCode查询工厂表获取ENTERPRISEID、LEGALUSERID
//            String enterpriseId = null;
//            String userId = null;
//            if (StringUtils.isNotEmpty(req.getFactoryCode())) {
//                StringBuilder queryFactorySql = new StringBuilder("select ENTERPRISEID, LEGALUSERID from DGMOMPTGCJMSYMGCGL where MOMFACTORYCODE = ?");
//                FactoryVO factoryInfo = JDBCUtils.getInstance(conn, FactoryVO.class, queryFactorySql.toString(), req.getFactoryCode());
//                if (factoryInfo == null) {
//                    throw new RuntimeException("未找到工厂编码对应的记录，factoryCode: " + req.getFactoryCode());
//                }
//                enterpriseId = factoryInfo.getEnterpriseId();
//                userId = factoryInfo.getLegalUserId();
//                logger.error("根据factoryCode查询到enterpriseId: " + enterpriseId + ", userId: " + userId);
//            }
//
//            // 从SIGNERS字段中匹配enterpriseId和userId，获取signerId
//            Long signerIdFromDb = null;
//            if (StringUtils.isNotEmpty(enterpriseId) && StringUtils.isNotEmpty(userId) && StringUtils.isNotEmpty(approveInfo.getSigners())) {
//                try {
//                    JSONObject signersJson = JSON.parseObject(approveInfo.getSigners());
//                    if (signersJson != null && signersJson.containsKey("signers")) {
//                        JSONArray signersArray = signersJson.getJSONArray("signers");
//                        if (signersArray != null && !signersArray.isEmpty()) {
//                            for (int i = 0; i < signersArray.size(); i++) {
//                                JSONObject signerItemJson = signersArray.getJSONObject(i);
//                                String signerEnterpriseId = signerItemJson.getString("enterpriseId");
//                                String signerUserId = signerItemJson.getString("userId");
//                                // 匹配enterpriseId和userId
//                                if (enterpriseId.equals(signerEnterpriseId) && userId.equals(signerUserId)) {
//                                    signerIdFromDb = signerItemJson.getLong("signerId");
//                                    logger.error("从SIGNERS匹配到signerId: " + signerIdFromDb);
//                                    break;
//                                }
//                            }
//                        }
//                    }
//                } catch (Exception e) {
//                    logger.error("解析 signers 失败", e);
//                }
//            }

            // 构建签名合成请求
            BuildApiReq buildReq = new BuildApiReq();
            buildReq.setContractId(Long.parseLong(req.getContractId()));
//            String signerId = req.getSignerId();
            // 优先使用前端传入的signerId，否则使用从SIGNERS匹配到的值
//            if (StringUtils.isEmpty(signerId) && signerIdFromDb != null) {
//                signerId = String.valueOf(signerIdFromDb);
//            }
//            if (StringUtils.isNotEmpty(signerId)) {
//                try {
//                    buildReq.setSignerId(Long.parseLong(signerId));
//                } catch (NumberFormatException e) {
//                    logger.warn("signerId格式不正确: " + signerId);
//                }
//            }
            buildReq.setSignerId(Long.parseLong(req.getSignerId()));

            // 构建DocumentHashVO
            DocumentHashVO documentHashVO = new DocumentHashVO();
            documentHashVO.setDocId(req.getDocId());

            // 构建HashVO
            HashVO hashVO = new HashVO();
            hashVO.setHash(req.getHash());
            hashVO.setIntermediateData(req.getIntermediateData());
            hashVO.setSignedHash(req.getSignedHash());
            documentHashVO.setUkeyHash(hashVO);

            // 设置ukeyHashList
            buildReq.setUkeyHashList(Collections.singletonList(documentHashVO));

            logger.error("签名值合成参数：" + JSON.toJSONString(buildReq));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.SIGN_BY_UKEY, JSONUtil.parseObj(buildReq));
            BaseResp<Void> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<Void>>() {}, false);
            logger.error("签名值合成返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("签名值合成失败：" + resp.getMessage());
            }

            logger.error("签名值合成成功，contractId: " + req.getContractId() + ", docId: " + req.getDocId());
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject downloadContract(DownloadContractReq req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "下载合同成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            if (req == null) {
                throw new RuntimeException("请求参数不能为空");
            }
            if (StringUtils.isEmpty(req.getApproveId())) {
                throw new RuntimeException("结算审批主表ID不能为空");
            }

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 根据approveId查询CONTRACTID
            StringBuilder querySql = ContractSql.queryApproveInfoById();
            ApproveInfoVO approveInfo = JDBCUtils.getInstance(conn, ApproveInfoVO.class, querySql.toString(), req.getApproveId());
            if (approveInfo == null) {
                throw new RuntimeException("未找到结算审批记录");
            }
            String contractId = approveInfo.getContractId();
            if (StringUtils.isEmpty(contractId)) {
                throw new RuntimeException("未找到合同ID");
            }

            // 构建下载合同请求
            DownloadApiVO downloadReq = new DownloadApiVO();
            downloadReq.setType(req.getType() != null ? req.getType() : ContractDownloadTypeEnum.SINGLE.getIndex());
            downloadReq.setContractId(Long.parseLong(contractId));
            downloadReq.setContractIds(Collections.singletonList(Long.parseLong(contractId)));

            logger.error("下载合同参数：" + JSON.toJSONString(downloadReq));
            cn.hutool.json.JSONObject responseJson = PostUtil.sendPost(PostUtil.configUtil.getBaseUrl(), ApiUrl.CONTRACT_DOWNLOAD, JSONUtil.parseObj(downloadReq));
            BaseResp<DownloadResp> resp = JSONUtil.toBean(responseJson, new TypeReference<BaseResp<DownloadResp>>() {}, false);
            logger.error("下载合同返回参数：" + JSON.toJSONString(resp));

            if (!PostUtil.isOk(resp)) {
                throw new RuntimeException("下载合同失败：" + resp.getMessage());
            }

            DownloadResp data = resp.getData();
            if (data != null && StringUtils.isNotEmpty(data.getData())) {
                // 将文件Base64数据和文件名返回给前端
                JSONObject resultData = new JSONObject();
                resultData.put("fileName", data.getFileName());
                resultData.put("fileData", data.getData());
                resultData.put("type", data.getType());
                JS.put("data", resultData);
                logger.error("下载合同成功，fileName: " + data.getFileName());
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
