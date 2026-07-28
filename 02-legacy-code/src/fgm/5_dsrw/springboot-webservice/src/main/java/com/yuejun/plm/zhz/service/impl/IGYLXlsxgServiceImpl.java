package com.yuejun.plm.zhz.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgy;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgyk;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import com.yuejun.plm.zhz.domain.dto.GYLGDto;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgyLG;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgykLG;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgykmxLG;
import com.yuejun.plm.zhz.mapper.GYLXLsxgMapper;
import com.yuejun.plm.zhz.service.IGYLXKLsxgService;
import com.yuejun.plm.zhz.service.IGYLXKmxLsxgService;
import com.yuejun.plm.zhz.service.IGYLXlsxgService;
import com.yuejun.util.StringUtilPlus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Slf4j
public class IGYLXlsxgServiceImpl extends ServiceImpl<GYLXLsxgMapper, DgMomFgmPLMgyLG> implements IGYLXlsxgService {

    @Autowired
    private IGYLXKLsxgService gykLsxgService;

    @Autowired
    private IGYLXKmxLsxgService gykmxLsxgService;

    @Autowired
    private GYLXLsxgMapper gylxLsxgMapper;


    /**
     * 接收工艺路线临改数据
     *
     * @param gylgdto
     */
    @Override
    @Transactional
    public void receiveGyLGData(GYLGDto gylgdto) {
        String c_bjth = gylgdto.getBjth();
        String[] split = gylgdto.getBjth().split("-");
        Date date = new Date();
        //判断是否重复推送
        Map<String, Object> mapZD = new HashMap<>();
        mapZD.put("SSBJGUID",c_bjth);
        List<DgMomFgmPLMgyLG> dgMomFgmPLMgyLGS = gylxLsxgMapper.selectByMap(mapZD);
        if (dgMomFgmPLMgyLGS!=null && !dgMomFgmPLMgyLGS.isEmpty()){
            log.info("部件数据重复推送,不做处理！！！");
        }else {
            List<DgMomFgmPLMgyLG> GYLGdata = gylgdto.getData();
            //==============================工艺路线==============================
            for (DgMomFgmPLMgyLG gyLG : GYLGdata) {
                gyLG.setSSBJGUID(c_bjth);           //工号+部件号+临改号
                gyLG.setSSBJBB(split[2]);           //临改号
                gyLG.setBJTH(split[1]);             //部件号
                gyLG.setLCVERSION(date);
                gyLG.setID(UUID.randomUUID().toString());
                gyLG.setMOMDATASTATE("0");
                gyLG.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                gyLG.setMOMCREATEEDIT_CREATEDON(date);
                gyLG.setMOMBY1("未整理");
                gyLG.setMOMBY2(gylgdto.getSsbjguiid());

                //==============================工艺流程卡=============================
                List<DgMomFgmPLMgykLG> cardfiles = gyLG.getCardfile();
                for (DgMomFgmPLMgykLG cardfile : cardfiles) {
                    cardfile.setSSBJGUID(c_bjth);           //工号+部件号+临改号
                    cardfile.setSSBJBB(split[2]);           //临改号
                    cardfile.setBJTH(split[1]);             //部件号
                    cardfile.setID(UUID.randomUUID().toString());
                    cardfile.setMOMDATASTATE("0");
                    cardfile.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                    cardfile.setMOMCREATEEDIT_CREATEDON(date);
                    cardfile.setPARENTID(gyLG.getID());
                    cardfile.setISHandle("0");
                    cardfile.setMOMBY1("未整理");
                    cardfile.setMOMBY2(gylgdto.getSsbjguiid());
                    //==============================工艺流程卡工序信息==============================
                    List<DgMomFgmPLMgykmxLG> processinfos = cardfile.getProcessinfo();
                    for (DgMomFgmPLMgykmxLG processinfo : processinfos) {
                        processinfo.setID(UUID.randomUUID().toString());
                        processinfo.setMOMDATASTATE("0");
                        processinfo.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                        processinfo.setMOMCREATEEDIT_CREATEDON(date);
                        processinfo.setPARENTID(cardfile.getID());
                        processinfo.setMOMBY1("未整理");
                        processinfo.setMOMBY2(gylgdto.getSsbjguiid());
                        processinfo.setPROCESSNUMBER(processinfo.getPROCESSNAME());
                        if(processinfo.getPROCESSNAME() != null && processinfo.getPROCESSNAME().contains("[") && processinfo.getPROCESSNAME().contains("]")){
                            //获取中括号里面的内容；
                            processinfo.setPROCESSNUMBER(StringUtilPlus.extractStrings(processinfo.getPROCESSNAME())[0]);
                        }
                    }
                    //保存工艺流程卡工序信息
                    gykmxLsxgService.saveBatch(processinfos);
                }
                //保存工艺流程卡临改表
                gykLsxgService.saveBatch(cardfiles);
            }
            //保存零件工艺路线临改表
            saveBatch(GYLGdata);
        }
    }
}
