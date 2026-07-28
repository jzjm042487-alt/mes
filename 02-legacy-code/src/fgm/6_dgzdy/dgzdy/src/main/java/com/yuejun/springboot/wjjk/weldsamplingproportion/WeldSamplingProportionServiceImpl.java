package com.yuejun.springboot.wjjk.weldsamplingproportion;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.wjjk.util.StringUtils;
import com.yuejun.springboot.wjjk.weldsamplingproportion.dao.*;
import com.yuejun.springboot.wjjk.weldsamplingproportion.model.DGMOMPTDGMOMSAMPRATIOWJTSWH;
import com.yuejun.springboot.wjjk.weldsamplingproportion.model.DGMOMPTDGYJYPARTANDWELD;
import org.springframework.stereotype.Service;
import com.alibaba.fastjson.JSONObject;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeldSamplingProportionServiceImpl {


    public AjaxResult queryPartType() {
        JSONObject jsonObject = new JSONObject();
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<PartTypeDao> partTypeList = JDBCUtils.getForList(conn, PartTypeDao.class, ConstantSqlEnum.QUERY_PARTTYPE_SQL.getValue(), new Object[0]);
            List<WeldTypeDao> weldTypeList = JDBCUtils.getForList(conn, WeldTypeDao.class, ConstantSqlEnum.QUERY_WELDTYPE_SQL.getValue(), new Object[0]);
            jsonObject.put("partType", partTypeList);
            jsonObject.put("weldType", weldTypeList);
            conn.commit();
            AjaxResult var5 = AjaxResult.success(jsonObject);
            return var5;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var4 = AjaxResult.error("查询部件 焊缝类型失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult addWeldSamplingProportion(WeldSamplingInputDao weldSamplingInputDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder addSql = new StringBuilder(ConstantSqlEnum.ADD_SQL.getValue());
            if (ObjectUtils.isEmpty(weldSamplingInputDao)) {
                var4 = AjaxResult.error("未传入数据,新增失败！");
                return var4;
            }

            if (StringUtils.isNotEmpty(weldSamplingInputDao.getPARTTYPEID())) {
                List<String> addMomweldtypenameList = weldSamplingInputDao.getADDMOMWELDTYPE();
                if (!CollectionUtils.isEmpty(addMomweldtypenameList)) {
                    this.add(weldSamplingInputDao, addMomweldtypenameList, conn, addSql);
                }

                if (!CollectionUtils.isEmpty(weldSamplingInputDao.getDELECTMOMWELDTYPE())) {
                    Iterator var5 = weldSamplingInputDao.getDELECTMOMWELDTYPE().iterator();

                    while(var5.hasNext()) {
                        String weldSamplingDao = (String)var5.next();
                        String deleteSql = ConstantSqlEnum.DELETE_SQL.getValue() + weldSamplingInputDao.getPARTTYPEID() + "' AND ID = '" + weldSamplingDao + "'";
                        JDBCUtils.update(conn, deleteSql, new Object[0]);
                    }
                }

                conn.commit();
                var4 = AjaxResult.success("新增焊缝抽检比例成功");
                return var4;
            }

            var4 = AjaxResult.error("部件类型ID必传");
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("新增焊缝抽检比例失败！", var11.getMessage());
            return var4;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult updateWeldSamplingProportion(UpdateWeldSamplingDao updateWeldSamplingDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            conn.commit();
            AjaxResult var10;
            if (ObjectUtils.isEmpty(updateWeldSamplingDao)) {
                var10 = AjaxResult.error("数据为空,修改失败");
                return var10;
            }

            String sql = " UPDATE DGMOMPTDGYJYPARTANDWELD SET  MOMORDERNUMBER = " + updateWeldSamplingDao.getMOMORDERNUMBER() + ", MOMWELDINGCODE = '" + updateWeldSamplingDao.getMOMWELDINGCODE() + "', MOMREPEATINGRANGE = '" + updateWeldSamplingDao.getMOMREPEATINGRANGE() + "', MOMWELDPROCESSES = '" + updateWeldSamplingDao.getMOMWELDPROCESSES() + "' WHERE ID = '" + updateWeldSamplingDao.getID() + "'";
            JDBCUtils.update(conn, sql, new Object[0]);
            conn.commit();
            var10 = AjaxResult.success("修改焊缝抽检比例成功");
            return var10;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("修改焊缝抽检比例失败", var8.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult updateWeldSamplingProportionStatus(UpdateWeldSamplingStatusDao updateWeldSamplingStatusDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            conn.commit();
            AjaxResult var3;
            if (!ObjectUtils.isEmpty(updateWeldSamplingStatusDao)) {
                String sql = " UPDATE DGMOMPTDGYJYPARTANDWELD SET  MOMSTATE = '" + updateWeldSamplingStatusDao.getMOMSTATE() + "', MOMDATASTATE = '" + updateWeldSamplingStatusDao.getMOMDATASTATE() + "' WHERE ID = '" + updateWeldSamplingStatusDao.getID() + "'";
                JDBCUtils.update(conn, sql, new Object[0]);
                conn.commit();
                var3 = AjaxResult.success("修改焊缝抽检比例成功");
                return var3;
            }

            var3 = AjaxResult.error("数据为空,修改失败");
            return var3;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("修改焊缝抽检比例失败", var8.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryWeldSamplingProportion(TypeInputDto typeInputDto) {
        Integer total = 0;
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder stringBuilder = new StringBuilder(ConstantSqlEnum.QUERY_WELD_SAMPLING_PROPORTION_SQL.getValue());
            if (!ObjectUtils.isEmpty(typeInputDto)) {
                String partTypeId = typeInputDto.getPartTypeId();
                String weldTypeId = typeInputDto.getWeldTypeId();
                if (partTypeId != null && !partTypeId.isEmpty()) {
                    stringBuilder.append(" AND  bjlx.id = ").append(partTypeId);
                }

                if (weldTypeId != null && !partTypeId.isEmpty()) {
                    stringBuilder.append(" AND  hflx.id = ").append(weldTypeId);
                }
            }

            List<WeldSamplingProportionDao> weldSamplingProportionList = JDBCUtils.getForList(conn, WeldSamplingProportionDao.class, StringUtils.getPageSqlByOracle(stringBuilder.toString(), typeInputDto.getStartPage(), typeInputDto.getLimitLength()).toString(), new Object[0]);
            if (!CollectionUtils.isEmpty(weldSamplingProportionList)) {
                List<WeldSamplingProportionDao> forList1 = JDBCUtils.getForList(conn, WeldSamplingProportionDao.class, stringBuilder.toString(), new Object[0]);
                total = forList1.size();
                js.put("total", total);
            } else {
                js.put("total", total);
            }

            js.put("weldSamplingProportionList", weldSamplingProportionList);
            conn.commit();
            AjaxResult var16 = AjaxResult.success(js);
            return var16;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var6 = AjaxResult.error("查询焊缝抽检比例失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    public AjaxResult queryAllWeldType(String partId) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String queryAllWeldTypeSql = " SELECT id,MOMWELDTYPENAME FROM DGMOMPTDGMOMFGMWELDTYPE WHERE MOMDATASTATE ='0' ";
            List<WeldTypeDao> allWeldTypeList = JDBCUtils.getForList(conn, WeldTypeDao.class, queryAllWeldTypeSql, new Object[0]);
            String matchingWeldTypeSql = ConstantSqlEnum.MATCHING_WELD_TYPE_SQL.getValue() + partId + "' ";
            List<WeldTypeDao> matchingWeldTypeList = JDBCUtils.getForList(conn, WeldTypeDao.class, matchingWeldTypeSql, new Object[0]);
            List<WeldTypeDao> noMatchingWeldTypeList = new ArrayList();
            if (CollectionUtils.isEmpty(matchingWeldTypeList)) {
                noMatchingWeldTypeList.addAll(allWeldTypeList);
            } else {
                Iterator var9 = allWeldTypeList.iterator();

                while(var9.hasNext()) {
                    WeldTypeDao weldType = (WeldTypeDao)var9.next();
                    boolean isMatched = false;
                    Iterator var12 = matchingWeldTypeList.iterator();

                    while(var12.hasNext()) {
                        WeldTypeDao matchedWeldType = (WeldTypeDao)var12.next();
                        if (weldType.getID().equals(matchedWeldType.getMOMWELDTYPE())) {
                            isMatched = true;
                            break;
                        }
                    }

                    if (!isMatched) {
                        noMatchingWeldTypeList.add(weldType);
                    }
                }
            }

            js.put("matchingWeldTypeList", matchingWeldTypeList);
            js.put("noMatchingWeldTypeList", noMatchingWeldTypeList);
            conn.commit();
            AjaxResult var20 = AjaxResult.success(js);
            return var20;
        } catch (Exception var17) {
            JDBCUtils.dataRollback(conn);
            var17.printStackTrace();
            var5 = AjaxResult.error("查询部件焊缝类型关联失败", var17.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryPercentageSpotChecks(String partAndWeld) {
        StringBuilder stringBuilder = new StringBuilder(ConstantSqlEnum.QUERY_SAMPLING_RATIO_SQL.getValue());
        stringBuilder.append(partAndWeld).append("'");
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<PercentageSpotChecksDao> percentageSpotChecksList = JDBCUtils.getForList(conn, PercentageSpotChecksDao.class, stringBuilder.toString(), new Object[0]);
            List<StandardProcessDao> standardProcessList = (List)((List)Objects.requireNonNull(JDBCUtils.getForList(conn, StandardProcessDao.class, ConstantSqlEnum.TSGX_Sql.getValue(), new Object[0]))).stream().distinct().collect(Collectors.toList());
            js.put("percentageSpotChecksList", percentageSpotChecksList);
            js.put("standardProcessList", standardProcessList);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询抽检比例成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var6 = AjaxResult.error("查询抽检比例失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    public AjaxResult addPercentageSpotChecks(List<AddPercentageSpotChecksDao> addPercentageSpotChecksDaoList, String partAndWeld) {
        Connection conn = null;
        new JSONObject();

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!CollectionUtils.isEmpty(addPercentageSpotChecksDaoList)) {
                Connection finalConn1 = conn;
                Timestamp timestamp = new Timestamp((new Date()).getTime());
//                CafSession curSession = CAFContext.current.getCurrentSession();
//                String userName = curSession.getUserName();

                String userName = "admin";
                String userId = "admin";

                Iterator var27 = addPercentageSpotChecksDaoList.iterator();

                while(var27.hasNext()) {
                    AddPercentageSpotChecksDao addPercentageSpotChecks = (AddPercentageSpotChecksDao)var27.next();
                    String updateSql = " UPDATE  DGMOMPTDGMOMSAMPRATIOWJTSWH SET MOMFLAWDETECTIONRATIO = '" + addPercentageSpotChecks.getMOMFLAWDETECTIONRATIO() + "', MOMFLAWDETECTIONPROCEDURE = '" + addPercentageSpotChecks.getMOMFLAWDETECTIONPROCEDURE() + "', MOMCREATEEDIT_LASTCHANGEDBY ='" + userName + "', MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') WHERE ID ='" + addPercentageSpotChecks.getID() + "' AND NOWATERPRESSURE = '" + addPercentageSpotChecks.getNOWATERPRESSURE() + "' AND MOMDATASTATE ='0'";
                    JDBCUtils.update(finalConn1, updateSql, new Object[0]);
                }
            } else {
                List<FlawDetectionDao> tsfsList = JDBCUtils.getForList(conn, FlawDetectionDao.class, ConstantSqlEnum.TSFSSql.getValue(), new Object[0]);
                List<FlawDetectionDao> tsjdList = JDBCUtils.getForList(conn, FlawDetectionDao.class, ConstantSqlEnum.TSJDSql.getValue(), new Object[0]);
                String addSql = ConstantSqlEnum.ADD_PERCENTAGE_SPOTCHECKS_SQL.getValue();
                DGMOMPTDGMOMSAMPRATIOWJTSWH dgmomptdgmomsampratiowjtswh = new DGMOMPTDGMOMSAMPRATIOWJTSWH();
                this.addSampratioTswh(dgmomptdgmomsampratiowjtswh);
                dgmomptdgmomsampratiowjtswh.setMOMPARTANDWELD(partAndWeld);
                Timestamp timestamp = new Timestamp(dgmomptdgmomsampratiowjtswh.getMOMCREATEEDIT_CREATEDON().getTime());
                Iterator var10 = tsjdList.iterator();

                while(var10.hasNext()) {
                    FlawDetectionDao tsjd = (FlawDetectionDao)var10.next();
                    Iterator var12 = tsfsList.iterator();

                    while(var12.hasNext()) {
                        FlawDetectionDao tsfs = (FlawDetectionDao)var12.next();
                        dgmomptdgmomsampratiowjtswh.setID(UUID.randomUUID().toString());
                        dgmomptdgmomsampratiowjtswh.setNOWATERPRESSURE("0");
                        dgmomptdgmomsampratiowjtswh.setMOMTSNODE(tsjd.getID());
                        dgmomptdgmomsampratiowjtswh.setMOMTSMETHOD(tsfs.getID());
                        String sql = this.getSql(addSql, dgmomptdgmomsampratiowjtswh, timestamp);
                        JDBCUtils.update(conn, sql, new Object[0]);
                        String newSql = this.getNoSySql(addSql, dgmomptdgmomsampratiowjtswh, timestamp);
                        JDBCUtils.update(conn, newSql, new Object[0]);
                    }
                }
            }

            conn.commit();
            AjaxResult var22 = AjaxResult.success("保存抽检比例信息成功");
            return var22;
        } catch (Exception var19) {
            JDBCUtils.dataRollback(conn);
            var19.printStackTrace();
            var6 = AjaxResult.error("保存抽检比例信息失败", var19.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    public AjaxResult querySamplingRule(String tsjdId) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<QuerySamplingRuleDao> samplingRuleList = JDBCUtils.getForList(conn, QuerySamplingRuleDao.class, ConstantSqlEnum.QUERY_SAMPLING_RULE_SQL.getValue() + tsjdId + "'", new Object[0]);
            List<SamplingRuleMaterialInputDao> samplingRuleMaterialList = JDBCUtils.getForList(conn, SamplingRuleMaterialInputDao.class, ConstantSqlEnum.QUERY_CZGL_SQL.getValue(), new Object[0]);
            SamplingRuleMaterialDao samplingRuleMaterial = this.nestingMaterial(samplingRuleMaterialList);
            conn.commit();
            js.put("samplingRuleList", samplingRuleList);
            js.put("samplingRuleMaterial", samplingRuleMaterial);
            AjaxResult var7 = AjaxResult.success("查询抽检规则成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询抽检规则失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult addSamplingRule(List<QuerySamplingRuleDao> samplingRuleDaoList) {
        Connection conn = null;
        new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String addSql = ConstantSqlEnum.ADD_SAMPLING_RULE_SQL.getValue();
            QuerySamplingRuleDao querySamplingRule = new QuerySamplingRuleDao();
            this.addSamplingRuleDao(querySamplingRule);
            Timestamp timestamp = new Timestamp(querySamplingRule.getMOMCREATEEDIT_CREATEDON().getTime());
            if (!CollectionUtils.isEmpty(samplingRuleDaoList)) {
                Iterator var7 = samplingRuleDaoList.iterator();

                while(var7.hasNext()) {
                    QuerySamplingRuleDao samplingRule = (QuerySamplingRuleDao)var7.next();
                    querySamplingRule.setID(UUID.randomUUID().toString());
                    addSql = this.addSamplingRuleSql(samplingRule, addSql, querySamplingRule, timestamp);
                    JDBCUtils.update(conn, addSql, new Object[0]);
                }
            }

            conn.commit();
            AjaxResult var15 = AjaxResult.success("新增规则成功");
            return var15;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var5 = AjaxResult.error("新增抽检规则失败", var12.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult updateSamplingRule(List<QuerySamplingRuleDao> querySamplingRuleDao) {
        Connection conn = null;
        new JSONObject();

        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            AjaxResult var13;
            if (CollectionUtils.isEmpty(querySamplingRuleDao)) {
                var13 = AjaxResult.error("未传入数据,修改失败！");
                return var13;
            } else {
                Iterator var4 = querySamplingRuleDao.iterator();

                while(var4.hasNext()) {
                    QuerySamplingRuleDao samplingRule = (QuerySamplingRuleDao)var4.next();
                    String addSql = "  UPDATE DGMOMPTDGMOMSAMRATITSGZ SET ";
                    StringBuilder stringBuilder = new StringBuilder(addSql);
                    updateSamplingRuleSQL(samplingRule, stringBuilder);
                    JDBCUtils.update(conn, stringBuilder.toString(), new Object[0]);
                }

                conn.commit();
                var13 = AjaxResult.success("修改规则成功");
                return var13;
            }
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            AjaxResult var5 = AjaxResult.error("修改规则失败", var11.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }
    }

    public AjaxResult deleteSamplingRule(String samplingRuleId) {
        Connection conn = null;
        new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (StringUtils.isNotEmpty(samplingRuleId)) {
                //CodeRuleBEAssignService codeRuleBEAssignService = (CodeRuleBEAssignService)SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
                JDBCUtils.update(conn, ConstantSqlEnum.DELETE_SAMPLING_RULE_SQL.getValue() + samplingRuleId + "'", new Object[0]);
                conn.commit();
                var4 = AjaxResult.success("删除规则成功");
                return var4;
            }

            var4 = AjaxResult.error("未传入数据,修改失败！");
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("删除规则失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    private static void updateSamplingRuleSQL(QuerySamplingRuleDao samplingRule, StringBuilder stringBuilder) {
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMBASEMATERIALID1()) && !"".equals(samplingRule.getMOMBASEMATERIALID1()) ? "MOMBASEMATERIALID1 ='" + samplingRule.getMOMBASEMATERIALID1() + "'," : "MOMBASEMATERIALID1 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMBASEMATERIALID2()) && !"".equals(samplingRule.getMOMBASEMATERIALID2()) ? "MOMBASEMATERIALID2 ='" + samplingRule.getMOMBASEMATERIALID2() + "'," : "MOMBASEMATERIALID2 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMDIAMETERLOWERLIMIT1()) && !"".equals(samplingRule.getMOMDIAMETERLOWERLIMIT1()) ? "MOMDIAMETERLOWERLIMIT1 ='" + samplingRule.getMOMDIAMETERLOWERLIMIT1() + "'," : "MOMDIAMETERLOWERLIMIT1 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMDIAMETERLOWERLIMIT2()) && !"".equals(samplingRule.getMOMDIAMETERLOWERLIMIT2()) ? "MOMDIAMETERLOWERLIMIT2 ='" + samplingRule.getMOMDIAMETERLOWERLIMIT2() + "'," : "MOMDIAMETERLOWERLIMIT2 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMDIAMETERUPPERLIMIT1()) && !"".equals(samplingRule.getMOMDIAMETERUPPERLIMIT1()) ? "MOMDIAMETERUPPERLIMIT1 ='" + samplingRule.getMOMDIAMETERUPPERLIMIT1() + "'," : "MOMDIAMETERUPPERLIMIT1 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMDIAMETERUPPERLIMIT2()) && !"".equals(samplingRule.getMOMDIAMETERUPPERLIMIT2()) ? "MOMDIAMETERUPPERLIMIT2 ='" + samplingRule.getMOMDIAMETERUPPERLIMIT2() + "'," : "MOMDIAMETERUPPERLIMIT2 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMGROOVEFORM()) && !"".equals(samplingRule.getMOMGROOVEFORM()) ? "MOMGROOVEFORM ='" + samplingRule.getMOMGROOVEFORM() + "'," : "MOMGROOVEFORM ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMWELDINGMETHOD()) && !"".equals(samplingRule.getMOMWELDINGMETHOD()) ? "MOMWELDINGMETHOD ='" + samplingRule.getMOMWELDINGMETHOD() + "'," : "MOMWELDINGMETHOD ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMDEFAULTSAMPLINGRATIO()) && !"".equals(samplingRule.getMOMDEFAULTSAMPLINGRATIO()) ? "MOMDEFAULTSAMPLINGRATIO ='" + samplingRule.getMOMDEFAULTSAMPLINGRATIO() + "'," : "MOMDEFAULTSAMPLINGRATIO ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMMATERIALPAGE1()) && !"".equals(samplingRule.getMOMMATERIALPAGE1()) ? "MOMBASEMATERIALNAME1 ='" + samplingRule.getMOMMATERIALPAGE1() + "'," : "MOMBASEMATERIALNAME1 ='',");
        stringBuilder.append(StringUtils.isNotEmpty(samplingRule.getMOMMATERIALPAGE2()) && !"".equals(samplingRule.getMOMMATERIALPAGE2()) ? "MOMBASEMATERIALNAME2 ='" + samplingRule.getMOMMATERIALPAGE2() + "'," : "MOMBASEMATERIALNAME2 ='',");
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();

        String userName = "admin";
        String userId = "admin";

        Timestamp timestamp = new Timestamp((new Date()).getTime());
        stringBuilder.append("MOMCREATEEDIT_LASTCHANGEDBY ='").append(userName).append("',").append(" MOMCREATEEDIT_LASTCHANGEDON =").append("TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),").append(" WHERE ID ='").append(samplingRule.getID()).append("'");
    }

    private void add(WeldSamplingInputDao weldSamplingInputDao, List<String> addMomweldtypenameList, Connection conn, StringBuilder addSql) {
        DGMOMPTDGYJYPARTANDWELD dgmomptdgyjypartandweld = new DGMOMPTDGYJYPARTANDWELD();
        this.addPartAndWeld(dgmomptdgyjypartandweld);
        dgmomptdgyjypartandweld.setMOMPARTTYPE(weldSamplingInputDao.getPARTTYPEID());
        Iterator var6 = addMomweldtypenameList.iterator();

        while(var6.hasNext()) {
            String addWeldTypeId = (String)var6.next();
            dgmomptdgyjypartandweld.setMOMWELDTYPE(addWeldTypeId);
            Timestamp timestamp = new Timestamp(dgmomptdgyjypartandweld.getMOMCREATEEDIT_CREATEDON().getTime());
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
            String userName = "admin";
            String userId = "admin";
            String s = addSql.toString() + "'" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + dgmomptdgyjypartandweld.getMOMDATASTATE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + dgmomptdgyjypartandweld.getMOMPARTTYPE() + "','" + dgmomptdgyjypartandweld.getMOMWELDTYPE() + "','" + dgmomptdgyjypartandweld.getMOMDATASTATE() + "' ) ";
            JDBCUtils.update(conn, s, new Object[0]);
        }

    }

    private SamplingRuleMaterialDao nestingMaterial(List<SamplingRuleMaterialInputDao> samplingRuleMaterialList) {
        SamplingRuleMaterialDao samplingRuleMaterial = new SamplingRuleMaterialDao();
        SamplingRuleMaterialDao alloyMaterial = new SamplingRuleMaterialDao();
        SamplingRuleMaterialDao noAlloyMaterial = new SamplingRuleMaterialDao();
        List<SamplingRuleMaterialDao> materialList = new ArrayList();
        alloyMaterial.setName("合金钢");
        alloyMaterial.setId("0");
        noAlloyMaterial.setName("非合金钢");
        noAlloyMaterial.setId("1");
        samplingRuleMaterial.setName("所有材质");
        materialList.add(noAlloyMaterial);
        materialList.add(alloyMaterial);
        samplingRuleMaterial.setChildren(materialList);
        List<SamplingRuleMaterialDao> noAlloyMaterialList = new ArrayList();
        List<SamplingRuleMaterialDao> alloyMaterialList = new ArrayList();
        if (!CollectionUtils.isEmpty(samplingRuleMaterialList)) {
            Iterator var8 = samplingRuleMaterialList.iterator();

            while(var8.hasNext()) {
                SamplingRuleMaterialInputDao materialInputDao = (SamplingRuleMaterialInputDao)var8.next();
                SamplingRuleMaterialDao material = new SamplingRuleMaterialDao();
                material.setId(materialInputDao.getID());
                material.setName(materialInputDao.getMOMMATERIALQUALITY());
                if ("1".equals(materialInputDao.getMOMMATERIALTYPE())) {
                    noAlloyMaterialList.add(material);
                } else if ("0".equals(materialInputDao.getMOMMATERIALTYPE())) {
                    alloyMaterialList.add(material);
                }
            }
        }

        alloyMaterial.setChildren(alloyMaterialList);
        noAlloyMaterial.setChildren(noAlloyMaterialList);
        return samplingRuleMaterial;
    }

    private String addSamplingRuleSql(QuerySamplingRuleDao samplingRule, String addSql, QuerySamplingRuleDao querySamplingRule, Timestamp timestamp) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
        String userName = "admin";
        String userId = "admin";
        addSql = addSql + "'" + querySamplingRule.getID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + querySamplingRule.getMOMDATASTATE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + samplingRule.getMOMBASEMATERIALID1() + "','" + samplingRule.getMOMBASEMATERIALID2() + "','" + samplingRule.getMOMDEFAULTSAMPLINGRATIO() + "','" + samplingRule.getMOMSAMPRATIOWJTSWH() + "','" + samplingRule.getMOMDIAMETERLOWERLIMIT1() + "','" + samplingRule.getMOMDIAMETERLOWERLIMIT2() + "','" + samplingRule.getMOMDIAMETERUPPERLIMIT1() + "','" + samplingRule.getMOMDIAMETERUPPERLIMIT2() + "','" + samplingRule.getMOMGROOVEFORM() + "','" + samplingRule.getMOMWELDINGMETHOD() + "','" + samplingRule.getMOMMATERIALPAGE1() + "','" + samplingRule.getMOMMATERIALPAGE2() + "' ) ";
        return addSql;
    }

    private String getNoSySql(String addSql, DGMOMPTDGMOMSAMPRATIOWJTSWH dgmomptdgmomsampratiowjtswh, Timestamp timestamp) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
        String userName = "admin";
        String userId = "admin";
        String newSql = addSql + "'" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + dgmomptdgmomsampratiowjtswh.getMOMDATASTATE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + 1 + "','" + dgmomptdgmomsampratiowjtswh.getMOMFLAWDETECTIONRATIO() + "','" + dgmomptdgmomsampratiowjtswh.getMOMPARTANDWELD() + "','" + dgmomptdgmomsampratiowjtswh.getMOMTSNODE() + "','" + dgmomptdgmomsampratiowjtswh.getMOMTSMETHOD() + "' ) ";
        return newSql;
    }

    private String getSql(String addSql, DGMOMPTDGMOMSAMPRATIOWJTSWH dgmomptdgmomsampratiowjtswh, Timestamp timestamp) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
        String userName = "admin";
        String userId = "admin";
        String sql = addSql + "'" + dgmomptdgmomsampratiowjtswh.getID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + dgmomptdgmomsampratiowjtswh.getMOMDATASTATE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + dgmomptdgmomsampratiowjtswh.getNOWATERPRESSURE() + "','" + dgmomptdgmomsampratiowjtswh.getMOMFLAWDETECTIONRATIO() + "','" + dgmomptdgmomsampratiowjtswh.getMOMPARTANDWELD() + "','" + dgmomptdgmomsampratiowjtswh.getMOMTSNODE() + "','" + dgmomptdgmomsampratiowjtswh.getMOMTSMETHOD() + "' ) ";
        return sql;
    }

    private QuerySamplingRuleDao addSamplingRuleDao(QuerySamplingRuleDao querySamplingRuleDao) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
        String userName = "admin";
        String userId = "admin";
        querySamplingRuleDao.setMOMCREATEEDIT_CREATEDBY(userName);
        querySamplingRuleDao.setMOMCREATEEDIT_CREATEDON(new Date());
        querySamplingRuleDao.setMOMCREATEEDIT_LASTCHANGEDBY(userName);
        querySamplingRuleDao.setMOMCREATEEDIT_LASTCHANGEDON(new Date());
        querySamplingRuleDao.setMOMDATASTATE("0");
        querySamplingRuleDao.setVERSION(new Date());
        return querySamplingRuleDao;
    }

    private DGMOMPTDGYJYPARTANDWELD addPartAndWeld(DGMOMPTDGYJYPARTANDWELD dgmomptdgyjypartandweld) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
        String userName = "admin";
        String userId = "admin";
        dgmomptdgyjypartandweld.setMOMCREATEEDIT_CREATEDBY(userName);
        dgmomptdgyjypartandweld.setMOMCREATEEDIT_CREATEDON(new Date());
        dgmomptdgyjypartandweld.setMOMCREATEEDIT_LASTCHANGEDBY(userName);
        dgmomptdgyjypartandweld.setMOMCREATEEDIT_LASTCHANGEDON(new Date());
        dgmomptdgyjypartandweld.setMOMDATASTATE("0");
        dgmomptdgyjypartandweld.setVERSION(new Date());
        return dgmomptdgyjypartandweld;
    }

    private DGMOMPTDGMOMSAMPRATIOWJTSWH addSampratioTswh(DGMOMPTDGMOMSAMPRATIOWJTSWH dgmomptdgmomsampratiowjtswh) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
//        String id = curSession.getUserId();
        String userName = "admin";
        String userId = "admin";
        dgmomptdgmomsampratiowjtswh.setMOMCREATEEDIT_CREATEDBY(userName);
        dgmomptdgmomsampratiowjtswh.setMOMCREATEEDIT_CREATEDON(new Date());
        dgmomptdgmomsampratiowjtswh.setMOMCREATEEDIT_LASTCHANGEDBY(userName);
        dgmomptdgmomsampratiowjtswh.setMOMCREATEEDIT_LASTCHANGEDON(new Date());
        dgmomptdgmomsampratiowjtswh.setMOMDATASTATE("0");
        dgmomptdgmomsampratiowjtswh.setVERSION(new Date());
        dgmomptdgmomsampratiowjtswh.setMOMFLAWDETECTIONRATIO("0");
        return dgmomptdgmomsampratiowjtswh;
    }
}

