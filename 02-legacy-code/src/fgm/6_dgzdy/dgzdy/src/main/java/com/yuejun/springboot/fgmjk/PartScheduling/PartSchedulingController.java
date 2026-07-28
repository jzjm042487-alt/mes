package com.yuejun.springboot.fgmjk.PartScheduling;

import com.yuejun.springboot.fgmjk.layoutApprove.LayoutApprove;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * APS部件排产
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class PartSchedulingController {

    @Autowired
    private PartSchedulingServiceImpl partSchedulingServiceImpl;



    /**
     *
     * 查询工号;
     */
    @PostMapping("/PartScheduling/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove){
        return partSchedulingServiceImpl.queryJobNumber(layoutApprove);
    }

    /**
     *
     * 查询部件号;
     */
    @PostMapping("/PartScheduling/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove){
        return partSchedulingServiceImpl.queryPartNumber(layoutApprove);
    }

    /**
     * 查询部件计划；
     */
    @PostMapping("/PartScheduling/findPartPlanList")
    @ResponseBody
    AjaxResult findPartPlanList(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo){
        return partSchedulingServiceImpl.findPartPlanList(dgMomPartPlanInfo);
    }


    /**
     * 部件下发排产系统;
     * 排产保存；
     */
    @PostMapping("/PartScheduling/savePartPlanProductionScheduling")
    @ResponseBody
    AjaxResult savePartPlanProductionScheduling(@RequestBody DgMomPartPlanPlus dgMomPartPlanPlus){
        return partSchedulingServiceImpl.savePartPlanProductionScheduling(dgMomPartPlanPlus);
    }

    /**
     * 部件下发排产系统;
     * 排产重发；
     */
    @PostMapping("/PartScheduling/retransmissionPartPlanProductionScheduling")
    @ResponseBody
    AjaxResult retransmissionPartPlanProductionScheduling(@RequestBody DgMomPartPlanPlus dgMomPartPlanPlus){
        return partSchedulingServiceImpl.retransmissionPartPlanProductionScheduling(dgMomPartPlanPlus);
    }


    /**
     * 部件下发排产系统;
     * 排产撤回；
     */
    @PostMapping("/PartScheduling/revocationPartPlanProductionScheduling")
    @ResponseBody
    AjaxResult revocationPartPlanProductionScheduling(@RequestBody DgMomPartPlanPlus dgMomPartPlanPlus){
        return partSchedulingServiceImpl.revocationPartPlanProductionScheduling(dgMomPartPlanPlus);
    }



    /**
     * 查询排产记录
     */
    @PostMapping("/PartScheduling/findPartPlanProductionSchedulingJL/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findPartPlanProductionSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage){
        return partSchedulingServiceImpl.findPartPlanProductionSchedulingJL(dgMombjpcglcz,limitlength,startpage);
    }


    /**
     * 组装数据
     * 请求集控系统接口
     * 自动备料线
     */
    @PostMapping("/PartScheduling/momToJKPostProductionPlanBLX")
    @ResponseBody
    AjaxResult momToJKPostProductionPlanBLX(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo){
        return partSchedulingServiceImpl.momToJKPostProductionPlanBLX(dgMomPartPlanInfo);
    }



    /**
     * 查询产线信息
     * 102
     */
    @PostMapping("/PartScheduling/findLineManagement")
    @ResponseBody
    AjaxResult findLineManagement(@RequestBody DgMomLineManagement dgmomlinemanagement){
        return partSchedulingServiceImpl.findLineManagement(dgmomlinemanagement);
    }


    /**
     * 查看排产的参数和结果
     * 102
     */
    @PostMapping("/PartScheduling/findPartSchedulingParamterAndResult")
    @ResponseBody
    AjaxResult findPartSchedulingParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz){
        return partSchedulingServiceImpl.findPartSchedulingParamterAndResult(dgMombjpcglcz);
    }




    /**
     * ============102============================
     * 查询弯管任务
     */
    @PostMapping("/PartScheduling/findBendingPlanToScada")
    @ResponseBody
    AjaxResult findBendingPlanToScada(@RequestBody DgMomLljjjhglwgjh dgmomlljjjhglwgjh){
        return partSchedulingServiceImpl.findBendingPlanToScada(dgmomlljjjhglwgjh);
    }



    /**
     * 102============================
     * 弯管任务
     * 弯管计划下发（SCADA）
     */
    @PostMapping("/PartScheduling/bendingPlanToScada/{kua}")
    @ResponseBody
    AjaxResult bendingPlanToScada(@RequestBody DgMomLljjjhglwgjh dgmomlljjjhglwgjh,@PathVariable("kua") Integer kua){
        return partSchedulingServiceImpl.bendingPlanToScada(dgmomlljjjhglwgjh,kua);
    }








}
