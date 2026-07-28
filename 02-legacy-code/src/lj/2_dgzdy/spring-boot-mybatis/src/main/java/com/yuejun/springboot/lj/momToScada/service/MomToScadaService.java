package com.yuejun.springboot.lj.momToScada.service;

import com.yuejun.springboot.lj.ShotBlasting103.entity.ShotBlasting;
import com.yuejun.springboot.lj.momToScada.entity.ReportWorks;
import com.yuejun.springboot.lj.momToScada.entity.ReportWorksVo;
import io.swagger.annotations.Api;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Api(tags = "MomToScada")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/momToScada")
public interface MomToScadaService {
    /**
     *修改派工单完成订单
     * @param reportWorks
     * @return
     */
    @PostMapping("/PostDispatchingCompletedOrder")
    @ResponseBody
    JSONObject PostDispatchingCompletedOrder(@RequestBody ReportWorksVo reportWorks);
}
