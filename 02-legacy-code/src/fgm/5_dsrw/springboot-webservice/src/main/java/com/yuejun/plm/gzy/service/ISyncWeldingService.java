package com.yuejun.plm.gzy.service;

import com.yuejun.plm.gzy.domain.heatTreatmentComponent.SyncHtComponent;
import com.yuejun.plm.gzy.domain.welding.SyncWelding;
import com.yuejun.plm.gzy.domain.wiStructured.SyncWeldProcedure;

import java.util.List;

/**
 * @author guozy
 * @title: ISyncWeldingService
 * @projectName springboot-webservice
 * @Description TODO
 * @date 2024年08月26日 16:22
 */
public interface ISyncWeldingService {
    void saveSyncWelding(List<SyncWelding> syncWeldings);
    void saveHtComponent(List<SyncHtComponent> syncHtComponents);
    void saveWeldProcedure(List<SyncWeldProcedure> syncWeldProcedures);
}
