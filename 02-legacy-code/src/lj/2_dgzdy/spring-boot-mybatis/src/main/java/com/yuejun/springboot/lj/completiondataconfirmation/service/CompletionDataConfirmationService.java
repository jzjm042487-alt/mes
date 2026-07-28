package com.yuejun.springboot.lj.completiondataconfirmation.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.completiondataconfirmation.entity.dto.CompletionDataConfirmationDto;
import com.yuejun.springboot.lj.completiondataconfirmation.vo.CompletionDataConfirmationVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "完工数据确认")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/completionDataConfirmationService")
public interface CompletionDataConfirmationService {

    @ApiOperation("查询主表数据")
    @PostMapping("/queryMainData")
    @ResponseBody
    public JSONObject queryMainData(@RequestBody CompletionDataConfirmationDto dto);

    @ApiOperation("查询明细表数据")
    @PostMapping("/queryDetailData")
    @ResponseBody
    public JSONObject queryDetailData(@RequestBody CompletionDataConfirmationDto dto);

    @ApiOperation("保存数据")
    @PostMapping("/saveData")
    @ResponseBody
    public JSONObject saveData(@RequestBody CompletionDataConfirmationVo vo);

}
