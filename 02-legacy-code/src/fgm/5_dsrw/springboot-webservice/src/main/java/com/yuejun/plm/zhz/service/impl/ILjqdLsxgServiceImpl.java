package com.yuejun.plm.zhz.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.zhz.domain.dto.LJQDLsxgDto;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMljqdLsxg;
import com.yuejun.plm.zhz.mapper.ClqdLsxgMapper;
import com.yuejun.plm.zhz.service.ILjqdLsxgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


@Transactional(rollbackFor = Exception.class)
@Service
public class ILjqdLsxgServiceImpl extends ServiceImpl<ClqdLsxgMapper, DgMomFgmPLMljqdLsxg> implements ILjqdLsxgService {

    @Autowired
    private ClqdLsxgMapper clqdLsxgMapper;

    /**
     * 接收零件清单临时修改数据
     * @param ljqdLsxgdto
     */
    @Override
    public void receiveLjqdLsxgData(LJQDLsxgDto ljqdLsxgdto) {
        Date date = new Date();
        String c_bjth = ljqdLsxgdto.getBjth();
        String[] split = ljqdLsxgdto.getBjth().split("-");
        List<DgMomFgmPLMljqdLsxg> ljqdLsxgList = ljqdLsxgdto.getData();
        //判断数据是否重复提交
        Map<String, Object> mapZD = new HashMap<>();
        mapZD.put("SSBJGUID",c_bjth);
        List<DgMomFgmPLMljqdLsxg> dgMomFgmPLMljqdLsxgs = clqdLsxgMapper.selectByMap(mapZD);
        if (dgMomFgmPLMljqdLsxgs!=null && dgMomFgmPLMljqdLsxgs.size() > 0){
            System.out.println("部件数据重复推送,不做处理！！！");
        }else {
            int i=1;
            for (DgMomFgmPLMljqdLsxg ljqdLsxg : ljqdLsxgList) {
                ljqdLsxg.setZJLXH(i);
                ljqdLsxg.setSSBJGUID(c_bjth);                 //  工号+部件号+临改号
                ljqdLsxg.setSSBJBB(split[2]);                 //  临改号
                ljqdLsxg.setBJTH(split[1]);                   //  部件号
                ljqdLsxg.setLCVERSION(date);
                ljqdLsxg.setID(UUID.randomUUID().toString());
                ljqdLsxg.setMOMDATASTATE("0");
                ljqdLsxg.setIsBuQuan("0");
                ljqdLsxg.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                ljqdLsxg.setMOMCREATEEDIT_CREATEDON(date);
                ljqdLsxg.setMOMBY1("未整理");
                ljqdLsxg.setMOMBY2(ljqdLsxgdto.getSsbjguid());
                i++;
            }
            //批量存入临时修改表中
            saveBatch(ljqdLsxgList);
        }


    }




}
