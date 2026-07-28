package com.yuejun.domain.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import com.yuejun.dgwebservice.bean.DgMomLgPartPlan;
import com.yuejun.domain.mapper.DgMomLgPartPlanMapper;
import com.yuejun.domain.service.DgMomFgmComponentService;
import com.yuejun.domain.service.DgMomLgPartPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomLgPartPlanServiceImpl extends ServiceImpl<DgMomLgPartPlanMapper,DgMomLgPartPlan> implements DgMomLgPartPlanService {


    @Autowired
    private DgMomLgPartPlanMapper dgMomLgPartPlanMapper;

    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;
    /**
     * 处理部件计划的相关参数;
     * 1.总重量
     *   数据统计逻辑：
     *   部件总重量，部件的sumweight字段,顶层零件的重量（sumweight字段）
     * 2.结算重量
     *   数据统计逻辑：
     *   ssbjguid-->sumweight （去除SEQ_NO等于0的），筛选：艺路线（route_line）包含102车间的
     * 3.报交重量
     * 4.总工时（h）
     * 数据统计逻辑：
     *   部件计划ID--》查询派工单表
     *   单件工时、准结工时、数量
     *   合计工时 = 单件工时*数量+准结
     * 5.车间工时（h）,
     *   筛选：筛选车间等于102的
     *   部件计划ID--》查询派工单表
     *   单件工时、准结工时、数量
     *   合计工时 = 单件工时*数量+准结
     * 6.已报工时,
     * 7.总包数,
     * 8.发包量,
     */
    @Override
    public void updateDgMomPartPlan() {
        //查询部件计划;
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  scgl.ID,  " +
                "  scgl.SSBJID,scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER,  " +
                "  scgl.MOMTOTALWEIGHT,  " +
                "  scgl.MOMSETTLEMENTWEIGHT,  " +
                "  scgl.MOMREPORTWEIGHT,  " +
                "  scgl.MOMTOTALWORKHOURS,  " +
                "  scgl.MOMWORKSHOPHOURS,  " +
                "  scgl.MOMREPORTHOURS,  " +
                "  scgl.MOMTOTALPACKAGE,  " +
                "  scgl.MOMSENDPACKAGE   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl   " +
                " WHERE  " +
                "  scgl.HASDELETED = 0   " +
                "  AND scgl.SSBJID IS NOT NULL ");
        List<DgMomLgPartPlan> dgMomLgPartPlanList  =  dgMomLgPartPlanMapper.findPartPlanList(sql.toString());
        if(dgMomLgPartPlanList != null && dgMomLgPartPlanList.size() > 0){
            //处理部件计划的相关参数;
            for (DgMomLgPartPlan dgMomLgPartPlan : dgMomLgPartPlanList) {
                //MOMTOTALWEIGHT	  	总重量
                momtotalweightHZ(dgMomLgPartPlan);
                //MOMSETTLEMENTWEIGHT	结算重量
                momsettlementweightHZ(dgMomLgPartPlan);
                //MOMREPORTWEIGHT	  	报交重量
                momreportweightHZ(dgMomLgPartPlan);
                //MOMTOTALWORKHOURS	  	总工时
                momtotalworkhoursHZ(dgMomLgPartPlan);
                //MOMWORKSHOPHOURS	  	    车间工时
                momworkshophoursHZ(dgMomLgPartPlan);
                //MOMREPORTHOURS	  	  	已报工时
                momreporthoursHZ(dgMomLgPartPlan);
                //MOMTOTALPACKAGE	  	  	总包数
                momtotalpackageHZ(dgMomLgPartPlan);
                //MOMSENDPACKAGE	  	  	发包量
                momsendpackageHZ(dgMomLgPartPlan);
                //数据更新;
                StringBuilder sql111 = new StringBuilder(" UPDATE DGMOMPTDGMOMGLCLFSCGL SET " +
                        " MOMTOTALWEIGHT = '"+dgMomLgPartPlan.getMOMTOTALWEIGHT()+"'," +
                        " MOMSETTLEMENTWEIGHT = '"+dgMomLgPartPlan.getMOMSETTLEMENTWEIGHT()+"'," +
                        " MOMREPORTWEIGHT= '"+dgMomLgPartPlan.getMOMREPORTWEIGHT()+"'," +
                        " MOMTOTALWORKHOURS='"+dgMomLgPartPlan.getMOMTOTALWORKHOURS()+"'," +
                        " MOMWORKSHOPHOURS='"+dgMomLgPartPlan.getMOMWORKSHOPHOURS()+"'," +
                        " MOMREPORTHOURS='"+dgMomLgPartPlan.getMOMREPORTHOURS()+"'," +
                        " MOMTOTALPACKAGE='"+dgMomLgPartPlan.getMOMTOTALPACKAGE()+"'," +
                        " MOMSENDPACKAGE='"+dgMomLgPartPlan.getMOMSENDPACKAGE()+"' " +
                        " where " +
                        " ID = '"+dgMomLgPartPlan.getID()+"'  ");
                dgMomLgPartPlanMapper.updatePartPlanInfo(sql111.toString());
            }
        }
    }


    /**
     * 根据  工号 + 部件号，获取部件订单正在使用的部件版本;
     * 如果查询不到，对方就按照最新版本做升版
     * 如果查询到了，安装MOM指定版本做升版
     * @return
     */
    @Override
    public JSONObject getMaxNewData(DgMomLgPartPlan dgMomLgPartPlan,JSONObject jsonobject) {
        String momjobnumber = dgMomLgPartPlan.getMOMJOBNUMBER();
        String mompartsdrawingnumber = dgMomLgPartPlan.getMOMPARTSDRAWINGNUMBER();
        //存在数据；
        jsonobject.put("max_new _version",null);

        //根据工号+部件号，查询正在生产的部件;
        StringBuilder sql1 = new StringBuilder(" SELECT DISTINCT " +
                "  scgl.SSBJID  " +
                "FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl  " +
                "WHERE  " +
                "  scgl.HASDELETED = '0'  " +
                "  AND scgl.MOMJOBNUMBER = '"+momjobnumber+"'  " +
                "  AND scgl.MOMPARTSDRAWINGNUMBER = '"+mompartsdrawingnumber+"'  " +
                "  AND scgl.SSBJID IS NOT NULL ");
        DgMomLgPartPlan dgMomLgPartPlanTemp = dgMomLgPartPlanMapper.getMaxNewData(sql1.toString());
        if(dgMomLgPartPlanTemp == null || dgMomLgPartPlanTemp.getSSBJID() == null){
            //该部件我们没有生生产，获取最新部件版本;
            StringBuilder sql2 = new StringBuilder(" SELECT DISTINCT    " +
                    "  SSBJGUID,    " +
                    "  SSBJBB    " +
                    "FROM    " +
                    "  DGMOMPTDGFGMCOMPONENT    " +
                    "WHERE    " +
                    "  DRAWING = '"+mompartsdrawingnumber+"'    " +
                    "  AND ISDELETE = 0    " +
                    "  AND SEQNO = '0'    " +
                    "  ORDER BY SSBJBB DESC    " +
                    "  OFFSET 0 ROWS FETCH NEXT 1 ROWS ONLY ");
            DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.finfMaxNewComponentList(sql2);
            if(dgMomFgmComponent != null && dgMomFgmComponent.getSSBJBB() != null){
                //存在数据；
                jsonobject.put("max_new _version",dgMomFgmComponent.getSSBJBB());
            }
        }else{
            //查询对应的部件版本
            StringBuilder sql3 =new StringBuilder(" SELECT DISTINCT    " +
                    "  SSBJGUID,    " +
                    "  SSBJBB    " +
                    " FROM    " +
                    "  DGMOMPTDGFGMCOMPONENT    " +
                    " WHERE    " +
                    "  SSBJGUID = '"+dgMomLgPartPlanTemp.getSSBJID()+"'    " +
                    "  AND ISDELETE = 0    " +
                    "  AND SEQNO = '0'    " +
                    " ORDER BY    " +
                    "  SSBJBB DESC OFFSET 0 ROWS FETCH NEXT 1 ROWS ONLY ");
            DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.finfMaxNewComponentList(sql3);
            if(dgMomFgmComponent != null && dgMomFgmComponent.getSSBJBB() != null){
                //存在数据；
                jsonobject.put("max_new _version",dgMomFgmComponent.getSSBJBB());
            }
        }
        return jsonobject;
    }

    //MOMSENDPACKAGE	  	  	发包量
    private void momsendpackageHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMSENDPACKAGE("0.0");
    }
    //MOMTOTALPACKAGE	  	  	总包数
    private void momtotalpackageHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMTOTALPACKAGE("0.0");
    }
    //MOMREPORTHOURS	  	  	已报工时
    private void momreporthoursHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMREPORTHOURS("0.0");
    }
    //MOMWORKSHOPHOURS	  	    车间工时
    private void momworkshophoursHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMWORKSHOPHOURS("0.0");
        DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.findPgdGsList111(dgMomLgPartPlan);
        if(dgMomFgmComponent != null && dgMomFgmComponent.getSUMWEIGHT() != null){
            String sumweight = dgMomFgmComponent.getSUMWEIGHT();
            dgMomLgPartPlan.setMOMWORKSHOPHOURS(Double.parseDouble(sumweight)+"");
        }
    }
    /**
     * MOMTOTALWORKHOURS	  	总工时
     * @param dgMomLgPartPlan
     */
    private void momtotalworkhoursHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMTOTALWORKHOURS("0.0");
        DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.findPgdGsList(dgMomLgPartPlan);
        if(dgMomFgmComponent != null && dgMomFgmComponent.getSUMWEIGHT() != null){
            String sumweight = dgMomFgmComponent.getSUMWEIGHT();
            dgMomLgPartPlan.setMOMTOTALWORKHOURS(Double.parseDouble(sumweight)+"");
        }
    }
    /**
     * MOMREPORTWEIGHT	  	报交重量
     * @param dgMomLgPartPlan
     */
    private void momreportweightHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMREPORTWEIGHT("0.0");
    }
    /**
     * MOMSETTLEMENTWEIGHT	  	结算重量
     * @param dgMomLgPartPlan
     */
    private void momsettlementweightHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMSETTLEMENTWEIGHT("0.0");
        DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.findComponentSumBySsbjguid1(dgMomLgPartPlan.getSSBJID());
        if(dgMomFgmComponent != null && dgMomFgmComponent.getSUMWEIGHT() != null){
            String sumweight = dgMomFgmComponent.getSUMWEIGHT();
            dgMomLgPartPlan.setMOMSETTLEMENTWEIGHT(Double.parseDouble(sumweight)+"");
        }
    }



    /**
     * MOMTOTALWEIGHT	  	总重量
     * @param dgMomLgPartPlan
     */
    private void momtotalweightHZ(DgMomLgPartPlan dgMomLgPartPlan) {
        dgMomLgPartPlan.setMOMTOTALWEIGHT("0.0");
        //查询零件清单;
        DgMomFgmComponent dgMomFgmComponent = dgMomFgmComponentService.findComponentSumBySsbjguid(dgMomLgPartPlan.getSSBJID());
        if(dgMomFgmComponent != null && dgMomFgmComponent.getSUMWEIGHT() != null){
            String sumweight = dgMomFgmComponent.getSUMWEIGHT();
            dgMomLgPartPlan.setMOMTOTALWEIGHT(Double.parseDouble(sumweight)+"");
        }
    }
}
