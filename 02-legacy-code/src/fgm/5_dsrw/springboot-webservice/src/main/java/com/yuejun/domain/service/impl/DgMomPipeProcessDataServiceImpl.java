package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessData;
import com.yuejun.domain.mapper.DgMomPipeProcessDataMapper;
import com.yuejun.domain.service.DgMomPipeProcessDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomPipeProcessDataServiceImpl extends ServiceImpl<DgMomPipeProcessDataMapper, DgMomPipeProcessData> implements DgMomPipeProcessDataService {


    @Autowired
    private DgMomPipeProcessDataMapper dgMomPipeProcessDataMapper;

    /**
     * 查询管子工艺数据
     * @param compcode
     * @param drawing
     * @param compname
     * @param jf
     * @return
     */
    @Override
    public List<DgMomPipeProcessData> findPipeProcessData(String compcode, String drawing, String compname, String jf,String ssbjguid) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
                "   pd.TH,pd.LJBM,pd.LJMC,pd.WJMC,pd.DXGYBM,pd.CJ    " +
                " FROM   " +
                "   DGMOMPTDGMOMPIPEPROCESSDATA pd    " +
                " WHERE   " +
                "   pd.SSBJGUID = '"+ssbjguid+"'    " +
                "   AND pd.TH = '"+drawing+"'    " +
                "   AND pd.LJBM = '"+compcode+"'    " +
                "   AND pd.LJMC = '"+compname+"'    " +
                "   AND pd.WJMC LIKE '%"+jf+"%' AND pd.ISDELETE = 0 AND pd.DXGYBM IS NOT NULL ");
        return dgMomPipeProcessDataMapper.findPipeProcessData(sql.toString());
    }

    @Override
    public List<DgMomPipeProcessData> findPipeProcessDate(String sql) {
        return dgMomPipeProcessDataMapper.findPipeProcessDate(sql);
    }

    @Override
    public void updatePipeProcessData(String uda1, String ssbjguid) {
        dgMomPipeProcessDataMapper.updatePipeProcessData(uda1,ssbjguid);
    }
}
