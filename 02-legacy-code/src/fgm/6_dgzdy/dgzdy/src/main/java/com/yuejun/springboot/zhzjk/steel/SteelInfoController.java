package com.yuejun.springboot.zhzjk.steel;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.zhzjk.domain.dto.*;
import com.yuejun.springboot.zhzjk.domain.vo.SpeGroupVo;
import com.yuejun.springboot.zhzjk.domain.vo.SteelplateDeatilVo;
import com.yuejun.springboot.zhzjk.domain.vo.SteelplateVo;
import com.yuejun.springboot.zhzjk.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom/steelInfo")
@Slf4j
public class SteelInfoController {

    @Autowired
    private SteelInfoServiceImpl steelInfoServiceimpl;

    /**
     * 获取原材料使用管理
     */
    @PostMapping("/getSteelInfo")
    AjaxResult<List<SteelplateVo>> getSteelInfo(@RequestBody QuerySteelDto dto){
        return steelInfoServiceimpl.getSteelInfo(dto);
    }


    /**
     * 获取原材料使用明细
     */
    @PostMapping("/getSteelInfoDetails")
    AjaxResult<SteelplateDeatilVo> getSteelInfoDetails(@RequestBody QuerySteelDetailDto dto) {
        return steelInfoServiceimpl.getSteelInfoDetails(dto);
    }

    /**
     * 原材料占用/释放
     */
    @PostMapping("/StockUing")
    AjaxResult StockUing(@RequestBody UpSteelNumDto dto)  {
        return steelInfoServiceimpl.StockUing(dto);
    }

    /**
     * 原材料添加备注
     */
    @PostMapping("/addSteelMemo")
    AjaxResult addSteelMemo(@RequestBody SteelMemoDto dto)  {
        return steelInfoServiceimpl.addSteelMemo(dto);
    }

    /**
     * 获取分组的列表
     */
    @GetMapping("/getSpeGroup")
    AjaxResult<List<SpeGroupVo>> getSpeGroup(){
        return steelInfoServiceimpl.getSpeGroup();
    }

    /**
     * 获取钢板原材料，然后进行占用/释放
     */
    @PostMapping("/findSteelAndUpdate")
    AjaxResult findSteelAndUpdate(@RequestBody QuerySteelAndUpDto dto)  {
        return steelInfoServiceimpl.findSteelAndUpdate(dto);
    }
}
