package com.yuejun.springboot.wjjk.checktask;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.checktask.dao.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/CheckTask")
public class CheckTaskController {

    @Autowired
    private CheckTaskServiceImpl checkTaskServiceImpl;


    @PostMapping("/getCode/{code}")
    @ResponseBody
    AjaxResult getCode(@PathVariable("code") String var1) {
        return checkTaskServiceImpl.getCode(var1);
    }


    @PostMapping("/getCurrentDates")
    @ResponseBody
    AjaxResult getCurrentDate() {
        return checkTaskServiceImpl.getCurrentDate();
    }

    @PostMapping("/queryWarehouse")
    @ResponseBody
    AjaxResult queryWarehouse() {
        return checkTaskServiceImpl.queryWarehouse();
    }

    @PostMapping("/queryPartInformation")
    @ResponseBody
    AjaxResult queryPartInformation(@RequestBody QueryReservoirAreaDao var1) {
        return checkTaskServiceImpl.queryPartInformation(var1);
    }


    @PostMapping("/queryIntoStorageReservoirArea")
    @ResponseBody
    AjaxResult queryIntoStorageReservoirArea(@RequestBody QueryReservoirAreaDao var1) {
        return checkTaskServiceImpl.queryIntoStorageReservoirArea(var1);
    }


    @PostMapping("/getUser")
    @ResponseBody
    AjaxResult getUser() {
        return checkTaskServiceImpl.getUser();
    }

    @PostMapping("/queryUsers")
    @ResponseBody
    AjaxResult queryUsers(@RequestBody QueryUserInputDao var1) {
        return checkTaskServiceImpl.queryUsers(var1);
    }

    @PostMapping("/queryBbId")
    @ResponseBody
    AjaxResult queryBbId(@RequestBody QueryCheckTaskDetailsDao var1) {
        return checkTaskServiceImpl.queryBbId(var1);
    }

    @PostMapping("/saveCheckTask")
    @ResponseBody
    AjaxResult saveCheckTask(@RequestBody AddCheckTaskInputDao var1) {
        return checkTaskServiceImpl.saveCheckTask(var1);
    }

    @PostMapping("/queryCheckTask")
    @ResponseBody
    AjaxResult queryCheckTask(@RequestBody QueryCheckTaskInputDao var1) {
        return checkTaskServiceImpl.queryCheckTask(var1);
    }

    @PostMapping("/updateCheckTaskStatus/{pdId}")
    @ResponseBody
    AjaxResult updateCheckTaskStatus(@PathVariable("pdId") String var1) {
        return checkTaskServiceImpl.updateCheckTaskStatus(var1);
    }

    @PostMapping("/queryCheckTaskDetails")
    @ResponseBody
    AjaxResult queryCheckTaskDetails(@RequestBody QueryCheckTaskDetailsInputDao var1) {
        return checkTaskServiceImpl.queryCheckTaskDetails(var1);
    }

    @PostMapping("/updateCheckTaskDetails")
    @ResponseBody
    AjaxResult updateCheckTaskDetails(@RequestBody List<UpdateCheckTaskDetailsInputDao> var1) {
        return checkTaskServiceImpl.updateCheckTaskDetails(var1);
    }

    @PostMapping("/updateCheckTaskProgress")
    @ResponseBody
    AjaxResult updateCheckTaskProgress(@RequestBody UpdateCheckTaskDetailsInputDao var1) {
        return checkTaskServiceImpl.updateCheckTaskProgress(var1);
    }

    @PostMapping("/endCheckTask")
    @ResponseBody
    AjaxResult endCheckTask(@RequestBody EndCheckTaskInputDao var1) {
        return checkTaskServiceImpl.endCheckTask(var1);
    }


}
