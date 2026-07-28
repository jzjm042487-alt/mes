package com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;


@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class DispatchOrderSettleAccountsController {

    @Autowired
    private DispatchOrderSettleAccountsServiceImpl dispatchOrderSettleAccountsServiceImpl;


    /**
     * 查询尚未结算并完工的派工单
     * @param
     * @return
     */
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderNotSettleAccounts")
    @ResponseBody
    AjaxResult findDispatchOrderNotSettleAccounts(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount,HttpServletRequest request){
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderNotSettleAccounts(dispatchOrderSettleAccount,request);
    }


    /**
     * 查询派工单对应的零件信息
     * @param
     * @return
     */
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderComponentInfo")
    @ResponseBody
    AjaxResult findDispatchOrderComponentInfo(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount){
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderComponentInfo(dispatchOrderSettleAccount);
    }

    /**
     * 查询报工人员信息
     */
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderComponentBgPerson")
    @ResponseBody
    AjaxResult findDispatchOrderComponentBgPerson(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount){
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderComponentBgPerson(dispatchOrderSettleAccount);
    }


    /**
     * 保存审核记录
     */
    @PostMapping("/DispatchOrderSettleAccounts/saveDispatchOrderComponentJSperson")
    @ResponseBody
    AjaxResult saveDispatchOrderComponentJSperson(@RequestBody List<DgMomFgmJsmx> dgMomFgmJsmxList, HttpServletRequest request){
        return dispatchOrderSettleAccountsServiceImpl.saveDispatchOrderComponentJSperson(dgMomFgmJsmxList,request);
    }


    /**
     * 查询派工单明细,即完工的班计划工单
     * @param
     * @return
     */
    @PostMapping("/DispatchOrderSettleAccounts/findWgDispatchOrderDetail")
    @ResponseBody
    AjaxResult findWgDispatchOrderDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount){
        return dispatchOrderSettleAccountsServiceImpl.findWgDispatchOrderDetail(dispatchOrderSettleAccount);
    }


    /**
     * 查询派工单的报工记录明细
     * @param
     * @return
     */
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderBgJlDetail")
    @ResponseBody
    AjaxResult findDispatchOrderBgJlDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount){
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderBgJlDetail(dispatchOrderSettleAccount);
    }

    /**
     * 查询结算审批记录;
     */
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderSettleAccountRecords")
    @ResponseBody
    AjaxResult findDispatchOrderSettleAccountRecords(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount){
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderSettleAccountRecords(dispatchOrderSettleAccount);
    }


    /**
     * 查询结算审批记录明细;
     */
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderSettleAccountRecordsMX")
    @ResponseBody
    AjaxResult findDispatchOrderSettleAccountRecordsMX(@RequestBody DgMomFgmJs dgMomFgmJs){
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderSettleAccountRecordsMX(dgMomFgmJs);
    }









}
