package com.yuejun.springboot.wjjk.reportLossreportoverflow;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.reportLossreportoverflow.dao.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow")
public class ReportLossReportOverflowController {

    @Autowired
    private ReportLossReportOverflowServiceImpl reportLossReportOverflowServiceImpl;


    @ResponseBody
    @PostMapping("/getCode/{code}")
    AjaxResult getCode(@PathVariable("code") String var1) {
        return reportLossReportOverflowServiceImpl.getCode(var1);
    }


    @ResponseBody
    @PostMapping("/getCurrentDate")
    AjaxResult getCurrentDate() {
        return reportLossReportOverflowServiceImpl.getCurrentDate();
    }

    @ResponseBody
    @PostMapping("/getUser")
    AjaxResult getUser() {
        return reportLossReportOverflowServiceImpl.getUser();
    }


    @ResponseBody
    @PostMapping("/queryUsers")
    AjaxResult queryUsers(@RequestBody QueryUserInputDao var1) {
        return reportLossReportOverflowServiceImpl.queryUsers(var1);
    }


    @ResponseBody
    @PostMapping("/queryReportOverflowIntoStorage")
    AjaxResult queryReportOverflowIntoStorage(@RequestBody QueryReportOverflowStorageInputDao var1) {
        return reportLossReportOverflowServiceImpl.queryReportOverflowIntoStorage(var1);
    }

    @ResponseBody
    @PostMapping("/queryReportOverflowIntoStorageDetails")
    AjaxResult queryReportOverflowIntoStorageDetails(@RequestBody QueryReportOverflowDetailsDao var1) {
        return reportLossReportOverflowServiceImpl.queryReportOverflowIntoStorageDetails(var1);
    }

    @ResponseBody
    @PostMapping("/updateReportOverflowIntoStorageDetails")
    AjaxResult updateReportOverflowIntoStorageDetails(@RequestBody UpdateReportOverflowDetailsDao var1) {
        return reportLossReportOverflowServiceImpl.updateReportOverflowIntoStorageDetails(var1);
    }

    @ResponseBody
    @PostMapping("/queryIntoStorageReservoirArea")
    AjaxResult queryIntoStorageReservoirArea(@RequestBody QueryReservoirAreaDao var1) {
        return reportLossReportOverflowServiceImpl.queryIntoStorageReservoirArea(var1);

    }

    @ResponseBody
    @PostMapping("/addReportOverflowIntoStorage")
    AjaxResult addReportOverflowIntoStorage(@RequestBody AddReportOverflowIntoStorageDao var1) {
        return reportLossReportOverflowServiceImpl.addReportOverflowIntoStorage(var1);
    }

    @ResponseBody
    @PostMapping("/addReportLossOutWarehouse")
    AjaxResult addReportLossOutWarehouse(@RequestBody AddReportOverflowIntoStorageDao var1) {
        return reportLossReportOverflowServiceImpl.addReportLossOutWarehouse(var1);
    }


    @ResponseBody
    @PostMapping("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody QueryJobDao var1) {
        return reportLossReportOverflowServiceImpl.queryJobNumber(var1);
    }

    @ResponseBody
    @PostMapping("/queryNumber")
    AjaxResult queryNumber(@RequestBody QueryJobDao var1) {
        return reportLossReportOverflowServiceImpl.queryNumber(var1);
    }

    @ResponseBody
    @PostMapping("/queryWarehouse/{state}")
    AjaxResult queryWarehouse(@PathVariable("state") String var1) {
        return reportLossReportOverflowServiceImpl.queryWarehouse(var1);
    }

    @ResponseBody
    @PostMapping("/queryPartInformation")
    AjaxResult queryPartInformation(@RequestBody QueryReservoirAreaDao var1) {
        return reportLossReportOverflowServiceImpl.queryPartInformation(var1);
    }

    @ResponseBody
    @PostMapping("/queryContainerNumber")
    AjaxResult queryContainerNumber(@RequestBody QueryNumberDao var1) {
        return reportLossReportOverflowServiceImpl.queryContainerNumber(var1);
    }

    @ResponseBody
    @PostMapping("/queryInventory")
    AjaxResult queryInventory(@RequestBody QueryInventoryDao var1) {
        return reportLossReportOverflowServiceImpl.queryInventory(var1);
    }

    @ResponseBody
    @PostMapping({"/queryBbInventory"})
    @ApiOperation("查询报表当前库存集合")
    AjaxResult queryBbInventory(@RequestBody List<QueryInventoryDao> var1) {
        return reportLossReportOverflowServiceImpl.queryBbInventory(var1);
    }


}

