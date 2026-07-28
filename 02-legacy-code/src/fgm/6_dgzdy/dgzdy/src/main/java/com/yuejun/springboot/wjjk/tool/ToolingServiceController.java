package com.yuejun.springboot.wjjk.tool;


import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.model.DGMOMPTDGMOMWJTOOLING;
import com.yuejun.springboot.wjjk.tool.dao.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/Tooling")
public class ToolingServiceController {

    @Autowired
    private ToolingServiceImpl toolingServiceImpl;


    @ApiOperation("查询工具工装")
    @ResponseBody
    @PostMapping("/queryTooling")
    AjaxResult queryTooling(@RequestBody QueryTooling var1) {
        return toolingServiceImpl.queryTooling(var1);
    }

    @ApiOperation("保存工具工装")
    @ResponseBody
    @PostMapping("/saveTooling")
    AjaxResult saveTooling(@RequestBody DGMOMPTDGMOMWJTOOLING var1) {
        return toolingServiceImpl.saveTooling(var1);
    }


    @ApiOperation("查询工具工装入库")
    @ResponseBody
    @PostMapping("/queryEnterWarehouse")
    AjaxResult queryEnterWarehouse(@RequestBody QueryEnterWarehouseDao var1) {
        return toolingServiceImpl.queryEnterWarehouse(var1);
    }


    @ApiOperation("查询工具工装入库明细")
    @ResponseBody
    @PostMapping("/queryEnterWarehousemx/{id}")
    AjaxResult queryEnterWarehousemx(@PathVariable("id") String var1) {
        return toolingServiceImpl.queryEnterWarehousemx(var1);
    }


    @ApiOperation("新增工具工装入库")
    @ResponseBody
    @PostMapping("/insertEnterWarehouse")
    AjaxResult insertEnterWarehouse(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.insertEnterWarehouse(var1);
    }


    @ApiOperation("删除工具工装入库明细")
    @ResponseBody
    @PostMapping("/deleteEnterWarehouse")
    AjaxResult deleteEnterWarehouse(@RequestBody DeleteEnterWarehouseDao var1) {
        return toolingServiceImpl.deleteEnterWarehouse(var1);
    }


    @ApiOperation("红冲工具工装入库明细")
    @ResponseBody
    @PostMapping("/redRushEnterWarehouse/{state}")
    AjaxResult redRushEnterWarehouse(@PathVariable("state") String var1, @RequestBody List<RedRushEnterWarehousMxDao> var2) {
        return toolingServiceImpl.redRushEnterWarehouse(var1, var2);
    }


    @ApiOperation("查询工具工装出库")
    @ResponseBody
    @PostMapping("/queryOutWarehouse")
    AjaxResult queryOutWarehouse(@RequestBody QueryOutWarehouseDao var1) {
        return toolingServiceImpl.queryOutWarehouse(var1);
    }


    @ApiOperation("新增工具工装出库")
    @ResponseBody
    @PostMapping("/insertOutWarehouse")
    AjaxResult insertOutWarehouse(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.insertOutWarehouse(var1);
    }


    @ApiOperation("查询用户信息")
    @ResponseBody
    @PostMapping("/queryUsers/{name}")
    AjaxResult queryUsers(@PathVariable("name") String var1) {
        return toolingServiceImpl.queryUsers(var1);
    }


    @ApiOperation("查询仓库")
    @ResponseBody
    @PostMapping("/queryWarehouse/{state}")
    AjaxResult queryWarehouse(@PathVariable("state") String var1) {
        return toolingServiceImpl.queryWarehouse(var1);
    }


    @ApiOperation("查询货位信息")
    @ResponseBody
    @PostMapping("/queryIntoStorageReservoirArea")
    AjaxResult queryIntoStorageReservoirArea(@RequestBody QueryFreightSpace var1) {
        return toolingServiceImpl.queryIntoStorageReservoirArea(var1);
    }


    @ApiOperation("查询出库数量")
    @ResponseBody
    @PostMapping("/queryNumber")
    AjaxResult queryNumber(@RequestBody QueryCkNumber var1) {
        return toolingServiceImpl.queryNumber(var1);
    }

    @ApiOperation("查询工具工装退库")
    @ResponseBody
    @PostMapping("/queryReturnWarehouse")
    AjaxResult queryReturnWarehouse(@RequestBody QueryEnterWarehouseDao var1) {
        return toolingServiceImpl.queryReturnWarehouse(var1);
    }


    @ApiOperation("退库")
    @ResponseBody
    @PostMapping("/returnNumber")
    AjaxResult returnNumber(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.returnNumber(var1);
    }


    @ApiOperation("红冲工具工装退库明细")
    @ResponseBody
    @PostMapping("/redRushReturnWarehouse")
    AjaxResult redRushReturnWarehouse(@RequestBody List<RedRushEnterWarehousMxDao> var1) {
        return toolingServiceImpl.redRushReturnWarehouse(var1);
    }


