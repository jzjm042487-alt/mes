package com.yuejun.springboot.fgmjk.AutomaticWelding;


import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomComponentBatchOrder;
import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomScgl;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * 自动焊计划页面相关接口
 */
@Api(tags = "自动焊计划页面相关接口")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class AutomaticWeldingController {


    @Autowired
    private AutomaticWeldingServiceImpl automaticWeldingServiceImpl;



    /**
     * 查询已生成落料订单的部件计划
     * @param
     * @return
     */
    @ApiOperation(value = "查询已生成落料订单的部件计划")
    @PostMapping("/AutomaticWelding/findPartPlanList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomScgl>> findPartPlanList(@RequestBody DgMomScgl dgmomscgl,
                                                 @PathVariable("limitlength") Integer limitlength,
                                                 @PathVariable("startpage") Integer startpage) {
        return automaticWeldingServiceImpl.findPartPlanList(dgmomscgl, limitlength, startpage);
    }


    /**
     * 查询已经做过【工段计划】计划编制的部件计划
     * @param
     * @return
     */
    @ApiOperation(value = "查询已经做过【工段计划】计划编制的部件计划")
    @PostMapping("/AutomaticWelding/findPartPlanListYbz/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomScgl>> findPartPlanListYbz(@RequestBody DgMomScgl dgmomscgl,
                                                    @PathVariable("limitlength") Integer limitlength,
                                                    @PathVariable("startpage") Integer startpage) {
        return automaticWeldingServiceImpl.findPartPlanListYbz(dgmomscgl, limitlength, startpage);
    }


    /**
     * 根据部件计划查询零件类别为管屏的零件分批订单
     * @param
     * @return
     */

    @ApiOperation(value = "根据部件计划查询零件类别为管屏的零件分批订单")
    @PostMapping("/AutomaticWelding/findGpOrderList")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> findGpOrderList(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.findGpOrderList(dgmomscgl);
    }


    /**
     * 根据管屏分批订单的ID,查询管屏下的次大屏和小屏的分批订单
     */
    @ApiOperation(value = "根据管屏分批订单的ID,查询管屏下的次大屏和小屏的分批订单")
    @PostMapping("/AutomaticWelding/findCdpAndXpOrderList/{czle}")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> findCdpAndXpOrderList(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder, @PathVariable("czle") Integer czle) {
        return automaticWeldingServiceImpl.findCdpAndXpOrderList(dgMomComponentBatchOrder, czle);
    }


    /**
     * 管屏下发【自动焊计划编制】是操作管屏下的小屏和次大屏生成班计划（根据分批订单查找派工单，然后将派工单进行班计划操作）
     */
    @ApiOperation(value = "管屏下发是操作管屏下的小屏和次大屏生成班计划（根据分批订单查找派工单，然后将派工单进行班计划操作）")
    @PostMapping("/AutomaticWelding/makeCdpAndXpClassPlan")
    @ResponseBody
    AjaxResult makeCdpAndXpClassPlan(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return automaticWeldingServiceImpl.makeCdpAndXpClassPlan(dgMomComponentBatchOrderList);
    }


//    /**
//     * 管屏为维度下发派工 生成班计划
//     *
//     */
//    @PostMapping("/AutomaticWelding/makeCdpAndXpClassPlanByGP")
//    @ResponseBody
//    AjaxResult makeCdpAndXpClassPlanByGP(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList){
//        return automaticWeldingServiceImpl.makeCdpAndXpClassPlanByGP(dgMomComponentBatchOrderList);
//    }


    /**
     * 自动焊计划编制【下发AB,BC跨任务】，保存分配的班组和计划完成时间;操作管屏下的小屏和次大屏生成班计划（根据分批订单查找派工单，然后将派工单进行班计划操作）
     */

    @ApiOperation(value = " 自动焊计划编制【下发AB,BC跨任务】，保存分配的班组和计划完成时间;操作管屏下的小屏和次大屏生成班计划（根据分批订单查找派工单，然后将派工单进行班计划操作）")
    @PostMapping("/AutomaticWelding/updateComponentBatchOrderList/{kua}")
    @ResponseBody
    AjaxResult updateComponentBatchOrderList(@PathVariable("kua") String kua,
                                             @RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return automaticWeldingServiceImpl.updateComponentBatchOrderList(kua, dgMomComponentBatchOrderList);
    }


    /**
     * 自动焊计划编制【重发业务--下发AB,BC跨任务】，保存分配的班组和计划完成时间;操作管屏下的小屏和次大屏生成班计划（根据分批订单查找派工单，然后将派工单进行班计划操作）
     */
    @ApiOperation(value = "自动焊计划编制【重发业务--下发AB,BC跨任务】，保存分配的班组和计划完成时间;操作管屏下的小屏和次大屏生成班计划（根据分批订单查找派工单，然后将派工单进行班计划操作）")
    @PostMapping("/AutomaticWelding/updateComponentBatchOrderListBY/{kua}")
    @ResponseBody
    AjaxResult updateComponentBatchOrderListBY(@PathVariable("kua") String kua,
                                               @RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return automaticWeldingServiceImpl.updateComponentBatchOrderListBY(kua, dgMomComponentBatchOrderList);
    }


    /**
     * 管屏任务计划转跨,将BC跨的数据转成AB跨数据
     */
    @ApiOperation(value = "管屏任务计划转跨,将BC跨的数据转成AB跨数据")
    @PostMapping("/AutomaticWelding/automaticWeldingZk")
    @ResponseBody
    AjaxResult automaticWeldingZk(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return automaticWeldingServiceImpl.automaticWeldingZk(dgMomComponentBatchOrderList);
    }


    /**
     * 查询部件下的管屏订单，将次大屏和小屏按照层级一起展示
     */

    @ApiOperation(value = "查询部件下的管屏订单，将次大屏和小屏按照层级一起展示")
    @PostMapping("/AutomaticWelding/findGpAndCdpAndXpOrderList")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> findGpAndCdpAndXpOrderList(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.findGpAndCdpAndXpOrderList(dgmomscgl);
    }


    /**
     * 查询部件下管屏的分批订单，并把管屏下的次大屏和小屏一起展示；数据返回是按照管屏订单分组，添加子列表（次大屏和小屏）
     */
    @ApiOperation(value = "查询部件下管屏的分批订单，并把管屏下的次大屏和小屏一起展示；数据返回是按照管屏订单分组，添加子列表（次大屏和小屏）")
    @PostMapping("/AutomaticWelding/findGpAndCdpAndXpOrderListFZ")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> findGpAndCdpAndXpOrderListFZ(@RequestBody List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        return automaticWeldingServiceImpl.findGpAndCdpAndXpOrderListFZ(dgMomComponentBatchOrderList);
    }


    /**
     * 查询设备台账列表
     */
    @ApiOperation(value = "查询设备台账列表")
    @PostMapping("/AutomaticWelding/findSBTZ")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> findSBTZ(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return automaticWeldingServiceImpl.findSBTZ(dgMomComponentBatchOrder);
    }


    /**
     * 下发前的页面弹框展示【以次大屏为维度下发集控，操作有次大屏的自动焊任务，把任务下发给集控】
     */
    @ApiOperation(value = "下发前的页面弹框展示【以次大屏为维度下发集控，操作有次大屏的自动焊任务，把任务下发给集控】")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTask/{cztype}")
    @ResponseBody
    AjaxResult<Map<String, Object>> xfAutomaticWeldTask(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder, @PathVariable("cztype") Integer cztype) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTask(dgMomComponentBatchOrder, cztype);
    }


    /**
     * 集控下发统计，以部件订单为维度，统计AB跨已下发的管屏情况
     */
    @ApiOperation(value = "集控下发统计，以部件订单为维度，统计AB跨已下发的管屏情况")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult<List<DgMomScgl>> xfAutomaticWeldTaskList(@RequestBody DgMomScgl dgmomscgl,
                                                        @PathVariable("limitlength") Integer limitlength,
                                                        @PathVariable("startpage") Integer startpage) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskList(dgmomscgl, limitlength, startpage);
    }


    /**
     * 集控下发统计，以部件订单为维度，统计AB跨已下发的次大屏情况
     */
    @ApiOperation(value = "集控下发统计，以部件订单为维度，统计AB跨已下发的次大屏情况")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskCdpList")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> xfAutomaticWeldTaskCdpList(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskCdpList(dgmomscgl);
    }



    /**
     * 集控下发统计，以部件订单为维度，统计AB跨已下发的次大屏情况
     */
    @ApiOperation(value = "集控下发统计，以部件订单为维度，统计AB跨已下发的次大屏情况")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskCdpList_ZDH")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> xfAutomaticWeldTaskCdpList_ZDH(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskCdpList_ZDH(dgmomscgl);
    }


    /**
     * 查询分配到AB跨的小屏订单;
     */

    @ApiOperation(value = "查询分配到AB跨的小屏订单")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskXpList")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> xfAutomaticWeldTaskXpList(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskXpList(dgmomscgl);
    }




    /**
     * 查询分配到AB跨的小屏订单(没有次大屏的小屏)
     */

    @ApiOperation(value = "查询分配到AB跨的小屏订单(没有次大屏的小屏)")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskXpListNotCdp")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> xfAutomaticWeldTaskXpListNotCdp(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskXpListNotCdp(dgmomscgl);
    }



    /**
     * 查询分配到AB跨的小屏订单(没有次大屏的小屏)
     */

    @ApiOperation(value = "查询分配到AB跨的小屏订单(没有次大屏的小屏)")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskXpListNotCdp_ZDH")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> xfAutomaticWeldTaskXpListNotCdp_ZDH(@RequestBody DgMomScgl dgmomscgl) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskXpListNotCdp_ZDH(dgmomscgl);
    }




    /**
     * 自动焊任务下发【小屏为主，没有次大屏】
     */
    @ApiOperation(value = "自动焊任务下发【小屏为主，没有次大屏】")
    @PostMapping("/AutomaticWelding/xfAutomaticWeldTaskXp/{cztype}")
    @ResponseBody
    AjaxResult xfAutomaticWeldTaskXp(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder,
                                     @PathVariable("cztype") Integer cztype) {
        return automaticWeldingServiceImpl.xfAutomaticWeldTaskXp(dgMomComponentBatchOrder, cztype);
    }


    /**
     * 【有次大屏模块TAB】将有次大屏的小屏，按照材质，规格，长度，接长形式分组合并展示
     */
    @ApiOperation(value = "将有次大屏的小屏，按照材质，规格，长度，接长形式分组合并展示")
    @PostMapping("/AutomaticWelding/xpWlXq")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> xpWlXq(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return automaticWeldingServiceImpl.xpWlXq(dgMomComponentBatchOrder);
    }


    /**
     * 计算物理需求1【无次大屏模块TAB】将无次大屏的小屏，按照材质，规格，长度，接长形式分组合并展示,计算物理需求
     */
    @ApiOperation(value = "计算物理需求1【无次大屏模块TAB】将无次大屏的小屏，按照材质，规格，长度，接长形式分组合并展示,计算物理需求")
    @PostMapping("/AutomaticWelding/zxpWlXq")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> zxpWlXq(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return automaticWeldingServiceImpl.zxpWlXq(dgMomComponentBatchOrder);
    }


    /**
     * 计算物理需求2【无次大屏模块TAB】将无次大屏的小屏，按照材质，规格，长度，接长形式分组合并展示,计算物理需求
     */
    @ApiOperation(value = "计算物理需求2【无次大屏模块TAB】将无次大屏的小屏，按照材质，规格，长度，接长形式分组合并展示,计算物理需求")
    @PostMapping("/AutomaticWelding/zTxpWlXq")
    @ResponseBody
    AjaxResult<List<DgMomComponentBatchOrder>> zTxpWlXq(@RequestBody DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        return automaticWeldingServiceImpl.zTxpWlXq(dgMomComponentBatchOrder);
    }


}
