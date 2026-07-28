package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import com.yuejun.dgwebservice.bean.DgMomFgmComponentTemp;
import com.yuejun.domain.mapper.ComponentListJkMapper;
import com.yuejun.domain.service.ComponentListJkService;
import com.yuejun.domain.service.DgMomFgmComponentService;
import com.yuejun.domain.service.DgMomFgmComponentTempService;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class ComponentListJkServiceImpl extends ServiceImpl<ComponentListJkMapper, ComponentListJk> implements ComponentListJkService {

    @Autowired
    private ComponentListJkMapper componentListJkMapper;


    @Autowired
    private DgMomFgmComponentTempService dgMomFgmComponentTempService;


    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;

    /**
     * 循环抽取零件清单；
     */
    @Override
    public void extractComponentList() {

        //每次抽取1000条数据；总数：10000000
        int limitCount = 1000;
        //计划循环次数
        int cycleNumber = 10;
        for (int i = 1; i <= cycleNumber; i++) {
            // 分页参数
            int startPage = 1;
            // 分页类
            PageUtil page = new PageUtil();
            page.setCurrentPage(startPage);
            page.setPageSize(limitCount);

            StringBuilder sql = new StringBuilder(" SELECT " +
                    "  * " +
                    " FROM " +
                    " CAPP_COMPONENTS_LIST_IF_TEMP WHERE IS_ACTIVE = 0  ");
//            sql.append(" AND SSBJGUID IN  (" +
//                    "'{0A48721B-8CCE-4E32-88A1-107365F5391B}'" +
//                    " ) ");
//              sql.append(" AND SSBJGUID IN  (  " +
//                      " SELECT   " +
//                      "   SSBJGUID    " +
//                      " FROM   " +
//                      "   CAPP_COMPONENTS_LIST_IF_TEMP com    " +
//                      " WHERE   " +
//                      "   com.SEQ_NO = '0'    " +
//                      "   AND com.DRAWING IN (" +
//                      "   '197N2421MX' "+
//                      " '105J1131MX', " +
//                      " '105J1132MX', " +
//                      " '105J1133MX', " +
//                      " '105J1134MX', " +
//                      " '47S1121MX', " +
//                      " '47S1122MX', " +
//                      " '47S1123MX', " +
//                      " '47S1124MX', " +
//                      " '49S1111MX', " +
//                      " '49S1113MX', " +
//                      " '49S1114MX', " +
//                      " '94K211MX', " +
//                      " '94K218MX', " +
//                      " '94K22MX'   " +
//                      "   )" +
//                      " ) ");
            StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql.toString());
            System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
            List<ComponentListJk> componentListJkList = componentListJkMapper.findComponentList(pageSqlByOracle.toString());
            if(componentListJkList!=null && componentListJkList.size()>0){
                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = new ArrayList<>();
                //字段转化
                ToColumn(dgMomFgmComponentTempList,componentListJkList);
                //批量插入数据库
                dgMomFgmComponentTempService.saveBatch(dgMomFgmComponentTempList);
                //批量更新数据;
                saveOrUpdateBatch(componentListJkList);
            }else{
                break;
            }
        }

    }


    /**
     * 将接口收到的零件清单，同步到零件清单临时表中；
     */
    @Override
    public void extractComponentListDCJ(String cj,String drawing) {

          //drawing = "135FN412MX";
          //查询未处理的零件清单
          StringBuilder sql = new StringBuilder(" SELECT " +
                    "  SSBJGUID  " +
                    " FROM " +
                    "   CAPP_COMPONENTS_LIST_IF_TEMP  " +
                    " WHERE " +
                    "   IS_ACTIVE = '0'  " +
                    "   AND SEQ_NO = '0'  " +
                    "   AND SUBSTR( FARM, 1, 3 ) = '"+cj+"' "  +
                    "");
          if(!StringUtils.isEmpty(drawing)){
              sql.append(" AND SSBJGUID IN (SELECT " +
                      "  SSBJGUID " +
                      " FROM " +
                      "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
                      " WHERE " +
                      "  DRAWING  = '"+drawing+"' " +
                      "  AND SEQ_NO = '0')  ");
          }
          sql.append(" and rownum <= 500 ");
          List<ComponentListJk> componentListJkList = componentListJkMapper.findComponentList(sql.toString());
          if(componentListJkList != null && componentListJkList.size() > 0){
              for (ComponentListJk componentListJk : componentListJkList) {
                  String ssbjguid = componentListJk.getSSBJGUID();
                  try {
                      //查询该部件的零件清单；
                      StringBuilder ljqdSql = new StringBuilder(" SELECT " +
                              "  *  " +
                              " FROM " +
                              "   CAPP_COMPONENTS_LIST_IF_TEMP  " +
                              " WHERE " +
                              "   IS_ACTIVE = '0' " +
                              "   and SSBJGUID = '"+ssbjguid+"'  " +
                              "    ");
                      List<ComponentListJk> componentListJkList111 = componentListJkMapper.findComponentList(ljqdSql.toString());
                      if(componentListJkList111 != null && componentListJkList111.size() > 0){
                          List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = new ArrayList<>();
                          //字段转化
                          ToColumn(dgMomFgmComponentTempList,componentListJkList111);
                          //批量插入数据库
                          dgMomFgmComponentTempService.saveBatch(dgMomFgmComponentTempList);
                          //批量更新数据;
                          saveOrUpdateBatch(componentListJkList111);
                      }
                      //================完善零件类别处理:该部件下如果存在零件类别为空的数据，那么零件编码相同的数据，零件类别也是相同的========
                      //查询该部件下零件类别;为空的数据;
                      StringBuilder sql2 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE SSBJGUID = '"+ssbjguid+"' and LJLB IS NULL and COMPCODE IS NOT NULL AND ISDELETE = 0   ");
                      List<DgMomFgmComponentTemp>  dgMomFgmComponentList2 =  dgMomFgmComponentTempService.findComponentList(sql2.toString());
                      if(dgMomFgmComponentList2 != null && dgMomFgmComponentList2.size() > 0){
                          for (DgMomFgmComponentTemp momFgmComponent : dgMomFgmComponentList2) {
                              //根据零件编码,查询有零件类别的数据;
                              StringBuilder sql3 = new StringBuilder(" SELECT * FROM DGMOMPTDGFGMCOMPONENTTEMP WHERE " +
                                      " SSBJGUID = '"+ssbjguid+"' " +
                                      " and (LJLB IS NOT NULL AND LJLB NOT IN ( '长管油包管', '短管油包管' )) " +
                                      " and COMPCODE = '"+momFgmComponent.getCOMPCODE()+"' ORDER BY to_number(JLXH,'9999')  ");
                              List<DgMomFgmComponentTemp>  dgMomFgmComponentList3 =  dgMomFgmComponentTempService.findComponentList(sql3.toString());
                              if(dgMomFgmComponentList3 != null && dgMomFgmComponentList3.size() > 0){
                                  String ljlb = dgMomFgmComponentList3.get(0).getLJLB();
                                  momFgmComponent.setLJLB(ljlb);
                                  //更新零件类别；
                                  dgMomFgmComponentTempService.saveOrUpdate(momFgmComponent);
                              }
                          }
                      }
                      //================完善零件类别处理:该部件下如果存在零件类别为空的数据，那么零件编码相同的数据，零件类别也是相同的========


                      //====================102特殊逻辑==========================
                      if(cj.equals("102") && !ssbjguid.contains("MX")){
                          /**
                           * 重构零件清单；
                           * 无管段层级 管屏--》管圈--》管段
                           * 管段缺失
                           */
                          //管段缺失
                          dgMomFgmComponentTempService.tempComponentListToComponentList333(ssbjguid);
                          /**
                           * 重构零件清单；
                           * 管屏数量与管屏下管圈数量并非1:1关系
                           */
                          //管屏数量与管屏下管圈数量并非1:1关系
                          dgMomFgmComponentTempService.tempComponentListToComponentList555(ssbjguid);
//                      /**
//                      * 重构零件清单；
//                      * 管圈数量与管段数量并非1:1关系
//                      */
//                      //管圈数量与管段数量并非1:1关系
                          dgMomFgmComponentTempService.tempComponentListToComponentList666(ssbjguid);
//                      /**
//                       * 重构零件清单；
//                       * 管屏下还有管屏；要把管屏下的零件清楚掉【每清掉一个，要重构一次bom】，再走借用的逻辑
//                       */
                          dgMomFgmComponentTempService.tempComponentListToComponentList444444(ssbjguid);
//                       /**
//                        * 重构零件清单；
//                        * 管屏借用,借用同部件下的零件
//                        */
                          dgMomFgmComponentTempService.tempComponentListToComponentList444(ssbjguid);
                      }
                      //========================================================
                      if(cj.equals("104") && !ssbjguid.contains("MX")){
                          List<DgMomFgmComponentTemp>  dgMomFgmComponentListAdd = new ArrayList<>();
                          //判断该部件是否需要自动补充下级；
                          List<DgMomFgmComponentTemp>  dgMomFgmComponentList666 = dgMomFgmComponentTempService.findTempComponentList(ssbjguid);
                          if(dgMomFgmComponentList666 != null && dgMomFgmComponentList666.size() > 0){
                              for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentList666) {
                                  //判断是否有下级;
                                  List<DgMomFgmComponentTemp>  dgMomFgmComponentList777 = dgMomFgmComponentTempService.findNextTempComponentList(dgMomFgmComponentTemp);
                                  if(dgMomFgmComponentList777 == null || dgMomFgmComponentList777.size() == 0){
                                      //无下级，需要添加下级;
                                      //查询下级零件填充到本部件中;
                                      String drawing111 = dgMomFgmComponentTemp.getDRAWING();
                                      String dc_drawing = drawing111.split("-")[0]+"MX";
                                      //查询借用件所在BOM的版本号（最新）
                                      DgMomFgmComponent jy_dgMomFgmComponent = dgMomFgmComponentService.findComponentByDrawing(dc_drawing);
                                      if(jy_dgMomFgmComponent==null){
                                          continue;
                                      }
                                      //根据图号查询零件清单；
                                      List<DgMomFgmComponent> dgMomFgmComponentList = dgMomFgmComponentService.findComponentListByDrawing222(dc_drawing,jy_dgMomFgmComponent.getSSBJBB());
                                      if (dgMomFgmComponentList != null && dgMomFgmComponentList.size() > 0) {
                                          //重构SEQ_NO和记录序号;
                                          String jlxh = dgMomFgmComponentTemp.getJLXH();
                                          String seqno = dgMomFgmComponentTemp.getSEQNO();
                                          double jlxh_temp = Double.parseDouble(jlxh);
                                          for (DgMomFgmComponent dgMomFgmComponent : dgMomFgmComponentList) {
                                              jlxh_temp += 0.001;
                                              dgMomFgmComponent.setJlxhtemp(jlxh_temp);
                                              //标件跳过
                                              if(dgMomFgmComponent.getDRAWING().contains("TG")
                                                      || dgMomFgmComponent.getDRAWING().contains("DG")
                                                      || dgMomFgmComponent.getDRAWING().contains("GB")
                                                      || dgMomFgmComponent.getDRAWING().contains("JX")
                                                      || dgMomFgmComponent.getSEQNO().contains("F")
                                                      || dgMomFgmComponent.getSEQNO().contains("G")){
                                                  continue;
                                              }
                                              if(dgMomFgmComponent.getSEQNO().contains("/")
                                                      && !dgMomFgmComponent.getSEQNO().contains("-")){
                                                  dgMomFgmComponent.setSEQNO(seqno+"/"+dgMomFgmComponent.getSEQNO().replaceAll("/","-"));
                                                  DgMomFgmComponentTemp dgMomFgmComponentTemp111 = new DgMomFgmComponentTemp();
                                                  BeanUtils.copyProperties(dgMomFgmComponent,dgMomFgmComponentTemp111);
                                                  dgMomFgmComponentTemp111.setUDA2C(dgMomFgmComponentTemp111.getSEQNO());
                                                  dgMomFgmComponentTemp111.setID(UUID.randomUUID().toString());
                                                  dgMomFgmComponentTemp111.setSSBJBB(dgMomFgmComponentTemp.getSSBJBB());
                                                  dgMomFgmComponentTemp111.setSSBJGUID(dgMomFgmComponentTemp.getSSBJGUID());
                                                  dgMomFgmComponentTemp111.setSSBJDH(dgMomFgmComponentTemp.getSSBJDH());
                                                  dgMomFgmComponentTemp111.setUDA9(null);
                                                  dgMomFgmComponentTemp111.setUDA10(null);
                                                  dgMomFgmComponentTemp111.setUDA1N(null);
                                                  dgMomFgmComponentListAdd.add(dgMomFgmComponentTemp111);
                                              }else if(dgMomFgmComponent.getSEQNO().contains("/")
                                                      && dgMomFgmComponent.getSEQNO().contains("-")){
                                                  dgMomFgmComponent.setSEQNO(seqno+"/"+dgMomFgmComponent.getSEQNO().replaceAll("/","-"));
                                                  DgMomFgmComponentTemp dgMomFgmComponentTemp111 = new DgMomFgmComponentTemp();
                                                  BeanUtils.copyProperties(dgMomFgmComponent,dgMomFgmComponentTemp111);
                                                  dgMomFgmComponentTemp111.setUDA2C(dgMomFgmComponentTemp111.getSEQNO());
                                                  dgMomFgmComponentTemp111.setID(UUID.randomUUID().toString());
                                                  dgMomFgmComponentTemp111.setSSBJBB(dgMomFgmComponentTemp.getSSBJBB());
                                                  dgMomFgmComponentTemp111.setSSBJGUID(dgMomFgmComponentTemp.getSSBJGUID());
                                                  dgMomFgmComponentTemp111.setSSBJDH(dgMomFgmComponentTemp.getSSBJDH());
                                                  dgMomFgmComponentTemp111.setUDA9(null);
                                                  dgMomFgmComponentTemp111.setUDA10(null);
                                                  dgMomFgmComponentTemp111.setUDA1N(null);
                                                  dgMomFgmComponentListAdd.add(dgMomFgmComponentTemp111);
                                              }else if(!dgMomFgmComponent.getSEQNO().equals("0") && !dgMomFgmComponent.getSEQNO().contains("/")){
                                                  dgMomFgmComponent.setSEQNO(seqno+"/"+dgMomFgmComponent.getSEQNO());
                                                  DgMomFgmComponentTemp dgMomFgmComponentTemp111 = new DgMomFgmComponentTemp();
                                                  BeanUtils.copyProperties(dgMomFgmComponent,dgMomFgmComponentTemp111);
                                                  dgMomFgmComponentTemp111.setUDA2C(dgMomFgmComponentTemp111.getSEQNO());
                                                  dgMomFgmComponentTemp111.setID(UUID.randomUUID().toString());
                                                  dgMomFgmComponentTemp111.setSSBJBB(dgMomFgmComponentTemp.getSSBJBB());
                                                  dgMomFgmComponentTemp111.setSSBJGUID(dgMomFgmComponentTemp.getSSBJGUID());
                                                  dgMomFgmComponentTemp111.setSSBJDH(dgMomFgmComponentTemp.getSSBJDH());
                                                  dgMomFgmComponentTemp111.setUDA9(null);
                                                  dgMomFgmComponentTemp111.setUDA10(null);
                                                  dgMomFgmComponentTemp111.setUDA1N(null);
                                                  dgMomFgmComponentListAdd.add(dgMomFgmComponentTemp111);
                                              }
                                          }
                                      }
                                  }
                              }
                              if(dgMomFgmComponentListAdd != null && dgMomFgmComponentListAdd.size() > 0){
                                  //查询该部件下的所有数据；
                                  List<DgMomFgmComponentTemp>  dgMomFgmComponentList777  =  dgMomFgmComponentTempService.findAllTempComponentList(ssbjguid);
                                  for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentList777) {
                                      dgMomFgmComponentTemp.setJlxhtemp(Double.parseDouble(dgMomFgmComponentTemp.getJLXH()));
                                  }
                                  dgMomFgmComponentList777.addAll(dgMomFgmComponentListAdd);
                                  dgMomFgmComponentList777.sort(Comparator.comparingDouble(DgMomFgmComponentTemp::getJlxhtemp));
                                  //重编辑记录序号；
                                  int iii = 0;
                                  for (DgMomFgmComponentTemp dgMomFgmComponentTemp : dgMomFgmComponentList777) {
                                      iii+=1;
                                      dgMomFgmComponentTemp.setJLXH(iii+"");
                                      System.out.println(dgMomFgmComponentTemp.getJLXH()+"===="+dgMomFgmComponentTemp.getSEQNO());
                                  }
                                  dgMomFgmComponentTempService.saveOrUpdateBatch(dgMomFgmComponentList777);
                              }
                          }
                      }




                  }catch (Exception e){
                      e.printStackTrace();
                      //如果发生了异常,把数据做已处理记录;
                      StringBuilder sql_yc = new StringBuilder("UPDATE CAPP_COMPONENTS_LIST_IF_TEMP   " +
                              " SET IS_ACTIVE = '1',UDA10 = '解析异常，请排查错误原因'   " +
                              " WHERE SSBJGUID = '"+ssbjguid+"' ");
                      dgMomFgmComponentTempService.updateComponentTempSQL(sql_yc.toString());
                  }
              }
          }else{
              System.out.println("=================【"+cj+"】车间的零件清单已处理完毕" + new Date().toString());
          }



