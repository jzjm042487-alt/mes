package com.yuejun.plm.gzy.controller;

import com.yuejun.plm.gzy.domain.heatTreatmentComponent.SyncHtComponentDto;
import com.yuejun.plm.gzy.domain.welding.SyncWeldingDto;
import com.yuejun.plm.gzy.domain.wiStructured.SyncWeldProcedureDto;
import com.yuejun.plm.gzy.service.ISyncWeldingService;
import com.yuejun.util.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author guozy
 * @title: SyncWeldingController
 * @Description
 * 单焊缝明细表数据同步
 * 热处理零件清单同步
 * WI结构化数据同步
 */
@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class SyncWeldingController {
    private static final Logger logger = LoggerFactory.getLogger(SyncWeldingController.class);
    @Autowired
    private ISyncWeldingService iSyncWeldingService;

    @PostMapping(value = "/syncWelding")
    public Result syncWelding(@RequestBody @Validated SyncWeldingDto syncWeldingDto) {
        logger.error("单焊缝明细表数据同步,参数:{}", syncWeldingDto);
        iSyncWeldingService.saveSyncWelding(syncWeldingDto.buildSyncWeldings());
        return Result.success("单焊缝明细表数据同步成功.");
    }

    @PostMapping(value = "/syncHeatTreatmentComponent")
    public Result syncHeatTreatmentComponent(@RequestBody @Validated SyncHtComponentDto syncHtComponentDto) {
        logger.error("热处理零件清单同步,参数:{}", syncHtComponentDto);
        iSyncWeldingService.saveHtComponent(syncHtComponentDto.buildSyncHtComponents());
        return Result.success("热处理零件清单同步成功.");
    }

    @PostMapping(value = "/syncWiStructuredData")
    public Result syncWiStructuredData(@RequestBody @Validated SyncWeldProcedureDto syncWeldProcedureDto) {
        logger.error("WI结构化数据同步,参数:{}", syncWeldProcedureDto);
        iSyncWeldingService.saveWeldProcedure(syncWeldProcedureDto.buildSyncWeldProcedures());
        return Result.success("WI结构化数据同步成功.");
    }
}
