package com.yuejun.domain.service.impl;

import com.alibaba.druid.VERSION;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.ComponentList;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMwl;
import com.yuejun.domain.mapper.ComponentListMapper;
import com.yuejun.domain.service.ComponentListService;
import com.yuejun.domain.service.DgMomFgmPLMljqdService;
import com.yuejun.util.StringUtilPlus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Transactional(rollbackFor = Exception.class)
@Service
public class ComponentListServiceImpl extends ServiceImpl<ComponentListMapper, ComponentList> implements ComponentListService {

    private static final Logger log = LoggerFactory.getLogger(ComponentListServiceImpl.class);
    private static final String[] PROCESS_CODES = {"101", "102", "103", "104", "106", "201"};

    @Autowired
    private ComponentListMapper componentListMapper;

    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;

    /**
     * 零件清单同步
     * 不接收重复数据，但是升版数据接收；
     */
    @Override
    public void syncComponentList(List<ComponentList> allData) {
        //判断是否重复同步;
        String ssbjguid = allData.get(0).getSSBJGUID();
        String bb = allData.get(0).getBB();
        String capprevision = allData.get(0).getCAPPREVISION();
        Map<String,Object>  column_map = new HashMap<>();
        column_map.put("SSBJGUID",ssbjguid);
        column_map.put("VERSION",bb);
        column_map.put("CAPPREVISION",capprevision);
        column_map.put("IS_DELETE",0);
        List<ComponentList> componentList = componentListMapper.selectByMap(column_map);
        if(componentList != null && componentList.size() > 0){
            System.out.println(ssbjguid+":零件清单已同步,本次不做处理！！!");
        }else{
            //批量插入
            saveBatch(allData);
        }
    }

