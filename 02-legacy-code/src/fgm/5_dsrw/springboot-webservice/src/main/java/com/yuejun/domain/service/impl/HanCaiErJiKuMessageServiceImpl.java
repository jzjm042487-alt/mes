package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessage;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessageTmp;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import com.yuejun.domain.mapper.DgMomLjHancaiBaseInfoTempMapper;
import com.yuejun.domain.mapper.HanCaiErJiKuMessageMapper;
import com.yuejun.domain.mapper.HanCaiErJiKuMessageTempMapper;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoService;
import com.yuejun.domain.service.HanCaiErJiKuMessageService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-13 9:55
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class HanCaiErJiKuMessageServiceImpl extends ServiceImpl<HanCaiErJiKuMessageMapper, HanCaiErJiKuMessage> implements HanCaiErJiKuMessageService {
    @Autowired
    private HanCaiErJiKuMessageMapper hanCaiErJiKuMessageMapper;
    @Autowired
    private HanCaiErJiKuMessageTempMapper hanCaiErJiKuMessageTempMapper;

    @Override
    public void extractHancaiMessageInfo() {
//        StringBuilder sql1 = new StringBuilder(" SELECT " +
//                " DISTINCT MOMMATERIALCODE,MOMINSPECTIONCODE " +
//                " FROM " +
//                "DGMOMPTDGMOMGLLJJCKGLJCSJWH where MomDataState='0' ");
//        List<HanCaiErJiKuMessage> ljhcjcsjwhList = hanCaiErJiKuMessageMapper.findHancaiBaseInfoTempLists(sql1.toString());
//        if(ljhcjcsjwhList.size()>0 && ljhcjcsjwhList != null){
//            String materialCode = ljhcjcsjwhList.stream().map(HanCaiErJiKuMessage::getMOMMATERIALCODE).collect((Collectors.joining(",")));
//            String code=ljhcjcsjwhList.stream().map(HanCaiErJiKuMessage::getMOMINSPECTIONCODE).collect((Collectors.joining(",")));
//            hanCaiErJiKuMessageTempMapper.batchUpdateZlStatue("0", StringUtilPlus.conversionDataForIn(materialCode),StringUtilPlus.conversionDataForIn(code));
//        }
        StringBuilder sql = new StringBuilder(" SELECT " +
                " DISTINCT * " +
                " FROM " +
                " (select id,MOMMATERIALCODE,MOMMATERIALNAME,MOMMARK,MOMSPECIFICATIONS,MOMJOBNUMBER,MOMPERIODVALIDITY,MOMWEIGTH,MOMINSPECTIONCODE,MOMDISTRIBUTIONTIME from DGMOMPTDGMOMGLLJJCKGLJCSJWHTMP WHERE MOMISSYNC is null ) where ROWNUM <= 400 ");

        List<HanCaiErJiKuMessageTmp> routeFlowJKList = hanCaiErJiKuMessageTempMapper.findHancaiBaseInfoTempLists(sql.toString());
        for(int i=0;i<routeFlowJKList.size();i++){
            StringBuilder sql1 = new StringBuilder(" SELECT " +
                    " DISTINCT * " +
                    " FROM " +
                    " DGMOMPTDGMOMGLLJJCKGLJCSJWH where momdatastate='0' and MOMMATERIALCODE='"+routeFlowJKList.get(i).getMOMMATERIALCODE()
           +"'" );
            List<HanCaiErJiKuMessage> tmp = hanCaiErJiKuMessageMapper.findHancaiBaseInfoTempLists(sql1.toString());
            if (tmp.size()>=1){
                hanCaiErJiKuMessageMapper.updateZlStatue(routeFlowJKList.get(i).getMOMWEIGTH(),tmp.get(0).getID());
            }else
                save(ToColumn1(routeFlowJKList.get(i)));
            hanCaiErJiKuMessageTempMapper.batchUpdateZlStatue("0",routeFlowJKList.get(i).getID());
        }
    }
    private HanCaiErJiKuMessage ToColumn1(HanCaiErJiKuMessageTmp hanCaiErJiKuMessageTmp) {
            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            HanCaiErJiKuMessage hanCaiErJiKuMessage=new HanCaiErJiKuMessage();
            hanCaiErJiKuMessage.setID(hanCaiErJiKuMessageTmp.getID());
            hanCaiErJiKuMessage.setMOMMATERIALCODE(hanCaiErJiKuMessageTmp.getMOMMATERIALCODE());
            hanCaiErJiKuMessage.setMOMMATERIALNAME(hanCaiErJiKuMessageTmp.getMOMMATERIALNAME());
            hanCaiErJiKuMessage.setMOMMARK(hanCaiErJiKuMessageTmp.getMOMMARK());
            hanCaiErJiKuMessage.setMOMSPECIFICATIONS(hanCaiErJiKuMessageTmp.getMOMSPECIFICATIONS());
            hanCaiErJiKuMessage.setMOMJOBNUMBER(hanCaiErJiKuMessageTmp.getMOMJOBNUMBER());
            hanCaiErJiKuMessage.setMOMPERIODVALIDITY(hanCaiErJiKuMessageTmp.getMOMPERIODVALIDITY());
            hanCaiErJiKuMessage.setMOMWEIGTH(hanCaiErJiKuMessageTmp.getMOMWEIGTH());
            hanCaiErJiKuMessage.setMOMINSPECTIONCODE(hanCaiErJiKuMessageTmp.getMOMINSPECTIONCODE());
            hanCaiErJiKuMessage.setMOMDISTRIBUTIONTIME(d);

            hanCaiErJiKuMessage.setMOMDATASTATE("0");
            hanCaiErJiKuMessage.setMOMUNIT("KG");

            return hanCaiErJiKuMessage;

    }
}
