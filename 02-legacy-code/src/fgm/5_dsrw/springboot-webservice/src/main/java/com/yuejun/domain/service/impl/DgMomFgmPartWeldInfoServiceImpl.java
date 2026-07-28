package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPartWeldInfo;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMain;
import com.yuejun.domain.mapper.DgMomFgmPartWeldInfoMapper;
import com.yuejun.domain.service.DgMomFgmPartWeldInfoService;
import com.yuejun.domain.service.DgMomFgmWeldMainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 部件下所有的焊缝信息
 * 部件焊缝信息表
 */

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmPartWeldInfoServiceImpl extends ServiceImpl<DgMomFgmPartWeldInfoMapper, DgMomFgmPartWeldInfo> implements DgMomFgmPartWeldInfoService {

    @Autowired
    private DgMomFgmPartWeldInfoMapper dgMomFgmPartWeldInfoMapper;

    @Autowired
    private DgMomFgmWeldMainService dgMomFgmWeldMainService;


    /**
     * 部件焊缝表
     * 转
     * 焊材主表和明细表
     */
    @Override
    public void toGenerateWeldAndWeldDetailInfo() {
         int count = 1000 * 10;
         String momby3 = "已转焊缝主表";
         StringBuffer sql = new StringBuffer(" SELECT   " +
                 "   *    " +
                 " FROM   " +
                 "   DGMOMPTDGMOMFGMPARTWELD    " +
                 " WHERE   " +
                 "   MOMDATASTATE = 0    " +
                 "   AND MOMBY3 IS NULL   " +
                 "   AND ROWNUM <= "+count+" ");
        List<DgMomFgmPartWeldInfo>  dgMomFgmPartWeldInfoList =  dgMomFgmPartWeldInfoMapper.findPartWeldList(sql.toString());
        List<DgMomFgmWeldMain> dgMomFgmWeldMainList = new ArrayList<>();
        if(dgMomFgmPartWeldInfoList != null && dgMomFgmPartWeldInfoList.size() > 0){
            for (DgMomFgmPartWeldInfo dgMomFgmPartWeldInfo : dgMomFgmPartWeldInfoList) {
                 //焊缝主表
                 String id = UUID.randomUUID().toString();
                 DgMomFgmWeldMain dgMomFgmWeldMain = new DgMomFgmWeldMain();
                 dgMomFgmWeldMain.setID(id);
                 dgMomFgmWeldMain.setMOMWELDNAME(dgMomFgmPartWeldInfo.getMOMBY1()+"-->"+dgMomFgmPartWeldInfo.getMOMWELDTYPENAME());
                 dgMomFgmWeldMain.setMOMDATASTATE("0");
                 dgMomFgmWeldMain.setMOMBY1(dgMomFgmPartWeldInfo.getID());
                 dgMomFgmWeldMain.setVERSION(new Date());
                 dgMomFgmWeldMainList.add(dgMomFgmWeldMain);
                 //部件焊缝信息
                 dgMomFgmPartWeldInfo.setMOMWIID(id);
                 dgMomFgmPartWeldInfo.setMOMBY3(momby3);
            }
            //批量插入
            dgMomFgmWeldMainService.saveBatch(dgMomFgmWeldMainList);
            //批量更新
            saveOrUpdateBatch(dgMomFgmPartWeldInfoList);
        }
    }

    @Override
    public DgMomFgmPartWeldInfo findPartWeldInfo(String sql) {
        return dgMomFgmPartWeldInfoMapper.findPartWeldInfo(sql);
    }
}
