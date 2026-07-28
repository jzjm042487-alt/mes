package com.yuejun.springboot.hclr;


import com.yuejun.springboot.fgmjk.util.*;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HclrServiceImp {



    public AjaxResult findLD(IotDistributingData iotdistributingdata, Integer pageSize, Integer pageNumber) {
        Connection conn = null;
        Connection conn2 = null;
        try {
            //数采
            conn = HcLrScJdbc.getConnection();
            conn.setAutoCommit(false);
            //MOM
            conn2 = HcLrMomJdbc.getConnection();
            conn2.setAutoCommit(false);
            Integer totoll = 0;
            StringBuilder findLDSql = HclrSqlConfig.findLDSql(iotdistributingdata,pageSize,pageNumber);
            List<IotDistributingData> ldList = HcLrScJdbc.getForList(conn, IotDistributingData.class, findLDSql.toString());
            if(ldList != null && ldList.size() > 0){

                StringBuilder findLDSqlCount = HclrSqlConfig.findLDSqlCount(iotdistributingdata);
                Long value = HcLrScJdbc.getValue(conn, findLDSqlCount.toString());
                totoll = value.intValue();

                //查询配料表中的料的名称;
                for (IotDistributingData iotDistributingData : ldList) {
                    String binnumber = iotDistributingData.getBinnumber1();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch1(wlMap.get("batchs"));
                            iotDistributingData.setProductorname1(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber2();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch2(wlMap.get("batchs"));
                            iotDistributingData.setProductorname2(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber3();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch3(wlMap.get("batchs"));
                            iotDistributingData.setProductorname3(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber4();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch4(wlMap.get("batchs"));
                            iotDistributingData.setProductorname4(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber5();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch5(wlMap.get("batchs"));
                            iotDistributingData.setProductorname5(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber6();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch6(wlMap.get("batchs"));
                            iotDistributingData.setProductorname6(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber7();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch7(wlMap.get("batchs"));
                            iotDistributingData.setProductorname7(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber8();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch8(wlMap.get("batchs"));
                            iotDistributingData.setProductorname8(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber9();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch9(wlMap.get("batchs"));
                            iotDistributingData.setProductorname9(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber10();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch10(wlMap.get("batchs"));
                            iotDistributingData.setProductorname10(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber11();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch11(wlMap.get("batchs"));
                            iotDistributingData.setProductorname11(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber12();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch12(wlMap.get("batchs"));
                            iotDistributingData.setProductorname12(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber13();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch13(wlMap.get("batchs"));
                            iotDistributingData.setProductorname13(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber14();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch14(wlMap.get("batchs"));
                            iotDistributingData.setProductorname14(wlMap.get("productorname"));
                        }
                    }
                    binnumber = iotDistributingData.getBinnumber15();
                    if(StringUtils.isNotEmpty(binnumber) && Integer.parseInt(binnumber) > 0){
                        Map<String,String> wlMap =  findWLInfo(iotDistributingData,binnumber,conn2);
                        if(wlMap!=null){
                            iotDistributingData.setPch15(wlMap.get("batchs"));
                            iotDistributingData.setProductorname15(wlMap.get("productorname"));
                        }
                    }
                }
            }
            conn.commit();
            conn2.commit();
            return AjaxResult.success("操作成功",ldList,totoll);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            HcLrScJdbc.closeResource(conn, null, null);
            HcLrScJdbc.closeResource(conn2, null, null);
        }
    }

    private Map<String, String> findWLInfo(IotDistributingData iotDistributingData, String binnumber, Connection conn2) {
        Map<String, String> wlMap = new HashMap<>();
        //根据料仓号，查询对应的物料名称；（MOM库）
        StringBuilder findWlSql = HclrSqlConfig.findWlSql(binnumber);
        List<EquipmentMapDetail> wlList = HcLrMomJdbc.getForList(conn2, EquipmentMapDetail.class, findWlSql.toString());
        if(wlList != null && wlList.size() > 0){
            EquipmentMapDetail equipmentMapDetail = wlList.get(0);
            wlMap.put("productorname",equipmentMapDetail.getMapname());
            //根据配料表id，和物料id，查询杂出的记录;
            StringBuilder wlBatchSql = HclrSqlConfig.findWlBatchSql(equipmentMapDetail.getProductorid(),iotDistributingData.getId());
            List<IotDistributingData> wlBatchList = HcLrMomJdbc.getForList(conn2, IotDistributingData.class, wlBatchSql.toString());
            if(wlBatchList != null && wlBatchList.size() > 0){
                String batchs = wlBatchList.stream().map(IotDistributingData::getBatch).collect(Collectors.joining(","));
                wlMap.put("batchs",batchs);
            }
        }
        return wlMap;
    }


    public AjaxResult findCXB(DispatchingOrder dispatchingorder, Integer pageSize, Integer pageNumber) {
        Connection conn = null;
        Connection conn2 = null;
        try {
            //数采
            conn = HcLrScJdbc.getConnection();
            conn.setAutoCommit(false);
            //MOM
            conn2 = HcLrMomJdbc.getConnection();
            conn2.setAutoCommit(false);
            Integer totoll = 0;
            //查询成型表，获取详细信息;
            StringBuilder findCxbSql = HclrSqlConfig.findCxbSql(dispatchingorder,pageSize,pageNumber);
            List<IotDispatchingordertrackData> cxbList = HcLrScJdbc.getForList(conn, IotDispatchingordertrackData.class, findCxbSql.toString());
            if(cxbList != null && cxbList.size() > 0){
                StringBuilder findCxbSqlCount = HclrSqlConfig.findCxbSqlCount(dispatchingorder);

                Long value = HcLrScJdbc.getValue(conn, findCxbSqlCount.toString());
                totoll = value.intValue();

                for (IotDispatchingordertrackData iotDispatchingordertrackData : cxbList) {
                    String dispatchingnumber = iotDispatchingordertrackData.getDispatchingnumber();
                    //查询MOM库，获取单重，客户，等信息；
                    StringBuilder pgdInfo = HclrSqlConfig.findPgdInfo(dispatchingnumber);
                    DispatchingOrder instance = HcLrMomJdbc.getInstance(conn2, DispatchingOrder.class, pgdInfo.toString());
                    if(instance != null){
                        iotDispatchingordertrackData.setSerialno(instance.getSerialno());
                        iotDispatchingordertrackData.setCompanioname(instance.getCompanioname());
                        iotDispatchingordertrackData.setDz(instance.getDz());
                    }

                    if(iotDispatchingordertrackData.getSouthFullChop().contains("true")){
                        String southCount = iotDispatchingordertrackData.getSouthCount();
                        iotDispatchingordertrackData.setDbsl(southCount);
                        iotDispatchingordertrackData.setGzcbm(iotDispatchingordertrackData.getSouthskipcarno());
                    }

                    if(iotDispatchingordertrackData.getNorthFullChop().contains("true")){
                        String northCount = iotDispatchingordertrackData.getNorthCount();
                        iotDispatchingordertrackData.setDbsl(northCount);
                        iotDispatchingordertrackData.setGzcbm(iotDispatchingordertrackData.getNorthskipcarno());
                    }
                    if(iotDispatchingordertrackData.getDz() != null && iotDispatchingordertrackData.getDz().doubleValue() > 0){
                        iotDispatchingordertrackData.setDbzl(MathUtil.multiply_2(iotDispatchingordertrackData.getDz(),
                                iotDispatchingordertrackData.getDbsl(),2).toString());
                    }
                }
            }

            conn.commit();
            conn2.commit();
            return AjaxResult.success("操作成功",cxbList,totoll);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            HcLrScJdbc.closeResource(conn, null, null);
            HcLrScJdbc.closeResource(conn2, null, null);
        }
    }

    public AjaxResult findGZGD(DispatchingOrder dispatchingorder) {
        Connection conn = null;
        Connection conn2 = null;
        try {
            //数采
            conn = HcLrScJdbc.getConnection();
            conn.setAutoCommit(false);
            //MOM
            conn2 = HcLrMomJdbc.getConnection();
            conn2.setAutoCommit(false);

            //根据干燥车编号，查询干燥工序；
            StringBuilder gzcbh = HclrSqlConfig.findGZGD(dispatchingorder);
            List<IotDispatchingordertrackDryData> forList = HcLrScJdbc.getForList(conn, IotDispatchingordertrackDryData.class, gzcbh.toString());
            if(forList != null && forList.size() > 0){
                for (IotDispatchingordertrackDryData iotDispatchingordertrackDryData : forList) {
                    iotDispatchingordertrackDryData.setSerialno(dispatchingorder.getSerialno());
                    iotDispatchingordertrackDryData.setCompanioname(dispatchingorder.getCompanioname());
                    iotDispatchingordertrackDryData.setDispatchingnumber(dispatchingorder.getDispatchingnumber());
                    iotDispatchingordertrackDryData.setProductorname(dispatchingorder.getProductorname());
                    iotDispatchingordertrackDryData.setGzcbm(dispatchingorder.getGzcbm());
                }
            }
            conn.commit();
            conn2.commit();
            return AjaxResult.success("操作成功",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            HcLrScJdbc.closeResource(conn, null, null);
            HcLrScJdbc.closeResource(conn2, null, null);
        }
    }

    /**
     * 拆码垛工段
     * @param dispatchingorder
     * @return
     */

    public AjaxResult findCMD(DispatchingOrder dispatchingorder) {
        Connection conn = null;
        Connection conn2 = null;
        try {
            //数采
            conn = HcLrScJdbc.getConnection();
            conn.setAutoCommit(false);
            //MOM
            conn2 = HcLrMomJdbc.getConnection();
            conn2.setAutoCommit(false);

            //根据干燥车编号，查询拆码垛工段工序；
            StringBuilder cmdSql = HclrSqlConfig.findCMD(dispatchingorder);
            List<IotUntieskipcarData> forList = HcLrScJdbc.getForList(conn, IotUntieskipcarData.class, cmdSql.toString());
            if(forList != null && forList.size() > 0){
                for (IotUntieskipcarData iotuntieskipcardata : forList) {
                    iotuntieskipcardata.setSerialno(dispatchingorder.getSerialno());
                    iotuntieskipcardata.setCompanioname(dispatchingorder.getCompanioname());
                    iotuntieskipcardata.setDispatchingnumber(dispatchingorder.getDispatchingnumber());
                    iotuntieskipcardata.setProductorname(dispatchingorder.getProductorname());
                    iotuntieskipcardata.setGzcbm(dispatchingorder.getGzcbm());
                }
            }
            conn.commit();
            conn2.commit();
            return AjaxResult.success("操作成功",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            HcLrScJdbc.dataRollback(conn);
            HcLrScJdbc.dataRollback(conn2);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            HcLrScJdbc.closeResource(conn, null, null);
            HcLrScJdbc.closeResource(conn2, null, null);
        }
    }
}
