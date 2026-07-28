package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomFgmBzComponentMapper;
import com.yuejun.domain.service.DgMomFgmBzComponentService;
import com.yuejun.domain.service.DgMomFgmComponentService;
import com.yuejun.domain.service.DgMomFgmPLMwlService;
import com.yuejun.domain.service.DgMomFgmScadaToMomService;
import com.yuejun.util.JsonUtils;
import com.yuejun.util.Okhttp3;
import com.yuejun.util.StringUtilPlus;
import org.apache.cxf.wsdl11.SOAPBindingUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-13 16:48
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmBzComponentServiceImpl extends ServiceImpl<DgMomFgmBzComponentMapper, DgMomFgmBzComponent> implements DgMomFgmBzComponentService {


    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;

    @Autowired
    private DgMomFgmBzComponentService dgMomFgmBzComponentService;

    @Autowired
    private DgMomFgmBzComponentMapper dgMomFgmBzComponentMapper;

    @Autowired
    private DgMomFgmScadaToMomService dgMomFgmScadaToMomService;

    @Autowired
    private DgMomFgmPLMwlService dgMomFgmPLMwlService;

    /**
     * 零件清单转标准产品（物料表）
     */
    @Override
    public void componentListToBzComponentList(String cj, String drawing) {
        //查询一批零件清单数据，按照
        //每次处理10W数据
        int datacount = 1000 * 10 * 10;
        List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentList(datacount, cj, drawing);
        List<DgMomFgmComponent> dgMomFgmComponentList_temp = new ArrayList<>();
        if (!dgMomFgmComponentList.isEmpty()) {
            String uda10 = "已转化标准产品";
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                dgMomFgmComponentList_temp.add(dgMomFgmComponent);
                if (dgMomFgmComponentList_temp.size() == 1000) {
                    dgMomFgmComponentService.batchUpdateComponentList(uda10, dgMomFgmComponentList_temp.stream().map(DgMomFgmComponent::getID).collect(Collectors.joining(",")));
                    dgMomFgmComponentList_temp.clear();
                }
            }
            if (dgMomFgmComponentList_temp.size() > 0) {
                dgMomFgmComponentService.batchUpdateComponentList(uda10, dgMomFgmComponentList_temp.stream().map(DgMomFgmComponent::getID).collect(Collectors.joining(",")));
                dgMomFgmComponentList_temp.clear();
            }
            //按照一定规则进行分组；
            //0.零件编码
            //1.图号 DRAWING     2.零件名称 COMPNAME      3.材料 MRL          4.单重 SINGLEWEIGHT   5.直径 DIAMETER
            //6.壁厚 WALLTHICK   7.长度    LEN            8. 宽度 WIDTH       9.高度 HEIGHT         10. 厚度 THICK
            //11.版本 MOMVERSION(去除)    12.所属部件版本 SSBJBB(去除)         13.所属零件版本 SSlJBB(去除)     14.零件类别 LJLB
            for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {

                //零件编码
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getCOMPCODE())) {
                    dgMomFgmComponent.setCOMPCODE("空");
                }
                //1.图号 DRAWING
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getDRAWING())) {
                    dgMomFgmComponent.setDRAWING("空");
                }
                //零件名称 COMPNAME
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getCOMPNAME())) {
                    dgMomFgmComponent.setCOMPNAME("空");
                }
                //材料 MRL
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getMRL())) {
                    dgMomFgmComponent.setMRL("空");
                }
                //单重 SINGLEWEIGHT
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getSINGLEWEIGHT())) {
                    dgMomFgmComponent.setSINGLEWEIGHT("0");
                }
                //直径 DIAMETER
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getDIAMETER())) {
                    dgMomFgmComponent.setDIAMETER("0");
                }
                //壁厚 WALLTHICK
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getWALLTHICK())) {
                    dgMomFgmComponent.setWALLTHICK("0");
                }
                //长度    LEN
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getLEN())) {
                    dgMomFgmComponent.setLEN("0");
                }
                //宽度 WIDTH
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getWIDTH())) {
                    dgMomFgmComponent.setWIDTH("0");
                }
                //高度 HEIGHT
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getHEIGHT())) {
                    dgMomFgmComponent.setHEIGHT("0");
                }
                //厚度 THICK
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getTHICK())) {
                    dgMomFgmComponent.setTHICK("0");
                }

                //零件类别 LJLB
                if (StringUtilPlus.isEmpty(dgMomFgmComponent.getLJLB())) {
                    dgMomFgmComponent.setLJLB("空");
                }

                String ssbjguid = dgMomFgmComponent.getSSBJGUID();



                String componentCodeKey = ssbjguid != null && ssbjguid.contains("MX")
                        ? dgMomFgmComponent.getCOMPCODE() + "dg"
                        : "";

                dgMomFgmComponent.setUDA1(
                        componentCodeKey
                                + dgMomFgmComponent.getDRAWING() + "dg"
                                + dgMomFgmComponent.getCOMPNAME() + "dg"
                                + dgMomFgmComponent.getMRL() + "dg"
                                + dgMomFgmComponent.getSINGLEWEIGHT() + "dg"
                                + dgMomFgmComponent.getDIAMETER() + "dg"
                                + dgMomFgmComponent.getWALLTHICK() + "dg"
                                + dgMomFgmComponent.getLEN() + "dg"
                                + dgMomFgmComponent.getWIDTH() + "dg"
                                + dgMomFgmComponent.getHEIGHT() + "dg"
                                + dgMomFgmComponent.getTHICK() + "dg"
                                + dgMomFgmComponent.getLJLB() + "dg");
            }
            //数据分组
            Map<String, List<DgMomFgmComponent>> collect = dgMomFgmComponentList.stream().collect(Collectors.groupingBy(DgMomFgmComponent::getUDA1));
            for (String s : collect.keySet()) {
                DgMomFgmComponent dgMomFgmComponent = collect.get(s).get(0);
                //判断该零件是否存在；
                Map<String, Object> column_map = new HashMap<>();
                column_map.put("MOMBY1", s);
                DgMomFgmBzComponent dgMomFgmBzComponent = dgMomFgmBzComponentService.findDgMomFgmBzComponentObject(column_map);
                if (dgMomFgmBzComponent != null && dgMomFgmBzComponent.getID() != null) {
                    //该标准产品已存在，不做处理
                    System.out.println("=============================该标准产品已存在，不做处理");
                } else {
                    //封装标准产品；
                    DgMomFgmBzComponent dgMomFgmBzComponent_temp = new DgMomFgmBzComponent();
                    dgMomFgmBzComponent_temp.setID(UUID.randomUUID().toString());
                    dgMomFgmBzComponent_temp.setVERSION(new Date());
                    dgMomFgmBzComponent_temp.setMOMCOMPONENTCODE(dgMomFgmComponent.getCOMPCODE());
                    dgMomFgmBzComponent_temp.setMOMBY1(s);
                    dgMomFgmBzComponent_temp.setMOMCREATEEDIT("admin");
                    dgMomFgmBzComponent_temp.setMOMDATASTATE(0 + "");
                    dgMomFgmBzComponent_temp.setMOMCOMPONENTDRAWING(dgMomFgmComponent.getDRAWING());
                    dgMomFgmBzComponent_temp.setMOMCOMPONENTNAME(dgMomFgmComponent.getCOMPNAME());
                    dgMomFgmBzComponent_temp.setMOMMATERIAL(dgMomFgmComponent.getMRL());
                    dgMomFgmBzComponent_temp.setMOMDIAMETER(dgMomFgmComponent.getDIAMETER());
                    dgMomFgmBzComponent_temp.setMOMWALLTHICKNESS(dgMomFgmComponent.getWALLTHICK());
                    dgMomFgmBzComponent_temp.setMOMSINGLEWEIGHT(dgMomFgmComponent.getSINGLEWEIGHT());
//                    dgMomFgmBzComponent_temp.setMOMVERSIONNUMBER(dgMomFgmComponent.getMOMVERSION());
                    dgMomFgmBzComponent_temp.setMOMMATERIALCLASSES(dgMomFgmComponent.getPLMNAME());   //零件类型
                    dgMomFgmBzComponent_temp.setMOMCOMPONENTLENGTH(dgMomFgmComponent.getLEN());
                    dgMomFgmBzComponent_temp.setMOMCOMPONENTWIDTH(dgMomFgmComponent.getWIDTH());
                    dgMomFgmBzComponent_temp.setMOMCOMPONENTHEIGHT(dgMomFgmComponent.getHEIGHT());
                    dgMomFgmBzComponent_temp.setMOMTHICK(dgMomFgmComponent.getTHICK());
//                    dgMomFgmBzComponent_temp.setMOMSSBJBB(dgMomFgmComponent.getSSBJBB());
//                    dgMomFgmBzComponent_temp.setMOMSSLJBB(dgMomFgmComponent.getSSLJBB());
                    dgMomFgmBzComponent_temp.setMOMBY5(dgMomFgmComponent.getLJLB());
                    dgMomFgmBzComponentService.save(dgMomFgmBzComponent_temp);
                }
            }
        }

    }

    @Override
    public DgMomFgmBzComponent findDgMomFgmBzComponentObject(Map<String, Object> column_map) {
        List<DgMomFgmBzComponent> dgMomFgmBzComponents = dgMomFgmBzComponentMapper.selectByMap(column_map);
        if (!dgMomFgmBzComponents.isEmpty()) {
            return dgMomFgmBzComponents.get(0);
        }
        return null;
    }

    @Override
    public DgMomFgmBzComponent findLatestDgMomFgmBzComponentObject(Map<String, Object> column_map) {
        LambdaQueryWrapper<DgMomFgmBzComponent> queryWrapper = new LambdaQueryWrapper<>();
        Object momby1 = column_map.get("MOMBY1");
        if (momby1 != null) {
            queryWrapper.eq(DgMomFgmBzComponent::getMOMBY1, momby1);
        }
        queryWrapper.orderByDesc(DgMomFgmBzComponent::getVERSION).last("FETCH FIRST 1 ROWS ONLY");
        return dgMomFgmBzComponentMapper.selectOne(queryWrapper);
    }


    /**
     * 同步物料信息
     * MOM->SCADA
     */
    @Override
    public void momToScadaComponentList() {
        //查询物料信息表;
        Integer count = 2;
        List<DgMomFgmBzComponent> dgMomFgmBzComponents = dgMomFgmBzComponentMapper.findBzComponentList(count);
        if (dgMomFgmBzComponents != null && dgMomFgmBzComponents.size() > 0) {
            for (DgMomFgmBzComponent dgMomFgmBzComponent : dgMomFgmBzComponents) {
                Map<String, Object> paramMap = new HashMap<>();
                paramMap.put("material_id", dgMomFgmBzComponent.getID());
                paramMap.put("name", dgMomFgmBzComponent.getMOMCOMPONENTNAME());
                paramMap.put("code", dgMomFgmBzComponent.getMOMCOMPONENTCODE());
                paramMap.put("quality", dgMomFgmBzComponent.getMOMMATERIAL());    // 材质SA-213S30432
                paramMap.put("specification", null);                              // 规格
                paramMap.put("length", dgMomFgmBzComponent.getMOMCOMPONENTLENGTH());
                paramMap.put("weight", dgMomFgmBzComponent.getMOMSINGLEWEIGHT());
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);

//                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("POST", param, "material", "MOM新增同步物料信息到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomFgmBzComponentMapper.updateTbStatus(dgMomFgmBzComponent.getID());
            }
        }
    }

    /**
     * 一体化平台物料信息同步
     */
    @Override
    public void wlToBzComponentList(String cj, String drawing) {
        //查询指定未转化的部件的物料信息；

        Map<String, Object> column_map = new HashMap<>();
        column_map.put("BJTH", drawing);
        column_map.put("MOMDATASTATE", "0");
        column_map.put("MOMBY1", "未处理");
        List<DgMomFgmPLMwl> wlList = dgMomFgmPLMwlService.selectPLMwlByMap(column_map);
        if (wlList != null && wlList.size() > 0) {
            List<DgMomFgmBzComponent> bzComponentList = new ArrayList<>();
            //封装字段匹配业务;
            for (DgMomFgmPLMwl dgMomFgmPLMwl : wlList) {
                DgMomFgmBzComponent bzComponent = new DgMomFgmBzComponent();
                bzComponent.setID(UUID.randomUUID().toString());
                bzComponent.setMOMDATASTATE("0");
                bzComponent.setMOMBY2("一体化平台");
                //零件编码
                bzComponent.setMOMCOMPONENTCODE(dgMomFgmPLMwl.getPARTNUMBER());
                //零件图号
                bzComponent.setMOMCOMPONENTDRAWING(dgMomFgmPLMwl.getCADCODE());
                //高度
                //bzComponent.setMOMCOMPONENTHEIGHT();
                //长度
                //bzComponent.setMOMCOMPONENTLENGTH();
                //零件名称
                bzComponent.setMOMCOMPONENTNAME(dgMomFgmPLMwl.getPARTNAME());
                //宽度
                //bzComponent.setMOMCOMPONENTWIDTH();
                //dgMomFgmPLMwl.getDESCRISPECI().replace("φ", "").split("×")[0])
                if(StringUtilPlus.isNotEmpty(dgMomFgmPLMwl.getDESCRISPECI())){
                    //直径
                    bzComponent.setMOMDIAMETER(dgMomFgmPLMwl.getDESCRISPECI().replace("φ", "").split("×")[0]);
                    //壁厚
                    bzComponent.setMOMWALLTHICKNESS(dgMomFgmPLMwl.getDESCRISPECI().replace("φ", "").split("×")[1]);
                }
                //一体化平台物料ID
                bzComponent.setMOMINTEGRATEDPLATFORMLD(dgMomFgmPLMwl.getID());
                //材质
                bzComponent.setMOMMATERIAL(dgMomFgmPLMwl.getMATERIAL());
                //零件类别
                bzComponent.setMOMMATERIALCLASSES(dgMomFgmPLMwl.getTYPE());
                //单重
                //bzComponent.setMOMSINGLEWEIGHT();
                //规格
                bzComponent.setMOMSPECIFICATION(dgMomFgmPLMwl.getDESCRISPECI());
                //所属部件版本
                bzComponent.setMOMSSBJBB(dgMomFgmPLMwl.getSSBJBB());
                //所属零件版本
                bzComponent.setMOMSSLJBB(dgMomFgmPLMwl.getSSBJBB());
                //厚度
                //bzComponent.setMOMTHICK();
                //版本号
                bzComponent.setMOMVERSIONNUMBER(dgMomFgmPLMwl.getSSBJBB());
                //数据所属车间
                //bzComponent.setMOMWORKSHOPLD();
                //版本VERSION时间
                bzComponent.setVERSION(new Date());
                bzComponentList.add(bzComponent);
            }
            //批量保存物料信息；
            saveBatch(bzComponentList);
            //批量更新一体化平台物料解析状态；
            String ids = wlList.stream().map(DgMomFgmPLMwl::getID).collect(Collectors.joining(","));
            dgMomFgmPLMwlService.updateJxStatue(ids);
        }

    }
}
