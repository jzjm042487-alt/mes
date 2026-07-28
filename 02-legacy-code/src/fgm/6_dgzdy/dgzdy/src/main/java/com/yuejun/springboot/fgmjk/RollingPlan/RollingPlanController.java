package com.yuejun.springboot.fgmjk.RollingPlan;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 滚动计划
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class RollingPlanController {

    @Autowired
    private RollingPlanServiceImpl rollingPlanServiceImpl;


    /**
     * 查询部件计划
     * @param dgMomPartPlan
     * @return
     */
    @PostMapping("/RollingPlan/findPartPlanList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findPartPlanList(@RequestBody DgMomPartPlan dgMomPartPlan,
                                @PathVariable("limitlength") Integer limitlength,
                                @PathVariable("startpage") Integer startpage){
        return rollingPlanServiceImpl.findPartPlanList(dgMomPartPlan,limitlength,startpage);
    }


    /**
     * 区域管理
     * @param dgMomQygl
     * @return
     */
    @PostMapping("/RollingPlan/findAreaList")
    @ResponseBody
    AjaxResult findAreaList(@RequestBody DgMomQygl dgMomQygl){
        return rollingPlanServiceImpl.findAreaList(dgMomQygl);
    }



    /**
     * 提交部件计划数据,按照滚动计划的月度处理
     * @param dgMomPartPlanList
     * @return
     */
    @PostMapping("/RollingPlan/handlePartPlanList")
    @ResponseBody
    AjaxResult handlePartPlanList(@RequestBody List<DgMomPartPlan> dgMomPartPlanList){
        return rollingPlanServiceImpl.handlePartPlanList(dgMomPartPlanList);
    }



    /**
     * 计划选择
     * 查询部件计划
     * @param dgMomPartPlan
     * @return
     */
    @PostMapping("/RollingPlan/findPartPlanListXZ")
    @ResponseBody
    AjaxResult findPartPlanList(@RequestBody DgMomPartPlan dgMomPartPlan){
        return rollingPlanServiceImpl.findPartPlanListXZ(dgMomPartPlan);
    }


    /**
     * 提交部件计划数据,保存操作
     * 提交部件计划数据,按照滚动计划的月度处理
     * @param dgMomPartPlanList
     * @return
     */
    @PostMapping("/RollingPlan/handleSavePartPlanList")
    @ResponseBody
    AjaxResult handleSavePartPlanList(@RequestBody List<DgMomPartPlan> dgMomPartPlanList){
        return rollingPlanServiceImpl.handleSavePartPlanList(dgMomPartPlanList);
    }


    /**
     * 查询工号;
     */
    @PostMapping("/RollingPlan/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody DgMomPartPlan dgMomPartPlan){
        return rollingPlanServiceImpl.queryJobNumber(dgMomPartPlan);
    }




    /**
     * 查询部件号;
     */
    @PostMapping("/RollingPlan/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody DgMomPartPlan dgMomPartPlan){
        return rollingPlanServiceImpl.queryPartNumber(dgMomPartPlan);
    }





    /**
     * 校验产能
     * 计算各个任务的产能
     */
    @PostMapping("/RollingPlan/checkCapacity")
    @ResponseBody
    AjaxResult checkCapacity(@RequestBody List<DgMomPartPlan> dgMomPartPlanList){
        return rollingPlanServiceImpl.checkCapacity(dgMomPartPlanList);
    }


    /**
     * 校验产能
     * 查询表头
     */
    @PostMapping("/RollingPlan/checkCapacityTableHander")
    @ResponseBody
    AjaxResult checkCapacityTableHander(@RequestBody List<DgMomPartPlan> dgMomPartPlanList){
        return rollingPlanServiceImpl.checkCapacityTableHander(dgMomPartPlanList);
    }







}
