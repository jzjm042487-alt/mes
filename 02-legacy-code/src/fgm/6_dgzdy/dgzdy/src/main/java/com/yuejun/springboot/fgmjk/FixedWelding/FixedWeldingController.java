package com.yuejun.springboot.fgmjk.FixedWelding;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")

public class FixedWeldingController {

    @Autowired
    private FixedWeldingServiceImpl fixedWeldingServiceImpl;


    /**
     * 查询工号
     */
    @PostMapping("/FixedWelding/queryJobNumber")
    @ResponseBody
    AjaxResult queryJobNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryJobNumber(dgMomDispatchorder);
    }


    /**
     * 查询部件号
     */
    @PostMapping("/FixedWelding/queryPartNumber")
    @ResponseBody
    AjaxResult queryPartNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryPartNumber(dgMomDispatchorder);
    }


    /**
     * 根据工号和部件号，查询零件清单列表；
     */
    @PostMapping("/FixedWelding/queryComponentNumber")
    @ResponseBody
    AjaxResult queryComponentNumber(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryComponentNumber(dgMomDispatchorder);
    }

    /**
     * 查询，材质，外径，壁厚；
     */
    @PostMapping("/FixedWelding/queryComponentInfo")
    @ResponseBody
    AjaxResult queryComponentInfo(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryComponentInfo(dgMomDispatchorder);
    }



    /**
     * 查询焊接工序
     */
    @PostMapping("/FixedWelding/queryWeldingProcedure")
    @ResponseBody
    AjaxResult queryWeldingProcedure(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.queryWeldingProcedure(dgMomDispatchorder);
    }


    /**
     * 保存焊接任务
     */
    @PostMapping("/FixedWelding/saveWeldingTask")
    @ResponseBody
    AjaxResult saveWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList){
        return fixedWeldingServiceImpl.saveWeldingTask(dgMomDispatchorderList);
    }

    /**
     * 焊接任务编辑保存
     */
    @PostMapping("/FixedWelding/editSaveWeldingTask")
    @ResponseBody
    AjaxResult editSaveWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList){
        return fixedWeldingServiceImpl.editSaveWeldingTask(dgMomDispatchorderList);
    }



    /**
     * 查询焊接任务列表
     */
    @PostMapping("/FixedWelding/findWeldingTaskList/{limitlength}/{startpage}")
    @ResponseBody
    AjaxResult findWeldingTaskList(@RequestBody DgMomDispatchorder dgMomDispatchorder,
                                   @PathVariable("limitlength") Integer limitlength,
                                   @PathVariable("startpage") Integer startpage){
        return fixedWeldingServiceImpl.findWeldingTaskList(dgMomDispatchorder,limitlength,startpage);
    }


    /**
     *  审核操作
     */
    @PostMapping("/FixedWelding/checkWeldingTask")
    @ResponseBody
    AjaxResult checkWeldingTask(@RequestBody List<DgMomDispatchorder> dgMomDispatchorderList){
        return fixedWeldingServiceImpl.checkWeldingTask(dgMomDispatchorderList);
    }


    /**
     *  查询焊接工步及每个工步已报工量;
     */
    @PostMapping("/FixedWelding/findWeldingWorkStep")
    @ResponseBody
    AjaxResult findWeldingWorkStep(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.findWeldingWorkStep(dgMomDispatchorder);
    }


    /**
     *  固定焊报工
     */
    @PostMapping("/FixedWelding/weldingTaskReport")
    @ResponseBody
    AjaxResult weldingTaskReport(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.weldingTaskReport(dgMomDispatchorder);
    }


    /**
     * 报工明细查询
     */
    @PostMapping("/FixedWelding/weldingTaskReportRecords")
    @ResponseBody
    AjaxResult weldingTaskReportRecords(@RequestBody DgMomDispatchorder dgMomDispatchorder){
        return fixedWeldingServiceImpl.weldingTaskReportRecords(dgMomDispatchorder);
    }



    /**
     * 确认返修报工
     */
    @PostMapping("/FixedWelding/weldingTaskRepairReport")
    @ResponseBody
    AjaxResult weldingTaskRepairReport(@RequestBody List<DgMomBgRecords> dgMomBgRecordsList){
        return fixedWeldingServiceImpl.weldingTaskRepairReport(dgMomBgRecordsList);
    }


    /**
     * 查看返修报工记录
     */
    @PostMapping("/FixedWelding/findRepairReportRecords")
    @ResponseBody
    AjaxResult findRepairReportRecords(@RequestBody DgMomBgRecords dgMomBgRecords){
        return fixedWeldingServiceImpl.findRepairReportRecords(dgMomBgRecords);
    }


    /**
     * 撤销(焊缝任务)
     */
    @PostMapping("/FixedWelding/deleteWeldingTask")
    @ResponseBody
    AjaxResult deleteWeldingTask(@RequestBody DgMomDispatchorder gMomDispatchorder){
        return fixedWeldingServiceImpl.deleteWeldingTask(gMomDispatchorder);
    }










































}
