package com.yuejun.springboot.wjjk.inventoryInquiry;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.inventoryInquiry.dao.*;
import com.yuejun.springboot.wjjk.reportLossreportoverflow.dao.QueryJobDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/inventoryInquiry")
public class InventoryInquiryController {

    @Autowired
    private InventoryInquiryServiceImpl inventoryInquiryServiceImpl;

    @ResponseBody
    @PostMapping("/queryInventory")
    AjaxResult queryInventory(@RequestBody PartInputDao var1) {
        return inventoryInquiryServiceImpl.queryInventory(var1);
    }

    @ResponseBody
    @PostMapping("/querySpaceInventory")
    AjaxResult querySpaceInventory(@RequestBody SpaceInventoryInputDao var1) {
        return inventoryInquiryServiceImpl.querySpaceInventory(var1);
    }

    @ResponseBody
    @PostMapping("/getPartsListInventory")
    AjaxResult getPartsListInventory(@RequestBody PartsListInventoryInputDao var1) {
        return inventoryInquiryServiceImpl.getPartsListInventory(var1);
    }


    @ResponseBody
    @PostMapping("/moveLibrary")
    AjaxResult moveLibrary(@RequestBody MoveWarehouseParam var1) {
        return inventoryInquiryServiceImpl.moveLibrary(var1);
    }

    @ResponseBody
    @PostMapping("/queryMoveLibrary")
    AjaxResult queryMoveLibrary(@RequestBody QueryMoveLibrary var1) {
        return inventoryInquiryServiceImpl.queryMoveLibrary(var1);
    }

    @ResponseBody
    @PostMapping("/queryFreight")
    AjaxResult queryFreight(@RequestBody QueryReservoirAreaDao var1) {
        return inventoryInquiryServiceImpl.queryFreight(var1);
    }

    @ResponseBody
    @PostMapping("/queryWarehouse")
    AjaxResult queryWarehouse() {
        return inventoryInquiryServiceImpl.queryWarehouse();
    }


    @ResponseBody
    @PostMapping("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody QueryJobDao var1) {
        return inventoryInquiryServiceImpl.queryJobNumber(var1);
    }

    @ResponseBody
    @PostMapping("/queryNumber")
    AjaxResult queryNumber(@RequestBody QueryJobDao var1) {
        return inventoryInquiryServiceImpl.queryNumber(var1);
    }


}