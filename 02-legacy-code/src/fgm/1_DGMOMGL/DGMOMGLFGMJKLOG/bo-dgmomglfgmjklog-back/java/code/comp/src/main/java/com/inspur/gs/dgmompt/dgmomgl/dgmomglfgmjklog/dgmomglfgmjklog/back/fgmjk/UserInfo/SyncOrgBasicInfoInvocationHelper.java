package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.DisDataStrsDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.OrgDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice.SyncDataService;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * 在「无外层 Spring 事务」的边界内调用 {@link SyncDataService#syncOrgBasicInfo}，
 * 避免 REST/平台层已开启的事务与 PUM RPC、JPA 混用导致 rollback-only。
 */
public class SyncOrgBasicInfoInvocationHelper {

    private final SyncDataService syncDataService;

    public SyncOrgBasicInfoInvocationHelper(SyncDataService syncDataService) {
        this.syncDataService = syncDataService;
    }

    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public ResultDTO syncOrgBasicInfoWithoutExistingTransaction(DisDataStrsDTO<OrgDisDataStrDTO> disDataStr) {
        return syncDataService.syncOrgBasicInfo(disDataStr);
    }
}
