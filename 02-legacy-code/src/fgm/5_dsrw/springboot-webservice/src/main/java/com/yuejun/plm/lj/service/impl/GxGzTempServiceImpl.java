package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGXGZB;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXGZTEMP;
import com.yuejun.plm.lj.mapper.GxGzTempMapper;
import com.yuejun.plm.lj.service.GxGzService;
import com.yuejun.plm.lj.service.GxGzTempService;
import com.yuejun.plm.lj.vo.ProcessToolingVo;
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
public class GxGzTempServiceImpl extends ServiceImpl<GxGzTempMapper, DGMOMPTDGMOMGLLJPLMGXGZTEMP> implements GxGzTempService {
    @Autowired
    private GxGzService gxGzService;
    @Autowired
    private GxGzTempMapper gxGzTempMapper;
    @Autowired
    private GxGzTempService gxGzTempService;
    @Override
    public void syncGxGzTempToGxGz() {
        List<DGMOMPTDGMOMGLLJPLMGXGZTEMP> gbXxTempData = gxGzTempMapper.queryGxGzTempData();
        List<DGMOMPTDGMOMGLLJNPLMGXGZB> gbXxData = gbXxTempData.stream().map(object -> {
            DGMOMPTDGMOMGLLJNPLMGXGZB detail = new DGMOMPTDGMOMGLLJNPLMGXGZB();
            BeanUtils.copyProperties(object, detail);
            detail.setMomdatastate("0");
            return detail;
        }).collect(Collectors.toList());
        Boolean res = gxGzService.saveBatch(gbXxData);
        if (res)
            gxGzTempMapper.updateSync("1", StringUtilPlus.conversionDataForIn(gbXxTempData.stream().map(t -> t.getId()).collect(Collectors.joining())));

    }

    @Override
    public Result receiveData(ProcessToolingVo processToolingVo) {
        try {
            //判接收数据为空
            if (processToolingVo == null)
                throw new RuntimeException("接收数据为空!");
            //数据是否重复
            Map<String, Object> mapZD = new HashMap<>();
            mapZD.put("BJTH", processToolingVo.getBjth());
            mapZD.put("SSBJBB", processToolingVo.getSsbjbb());
            List<DGMOMPTDGMOMGLLJPLMGXGZTEMP> list = gxGzTempMapper.selectByMap(mapZD);
            if (list != null && list.size() > 0) {
                System.out.println("部件工艺数据重复推送,不做处理!!!");
            } else {
                //保存临时表
                List<DGMOMPTDGMOMGLLJPLMGXGZTEMP> data = processToolingVo.getData();
                data = data.stream().map(e -> {
                    e.setBjth(processToolingVo.getBjth());
                    e.setSsbjbb(processToolingVo.getSsbjbb());
                    e.setId(UUID.randomUUID().toString());
                    e.setSsbjguid(processToolingVo.getBjth() + "-" + processToolingVo.getSsbjbb());
                    return e;
                }).collect(Collectors.toList());
                gxGzTempService.saveBatch(data);
            }
            return Result.success("工序工装信息数据接收成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
