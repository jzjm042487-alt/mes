package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.gson.Gson;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.SwYthMapper;
import com.yuejun.domain.service.DgMomFgmComponentService;
import com.yuejun.domain.service.SwYthService;
import com.yuejun.util.ByteUtils;
import com.yuejun.util.JsonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.UnsupportedEncodingException;
import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class SwYthServiceImpl extends ServiceImpl<SwYthMapper, SwYthBean> implements SwYthService {


    @Autowired
    private SwYthMapper swYthMapper;


    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;


    /**
     * 保存三维一体化数据
     */
    @Override
    public void saveSwYth(SwYthPlus swYthPlus) {
        String bjth = swYthPlus.getBjth();
        String ssbjbb = swYthPlus.getSsbjbb();
        List<SwYthBean> swythbeanlist_temp = new ArrayList<>();
        //判断数据是否重复;
        //判断数据是升版还是重复推送；
        Map<String, Object> mapZD = new HashMap<>();
        mapZD.put("BJTH", bjth);
        mapZD.put("SSBJBB", ssbjbb);
        List<SwYthBean> swYthBeanList = swYthMapper.selectByMap(mapZD);
        if (swYthBeanList != null && swYthBeanList.size() > 0) {
            System.out.println("三维一体化数据重复推送,不做处理！！！");
        } else {
            if (swYthPlus.getData() != null && swYthPlus.getData().size() > 0) {
                List<SwYth> data = swYthPlus.getData();
                for (SwYth datum : data) {
                    SwYthBean swYthBean = new SwYthBean();
                    swYthBean.setID(UUID.randomUUID().toString());
                    swYthBean.setOID(datum.getOid());
                    if (datum.getDataStr() != null) {
                        swYthBean.setDATASTR(ByteUtils.stringToBytes(datum.getDataStr()));
                    }
                    swYthBean.setMASTEREDOID(datum.getMasteredOid());
                    swYthBean.setBRANCHID(datum.getBranchId());
                    swYthBean.setVERSION(datum.getVersion());
                    swYthBean.setPARTCODE(datum.getPartCode());
                    swYthBean.setBJTH(bjth);
                    swYthBean.setSSBJBB(ssbjbb);
                    swYthBean.setSSBJGUID(bjth + "-" + ssbjbb);
                    swYthBean.setMOMDATASTATE("0");
                    swYthBean.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                    swYthBean.setMOMCREATEEDIT_CREATEDON(new Date());
                    swYthBean.setMOMBY1("未整理");
                    swythbeanlist_temp.add(swYthBean);
                }
                saveBatch(swythbeanlist_temp);
            }
        }
    }


    @Override
    public void swDataJX() {
        //根据部件图号和版本查询三维数据;
        String bjth = "29G211MX";
        String ssbjbb = "D";
        try {
            //判断数据是否重复;
            //判断数据是升版还是重复推送；
            Map<String, Object> mapZD = new HashMap<>();
            mapZD.put("BJTH", bjth);
            mapZD.put("SSBJBB", ssbjbb);
            List<SwYthBean> swYthBeanList = swYthMapper.selectByMap(mapZD);
            if (swYthBeanList != null && swYthBeanList.size() > 0) {
                for (SwYthBean swYthBean : swYthBeanList) {
                    if (swYthBean.getDATASTR() != null) {
                        //零件图号
                        String partcode = swYthBean.getPARTCODE();
                        //根据部件图号查询查询对应零件的下级零件；
                        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findNextComponentListByCode(partcode,bjth,ssbjbb);
                        if(dgMomFgmComponentList == null || dgMomFgmComponentList.size() == 0){
                               continue;
                        }
                        byte[] datastr = swYthBean.getDATASTR();
                        String str2 = new String(datastr, "UTF-8");
                        Map map = JsonUtils.readJson2Object(str2, Map.class);
                        if (map.get("PipeNo-weldAreaTable") != null) {
                            List<Map<String, Object>> pipeNoWeldAreaTableList = (List<Map<String, Object>>) map.get("PipeNo-weldAreaTable");
                            for (Map<String, Object> stringObjectMap : pipeNoWeldAreaTableList) {
                               Map<String,Object> pipeinfoMap = (Map<String, Object>) stringObjectMap.get("Pipeinfo");
                                String cz111 = "空";
                                String lz111 = "空";
                                if(pipeinfoMap.get("MT") != null && !pipeinfoMap.get("MT").equals("")){
                                     cz111 = pipeinfoMap.get("MT").toString();
                                }
                                if(pipeinfoMap.get("LZ") != null && !pipeinfoMap.get("LZ").equals("")){
                                     lz111 = Integer.parseInt(pipeinfoMap.get("LZ").toString())+"";
                                }
                                //匹配零件；
                                for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                                    String clbz = dgMomFgmComponent.getCLBZ();
                                    if(clbz == null || clbz.equals("")){
                                        clbz = "空";
                                    }
                                    String len = dgMomFgmComponent.getLEN();
                                    if(len == null || len.equals("")){
                                        len = "空";
                                    }else{
                                        len = Integer.parseInt(len)+"";
                                    }

                                    if(lz111.equals(len) && cz111.equals(clbz)){
                                        //刚好匹配了这个零件
                                        StringBuilder stringBuilder = new StringBuilder("");
                                        List<Map> objects = (List<Map>) stringObjectMap.get("PipeNo-weldArea");
                                        for (Map object : objects) {
                                            String s = object.get("S").toString();
                                            String e = object.get("E").toString();
                                            stringBuilder.append(",[");
                                            stringBuilder.append(s);
                                            stringBuilder.append(",");
                                            stringBuilder.append(e);
                                            stringBuilder.append("]");
                                        }
                                        System.out.println(stringBuilder.substring(1,stringBuilder.length()));
                                        //更新零件清单；







                                        continue;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
