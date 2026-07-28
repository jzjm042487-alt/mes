package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGXHFB;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXHFTEMP;
import com.yuejun.plm.lj.mapper.GxHfTempMapper;
import com.yuejun.plm.lj.service.GxHfService;
import com.yuejun.plm.lj.service.GxHfTempService;
import com.yuejun.plm.lj.vo.ProcessWeldSeamVo;
import com.yuejun.util.Result;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class GxHfTempServiceImpl extends ServiceImpl<GxHfTempMapper, DGMOMPTDGMOMGLLJPLMGXHFTEMP> implements GxHfTempService {
    @Autowired
    private GxHfTempMapper gxHfTempMapper;
    @Autowired
    private GxHfService gxHfService;
    @Autowired GxHfTempService gxHfTempService;
    @Override
    public void syncGxHfTempToGxHf() {
        List<DGMOMPTDGMOMGLLJPLMGXHFTEMP> gbXxTempData = gxHfTempMapper.queryGxHfTempData();
        List<DGMOMPTDGMOMGLLJNPLMGXHFB> gbXxData = gbXxTempData.stream().map(object -> {
            DGMOMPTDGMOMGLLJNPLMGXHFB detail = new DGMOMPTDGMOMGLLJNPLMGXHFB();
            BeanUtils.copyProperties(object, detail);
            detail.setMomdatastate("0");
            return detail;
        }).collect(Collectors.toList());
        Boolean res = gxHfService.saveBatch(gbXxData);
        if (res)
            gxHfTempMapper.updateSync("1", StringUtilPlus.conversionDataForIn(gbXxTempData.stream().map(t -> t.getId()).collect(Collectors.joining())));

    }

    @Override
    public Result receiveData(ProcessWeldSeamVo weldSeamVo) {
        try {
            //判接收数据为空
            if (weldSeamVo == null)
                throw new RuntimeException("接收数据为空!");
            //数据是否重复
            Map<String, Object> mapZD = new HashMap<>();
            mapZD.put("BJTH", weldSeamVo.getBjth());
            mapZD.put("SSBJBB", weldSeamVo.getSsbjbb());
            List<DGMOMPTDGMOMGLLJPLMGXHFTEMP> list = gxHfTempMapper.selectByMap(mapZD);
            if (list != null && list.size() > 0) {
                System.out.println("部件工艺数据重复推送,不做处理!!!");
            } else {
                //保存临时表
                List<DGMOMPTDGMOMGLLJPLMGXHFTEMP> data = weldSeamVo.getData();
                data = data.stream().map(e -> {
                    e.setBjth(weldSeamVo.getBjth());
                    e.setSsbjbb(weldSeamVo.getSsbjbb());
                    e.setId(UUID.randomUUID().toString());
                    e.setSsbjguid(weldSeamVo.getBjth() + "-" + weldSeamVo.getSsbjbb());
                    return e;
                }).collect(Collectors.toList());
                gxHfTempService.saveBatch(data);
            }
            return Result.success("工序焊缝数据接收成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
