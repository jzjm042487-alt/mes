package com.yuejun.springboot.fgmjk.FixedWelding2;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")

public class FixedWelding2Controller {

    @Autowired
    private FixedWelding2ServiceImpl fixedWeldingServiceImpl;


    /**
     * 查询工号
     */
    @PostMapping("/FixedWelding2/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryJobNumber(dgMomDispatchorder);
    }


    /**
     * 查询部件号
     */
    @PostMapping("/FixedWelding2/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryPartNumber(dgMomDispatchorder);
    }


    /**
     * 根据工号和部件号，查询零件清单列表；
     */
    @PostMapping("/FixedWelding2/queryComponentNumber")
    @ResponseBody
    AjaxResult queryComponentNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryComponentNumber(dgMomDispatchorder);
    }


    /**
     * 管圈
     * 根据工号和部件号，查询零件清单列表；
     */
    @PostMapping("/FixedWelding2/queryGqComponentNumber")
    @ResponseBody
    AjaxResult queryGqComponentNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryGqComponentNumber(dgMomDispatchorder);
    }



    /**
     * 确认
     * 管圈顺序
     *
     */
    @PostMapping("/FixedWelding2/qrGqComponentXH")
    @ResponseBody
    AjaxResult qrGqComponentXH(@RequestBody DgMomDispatchorder dgmomdispatchorder){
        return fixedWeldingServiceImpl.qrGqComponentXH(dgmomdispatchorder);
    }



    /**
     * 查询，材质，外径，壁厚；
     */
    @PostMapping("/FixedWelding2/queryComponentInfo")
    @ResponseBody
    AjaxResult queryComponentInfo(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryComponentInfo(dgMomDispatchorder);
    }



    /**
     * 查询焊接工序
     */
    @PostMapping("/FixedWelding2/queryWeldingProcedure")
    @ResponseBody
    AjaxResult queryWeldingProcedure(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryWeldingProcedure(dgMomDispatchorder);
    }


    /**
     * 保存焊接任务
     */
    @PostMapping("/FixedWelding2/saveWeldingTask")
    @ResponseBody
    AjaxResult saveWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList){
        return fixedWeldingServiceImpl.saveWeldingTask(dgMomDispatchorderList);
    }



    /**
     * 焊接任务编辑保存
     */
    @PostMapping("/FixedWelding2/editSaveWeldingTask")
    @ResponseBody
    AjaxResult editSaveWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList){
        return fixedWeldingServiceImpl.editSaveWeldingTask(dgMomDispatchorderList);
    }



    /**
     * 查询焊接任务列表
     */
    @PostMapping("/FixedWelding2/findWeldingTaskList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findWeldingTaskList(@RequestBody DgMomDispatchorder dgMomDispatchorder,
                                   @PathVariable("limitlength") Integer limitlength,
                                   @PathVariable("startpage") Integer startpage){
        return fixedWeldingServiceImpl.findWeldingTaskList(dgMomDispatchorder,limitlength,startpage);
    }


    /**
     *  审核操作
     */
    @PostMapping("/FixedWelding2/checkWeldingTask")
    @ResponseBody
    AjaxResult checkWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList){
        return fixedWeldingServiceImpl.checkWeldingTask(dgMomDispatchorderList);
    }


    /**
     *  查询焊接工步及每个工步已报工量;
     */
    @PostMapping("/FixedWelding2/findWeldingWorkStep")
    @ResponseBody
    AjaxResult findWeldingWorkStep(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.findWeldingWorkStep(dgMomDispatchorder);
    }


    /**
     *  固定焊报工
     */
    @PostMapping("/FixedWelding2/weldingTaskReport")
    @ResponseBody
    AjaxResult weldingTaskReport(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.weldingTaskReport(dgMomDispatchorder);
    }


    /**
     * 报工明细查询
     */
    @PostMapping("/FixedWelding2/weldingTaskReportRecords")
    @ResponseBody
    AjaxResult weldingTaskReportRecords(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.weldingTaskReportRecords(dgMomDispatchorder);
    }


    /**
     * 获取下一次报工的起始编号
     */
    @PostMapping("/FixedWelding2/getNextWeldingStartNumber")
    @ResponseBody
    AjaxResult getNextWeldingStartNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.getNextWeldingStartNumber(dgMomDispatchorder);
    }


    /**
     * 确认
     * 1返修
     * 2撤回
     */
    @PostMapping("/FixedWelding2/weldingTaskRepairReport/{cztype}")
    @ResponseBody
    AjaxResult weldingTaskRepairReport(@RequestBody List<DgMomBgRecords> dgMomBgRecordsList,@PathVariable("cztype") Integer cztype){
        return fixedWeldingServiceImpl.weldingTaskRepairReport(dgMomBgRecordsList,cztype);
    }


    /**
     * 查看记录
     * 1返修
     * 2撤回
     */
    @PostMapping("/FixedWelding2/findRepairReportRecords/{cztype}")
    @ResponseBody
    AjaxResult findRepairReportRecords(@RequestBody DgMomBgRecords dgMomBgRecords,@PathVariable("cztype") Integer cztype){
        return fixedWeldingServiceImpl.findRepairReportRecords(dgMomBgRecords,cztype);
    }


    /**
     * 撤销(焊缝任务)
     */
    @PostMapping("/FixedWelding2/deleteWeldingTask")
    @ResponseBody
    AjaxResult deleteWeldingTask(@RequestBody DgMomDispatchorder gMomDispatchorder){
        return fixedWeldingServiceImpl.deleteWeldingTask(gMomDispatchorder);
    }


    /**
     * 查询工段计划
     */
    @PostMapping("/FixedWelding2/findGdPlanList")
    @ResponseBody
    AjaxResult findGdPlanList(@RequestBody DgMomGdPlan dgMomGdPlan){
        return fixedWeldingServiceImpl.findGdPlanList(dgMomGdPlan);
    }


    /**
     * 固定焊任务查看;(以部件为维度,任务合并查看)
     * 分页
     */
    @PostMapping("/FixedWelding2/findGdhPlanList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findGdhPlanList(@RequestBody DgMomGdPlan dgMomGdPlan,
                               @PathVariable("limitlength") Integer limitlength,
                               @PathVariable("startpage") Integer startpage){
        return fixedWeldingServiceImpl.findGdhPlanList(dgMomGdPlan,limitlength,startpage);
    }



    /**
     * 固定焊任务查看;(以部件为维度,任务分开查看)
     * 分页
     */
    @PostMapping("/FixedWelding2/findGdhPlanList222/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findGdhPlanList222(@RequestBody DgMomGdPlan dgMomGdPlan,
                                  @PathVariable("limitlength") Integer limitlength,
                                  @PathVariable("startpage") Integer startpage){
        return fixedWeldingServiceImpl.findGdhPlanList222(dgMomGdPlan,limitlength,startpage);
    }



    /**
     * 固定焊任务查看;(以工号为维度)
     * 分页
     */
    @PostMapping("/FixedWelding2/findGdhPlanList333/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findGdhPlanList333(@RequestBody DgMomGdPlan dgMomGdPlan, @PathVariable("limitlength") Integer limitlength,
                                  @PathVariable("startpage") Integer startpage){
        return fixedWeldingServiceImpl.findGdhPlanList333(dgMomGdPlan,limitlength,startpage);
    }


    /**
     * 工段计划焊口数新增
     */
    @PostMapping("/FixedWelding2/addHkTask/{id}")
    @ResponseBody
    AjaxResult addHkTask(@PathVariable("id") String id){
        return fixedWeldingServiceImpl.addHkTask(id);
    }




    /**
     * 查询总对接焊口数
     */
    @PostMapping("/FixedWelding2/queryTotalButtWelds")
    @ResponseBody
    AjaxResult queryTotalButtWelds(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryTotalButtWelds(dgMomDispatchorder);
    }







}