//        //每次抽取1000条数据；总数：10000000
//        int limitCount = 1000;
//        //计划循环次数
//        int cycleNumber = 100;
//        for (int i = 1; i <= cycleNumber; i++) {
//            // 分页参数
//            int startPage = 1;
//            // 分页类
//            PageUtil page = new PageUtil();
//            page.setCurrentPage(startPage);
//            page.setPageSize(limitCount);
//            StringBuilder sql = new StringBuilder(" SELECT " +
//                    "  *  " +
//                    " FROM " +
//                    "   CAPP_COMPONENTS_LIST_IF_TEMP  " +
//                    " WHERE " +
//                    "   IS_ACTIVE = '0'  " +
//                    "   AND SEQ_NO = '0'  " +
//                    "   AND FARM = '"+cj+"' ");

//            sql.append(" AND SSBJGUID IN  (" +
//                    "'{0A48721B-8CCE-4E32-88A1-107365F5391B}'" +
//                    " ) ");
//            sql.append(" AND SSBJGUID IN  (  " +
//                    " SELECT   " +
//                    "   SSBJGUID    " +
//                    " FROM   " +
//                    "   CAPP_COMPONENTS_LIST_IF_TEMP com    " +
//                    " WHERE   " +
//                    "   com.SEQ_NO = '0'    " +
//                    "   AND com.DRAWING IN (" +
//                    "   '197N2421MX' "+
//                      " '105J1131MX', " +
//                      " '105J1132MX', " +
//                      " '105J1133MX', " +
//                      " '105J1134MX', " +
//                      " '47S1121MX', " +
//                      " '47S1122MX', " +
//                      " '47S1123MX', " +
//                      " '47S1124MX', " +
//                      " '49S1111MX', " +
//                      " '49S1113MX', " +
//                      " '49S1114MX', " +
//                      " '94K211MX', " +
//                      " '94K218MX', " +
//                      " '94K22MX'   " +
//                    "   )" +
//                    " ) ");
//            StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql.toString());
//            System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
//            List<ComponentListJk> componentListJkList = componentListJkMapper.findComponentList(pageSqlByOracle.toString());
//            if(componentListJkList!=null && componentListJkList.size()>0){
//                List<DgMomFgmComponentTemp> dgMomFgmComponentTempList = new ArrayList<>();
//                //字段转化
//                ToColumn(dgMomFgmComponentTempList,componentListJkList);
//                //批量插入数据库
//                dgMomFgmComponentTempService.saveBatch(dgMomFgmComponentTempList);
//                //批量更新数据;
//                saveOrUpdateBatch(componentListJkList);
//            }else{
//                break;
//            }
//        }
    }



    @Override
    public List<ComponentListJk> findPartDrawing(String cj, String drawing) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
                "   DRAWING   " +
                " FROM  " +
                "   CAPP_COMPONENTS_LIST_IF_TEMP   " +
                " WHERE  " +
                "   IS_DELETE = '0'   " +
                "   AND SEQ_NO = '0'   " +
                "   AND SUBSTR( FARM, 1, 3 ) = '"+cj+"'   " +
                "   AND DRAWING LIKE '"+drawing+"%'   " +
                " ORDER BY  " +
                "   DRAWING OFFSET 0 ROWS FETCH NEXT 50 ROWS ONLY ");
        return componentListJkMapper.findComponentList(sql.toString());
    }

    private void ToColumn(List<DgMomFgmComponentTemp> dgMomFgmComponentTempList, List<ComponentListJk> componentListJkList) {
        for (ComponentListJk componentListJk : componentListJkList) {
            componentListJk.setIS_ACTIVE(1);
            DgMomFgmComponentTemp dgmomfgmcomponenttemp = new DgMomFgmComponentTemp();
            dgmomfgmcomponenttemp.setUDA5N(componentListJk.getUDA5N());
            dgmomfgmcomponenttemp.setCOMPNAME(componentListJk.getCOMP_NAME());
            dgmomfgmcomponenttemp.setLEN(componentListJk.getLEN());
            dgmomfgmcomponenttemp.setBLANKSIZE(componentListJk.getBLANK_SIZE());
            dgmomfgmcomponenttemp.setUDA10(componentListJk.getUDA10());
            dgmomfgmcomponenttemp.setMODIFYID(componentListJk.getMODIFY_ID());
            dgmomfgmcomponenttemp.setMRL(componentListJk.getMRL());
            dgmomfgmcomponenttemp.setUDA9(componentListJk.getUDA9());
            dgmomfgmcomponenttemp.setUDA8(componentListJk.getUDA8());
            dgmomfgmcomponenttemp.setCOMPCODE(componentListJk.getCOMP_CODE());
            dgmomfgmcomponenttemp.setISACTIVE("1");
            dgmomfgmcomponenttemp.setSSBJGUID(componentListJk.getSSBJGUID());
            dgmomfgmcomponenttemp.setCREATEID(componentListJk.getCREATE_ID());
            dgmomfgmcomponenttemp.setSUMWEIGHT(componentListJk.getSUM_WEIGHT());
            dgmomfgmcomponenttemp.setHEIGHT(componentListJk.getHEIGHT());
            dgmomfgmcomponenttemp.setISDELETE("0");
            dgmomfgmcomponenttemp.setCREATEDATE(componentListJk.getCREATE_DATE());
            dgmomfgmcomponenttemp.setUDA2N(componentListJk.getUDA2N());
            dgmomfgmcomponenttemp.setFILEGUID(componentListJk.getFILEGUID());
            dgmomfgmcomponenttemp.setBJGUID(componentListJk.getBJGUID());
            dgmomfgmcomponenttemp.setDE(componentListJk.getDE());
            dgmomfgmcomponenttemp.setMOMVERSION(componentListJk.getVERSION());
            dgmomfgmcomponenttemp.setSSBJBB(componentListJk.getSSBJBB());
            dgmomfgmcomponenttemp.setJLXH(componentListJk.getJLXH());
            dgmomfgmcomponenttemp.setSSBJDH(componentListJk.getSSBJDH());
            dgmomfgmcomponenttemp.setWALLTHICK(componentListJk.getWALL_THICK());
            dgmomfgmcomponenttemp.setGYSL(componentListJk.getGYSL());
            dgmomfgmcomponenttemp.setCODE(componentListJk.getCODE());
            dgmomfgmcomponenttemp.setREVISENO(componentListJk.getREVISE_NO());
            dgmomfgmcomponenttemp.setDRAWING(componentListJk.getDRAWING());
            dgmomfgmcomponenttemp.setSJBZ(componentListJk.getSJBZ());
            dgmomfgmcomponenttemp.setUDA2(componentListJk.getUDA2());
            dgmomfgmcomponenttemp.setPLMGUIGE(componentListJk.getPLM_GUIGE());
            dgmomfgmcomponenttemp.setROUTELINE(componentListJk.getROUTE_LINE());
            dgmomfgmcomponenttemp.setUDA3C(componentListJk.getUDA3C());
            dgmomfgmcomponenttemp.setTHICK(componentListJk.getTHICK());
            dgmomfgmcomponenttemp.setWIDTH(componentListJk.getWIDTH());
            dgmomfgmcomponenttemp.setLJLB(componentListJk.getLJLB());
            dgmomfgmcomponenttemp.setWLID(componentListJk.getWLID());

            if(componentListJk.getLJLB() != null && !componentListJk.getLJLB().equals("")){
                if(componentListJk.getLJLB().contains("长管含油包管:2件")){
                    dgmomfgmcomponenttemp.setLJLB("长管含油包管:2");
                }
                if(componentListJk.getLJLB().contains("长管含油包管:4件")){
                    dgmomfgmcomponenttemp.setLJLB("长管含油包管:4");
                }
                if(componentListJk.getLJLB().contains("短管含油包管:2件")){
                    dgmomfgmcomponenttemp.setLJLB("短管含油包管:2");
                }
                if (componentListJk.getLJLB().contains("短管含油包管:4件")) {
                    dgmomfgmcomponenttemp.setLJLB("短管含油包管:4");
                }
            }
            dgmomfgmcomponenttemp.setUDA5C(componentListJk.getUDA5C());
            dgmomfgmcomponenttemp.setGYBZ(componentListJk.getGYBZ());
            dgmomfgmcomponenttemp.setQTY(componentListJk.getQTY());
            dgmomfgmcomponenttemp.setWL(componentListJk.getWL());
            dgmomfgmcomponenttemp.setSEQNO(componentListJk.getSEQ_NO());
            dgmomfgmcomponenttemp.setDATAROLE(componentListJk.getDATA_ROLE());
            dgmomfgmcomponenttemp.setUDA5(componentListJk.getUDA5());
            dgmomfgmcomponenttemp.setUDA3N(componentListJk.getUDA3N());
            dgmomfgmcomponenttemp.setCLBZ(componentListJk.getCLBZ());
            dgmomfgmcomponenttemp.setDIAMETER(componentListJk.getDIAMETER());
            dgmomfgmcomponenttemp.setPID("");
            dgmomfgmcomponenttemp.setSSLIGUID(componentListJk.getSSLJGUID());
            dgmomfgmcomponenttemp.setUDA4N(componentListJk.getUDA4N());
            dgmomfgmcomponenttemp.setDATAROLE2(componentListJk.getDATA_ROLE2());
            dgmomfgmcomponenttemp.setUDA6(componentListJk.getUDA6());
            dgmomfgmcomponenttemp.setWLLBGID(componentListJk.getWLLB_GID());
            dgmomfgmcomponenttemp.setUDA1C(componentListJk.getUDA1C());
            dgmomfgmcomponenttemp.setFILEID(componentListJk.getFILEID());
            dgmomfgmcomponenttemp.setVERSION(new Date());
            dgmomfgmcomponenttemp.setMODIFYDATE(componentListJk.getMODIFY_DATE());
            dgmomfgmcomponenttemp.setUDA7(componentListJk.getUDA7());
            dgmomfgmcomponenttemp.setT5LJDH(componentListJk.getT5LJDH());
            dgmomfgmcomponenttemp.setSSLJBB(componentListJk.getSSLJBB());
            dgmomfgmcomponenttemp.setFARM(componentListJk.getFARM());
            dgmomfgmcomponenttemp.setUDA2C(componentListJk.getUDA2C());
            dgmomfgmcomponenttemp.setID(componentListJk.getGID());
            dgmomfgmcomponenttemp.setUDA3(componentListJk.getUDA3());
            dgmomfgmcomponenttemp.setSINGLEWEIGHT(componentListJk.getSINGLE_WEIGHT());
            dgmomfgmcomponenttemp.setSSLJDH(componentListJk.getSSLJDH());
            dgmomfgmcomponenttemp.setFILENO(componentListJk.getFILE_NO());
            dgmomfgmcomponenttemp.setUDA4(componentListJk.getUDA4());
            dgmomfgmcomponenttemp.setUDA1N(componentListJk.getUDA1N());
            dgmomfgmcomponenttemp.setPLMNAME(componentListJk.getPLM_NAME());
            dgmomfgmcomponenttemp.setUDA4C(componentListJk.getUDA4C());
            dgmomfgmcomponenttemp.setUDA1(componentListJk.getUDA1());
            dgmomfgmcomponenttemp.setDATAROLE1(componentListJk.getDATA_ROLE1());
            dgmomfgmcomponenttemp.setMOMCOUNT("");
            dgmomfgmcomponenttemp.setISZL("1");


            dgmomfgmcomponenttemp.setDESIGNPRESSURE(componentListJk.getDESIGNPRESSURE());
            dgmomfgmcomponenttemp.setWORKPRESSURE(componentListJk.getWORKPRESSURE());
            dgmomfgmcomponenttemp.setWATERPRESSURE(componentListJk.getWATERPRESSURE());

            dgMomFgmComponentTempList.add(dgmomfgmcomponenttemp);
        }
    }
}
