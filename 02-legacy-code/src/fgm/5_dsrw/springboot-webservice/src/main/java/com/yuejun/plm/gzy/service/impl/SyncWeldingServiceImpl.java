package com.yuejun.plm.gzy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yuejun.plm.gzy.domain.heatTreatmentComponent.SyncHtComponent;
import com.yuejun.plm.gzy.domain.heatTreatmentComponent.SyncHtComponentSub;
import com.yuejun.plm.gzy.domain.welding.SyncWelding;
import com.yuejun.plm.gzy.domain.welding.SyncWeldingDetail;
import com.yuejun.plm.gzy.domain.welding.SyncWeldingMrlRate;
import com.yuejun.plm.gzy.domain.wiStructured.SyncWeldProcedure;
import com.yuejun.plm.gzy.domain.wiStructured.SyncWeldProcedureSub;
import com.yuejun.plm.gzy.mapper.*;
import com.yuejun.plm.gzy.service.ISyncWeldingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * @author guozy
 * @title: SyncWeldingServiceImpl
 * @projectName springboot-webservice
 * @Description TODO
 * @date 2024年08月26日 16:22
 */
@Service
public class SyncWeldingServiceImpl implements ISyncWeldingService {
    private static final Logger logger = LoggerFactory.getLogger(SyncWeldingServiceImpl.class);
    @Autowired
    private SyncWeldingMapper syncWeldingMapper;
    @Autowired
    private SyncWeldingDetailMapper syncWeldingDetailMapper;
    @Autowired
    private SyncWeldingMrlRateMapper syncWeldingMrlRateMapper;
    @Autowired
    private SyncWeldProcedureMapper syncWeldProcedureMapper;
    @Autowired
    private SyncWeldProcedureSubMapper syncWeldProcedureSubMapper;
    @Autowired
    private SyncHtComponentMapper syncHtComponentMapper;
    @Autowired
    private SyncHtComponentSubMapper syncHtComponentSubMapper;
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void saveSyncWelding(List<SyncWelding> syncWeldings) {
        String ssbjguid = syncWeldings.get(0).getSsbjguid();
        QueryWrapper<SyncWelding> wrapper = new QueryWrapper<>();
        wrapper.eq("ssbjguid", ssbjguid);
        if (syncWeldingMapper.selectCount(wrapper) > 0) {
            logger.error("单焊缝明细表数据同步->数据重复,bjth:{}",ssbjguid);
            return;
        }
        for (SyncWelding syncWelding : syncWeldings) {
            syncWelding.setIdoftheprimarytable(UUID.randomUUID().toString());
            syncWeldingMapper.insert(syncWelding);
            List<SyncWeldingDetail> hfmxb = syncWelding.getHfmxb();
            for (SyncWeldingDetail syncWeldingDetail : hfmxb) {
                syncWeldingDetail.setTheidofthesubtable(UUID.randomUUID().toString());
                syncWeldingDetail.setIdoftheprimarytable(syncWelding.getIdoftheprimarytable());
                syncWeldingDetailMapper.insert(syncWeldingDetail);
                List<SyncWeldingMrlRate> weldinfo = syncWeldingDetail.getWeldinfo();
                for (SyncWeldingMrlRate syncWeldingMrlRate : weldinfo) {
                    syncWeldingMrlRate.setConsumablesquorumchartid(UUID.randomUUID().toString());
                    syncWeldingMrlRate.setTheidofthesubtable(syncWeldingDetail.getTheidofthesubtable());
                    syncWeldingMrlRateMapper.insert(syncWeldingMrlRate);
                }
            }
        }
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void saveHtComponent(List<SyncHtComponent> syncHtComponents) {
        String ssbjguid = syncHtComponents.get(0).getSsbjguid();
        QueryWrapper<SyncHtComponent> wrapper = new QueryWrapper<>();
        wrapper.eq("ssbjguid", ssbjguid);
        if (syncHtComponentMapper.selectCount(wrapper) > 0) {
            logger.error("热处理零件清单同步成功->数据重复,ssbjguid:{}",ssbjguid);
            return;
        }
        for (SyncHtComponent syncHtComponent : syncHtComponents) {
            syncHtComponent.setId(UUID.randomUUID().toString());
            syncHtComponentMapper.insert(syncHtComponent);
            List<SyncHtComponentSub> heatdetail = syncHtComponent.getHeatdetail();
            for (SyncHtComponentSub syncHtComponentSub : heatdetail) {
                syncHtComponentSub.setId(UUID.randomUUID().toString());
                syncHtComponentSub.setParentid(syncHtComponent.getId());
                syncHtComponentSubMapper.insert(syncHtComponentSub);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void saveWeldProcedure(List<SyncWeldProcedure> syncWeldProcedures) {
        String ssbjguid = syncWeldProcedures.get(0).getSsbjguid();
        QueryWrapper<SyncWeldProcedure> wrapper = new QueryWrapper<>();
        wrapper.eq("ssbjguid", ssbjguid);
        if (syncWeldProcedureMapper.selectCount(wrapper) > 0) {
            logger.error("WI结构化数据同步成功->数据重复,ssbjguid:{}",ssbjguid);
            return;
        }
        for (SyncWeldProcedure syncWeldProcedure : syncWeldProcedures) {
            QueryWrapper<SyncWeldProcedure> existsWrapper = new QueryWrapper<>();
            wrapper.eq("id", syncWeldProcedure.getId());
            if (!syncWeldProcedureMapper.exists(existsWrapper)) {
                syncWeldProcedureMapper.insert(syncWeldProcedure);
            }
            List<SyncWeldProcedureSub> rclmx = syncWeldProcedure.getRclmx();
            for (SyncWeldProcedureSub syncWeldProcedureSub : rclmx) {
                QueryWrapper<SyncWeldProcedureSub> existsSyncWeldProcedureSubWrapper = new QueryWrapper<>();
                wrapper.eq("id", syncWeldProcedureSub.getId());
                if (!syncWeldProcedureSubMapper.exists(existsSyncWeldProcedureSubWrapper)) {
                    syncWeldProcedureSubMapper.insert(syncWeldProcedureSub);
                }
            }
        }
    }
}
