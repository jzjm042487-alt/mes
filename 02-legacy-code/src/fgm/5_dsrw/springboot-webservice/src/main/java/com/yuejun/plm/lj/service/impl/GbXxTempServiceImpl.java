package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGBXX;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGBXXTEMP;
import com.yuejun.plm.lj.mapper.GbXxMapper;
import com.yuejun.plm.lj.mapper.GbXxTempMapper;
import com.yuejun.plm.lj.service.GbXxService;
import com.yuejun.plm.lj.service.GbXxTempService;
import com.yuejun.plm.lj.vo.WorkingStepsVo;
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
 * @date 2024/8/7$
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class GbXxTempServiceImpl extends ServiceImpl<GbXxTempMapper, DGMOMPTDGMOMGLLJPLMGBXXTEMP> implements GbXxTempService {
    @Autowired
    private GbXxTempMapper gbxxTempMapper;
    @Autowired
    private GbXxMapper gbxxMapper;
    @Autowired
    private GbXxService gbxxService;
    @Autowired GbXxTempService gbXxTempService;

    @Override
    public void syncGbXxTempToGbXx() {
        List<DGMOMPTDGMOMGLLJPLMGBXXTEMP> gbXxTempData = gbxxTempMapper.queryGbXxTempData();
        List<DGMOMPTDGMOMGLLJNPLMGBXX> gbXxData = gbXxTempData.stream().map(object -> {
            DGMOMPTDGMOMGLLJNPLMGBXX detail = new DGMOMPTDGMOMGLLJNPLMGBXX();
            BeanUtils.copyProperties(object, detail);
            detail.setMomdatastate("0");
            return detail;
        }).collect(Collectors.toList());
        Boolean res = gbxxService.saveBatch(gbXxData);
        if (res)
            gbxxTempMapper.updateSync("1", StringUtilPlus.conversionDataForIn(gbXxTempData.stream().map(t -> t.getId()).collect(Collectors.joining())));

    }

    @Override
    public Result receiveWorkingStepsData(WorkingStepsVo workingStepsVo) {
        try {
            //判接收数据为空
            if (workingStepsVo == null)
                throw new RuntimeException("接收数据为空!");
            //数据是否重复
            Map<String, Object> mapZD = new HashMap<>();
            mapZD.put("BJTH", workingStepsVo.getBjth());
            mapZD.put("SSBJBB", workingStepsVo.getSsbjbb());
            List<DGMOMPTDGMOMGLLJPLMGBXXTEMP> list = gbxxTempMapper.selectByMap(mapZD);
            if (list != null && list.size() > 0) {
                System.out.println("部件工艺数据重复推送,不做处理!!!");
            } else {
                //保存临时表
                List<DGMOMPTDGMOMGLLJPLMGBXXTEMP> data = workingStepsVo.getData();
                data = data.stream().map(e -> {
                    e.setBjth(workingStepsVo.getBjth());
                    e.setSsbjbb(workingStepsVo.getSsbjbb());
                    e.setSsbjguid(workingStepsVo.getBjth() + "-" + workingStepsVo.getSsbjbb());
                    e.setId(UUID.randomUUID().toString());
                    return e;
                }).collect(Collectors.toList());
                gbXxTempService.saveBatch(data);
            }
            return Result.success("工步信息数据接收成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
