package com.yuejun.plm.rpa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.plm.rpa.domain.RpaLog;
import com.yuejun.plm.rpa.mapper.RpaLogMapper;
import com.yuejun.plm.rpa.service.RpaLogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author guozy
 * @projectName springboot-webservice
 * @Description TODO
 * @date 2024年08月26日 16:22
 */
@Service
public class RpaLoggServiceImpl implements RpaLogService {
    private static final Logger logger = LoggerFactory.getLogger(RpaLoggServiceImpl.class);
    @Autowired
    private RpaLogMapper rpaLogMapper;
    @Override
    public void rpaRecordLog(List<RpaLog> rpaLogs) {
        for (RpaLog rpaLog : rpaLogs) {
            String id = rpaLog.getId();
            if (rpaLogMapper.selectById(id) != null) {
                rpaLogMapper.updateById(rpaLog);
            } else {
                rpaLogMapper.insert(rpaLog);
            }
        }
    }

    @Override
    public Page<RpaLog> queryByNameAndReqStatus(String name, String reqStatus) {
        QueryWrapper<RpaLog> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.eq("name", name);
        }
        if (StringUtils.hasText(reqStatus)) {
            wrapper.eq("reqStatus", reqStatus);
        }
        Page<RpaLog> rpaLogPage = rpaLogMapper.selectPage(new Page<RpaLog>(1, 10), wrapper);
        return rpaLogPage;
    }
}
