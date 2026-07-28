package com.yuejun.springboot.lj.numericalControlReport106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.numericalControlReport106.entity.dto.NumericalControlDto;
import com.yuejun.springboot.lj.numericalControlReport106.vo.NumericalControlVo;
import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "数控剪板报工106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/numericalControlService106")
public interface NumericalControlService106 {
    @PostMapping("/getNumericalControlData")
    @ResponseBody
    public JSONObject getNumericalControlData(@RequestBody NumericalControlDto dto);
    @PostMapping("/getNumericalControlDetailData")
    @ResponseBody
    public JSONObject getNumericalControlDetailData(@RequestBody NumericalControlDto dto);
    @PostMapping("/numericalControlReport")
    @ResponseBody
    public JSONObject numericalControlReport(@RequestBody NumericalControlVo vo);
}
