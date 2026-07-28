package com.yuejun.plm.rpa.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.plm.rpa.domain.RpaLog;

import java.util.List;

/**
 * @author guozy
 * @projectName springboot-webservice
 * @Description TODO
 * @date 2024年08月26日 16:22
 */
public interface RpaLogService {
    void rpaRecordLog(List<RpaLog> rpaLogs);

    Page<RpaLog> queryByNameAndReqStatus(String name, String reqStatus);
}
