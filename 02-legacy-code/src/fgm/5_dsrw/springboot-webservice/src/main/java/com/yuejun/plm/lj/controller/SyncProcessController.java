package com.yuejun.plm.lj.controller;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgy;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGBXXTEMP;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXGZTEMP;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXHFTEMP;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXWLTEMP;
import com.yuejun.plm.lj.mapper.GbXxTempMapper;
import com.yuejun.plm.lj.mapper.GxGzTempMapper;
import com.yuejun.plm.lj.mapper.GxHfTempMapper;
import com.yuejun.plm.lj.mapper.GxWlTempMapper;
import com.yuejun.plm.lj.service.*;
import com.yuejun.plm.lj.service.GbXxTempService;
import com.yuejun.plm.lj.service.GxGzTempService;
import com.yuejun.plm.lj.service.GxHfTempService;
import com.yuejun.plm.lj.service.GxWlTempService;
import com.yuejun.plm.lj.vo.MaterialConsumptionVo;
import com.yuejun.plm.lj.vo.ProcessToolingVo;
import com.yuejun.plm.lj.vo.ProcessWeldSeamVo;
import com.yuejun.plm.lj.vo.WorkingStepsVo;
import com.yuejun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author LJ
 * @date 2024/9/14$
 * @see
 */
@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class SyncProcessController {
    @Autowired
    private GbXxTempService gbxxTempService;

    @Autowired
    private GxGzTempService gxGzTempService;

    @Autowired
    private GxHfTempService gxHfTempService;

    @Autowired
    private GxWlTempService gxWlTempService;

    @Autowired
    private GbXxService gbxxService;


    /**
     * 接收工步信息数据至工步信息临时表
     */
    @PostMapping(value = "/receiveWorkingSteps")
    public Result receiveWorkingStepsData(@RequestBody WorkingStepsVo workingStepsVo) {
        return gbxxTempService.receiveWorkingStepsData(workingStepsVo);
    }

    /**
     * 接收工序工装信息数据至工序工装临时表
     */
    @PostMapping(value = "/receiveProcessToolingData")
    public Result receiveProcessToolingData(@RequestBody ProcessToolingVo processToolingVo) {
        return gxGzTempService.receiveData(processToolingVo);
    }

    /**
     * 接收工序焊缝数据至工序焊缝消耗临时表
     */
    @PostMapping(value = "/receiveWeldingSeamData")
    public Result receiveWeldingSeamData(@RequestBody ProcessWeldSeamVo weldSeamVo) {
        return gxHfTempService.receiveData(weldSeamVo);

    }

    /**
     * 接收工序物料消耗信息数据至工序物料消耗临时表
     */
    @PostMapping(value = "/receiveMaterialConsumptionData")
    public Result receiveMaterialConsumptionData(@RequestBody MaterialConsumptionVo consumptionVo) {
        return gxWlTempService.receiveData(consumptionVo);
    }

    /**
     * 获取当前部件订单所使用的工艺卡
     */
    @PostMapping(value = "/getProcessRoute")
    public Result getProcessRoute(@RequestBody Map<String, String> map) {
        return gbxxService.getProcessRoute(map);
    }
}