    @ApiOperation("查询单据编号")
    @ResponseBody
    @PostMapping("/getCode")
    AjaxResult getCode() {
        return toolingServiceImpl.getCode();
    }


    @ResponseBody
    @PostMapping("/insertLendWarehouse")
    AjaxResult insertLendWarehouse(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.insertLendWarehouse(var1);
    }


    @ApiOperation("红冲工具工装借出库明细")
    @ResponseBody
    @PostMapping("/redRushLendWarehouse")
    AjaxResult redRushLendWarehouse(@RequestBody List<RedRushLendWarehousMxDao> var1) {
        return toolingServiceImpl.redRushLendWarehouse(var1);
    }

    @ApiOperation("还回")
    @ResponseBody
    @PostMapping("/giveBack")
    AjaxResult giveBack(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.giveBack(var1);
    }


    @ApiOperation("查询报表物料")
    @ResponseBody
    @PostMapping("/queryBbMaterial/{state}")
    AjaxResult queryBbMaterial(@PathVariable("state") String var1) {
        return toolingServiceImpl.queryBbMaterial(var1);
    }

    @ApiOperation("查询退库物料")
    @ResponseBody
    @PostMapping("/queryTkMaterial")
    AjaxResult queryTkMaterial(@RequestBody QueryTkMaterialDao var1) {
        return toolingServiceImpl.queryTkMaterial(var1);
    }


    @ApiOperation("查询工具工装借出")
    @ResponseBody
    @PostMapping("/queryLendWarehouse")
    AjaxResult queryLendWarehouse(@RequestBody QueryLendWarehouseDao var1) {
        return toolingServiceImpl.queryLendWarehouse(var1);
    }


    @ApiOperation("查询工具工装借出明细")
    @ResponseBody
    @PostMapping("/queryLendWarehousemx/{id}")
    AjaxResult queryLendWarehousemx(@PathVariable("id") String var1) {
        return toolingServiceImpl.queryLendWarehousemx(var1);
    }

    @ApiOperation("查询工具工装还回")
    @ResponseBody
    @PostMapping("/queryGiveBack")
    AjaxResult queryGiveBack(@RequestBody QueryLendWarehouseDao var1) {
        return toolingServiceImpl.queryGiveBack(var1);
    }


    @ApiOperation("货物查询")
    @ResponseBody
    @PostMapping("/querySpaceInventorys")
    AjaxResult querySpaceInventory(@RequestBody QuerySpaceInventory var1) {
        return toolingServiceImpl.querySpaceInventory(var1);
    }


    @ApiOperation("移库任务明细查询")
    @ResponseBody
    @PostMapping("/queryMoveLibrary")
    AjaxResult queryMoveLibrary(@RequestBody QueryMoveLibrary var1) {
        return toolingServiceImpl.queryMoveLibrary(var1);
    }


    @ApiOperation("移库")
    @ResponseBody
    @PostMapping("/moveLibrary")
    AjaxResult moveLibrary(@RequestBody MoveWarehouse var1) {
        return toolingServiceImpl.moveLibrary(var1);
    }


    @ApiOperation("获取仓库货位")
    @ResponseBody
    @PostMapping("/queryWarehouseSpace/{warehouseId}")
    AjaxResult queryWarehouseSpace(@PathVariable("warehouseId") String var1) {
        return toolingServiceImpl.queryWarehouseSpace(var1);
    }


    @ApiOperation("检修")
    @ResponseBody
    @PostMapping("/overhaul")
    AjaxResult overhaul(@RequestBody MoveWarehouse var1) {
        return toolingServiceImpl.overhaul(var1);
    }


    @ApiOperation("库存查询")
    @ResponseBody
    @PostMapping("/queryInventory")
    AjaxResult queryInventory(@RequestBody QuerySpaceInventory var1) {
        return toolingServiceImpl.queryInventory(var1);
    }

    @ApiOperation("库存预警")
    @ResponseBody
    @PostMapping("/inventoryEarlyWarning")
    AjaxResult inventoryEarlyWarning(@RequestBody QuerySpaceInventory var1) {
        return toolingServiceImpl.inventoryEarlyWarning(var1);
    }


    @ApiOperation("查询报溢入库/报损出库")
    @ResponseBody
    @PostMapping("/queryReportOverflowIntoStorage")
    AjaxResult queryReportOverflowIntoStorage(@RequestBody QueryLendWarehouseDao var1) {
        return toolingServiceImpl.queryReportOverflowIntoStorage(var1);
    }

    @ApiOperation("新增报溢入库")
    @ResponseBody
    @PostMapping("/addReportOverflowIntoStorage")
    AjaxResult addReportOverflowIntoStorage(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.addReportOverflowIntoStorage(var1);
    }

    @ApiOperation("新增报损出库")
    @ResponseBody
    @PostMapping("/addReportLossOutWarehouse")
    AjaxResult addReportLossOutWarehouse(@RequestBody InsertEnterWarehouseDao var1) {
        return toolingServiceImpl.addReportLossOutWarehouse(var1);
    }


}
