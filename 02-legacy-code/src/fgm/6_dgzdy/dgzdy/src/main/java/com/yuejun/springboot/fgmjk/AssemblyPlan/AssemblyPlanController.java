package com.yuejun.springboot.fgmjk.AssemblyPlan;

import com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import com.yuejun.springboot.fgmjk.FixedWelding.DgMomBgRecords;
import com.yuejun.springboot.fgmjk.FixedWelding.DgMomBgRecordsMx;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 装配计划Web,App页面相关接口
 */
@Api(tags = "装配计划Web,App页面相关接口")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class AssemblyPlanController {


    @Autowired
    private AssemblyPlanServiceImpl assemblyPlanServiceImpl;


    /**
     * 根据部件图号，查询部件下所有的管屏零件信息
     */
    @ApiOperation(value = "根据部件图号，查询部件下所有的管屏零件信息")
    @PostMapping("/AssemblyPlan/queryPartXCompentList")
    @ResponseBody
    AjaxResult<List<DgMomScgl>> queryPartXCompentList(@RequestBody DgMomScgl dgMomScgl) {
        return assemblyPlanServiceImpl.queryPartXCompentList(dgMomScgl);
    }


    /**
     * 查询103的部件计划(已经做了工段计划的部件计划信息)
     */
    @ApiOperation(value = "查询103的部件计划(已经做了工段计划的部件计划信息)")
    @PostMapping("/AssemblyPlan/queryPartPlanListSCD")
    @ResponseBody
    AjaxResult<List<DgMomScgl>> queryPartPlanListSCD(@RequestBody DgMomScgl dgMomScgl) {
        return assemblyPlanServiceImpl.queryPartPlanListSCD(dgMomScgl);
    }


    /**
     * 分页查询103的部件计划(已经做了工段计划的部件计划信息)
     */
    @ApiOperation(value = "分页查询103的部件计划(已经做了工段计划的部件计划信息)")
    @PostMapping("/AssemblyPlan/queryPartPlanList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomScgl>> queryPartPlanList(@RequestBody DgMomScgl dgMomScgl,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage) {
        return assemblyPlanServiceImpl.queryPartPlanList(dgMomScgl, limitlength, startpage);
    }


    /**
     * 查询指定部件订单下的管屏装配件的分批生产订单
     */
    @ApiOperation(value = "查询指定部件订单下的管屏装配件的分批生产订单")
    @PostMapping("/AssemblyPlan/queryComponentBatchOrder/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> queryComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                                                        @PathVariable("limitlength") Integer limitlength,
                                                                        @PathVariable("startpage") Integer startpage) {
        return assemblyPlanServiceImpl.queryComponentBatchOrder(dgMomComponentBatchOrder, limitlength, startpage);
    }


    /**
     * 查询103工厂下所有的班组列表
     */
    @ApiOperation(value = "查询103工厂下所有的班组列表")
    @PostMapping("/AssemblyPlan/queryBzList")
    @ResponseBody
    AjaxResult<List<DgMomBzgl>> queryBzList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryBzList(dgMomComponentBatchOrder);
    }


    /**
     * 查询103工厂下管屏加工等级列表
     */
    @ApiOperation(value = "查询103工厂下管屏加工等级列表")
    @PostMapping("/AssemblyPlan/queryPanelGradeList")
    @ResponseBody
    AjaxResult<List<DgMomGpdj>> queryPanelGradeList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryPanelGradeList(dgMomComponentBatchOrder);
    }


    /**
     * 查询103工厂下的部件类型列表
     */
    @ApiOperation(value = "查询103工厂下的部件类型列表")
    @PostMapping("/AssemblyPlan/queryPartTypeList")
    @ResponseBody
    AjaxResult<List<DgMomBjjzdj>> queryPartTypeList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryPartTypeList(dgMomComponentBatchOrder);
    }


    /**
     * 根据部件类型ID,查询管屏类型
     */
    @ApiOperation(value = "根据部件类型ID,查询管屏类型")
    @PostMapping("/AssemblyPlan/queryTubePanelListByPartTypeID")
    @ResponseBody
    AjaxResult<List<DgMomGplx>> queryTubePanelListByPartTypeID(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryTubePanelListByPartTypeID(dgMomComponentBatchOrder);
    }


    /**
     * 管屏下发确认保存接口1(分批订单生成派工单操作)
     * DgMomComponentBatchOrder
     */
    @ApiOperation(value = "管屏下发确认保存接口1(分批订单生成派工单操作)")
    @PostMapping("/AssemblyPlan/saveComponentBatchOrder")
    @ResponseBody
    AjaxResult saveComponentBatchOrder(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return assemblyPlanServiceImpl.saveComponentBatchOrder(dgMomComponentBatchOrderList);
    }


    /**
     * 管屏下发确认保存接口2(分批订单生成派工单操作的后续，生成派工单明细的操作)
     * DgMomComponentBatchOrder
     */
    @ApiOperation(value = "管屏下发确认保存接口2(分批订单生成派工单操作的后续，生成派工单明细的操作)")
    @PostMapping("/AssemblyPlan/saveComponentBatchOrder1")
    @ResponseBody
    AjaxResult saveComponentBatchOrder1(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return assemblyPlanServiceImpl.saveComponentBatchOrder1(dgMomComponentBatchOrderList);
    }

    /**
     * 管屏下发后的撤回操作；
     */
    @ApiOperation(value = "管屏下发后的撤回操作")
    @PostMapping("/AssemblyPlan/revocationDgMomComponentBatchOrder/{partorderplanid}")
    @ResponseBody
    AjaxResult revocationDgMomComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgmomcomponentbatchorder,
                                                  @PathVariable("partorderplanid") String partorderplanid) {
        return assemblyPlanServiceImpl.revocationDgMomComponentBatchOrder(dgmomcomponentbatchorder, partorderplanid);
    }


    /**
     * 查询管屏等级下维护的大工序信息
     */
    @ApiOperation(value = "查询管屏等级下维护的大工序信息")
    @PostMapping("/AssemblyPlan/findPanelGradeGxInfo")
    @ResponseBody
    AjaxResult<List<DgMomGpdjMx>> findPanelGradeGxInfo(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.findPanelGradeGxInfo(dgMomComponentBatchOrder);
    }


    /**
     * 查询管屏的下级零件对应的分批订单的生产情况（主要看分批订单的的生产状态，是否开工，是否完工）
     */

    @ApiOperation(value = "查询管屏的下级零件对应的分批订单的生产情况（主要看分批订单的的生产状态，是否开工，是否完工）")
    @PostMapping("/AssemblyPlan/queryNextComponentBatchOrder")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> queryNextComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryNextComponentBatchOrder(dgMomComponentBatchOrder);
    }


    /**
     * 根据分批订单ID，查询对应的派工单列表;
     */
    @ApiOperation(value = "根据分批订单ID，查询对应的派工单列表;")
    @PostMapping("/AssemblyPlan/queryDispatchOrderList")
    @ResponseBody
    AjaxResult<List<DispatchOrderSettleAccount>> queryDispatchOrderList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryDispatchOrderList(dgMomComponentBatchOrder);
    }


    /**
     * 根据分批订单ID，查询对应的派工单明细列表;
     */
    @ApiOperation(value = "根据分批订单ID，查询对应的派工单明细列表")
    @PostMapping("/AssemblyPlan/queryDispatchOrderListMX")
    @ResponseBody
    AjaxResult queryDispatchOrderListMX(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryDispatchOrderListMX(dgMomComponentBatchOrder);
    }


    /**
     * web做了装配计划，app去执行，查询已经下发装配计划的零件分批订单
     * dgmomptcomponentbatchorder
     */
    @ApiOperation(value = "web做了装配计划，app去执行，查询已经下发装配计划的零件分批订单")
    @PostMapping("/AssemblyPlan/queryXfComponentBatchOrder/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> queryXfComponentBatchOrder(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                                                          @PathVariable("limitlength") Integer limitlength,
                                                                          @PathVariable("startpage") Integer startpage) {
        return assemblyPlanServiceImpl.queryXfComponentBatchOrder(dgMomComponentBatchOrder, limitlength, startpage);
    }


    /**
     * 根据分批订单ID，查询派工单明细的完成进度（仅查询配置大工序下的小工序对应的派工单明细）
     */
    @ApiOperation(value = "根据分批订单ID，查询派工单明细的完成进度（仅查询配置了大工序下的小工序对应的派工单明细）")
    @PostMapping("/AssemblyPlan/queryDispatchOrderListAndSchedule")
    @ResponseBody
    AjaxResult<List<DispatchOrderSettleAccount>> queryDispatchOrderListAndSchedule(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryDispatchOrderListAndSchedule(dgMomComponentBatchOrder);
    }


    /**
     * 查询指定班组下的人员信息
     */

    @ApiOperation(value = "查询指定班组下的人员信息")
    @PostMapping("/AssemblyPlan/queryTeamGroupPersonnel")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> queryTeamGroupPersonnel(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryTeamGroupPersonnel(dgMomComponentBatchOrder);
    }


    /**
     * 派工单明细报工 【以大工序为维度可以批量和单独选择工序进行报工】
     */
    @ApiOperation(value = "派工单明细报工 【以大工序为维度可以批量和单独选择工序进行报工】")
    @PostMapping("/AssemblyPlan/dispatchOrderDetailReportWork")
    @ResponseBody
    AjaxResult dispatchOrderDetailReportWork(@RequestBody DgMomBgRecords dgMomBgRecords) {
        return assemblyPlanServiceImpl.dispatchOrderDetailReportWorkPT(dgMomBgRecords);
    }




    /**
     * 根据派工单ID进行报工撤回操作【派工单明细报工撤回 【以大工序为维度可以批量和单独选择工序进行报工撤回】】
     */
    @ApiOperation(value = "根据派工单ID进行报工撤回操作【派工单明细报工撤回 【以大工序为维度可以批量和单独选择工序进行报工撤回】】")
    @PostMapping("/AssemblyPlan/dispatchOrderDetailReportWorkCH")
    @ResponseBody
    AjaxResult dispatchOrderDetailReportWorkCH(@RequestBody DgMomBgRecords dgMomBgRecords) {
        return assemblyPlanServiceImpl.dispatchOrderDetailReportWorkCH(dgMomBgRecords);
    }





    /**
     * 手持端,手动触发，生成在制品【正常情况，分批订单下的大工序的进度都是100%时，自动触发，生成订单零件的在制品】
     */

    @ApiOperation(value = "手动触发，生成在制品【正常情况，分批订单下的大工序的进度都是100%时，自动触发，生成订单零件的在制品】")
    @PostMapping("/AssemblyPlan/generateZzp")
    @ResponseBody
    AjaxResult generateZzp(@RequestBody DgMomBgRecords dgMomBgRecords) {
        return assemblyPlanServiceImpl.generateZzp(dgMomBgRecords);
    }


    /**
     * web端,手动触发(装配计划在web端下发时，手动触发，以前是完工后触发，现在调整为计划下发时触发)，
     * 生成在制品【正常情况，分批订单下的大工序的进度都是100%时，自动触发，生成订单零件的在制品】
     */
    @ApiOperation(value = "web端,手动触发(装配计划在web端下发时，手动触发，以前是完工后触发，现在调整为计划下发时触发)，生成在制品【正常情况，分批订单下的大工序的进度都是100%时，自动触发，生成订单零件的在制品】")
    @PostMapping("/AssemblyPlan/generateWebZzp")
    @ResponseBody
    AjaxResult generateWebZzp(@RequestBody List<DispatchOrderSettleAccount> dispatchOrderInfoList) {
        return assemblyPlanServiceImpl.generateWebZzp(dispatchOrderInfoList);
    }


    /**
     * 查询派工单明细的报工详情
     */
    @ApiOperation(value = "查询派工单明细的报工详情")
    @PostMapping("/AssemblyPlan/findDispatchOrderReportWorkDetail")
    @ResponseBody
    AjaxResult<List<DgMomBgRecordsMx>> findDispatchOrderReportWorkDetail(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.findDispatchOrderReportWorkDetail(dgMomComponentBatchOrder);
    }


    /**
     * 查询管屏下的管屏等级及工序工作占比
     */
    @ApiOperation(value = "查询管屏下的管屏等级及工序工作占比")
    @PostMapping("/AssemblyPlan/findGpDjAndGxZbList")
    @ResponseBody
    AjaxResult<Map<String, Object>> findGpDjAndGxZbList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.findGpDjAndGxZbList(dgMomComponentBatchOrder);
    }


    /**
     * 查询分批订单下大工序的生产进度
     */
    @ApiOperation(value = "查询分批订单下大工序的生产进度")
    @PostMapping("/AssemblyPlan/findGpOrderProcessList")
    @ResponseBody
    AjaxResult<List<DgMomGpdjMx>> findGpOrderProcessList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.findGpOrderProcessList(dgMomComponentBatchOrder);
    }


    /**
     * 查询当前登录人的信息及班组信息
     */
    @ApiOperation(value = "查询当前登录人的信息及班组信息")
    @PostMapping("/AssemblyPlan/findLoginPersonInfo")
    @ResponseBody
    AjaxResult<Map<String, String>> findLoginPersonInfo(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.findLoginPersonInfo(dgMomComponentBatchOrder);
    }


    /**
     * 查询分批订单下没有大工序分组的小工序;未分组的小工序对应派工单明细任务，作为普通工序报工；
     */
    @ApiOperation(value = "查询分批订单下没有大工序分组的小工序;未分组的小工序对应派工单明细任务，作为普通工序报工")
    @PostMapping("/AssemblyPlan/queryDispatchOrderListAndSchedule111")
    @ResponseBody
    AjaxResult<List<DispatchOrderSettleAccount>> queryDispatchOrderListAndSchedule111(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.queryDispatchOrderListAndSchedule111(dgMomComponentBatchOrder);
    }


    /**
     * 装配计划派工单明细工序报工 【以普通工序为维度进行报工】
     */

    @ApiOperation(value = "装配计划派工单明细工序报工 【以普通工序为维度进行报工】")
    @PostMapping("/AssemblyPlan/dispatchOrderDetailReportWorkPT")
    @ResponseBody
    AjaxResult dispatchOrderDetailReportWorkPT(@RequestBody DgMomBgRecords dgMomBgRecords) {
        return assemblyPlanServiceImpl.dispatchOrderDetailReportWorkPT(dgMomBgRecords);
    }

    /**
     * 查询报工明细，按照普通工序的报工记录查询
     */
    @ApiOperation(value = "查询报工明细，按照普通工序的报工记录查询")
    @PostMapping("/AssemblyPlan/findDispatchOrderReportWorkDetail111")
    @ResponseBody
    AjaxResult<List<DgMomBgRecordsMx>> findDispatchOrderReportWorkDetail111(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return assemblyPlanServiceImpl.findDispatchOrderReportWorkDetail111(dgMomComponentBatchOrder);
    }


}
