package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomFgmPLMgyMapper;
import com.yuejun.domain.service.DgMomFgmPLMgyService;
import com.yuejun.domain.service.DgMomFgmPLMgykService;
import com.yuejun.domain.service.DgMomFgmPLMgykmxService;
import com.yuejun.domain.service.DgMomFgmPLMljqdService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmPLMgyServiceImpl extends ServiceImpl<DgMomFgmPLMgyMapper, DgMomFgmPLMgy> implements DgMomFgmPLMgyService {

    @Autowired
    private DgMomFgmPLMgykService dgMomFgmPLMgykService;
    @Autowired
    private DgMomFgmPLMgykmxService dgMomFgmPLMgykmxService;

    @Autowired
    private DgMomFgmPLMgyMapper dgMomFgmPLMgyMapper;

    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;


    @Override
    public void receiveGyData(DgMomFgmPLMgyPlus dgMomFgmPLMgyPlus) {
        String bjth = dgMomFgmPLMgyPlus.getBjth();
        String ssbjbb = dgMomFgmPLMgyPlus.getSsbjbb();
        String ssbjguid = dgMomFgmPLMgyPlus.getSsbjguiid();
        //判断数据是升版还是重复推送；
        Map<String, Object> mapZD = new HashMap<>();
        mapZD.put("BJTH", bjth);
        mapZD.put("SSBJBB", ssbjbb);
        List<DgMomFgmPLMgy> dgMomFgmPLMgyList = dgMomFgmPLMgyMapper.selectByMap(mapZD);
        if (dgMomFgmPLMgyList != null && dgMomFgmPLMgyList.size() > 0) {
            System.out.println("部件工艺数据重复推送,不做处理！！！");
        } else {
            Date date = new Date();
            List<DgMomFgmPLMgy> ljGyLxList = dgMomFgmPLMgyPlus.getData();
            //==============================工艺路线==============================
            for (DgMomFgmPLMgy dgMomFgmPLMgy : ljGyLxList) {
                dgMomFgmPLMgy.setSSBJGUID(bjth+"-"+ssbjbb);
                dgMomFgmPLMgy.setSSBJBB(ssbjbb);
                dgMomFgmPLMgy.setBJTH(bjth);
                dgMomFgmPLMgy.setLCVERSION(date);
                dgMomFgmPLMgy.setID(UUID.randomUUID().toString());
                dgMomFgmPLMgy.setMOMDATASTATE("0");
                dgMomFgmPLMgy.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                dgMomFgmPLMgy.setMOMCREATEEDIT_CREATEDON(date);
                dgMomFgmPLMgy.setMOMBY1("未整理");
                dgMomFgmPLMgy.setMOMBY2(ssbjguid);
            }
            //保存零件工艺路线；
            saveBatch(ljGyLxList);
            //==============================工艺流程卡==============================
            for (DgMomFgmPLMgy dgMomFgmPLMgy : ljGyLxList) {
                //工艺流程卡;
                List<DgMomFgmPLMgyk> cardFileList = dgMomFgmPLMgy.getCardfile();
                for (DgMomFgmPLMgyk dgMomFgmPLMgyk : cardFileList) {

                    List<DgMomFgmPLMgykmx> processinfoList = dgMomFgmPLMgyk.getProcessinfo();
                    if(processinfoList != null && processinfoList.size() > 0){
                        if(processinfoList.get(0).getCARDNAME()!=null){
                            dgMomFgmPLMgyk.setCARDNAMEHZ(processinfoList.get(0).getCARDNAME());
                        }
                    }



                    dgMomFgmPLMgyk.setSSBJGUID(bjth+"-"+ssbjbb);
                    dgMomFgmPLMgyk.setSSBJBB(ssbjbb);
                    dgMomFgmPLMgyk.setBJTH(bjth);
                    dgMomFgmPLMgyk.setID(UUID.randomUUID().toString());
                    dgMomFgmPLMgyk.setMOMDATASTATE("0");
                    dgMomFgmPLMgyk.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                    dgMomFgmPLMgyk.setMOMCREATEEDIT_CREATEDON(date);
                    dgMomFgmPLMgyk.setPARENTID(dgMomFgmPLMgy.getID());
                    dgMomFgmPLMgyk.setMOMBY1("未整理");
                    dgMomFgmPLMgyk.setMOMBY2(ssbjguid);

                }
                //保存工艺流程卡;
                dgMomFgmPLMgykService.saveBatch(cardFileList);
            }
            //==============================工艺流程卡工序信息==============================
            for (DgMomFgmPLMgy dgMomFgmPLMgy : ljGyLxList) {
                List<DgMomFgmPLMgyk> cardFileList = dgMomFgmPLMgy.getCardfile();
                //获取零件清单
                String partlistid111 = dgMomFgmPLMgy.getPARTLISTID();
                String ssbjguid111 = dgMomFgmPLMgy.getSSBJGUID();
                for (DgMomFgmPLMgyk dgMomFgmPLMgyk : cardFileList) {
                    List<DgMomFgmPLMgykmx> processinfoList = dgMomFgmPLMgyk.getProcessinfo();
                    //判断改工艺卡是否有管屏配管这道工序;  管屏配管
                    boolean ys = false;
                    int gxxh = 0;
                    for (DgMomFgmPLMgykmx dgMomFgmPLMgykmx : processinfoList) {
                        //原工序序号
                        dgMomFgmPLMgykmx.setYTHGXXH(dgMomFgmPLMgykmx.getPROCESSNUMBER());
                        if(dgMomFgmPLMgykmx.getPROCESSNAME() != null && !dgMomFgmPLMgykmx.getPROCESSNAME().equals("")){
                                 if(dgMomFgmPLMgykmx.getPROCESSNAME().contains("管屏配管")){
                                     ys = true;
                                     gxxh = Integer.parseInt(dgMomFgmPLMgykmx.getSERIALNUMBER());
                                 }
                        }
                    }
                    for (DgMomFgmPLMgykmx dgMomFgmPLMgykmx : processinfoList) {
                        //排序
                        dgMomFgmPLMgykmx.setGXXHPX(Integer.parseInt(
                                dgMomFgmPLMgykmx.getSERIALNUMBER().contains(".")?dgMomFgmPLMgykmx.getSERIALNUMBER().split("\\.")[0]:dgMomFgmPLMgykmx.getSERIALNUMBER()));
                        if(dgMomFgmPLMgykmx.getWORKLOAD() == null){
                            dgMomFgmPLMgykmx.setWORKLOAD("0");
                        }



                    }
                    processinfoList.stream().sorted(Comparator.comparing(DgMomFgmPLMgykmx::getGXXHPX));

                    //是否需要做【工作量*管屏】的运算
                    Integer gps = 1;
                    if(ys){
                        //需要运算；
                        //查询管屏数量；
                        //partlistid
                        DgMomFgmPLMljqd  dgMomFgmPLMljqd = dgMomFgmPLMljqdService.findLjqdByGy(partlistid111,ssbjguid111);
                        if(dgMomFgmPLMljqd!=null && dgMomFgmPLMljqd.getNUM()!=null){
                            gps = Integer.parseInt(dgMomFgmPLMljqd.getNUM());
                        }
                    }
                    for (DgMomFgmPLMgykmx dgMomFgmPLMgykmx : processinfoList) {

                        if(dgMomFgmPLMgykmx.getWORKLOAD() != null && !dgMomFgmPLMgykmx.getWORKLOAD().equals("") && dgMomFgmPLMgykmx.getWORKLOAD().contains("×")){
                            String[] workloadArray = dgMomFgmPLMgykmx.getWORKLOAD().split("×");
                            if(workloadArray.length == 2){
                                try {
                                    int num1 = Integer.parseInt(workloadArray[0].trim());
                                    int num2 = Integer.parseInt(workloadArray[1].trim());
                                    dgMomFgmPLMgykmx.setWORKLOAD(String.valueOf(num1 * num2));
                                } catch (NumberFormatException e) {
                                    dgMomFgmPLMgykmx.setWORKLOAD("0");
                                }
                            } else {
                                dgMomFgmPLMgykmx.setWORKLOAD("0");
                            }
                        }

                        if(dgMomFgmPLMgykmx.getWORKLOAD() == null || dgMomFgmPLMgykmx.getWORKLOAD().equals("")){
                            dgMomFgmPLMgykmx.setWORKLOAD("0");
                        }

                        dgMomFgmPLMgykmx.setLSWORKLOAD(dgMomFgmPLMgykmx.getWORKLOAD());

                        if(dgMomFgmPLMgykmx.getWORKLOAD() != null && dgMomFgmPLMgykmx.getWORKLOAD().equals("全")){
                            dgMomFgmPLMgykmx.setWORKLOAD("0");
                        }

                        //是否需要做【工作量*管屏】的运算
                        if(ys){
                          if(Integer.parseInt(dgMomFgmPLMgykmx.getSERIALNUMBER()) > gxxh){
                              dgMomFgmPLMgykmx.setWORKLOAD((Integer.parseInt(dgMomFgmPLMgykmx.getWORKLOAD()) * gps)+"");
                          }
                        }
                        dgMomFgmPLMgykmx.setID(UUID.randomUUID().toString());
                        dgMomFgmPLMgykmx.setMOMDATASTATE("0");
                        dgMomFgmPLMgykmx.setMOMCREATEEDIT_CREATEDBY("一体化平台");
                        dgMomFgmPLMgykmx.setMOMCREATEEDIT_CREATEDON(date);
                        dgMomFgmPLMgykmx.setPARENTID(dgMomFgmPLMgyk.getID());
                        dgMomFgmPLMgykmx.setMOMBY1("未整理");
                        dgMomFgmPLMgykmx.setMOMBY2(ssbjguid);

                        if(dgMomFgmPLMgykmx.getPROCESSNAME() != null && dgMomFgmPLMgykmx.getPROCESSNAME().contains("[") && dgMomFgmPLMgykmx.getPROCESSNAME().contains("]")){
                            //获取中括号里面的内容；
                            dgMomFgmPLMgykmx.setPROCESSNUMBER(StringUtilPlus.extractStrings(dgMomFgmPLMgykmx.getPROCESSNAME())[0]);
                        }

                    }
                    //工艺流程卡工序信息;
                    dgMomFgmPLMgykmxService.saveBatch(processinfoList);
                }
            }
        }


    }

    @Override
    public List<DgMomFgmPLMgy> findGyData(String gyljqdid, String momssbjguid) {
        return dgMomFgmPLMgyMapper.findGyData(gyljqdid,momssbjguid);
    }
}
