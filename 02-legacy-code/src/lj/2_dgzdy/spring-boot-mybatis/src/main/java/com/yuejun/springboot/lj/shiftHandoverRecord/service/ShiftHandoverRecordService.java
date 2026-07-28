package com.yuejun.springboot.lj.shiftHandoverRecord.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.shiftHandoverRecord.entity.ShiftHandoverRecord;
import com.yuejun.springboot.lj.shiftHandoverRecord.entity.dto.ShiftHandoverRecordDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 交接班记录
 *
 * @author LJ
 * @date 2026/5/26
 */
@Api(tags = "交接班记录")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/shiftHandoverRecordService")
public interface ShiftHandoverRecordService {

    @ApiOperation("分页查询交接班记录")
    @PostMapping("/queryData")
    @ResponseBody
    JSONObject queryData(@RequestBody ShiftHandoverRecordDto dto);

    @ApiOperation("根据ID查询交接班记录")
    @PostMapping("/queryDataById")
    @ResponseBody
    JSONObject queryDataById(@RequestBody ShiftHandoverRecordDto dto);

    @ApiOperation("新增交接班记录（单条）")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody ShiftHandoverRecord record);

    @ApiOperation("导入Excel新增交接班记录")
    @PostMapping("/importSaveData")
    @ResponseBody
    JSONObject importSaveData(@RequestParam("file") MultipartFile file,
                              @RequestParam("momJobGroup") String momJobGroup,
                              @RequestParam("momShift") String momShift,
                              @RequestParam("momSubmitDate") String momSubmitDate,
                              @RequestParam(value = "workShopLd", required = false) String workShopLd) throws IOException;

    @ApiOperation("修改交接班记录")
    @PostMapping("/updateData")
    @ResponseBody
    JSONObject updateData(@RequestBody ShiftHandoverRecord record);

    @ApiOperation("删除交接班记录")
    @PostMapping("/deleteData")
    @ResponseBody
    JSONObject deleteData(@RequestBody ShiftHandoverRecordDto dto);
}
