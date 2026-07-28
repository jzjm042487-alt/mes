package com.yuejun.springboot.fgmjk.ExtensionPlan103;

import com.yuejun.springboot.fgmjk.PartScheduling.DgMombjpcglcz;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class ExtensionPlanController {


    @Autowired
    private ExtensionPlanServiceImpl extensionPlanServiceImpl;


    /**
     *
     * 接长计划任务查询
     * @param
     * @param
     * @return
     *
     */
    @PostMapping("/ExtensionPlan103/findExtensionPlanList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findExtensionPlanList(@RequestBody ExtensionPlanInfo extensionPlanInfo,
                                     @PathVariable("limitlength") Integer limitlength,
                                     @PathVariable("startpage") Integer startpage) {
        return extensionPlanServiceImpl.findExtensionPlanList(extensionPlanInfo, limitlength, startpage);
    }


    /**
     * 拼法明细查询
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan103/findExtensionPlanDetailList")
    @ResponseBody
    AjaxResult findExtensionPlanDetailList(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findExtensionPlanDetailList(extensionPlanInfo);
    }


    /**
     * 根据拼法ID,查询拼法明细；
     */
    @PostMapping("/ExtensionPlan103/findPfMxListByID")
    @ResponseBody
    AjaxResult findPfMxListByID(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findPfMxListByID(extensionPlanInfo);
    }


    /**
     * 接长计划报工;
     */
    @PostMapping("/ExtensionPlan103/extensionPlanReportWork")
    @ResponseBody
    AjaxResult extensionPlanReportWork(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.extensionPlanReportWork(extensionPlanInfo);
    }


    /**
     * 查询产线信息
     * (下拉框)
     */
    @PostMapping("/ExtensionPlan103/findProductionLineInfoList")
    @ResponseBody
    AjaxResult findProductionLineInfoList(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findProductionLineInfoList(extensionPlanInfo);
    }


    /**
     *
     * 自动组焊线任务（SCADA上位机）
     * 查询接长任务列表
     */
    @PostMapping("/ExtensionPlan103/findExtensionPlanListToScada")
    @ResponseBody
    AjaxResult findExtensionPlanListToScada(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findExtensionPlanListToScada(extensionPlanInfo);
    }


//    /**
//     * 自动组焊线任务（SCADA上位机）
//     * 机焊任务报工
//     */
//    @PostMapping("/ExtensionPlan103/scadaReportWorkToMom")
//    @ResponseBody
//    AjaxResult scadaReportWorkToMom(@RequestBody ScadaReportWorkToMom scadareportworktomom) {
//        return extensionPlanServiceImpl.scadaReportWorkToMom(scadareportworktomom);
//    }




    /**
     * ==============================================================================
     * 接长计划任务查询--接口下发
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan103/findExtensionPlanListWXF")
    @ResponseBody
    AjaxResult findExtensionPlanListWXF(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findExtensionPlanListWXF(extensionPlanInfo);
    }


    /**
     * ==============================================================================
     * 接长计划下发-接口下发
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan103/xfExtensionPlanListWXF")
    @ResponseBody
    AjaxResult xfExtensionPlanListWXF(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.xfExtensionPlanListWXF(extensionPlanInfo);
    }


    /**
     * 查询接长计划排产记录
     */
    @PostMapping("/ExtensionPlan103/findExtensionPlanSchedulingJL/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findExtensionPlanSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage){
        return extensionPlanServiceImpl.findExtensionPlanSchedulingJL(dgMombjpcglcz,limitlength,startpage);
    }



    /**
     * 条码查询
     */
    @PostMapping("/ExtensionPlan103/findCodeInfo")
    @ResponseBody
    AjaxResult findCodeInfo(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findCodeInfo(extensionPlanInfo);
    }



}
