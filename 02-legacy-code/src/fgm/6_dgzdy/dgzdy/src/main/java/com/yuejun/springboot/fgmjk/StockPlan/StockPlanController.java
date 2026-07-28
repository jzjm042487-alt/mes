package com.yuejun.springboot.fgmjk.StockPlan;

import com.yuejun.springboot.fgmjk.layoutApprove.LayoutApprove;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMomPartPlanInfo;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMombjpcglcz;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * 集控系统接口
 * 自动备料线
 */
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class StockPlanController {

    //===========================================================102====================================================
    //===========================================================102====================================================

    @Autowired
    private StockPlanServiceImpl stockPlanServiceImpl;




    /**
     *
     * 查询工号;
     */
    @PostMapping("/StockPlan/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove){
        return stockPlanServiceImpl.queryJobNumber(layoutApprove);
    }


    /**
     *
     * 查询部件号;
     */
    @PostMapping("/StockPlan/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove){
        return stockPlanServiceImpl.queryPartNumber(layoutApprove);
    }

    /**
     * 102产线查询；
     */
    @PostMapping("/StockPlan/queryLineManagementList")
    @ResponseBody
    AjaxResult queryLineManagementList(@RequestBody LayoutApprove layoutApprove){
        return stockPlanServiceImpl.queryLineManagementList(layoutApprove);
    }


    /**
     * 查询备料产线排料数据
     */
    @PostMapping("/StockPlan/queryPartSchedulingDate")
    @ResponseBody
    AjaxResult queryPartSchedulingDate(@RequestBody LayoutApprove layoutApprove){
        return stockPlanServiceImpl.queryPartSchedulingDate(layoutApprove);
    }

    /**
     *  组装数据
     *  102
     *  自动备料线:请求集控系统接口
     */
    @PostMapping("/StockPlan/momToJKPostProductionPlanBLX")
    @ResponseBody
    AjaxResult momToJKPostProductionPlanBLX(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo){
        return stockPlanServiceImpl.momToJKPostProductionPlanBLX(dgMomPartPlanInfo);
    }


    /**
     * 查询排产记录
     */
    @PostMapping("/StockPlan/findPartPlanProductionSchedulingJL/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findPartPlanProductionSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage){
        return stockPlanServiceImpl.findPartPlanProductionSchedulingJL(dgMombjpcglcz,limitlength,startpage);
    }

    
    /**
     * 查询排产记录
     */
    @PostMapping("/StockPlan/findPartPlanProductionSchedulingJL103/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findPartPlanProductionSchedulingJL103(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage){
        return stockPlanServiceImpl.findPartPlanProductionSchedulingJL103(dgMombjpcglcz,limitlength,startpage);
    }


    /**
     * 查看排产的参数和结果
     * 102
     */
    @PostMapping("/StockPlan/findPartSchedulingParamterAndResult")
    @ResponseBody
    AjaxResult findPartSchedulingParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz){
        return stockPlanServiceImpl.findPartSchedulingParamterAndResult(dgMombjpcglcz);
    }


    //===========================================================102====================================================
    //===========================================================102====================================================


    //------------------------------------------------------------------------------------------------------------------


    /**
     *   组装数据   103  自动备料线:请求集控系统接口
     */
    @PostMapping("/StockPlan/momToJKPostProductionPlanBLX103")
    @ResponseBody
    AjaxResult momToJKPostProductionPlanBLX103(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo){
        return stockPlanServiceImpl.momToJKPostProductionPlanBLX103(dgMomPartPlanInfo);
    }



    /**
     * 103  自动备料线:撤回操作
     */
    @PostMapping("/StockPlan/momStockPreparationRevocation103")
    @ResponseBody
    AjaxResult momStockPreparationRevocation103(@RequestBody DgMomPartPlanInfo dgMomPartPlanInfo){
        return stockPlanServiceImpl.momStockPreparationRevocation103(dgMomPartPlanInfo);
    }



    /**
     * 查询排产记录
     * =======================================102===================================
     * 弯管任务
     */
    @PostMapping("/StockPlan/findBendingPlanSchedulingJL/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findBendingPlanSchedulingJL(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                  @PathVariable("limitlength") Integer limitlength,
                                                  @PathVariable("startpage") Integer startpage){
        return stockPlanServiceImpl.findBendingPlanSchedulingJL(dgMombjpcglcz,limitlength,startpage);
    }




    /**
     * 查看排产的参数和结果
     * =======================================102===================================
     * 弯管任务
     */
    @PostMapping("/StockPlan/findBendingPlanSchedulingParamterAndResult")
    @ResponseBody
    AjaxResult findBendingPlanSchedulingParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz){
        return stockPlanServiceImpl.findBendingPlanSchedulingParamterAndResult(dgMombjpcglcz);
    }




    /**
     * 查询排产记录(自动焊)
     * 103
     */
    @PostMapping("/StockPlan/findZDHProductionSchedulingJL103/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findZDHProductionSchedulingJL103(@RequestBody DgMombjpcglcz dgMombjpcglcz,
                                                     @PathVariable("limitlength") Integer limitlength,
                                                     @PathVariable("startpage") Integer startpage){
        return stockPlanServiceImpl.findZDHProductionSchedulingJL103(dgMombjpcglcz,limitlength,startpage);
    }


    /**
     * 查看排产的参数和结果(自动焊)
     * 103
     */
    @PostMapping("/StockPlan/findZDHParamterAndResult")
    @ResponseBody
    AjaxResult findZDHParamterAndResult(@RequestBody DgMombjpcglcz dgMombjpcglcz){
        return stockPlanServiceImpl.findZDHParamterAndResult(dgMombjpcglcz);
    }


    /**
     *
     * 根据工号，部件号，查询部件计划，及部件焊口的详细信息
     */
    @PostMapping("/StockPlan/queryPartHKData")
    @ResponseBody
    AjaxResult queryPartHKData(@RequestBody LayoutApprove layoutApprove){
        return stockPlanServiceImpl.queryPartHKData(layoutApprove);
    }




}