    /**
     * 一体化平台零件清单信息同步
     */
    @Override
    public void PLMtoGenerateLjqd(String cj, String drawing) {

        Map<String, Object> column_map = new HashMap<>();
        if(!StringUtilPlus.isEmpty(drawing)){
            column_map.put("BJTH", drawing);
        }
        column_map.put("MOMDATASTATE", "0");
        column_map.put("MOMBY1", "未整理");

        List<DgMomFgmPLMljqd> ljqdList = dgMomFgmPLMljqdService.selectPLMljqdByMap(column_map);
        if (ljqdList != null && ljqdList.size() > 0) {
            List<ComponentList> componentTempList = new ArrayList<>();
            for (DgMomFgmPLMljqd dgMomFgmPLMljqd : ljqdList) {
                ComponentList componentlist = new ComponentList();
                componentlist.setWLID(dgMomFgmPLMljqd.getBJID());      //一体化平台物料id
                componentlist.setUDA6(dgMomFgmPLMljqd.getID());        //一体化平台零件清单的id(自己生成的)
                componentlist.setUDA7(dgMomFgmPLMljqd.getPROCESSPARTOID());//一体化平台零件清单的id        //processpartoid  工艺零件清单行ID  processpartdetailoid 工艺清单行ID
                componentlist.setGID(UUID.randomUUID().toString());    //MOM零件清单ID
                //文件号       FILE_NO
                //componentlist.setWJH();
                //版本         VERSION
                componentlist.setBB(dgMomFgmPLMljqd.getSSBJBB());
                //出产车间      CCCJ
                componentlist.setCCCJ(dgMomFgmPLMljqd.getOUTWORKSHOP());
                //序号         SEQ_NO
                componentlist.setXH(dgMomFgmPLMljqd.getPROCESSNUMBER());
                //图号         DRAWING
                componentlist.setTH(dgMomFgmPLMljqd.getCADCODE());
                //零件编码      COMP_CODE
                componentlist.setLJBM(dgMomFgmPLMljqd.getPARTCODE());
                //零件名称      COMP_NAME
                componentlist.setLJMC(dgMomFgmPLMljqd.getNAME());
                //PLM名称      PLM_NAME
                //componentlist.setPLMMC();
                //设计数量      QTY
                componentlist.setSJSL(dgMomFgmPLMljqd.getNUM());
                //材料         MRL
                componentlist.setCL(dgMomFgmPLMljqd.getMATERIELMARK());
                //单重         SINGLE_WEIGHT
                componentlist.setDZ(dgMomFgmPLMljqd.getWEIGHT());
                //总重         SUM_WEIGHT
                componentlist.setZZ(dgMomFgmPLMljqd.getTOTALWEIGHT());
                //物料          WL
                //componentlist.setWL();
                //直径         DIAMETER
                componentlist.setZJ(dgMomFgmPLMljqd.getUSEMATERIALDIAMETER());
                //壁厚         WALL_THICK
                componentlist.setBH(dgMomFgmPLMljqd.getUSEMATERIALTHICKNESS());

                //长度         LEN
                componentlist.setCD(dgMomFgmPLMljqd.getUSEMATERIALLENGTH());
                //宽度         WIDTH
                componentlist.setKD(dgMomFgmPLMljqd.getUSEMATERIALWIDTH());
                //高度         HEIGHT
                //componentlist.setGD();
                //厚度         THICK
                componentlist.setBH(dgMomFgmPLMljqd.getUSEMATERIALTHICKNESS());
                //下料尺寸      BLANK_SIZE
                componentlist.setXLCC(dgMomFgmPLMljqd.getUSEMATERIALSIZE());
                //工艺路线      ROUTE_LINE
                componentlist.setGYLX(dgMomFgmPLMljqd.getPROCESSROUTE());
                //工艺备注      GYBZ
                componentlist.setGYBZ(dgMomFgmPLMljqd.getPROCESSREMARK());
                //工艺数量      GYSL
                componentlist.setGYSL(dgMomFgmPLMljqd.getUSEMATERIALMERGE());
                //材料备注      CLBZ
                componentlist.setCLBZ(dgMomFgmPLMljqd.getMATERIALREMARK());
                //设计备注      SJBZ
                componentlist.setSJBZ(dgMomFgmPLMljqd.getDESIGNREMARK());
                //定额         DE
                //componentlist.setDE();
                //T5零件代号    T5LJDH
                //componentlist.setT5LJDH();
                //记录序号      JLXH
                componentlist.setJLXH(dgMomFgmPLMljqd.getZJLXH().toString());
                //PLM零件规格   PLM_GUIGE
                componentlist.setPLM_GUIGE(dgMomFgmPLMljqd.getDESIGNSIZE());
                //零件类别      LJLB
                componentlist.setLJLB(dgMomFgmPLMljqd.getBOMPARTTYPE());
                //物料         WL
                //componentlist.setWL();
                //部件GUID     BJGUID
                componentlist.setBJGUID(dgMomFgmPLMljqd.getMOMBY2());
                //CAPP工艺文件GUID   FILEGUID
                //componentlist.setFILEGUID();
                //CAPP工艺文件ID     FILEID
                //componentlist.setFILEID();
                //CAPP工艺文件代号    CODE
                //componentlist.setCODE();
                //CAPP工艺文件版本    CAPPREVISION
                //componentlist.setCAPPREVISION();
                //所属零件GUID       SSLJGUID
                //componentlist.setSSLJGUID(dgMomFgmPLMljqd.getSSBJGUID());
                //所属零件代号        SSLJDH
                //componentlist.setSSLJDH(dgMomFgmPLMljqd.getBJTH());
                //所属零件版本        SSLJBB
                //componentlist.setSSLJBB(dgMomFgmPLMljqd.getSSBJBB());
                //所属部件GUID       SSBJGUID
                componentlist.setSSBJGUID(dgMomFgmPLMljqd.getSSBJGUID());
                //所属部件代号        SSBJDH
                componentlist.setSSBJDH(dgMomFgmPLMljqd.getBJTH()+"/厂内生产");
                //所属部件版本        SSBJBB
                componentlist.setSSBJBB(dgMomFgmPLMljqd.getSSBJBB());
                //创建人             CREATE_ID
                componentlist.setCREATE_ID("一体化平台");
                //创建时间           CREATE_DATE
                componentlist.setCREATE_DATE(new Date());

                componentlist.setDESIGNPRESSURE(dgMomFgmPLMljqd.getDESIGNPRESSURE());

                componentlist.setWORKPRESSURE(dgMomFgmPLMljqd.getWORKPRESSURE());

                componentlist.setWATERPRESSURE(dgMomFgmPLMljqd.getWATERPRESSURE());
                componentlist.setWL(dgMomFgmPLMljqd.getMATERIELNAME());

                //修改人             MODIFY_ID
                //修改时间           MODIFY_DATE
                componentTempList.add(componentlist);
            }
            //批量保存零件清单接口表数据
            saveBatch(componentTempList);
            //批量更新一体化接口数据状态；
            if(ljqdList != null && ljqdList.size() > 1000){
                List<DgMomFgmPLMljqd> ljqdList_temp = new ArrayList<>();
                for (DgMomFgmPLMljqd dgMomFgmPLMljqd : ljqdList) {
                    ljqdList_temp.add(dgMomFgmPLMljqd);
                    if(ljqdList_temp.size() == 1000){
                        String ljqdIDs = ljqdList_temp.stream().map(DgMomFgmPLMljqd::getID).collect(Collectors.joining(","));
                        dgMomFgmPLMljqdService.updateClStatue(StringUtilPlus.conversionDataForIn(ljqdIDs));
                        ljqdList_temp = new ArrayList<>();
                    }
                }
                String ljqdIDs = ljqdList_temp.stream().map(DgMomFgmPLMljqd::getID).collect(Collectors.joining(","));
                dgMomFgmPLMljqdService.updateClStatue(StringUtilPlus.conversionDataForIn(ljqdIDs));
            }else{
                String ljqdIDs = ljqdList.stream().map(DgMomFgmPLMljqd::getID).collect(Collectors.joining(","));
                dgMomFgmPLMljqdService.updateClStatue(StringUtilPlus.conversionDataForIn(ljqdIDs));
            }
        }
    }

    @Override
    public int handleHistoryRouteLine() {
        int totalUpdated = 0;
        QueryWrapper<ComponentList> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("SEQ_NO", "0");
        queryWrapper.isNotNull("FARM");
        List<ComponentList> records = componentListMapper.selectList(queryWrapper);
        for (ComponentList item : records) {
            String formatted = formatRouteLine(item.getCCCJ());
            if(formatted != null && !formatted.equals(item.getCCCJ())){
                item.setCCCJ(formatted);
                componentListMapper.updateById(item);
                totalUpdated++;
            }
        }
        log.info("CAPP历史工艺路线处理完成，更新记录数: {}", totalUpdated);
        return totalUpdated;
    }

    private String formatRouteLine(String routeLine){
        if(routeLine == null || routeLine.trim().equals("")){
            return null;
        }
        for (String code : PROCESS_CODES) {
            if(routeLine.startsWith(code + "-")){
                return routeLine;
            }
        }
        int firstIndex = Integer.MAX_VALUE;
        String firstCode = null;
        for (String code : PROCESS_CODES) {
            int index = routeLine.indexOf(code);
            if(index >= 0 && index < firstIndex){
                firstIndex = index;
                firstCode = code;
            }
        }
        if(firstCode != null){
            return firstCode + "-" + routeLine;
        }
        return null;
    }

}
