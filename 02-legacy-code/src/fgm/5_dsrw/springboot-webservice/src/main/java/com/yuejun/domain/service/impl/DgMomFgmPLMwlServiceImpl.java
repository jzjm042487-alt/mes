package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.ComponentList;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMwl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMwlPlus;
import com.yuejun.domain.mapper.DgMomFgmPLMwlMapper;
import com.yuejun.domain.service.DgMomFgmPLMwlService;
import com.yuejun.framework.exception.BaseException;
import com.yuejun.util.BaseRuntimeException;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmPLMwlServiceImpl extends ServiceImpl<DgMomFgmPLMwlMapper, DgMomFgmPLMwl> implements DgMomFgmPLMwlService {

    @Autowired
    private DgMomFgmPLMwlMapper dgMomFgmPLMwlMapper;

    @Override
    public void receiveWlData(DgMomFgmPLMwlPlus dgMomFgmPLMwlPlus) {
        Date date = new Date();
        List<DgMomFgmPLMwl> wlList = dgMomFgmPLMwlPlus.getData();
        //判断数据是升版还是重复推送；
        Map<String,Object> mapZD = new HashMap<>();
        mapZD.put("BJTH",dgMomFgmPLMwlPlus.getBjth());
        mapZD.put("SSBJBB",dgMomFgmPLMwlPlus.getSsbjbb());
        List<DgMomFgmPLMwl> dgMomFgmPLMwls = dgMomFgmPLMwlMapper.selectByMap(mapZD);
        if(dgMomFgmPLMwls!=null && dgMomFgmPLMwls.size() > 0){
            System.out.println("部件下的物料数据重复推送,不做处理！！！");
        }else{
            for (DgMomFgmPLMwl dgMomFgmPLMwl : wlList) {
                dgMomFgmPLMwl.setSSBJGUID(dgMomFgmPLMwlPlus.getBjth()+"-"+dgMomFgmPLMwlPlus.getSsbjbb());
                dgMomFgmPLMwl.setSSBJBB(dgMomFgmPLMwlPlus.getSsbjbb());
                dgMomFgmPLMwl.setBJTH(dgMomFgmPLMwlPlus.getBjth());
                dgMomFgmPLMwl.setLCVERSION(date);
                dgMomFgmPLMwl.setID(UUID.randomUUID().toString());
                dgMomFgmPLMwl.setMOMDATASTATE("0");
                dgMomFgmPLMwl.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                dgMomFgmPLMwl.setMOMCREATEEDIT_CREATEDON(date);
                dgMomFgmPLMwl.setMOMBY1("未整理");
                dgMomFgmPLMwl.setMOMBY2(dgMomFgmPLMwlPlus.getSsbjguid());
            }
            saveBatch(wlList);
        }



    }

    @Override
    public List<DgMomFgmPLMwl> selectPLMwlByMap(Map<String, Object> column_map) {
        return dgMomFgmPLMwlMapper.selectByMap(column_map);
    }

    @Override
    public void updateJxStatue(String ids) {
        dgMomFgmPLMwlMapper.updateJxStatue(StringUtilPlus.conversionDataForIn(ids));
    }





    @Override
    public void pgdBg(ComponentList component) throws BaseException {
        //参数校验;
        String jobnumber = component.getJOBNUMBER();
        String partsdrawingnumber = component.getPARTSDRAWINGNUMBER();
        String componentdrawingnumber = component.getCOMPONENTDRAWINGNUMBER();
        String processname = component.getPROCESSNAME();
        if(StringUtilPlus.isEmpty(jobnumber)){
            throwException("工号不能为空！！！", -1);
        }
        if(StringUtilPlus.isEmpty(partsdrawingnumber)){
            throwException("部件号不能为空！！！", -1);
        }
        if(StringUtilPlus.isEmpty(componentdrawingnumber)){
            throwException("零件号不能为空！！！", -1);
        }
        if(StringUtilPlus.isEmpty(processname)){
            throwException("工序名称不能为空！！！", -1);
        }
        //根据上述参数，查询派工单，进行报工；
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  dis.ID,  " +
                "  dis.FINISHEDNUM  " +
//                "  dis.QTY   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDER dis   " +
                " WHERE  " +
                "  dis.HASDELETED = '0'   " +
                "  AND dis.JOBNUMBER = '"+jobnumber+"'   " +
                "  AND dis.PARTSDRAWINGNUMBER = '"+partsdrawingnumber+"'   " +
                "  AND dis.COMPONENTDRAWINGNUMBER = '"+componentdrawingnumber+"'   " +
                "  AND dis.PROCESSNAME = '"+processname+"'   " +
                "  AND ROWNUM = 1  ");
        List<ComponentList> disPatchList = dgMomFgmPLMwlMapper.findPgd(sql.toString());
        if(disPatchList == null || disPatchList.size() == 0){
            throwException("找不到匹配的派工单，无法报工！！！", -1);
        }
        ComponentList componentList = disPatchList.get(0);
        Integer finishednum = 0;
        if(componentList.getFINISHEDNUM() == null){
            finishednum = 1;
        }else{
            finishednum = componentList.getFINISHEDNUM().intValue() + 1;
        }
        //更是报工数；
        StringBuilder sql1 = new StringBuilder(" update DGMOMPTDISPATCHORDER  set " +
                " FINISHEDNUM = "+finishednum+" where id = '"+componentList.getID()+"' ");
        dgMomFgmPLMwlMapper.updatePgd(sql1.toString());
    }



    /**
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }


}
