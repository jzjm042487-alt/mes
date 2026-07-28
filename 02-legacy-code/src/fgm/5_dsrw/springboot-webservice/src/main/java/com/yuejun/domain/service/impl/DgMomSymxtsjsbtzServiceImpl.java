package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmScadaToMom;
import com.yuejun.dgwebservice.bean.DgMomSymxtsjsbtz;
import com.yuejun.dgwebservice.bean.DgMomYjyLineManagement;
import com.yuejun.domain.mapper.DgMomSymxtsjsbtzMapper;
import com.yuejun.domain.service.DgMomFgmScadaToMomService;
import com.yuejun.domain.service.DgMomSymxtsjsbtzService;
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

public class DgMomSymxtsjsbtzServiceImpl extends ServiceImpl<DgMomSymxtsjsbtzMapper, DgMomSymxtsjsbtz> implements DgMomSymxtsjsbtzService {

     @Autowired
     private DgMomSymxtsjsbtzMapper dgMomSymxtsjsbtzMapper;

     @Autowired
     private DgMomFgmScadaToMomService dgMomFgmScadaToMomService;



    /**
     * 同步设备台账
     * MOM->SCADA
     *      * 1： 新增
     *      * 2: 更新
     *      * 3: 删除
     */
    @Override
    public void momToScadaSbtz() {
        //同步设备台账
        //同步新增设备台账;
        Integer count = 10;
        List<DgMomSymxtsjsbtz> dgMomSymxtsjsbtzListInsert = dgMomSymxtsjsbtzMapper.findSbtzList(count,1);
        if(dgMomSymxtsjsbtzListInsert != null && dgMomSymxtsjsbtzListInsert.size() > 0){
            for (DgMomSymxtsjsbtz dgMomSymxtsjsbtz : dgMomSymxtsjsbtzListInsert) {
                Map<String,Object> paramMap = new HashMap<>();
                paramMap.put("device_id",dgMomSymxtsjsbtz.getID());
                paramMap.put("name",dgMomSymxtsjsbtz.getMOMEQUIPMENTNAME());
                paramMap.put("code",dgMomSymxtsjsbtz.getMOMEQUIPMENTNUMBER());
                paramMap.put("line_id",dgMomSymxtsjsbtz.getMOMPRODUCTIONINE());
                paramMap.put("factory",dgMomSymxtsjsbtz.getMOMSUPPLIER());
                paramMap.put("specification",dgMomSymxtsjsbtz.getMOMSPECIFICATIONMODEL());
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);
                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("POST",param, "devices","MOM新增同步设备台账到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomSymxtsjsbtzMapper.updateSbtz(dgMomSymxtsjsbtz.getID());
            }
        }


        List<DgMomSymxtsjsbtz> dgMomSymxtsjsbtzListUpdate = dgMomSymxtsjsbtzMapper.findSbtzList(count,2);
        if(dgMomSymxtsjsbtzListUpdate != null && dgMomSymxtsjsbtzListUpdate.size() > 0){
            for (DgMomSymxtsjsbtz dgMomSymxtsjsbtz : dgMomSymxtsjsbtzListUpdate) {
                Map<String,Object> paramMap = new HashMap<>();
                paramMap.put("device_id",dgMomSymxtsjsbtz.getID());
                paramMap.put("name",dgMomSymxtsjsbtz.getMOMEQUIPMENTNAME());
                paramMap.put("code",dgMomSymxtsjsbtz.getMOMEQUIPMENTNUMBER());
                paramMap.put("line_id",dgMomSymxtsjsbtz.getMOMPRODUCTIONINE());
                paramMap.put("factory",dgMomSymxtsjsbtz.getMOMSUPPLIER());
                paramMap.put("specification",dgMomSymxtsjsbtz.getMOMSPECIFICATIONMODEL());
                String param = JsonUtils.map2Json(paramMap);
                System.out.println(param);
//                DgMomFgmScadaToMom dgMomFgmScadaToMom = new Okhttp3().JkRequest("PUT",param, "devices","MOM修改同步设备台账到SCADA");
//                dgMomFgmScadaToMomService.save(dgMomFgmScadaToMom);
//                dgMomSymxtsjsbtzMapper.updateSbtz(dgMomSymxtsjsbtz.getID());
            }
        }

    }

}
