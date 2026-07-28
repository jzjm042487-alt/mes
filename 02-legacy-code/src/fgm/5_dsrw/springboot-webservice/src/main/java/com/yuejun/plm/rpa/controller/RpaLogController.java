package com.yuejun.plm.rpa.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.plm.rpa.domain.RpaLog;
import com.yuejun.plm.rpa.service.RpaLogService;
import com.yuejun.util.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author guozy
 * @Description
 */
@RestController
@RequestMapping("/rpa")
public class RpaLogController {
    private static final Logger logger = LoggerFactory.getLogger(RpaLogController.class);
    @Autowired
    private RpaLogService rpaLogService;

    @PostMapping(value = "/log")
    public Result rpaRecordLog(@RequestBody @Validated List<RpaLog> rpaLogs) {
        rpaLogService.rpaRecordLog(rpaLogs);
        return Result.success("操作成功.");
    }

    @GetMapping(value = "/log")
    public Result<Page<RpaLog>> queryByNameAndReqStatus(@RequestParam(name = "name", required = false) String name, @RequestParam(name = "reqStatus", required = false) String reqStatus) {
        return Result.OK(rpaLogService.queryByNameAndReqStatus(name, reqStatus));
    }
}
