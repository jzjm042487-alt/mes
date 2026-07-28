package com.yuejun.springboot.lj.service;

import com.yuejun.springboot.lj.entity.AutomaticWelding;
import com.yuejun.springboot.lj.entity.TubePanelsMainData;
import com.yuejun.springboot.lj.vo.QueryDateVo;
import io.swagger.annotations.Api;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/AutomaticWeldingDispatching")
public interface AutomaticWeldingDispatchingService {
    @PostMapping("/getTubePanelsMainData")
    @ResponseBody
    JSONObject getTubePanelsMainData(@RequestBody TubePanelsMainData mainData);
    @PostMapping("/getTubePanelsDetailData")
    @ResponseBody
    JSONObject getTubePanelsDetailData(@RequestBody QueryDateVo queryDateVo);
}
