package com.yuejun.domain.service.impl;



import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmScadaToMom;
import com.yuejun.dgwebservice.bean.DgMomYjyLineManagement;
import com.yuejun.dgwebservice.bean.DgMomYjySchedulingPlan;
import com.yuejun.domain.mapper.DgMomYjySchedulingPlanMapper;

import com.yuejun.domain.service.DgMomFgmScadaToMomService;
import com.yuejun.domain.service.DgMomYjySchedulingPlanService;
import com.yuejun.util.JsonUtils;
import com.yuejun.util.Okhttp3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomYjySchedulingPlanServiceImpl extends ServiceImpl<DgMomYjySchedulingPlanMapper, DgMomYjySchedulingPlan> implements DgMomYjySchedulingPlanService {


    @Autowired
    private DgMomYjySchedulingPlanMapper dgMomYjySchedulingPlanMapper;

    @Autowired
    private DgMomFgmScadaToMomService dgMomFgmScadaToMomService;




    /**
     * 同步产线值班人员
     * MOM->SCADA
     */
    @Override
    public void momToScadaSchedulingPlan() {
        //同步产线值班人员
        Integer count = 10;
        List<DgMomYjySchedulingPlan> dgMomYjySchedulingPlanListInsert = dgMomYjySchedulingPlanMapper.findSchedulingPlanList(count,1);
        if(dgMomYjySchedulingPlanListInsert != null && dgMomYjySchedulingPlanListInsert.size() > 0){
            for (DgMomYjySchedulingPlan dgMomYjySchedulingPlan : dgMomYjySchedulingPlanListInsert) {
                Map<String,Object> paramMap = new HashMap<>();
                paramMap.put("line_id",dgMomYjySchedulingPlan.getMOMLINEMANAGEMEN());
                paramMap.put("person_name",dgMomYjySchedulingPlan.getMOMUSERNAME());
                paramMap.put("classes",dgMomYjySchedulingPlan.getMOMCLASSES());
                paramMap.put("date",null);
                paramMap.put("job","班组长");
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);
                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("POST",param, "personalReport","MOM新增同步产线值班人员到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomYjySchedulingPlanMapper.updateSchedulingPlan(dgMomYjySchedulingPlan.getID());
            }
        }
        List<DgMomYjySchedulingPlan> dgMomYjySchedulingPlanListUpdate = dgMomYjySchedulingPlanMapper.findSchedulingPlanList(count,2);
        if(dgMomYjySchedulingPlanListUpdate != null && dgMomYjySchedulingPlanListUpdate.size() > 0){
            for (DgMomYjySchedulingPlan dgMomYjySchedulingPlan : dgMomYjySchedulingPlanListUpdate) {
                Map<String,Object> paramMap = new HashMap<>();
                paramMap.put("line_id",dgMomYjySchedulingPlan.getMOMLINEMANAGEMEN());
                paramMap.put("person_name",dgMomYjySchedulingPlan.getMOMUSERNAME());
                paramMap.put("classes",dgMomYjySchedulingPlan.getMOMCLASSES());
                paramMap.put("date",null);
                paramMap.put("job","班组长");
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);
                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("PUT",param, "personalReport","MOM修改同步产线值班人员到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomYjySchedulingPlanMapper.updateSchedulingPlan(dgMomYjySchedulingPlan.getID());
            }
        }

    }
}
