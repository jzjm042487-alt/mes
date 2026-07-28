package com.yuejun.domain.service.impl;



import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import com.yuejun.domain.mapper.DgMomFgmPLMgykmxMapper;
import com.yuejun.domain.service.DgMomFgmPLMgykmxService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmPLMgykmxServiceImpl extends ServiceImpl<DgMomFgmPLMgykmxMapper, DgMomFgmPLMgykmx> implements DgMomFgmPLMgykmxService {


    @Autowired
    private DgMomFgmPLMgykmxMapper dgMomFgmPLMgykmxMapper;

    /**
     * 查询未整理的工艺流程卡明细（工序）
     * @param cj
     * @param drawing
     * @return
     */
    @Override
    public List<DgMomFgmPLMgykmx> findGylckMx(String cj, String drawing) {
        if (StringUtilPlus.isEmpty(drawing)){
            return dgMomFgmPLMgykmxMapper.findGylckMx111();
        }else{
            return dgMomFgmPLMgykmxMapper.findGylckMx(drawing);
        }
    }

    @Override
    public void updateYclStaue(String ids) {
        List<String> idList = Arrays.asList(ids.split(","));
        StringBuilder idsTemp = new StringBuilder("");
        int i = 0;
        for (String  id: idList) {
            idsTemp.append(id).append(",");
            i++;
            if(i % 1000 == 0){
                dgMomFgmPLMgykmxMapper.updateYclStaue(StringUtilPlus.conversionDataForIn(idsTemp.toString()));
                idsTemp = new StringBuilder("");
            }
        }
        if(!idsTemp.toString().equals("")){
            dgMomFgmPLMgykmxMapper.updateYclStaue(StringUtilPlus.conversionDataForIn(idsTemp.toString()));
        }
    }


}
