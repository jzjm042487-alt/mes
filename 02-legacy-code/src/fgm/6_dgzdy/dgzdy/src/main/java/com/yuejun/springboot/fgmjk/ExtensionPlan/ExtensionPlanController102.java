package com.yuejun.springboot.fgmjk.ExtensionPlan;

import com.yuejun.springboot.fgmjk.PartScheduling.DgMombjpcglcz;
import com.yuejun.springboot.fgmjk.RollingPlan.DgMomPartPlan;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class ExtensionPlanController102 {


    @Autowired
    private ExtensionPlanServiceImpl102 extensionPlanServiceImpl;


    /**
     * 接长计划任务查询
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan/findExtensionPlanList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findExtensionPlanList(@RequestBody ExtensionPlanInfo extensionPlanInfo,
                                     @PathVariable("limitlength") Integer limitlength,
                                     @PathVariable("startpage") Integer startpage) {
        return extensionPlanServiceImpl.findExtensionPlanList(extensionPlanInfo, limitlength, startpage);
    }


    /**
     * 产线变更
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan/updateMomproductionlines/{id}/{momproductionlinesid}")
    @ResponseBody
    AjaxResult updateMomproductionlines(@PathVariable("id") String id,
                                     @PathVariable("momproductionlinesid") String momproductionlinesid) {
        return extensionPlanServiceImpl.updateMomproductionlines(id,momproductionlinesid);
    }




    /**
     * 拼法明细查询
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan/findExtensionPlanDetailList")
    @ResponseBody
    AjaxResult findExtensionPlanDetailList(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findExtensionPlanDetailList(extensionPlanInfo);
    }


    /**
     * 根据拼法ID,查询拼法明细；
     */
    @PostMapping("/ExtensionPlan/findPfMxListByID")
    @ResponseBody
    AjaxResult findPfMxListByID(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findPfMxListByID(extensionPlanInfo);
    }


    /**
     * 接长计划报工;
     */
    @PostMapping("/ExtensionPlan/extensionPlanReportWork")
    @ResponseBody
    AjaxResult extensionPlanReportWork(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.extensionPlanReportWork(extensionPlanInfo);
    }





    /**
     *
     * 接长计划虚拟报工;
     *
     */
    @PostMapping("/ExtensionPlan/extensionPlanReportWorkXn")
    @ResponseBody
    AjaxResult extensionPlanReportWorkXn(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.extensionPlanReportWorkXn(extensionPlanInfo);
    }









    /**
     * 接长计划报工;
     * 补报
     */
    @PostMapping("/ExtensionPlan/extensionPlanReportWorkBB")
    @ResponseBody
    AjaxResult extensionPlanReportWorkBB(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.extensionPlanReportWorkBB(extensionPlanInfo);
    }


    /**
     * 查询产线信息
     * (下拉框)
     */
    @PostMapping("/ExtensionPlan/findProductionLineInfoList")
    @ResponseBody
    AjaxResult findProductionLineInfoList(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findProductionLineInfoList(extensionPlanInfo);
    }


    /**
     *
     * 自动组焊线任务（SCADA上位机）
     * 查询接长任务列表
     */
    @PostMapping("/ExtensionPlan/findExtensionPlanListToScada")
    @ResponseBody
    AjaxResult findExtensionPlanListToScada(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.findExtensionPlanListToScada(extensionPlanInfo);
    }


    /**
     *
     * 自动组焊线任务（SCADA上位机） 机焊任务报工
     * 机焊任务报工
     * 102
     *
     */
    @PostMapping("/ExtensionPlan/scadaReportWorkToMom")
    @ResponseBody
    AjaxResult scadaReportWorkToMom(@RequestBody ScadaReportWorkToMom scadareportworktomom) {
        return extensionPlanServiceImpl.scadaReportWorkToMom(scadareportworktomom);
    }



    /**
     * MOM系统录入信息进行补报发起操作
     * 102机焊任务报工(补报转发操作)
     */
    @PostMapping("/ExtensionPlan/scadaReportWorkToMomBb")
    @ResponseBody
    AjaxResult scadaReportWorkToMomBb(@RequestBody ScadaReportWorkToMom scadareportworktomom) {
        return extensionPlanServiceImpl.scadaReportWorkToMomBb(scadareportworktomom);
    }







    /**
     *
     * 自动组焊线任务（SCADA上位机） 机焊任务报工------撤回
     * 机焊任务报工------撤回
     * 102
     * 根据在制品ID
     *
     */
    @PostMapping("/ExtensionPlan/scadaReportWorkToMomCancel")
    @ResponseBody
    AjaxResult scadaReportWorkToMomCancel(@RequestBody ScadaReportWorkToMom scadareportworktomom) {
        return extensionPlanServiceImpl.scadaReportWorkToMomCancel(scadareportworktomom);
    }









    /**
     * ==============================================================================
     * 接长计划任务查询--接口下发
     * @param
     * @param
     * @return
     */
    @PostMapping("/ExtensionPlan/findExtensionPlanListWXF")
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
    @PostMapping("/ExtensionPlan/xfExtensionPlanListWXF")
    @ResponseBody
    AjaxResult xfExtensionPlanListWXF(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.xfExtensionPlanListWXF(extensionPlanInfo);
    }



    /**
     * 查询接长计划排产记录
     */
    @PostMapping("/ExtensionPlan/findExtensionPlanSchedulingJL/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findExtensionPlanSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage){
        return extensionPlanServiceImpl.findExtensionPlanSchedulingJL(dgMombjpcglcz,limitlength,startpage);
    }



    /**
     * 校验是否需要扫码上料
     */
    @PostMapping("/ExtensionPlan/checkScanCodeToLoadMaterial")
    @ResponseBody
    AjaxResult checkScanCodeToLoadMaterial(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.checkScanCodeToLoadMaterial(extensionPlanInfo);
    }

    /**
     * 扫码上料
     * 可扫头码，或者未码
     * 逻辑判断，能否上料
     */
    @PostMapping("/ExtensionPlan/scanCodeToLoadMaterial")
    @ResponseBody
    AjaxResult scanCodeToLoadMaterial(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.scanCodeToLoadMaterial(extensionPlanInfo);
    }


    /**
     * 扫码上料
     * 可扫头码，或者未码
     * 强制上料
     */
    @PostMapping("/ExtensionPlan/qZscanCodeToLoadMaterial")
    @ResponseBody
    AjaxResult qZscanCodeToLoadMaterial(@RequestBody ExtensionPlanInfo extensionPlanInfo) {
        return extensionPlanServiceImpl.qZscanCodeToLoadMaterial(extensionPlanInfo);
    }



    /**
     * 扫码上料
     * 可扫头码，或者未码
     * 根据条码，查询相关在制品信息;
     */
    @PostMapping("/ExtensionPlan/findZzpInfoByCode/{allCode}")
    @ResponseBody
    AjaxResult findZzpInfoByCode(@PathVariable("allCode") String allCode) {
        return extensionPlanServiceImpl.findZzpInfoByCode(allCode);
    }




    /**
     *
     * 请求剥标机,获取头尾码
     *
     */
    @PostMapping("/ExtensionPlan/getHeadAndTailCode/{lineId}")
    @ResponseBody
    AjaxResult getHeadAndTailCode(@PathVariable("lineId") String lineId) {
        return extensionPlanServiceImpl.getHeadAndTailCode(lineId);
    }



    //========================================103======================================================
    /**
     *
     * 自动组焊线任务（SCADA上位机）
     * 机焊任务报工
     * 103
     *
     */
    @PostMapping("/ExtensionPlan/scadaReportWorkToMom103")
    @ResponseBody
    AjaxResult scadaReportWorkToMom103(@RequestBody ScadaReportWorkToMom scadareportworktomom) {
        return extensionPlanServiceImpl.scadaReportWorkToMom103(scadareportworktomom);
    }




    /**
     *
     * 根据工号，部件号
     * 查询部件临改信息
     *
     */
    @PostMapping("/ExtensionPlan/findBjLgInfo")
    @ResponseBody
    AjaxResult findBjLgInfo(@RequestBody DgMomPartPlan dgmompartplan) {
        return extensionPlanServiceImpl.findBjLgInfo(dgmompartplan);
    }




    /**
     *
     * 根据接长计划id,查询在制品信息
     *
     */
    @PostMapping("/ExtensionPlan/findZzpInfo/{id}")
    @ResponseBody
    AjaxResult findZzpInfo(@PathVariable("id") String id) {
        return extensionPlanServiceImpl.findZzpInfo(id);
    }















}

