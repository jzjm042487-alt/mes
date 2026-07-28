package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgyk;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import com.yuejun.domain.mapper.DgMomFgmPLMgykMapper;
import com.yuejun.domain.service.DgMomFgmPLMgykService;
import com.yuejun.domain.service.DgMomFgmPLMgykmxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmPLMgykServiceImpl extends ServiceImpl<DgMomFgmPLMgykMapper, DgMomFgmPLMgyk> implements DgMomFgmPLMgykService {

    @Autowired
    private DgMomFgmPLMgykmxService dgMomFgmPLMgykmxService;

    @Override
    public void supplementCardNameHz() {
        // 分页查询工艺卡数据，每次处理100条
        int pageSize = 100;
        int batchNo = 0;
        int updatedCount = 0;

        while (true) {
            // 分页查询：仅 CARDNAMEHZ 为空、且有对应工序且 CARDNAME 有值的工艺卡
            Page<DgMomFgmPLMgyk> page = new Page<>(1, pageSize);
            LambdaQueryWrapper<DgMomFgmPLMgyk> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.select(DgMomFgmPLMgyk::getID)
                    .and(w -> w.isNull(DgMomFgmPLMgyk::getCARDNAMEHZ)
                            .or()
                            .eq(DgMomFgmPLMgyk::getCARDNAMEHZ, ""))
                    .exists("SELECT 1 FROM DGMOMPTMOMDGFGMPLMGYKMX m WHERE m.PARENTID = DGMOMPTMOMDGFGMPLMGYK.ID AND m.CARDNAME IS NOT NULL");
            
            Page<DgMomFgmPLMgyk> cardPage = this.page(page, queryWrapper);
            
            List<DgMomFgmPLMgyk> cardList = cardPage.getRecords();

            if (cardList == null || cardList.isEmpty()) {
                break;
            }

            List<String> cardIds = new ArrayList<>();
            for (DgMomFgmPLMgyk card : cardList) {
                cardIds.add(card.getID());
            }

            // 批量查询工序信息，只查询核心字段
            LambdaQueryWrapper<DgMomFgmPLMgykmx> kmxQueryWrapper = new LambdaQueryWrapper<>();
            kmxQueryWrapper.select(DgMomFgmPLMgykmx::getPARENTID, DgMomFgmPLMgykmx::getCARDNAME, DgMomFgmPLMgykmx::getSERIALNUMBER)
                    .in(DgMomFgmPLMgykmx::getPARENTID, cardIds)
                    .isNotNull(DgMomFgmPLMgykmx::getCARDNAME)
                    .orderByAsc(DgMomFgmPLMgykmx::getPARENTID, DgMomFgmPLMgykmx::getSERIALNUMBER);

            List<DgMomFgmPLMgykmx> allProcessList = dgMomFgmPLMgykmxService.list(kmxQueryWrapper);

            // 按PARENTID分组，只取每组第一条
            Map<String, String> cardNameHzMap = new HashMap<>();
            for (DgMomFgmPLMgykmx process : allProcessList) {
                if (!cardNameHzMap.containsKey(process.getPARENTID())) {
                    cardNameHzMap.put(process.getPARENTID(), process.getCARDNAME());
                }
            }

            // 批量更新
            for (String cardId : cardIds) {
                if (cardNameHzMap.containsKey(cardId)) {
                    LambdaUpdateWrapper<DgMomFgmPLMgyk> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.eq(DgMomFgmPLMgyk::getID, cardId)
                            .and(w -> w.isNull(DgMomFgmPLMgyk::getCARDNAMEHZ)
                                    .or()
                                    .eq(DgMomFgmPLMgyk::getCARDNAMEHZ, ""))
                            .set(DgMomFgmPLMgyk::getCARDNAMEHZ, cardNameHzMap.get(cardId));
                    this.update(updateWrapper);
                    updatedCount++;
                }
            }

            batchNo++;
            System.out.println("第 " + batchNo + " 批处理完成，累计更新 " + updatedCount + " 条");
        }

        System.out.println("全量补充完成，共更新 " + updatedCount + " 条工艺卡数据");
    }

}
