package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPartWeldInfo;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldDetail;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMain;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMaterial;
import com.yuejun.domain.mapper.DgMomFgmWeldMainMapper;
import com.yuejun.domain.service.DgMomFgmPartWeldInfoService;
import com.yuejun.domain.service.DgMomFgmWeldDetailService;
import com.yuejun.domain.service.DgMomFgmWeldMainService;
import com.yuejun.domain.service.DgMomFgmWeldMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 焊缝主表
 * 记录的是谁和谁焊
 */

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmWeldMainServiceImpl extends ServiceImpl<DgMomFgmWeldMainMapper, DgMomFgmWeldMain> implements DgMomFgmWeldMainService {



    @Autowired
    private DgMomFgmWeldMainMapper dgMomFgmWeldMainMapper;

    @Autowired
    private DgMomFgmPartWeldInfoService dgMomFgmPartWeldInfoService;

    @Autowired
    private DgMomFgmWeldMaterialService dgMomFgmWeldMaterialService;

    @Autowired
    private DgMomFgmWeldDetailService dgMomFgmWeldDetailService;


    /**
     *
     * 焊材主表
     * 转
     * 焊材明细表
     */
    @Override
    public void toGenerateWeldDetailInfo() {
        int count = 1000 * 10;
        List<DgMomFgmWeldMain> dgMomFgmWeldMainList_update = new ArrayList<>();
        String momby2 = "已生成焊缝焊材明细!";
        //查询焊材主表
        StringBuffer sql = new StringBuffer(" SELECT   " +
                "   *    " +
                " FROM   " +
                "   DGMOMPTDGMOMFGMWELDMAIN    " +
                " WHERE   " +
                "   MOMDATASTATE = 0    " +
                "   AND MOMBY2 IS NULL    " +
                "   AND ROWNUM <= "+count+" ");
        List<DgMomFgmWeldMain> dgMomFgmWeldMainList = dgMomFgmWeldMainMapper.findWeldInfoList(sql.toString());
        if(dgMomFgmWeldMainList != null && dgMomFgmWeldMainList.size() > 0){
            for (DgMomFgmWeldMain dgMomFgmWeldMain : dgMomFgmWeldMainList) {
                List<DgMomFgmWeldDetail> dgMomFgmWeldDetailList = new ArrayList<>();
                String partWeldId = dgMomFgmWeldMain.getMOMBY1();
                //查询谁和谁焊接，并且用什么焊接方法及焊材信息;
                StringBuffer sql2 = new StringBuffer(" SELECT   " +
                        "   WEL.MOMWELDTYPENAME,   " +
                        "   COM.SEQNO,   " +
                        "   COM2.SEQNO AS SEQNO2,   " +
                        "   COM.SSBJGUID    " +
                        " FROM   " +
                        "   DGMOMPTDGMOMFGMPARTWELD WEL   " +
                        "   LEFT JOIN DGMOMPTDGFGMBOM BOM ON WEL.MOMPARENTBOMID1 = BOM.MOMBOMID   " +
                        "   LEFT JOIN DGMOMPTDGFGMCOMPONENT COM ON COM.ID = BOM.MOMCOMPONENTGID   " +
                        "   LEFT JOIN DGMOMPTDGFGMBOM BOM2 ON WEL.MOMPARENTBOMID2 = BOM2.MOMBOMID   " +
                        "   LEFT JOIN DGMOMPTDGFGMCOMPONENT COM2 ON COM2.ID = BOM2.MOMCOMPONENTGID    " +
                        " WHERE   " +
                        "   WEL.ID = '"+partWeldId+"' ");
                DgMomFgmPartWeldInfo dgMomFgmPartWeldInfo =  dgMomFgmPartWeldInfoService.findPartWeldInfo(sql2.toString());
                if(dgMomFgmPartWeldInfo!=null){
                    //查询焊缝焊材消耗表;
                    StringBuffer sql3  = new StringBuffer(" SELECT   " +
                            "   *    " +
                            " FROM   " +
                            "   DGMOMPTDGMOMFGMHFHCXH    " +
                            " WHERE   " +
                            "   MOMDATASTATE = 0    " +
                            "   AND SSBJGUID = '"+dgMomFgmPartWeldInfo.getSSBJGUID()+"'    " +
                            "   AND LJTH1 = '"+dgMomFgmPartWeldInfo.getSEQNO()+"'    " +
                            "   AND LJTH2 = '"+dgMomFgmPartWeldInfo.getSEQNO2()+"'    " +
                            "   AND HFLX = '"+dgMomFgmPartWeldInfo.getMOMWELDTYPENAME()+"' ");
                    List<DgMomFgmWeldMaterial> dgMomFgmWeldMaterialList = dgMomFgmWeldMaterialService.findWeldMaterialList(sql3.toString());
                    if(dgMomFgmWeldMaterialList != null && dgMomFgmWeldMaterialList.size() > 0){
                        dgMomFgmWeldMain.setMOMBY2(momby2);
                        dgMomFgmWeldMainList_update.add(dgMomFgmWeldMain);
                        //循环封装焊接明细;
                        for (DgMomFgmWeldMaterial dgMomFgmWeldMaterial : dgMomFgmWeldMaterialList) {
                            DgMomFgmWeldDetail dgMomFgmWeldDetail = new DgMomFgmWeldDetail();
                            dgMomFgmWeldDetail.setID(UUID.randomUUID().toString());
                            dgMomFgmWeldDetail.setPARENTID(dgMomFgmWeldMain.getID());
                            dgMomFgmWeldDetail.setMOMWELDMETHODNAME(dgMomFgmWeldMaterial.getHJFF());
                            dgMomFgmWeldDetail.setMOMWELDMATERIALTYPE(dgMomFgmWeldMaterial.getHCMC());
                            dgMomFgmWeldDetail.setMOMWELDMATERIALPH(dgMomFgmWeldMaterial.getHCPH());
                            dgMomFgmWeldDetail.setMOMWELDMATERIALGG(dgMomFgmWeldMaterial.getHCGG());
                            String hcde = dgMomFgmWeldMaterial.getHCDE();
                            if(hcde == null || hcde.equals("")){
                                dgMomFgmWeldDetail.setMOMWELDMATERIALYL(0.0000);
                            }else {
                                dgMomFgmWeldDetail.setMOMWELDMATERIALYL(Double.parseDouble(hcde));
                            }
                            dgMomFgmWeldDetail.setMOMDATASTATE("0");
                            dgMomFgmWeldDetailList.add(dgMomFgmWeldDetail);
                        }
                    }
                }
                //批量保存焊缝明细
                if(dgMomFgmWeldDetailList != null && dgMomFgmWeldDetailList.size() > 0){
                    dgMomFgmWeldDetailService.saveBatch(dgMomFgmWeldDetailList);
                }
            }
            //批量更新主表
            if(dgMomFgmWeldMainList_update != null && dgMomFgmWeldMainList_update.size() > 0){
                saveOrUpdateBatch(dgMomFgmWeldMainList_update);
            }
        }
    }
}
