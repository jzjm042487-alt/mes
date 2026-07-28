package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.DispatchOrderSettleAccounts;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.RequestBody;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/DispatchOrderSettleAccounts")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface DispatchOrderSettleAccountsService {


    /**
     * 查询尚未结算并完工的派工单
     * @param
     * @return
     */
    @POST
    @Path("/findDispatchOrderNotSettleAccounts")
    AjaxResult findDispatchOrderNotSettleAccounts(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount, HttpServletRequest request);



    /**
     * 查询派工单对应的零件信息
     * @param
     * @return
     */

    @POST
    @Path("/findDispatchOrderComponentInfo")
    AjaxResult findDispatchOrderComponentInfo(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);

    /**
     * 查询报工人员信息
     */
    @POST
    @Path("/findDispatchOrderComponentBgPerson")
    AjaxResult findDispatchOrderComponentBgPerson(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);

    /**
     * 保存审核记录
     */
    @POST
    @Path("/saveDispatchOrderComponentJSperson")
    AjaxResult saveDispatchOrderComponentJSperson(@RequestBody List<DgMomFgmJsmx> dgMomFgmJsmxList, HttpServletRequest request);


    /**
     * 查询派工单明细,即完工的班计划工单
     * @param
     * @return
     */
    @POST
    @Path("/findWgDispatchOrderDetail")
    AjaxResult findWgDispatchOrderDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);


    /**
     * 查询派工单的报工记录明细
     * @param
     * @return
     */
    @POST
    @Path("/findDispatchOrderBgJlDetail")
    AjaxResult findDispatchOrderBgJlDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);

    /**
     * 查询结算审批记录;
     */
    @POST
    @Path("/findDispatchOrderSettleAccountRecords")
    AjaxResult findDispatchOrderSettleAccountRecords(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount);


    /**
     * 查询结算审批记录明细;
     */
    @POST
    @Path("/findDispatchOrderSettleAccountRecordsMX")
    AjaxResult findDispatchOrderSettleAccountRecordsMX(@RequestBody DgMomFgmJs dgMomFgmJs);
}
