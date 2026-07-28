package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGXWLXHB;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXWLTEMP;
import com.yuejun.plm.lj.mapper.GxWlTempMapper;
import com.yuejun.plm.lj.service.GxWlService;
import com.yuejun.plm.lj.service.GxWlTempService;
import com.yuejun.plm.lj.vo.MaterialConsumptionVo;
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
public class GxWlTempServiceImpl extends ServiceImpl<GxWlTempMapper, DGMOMPTDGMOMGLLJPLMGXWLTEMP> implements GxWlTempService {
    @Autowired
    private GxWlTempMapper gxWlTempMapper;
    @Autowired
    private GxWlService gxWlService;
    @Autowired
    private GxWlTempService gxWlTempService;
    @Override
    public void syncGxWlTempToGxWl() {
        List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> gbXxTempData = gxWlTempMapper.queryGxWlTempData();
        List<DGMOMPTDGMOMGLLJNPLMGXWLXHB> gbXxData = gbXxTempData.stream().map(object -> {
            DGMOMPTDGMOMGLLJNPLMGXWLXHB detail = new DGMOMPTDGMOMGLLJNPLMGXWLXHB();
            BeanUtils.copyProperties(object, detail);
            detail.setMomdatastate("0");
            return detail;
        }).collect(Collectors.toList());
        Boolean res = gxWlService.saveBatch(gbXxData);
        if (res)
            gxWlTempMapper.updateSync("1", StringUtilPlus.conversionDataForIn(gbXxTempData.stream().map(t -> t.getId()).collect(Collectors.joining())));

    }

    @Override
    public Result receiveData(MaterialConsumptionVo consumptionVo) {
        try {
            //判接收数据为空
            if (consumptionVo == null)
                throw new RuntimeException("接收数据为空!");
            //数据是否重复
            Map<String, Object> mapZD = new HashMap<>();
            mapZD.put("BJTH", consumptionVo.getBjth());
            mapZD.put("SSBJBB", consumptionVo.getSsbjbb());
            List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> list = gxWlTempMapper.selectByMap(mapZD);
            if (list != null && list.size() > 0) {
                System.out.println("部件工艺数据重复推送,不做处理!!!");
            } else {
                //保存临时表
                List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> data = consumptionVo.getData();
                data = data.stream().map(e -> {
                    e.setBjth(consumptionVo.getBjth());
                    e.setSsbjbb(consumptionVo.getSsbjbb());
                    e.setId(UUID.randomUUID().toString());
                    e.setSsbjguid(consumptionVo.getBjth() + "-" + consumptionVo.getSsbjbb());
                    return e;
                }).collect(Collectors.toList());
                gxWlTempService.saveBatch(data);
            }
            return Result.success("工序物料消耗信息数据接收成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
