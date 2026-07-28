package com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 派工单结算操作相关接口
 */
@Api(tags = "派工单结算操作相关接口")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class DispatchOrderSettleAccountsController {

    @Autowired
    private DispatchOrderSettleAccountsServiceImpl dispatchOrderSettleAccountsServiceImpl;


    /**
     * 查询尚未结算，但是已经完工的派工单
     * @param
     * @return
     */

    @ApiOperation(value = "查询尚未结算，但是已经完工的派工单")
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderNotSettleAccounts")
    @ResponseBody
    AjaxResult<List<DispatchOrderSettleAccount>> findDispatchOrderNotSettleAccounts(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount, HttpServletRequest request) {
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderNotSettleAccounts(dispatchOrderSettleAccount, request);
    }


    /**
     * 查询派工单对应的零件信息(主要看材质和规格属性)
     * @param
     * @return
     */
    @ApiOperation(value = "查询派工单对应的零件信息(主要看材质和规格属性)")
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderComponentInfo")
    @ResponseBody
    AjaxResult<DgMomFgmBzComponent> findDispatchOrderComponentInfo(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderComponentInfo(dispatchOrderSettleAccount);
    }


    /**
     * 查询班组报的工情况，获取报工人员信息及个人报工工时情况
     */
    @ApiOperation(value = "查询班组报的工情况，获取报工人员信息及个人报工工时情况")
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderComponentBgPerson")
    @ResponseBody
    AjaxResult<List<TeamGroupBg>> findDispatchOrderComponentBgPerson(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderComponentBgPerson(dispatchOrderSettleAccount);
    }



    /**
     * 派工单结算审核操作；保存审核记录
     */
    @ApiOperation(value = "派工单结算审核操作；保存审核记录")
    @PostMapping("/DispatchOrderSettleAccounts/saveDispatchOrderComponentJSperson")
    @ResponseBody
    AjaxResult saveDispatchOrderComponentJSperson(@RequestBody List<DgMomFgmJsmx> dgMomFgmJsmxList, HttpServletRequest request) {
        return dispatchOrderSettleAccountsServiceImpl.saveDispatchOrderComponentJSperson(dgMomFgmJsmxList, request);
    }


    /**
     * 查询派工单明细,即完工的班计划工单
     * @param
     * @return
     */

    @ApiOperation(value = "查询派工单明细,即完工的班计划工单")
    @PostMapping("/DispatchOrderSettleAccounts/findWgDispatchOrderDetail")
    @ResponseBody
    AjaxResult<List<DispatchOrderSettleAccount>> findWgDispatchOrderDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        return dispatchOrderSettleAccountsServiceImpl.findWgDispatchOrderDetail(dispatchOrderSettleAccount);
    }


    /**
     * 查询派工单的报工记录明细
     * @param
     * @return
     */
    @ApiOperation(value = "查询派工单的报工记录明细")
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderBgJlDetail")
    @ResponseBody
    AjaxResult<TeamGroupBg>  findDispatchOrderBgJlDetail(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderBgJlDetail(dispatchOrderSettleAccount);
    }

    /**
     * 查询派工单结算审批的记录;
     */
    @ApiOperation(value = "查询派工单结算审批的记录")
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderSettleAccountRecords")
    @ResponseBody
    AjaxResult<List<DgMomFgmJs>> findDispatchOrderSettleAccountRecords(@RequestBody DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderSettleAccountRecords(dispatchOrderSettleAccount);
    }


    /**
     * 查询派工单结算审批的记录【明细】
     */
    @ApiOperation(value = "查询派工单结算审批的记录【明细】")
    @PostMapping("/DispatchOrderSettleAccounts/findDispatchOrderSettleAccountRecordsMX")
    @ResponseBody
    AjaxResult<List<DgMomFgmJsmx>> findDispatchOrderSettleAccountRecordsMX(@RequestBody DgMomFgmJs dgMomFgmJs) {
        return dispatchOrderSettleAccountsServiceImpl.findDispatchOrderSettleAccountRecordsMX(dgMomFgmJs);
    }






    /**
     * 统一入口 普通派工单报工，统计报工人员及报工时间；
     */
    @ApiOperation(value = "统一入口 普通派工单报工，统计报工人员及报工时间；")
    @PostMapping("/DispatchOrderSettleAccounts/recordsDispatchOrderReportWorkPersonnelandTime")
    @ResponseBody
    AjaxResult recordsDispatchOrderReportWorkPersonnelandTime(@RequestBody List<DgMomFgmJs> dgMomFgmJsList) {
        return dispatchOrderSettleAccountsServiceImpl.recordsDispatchOrderReportWorkPersonnelandTime(dgMomFgmJsList);
    }

    /**
     * 统一入口 质检派工单报工，统计质检人员及质检时间
     */
    @ApiOperation(value = "统一入口 质检派工单报工，统计质检人员及质检时间")
    @PostMapping("/DispatchOrderSettleAccounts/recordsDispatchOrderCheckPersonnelandTime")
    @ResponseBody
    AjaxResult recordsDispatchOrderCheckPersonnelandTime(@RequestBody List<DgMomFgmJs> dgMomFgmJsList) {
        return dispatchOrderSettleAccountsServiceImpl.recordsDispatchOrderCheckPersonnelandTime(dgMomFgmJsList);
    }





    /**
     * 103管屏的工艺文件号匹配，一屏一卡文件号同步
     */

    @ApiOperation(value = "103管屏的工艺文件号匹配，一屏一卡文件号同步")
    @PostMapping("/DispatchOrderSettleAccounts/synchronizationWjh")
    @ResponseBody
    AjaxResult synchronizationWjh(@RequestBody DgMomFgmJs dgmomfgmjs) {
        return dispatchOrderSettleAccountsServiceImpl.synchronizationWjh(dgmomfgmjs);
    }


    /**
     * 手动触发【生成工艺路线明细】
     */

    @ApiOperation(value = "手动触发【生成工艺路线明细】")
    @PostMapping("/DispatchOrderSettleAccounts/generateGylxmx")
    @ResponseBody
    AjaxResult generateGylxmx(@RequestBody DgMomFgmJs dgmomfgmjs) {
        return dispatchOrderSettleAccountsServiceImpl.generateGylxmx(dgmomfgmjs);
    }


    /**
     * 手动触发【删除部件工艺信息】
     * 1删除工艺路线明细，
     * 2删除工艺路线主表，
     * 3删除物料表，
     * 4删除BOM表，
     * 5删除零件清单，
     * 6删除零件清单临时表
     * 7更新零件清单接口表的状态
     */
    @ApiOperation(value = "手动触发【删除部件工艺信息】" +
            "1删除工艺路线明细，2删除工艺路线主表，3删除物料表，4删除BOM表，5删除零件清单，6删除零件清单临时表，7更新零件清单接口表的状态")
    @PostMapping("/DispatchOrderSettleAccounts/deleteBjInfo/{cztype}")
    @ResponseBody
    AjaxResult deleteBjInfo(@RequestBody DgMomFgmJs dgmomfgmjs, @PathVariable("cztype") Integer cztype) {
        return dispatchOrderSettleAccountsServiceImpl.deleteBjInfo(dgmomfgmjs, cztype);
    }


    /**
     * 模糊查询所有版本的部件图号
     */
    @ApiOperation(value = "模糊查询所有版本的部件图号")
    @PostMapping("/DispatchOrderSettleAccounts/findBjInfo")
    @ResponseBody
    AjaxResult<List<DgMomFgmJs>> findBjInfo(@RequestBody DgMomFgmJs dgmomfgmjs) {
        return dispatchOrderSettleAccountsServiceImpl.findBjInfo(dgmomfgmjs);
    }


    /**
     * 查询部件工艺信息【查询工艺路线明细，查询工艺路线主表，查询物料表，查询BOM表，查询零件清单，查询零件清单临时表，查询零件清单接口表的状态】
     */
    @ApiOperation(value = "查询部件工艺信息【查询工艺路线明细，查询工艺路线主表，查询物料表，查询BOM表，查询零件清单，查询零件清单临时表，查询零件清单接口表的状态】")
    @PostMapping("/DispatchOrderSettleAccounts/findBjInfoCount/{cztype}")
    @ResponseBody
    AjaxResult findBjInfoCount(@RequestBody DgMomFgmJs dgmomfgmjs, @PathVariable("cztype") Integer cztype) {
        return dispatchOrderSettleAccountsServiceImpl.findBjInfoCount(dgmomfgmjs, cztype);
    }


    /**
     * 查询部件工艺信息同步情况
     */

    @ApiOperation(value = "查询部件工艺信息同步情况")
    @PostMapping("/DispatchOrderSettleAccounts/findBjInfoZH/{cztype}")
    @ResponseBody
    AjaxResult<List<DgMomFgmJs>> findBjInfoZH(@RequestBody DgMomFgmJs dgmomfgmjs, @PathVariable("cztype") Integer cztype) {
        return dispatchOrderSettleAccountsServiceImpl.findBjInfoZH(dgmomfgmjs, cztype);
    }


}
