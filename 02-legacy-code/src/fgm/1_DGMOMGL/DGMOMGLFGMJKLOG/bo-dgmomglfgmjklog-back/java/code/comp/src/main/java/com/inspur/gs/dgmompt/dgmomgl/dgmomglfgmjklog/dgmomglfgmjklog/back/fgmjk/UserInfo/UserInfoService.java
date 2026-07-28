package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;


@Path("/UserInfo")
@Consumes({"application/json"})
@Produces({"application/json"})
public interface UserInfoService {


    @POST
    @Path("/getEmpList")
    AjaxResult getEmpList();


    @POST
    @Path("/getOrganizationList")
    AjaxResult getOrganizationList();


    /**
     * 测试创建组织：直接在浪潮库中创建单个组织节点，便于验证 createSysOrg 逻辑。
     *
     * @param orgId     组织编码
     * @param orgName   组织名称
     * @param parentCode 父级组织编码（在浪潮库中的 code，用于查到 parentId）
     */
    @POST
    @Path("/testCreateOrg")
    AjaxResult testCreateOrg(@QueryParam("orgId") String orgId,
                             @QueryParam("orgName") String orgName,
                             @QueryParam("parentCode") String parentCode);




    /**
     * 从临时表 T_ORG读取待同步数据，封装为 MDM 格式后调用 pum 的 {@code syncOrgBasicInfo}（主数据组织同步）。
     */
    @POST
    @Path("/syncTOrgViaPumOrgBasicInfo")
    AjaxResult syncTOrgViaPumOrgBasicInfo();


    /**
     * 从临时表 T_EMP 读取待同步人员，封装为 MDM 格式后调用 pum 的 {@code syncEmpBasicInfo}（主数据内部人员基本信息同步）。
     */
    @POST
    @Path("/syncTEmpViaPumEmpBasicInfo")
    AjaxResult syncTEmpViaPumEmpBasicInfo();







}