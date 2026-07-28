package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmScadaToMom;
import com.yuejun.dgwebservice.bean.DgMomYjyLineManagement;
import com.yuejun.domain.mapper.DgMomYjyLineManagementMapper;
import com.yuejun.domain.service.DgMomFgmScadaToMomService;
import com.yuejun.domain.service.DgMomYjyLineManagementService;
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
public class DgMomYjyLineManagementServiceImpl extends ServiceImpl<DgMomYjyLineManagementMapper, DgMomYjyLineManagement> implements DgMomYjyLineManagementService {


    @Autowired
    private DgMomYjyLineManagementMapper dgMomYjyLineManagementMapper;

    @Autowired
    private DgMomFgmScadaToMomService dgMomFgmScadaToMomService;


    /**
     * 同步产线信息
     * MOM->SCADA
     * 1： 新增
     * 2: 更新
     * 3: 删除
     */
    @Override
    public void momToScadaLineManagement() {
        //同步新增的产线;
        Integer count = 10;
        List<DgMomYjyLineManagement> dgMomYjyLineManagementListInsert = dgMomYjyLineManagementMapper.findLineManagementList(count,1);
        if(dgMomYjyLineManagementListInsert != null && dgMomYjyLineManagementListInsert.size() > 0){
            for (DgMomYjyLineManagement dgMomYjyLineManagement : dgMomYjyLineManagementListInsert) {
                Map<String,Object> paramMap = new HashMap<>();
                paramMap.put("workshop_id",dgMomYjyLineManagement.getGCID());
                paramMap.put("workshop_name",dgMomYjyLineManagement.getFACTORYNAME());
                paramMap.put("line_id",dgMomYjyLineManagement.getID());
                paramMap.put("code",dgMomYjyLineManagement.getMOMLINECODE());
                paramMap.put("name",dgMomYjyLineManagement.getMOMLINENAME());
                paramMap.put("desc",null);
                paramMap.put("status",null);
                paramMap.put("is_automatic","mom");  //============================待调整============================
                //0手动--mom  1自动scada
                String momlinemethod = dgMomYjyLineManagement.getMOMLINEMETHOD();
                if(momlinemethod != null && momlinemethod.equals("1")){
                    paramMap.put("is_automatic","scada");
                }
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);
                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("POST",param, "productLine","MOM新增同步产线信息到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomYjyLineManagementMapper.updateLineManagement(dgMomYjyLineManagement.getID());
            }
        }


        List<DgMomYjyLineManagement> dgMomYjyLineManagementListUpdate = dgMomYjyLineManagementMapper.findLineManagementList(count,2);
        if(dgMomYjyLineManagementListUpdate != null && dgMomYjyLineManagementListUpdate.size() > 0){
            for (DgMomYjyLineManagement dgMomYjyLineManagement : dgMomYjyLineManagementListUpdate) {
                Map<String,Object> paramMap = new HashMap<>();
                paramMap.put("workshop_id",dgMomYjyLineManagement.getGCID());
                paramMap.put("workshop_name",dgMomYjyLineManagement.getFACTORYNAME());
                paramMap.put("line_id",dgMomYjyLineManagement.getID());
                paramMap.put("code",dgMomYjyLineManagement.getMOMLINECODE());
                paramMap.put("name",dgMomYjyLineManagement.getMOMLINENAME());
                paramMap.put("desc",null);
                paramMap.put("status",null);
                paramMap.put("is_automatic","mom");
                //0手动--mom  1自动scada
                String momlinemethod = dgMomYjyLineManagement.getMOMLINEMETHOD();
                if(momlinemethod != null && momlinemethod.equals("1")){
                    paramMap.put("is_automatic","scada");
                }
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);
//                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("PUT",param, "productLine","MOM修改同步产线信息到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomYjyLineManagementMapper.updateLineManagement(dgMomYjyLineManagement.getID());
            }
        }
    }

    /**
     * 同步102,103车间产线信息
     */
    @Override
    public void momToScadaLineInfo() {

    }



}
