package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.AddSignerReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.CreateByFileReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.DownloadContractReq;
import org.springframework.web.multipart.MultipartFile;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.CreateOrgApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.BindLegalReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.QueryEnterpriseReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise.UpdateOrgApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.intention.LaunchIntentionApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.intention.VerifyIntentionApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.person.QueryPersonReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.realName.AuthEnterpriseApiReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.SignByKeyReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.user.CreatePersonReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.user.JoinOrgReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.BindClientReq;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey.GetSignDataReq;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

public interface ContractService {

    /**
     * &#x521B;&#x5EFA;&#x7528;&#x6237;
     * @param req
     * @return
     */
    @POST
    @Path("/createPerson")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject createPerson(@RequestBody CreatePersonReq req);

    /**
     * &#x521B;&#x5EFA;&#x7528;&#x6237;
     * @param req
     * @return
     */
    @POST
    @Path("/updatePerson")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updatePerson(@RequestBody CreatePersonReq req);

    /**
     * 分页查询用户列表
     * @param req
     * @return
     */
    @POST
    @Path("/queryPersonList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryPersonList(@RequestBody QueryPersonReq req);

    /**
     * 发起意愿认证
     * @param req userId: 用户ID, phone: 手机号
     * @return
     */
    @POST
    @Path("/launchIntention")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject launchIntention(@RequestBody LaunchIntentionApiReq req);

    /**
     * 验证意愿认证
     * @param req intentionId: 意愿编号, userId: 用户ID, intentionWay: 认证方式, verifyCode: 验证码, signPassword: 签署密码
     * @return
     */
    @POST
    @Path("/verifyIntention")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject verifyIntention(@RequestBody VerifyIntentionApiReq req);

    /**
     * 创建企业
     * @param req userId: 用户ID, orgName: 企业名称, orgCode: 证件号, idType: 证件类型, enterpriseType: 企业类型, legalName: 法定代表人姓名, legalPhone: 法定代表人手机号, legalIdCardType: 法定代表人证件类型, legalIdCard: 法定代表人证件号
     * @return
     */
    @POST
    @Path("/createEnterprise")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject createEnterprise(@RequestBody CreateOrgApiReq req);

    /**
     * 更新企业
     * @param req enterpriseId: 企业ID, orgName: 企业名称, enterpriseLabel: 企业标签, factoryId: 工厂ID, unitCode: 组织机构代码, registeredNo: 工商注册号, legalPersonName: 法定代表人姓名, legalIdCardNum: 法定代表人身份证号, legalPhone: 法定代表人手机号
     * @return
     */
    @POST
    @Path("/updateEnterprise")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateEnterprise(@RequestBody UpdateOrgApiReq req);

    /**
     * 企业验证意愿认证
     * @param req intentionId: 意愿编号, userId: 用户ID, intentionWay: 认证方式, verifyCode: 验证码, signPassword: 签署密码, enterpriseId: 企业ID
     * @return
     */
    @POST
    @Path("/verifyEnterpriseIntention")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject verifyEnterpriseIntention(@RequestBody VerifyIntentionApiReq req);

    /**
     * 查询企业列表
     * @param req enterpriseId: 企业ID, socialCode: 统一社会信用代码, authResult: 认证结果
     * @return
     */
    @POST
    @Path("/queryEnterpriseList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryEnterpriseList(@RequestBody QueryEnterpriseReq req);

    /**
     * 邀请用户加入企业
     * @param req userId: 邀请人用户ID, inviteUserId: 受邀人用户ID, enterpriseId: 邀请加入企业ID
     * @return
     */
    @POST
    @Path("/inviteUserToEnterprise")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject inviteUserToEnterprise(@RequestBody JoinOrgReq req);

    /**
     * 通过文件创建合同
     * @param file 包含req和pdf文件的multipart请求
     * @return
     */
    @POST
    @Path("/createByFile")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject createByFile(MultipartBody file);

    /**
     * 添加合同签署人
     * @param req approveId: 结算审批主表ID, signers: 签署人控件信息
     * @return
     */
    @POST
    @Path("/addSigner")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addSigner(@RequestBody AddSignerReq req);

    /**
     * 企业绑定法定代表人
     * @param req 绑定法定代表人请求
     * @return
     */
    @POST
    @Path("/bindLegal")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject bindLegal(@RequestBody BindLegalReq req);

    /**
     * 变更企业法定代表人
     * @param req 变更法定代表人请求
     * @return
     */
    @POST
    @Path("/changeLegal")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject changeLegal(@RequestBody BindLegalReq req);

    /**
     * 绑定客户端(UKey)
     * @param req userId: 用户ID, enterpriseId: 企业ID, certType: 证书类型, operation: 操作, publicKey: 公钥
     * @return
     */
    @POST
    @Path("/bindClient")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject bindClient(@RequestBody BindClientReq req,HttpServletRequest request);

    /**
     * 获取待签名原文
     * @param req approveId: 结算审批主表ID, publicKey: 公钥, signerId: 签署人ID, autographId: 签章ID
     * @return
     */
    @POST
    @Path("/getSignData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject getSignData(@RequestBody GetSignDataReq req, HttpServletRequest request);

    /**
     * 签名值合成
     * @param req approveId: 结算审批主表ID, hash: hash值, intermediateData: 中间数据, signedHash: 签名后的hash值
     * @return
     */
    @POST
    @Path("/signByKey")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject signByKey(@RequestBody SignByKeyReq req);

    /**
     * 下载合同
     * @param req approveId: 结算审批主表ID, type: 下载类型(1-单个 2-批量)
     * @return
     */
    @POST
    @Path("/downloadContract")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON + ";charset=UTF-8")
    @ResponseBody
    JSONObject downloadContract(@RequestBody DownloadContractReq req);

    /**
     * 创建印章
     * @param multipartBody 印章图片
     * @return
     */
    @POST
    @Path("/createSeal")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject createSeal(MultipartBody multipartBody);
}
