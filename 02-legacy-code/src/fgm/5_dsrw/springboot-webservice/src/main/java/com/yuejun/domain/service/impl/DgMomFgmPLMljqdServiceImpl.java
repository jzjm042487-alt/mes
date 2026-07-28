package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqdPlus;
import com.yuejun.domain.mapper.DgMomFgmPLMljqdMapper;
import com.yuejun.domain.service.DgMomFgmPLMljqdService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmPLMljqdServiceImpl extends ServiceImpl<DgMomFgmPLMljqdMapper, DgMomFgmPLMljqd> implements DgMomFgmPLMljqdService {

    private static final Logger log = LoggerFactory.getLogger(DgMomFgmPLMljqdServiceImpl.class);
    private static final String[] PROCESS_CODES = {"101", "102", "103", "104", "106", "201"};
    @Autowired
    private DgMomFgmPLMljqdMapper dgMomFgmPLMljqdMapper;

    @Override
    public void receiveLjqdData(DgMomFgmPLMljqdPlus dgMomFgmPLMljqdPlus) {
        Date date = new Date();
        List<DgMomFgmPLMljqd> ljqdList = dgMomFgmPLMljqdPlus.getData();
        //判断数据是升版还是重复推送；
        Map<String,Object> mapZD = new HashMap<>();
        mapZD.put("BJTH",dgMomFgmPLMljqdPlus.getBjth());
        mapZD.put("SSBJBB",dgMomFgmPLMljqdPlus.getSsbjbb());
        List<DgMomFgmPLMljqd> dgMomFgmPLMljqds = dgMomFgmPLMljqdMapper.selectByMap(mapZD);
        if(dgMomFgmPLMljqds!=null && dgMomFgmPLMljqds.size() > 0){
            System.out.println("部件数据重复推送,不做处理！！！");
        }else{
            int i = 1;
            for (DgMomFgmPLMljqd dgMomFgmPLMljqd : ljqdList) {
                if(dgMomFgmPLMljqd.getPROCESSNUMBER().equals("0")){
                   //顶层部件
                    if(dgMomFgmPLMljqd.getOUTWORKSHOP() != null && !dgMomFgmPLMljqd.getOUTWORKSHOP().equals("")){
                        //获取出产车间  格式内容  外委-101A
                        String outworkshop = dgMomFgmPLMljqd.getOUTWORKSHOP();
                        String formattedRoute = formatProcessRoute(outworkshop);
                        if(formattedRoute != null){
                            dgMomFgmPLMljqd.setOUTWORKSHOP(formattedRoute);
                        }
                    }
                }
                dgMomFgmPLMljqd.setZJLXH(i);
                dgMomFgmPLMljqd.setSSBJGUID(dgMomFgmPLMljqdPlus.getBjth()+"-"+dgMomFgmPLMljqdPlus.getSsbjbb());
                dgMomFgmPLMljqd.setSSBJBB(dgMomFgmPLMljqdPlus.getSsbjbb());
                dgMomFgmPLMljqd.setBJTH(dgMomFgmPLMljqdPlus.getBjth());
                dgMomFgmPLMljqd.setLCVERSION(date);
                dgMomFgmPLMljqd.setID(UUID.randomUUID().toString());
                dgMomFgmPLMljqd.setMOMDATASTATE("0");
                dgMomFgmPLMljqd.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                dgMomFgmPLMljqd.setMOMCREATEEDIT_CREATEDON(date);
                dgMomFgmPLMljqd.setMOMBY1("未整理");
                dgMomFgmPLMljqd.setMOMBY2(dgMomFgmPLMljqdPlus.getSsbjguiid());
                i++;
            }
            saveBatch(ljqdList);
        }
    }

    @Override
    public List<DgMomFgmPLMljqd> selectPLMljqdByMap(Map<String, Object> column_map) {
        return dgMomFgmPLMljqdMapper.selectByMap(column_map);
    }


    @Override
    public void updateClStatue(String ids) {
        dgMomFgmPLMljqdMapper.updateClStatue(ids);
    }

    @Override
    public List<ComponentListJk> findPartDrawing(String cj, String drawing) {
        return dgMomFgmPLMljqdMapper.findPartDrawing(drawing);
    }

    @Override
    public DgMomFgmPLMljqd findByPartDrawing(String drawing111) {
        if(drawing111 == null || drawing111.equals("")){
            return null;
        }
        Map<String,Object> map = new HashMap<>();
        map.put("BJTH",drawing111);
        map.put("PROCESSNUMBER","0");
        List<DgMomFgmPLMljqd> dgMomFgmPLMljqds = dgMomFgmPLMljqdMapper.selectByMap(map);
        if(dgMomFgmPLMljqds != null && dgMomFgmPLMljqds.size() > 0){
            return dgMomFgmPLMljqds.get(0);
        }
        return null;
    }

    @Override
    public DgMomFgmPLMljqd findLjqdByGy(String partlistid,String ssbjguid) {
        QueryWrapper<DgMomFgmPLMljqd> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("PROCESSPARTOID",partlistid);
        queryWrapper.eq("SSBJGUID",ssbjguid);
        return dgMomFgmPLMljqdMapper.selectOne(queryWrapper);
    }

    @Override
    public void updateGsClStatue(String ssbjguid) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTMOMDGFGMPLMLJQD   " +
                " SET momby2 = '管子工时数据已处理'   " +
                " WHERE  " +
                "  SSBJGUID = '"+ssbjguid+"'  ");
        dgMomFgmPLMljqdMapper.updateDataBySql(sql.toString());
    }

    @Override
    public int handleHistoryProcessRoute() {
        int totalUpdated = 0;
        QueryWrapper<DgMomFgmPLMljqd> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("PROCESSNUMBER", "0");
        queryWrapper.isNotNull("OUTWORKSHOP");
        List<DgMomFgmPLMljqd> records = dgMomFgmPLMljqdMapper.selectList(queryWrapper);
        for (DgMomFgmPLMljqd item : records) {
            String formattedRoute = formatProcessRoute(item.getOUTWORKSHOP());
            if(formattedRoute != null && !formattedRoute.equals(item.getOUTWORKSHOP())){
                item.setOUTWORKSHOP(formattedRoute);
                dgMomFgmPLMljqdMapper.updateById(item);
                totalUpdated++;
            }
        }
        log.info("历史工艺路线处理完成，更新记录数: {}", totalUpdated);
        return totalUpdated;
    }

    private String formatProcessRoute(String processroute){
        if(processroute == null || processroute.trim().equals("")){
            return null;
        }
        for (String code : PROCESS_CODES) {
            if(processroute.startsWith(code + "-")){
                return processroute;
            }
        }
        int firstIndex = Integer.MAX_VALUE;
        String firstCode = null;
        for (String code : PROCESS_CODES) {
            int index = processroute.indexOf(code);
            if(index >= 0 && index < firstIndex){
                firstIndex = index;
                firstCode = code;
            }
        }
        if(firstCode != null){
            return firstCode + "-" + processroute;
        }
        return "201";
    }

}
