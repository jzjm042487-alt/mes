package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmBom;
import com.yuejun.dgwebservice.bean.DgMomFgmPartWeldInfo;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMaterial;
import com.yuejun.domain.mapper.DgMomFgmWeldMaterialMapper;
import com.yuejun.domain.service.DgMomFgmBomService;
import com.yuejun.domain.service.DgMomFgmPartWeldInfoService;
import com.yuejun.domain.service.DgMomFgmWeldMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 *
 * 焊缝焊材消耗信息表
 * 原始表
 *
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmWeldMaterialServiceImp extends ServiceImpl<DgMomFgmWeldMaterialMapper, DgMomFgmWeldMaterial> implements DgMomFgmWeldMaterialService {


    @Autowired
    private DgMomFgmWeldMaterialMapper dgMomFgmWeldMaterialMapper;

    @Autowired
    private DgMomFgmBomService dgMomFgmBomService;

    @Autowired
    private DgMomFgmPartWeldInfoService dgMomFgmPartWeldInfoService;


    /**
     * 焊缝焊材信息表
     * 转换成
     * 部件焊缝表，焊材表
     */
    @Override
    public void toGeneratePartWeldAndWeldInfo() {
        List<DgMomFgmWeldMaterial> dgMomFgmWeldMaterialList_temp = new ArrayList<>();
        //定义处理部件的个数;
        int partCount = 100;
        StringBuffer sql = new StringBuffer(" SELECT  *  FROM   " +
                "   ( SELECT SSBJGUID FROM DGMOMPTDGMOMFGMHFHCXH WHERE MOMDATASTATE = 0 AND MOMBY1 IS NULL GROUP BY SSBJDH, SSBJBB, SSBJGUID )    " +
                "   WHERE  ROWNUM <= "+partCount+" ");
        //查询未转化的焊材信息;
        List<DgMomFgmWeldMaterial> dgMomFgmWeldMaterialList = dgMomFgmWeldMaterialMapper.selectWeldMaterialList(sql.toString());
        if(dgMomFgmWeldMaterialList != null && dgMomFgmWeldMaterialList.size() > 0){
            for (DgMomFgmWeldMaterial dgMomFgmWeldMaterial : dgMomFgmWeldMaterialList) {
                 String ssbjguid = dgMomFgmWeldMaterial.getSSBJGUID();
                 StringBuffer sql11 = new StringBuffer(" SELECT LJTH1,LJTH2,HFLX,HFBM    " +
                         " FROM   DGMOMPTDGMOMFGMHFHCXH    " +
                         " WHERE   " +
                         "   SSBJGUID = '"+ssbjguid+"'    " +
                         "   AND MOMDATASTATE = 0    " +
                         " GROUP BY   " +
                         "   LJTH1,LJTH2,HFLX,HFBM ");
                List<DgMomFgmWeldMaterial> dgMomFgmWeldMaterialList11 = dgMomFgmWeldMaterialMapper.selectWeldMaterialList(sql11.toString());
                if(dgMomFgmWeldMaterialList11 != null && dgMomFgmWeldMaterialList11.size() > 0){
                    List<DgMomFgmPartWeldInfo> dgMomFgmPartWeldInfoList = new ArrayList();
                    for (DgMomFgmWeldMaterial momFgmWeldMaterial : dgMomFgmWeldMaterialList11) {
                        DgMomFgmPartWeldInfo dgMomFgmPartWeldInfo = new DgMomFgmPartWeldInfo();
                        toGeneratePartWeldInfo(momFgmWeldMaterial,dgMomFgmPartWeldInfo,ssbjguid,dgMomFgmPartWeldInfoList,dgMomFgmWeldMaterialList_temp);
                    }
                    //批量插入到部件焊缝信息表
                    if(dgMomFgmPartWeldInfoList != null && dgMomFgmPartWeldInfoList.size() > 0){
                        dgMomFgmPartWeldInfoService.saveBatch(dgMomFgmPartWeldInfoList);
                    }
                    //更新焊缝焊材原始表
                    if(dgMomFgmWeldMaterialList_temp != null && dgMomFgmWeldMaterialList_temp.size() > 0){
                        dgMomFgmWeldMaterialMapper.updateWeldMaterialList(ssbjguid);
                    }
                }
            }
        }
    }

    @Override
    public List<DgMomFgmWeldMaterial> findWeldMaterialList(String sql) {
        return dgMomFgmWeldMaterialMapper.findWeldMaterialList(sql);
    }


    private void toGeneratePartWeldInfo(DgMomFgmWeldMaterial momFgmWeldMaterial, DgMomFgmPartWeldInfo dgMomFgmPartWeldInfo,
                                        String ssbjguid,List<DgMomFgmPartWeldInfo> dgMomFgmPartWeldInfoList,List<DgMomFgmWeldMaterial> dgMomFgmWeldMaterialList_temp) {
        //查询Bom信息;
        List<DgMomFgmBom> dgMomFgmBomList = dgMomFgmBomService.findBomInfo(ssbjguid);
        if(dgMomFgmBomList != null && dgMomFgmBomList.size() > 0){
            dgMomFgmPartWeldInfo.setMOMTOPBOMLEVEL(dgMomFgmBomList.get(0).getMOMLEVELCODE().substring(0,6));
            String ljth1 = momFgmWeldMaterial.getLJTH1();
            List<DgMomFgmBom> collect1 = dgMomFgmBomList.stream().filter(e -> e.getSEQNO().equals(ljth1)).collect(Collectors.toList());
            dgMomFgmPartWeldInfo.setMOMPARENTBOMID1(collect1.get(0).getMOMBOMID());
            dgMomFgmPartWeldInfo.setMOMPARENTDRAWING1(collect1.get(0).getDRAWING());
            dgMomFgmPartWeldInfo.setMOMPARENTMATERIAL1(collect1.get(0).getMRL());
            dgMomFgmPartWeldInfo.setMOMPARENTOUTDIAMETER1(collect1.get(0).getDIAMETER());
            dgMomFgmPartWeldInfo.setMOMPARENTWALLTHICKNESS1(collect1.get(0).getWALLTHICK());
            dgMomFgmPartWeldInfo.setMOMBY9(ljth1);
            String ljth2 = momFgmWeldMaterial.getLJTH2();
            List<DgMomFgmBom> collect2 = dgMomFgmBomList.stream().filter(e -> e.getSEQNO().equals(ljth2)).collect(Collectors.toList());
            dgMomFgmPartWeldInfo.setMOMPARENTBOMID2(collect2.get(0).getMOMBOMID());
            dgMomFgmPartWeldInfo.setMOMPARENTDRAWING2(collect2.get(0).getDRAWING());
            dgMomFgmPartWeldInfo.setMOMPARENTMATERIAL2(collect2.get(0).getMRL());
            dgMomFgmPartWeldInfo.setMOMPARENTOUTDIAMETER2(collect2.get(0).getDIAMETER());
            dgMomFgmPartWeldInfo.setMOMPARENTWALLTHICKNESS2(collect2.get(0).getWALLTHICK());
            dgMomFgmPartWeldInfo.setMOMHFBM(momFgmWeldMaterial.getHFBM());
            dgMomFgmPartWeldInfo.setID(UUID.randomUUID().toString());
            dgMomFgmPartWeldInfo.setMOMWELDTYPENAME(momFgmWeldMaterial.getHFLX());
            dgMomFgmPartWeldInfo.setMOMBY1(collect1.get(0).getSSBJDH().split("/")[0]);
            dgMomFgmPartWeldInfo.setMOMBY2(ssbjguid);
            dgMomFgmPartWeldInfo.setMOMBY10(ljth2);
            dgMomFgmPartWeldInfo.setMOMDATASTATE("0");
            dgMomFgmPartWeldInfo.setVERSION(new Date());
            momFgmWeldMaterial.setMOMBY1("已转化部件焊缝信息!!!");
            dgMomFgmWeldMaterialList_temp.add(momFgmWeldMaterial);
            dgMomFgmPartWeldInfoList.add(dgMomFgmPartWeldInfo);
        }
    }







}
