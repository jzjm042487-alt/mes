package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove;

import com.alibaba.fastjson.JSONArray;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.clone.CloneParameter;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.layout.*;
import com.sun.scenario.effect.impl.sw.sse.SSEBlend_SRC_OUTPeer;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.core.session.CafSession;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.Connection;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class LayoutApproveServiceImpl implements LayoutApproveService{

    private static final String COMMA_SYMBOL = ",";
    private static final String PLUS_SYMBOL = "\\+";

    private String componentOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";
    private String componentBatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder";
    private String bsWeldDetailNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.BsWeldDetail";
    private String bigScreenWeldNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.BigScreenWeld";
    private String smallScreenWeldNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.SmallScreenWeld";
    private String ssWeldDetailNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.SsWeldDetail";

    private String pfNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.DGMOMGLLXWLGLLJPFB";

    private List<String> lldMetaConfigId = Arrays.asList("797fe1e0-1500-4ae5-8b3e-a1ec70177f52");
    private String updateHasGenerateComponentOrderStatusBql = "update DGMOMGLLXLLD.DGMOMGLLXLLD set hasGenerated = '1' where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    private String queryLldBql = "select MOMPARTORDERPLANID from DGMOMGLLXLLD.DGMOMGLLXLLD where MOMDATASTATE = '0' and (hasGenerated = '0' or hasGenerated is null) and MOMPARTORDERPLANID in (@partPlanOrderIds)";

    private String pfmxBql = "select MomMaterial,MomSpecification,MomLength,MomLeftPolish,MomLeftChamfer,MomLeftinsideBoring,MomLeftWeld,MomRightPolish,MomRightChamfer,MOMRIGHTINSIDEBORING,MomRightWeld  from DGMOMGLLXWLGLLJPFB.DGMOMGLLXWLGLLJPFBMX where MOMDATASTATE = '0' and PARENTID = @pfId";

    private List<String> pfMetaConfigId = Arrays.asList("4a2c9153-43b8-4161-ac14-c72765247c96");
    //备料
    private String blBql = "select ID id,MOMPARTORDERPLANID partOrderPlanId,MomJobNumber jobNumber,MomPartDrawingNo partsDrawingNumber,MomComponentDrawingNo componentDrawingNumber,MomBlankinglength requiredLength,MomDesignNumber requiredNum,MomDesignLength length from DGMOMGLLXLLD.DGMOMGLLXLLDBL where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    //自动焊
    private String zdhBql = "select MOMPARTORDERPLANID partOrderPlanId,ID id,MOMJOBNUMBER jobNumber,MOMPARTDRAWINGNO partsDrawingNumber,MOMCOMPONENTDRAWINGNO componentDrawingNumber,MOMSMALLSCREENFORM smallScreenForm,MOMSPLICINGSCREENFORM splicingScreenForm,MOMFLATSTEELLENGTH flatSteelLength,MomSketchNo sketchNo,MomRequiredNumber requiredNum,MOMREQUIREDLENGTH requiredLength from DGMOMGLLXLLD.DGMOMGLLXLLDZDH where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    //弯管
    private String wgBql = "select ID id,MOMPARTORDERPLANID partOrderPlanId,MomJobNumber jobNumber,MomPartDrawingNo partsDrawingNumber,MomComponentDrawingNo componentDrawingNumber,MomTubePanelDrawingNo tubePanelDrawingNo,MomHoleAssemblyNo holeAssemblyNo,MomBendDrawingNo bendDrawingNo,MomRequiredlength requiredLength,MomRequiredNumber requiredNum,Momleftstraightlength leftStraightLength,MomRightstraightLength rightStraightLength,MomElbowHeadNumber elbowHeadNumber,MomBendingRadius bendingRadius from DGMOMGLLXLLD.DGMOMGLLXLLDWG where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    private String kzjBql = "select ID id,MOMPARTORDERPLANID partOrderPlanId,MomJobNumber jobNumber,MomPartDrawingNo partsDrawingNumber,MomComponentDrawingNo componentDrawingNumber,MomTubePanelDrawingNo tubePanelDrawingNo,MomHoleAssemblyNo holeAssemblyNo,MomBendDrawingNo bendDrawingNo,MomRequiredlength requiredLength,MomRequiredNumber requiredNum from DGMOMGLLXLLD.DGMOMGLLXLLDKZJ where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    /**
     * 查询排料记录主表
     */
    public AjaxResult findLayoutRecords(LayoutApprove layoutApprove,Integer limitLength,Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = LayoutApproveSql.findLayoutRecordsSql(layoutApprove);
            //查询排料记录主表
            List<LayoutApprove> layoutApproveList = JDBCUtils.getForList(conn, LayoutApprove.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if (layoutApproveList != null && layoutApproveList.size() > 0) {
                //查询部件信息；
                for (LayoutApprove approve : layoutApproveList) {
                    StringBuilder findPartPlanSql = LayoutApproveSql.findPardPlanSql(approve.getMOMPRODUCTIONORDERID());
                    List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
                    if (partPlanList != null && partPlanList.size() > 0) {
                        String partsdrawingnumber = partPlanList.stream().map(LayoutApprove::getMOMPARTSDRAWINGNUMBER).distinct().collect(Collectors.joining(","));
                        String jobnumber = partPlanList.stream().map(LayoutApprove::getMOMJOBNUMBER).distinct().collect(Collectors.joining(","));
                        approve.setMOMPARTSDRAWINGNUMBER(partsdrawingnumber);
                        approve.setMOMJOBNUMBER(jobnumber);
                    }
                }
                //查询数量；
                List<LayoutApprove> layoutApproveCount = JDBCUtils.getForList(conn, LayoutApprove.class, sql.toString());
                totality = layoutApproveCount.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功", layoutApproveList, totality);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    public AjaxResult findQfTableHeard(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<Map<String, String>> tableHeardList = new ArrayList<>();
            //查询段数最大的数据;
            List<Integer> dlength = new ArrayList();
            StringBuilder findQfTableHeardSql = LayoutApproveSql.findQfTableHeardSql(layoutApprove);
            List<DgMomptMomLljwlglpljgqfb> dgMomptMomLljwlglpljgqfbList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, findQfTableHeardSql.toString());
            if (dgMomptMomLljwlglpljgqfbList != null && dgMomptMomLljwlglpljgqfbList.size() > 0) {
                for (DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb : dgMomptMomLljwlglpljgqfbList) {
                    String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
                    int length = mompipesection.split(",").length;
                    dlength.add(length);
                }
            }
            Map<String, String> map1 = new HashMap<>();
            map1.put("lm", "材质");
            map1.put("zd", "mommaterialquality");
            tableHeardList.add(map1);

            Map<String, String> map2 = new HashMap<>();
            map2.put("lm", "规格");
            map2.put("zd", "momspecifications");
            tableHeardList.add(map2);

            Map<String, String> map3 = new HashMap<>();
            map3.put("lm", "长度");
            map3.put("zd", "momlength");
            tableHeardList.add(map3);

            Map<String, String> map4 = new HashMap<>();
            map4.put("lm", "数量");
            map4.put("zd", "momnumber");
            tableHeardList.add(map4);
            if (dlength != null && dlength.size() > 0) {
                Integer max = Collections.max(dlength);
                for (int i = 1; i <= max; i++) {
                    Map<String, String> map = new HashMap<>();
                    map.put("lm", "第" + i + "段");
                    map.put("zd", "d" + i);
                    tableHeardList.add(map);
                }
            }

//            Map<String, String> map5 = new HashMap<>();
//            map5.put("lm", "审批状态");
//            map5.put("zd", "momapprovestatus");
//            tableHeardList.add(map5);

            Map<String, String> map6 = new HashMap<>();
            map6.put("lm", "排料员");
            map6.put("zd", "createdby");
            tableHeardList.add(map6);

            Map<String, String> map7 = new HashMap<>();
            map7.put("lm", "是否有余料");
            map7.put("zd", "momstockdemand");
            tableHeardList.add(map7);

            conn.commit();
            return AjaxResult.success(tableHeardList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findQfTableData(LayoutApprove layoutApprove,Integer limitLength,
                                      Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;

            List<Map<String, Object>> tableHeardList = new ArrayList<>();
            //查询切法数据;
            StringBuilder findQfTableHeardSql = LayoutApproveSql.findQfTableHeardSql(layoutApprove);
            List<DgMomptMomLljwlglpljgqfb> dgMomptMomLljwlglpljgqfbList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, StringUtils.getPageSqlByOracle(findQfTableHeardSql.toString(), limitLength, startPage).toString());
            if (dgMomptMomLljwlglpljgqfbList != null && dgMomptMomLljwlglpljgqfbList.size() > 0) {
                for (DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb : dgMomptMomLljwlglpljgqfbList) {
                    LinkedHashMap<String, Object> map = new LinkedHashMap<>();
                    map.put("mommaterialquality", dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
                    map.put("momspecifications", dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS());
                    map.put("momlength", dgMomptMomLljwlglpljgqfb.getMOMLENGTH());
                    map.put("momnumber", dgMomptMomLljwlglpljgqfb.getMOMNUMBER());
                    //段的数据
                    String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
                    String[] dzList = mompipesection.split(",");
                    int length = dzList.length;
                    for (int i = 1; i <= length; i++) {
                        map.put("d" + i, dzList[i - 1]);
                    }
                    map.put("momapprovestatus", dgMomptMomLljwlglpljgqfb.getMOMAPPROVESTATUS());
                    map.put("createdby", dgMomptMomLljwlglpljgqfb.getCREATEDBY());
                    map.put("momstockdemand", dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND().equals("1") ? "是" : "否");
                    map.put("id", dgMomptMomLljwlglpljgqfb.getID());
                    map.put("momstocklength", dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH());
                    map.put("momblademargin", dgMomptMomLljwlglpljgqfb.getMOMBLADEMARGIN());


                    tableHeardList.add(map);
                }
                List<DgMomptMomLljwlglpljgqfb> countList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, findQfTableHeardSql.toString());
                totality = countList.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功", tableHeardList, totality);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 查询原材料信息
     */
    public AjaxResult findRawMaterialData(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询原材料信息
            StringBuilder findRawMaterialDataSql = LayoutApproveSql.findRawMaterialDataSql(layoutApprove);
            List<DgMomptMomglLxRawMaterial> dgMomptMomglLxRawMaterialList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, findRawMaterialDataSql.toString());
            conn.commit();
            return AjaxResult.success(dgMomptMomglLxRawMaterialList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    /**
     * 查询原材料信息
     */
    public AjaxResult findPfRawMaterialData(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询原材料信息
            StringBuilder findRawMaterialDataSql = LayoutApproveSql.findPfRawMaterialDataSql(layoutApprove);
            List<DgMomptMomglLxRawMaterial> dgMomptMomglLxRawMaterialList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, findRawMaterialDataSql.toString());
            conn.commit();
            return AjaxResult.success(dgMomptMomglLxRawMaterialList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    /**
     * 切法保存；
     * 新增或者修改通用的;
     */
    public AjaxResult saveQfData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String ylid = "";

            //参数校验
            dgMomptMomLljwlglpljgqfb.setMOMDATASTATE("0");
            dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomptMomLljwlglpljgqfb.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomptMomLljwlglpljgqfb.setMOMAPPROVESTATUS("0");
            //原材料长度
            String momlength = dgMomptMomLljwlglpljgqfb.getMOMLENGTH();
            if (StringUtils.isEmpty(momlength)) {
                throwException("原材料长度不能为空!", -1);
            }
            //原材料下料数量
            String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
            if (StringUtils.isEmpty(momnumber)) {
                throwException("原材料下料数量不能为空!", -1);
            }
            //切法段数
            String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
            if (StringUtils.isEmpty(mompipesection)) {
                throwException("切法段数不能为空!", -1);
            }
            //排料主表ID
            String mompljlbid = dgMomptMomLljwlglpljgqfb.getMOMPLJLBID();
            if (StringUtils.isEmpty(mompljlbid)) {
                throwException("排料主表ID不能为空!", -1);
            }
            //材质
            String mommaterialquality = dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY();
            if (StringUtils.isEmpty(mommaterialquality)) {
                throwException("原材料的材质不能为空!", -1);
            }
            //规格
            String momspecifications = dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS();
            if (StringUtils.isEmpty(momspecifications)) {
                throwException("原材料的规格不能为空!", -1);
            }
            //判断是否有余料;
            String momstockdemand = dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND();
            if (StringUtils.isEmpty(momstockdemand)) {
                throwException("余料状态不能为空!", -1);
            }
            //判断是否有库存ID;
            String kcid = dgMomptMomLljwlglpljgqfb.getKCID();
            if (StringUtils.isEmpty(kcid)) {
                throwException("库存ID不能为空!", -1);
            }
            if (momstockdemand.equals("1")) {
                //余料长度
                String momstocklength = dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH();
                if (StringUtils.isEmpty(momstocklength)) {
                    throwException("余料长度不能为空!", -1);
                }

                //存在余料,余料入库;
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = new DgMomptMomglLxRawMaterial();
                ylid = UUID.randomUUID().toString();
                dgMomptMomglLxRawMaterial.setID(ylid);
                dgMomptMomglLxRawMaterial.setMOMBY1(mompljlbid);
                dgMomptMomglLxRawMaterial.setMOMMATERIAL(dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
                dgMomptMomglLxRawMaterial.setMOMSPECIFICATION(dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ", "").replace("×", "*"));
                dgMomptMomglLxRawMaterial.setMOMLENGTH(new BigDecimal(MathUtil.divide(momstocklength, 1000, 4)));
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal(momnumber));
                dgMomptMomglLxRawMaterial.setMOMISSURPLUS("1");
                dgMomptMomglLxRawMaterial.setMOMDATASTATE("0");
                dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomptMomglLxRawMaterial.setVERSION(new java.sql.Date(new Date().getTime()));
                dgMomptMomglLxRawMaterial.setMOMLSABANDON("0");
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                //保存到原材料库存表中;
                StringBuilder saveRawMaterialSql = LayoutApproveSql.saveRawMaterialSql();
                int updateKcCount = JDBCUtils.update(conn, saveRawMaterialSql.toString(),
                        dgMomptMomglLxRawMaterial.getID(),
                        dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDON(),
                        dgMomptMomglLxRawMaterial.getMOMDATASTATE(),
                        dgMomptMomglLxRawMaterial.getMOMLENGTH(),
                        dgMomptMomglLxRawMaterial.getMOMMATERIAL(),
                        dgMomptMomglLxRawMaterial.getMOMNUMBER(),
                        dgMomptMomglLxRawMaterial.getMOMSPECIFICATION(),
                        dgMomptMomglLxRawMaterial.getVERSION(),
                        dgMomptMomglLxRawMaterial.getMOMISSURPLUS(),
                        dgMomptMomglLxRawMaterial.getMOMBY1(),
                        dgMomptMomglLxRawMaterial.getMOMLSABANDON(), dgMomptMomglLxRawMaterial.getMOMMETER());
                if (updateKcCount == 0) {
                    throwException("保存余料到原材料库存表中发生了SQL异常!!!", -1);
                }
            }

            //把切法保存到切法库中;
            StringBuilder saveDgQfbSql = LayoutApproveSql.saveDgQfbSql();
            dgMomptMomLljwlglpljgqfb.setID(UUID.randomUUID().toString());
            int updateQfCount = JDBCUtils.update(conn, saveDgQfbSql.toString(),
                    dgMomptMomLljwlglpljgqfb.getID(),
                    dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDON(),
                    dgMomptMomLljwlglpljgqfb.getMOMDATASTATE(),
                    dgMomptMomLljwlglpljgqfb.getMOMLENGTH(),
                    dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY(),
                    dgMomptMomLljwlglpljgqfb.getMOMNUMBER(),
                    dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION(),
                    dgMomptMomLljwlglpljgqfb.getMOMPLJLBID(),
                    dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS(),
                    dgMomptMomLljwlglpljgqfb.getVERSION(),
                    dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND(),
                    dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH(),
                    dgMomptMomLljwlglpljgqfb.getMOMAPPROVESTATUS(),
                    ylid,
                    dgMomptMomLljwlglpljgqfb.getKCID(),dgMomptMomLljwlglpljgqfb.getMOMBLADEMARGIN());
            if (updateQfCount == 0) {
                throwException("保存切法时发生了SQL异常!!!", -1);
            }
            //查询库存信息;
            StringBuilder findKcSql = LayoutApproveSql.findKcSql();
            DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
            if (dgMomptMomglLxRawMaterial == null) {
                throwException("选中的原材料库存异常!!!", -1);
            }
            //扣减库存;
            dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(momnumber))));
            dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
            StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
            int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
            if (updateKcCount == 0) {
                throwException("更新库存时发生了SQL异常!!!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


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


    public AjaxResult findQfDetailData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
            DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());
            conn.commit();
            return AjaxResult.success(qfDetail);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /**
     * 切法保存；
     * 修改
     */
    public AjaxResult editQfCheckData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////
            //判断原切法是否有余料，如果有，判断是否被占用；
            StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
            DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());
            if (qfDetail.getMOMSTOCKDEMAND().equals("1")) {
                //存在余料，判断是否被占用
                StringBuilder sqlQf = LayoutApproveSql.saveKcYlZySql(qfDetail);
                List<DgMomptMomglLxRawMaterial> kcbList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlQf.toString());
                //如果存在余料，判断该余料是否被占用;
                if (kcbList != null && kcbList.size() > 0) {
                    System.out.println("余料存在，未被占用");
                } else {
                    throwException("余料长度为：【" + qfDetail.getMOMSTOCKLENGTH() + "mm】占用了", -1);
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


    }

    /**
     * 切法；
     * 修改保存
     */
    public AjaxResult editSaveQfData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            //切法ID
            String id = dgMomptMomLljwlglpljgqfb.getID();
            if (StringUtils.isEmpty(id)) {
                throwException("切法ID不能为空!", -1);
            }
            //原材料长度
            String momlength = dgMomptMomLljwlglpljgqfb.getMOMLENGTH();
            if (StringUtils.isEmpty(momlength)) {
                throwException("原材料长度不能为空!", -1);
            }
            //原材料下料数量
            String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
            if (StringUtils.isEmpty(momnumber)) {
                throwException("原材料下料数量不能为空!", -1);
            }
            //切法段数
            String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
            if (StringUtils.isEmpty(mompipesection)) {
                throwException("切法段数不能为空!", -1);
            }
            //排料主表ID
            String mompljlbid = dgMomptMomLljwlglpljgqfb.getMOMPLJLBID();
            if (StringUtils.isEmpty(mompljlbid)) {
                throwException("排料主表ID不能为空!", -1);
            }
            //材质
            String mommaterialquality = dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY();
            if (StringUtils.isEmpty(mommaterialquality)) {
                throwException("原材料的材质不能为空!", -1);
            }
            //规格
            String momspecifications = dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS();
            if (StringUtils.isEmpty(momspecifications)) {
                throwException("原材料的规格不能为空!", -1);
            }
            //判断是否有余料;
            String momstockdemand = dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND();
            if (StringUtils.isEmpty(momstockdemand)) {
                throwException("余料状态不能为空!", -1);
            }
            //判断是否有库存ID;
            String kcid = dgMomptMomLljwlglpljgqfb.getKCID();
            if (StringUtils.isEmpty(kcid)) {
                throwException("库存ID不能为空!", -1);
            }
            if (momstockdemand.equals("1")) {
                //余料长度
                String momstocklength = dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH();
                if (StringUtils.isEmpty(momstocklength)) {
                    throwException("余料长度不能为空!", -1);
                }
            }
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////
            //判断原切法是否有余料，如果有，判断是否被占用；
            StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
            DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());
            if (qfDetail.getMOMSTOCKDEMAND().equals("1")) {
                //存在余料，判断是否被占用
                StringBuilder sqlQf = LayoutApproveSql.saveKcYlZySql(qfDetail);
                List<DgMomptMomglLxRawMaterial> kcbList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlQf.toString());
                //如果存在余料，判断该余料是否被占用;
                if (kcbList != null && kcbList.size() > 0) {
                    System.out.println("余料存在，未被占用");
                } else {
                    throwException("余料被拼法占用了", -1);
                }
                //存在余料，但是余料没有被占用;
                //删除余料库存;
                StringBuilder delYlKc = LayoutApproveSql.delYlKcSql(kcbList.get(0));
                int update = JDBCUtils.update(conn, delYlKc.toString());
                if (update == 0) {
                    throwException("更新余料库存发生了异常!!!", -1);
                }
                //删除切法数据;
                StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                if (updateQF == 0) {
                    throwException("更新切法时发生了异常!!!", -1);
                }
                //恢复原有库存；
                String momnumber1 = qfDetail.getMOMNUMBER();
                //查询原来的原材料库存
                String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //累加库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                //走新增的逻辑;
                addQf(dgMomptMomLljwlglpljgqfb, conn);
            } else {
                //不存在余料；
                //删除切法数据;
                StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                if (updateQF == 0) {
                    throwException("更新切法时发生了异常!!!", -1);
                }
                //恢复原有库存；
                String momnumber1 = qfDetail.getMOMNUMBER();
                //查询原来的原材料库存
                String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //累加库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                //走新增的逻辑;
                addQf(dgMomptMomLljwlglpljgqfb, conn);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    private void addQf(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, Connection conn) throws BaseException {
        dgMomptMomLljwlglpljgqfb.setMOMDATASTATE("0");
        dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
        dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
        dgMomptMomLljwlglpljgqfb.setVERSION(new java.sql.Date(new Date().getTime()));
        dgMomptMomLljwlglpljgqfb.setMOMAPPROVESTATUS("0");
        String ylid = "";


        //原材料长度
        String momlength = dgMomptMomLljwlglpljgqfb.getMOMLENGTH();
        if (StringUtils.isEmpty(momlength)) {
            throwException("原材料长度不能为空!", -1);
        }
        //原材料下料数量
        String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
        if (StringUtils.isEmpty(momnumber)) {
            throwException("原材料下料数量不能为空!", -1);
        }
        //切法段数
        String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
        if (StringUtils.isEmpty(mompipesection)) {
            throwException("切法段数不能为空!", -1);
        }
        //排料主表ID
        String mompljlbid = dgMomptMomLljwlglpljgqfb.getMOMPLJLBID();
        if (StringUtils.isEmpty(mompljlbid)) {
            throwException("排料主表ID不能为空!", -1);
        }
        //材质
        String mommaterialquality = dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY();
        if (StringUtils.isEmpty(mommaterialquality)) {
            throwException("原材料的材质不能为空!", -1);
        }
        //规格
        String momspecifications = dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS();
        if (StringUtils.isEmpty(momspecifications)) {
            throwException("原材料的规格不能为空!", -1);
        }
        //判断是否有余料;
        String momstockdemand = dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND();
        if (StringUtils.isEmpty(momstockdemand)) {
            throwException("余料状态不能为空!", -1);
        }
        //判断是否有库存ID;
        String kcid = dgMomptMomLljwlglpljgqfb.getKCID();
        if (StringUtils.isEmpty(kcid)) {
            throwException("库存ID不能为空!", -1);
        }

        if (momstockdemand.equals("1")) {
            //余料长度
            String momstocklength = dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH();
            if (StringUtils.isEmpty(momstocklength)) {
                throwException("余料长度不能为空!", -1);
            }
            //存在余料,余料入库;
            DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = new DgMomptMomglLxRawMaterial();
            ylid = UUID.randomUUID().toString();
            dgMomptMomglLxRawMaterial.setID(ylid);
            dgMomptMomglLxRawMaterial.setMOMBY1(mompljlbid);
            dgMomptMomglLxRawMaterial.setMOMMATERIAL(dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
            dgMomptMomglLxRawMaterial.setMOMSPECIFICATION(dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ", "").replace("×", "*"));
            dgMomptMomglLxRawMaterial.setMOMLENGTH(new BigDecimal(MathUtil.divide(momstocklength, 1000, 4)));
            dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal(momnumber));
            dgMomptMomglLxRawMaterial.setMOMISSURPLUS("1");
            dgMomptMomglLxRawMaterial.setMOMDATASTATE("0");
            dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomptMomglLxRawMaterial.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomptMomglLxRawMaterial.setMOMLSABANDON("0");
            dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
            //保存到原材料库存表中;
            StringBuilder saveRawMaterialSql = LayoutApproveSql.saveRawMaterialSql();
            int updateKcCount = JDBCUtils.update(conn, saveRawMaterialSql.toString(),
                    dgMomptMomglLxRawMaterial.getID(),
                    dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDON(),
                    dgMomptMomglLxRawMaterial.getMOMDATASTATE(),
                    dgMomptMomglLxRawMaterial.getMOMLENGTH(),
                    dgMomptMomglLxRawMaterial.getMOMMATERIAL(),
                    dgMomptMomglLxRawMaterial.getMOMNUMBER(),
                    dgMomptMomglLxRawMaterial.getMOMSPECIFICATION(),
                    dgMomptMomglLxRawMaterial.getVERSION(),
                    dgMomptMomglLxRawMaterial.getMOMISSURPLUS(),
                    dgMomptMomglLxRawMaterial.getMOMBY1(),
                    dgMomptMomglLxRawMaterial.getMOMLSABANDON(), dgMomptMomglLxRawMaterial.getMOMMETER());
            if (updateKcCount == 0) {
                throwException("保存余料到原材料库存表中发生了SQL异常!!!", -1);
            }
        }
        //把切法保存到切法库中;
        StringBuilder saveDgQfbSql = LayoutApproveSql.saveDgQfbSql();
        dgMomptMomLljwlglpljgqfb.setID(UUID.randomUUID().toString());
        int updateQfCount = JDBCUtils.update(conn, saveDgQfbSql.toString(),
                dgMomptMomLljwlglpljgqfb.getID(),
                dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDBY(),
                dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDON(),
                dgMomptMomLljwlglpljgqfb.getMOMDATASTATE(),
                dgMomptMomLljwlglpljgqfb.getMOMLENGTH(),
                dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY(),
                dgMomptMomLljwlglpljgqfb.getMOMNUMBER(),
                dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION(),
                dgMomptMomLljwlglpljgqfb.getMOMPLJLBID(),
                dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS(),
                dgMomptMomLljwlglpljgqfb.getVERSION(),
                dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND(),
                dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH(),
                dgMomptMomLljwlglpljgqfb.getMOMAPPROVESTATUS(),
                ylid,
                dgMomptMomLljwlglpljgqfb.getKCID());
        if (updateQfCount == 0) {
            throwException("保存切法时发生了SQL异常!!!", -1);
        }
        //查询库存信息;
        StringBuilder findKcSql = LayoutApproveSql.findKcSql();
        DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
        if (dgMomptMomglLxRawMaterial == null) {
            throwException("选中的原材料库存异常!!!", -1);
        }
        //扣减库存;
        dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(momnumber))));
        dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
        StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
        int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
        if (updateKcCount == 0) {
            throwException("更新库存时发生了SQL异常!!!", -1);
        }

    }


    /**
     * 切法；
     * 删除
     */
    public AjaxResult deleteQfData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb111) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验
            String ids = dgMomptMomLljwlglpljgqfb111.getID();
            if (StringUtils.isEmpty(ids)) {
                throwException("要删除的切法ID不能为空!", -1);
            }
            //考虑批量删除问题；
            String[] split = ids.split(",");
            for (String id : split) {
                ////////////////////////////////////////////////////////////////////////////////////////////////////////////
                //判断原切法是否有余料，如果有，判断是否被占用；
                DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb = new DgMomptMomLljwlglpljgqfb();
                dgMomptMomLljwlglpljgqfb.setID(id);
                StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
                DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());


                //查询原料库存;
                StringBuilder sqlyclkc = LayoutApproveSql.findYclKcSql(qfDetail);
                List<DgMomptMomglLxRawMaterial> yclkcList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlyclkc.toString());
                if (yclkcList != null && yclkcList.size() == 1) {
                    dgMomptMomLljwlglpljgqfb.setKCID(yclkcList.get(0).getID());
                } else {
                    throwException("原材料长度为：【" + qfDetail.getMOMLENGTH() + "mm】库存信息查不到！", -1);
                }

                if (qfDetail.getMOMSTOCKDEMAND().equals("1")) {
                    //存在余料，判断是否被占用
                    StringBuilder sqlQf = LayoutApproveSql.saveKcYlZySql(qfDetail);
                    List<DgMomptMomglLxRawMaterial> kcbList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlQf.toString());
                    //如果存在余料，判断该余料是否被占用;
                    if (kcbList != null && kcbList.size() > 0) {
                        System.out.println("余料存在，未被占用");
                    } else {
                        throwException("余料长度为：【" + qfDetail.getMOMSTOCKLENGTH() + "mm】占用了", -1);
                    }
                    //存在余料，但是余料没有被占用;
                    //删除余料库存;
                    StringBuilder delYlKc = LayoutApproveSql.delYlKcSql(kcbList.get(0));
                    int update = JDBCUtils.update(conn, delYlKc.toString());
                    if (update == 0) {
                        throwException("更新余料库存发生了异常!!!", -1);
                    }
                    //删除切法数据;
                    StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                    int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                    if (updateQF == 0) {
                        throwException("更新切法时发生了异常!!!", -1);
                    }
                    //恢复原有库存；
                    String momnumber1 = qfDetail.getMOMNUMBER();
                    //查询原来的原材料库存
                    String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                    //查询库存信息;
                    StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                    DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                    if (dgMomptMomglLxRawMaterial == null) {
                        throwException("选中的原材料库存异常!!!", -1);
                    }
                    //累加库存;
                    dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                    dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                    StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                    int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                    if (updateKcCount == 0) {
                        throwException("更新库存时发生了SQL异常!!!", -1);
                    }
                } else {
                    //不存在余料；
                    //删除切法数据;
                    StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                    int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                    if (updateQF == 0) {
                        throwException("更新切法时发生了异常!!!", -1);
                    }
                    //恢复原有库存；
                    String momnumber1 = qfDetail.getMOMNUMBER();
                    //查询原来的原材料库存
                    String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                    //查询库存信息;
                    StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                    DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                    if (dgMomptMomglLxRawMaterial == null) {
                        throwException("选中的原材料库存异常!!!", -1);
                    }
                    //累加库存;
                    dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                    dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                    StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                    int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                    if (updateKcCount == 0) {
                        throwException("更新库存时发生了SQL异常!!!", -1);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


    }


    /**
     * 查询工号;
     * @param layoutApprove
     * @param
     * @return
     */
    public AjaxResult queryJobNumber(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询工号；
            StringBuilder findPartPlanSql = LayoutApproveSql.findPardPlanSql(layoutApprove.getMOMPRODUCTIONORDERID());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult queryPartNumber(LayoutApprove layoutApprove) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询工号；
            StringBuilder findPartPlanSql = LayoutApproveSql.findPardPlanInfoSql(layoutApprove.getMOMPRODUCTIONORDERID(), layoutApprove.getMOMJOBNUMBER());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult queryComponentNumber(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询零件号；
            StringBuilder findPartPlanSql = LayoutApproveSql.findComponentInfoSql(layoutApprove.getMOMPRODUCTIONORDERID(), layoutApprove.getID());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 查询下料长度;
     * @param layoutApprove
     * @param
     * @return  momcomponentid
     */
    public AjaxResult queryComponentXlLength(LayoutApprove layoutApprove) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据零件的下料长度
            StringBuilder findPartPlanSql = LayoutApproveSql.findComponentXlInfoSql(layoutApprove.getMOMPRODUCTIONORDERID(), layoutApprove.getID(), layoutApprove.getMOMCOMPONENTDRAWINGNO(),layoutApprove.getMOMCOMPONENTID());
            List<DgMomPtdgLxLLdbl> partPlanList = JDBCUtils.getForList(conn, DgMomPtdgLxLLdbl.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 拼法
     * 新增
     */
    public AjaxResult insertSavePfData(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if(StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMBLADEMARGIN())){
                dgMomPtLxwlglljpfb.setMOMBLADEMARGIN("0");
            }
            //参数校验；
            if (dgMomPtLxwlglljpfb == null) {
                throwException("切法参数不能为空!!!", -1);
            }
            //排料主表ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getPLJLBID())) {
                throwException("排料主表ID不能为空!!!", -1);
            }
            //部件计划ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID())) {
                throwException("部件计划ID不能为空!!!", -1);
            }
            //工号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMJOBNUMBER())) {
                throwException("工号不能为空!!!", -1);
            }
            //部件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNO())) {
                throwException("部件图号不能为空!!!", -1);
            }
            //部件名称
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNAME())) {
                throwException("部件名称不能为空!!!", -1);
            }
            //零件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO())) {
                throwException("零件图号不能为空!!!", -1);
            }
            //材质
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMMATERIAL())) {
                throwException("材质不能为空!!!", -1);
            }
            //规格
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMSPECIFICATION())) {
                throwException("规格不能为空!!!", -1);
            }
            //本次下料数
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMROOTNUMBER())) {
                throwException("本次下料数不能为空!!!", -1);
            }
            //下料长度
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH())) {
                throwException("下料长度不能为空!!!", -1);
            }
            //零件ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTID())) {
                throwException("零件ID不能为空!!!", -1);
            }
            //落料单ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMLLDID())) {
                throwException("落料单ID不能为空!!!", -1);
            }

            //管段集合
            if (dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList() == null || dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList().size() == 0) {
                throwException("管段集合不能为空!!!", -1);
            }
            String zb_id = UUID.randomUUID().toString();
            //完善参数;
            dgMomPtLxwlglljpfb.setID(zb_id);
            dgMomPtLxwlglljpfb.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomPtLxwlglljpfb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            dgMomPtLxwlglljpfb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomPtLxwlglljpfb.setMOMDATASTATE("0");
            //保存主表;
            StringBuilder sql = LayoutApproveSql.insertSaveQfZbSql();
            int update = JDBCUtils.update(conn, sql.toString(),
                    dgMomPtLxwlglljpfb.getID(),
                    dgMomPtLxwlglljpfb.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomPtLxwlglljpfb.getMOMCREATEEDIT_CREATEDON(),
                    dgMomPtLxwlglljpfb.getMOMDATASTATE(),
                    dgMomPtLxwlglljpfb.getVERSION(),
                    dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO(),
                    dgMomPtLxwlglljpfb.getMOMJOBNUMBER(),
                    dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNAME(),
                    dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNO(),
                    dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID(),
                    dgMomPtLxwlglljpfb.getMOMROOTNUMBER(),
                    dgMomPtLxwlglljpfb.getMOMMATERIAL(),
                    dgMomPtLxwlglljpfb.getMOMSPECIFICATION(),
                    dgMomPtLxwlglljpfb.getPLJLBID(),
                    dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH(),
                    dgMomPtLxwlglljpfb.getMOMCOMPONENTID(),
                    dgMomPtLxwlglljpfb.getMOMLLDID());
            if (update == 0) {
                throwException("保存排料主表SQL异常!!!", -1);
            }
            //更新落料零件的已下发数量;
            String momcomponentid = dgMomPtLxwlglljpfb.getMOMLLDID();
            StringBuilder lldSql = LayoutApproveSql.findLldSql(momcomponentid);
            DgMomPtdgLxLLdbl lld = JDBCUtils.getInstance(conn, DgMomPtdgLxLLdbl.class, lldSql.toString());
            lld.setMOMLAYOUTEDNUMBER(new BigDecimal((lld.getMOMLAYOUTEDNUMBER().intValue() + Integer.parseInt(dgMomPtLxwlglljpfb.getMOMROOTNUMBER() + ""))));
            StringBuilder lldUpdateSql = LayoutApproveSql.updateLldSql();
            int update1 = JDBCUtils.update(conn, lldUpdateSql.toString(), lld.getMOMLAYOUTEDNUMBER(), lld.getID());
            if (update1 == 0) {
                throwException("更新落料单SQL异常!!!", -1);
            }
            //校验管段集合参数；
            List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList();
            int i = 1;
            for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                dgMomPtLxwlglljpfbmx.setPARENTID(zb_id);
                dgMomPtLxwlglljpfbmx.setID(UUID.randomUUID().toString());
                dgMomPtLxwlglljpfbmx.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgMomPtLxwlglljpfbmx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomPtLxwlglljpfbmx.setMOMDATASTATE("0");
                //余料状态
                String momissurplus = dgMomPtLxwlglljpfbmx.getMOMISSURPLUS();
                if (StringUtils.isNull(momissurplus)) {
                    throwException("余料状态不能为空!!!", -1);
                }
                //顺序号
                String momserialnumber = dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER();
                if (StringUtils.isNull(momserialnumber)) {
                    throwException("本次下料数不能为空!!!", -1);
                }
                //材质
                String mommaterial = dgMomPtLxwlglljpfbmx.getMOMMATERIAL();
                if (StringUtils.isNull(mommaterial)) {
                    throwException("材质不能为空!!!", -1);
                }
                //规格
                String momspecification = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                if (StringUtils.isNull(momspecification)) {
                    throwException("规格不能为空!!!", -1);
                }
                //原材料长度
                BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
                if (StringUtils.isNull(momlength)) {
                    throwException("长度不能为空!!!", -1);
                }
                //本次切割长度
                String momcuttinglength = dgMomPtLxwlglljpfbmx.getMOMCUTTINGLENGTH();
                if (StringUtils.isNull(momcuttinglength)) {
                    throwException("本次切割长度不能为空!!!", -1);
                }

                //管子原材料ID
                String kcid = dgMomPtLxwlglljpfbmx.getKCID();
                if (StringUtils.isNull(kcid)) {
                    throwException("管子材料ID不能为空!!!", -1);
                }
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //判断原材料是否是余料；
                if(dgMomptMomglLxRawMaterial.getMOMISSURPLUS().equals("1")){
                    //判断有没有用这个余料进行切割;
                    if(Integer.parseInt(momcuttinglength) == momlength.intValue()){
                        //没有进行二次切割
                    }else{
                        //余料，进行二次切割;
                        //查询余料是那个切法切除来的;
                        String id = dgMomptMomglLxRawMaterial.getID();
                        //查询切法主表；
                        StringBuilder sql_qf = LayoutApproveSql.findQfZbInfoSql(id);
                        DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb = JDBCUtils.getInstance(conn,DgMomptMomLljwlglpljgqfb.class,sql_qf.toString());
                        if(dgMomptMomLljwlglpljgqfb == null){
                            throwException("查询切法信息SQL异常!!!", -1);
                        }
                        //数据更新；
                        String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
                        BigDecimal momrootnumber = dgMomPtLxwlglljpfb.getMOMROOTNUMBER();
                        dgMomptMomLljwlglpljgqfb.setMOMNUMBER(MathUtil.subtract(momnumber,momrootnumber).intValue()+"");
                        StringBuilder qfb_update = LayoutApproveSql.updateQfbNumber();
                        int update2 = JDBCUtils.update(conn, qfb_update.toString(), dgMomptMomLljwlglpljgqfb.getMOMNUMBER(), dgMomptMomLljwlglpljgqfb.getID());
                        if(update2 == 0){
                            throwException("更新原切法信息SQL异常!!!", -1);
                        }
                        DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb1 = new DgMomptMomLljwlglpljgqfb();
                        //新增切法；把最后一段进行二次切割;
                        BeanUtils.copyProperties(dgMomptMomLljwlglpljgqfb,dgMomptMomLljwlglpljgqfb1);
                        dgMomptMomLljwlglpljgqfb1.setMOMNUMBER(momrootnumber.toString());
                        dgMomptMomLljwlglpljgqfb1.setID(UUID.randomUUID().toString());
                        dgMomptMomLljwlglpljgqfb1.setMOMBLADEMARGIN(dgMomPtLxwlglljpfb.getMOMBLADEMARGIN()+"");

                        String mompipesection = dgMomptMomLljwlglpljgqfb1.getMOMPIPESECTION();
                        String[] split = mompipesection.split(",");
                        //余料
                        String s = split[split.length - 1];
                        String momlength1 = dgMomPtLxwlglljpfbmx.getMOMCUTTINGLENGTH();
                        //二次余料；
                        Double divide1 = MathUtil.subtract(s, momlength1);//没有扣减损耗
                        Double divide = MathUtil.subtract(divide1,dgMomPtLxwlglljpfb.getMOMBLADEMARGIN());
                        List temp_list = new ArrayList();
                        for (int j = 0; j < split.length; j++) {
                            if(j==split.length-1){
                                continue;
                            }
                            temp_list.add(split[j]);
                        }
                        temp_list.add(momlength1);
                        temp_list.add(divide.intValue()+"");
                        dgMomptMomLljwlglpljgqfb1.setMOMPIPESECTION(temp_list.stream().collect(Collectors.joining(","))+",");


                        //================================================
                        //新增余料;
                        //存在余料,余料入库;
                        DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial_yl = new DgMomptMomglLxRawMaterial();
                        dgMomptMomglLxRawMaterial_yl.setID(UUID.randomUUID().toString());
                        dgMomptMomglLxRawMaterial_yl.setMOMBY1(dgMomptMomLljwlglpljgqfb1.getMOMPLJLBID());

                        dgMomptMomglLxRawMaterial_yl.setMOMMATERIAL(dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
                        dgMomptMomglLxRawMaterial_yl.setMOMSPECIFICATION(dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ", "").replace("×", "*"));

                        dgMomptMomglLxRawMaterial_yl.setMOMLENGTH(new BigDecimal(MathUtil.divide(divide, 1000, 4)));
                        dgMomptMomglLxRawMaterial_yl.setMOMNUMBER(new BigDecimal(dgMomptMomLljwlglpljgqfb1.getMOMNUMBER()));
                        dgMomptMomglLxRawMaterial_yl.setMOMISSURPLUS("1");
                        dgMomptMomglLxRawMaterial_yl.setMOMDATASTATE("0");
                        dgMomptMomglLxRawMaterial_yl.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMomptMomglLxRawMaterial_yl.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMomptMomglLxRawMaterial_yl.setVERSION(new java.sql.Date(new Date().getTime()));
                        dgMomptMomglLxRawMaterial_yl.setMOMLSABANDON("0");
                        dgMomptMomglLxRawMaterial_yl.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial_yl.getMOMNUMBER(), dgMomptMomglLxRawMaterial_yl.getMOMLENGTH()).toString()));
                        //保存到原材料库存表中;
                        StringBuilder saveRawMaterialSql = LayoutApproveSql.saveRawMaterialSql();
                        int updateKcCount = JDBCUtils.update(conn, saveRawMaterialSql.toString(),
                                dgMomptMomglLxRawMaterial_yl.getID(),
                                dgMomptMomglLxRawMaterial_yl.getMOMCREATEEDIT_CREATEDBY(),
                                dgMomptMomglLxRawMaterial_yl.getMOMCREATEEDIT_CREATEDON(),
                                dgMomptMomglLxRawMaterial_yl.getMOMDATASTATE(),
                                dgMomptMomglLxRawMaterial_yl.getMOMLENGTH(),
                                dgMomptMomglLxRawMaterial_yl.getMOMMATERIAL(),
                                dgMomptMomglLxRawMaterial_yl.getMOMNUMBER(),
                                dgMomptMomglLxRawMaterial_yl.getMOMSPECIFICATION(),
                                dgMomptMomglLxRawMaterial_yl.getVERSION(),
                                dgMomptMomglLxRawMaterial_yl.getMOMISSURPLUS(),
                                dgMomptMomglLxRawMaterial_yl.getMOMBY1(),
                                dgMomptMomglLxRawMaterial_yl.getMOMLSABANDON(),
                                dgMomptMomglLxRawMaterial_yl.getMOMMETER());
                        if (updateKcCount == 0) {
                            throwException("保存余料到原材料库存表中发生了SQL异常!!!", -1);
                        }
                        //新增切法数据;
                        //把切法保存到切法库中;
                        StringBuilder saveDgQfbSql = LayoutApproveSql.saveDgQfbSql();
                        //余料ID
                        dgMomptMomLljwlglpljgqfb1.setMOMMATERIALID(dgMomptMomglLxRawMaterial_yl.getID());

                        dgMomptMomLljwlglpljgqfb1.setVERSION(new java.sql.Date(new Date().getTime()));
                        dgMomptMomLljwlglpljgqfb1.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMomptMomLljwlglpljgqfb1.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMomptMomLljwlglpljgqfb1.setMOMDATASTATE("0");
                        dgMomptMomLljwlglpljgqfb1.setMOMSTOCKLENGTH(divide.intValue()+"");

                        int updateQfCount = JDBCUtils.update(conn, saveDgQfbSql.toString(),
                                dgMomptMomLljwlglpljgqfb1.getID(),
                                dgMomptMomLljwlglpljgqfb1.getMOMCREATEEDIT_CREATEDBY(),
                                dgMomptMomLljwlglpljgqfb1.getMOMCREATEEDIT_CREATEDON(),
                                dgMomptMomLljwlglpljgqfb1.getMOMDATASTATE(),
                                dgMomptMomLljwlglpljgqfb1.getMOMLENGTH(),
                                dgMomptMomLljwlglpljgqfb1.getMOMMATERIALQUALITY(),
                                dgMomptMomLljwlglpljgqfb1.getMOMNUMBER(),
                                dgMomptMomLljwlglpljgqfb1.getMOMPIPESECTION(),
                                dgMomptMomLljwlglpljgqfb1.getMOMPLJLBID(),
                                dgMomptMomLljwlglpljgqfb1.getMOMSPECIFICATIONS(),
                                dgMomptMomLljwlglpljgqfb1.getVERSION(),
                                dgMomptMomLljwlglpljgqfb1.getMOMSTOCKDEMAND(),
                                dgMomptMomLljwlglpljgqfb1.getMOMSTOCKLENGTH(),
                                dgMomptMomLljwlglpljgqfb1.getMOMAPPROVESTATUS(),
                                dgMomptMomLljwlglpljgqfb1.getMOMMATERIALID(),
                                dgMomptMomLljwlglpljgqfb1.getMOMRAWMATERIALID(),
                                dgMomptMomLljwlglpljgqfb1.getMOMBLADEMARGIN());
                        if (updateQfCount == 0) {
                            throwException("调整切法时发生了SQL异常!!!", -1);
                        }

                    }

                }else{
                    //非余料

                }
                //------------------------------------------------------------------------------------------------------
                //扣减库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() + ""))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                if (i == 1) {
                    //第一段方向
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (StringUtils.isNull(momorientation)) {
                        throwException("第一段方向不能为空!!!", -1);
                    }
                } else if (i == dgMomPtLxwlglljpfbmxList.size()) {
                    //最后一段方向
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (StringUtils.isNull(momorientation)) {
                        throwException("最后一段方向不能为空!!!", -1);
                    }
                } else {
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (!StringUtils.isNull(momorientation)) {
                        throwException("中间管段方向要设置成空的!!!", -1);
                    }
                }
                i++;
                //保存切法明细数据;
                StringBuilder sqlmx = LayoutApproveSql.insertSaveQfMxbSql();
                int updateMx = JDBCUtils.update(conn, sqlmx.toString(),
                        dgMomPtLxwlglljpfbmx.getID(),
                        dgMomPtLxwlglljpfbmx.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomPtLxwlglljpfbmx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomPtLxwlglljpfbmx.getMOMDATASTATE(),
                        dgMomPtLxwlglljpfbmx.getMOMMATERIAL(),
                        dgMomPtLxwlglljpfbmx.getMOMORIENTATION(),
                        dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER(),
                        dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION(),
                        dgMomPtLxwlglljpfbmx.getPARENTID(),
                        dgMomPtLxwlglljpfbmx.getMOMISSURPLUS(),
                        dgMomPtLxwlglljpfbmx.getMOMCUTTINGLENGTH(),
                        dgMomPtLxwlglljpfbmx.getKCID());
                if (updateMx == 0) {
                    throwException("保存排料拼法明细表SQL异常!!!", -1);
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 修改保存
     */
    public AjaxResult editSavePfData(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //参数校验；
            if (dgMomPtLxwlglljpfb == null) {
                throwException("切法参数不能为空!!!", -1);
            }
            //拼法主表ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getID())) {
                throwException("拼法主表ID不能为空!!!", -1);
            }
            //排料主表ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getPLJLBID())) {
                throwException("排料主表ID不能为空!!!", -1);
            }
            //部件计划ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID())) {
                throwException("部件计划ID不能为空!!!", -1);
            }
            //工号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMJOBNUMBER())) {
                throwException("工号不能为空!!!", -1);
            }
            //部件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNO())) {
                throwException("部件图号不能为空!!!", -1);
            }
            //部件名称
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNAME())) {
                throwException("部件名称不能为空!!!", -1);
            }
            //零件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO())) {
                throwException("零件图号不能为空!!!", -1);
            }
            //材质
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMMATERIAL())) {
                throwException("材质不能为空!!!", -1);
            }
            //规格
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMSPECIFICATION())) {
                throwException("规格不能为空!!!", -1);
            }
            //本次下料数
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMROOTNUMBER())) {
                throwException("本次下料数不能为空!!!", -1);
            }
            //下料长度
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH())) {
                throwException("下料长度不能为空!!!", -1);
            }
            //零件ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTID())) {
                throwException("零件ID不能为空!!!", -1);
            }
            //落料单ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMLLDID())) {
                throwException("落料单ID不能为空!!!", -1);
            }

            //管段集合
            if (dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList() == null || dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList().size() == 0) {
                throwException("管段集合不能为空!!!", -1);
            }
            //查询原来的计划下发数
            StringBuilder findQfZbSql = LayoutApproveSql.findQfZbSql(dgMomPtLxwlglljpfb.getID());
            DgMomPtLxwlglljpfb  pfbInfo = JDBCUtils.getInstance(conn, DgMomPtLxwlglljpfb.class, findQfZbSql.toString());
            if(pfbInfo == null || pfbInfo.getMOMROOTNUMBER() == null){
                throwException("查询拼法主表SQL异常!!!", -1);
            }
            //----------------------------------------------------
            //还原落料单的下发数;
            StringBuilder lldSql = LayoutApproveSql.findLldSql(dgMomPtLxwlglljpfb.getMOMLLDID());
            DgMomPtdgLxLLdbl lld = JDBCUtils.getInstance(conn, DgMomPtdgLxLLdbl.class, lldSql.toString());
            lld.setMOMLAYOUTEDNUMBER(new BigDecimal((lld.getMOMLAYOUTEDNUMBER().intValue() - Integer.parseInt(pfbInfo.getMOMROOTNUMBER() + ""))));
            StringBuilder lldUpdateSql = LayoutApproveSql.updateLldSql();
            int update1 = JDBCUtils.update(conn, lldUpdateSql.toString(), lld.getMOMLAYOUTEDNUMBER(), lld.getID());
            if (update1 == 0) {
                throwException("更新落料单SQL异常!!!", -1);
            }
            //----------------------------------------------------
            //修改保存主表(只允许修改下料数量);
            StringBuilder sql = LayoutApproveSql.editSaveQfZbSql();
            int update = JDBCUtils.update(conn, sql.toString(),dgMomPtLxwlglljpfb.getMOMROOTNUMBER(),dgMomPtLxwlglljpfb.getID());
            if (update == 0) {
                throwException("保存排料主表SQL异常!!!", -1);
            }
            //----------------------------------------------------
            //更新落料零件的已下发数量;
            StringBuilder lldSql2 = LayoutApproveSql.findLldSql(dgMomPtLxwlglljpfb.getMOMLLDID());
            DgMomPtdgLxLLdbl lld2 = JDBCUtils.getInstance(conn, DgMomPtdgLxLLdbl.class, lldSql2.toString());
            lld2.setMOMLAYOUTEDNUMBER(new BigDecimal((lld2.getMOMLAYOUTEDNUMBER().intValue() + Integer.parseInt(dgMomPtLxwlglljpfb.getMOMROOTNUMBER() + ""))));
            StringBuilder lldUpdateSql2 = LayoutApproveSql.updateLldSql();
            int update2 = JDBCUtils.update(conn, lldUpdateSql2.toString(), lld2.getMOMLAYOUTEDNUMBER(), lld2.getID());
            if (update2 == 0) {
                throwException("更新落料单SQL异常!!!", -1);
            }
            //----------------------------------------------------
            //原有管段做库存释放及管段删除;

            //查询原来的拼接明细；
            StringBuilder yPfMxSql = LayoutApproveSql.yPfMxSql(dgMomPtLxwlglljpfb.getID());
            List<DgMomPtLxwlglljpfbmx> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, yPfMxSql.toString());
            if(forList == null || forList.size() == 0){
                throwException("查询拼法明细SQL异常!!!", -1);
            }

            //源拼接明细删除；
            StringBuilder delYMxSql = LayoutApproveSql.delYMxSql(dgMomPtLxwlglljpfb.getID());
            int update3 = JDBCUtils.update(conn, delYMxSql.toString());
            if(update3 == 0){
                throwException("更新拼发明细SQL异常!!!", -1);
            }


            //管子库存恢复；
            for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forList) {
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), dgMomPtLxwlglljpfbmx.getMOMRAWMATERIALID());
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //累加库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(pfbInfo.getMOMROOTNUMBER().intValue() + ""))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
            }


            //校验管段集合参数；
            List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList();
            int i = 1;
            for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                dgMomPtLxwlglljpfbmx.setPARENTID(dgMomPtLxwlglljpfb.getID());
                dgMomPtLxwlglljpfbmx.setID(UUID.randomUUID().toString());
                dgMomPtLxwlglljpfbmx.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgMomPtLxwlglljpfbmx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomPtLxwlglljpfbmx.setMOMDATASTATE("0");
                //余料状态
                String momissurplus = dgMomPtLxwlglljpfbmx.getMOMISSURPLUS();
                if (StringUtils.isNull(momissurplus)) {
                    throwException("余料状态不能为空!!!", -1);
                }
                //顺序号
                String momserialnumber = dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER();
                if (StringUtils.isNull(momserialnumber)) {
                    throwException("本次下料数不能为空!!!", -1);
                }
                //材质
                String mommaterial = dgMomPtLxwlglljpfbmx.getMOMMATERIAL();
                if (StringUtils.isNull(mommaterial)) {
                    throwException("材质不能为空!!!", -1);
                }
                //规格
                String momspecification = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                if (StringUtils.isNull(momspecification)) {
                    throwException("规格不能为空!!!", -1);
                }
                //长度
                BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
                if (StringUtils.isNull(momlength)) {
                    throwException("长度不能为空!!!", -1);
                }
                //管子原材料ID
                String kcid = dgMomPtLxwlglljpfbmx.getKCID();
                if (StringUtils.isNull(kcid)) {
                    throwException("管子材料ID不能为空!!!", -1);
                }
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //扣减库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() + ""))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                if (i == 1) {
                    //第一段方向
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (StringUtils.isNull(momorientation)) {
                        throwException("第一段方向不能为空!!!", -1);
                    }
                } else if (i == dgMomPtLxwlglljpfbmxList.size()) {
                    //最后一段方向
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (StringUtils.isNull(momorientation)) {
                        throwException("最后一段方向不能为空!!!", -1);
                    }
                } else {
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (!StringUtils.isNull(momorientation)) {
                        throwException("中间管段方向要设置成空的!!!", -1);
                    }
                }
                i++;
                //保存切法明细数据;
                StringBuilder sqlmx = LayoutApproveSql.insertSaveQfMxbSql();
                int updateMx = JDBCUtils.update(conn, sqlmx.toString(),
                        dgMomPtLxwlglljpfbmx.getID(),
                        dgMomPtLxwlglljpfbmx.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomPtLxwlglljpfbmx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomPtLxwlglljpfbmx.getMOMDATASTATE(),
                        dgMomPtLxwlglljpfbmx.getMOMMATERIAL(),
                        dgMomPtLxwlglljpfbmx.getMOMORIENTATION(),
                        dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER(),
                        dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION(),
                        dgMomPtLxwlglljpfbmx.getPARENTID(),
                        dgMomPtLxwlglljpfbmx.getMOMISSURPLUS(),
                        dgMomPtLxwlglljpfbmx.getMOMLENGTH(),
                        dgMomPtLxwlglljpfbmx.getKCID());
                if (updateMx == 0) {
                    throwException("保存排料拼法明细表SQL异常!!!", -1);
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }











    public AjaxResult test(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //=======================================
            //业务代码块
            int update = JDBCUtils.update(conn, "");
            if (update == 0) {
                throwException("SQL异常!!!", -1);
            }

            //=======================================
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

//
//    /*
//     * 下发生产订单
//     * 吕霞调用老郭的代码处理
//     */
//    public AjaxResult generateProductionOrder(LayoutApprove layoutApprove) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            String caf_web_session = "";
//            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
//            HttpServletRequest request111 = servletRequestAttributes.getRequest();
//            javax.servlet.http.Cookie[] cookies = request111.getCookies();
//            if (cookies != null && cookies.length > 0) {
//                for (Cookie value : cookies) {
//                    if ("caf_web_session".equals(value.getName())) {
//                        caf_web_session = value.getValue();
//                        System.out.println("====================caf_web_session========="+caf_web_session);
//                    }
//                }
//            }
//            List<Map<String,String>> params = new ArrayList<>();
//            //查询下发的排料信息
//            String id = layoutApprove.getID();
//            if(StringUtils.isNull(id)){
//                throwException("请选择排料记录进行计划下发!!!", -1);
//            }
//            //未审核的不能下发;
//            StringBuilder findXFSql1 = LayoutApproveSql.findPlZbShStatueSql(id);
//            List<LayoutApprove> forList1 = JDBCUtils.getForList(conn, LayoutApprove.class, findXFSql1.toString());
//            if(forList1 != null && forList1.size() > 0){
//                throwException("未审核的排料计划不能下发!!!", -1);
//            }
//            //已下发的不能重复下发;
//            StringBuilder findXFSql = LayoutApproveSql.findPlZbStatueSql(id);
//            List<LayoutApprove> forList = JDBCUtils.getForList(conn, LayoutApprove.class, findXFSql.toString());
//            if(forList != null && forList.size() > 0){
//                throwException("排料计划已下发不能重复下发!!!", -1);
//            }
////            StringBuilder sql = LayoutApproveSql.findPlZB();
////            String[] split = id.split(",");
////            for (String s : split) {
////                List<DgMomPtLxwlglljpfb> dgMomPtLxwlglljpfbList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfb.class, sql.toString(), s);
////                if(dgMomPtLxwlglljpfbList != null && dgMomPtLxwlglljpfbList.size() > 0){
////                    for (DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb : dgMomPtLxwlglljpfbList) {
////                        Map<String,String> pfMap = new HashMap<>();
////                        pfMap.put("mompartid",dgMomPtLxwlglljpfb.getMOMPARTORDERPLANID());
////                        pfMap.put("momcomponentid",dgMomPtLxwlglljpfb.getMOMCOMPONENTID());
////                        pfMap.put("momcomponentdrawingno",dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO());
////                        pfMap.put("momlength",dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH().toString());
////                        pfMap.put("momxlnumber",dgMomPtLxwlglljpfb.getMOMROOTNUMBER().toString());
////                        pfMap.put("mompfid",dgMomPtLxwlglljpfb.getID());
////                        //查询拼法形式
////                        StringBuilder pfmxSql = LayoutApproveSql.findPlPfmx();
////                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfmxSql.toString(), dgMomPtLxwlglljpfb.getID());
////                        if(dgMomPtLxwlglljpfbmxList == null || dgMomPtLxwlglljpfbmxList.size() ==0){
////                            throwException("查询拼法明细SQL异常!!!", -1);
////                        }
////                        StringBuilder mompfstyle = new StringBuilder("");
////                        for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
////                            BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
////                            String mommaterial = dgMomPtLxwlglljpfbmx.getMOMMATERIAL();
////                            String momspecification = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
////                            String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
////                            mompfstyle.append(momlength.toString()+",");
////                            mompfstyle.append(mommaterial+",");
////                            mompfstyle.append(momspecification+",");
////                            mompfstyle.append(momorientation+",");
////                            mompfstyle.append("|");
////                        }
////                        pfMap.put("mompfstyle",mompfstyle.toString());
////                        params.add(pfMap);
////                    }
////                }else{
////                    throwException("查询拼法主表SQL异常!!!", -1);
////                }
////            }
////            System.out.println("=====================请求参数："+JSONUtils.list2Json(params));
//
//            //更新下发状态;
//            StringBuilder updateSql =  LayoutApproveSql.updatePlZSql(id);
//            int updatePlcount = JDBCUtils.update(conn, updateSql.toString());
//            if(updatePlcount == 0){
//                throwException("更新排料主表SQL异常!!!", -1);
//            }
//            Map<String,Object> stringMap = new HashMap();
//            stringMap.put("mompljlbid",id);
//            System.out.println("==========================排料下发============================="+JSONUtils.map2Json(stringMap));
//
////            OkHttpClient client = new OkHttpClient().newBuilder()
////                    .build();
////            MediaType mediaType = MediaType.parse("application/json");
////            RequestBody body = RequestBody.create(mediaType, JSONUtils.map2Json(stringMap));
////            Request request = new Request.Builder()
////                    .url("http://10.81.132.31:5200/api/dgmompt/dgmomgl/v1.0/Material/generatOrderByPjljbid")
////                    .method("POST", body)
////                    .addHeader("Content-Type", "application/json")
////                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
//////                    .addHeader("Cookie", "caf_web_session=Zjg5YmVkZGMtMzc2MS00MjM2LTlmNzktZTkyNGI4YTU1ZWFj")
////                    .build();
////            Response response = client.newCall(request).execute();
////            if(response.code()==500 || response.code()==403){
////                String returnDate = response.body().string() + "";
////                System.out.println(returnDate);
////                //请求失败；
////                Map map = JSONUtils.readJson2Object(returnDate, Map.class);
////                throwException("接口问题:排料下发失败！,详细原因："+map.get("info"), -1);
////            }else{
////                String returnDate = response.body().string() + "";
////                System.out.println(returnDate);
////                Map map = JSONUtils.readJson2Object(returnDate, Map.class);
////                if(!map.get("status").toString().equals("200")){
////                    throwException("接口问题:排料下发失败！,详细原因："+map.get("info"), -1);
////                }
////            }
//
//
//            conn.commit();
//            return AjaxResult.success();
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//    }

    public AjaxResult pageSearchPFDetail(PfPageReq pageReq) {
        Map<String, Object> map = new HashMap<>();
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //=======================================
            //业务代码块
            List<Map<String, Object>> mapList = new ArrayList<>();
            BigDecimal value = JDBCUtils.getValue(conn, LayoutApproveSql.listAll(pageReq).toString());
            List<PfDetailResp> detailResps = JDBCUtils.getForList(conn, PfDetailResp.class, StringUtils.getPageSqlByOracle(LayoutApproveSql.pageSearchByParam(pageReq).toString(), pageReq.getPageSize(), pageReq.getPageNum()).toString());
            if(detailResps != null && detailResps.size() > 0){
                for (PfDetailResp resp : detailResps) {
                    Map<String, Object> objectMap = Object2MapUtil.bean2Map(resp);
                    List<DetailChild> forList = JDBCUtils.getForList(conn, DetailChild.class, LayoutApproveSql.pageSearchMxByParam(resp.getId()).toString());
                    for (int i = 1; i < forList.size() + 1; i++) {
                        objectMap.put("d"+i,forList.get(i-1).getTitle());
                        objectMap.put("local"+i,forList.get(i-1).getLocal());
                        objectMap.put("CzAndGg",forList.get(i-1).getCzAndGg());
                    }
                    mapList.add(objectMap);
                }
            }
            conn.commit();
            if(value==null){
                value = new BigDecimal(0);
            }
            return AjaxResult.success("查询成功！",mapList,value.intValue());
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    public AjaxResult getHeadFiled(PfPageReq pageReq) {
        List<PFFiled> fileds = new ArrayList<>();
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //=======================================
            //业务代码块
            int value = 0;
            Object value1 = JDBCUtils.getValue(conn, LayoutApproveSql.searchMaxLength(pageReq.getId()).toString());
            if(value1 != null) {
                value = Integer.parseInt(value1.toString());
            }
            fileds.add(new PFFiled("工号", "MomJobNumber"));
            fileds.add(new PFFiled("部件图号", "MomPartDrawingNo"));
            fileds.add(new PFFiled("零件图号", "MomComponentDrawingNo"));
            fileds.add(new PFFiled("长度", "MomBlankingLength"));
            fileds.add(new PFFiled("数量", "MomRootNumber"));
            for (int i = 1; i < value + 1; i++) {
                fileds.add(new PFFiled("第" + i + "段", "d" + i));
                fileds.add(new PFFiled("方向", "local"+i));
                fileds.add(new PFFiled("材质/规格", "CzAndGg"));
            }
//            fileds.add(new PFFiled("审批状态", "MomApproveStatus"));
            fileds.add(new PFFiled("排料员", "createdby"));
            //=======================================
            conn.commit();
            return AjaxResult.success(fileds);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 拼法修改操作；
     * 查询拼法主表和明细表；
     */
    public AjaxResult findPfZbAndMxb(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据拼法ID，查询拼法主表和明细表;
            //查询主表
            StringBuilder sql_zb = LayoutApproveSql.findPfZbInfo(dgMomPtLxwlglljpfb.getID());
            DgMomPtLxwlglljpfb instance = JDBCUtils.getInstance(conn, DgMomPtLxwlglljpfb.class, sql_zb.toString());
//            //查询需求数量;
//            StringBuilder findPartPlanSql = LayoutApproveSql.findComponentXlInfoSql(instance.getMOMPARTORDERPLANID(), instance.getMOMPLJLBID(), instance.getMOMCOMPONENTDRAWINGNO(),instance.getMOMCOMPONENTID());
//            List<DgMomPtdgLxLLdbl> partPlanList = JDBCUtils.getForList(conn, DgMomPtdgLxLLdbl.class, findPartPlanSql.toString());
//            instance.setMOMDESIGNNUMBER(partPlanList.get(0).getMOMDESIGNNUMBER());
//            instance.setMOMLAYOUTEDNUMBER(partPlanList.get(0).getMOMLAYOUTEDNUMBER());
            //查询明细
            StringBuilder sql_mx = LayoutApproveSql.findPfMxInfo(dgMomPtLxwlglljpfb.getID());
            List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql_mx.toString());
            instance.setDgMomPtLxwlglljpfbmxList(dgMomPtLxwlglljpfbmxList);
            conn.commit();
            return AjaxResult.success(instance);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findPfRawMaterialCzGg(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询原材料信息
            StringBuilder findRawMaterialDataSql = LayoutApproveSql.findPfRawMaterialDataCzGgSql(layoutApprove);
            List<DgMomptMomglLxRawMaterial> dgMomptMomglLxRawMaterialList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, findRawMaterialDataSql.toString());
            conn.commit();
            return AjaxResult.success(dgMomptMomglLxRawMaterialList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }



    }

    /**
     * 排料审批通过
     */
    public AjaxResult layoutApprovePass(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String id = layoutApprove.getID();
            if(StringUtils.isNull(id)){
                throwException("排料主表ID不能为空!", -1);
            }
            //排料审批通过
            StringBuilder sql = LayoutApproveSql.updatePlStatueSql(id);
            int update = JDBCUtils.update(conn, sql.toString());
            if(update == 0){
                throwException("更新排料审批状态异常!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 拼法批量删除;
     * @param dgMomPtLxwlglljpfb
     * @return
     */
    public AjaxResult pfDelete(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            String id = dgMomPtLxwlglljpfb.getID();
            if(StringUtils.isNull(id)){
                throwException("拼法主表ID不能为空!", -1);
            }
            //执行拼法删除;
            String[] split = id.split(",");
            for (String s : split) {
                //根据拼法ID，查询拼法信息；
                StringBuilder sql_zb = LayoutApproveSql.findPfZbInfo(s);
                DgMomPtLxwlglljpfb instance = JDBCUtils.getInstance(conn, DgMomPtLxwlglljpfb.class, sql_zb.toString());
                //还原落料单的下发数;
                StringBuilder lldSql = LayoutApproveSql.findLldSql(instance.getMOMBY1());
                DgMomPtdgLxLLdbl lld = JDBCUtils.getInstance(conn, DgMomPtdgLxLLdbl.class, lldSql.toString());
                lld.setMOMLAYOUTEDNUMBER(new BigDecimal((lld.getMOMLAYOUTEDNUMBER().intValue() - Integer.parseInt(instance.getMOMROOTNUMBER() + ""))));
                StringBuilder lldUpdateSql = LayoutApproveSql.updateLldSql();
                int update1 = JDBCUtils.update(conn, lldUpdateSql.toString(), lld.getMOMLAYOUTEDNUMBER(), lld.getID());
                if (update1 == 0) {
                    throwException("更新落料单SQL异常!!!", -1);
                }
                //拼法删除；
                StringBuilder sql_pf = LayoutApproveSql.pfDete(s);
                int update2 = JDBCUtils.update(conn, sql_pf.toString());
                if (update2 == 0) {
                    throwException("拼法删除SQL异常!!!", -1);
                }
                //===========================================================================================================================
                //拼法明细涉及到管子，库存释放;
                //查询原来的拼接明细；
                StringBuilder yPfMxSql = LayoutApproveSql.yPfMxSql(instance.getID());
                List<DgMomPtLxwlglljpfbmx> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, yPfMxSql.toString());
                if(forList == null || forList.size() == 0){
                    throwException("查询拼法明细SQL异常!!!", -1);
                }
                //源拼接明细删除；
                StringBuilder delYMxSql = LayoutApproveSql.delYMxSql(instance.getID());
                int update3 = JDBCUtils.update(conn, delYMxSql.toString());
                if(update3 == 0){
                    throwException("更新拼发明细SQL异常!!!", -1);
                }
                //管子库存恢复；
                for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forList) {
                    //查询库存信息;
                    StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                    DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), dgMomPtLxwlglljpfbmx.getMOMRAWMATERIALID());
                    if (dgMomptMomglLxRawMaterial == null) {
                        throwException("选中的原材料库存异常!!!", -1);
                    }
                    //累加库存;
                    dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(instance.getMOMROOTNUMBER().intValue() + ""))));
                    dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                    StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                    int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                    if (updateKcCount == 0) {
                        throwException("更新库存时发生了SQL异常!!!", -1);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 根据部件id,查询部件计划信息
     *
     */
    public AjaxResult findPartPlanList(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(dgMomPtLxwlglljpfb != null){
                if(StringUtils.isEmpty(dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID())){
                    throwException("部件计划ID为空!!!", -1);
                }
            }else{
                throwException("请求参数为空!!!", -1);
            }
            StringBuilder sql =  LayoutApproveSql.findfindPartPlanListSql(dgMomPtLxwlglljpfb);
            List<DgMomPtLxwlglljpfb> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfb.class, sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！！！",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }




    /**
     * "mompartid":"部件ID",
     * "momcomponentid":"零件清单ID",
     * "momcomponentdrawingno":"零件图号",
     * "momlength":"长度",
     * "momxlnumber":"生产数量",
     * "mompfstyle":"拼法形式",
     * "mompfid":"拼法ID"
     *
     * @param json
     */
    public void generateComponentOrder(String json) throws Exception {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp componentOrderLcp = LcpFactoryManagerUtils.createLcp(componentOrderNameSpace);
        IStandardLcp componentBatchOrderLcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderNameSpace);
        List<Map<String, String>> params = (List<Map<String, String>>) JSONArray.parse(json);
        List<String> allPartOrderPlanIds = new ArrayList<>(params.stream().map(m -> m.get("mompartid")).collect(Collectors.toSet()));
        if (allPartOrderPlanIds.isEmpty()) {
            throw new RuntimeException("参数异常!");
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //1、分别查询 自动焊、弯管、备料的落料单
            for (Map<String, String> param : params) {
                String mompartid = param.get("mompartid");
                String momcomponentid = param.get("momcomponentid");
                List<String> mompartidsDbParam = Arrays.asList(mompartid);
                List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryLldBql, lldMetaConfigId, getBqlExecuter().makeInParam("partPlanOrderIds", mompartidsDbParam));
                if (!CollectionUtils.isEmpty(resultRows)) {
                    IDbParameter partPlanOrderIdsDbp = getBqlExecuter().makeInParam("partPlanOrderIds", mompartidsDbParam);
                    List<ZdhData> zdhDataList = getBqlExecuter().executeSelectStatement(zdhBql, lldMetaConfigId, new BaseConvertToList<ZdhData>() {
                    }, partPlanOrderIdsDbp);
                    List<WgData> wgDataListTemp = getBqlExecuter().executeSelectStatement(wgBql, lldMetaConfigId, new BaseConvertToList<WgData>() {
                    }, partPlanOrderIdsDbp);
                    List<WgData> kzjDataListTemp = getBqlExecuter().executeSelectStatement(kzjBql, lldMetaConfigId, new BaseConvertToList<WgData>() {
                    }, partPlanOrderIdsDbp);
                    // set 孔组件 弯管
                    List<WgData> wgDataList = setWgDataType(wgDataListTemp,kzjDataListTemp);
                    List<BlData> blDataList = getBqlExecuter().executeSelectStatement(blBql, lldMetaConfigId, new BaseConvertToList<BlData>() {
                    }, partPlanOrderIdsDbp);
                    //2、按工号 部件图号 零件图号 分组
                    if (!CollectionUtils.isEmpty(zdhDataList)) {
                        Map<String, List<ZdhData>> zdhGroup = zdhDataList.stream().collect(Collectors.groupingBy(zdh -> zdh.getPartOrderPlanId() + "," + zdh.getJobNumber() + "," + zdh.getPartsDrawingNumber() + "," + zdh.getComponentDrawingNumber()));
                        for (String key : zdhGroup.keySet()) {
                            //3、查询部件订单
                            Component component = getComponentByKey(key, momcomponentid);
                            //4、生成零件订单,并维护零件订单父子级关系
                            //4.1 小屏： 以,分隔 -> 收尾小屏 ，扁钢间隔; 如5,5：生成两个零件订单;生成两个小屏拼法;生成小屏拼法详情(5小屏,4扁钢)
                            //4.2 次大屏：以+分隔 -> + 代表一根扁钢; 如 5+5 : 生成一个零件订单;生成一个次大屏拼法;生成次大屏拼法(1次大屏,1扁钢)
                            generateByZdhData(momcomponentid, component.getSourceId()
                                    , component.getComponentDrawingName(), zdhGroup.get(key)
                                    , componentOrderLcp, componentBatchOrderLcp);
                        }

                    }
                    if (!CollectionUtils.isEmpty(wgDataList)) {
                        Map<String, List<WgData>> wgGroup = wgDataList.stream().collect(Collectors.groupingBy(wg -> wg.getPartOrderPlanId() + "," + wg.getJobNumber() + "," + wg.getPartsDrawingNumber() + "," + wg.getTubePanelDrawingNo()));
                        for (String key : wgGroup.keySet()) {
                            Component component = getComponentByKey(key, momcomponentid);
                            //4.3 弯管：孔组件 挖孔的每条数据生成零件订单
                            generateByWgData(momcomponentid, component.getSourceId(), component.getComponentDrawingName(), wgGroup.get(key), componentOrderLcp, componentBatchOrderLcp);
                        }
                    }
                    if (!CollectionUtils.isEmpty(blDataList)) {
                        Map<String, List<BlData>> blGroup = blDataList.stream().collect(Collectors.groupingBy(bl -> bl.getPartOrderPlanId() + "," + bl.getJobNumber() + "," + bl.getPartsDrawingNumber() + "," + bl.getComponentDrawingNumber()));
                        for (String key : blGroup.keySet()) {
                            Component component = getComponentByKey(key, momcomponentid);
                            //4.4 备料: 每条数据生成零件订单
                            generateByBlData(momcomponentid, component.getSourceId(), component.getComponentDrawingName(), blGroup.get(key), componentOrderLcp, componentBatchOrderLcp);
                        }
                    }
                    getBqlExecuter().executeBqlStatement(updateHasGenerateComponentOrderStatusBql, lldMetaConfigId, partPlanOrderIdsDbp);
                }
            }
            //5、拼法生成零件订单 分批订单
            generateByPfData(params, componentOrderLcp, componentBatchOrderLcp);
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            //logger.error("generateComponentOrder执行异常: " + e.getMessage());
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private List<WgData> setWgDataType(List<WgData> wgDataList, List<WgData> kzjDataList) {
        List<WgData> wgDatas = new ArrayList<>();
        if (!CollectionUtils.isEmpty(wgDataList)) {
            wgDataList.forEach(wgData -> wgData.setWgType("1"));
            wgDatas.addAll(wgDataList);
        }
        if (!CollectionUtils.isEmpty(kzjDataList)) {
            kzjDataList.forEach(wgData -> wgData.setWgType("0"));
            wgDatas.addAll(kzjDataList);
        }
        return wgDatas;
    }

    public void generateByPfData(List<Map<String, String>> params, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        Map<String, List<String>> pl2ComponentOrders = new HashMap<>();
        //排料零件订单、零件分批订单
        for (Map<String, String> param : params) {
            String momlength = param.get("momlength");
            String momxlnumber = param.get("momxlnumber");
            String mompfstyle = param.get("mompfstyle");
            String mompfid = param.get("mompfid");
            String mompartid = param.get("mompartid");
            String momcomponentid = param.get("momcomponentid");
            String momcomponentdrawingno = param.get("momcomponentdrawingno");
            Component componentByParam = getComponentByParam(mompartid, momcomponentdrawingno, momcomponentid);
            String sourceId = componentByParam.getSourceId();
            String bigScreenComponentOrderId = getBigScreenSourceId(mompartid,mompfid,momcomponentdrawingno,componentOrderLcp);
            sourceId = StringUtils.isEmpty(bigScreenComponentOrderId) ? sourceId : bigScreenComponentOrderId;
            //零件订单
            IEntityData toDb = componentOrderLcp.retrieveDefault();
            String plComponentOrderId = toDb.getID();
            Integer pfLen = getPfLen(mompfid);
            doGeneratePfComponentOrder(momcomponentid, sourceId, componentByParam.getComponentDrawingName()
                    , Integer.parseInt(momxlnumber), Integer.parseInt(momlength)
                    , Integer.parseInt(momxlnumber), plComponentOrderId, "管子", "6",
                    mompfstyle, mompfid, componentOrderLcp,String.valueOf(pfLen));
            setComponentOrderIdToPf(plComponentOrderId,mompfid);
            //零件分批订单 ,合批规格：
            setPl2ComponentOrders(pl2ComponentOrders, mompfid, sourceId + "," + mompartid + "," + plComponentOrderId);
        }
        pfComponentBatchOrder(pl2ComponentOrders, componentBatchOrderLcp);
    }

    public void setComponentOrderIdToPf(String plComponentOrderId,String mompfid) {
        IStandardLcp pfLcp = LcpFactoryManagerUtils.createLcp(pfNameSpace);
        RespectiveRetrieveResult retrieve = pfLcp.retrieve(mompfid);
        IEntityData data = retrieve.getData();
        data.setValue("MomProductionOrderId",plComponentOrderId);
        pfLcp.save();
    }

    public String getBigScreenSourceId(String mompartid, String mompfid, String momcomponentdrawingno,IStandardLcp componentOrderLcp) {
        EntityFilter entityFilter = new EntityFilter();
        Integer len = getPfLen(mompfid);
        if (len == null) {
            return "";
        }
        entityFilter.addFilterConditions(getBigScreenComponentOrderFilter(mompartid,momcomponentdrawingno,len));
        List<IEntityData> query = componentOrderLcp.query(entityFilter);
        return CollectionUtils.isEmpty(query) ? "" : query.get(0).getID();
    }

    @NotNull
    private Integer getPfLen(String mompfid) {
        IStandardLcp pfLcp = LcpFactoryManagerUtils.createLcp(pfNameSpace);
        RespectiveRetrieveResult retrieve = pfLcp.retrieve(mompfid);
        if (retrieve != null) {
            IEntityData data = retrieve.getData();
            Object momBlankingLength = data.getValue("MomBlankingLength");
            if (momBlankingLength != null) {
                Integer len = ((BigDecimal)momBlankingLength).intValue();
                return len;
            }
        }
        return null;
    }

    public void pfComponentBatchOrder(Map<String, List<String>> pl2ComponentOrders, IStandardLcp componentBatchOrderLcp) {
        for (String key : pl2ComponentOrders.keySet()) {
            List<String> values = pl2ComponentOrders.get(key);
            String[] sourceIdAndPartPlanOrderId = values.get(0).split(",");
            List<String> cboIds = new ArrayList<>();
            for (String value : values) {
                String[] split = value.split(",");
                cboIds.add(split[2]);
            }
            //零件分批订单
            IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
            doGenerateComponentBatchOrder(sourceIdAndPartPlanOrderId[0], sourceIdAndPartPlanOrderId[1], componentBatchOrderTargetId, cboIds, cboIds.size(), componentBatchOrderLcp);
        }
    }

    public void setPl2ComponentOrders(Map<String, List<String>> pl2ComponentOrders, String mompfid, String value) {
        List<DynamicResultRow> pfRows = getBqlExecuter().executeSelectStatement(pfmxBql, pfMetaConfigId, getBqlExecuter().makeInParam("pfId", mompfid));
        for (DynamicResultRow pfRow : pfRows) {
            String keyStr = getKey(pfRow);
            if (pl2ComponentOrders.containsKey(keyStr)) {
                List<String> cboIds = pl2ComponentOrders.get(keyStr);
                cboIds.add(value);
            } else {
                List<String> cboIds = new ArrayList<>();
                cboIds.add(value);
                pl2ComponentOrders.put(keyStr, cboIds);
            }
        }
    }

    private String getKey(DynamicResultRow pfRow) {
        StringBuilder key = new StringBuilder();
        String MomMaterial = (String) pfRow.get("MomMaterial");
        String MomSpecification = (String) pfRow.get("MomSpecification");
        BigDecimal MomLengthBd = (BigDecimal) pfRow.get("MomLength");
        String MomLength = MomLengthBd == null ? "" : MomLengthBd.toString();
        String MomLeftPolish = (String) pfRow.get("MomLeftPolish");
        String MomLeftChamfer = (String) pfRow.get("MomLeftChamfer");
        String MomLeftinsideBoring = (String) pfRow.get("MomLeftinsideBoring");
        String MomLeftWeld = (String) pfRow.get("MomLeftWeld");
        String MomRightPolish = (String) pfRow.get("MomRightPolish");
        String MomRightChamfer = (String) pfRow.get("MomRightChamfer");
        String MOMRightinsideBoring = (String) pfRow.get("MOMRIGHTINSIDEBORING");
        String MomRightWeld = (String) pfRow.get("MomRightWeld");
        key.append(StringUtils.isEmpty(MomMaterial) ? "" : MomMaterial + ",");
        key.append(StringUtils.isEmpty(MomSpecification) ? "" : MomSpecification + ",");
        key.append(StringUtils.isEmpty(MomLength) ? "" : MomLength + ",");
        key.append(StringUtils.isEmpty(MomLeftPolish) ? "" : MomLeftPolish + ",");
        key.append(StringUtils.isEmpty(MomLeftChamfer) ? "" : MomLeftChamfer + ",");
        key.append(StringUtils.isEmpty(MomLeftinsideBoring) ? "" : MomLeftinsideBoring + ",");
        key.append(StringUtils.isEmpty(MomLeftWeld) ? "" : MomLeftWeld + ",");
        key.append(StringUtils.isEmpty(MomRightPolish) ? "" : MomRightPolish + ",");
        key.append(StringUtils.isEmpty(MomRightChamfer) ? "" : MomRightChamfer + ",");
        key.append(StringUtils.isEmpty(MOMRightinsideBoring) ? "" : MOMRightinsideBoring + ",");
        key.append(StringUtils.isEmpty(MomRightWeld) ? "" : MomRightWeld + ",");
        String keyStr = key.toString();
        return keyStr;
    }

    public void generateByBlData(String momcomponentid, String sourceId, String componentDrawingName, List<BlData> blData, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        for (BlData blDatum : blData) {
            //零件订单
            IEntityData toDb = componentOrderLcp.retrieveDefault();
            String blComponentOrderId = toDb.getID();
            doGenerateComponentOrder(momcomponentid, sourceId, componentDrawingName,
                    blDatum.getRequiredNum(), blDatum.getRequiredLength(), 1,
                    blComponentOrderId, "管子", "5", "", "", componentOrderLcp);
            //零件分批订单
            IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
            doGenerateComponentBatchOrder(sourceId, blDatum.getPartOrderPlanId(), componentBatchOrderTargetId, blComponentOrderId, componentBatchOrderLcp);
        }
    }

    public void generateByWgData(String momcomponentid, String sourceId, String componentDrawingName, List<WgData> wgData, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        ////4.3.1 合批规格： 工号	部件图号	弯管图号   左侧直管段长度	右侧直管段长度	 弯曲半径  弯头数量  管子长度
        Map<String, List<WgData>> groupWgData = wgData.stream().collect(Collectors.groupingBy(wg -> wg.getJobNumber() + "," + wg.getPartsDrawingNumber() + "," + wg.getBendDrawingNo()
                + "," + (StringUtils.isEmpty(wg.getLeftStraightLength()) ? "" : wg.getLeftStraightLength()) + "," + (StringUtils.isEmpty(wg.getRightStraightLength()) ? "" : wg.getRightStraightLength())
                + "," + (StringUtils.isEmpty(wg.getBendingRadius()) ? 0 : wg.getBendingRadius()) + "," + (wg.getElbowHeadNumber() == null ? 0 : wg.getElbowHeadNumber()) + "," + (wg.getRequiredLength() == null ? 0 : wg.getRequiredLength())));

        for (String key : groupWgData.keySet()) {
            List<WgData> wgDataList = groupWgData.get(key);
            String partOrderPlanId = wgDataList.get(0).getPartOrderPlanId();
            List<WgData> kzjData = wgDataList.stream().filter(wg -> "0".equals(wg.getWgType())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(kzjData)) {
                List<String> componentOrderIds = new ArrayList<>();
                for (WgData kzj : kzjData) {
                    //零件订单 孔组件
                    IEntityData toDb = componentOrderLcp.retrieveDefault();
                    String wgComponentOrderId = toDb.getID();
                    componentOrderIds.add(wgComponentOrderId);
                    doGenerateComponentOrder(momcomponentid, sourceId, componentDrawingName
                            , 0, kzj.getRequiredLength(), kzj.getRequiredNum(), wgComponentOrderId
                            , "孔组件"
                            , "3", "", ""
                            , componentOrderLcp, kzj.getHoleAssemblyNo());
                }
                if (!componentOrderIds.isEmpty()) {
                    //零件分批订单 孔组件
                    IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
                    String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
                    doGenerateComponentBatchOrder(sourceId, partOrderPlanId, componentBatchOrderTargetId, componentOrderIds, wgDataList.size(), componentBatchOrderLcp);
                }
            }

            List<WgData> wgDatas = wgDataList.stream().filter(wg -> "1".equals(wg.getWgType())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(wgDatas)) {
                List<String> componentOrderIds = new ArrayList<>();
                for (WgData wg : wgDatas) {
                    //零件订单
                    IEntityData toDb = componentOrderLcp.retrieveDefault();
                    String wgComponentOrderId = toDb.getID();
                    componentOrderIds.add(wgComponentOrderId);
                    doGenerateComponentOrder(momcomponentid, sourceId, componentDrawingName
                            , 0, wg.getRequiredLength(), wg.getRequiredNum(), wgComponentOrderId
                            , "弯管"
                            , "7", "", ""
                            , componentOrderLcp
                            , wg.getId(), wg.getBendDrawingNo());
                }
                if (!componentOrderIds.isEmpty()) {
                    //零件分批订单
                    IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
                    String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
                    doGenerateComponentBatchOrder(sourceId, partOrderPlanId
                            , componentBatchOrderTargetId, componentOrderIds
                            , wgDataList.size(), componentBatchOrderLcp, wgDataList.get(0).getId(), wgDataList.get(0).getBendDrawingNo());
                }
            }
        }
    }

    public Component getComponentByKey(String key, String momcomponentid) {
        String[] keys = key.split(",");
        //3、查询部件订单
        IEntityData iEntityData = queryPartPlanOrder(keys[0], keys[1], keys[2], momcomponentid);
        String sourceId = iEntityData.getID();
        String componentDrawingName = (String) iEntityData.getValue("componentDrawingName");
        return new Component(sourceId, componentDrawingName);
    }

    public Component getComponentByParam(String partPlanOrderId, String componentDrawingCode, String componentGid) {
        //3、查询部件订单
        IEntityData iEntityData = queryPartPlanOrder(partPlanOrderId, componentDrawingCode, componentGid);
        String sourceId = iEntityData.getID();
        String componentDrawingName = (String) iEntityData.getValue("componentDrawingName");
        return new Component(sourceId, componentDrawingName);
    }

    public void generateByZdhData(String momcomponentid, String sourceId, String componentDrawingName, List<ZdhData> zdhData, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        IStandardLcp bigScreenWeldLcp = LcpFactoryManagerUtils.createLcp(bigScreenWeldNameSpace);
        String partOrderPlanId = zdhData.get(0).getPartOrderPlanId();
        //相同 工号 部件图号 零件图号
        Map<String, SmallWeldGroupData> requiredLengthAndSmallScreen2SmallWeldGroup = new HashMap<>();
        for (ZdhData zdhDatum : zdhData) {
            Integer requiredNum = zdhDatum.getRequiredNum();
            Integer requiredLength = zdhDatum.getRequiredLength();
            Integer flatSteelLength = zdhDatum.getFlatSteelLength();
            //次大屏
            String splicingScreenForm = zdhDatum.getSplicingScreenForm();
            if (StringUtils.isNotEmpty(splicingScreenForm)) {
                String[] splicingScreenFormArr = splicingScreenForm.split(PLUS_SYMBOL);
                int countByChar = getCountByChar(splicingScreenForm, PLUS_SYMBOL);
                //4.1 次大屏零件订单：以+分隔 -> + 代表一根扁钢; 如 5+5 : 生成一个零件订单;生成一个次大屏拼法;生成次大屏拼法(1次大屏,1扁钢)
                //零件订单
                IEntityData toDb = componentOrderLcp.retrieveDefault();
                String bigScreenWeldComponentOrderId = toDb.getID();
                doGenerateZdhComponentOrder(momcomponentid, sourceId, componentDrawingName, requiredNum,
                        requiredLength, 1, bigScreenWeldComponentOrderId,
                        "次大屏", "1", "", "", componentOrderLcp,splicingScreenForm);

                //零件分批订单
                IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
                String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
                doGenerateComponentBatchOrder(sourceId, partOrderPlanId, componentBatchOrderTargetId, bigScreenWeldComponentOrderId, componentBatchOrderLcp);

                //次大屏拼法主表
                IEntityData iEntityData = bigScreenWeldLcp.retrieveDefault();
                String bigScreenWeldId = iEntityData.getID();
                doGenerateBigScreenWeld(bigScreenWeldComponentOrderId, componentBatchOrderTargetId, iEntityData, bigScreenWeldId, bigScreenWeldLcp);
                //次大屏拼法详情
                doGenerateBsWeldDetail(zdhDatum, requiredLength, flatSteelLength, splicingScreenFormArr, countByChar, bigScreenWeldId);

                //4.2 小屏零件订单： 以,分隔 -> 收尾小屏 ，扁钢间隔; 如5,5：生成两个零件订单;生成两个小屏拼法;生成小屏拼法详情(5小屏,4扁钢)
                String smallScreenForm = zdhDatum.getSmallScreenForm();
                if (StringUtils.isNotEmpty(smallScreenForm)) {
                    String[] smallScreenArr = smallScreenForm.split(COMMA_SYMBOL);
                    for (int i = 0; i < smallScreenArr.length; i++) {
                        smallScreenComponentOrder(momcomponentid, componentDrawingName
                                , requiredLengthAndSmallScreen2SmallWeldGroup, requiredLength
                                , flatSteelLength, bigScreenWeldComponentOrderId, smallScreenArr[i], componentOrderLcp);
                    }
                }
            }
        }
        smallScreenComponentBatchOrder(sourceId, zdhData, partOrderPlanId, requiredLengthAndSmallScreen2SmallWeldGroup, componentBatchOrderLcp);
    }

    public void smallScreenComponentOrder(String momcomponentid, String componentDrawingName, Map<String, SmallWeldGroupData> requiredLengthAndSmallScreen2SmallWeldGroup, Integer requiredLength, Integer flatSteelLength, String bigScreenWeldComponentOrderId, String smallScreenArr, IStandardLcp componentOrderLcp) {
        String smallScreen = smallScreenArr;
        //logger.error("小屏形式:" + smallScreen);
        int smallScreenInt = Integer.parseInt(smallScreen);
        if (smallScreenInt <= 0) {
            throw new RuntimeException(String.format("小屏拼接形式异常.%s", smallScreen));
        }
        //零件订单
        IEntityData smallScreenToDb = componentOrderLcp.retrieveDefault();
        String smallScreenTargetId = smallScreenToDb.getID();
        doGenerateComponentOrder(momcomponentid, bigScreenWeldComponentOrderId, componentDrawingName
                , smallScreenInt, requiredLength, 1, smallScreenTargetId
                , "小屏", "2", "", "", componentOrderLcp);

        //4.1.1 合批规格: 工号 部件号 零件图号  小屏形式(按逗号拆分之后合批)  长度
        String rs = requiredLength + COMMA_SYMBOL + smallScreen;
        if (requiredLengthAndSmallScreen2SmallWeldGroup.containsKey(rs)) {
            SmallWeldGroupData smallWeldGroupData = requiredLengthAndSmallScreen2SmallWeldGroup.get(rs);
            smallWeldGroupData.getCboIds().add(smallScreenTargetId);
            smallWeldGroupData.getFlatSteelLengths().add(flatSteelLength);
        } else {
            List<String> cboIds = new ArrayList<>();
            cboIds.add(smallScreenTargetId);
            List<Integer> flatSteelLengths = new ArrayList<>();
            flatSteelLengths.add(flatSteelLength);
            SmallWeldGroupData smallWeldGroupData = new SmallWeldGroupData(cboIds, flatSteelLengths);
            requiredLengthAndSmallScreen2SmallWeldGroup.put(rs, smallWeldGroupData);
        }
    }

    public void smallScreenComponentBatchOrder(String sourceId, List<ZdhData> zdhData, String partOrderPlanId
            , Map<String, SmallWeldGroupData> requiredLengthAndSmallScreen2SmallWeldGroup, IStandardLcp componentBatchOrderLcp) {
        IStandardLcp smallScreenWeldLcp = LcpFactoryManagerUtils.createLcp(smallScreenWeldNameSpace);
        // 零件分批订单：合批
        for (String key : requiredLengthAndSmallScreen2SmallWeldGroup.keySet()) {
            SmallWeldGroupData smallWeldGroupData = requiredLengthAndSmallScreen2SmallWeldGroup.get(key);
            List<String> cboIds = smallWeldGroupData.getCboIds();
            List<Integer> flatSteelLengths = smallWeldGroupData.getFlatSteelLengths();
            //零件分批订单
            IEntityData smallScreenComponentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String smallScreenComponentBatchOrderTargetId = smallScreenComponentBatchOrderToDb.getID();
            doGenerateComponentBatchOrder(sourceId, partOrderPlanId, smallScreenComponentBatchOrderTargetId, cboIds, cboIds.size(), componentBatchOrderLcp);
            String[] requiredLengthAndSmallScreen = key.split(COMMA_SYMBOL);
            for (int i = 0; i < cboIds.size(); i++) {
                //小屏拼法主表
                IEntityData smallScreenWeldEntityData = smallScreenWeldLcp.retrieveDefault();
                String smallScreenWeldId = smallScreenWeldEntityData.getID();
                doGenerateSmallScreenWeld(sourceId, smallScreenComponentBatchOrderTargetId, smallScreenWeldEntityData, smallScreenWeldId, smallScreenWeldLcp);
                //小屏拼法详情表
                doGenerateSsWeldDetail(zdhData.get(0), Integer.parseInt(requiredLengthAndSmallScreen[0]), flatSteelLengths.get(i), Integer.parseInt(requiredLengthAndSmallScreen[1]), smallScreenWeldId);
            }
        }
    }

    public void doGenerateSsWeldDetail(ZdhData zdhDatum, Integer requiredLength, Integer flatSteelLength, int smallScreenInt, String smallScreenWeldId) {
        Integer len = null;
        String pipeType = null;
        //小屏： 以,分隔 -> 收尾小屏 ，扁钢间隔; 如5,5：生成两个零件订单;生成两个小屏拼法;生成小屏拼法详情(5小屏,4扁钢)
        if (smallScreenInt <= 2) {
            len = requiredLength;
            pipeType = "1";
            for (int i = 0; i < smallScreenInt; i++) {
                saveSsWeldDetail(zdhDatum, smallScreenInt, smallScreenWeldId, len, pipeType, i);
            }
        } else {
            int count = smallScreenInt + (smallScreenInt - 1);
            for (int i = 0; i < count; i++) {
                int evenNumber = i % 2;
                if (evenNumber == 0) {
                    len = requiredLength;
                    pipeType = "1";
                } else {
                    len = flatSteelLength;
                    pipeType = "2";
                }
                saveSsWeldDetail(zdhDatum, smallScreenInt, smallScreenWeldId, len, pipeType, i);
            }
        }
    }

    public void saveSsWeldDetail(ZdhData zdhDatum, int smallScreenInt, String smallScreenWeldId, Integer len, String pipeType, int serialNumber) {
        IStandardLcp ssWeldDetailLcp = LcpFactoryManagerUtils.createLcp(ssWeldDetailNameSpace);
        IEntityData ssWeldDetailIData = ssWeldDetailLcp.retrieveDefault();
        String ssWeldDetailId = ssWeldDetailIData.getID();
        SsWeldDetail ssWeldDetail = new SsWeldDetail();
        setBaseProperty(zdhDatum, ssWeldDetail);
        ssWeldDetail.setId(ssWeldDetailId);
        ssWeldDetail.setQty(1);
        ssWeldDetail.setSerialNumber(serialNumber + 1);
        ssWeldDetail.setSmallScreenWeldId(smallScreenWeldId);
        ssWeldDetail.setOriginalNum(smallScreenInt);
        ssWeldDetail.setLength(len);
        ssWeldDetail.setPipeType(pipeType);
        LcpEntityDataUtils.generateByBe(ssWeldDetailIData, ssWeldDetail);
        ssWeldDetailLcp.save();
    }

    private void setBaseProperty(ZdhData zdhDatum, SsWeldDetail ssWeldDetail) {
        ssWeldDetail.setJobNumber(zdhDatum.getJobNumber());
        ssWeldDetail.setPartsDrawingNumber(zdhDatum.getPartsDrawingNumber());
        ssWeldDetail.setComponentDrawingNumber(zdhDatum.getComponentDrawingNumber());
    }

    public void doGenerateBsWeldDetail(ZdhData zdhDatum, Integer requiredLength, Integer flatSteelLength, String[] splicingScreenFormArr, int countByChar, String bigScreenWeldId) {
        IStandardLcp bsWeldDetailLcp = LcpFactoryManagerUtils.createLcp(bsWeldDetailNameSpace);
        int count = countByChar + splicingScreenFormArr.length;
        for (int i = 0; i < count; i++) {
            IEntityData bsWeldDetailIData = bsWeldDetailLcp.retrieveDefault();
            String bsWeldDetailId = bsWeldDetailIData.getID();

            BsWeldDetail bsWeldDetail = new BsWeldDetail();
            setBaseProperty(zdhDatum, bsWeldDetail);
            bsWeldDetail.setId(bsWeldDetailId);
            bsWeldDetail.setQty(1);
            bsWeldDetail.setSerialNumber(i + 1);
            bsWeldDetail.setBigScreenWeldId(bigScreenWeldId);
            // 5+5+5+5 一个+为一个扁钢
            int evenNumber = i % 2;
            if (evenNumber == 0) {
                String splicingScreen = splicingScreenFormArr[i / 2];
                bsWeldDetail.setSmallScreenType(splicingScreen);
                bsWeldDetail.setLength(requiredLength);
                bsWeldDetail.setScreenType("1");
            } else {
                bsWeldDetail.setSmallScreenType("");
                bsWeldDetail.setLength(flatSteelLength);
                bsWeldDetail.setScreenType("2");
            }
            LcpEntityDataUtils.generateByBe(bsWeldDetailIData, bsWeldDetail);
            bsWeldDetailLcp.save();
        }
    }

    private void setBaseProperty(ZdhData zdhDatum, BsWeldDetail bsWeldDetail) {
        bsWeldDetail.setJobNumber(zdhDatum.getJobNumber());
        bsWeldDetail.setPartsDrawingNumber(zdhDatum.getPartsDrawingNumber());
        bsWeldDetail.setComponentDrawingNumber(zdhDatum.getComponentDrawingNumber());
    }


    public int getCountByChar(String source, String chars) {
        String destStr = source.replaceAll(chars, "");
        int charCount = source.length() - destStr.length();
        return charCount;
    }

    public void doGenerateBigScreenWeld(String componentOrderId, String componentBatchOrderId, IEntityData iEntityData, String id, IStandardLcp bigScreenWeldLcp) {
        BigScreenWeld bigScreenWeld = new BigScreenWeld();
        bigScreenWeld.setId(id);
        bigScreenWeld.setComponentOrderId(componentOrderId);
        bigScreenWeld.setComponentOrderBatchId(componentBatchOrderId);
        LcpEntityDataUtils.generateByBe(iEntityData, bigScreenWeld);
        bigScreenWeldLcp.save();
    }

    public void doGenerateSmallScreenWeld(String componentOrderId, String componentBatchOrderId, IEntityData iEntityData, String id, IStandardLcp smallScreenWeldLcp) {
        SmallScreenWeld smallScreenWeld = new SmallScreenWeld();
        smallScreenWeld.setId(id);
        smallScreenWeld.setComponentOrderId(componentOrderId);
        smallScreenWeld.setComponentOrderBatchId(componentBatchOrderId);
        LcpEntityDataUtils.generateByBe(iEntityData, smallScreenWeld);
        smallScreenWeldLcp.save();
    }

    public void doGenerateComponentBatchOrder(String sourceId, String partOrderPlanId, String targetId, String componentOrderId, IStandardLcp componentBatchOrderLcp) {
        String componentBatchOrderSourceId = getComponentBatchOrderId(sourceId, partOrderPlanId);
        IEntityData componentBatchOrderClone = componentBatchOrderLcp.clone(componentBatchOrderSourceId, targetId, new CloneParameter());
        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("componentOrderId", componentOrderId);
        componentBatchOrderClone.setValue("componentOrderId", associationInfo);
        componentBatchOrderClone.setValue("componentOrderIds", componentOrderId);
        componentBatchOrderClone.setValue("batchOrCombined", "1");
        componentBatchOrderLcp.save();
    }

    public void doGenerateComponentBatchOrder(String sourceId, String partOrderPlanId, String targetId, List<String> componentOrderIds, Integer qty, IStandardLcp componentBatchOrderLcp) {
        String componentBatchOrderSourceId = getComponentBatchOrderId(sourceId, partOrderPlanId);
        IEntityData componentBatchOrderClone = componentBatchOrderLcp.clone(componentBatchOrderSourceId, targetId, new CloneParameter());
        componentBatchOrderClone.setValue("componentOrderIds", String.join(",", componentOrderIds));
        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("componentOrderId", componentOrderIds.get(0));
        componentBatchOrderClone.setValue("componentOrderId", associationInfo);
        componentBatchOrderClone.setValue("qty", qty);
        componentBatchOrderClone.setValue("batchOrCombined", "2");
        componentBatchOrderLcp.save();
    }

    public void doGenerateComponentBatchOrder(String sourceId, String partOrderPlanId
            , String targetId, List<String> componentOrderIds, Integer qty
            , IStandardLcp componentBatchOrderLcp, String elBowId, String elbowDrawingNumber) {
        String componentBatchOrderSourceId = getComponentBatchOrderId(sourceId, partOrderPlanId);
        IEntityData componentBatchOrderClone = componentBatchOrderLcp.clone(componentBatchOrderSourceId, targetId, new CloneParameter());
        componentBatchOrderClone.setValue("componentOrderIds", String.join(",", componentOrderIds));
        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("componentOrderId", componentOrderIds.get(0));
        componentBatchOrderClone.setValue("componentOrderId", associationInfo);
        componentBatchOrderClone.setValue("qty", qty);
        componentBatchOrderClone.setValue("batchOrCombined", "2");
        componentBatchOrderClone.setValue("elBowId", elBowId);
        componentBatchOrderClone.setValue("elbowDrawingNumber", elbowDrawingNumber);
        componentBatchOrderLcp.save();
    }


    public void doGenerateComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, String elBowId, String elbowDrawingNumber) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("ljlb", "管段");
        clone.setValue("elBowId", elBowId);
        clone.setValue("elbowDrawingNumber", elbowDrawingNumber);
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, String holeAssemblyNo) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("ljlb", targetComponentName);
        clone.setValue("holeAssembly", holeAssemblyNo);
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateZdhComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, String ppxs) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("MomBy10", ppxs);
        clone.setValue("ljlb", componentDrawingName);
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGeneratePfComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, String pfLen) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("MomBy10", pfLen);
        clone.setValue("ljlb", "管圈");
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("ljlb", componentType.equals("2") ? componentDrawingName : "管段");
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    private String getComponentBatchOrderId(String sourceId, String partOrderPlanId) {
        IStandardLcp componentBatchOrderLcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderNameSpace);
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getComponentBatchOrderFilterConditions(partOrderPlanId, sourceId));
        List<IEntityData> oneComponentBatchOrder = componentBatchOrderLcp.query(filters);
        if (oneComponentBatchOrder.size() == 0) {
            filters = new EntityFilter();
            ArrayList<FilterCondition> list = new ArrayList<>();
            FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderPlanId, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition componentOrderIdsCondition = new FilterCondition(0, "componentOrderId", ExpressCompareType.Equal, sourceId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            list.add(partOrderIdCondition);
            list.add(componentOrderIdsCondition);
            filters.addFilterConditions(list);
            oneComponentBatchOrder = componentBatchOrderLcp.query(filters);
        }
        if (oneComponentBatchOrder.size() != 1) {
            throw new RuntimeException(String.format("通过部件订单ID:%s,零件订单ID:%s;查询不到或者查询出多个零件分批订单.", partOrderPlanId, sourceId));
        }
        String componentBatchOrderId = oneComponentBatchOrder.get(0).getID();
        return componentBatchOrderId;
    }

    public String getComponentDrawingName(String componentDrawingName, String targetName) {
        //[47.701050.071994]管屏 -> [47.701050.071994]次大屏
        if (componentDrawingName.contains("]")) {
            int i = componentDrawingName.lastIndexOf("]");
            String sourceStr = componentDrawingName.substring(0, i + 1);
            return sourceStr + targetName;
        }
        return targetName;
    }

    public IEntityData queryPartPlanOrder(String partOrderId, String jobNumber, String partsDrawingNumber, String momcomponentid) {
        IStandardLcp componentOrderLcp = LcpFactoryManagerUtils.createLcp(componentOrderNameSpace);
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getPartPlanOrderFilterConditions(partOrderId, jobNumber, partsDrawingNumber, momcomponentid));
        List<IEntityData> componentOrders = componentOrderLcp.query(filters);
        if (componentOrders.size() != 1) {
            throw new RuntimeException(String.format("通过部件订单ID:%s,工号:%s,部件图号:%s,零件清单ID:%s;查询不到或者查询出多个零件订单."
                    , partOrderId, jobNumber, partsDrawingNumber, momcomponentid));
        }
        IEntityData iEntityData = componentOrders.get(0);
        return iEntityData;
    }

    public IEntityData queryPartPlanOrder(String partOrderId, String componentDrawingNumber, String componentGid) {
        IStandardLcp componentOrderLcp = LcpFactoryManagerUtils.createLcp(componentOrderNameSpace);
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getPartPlanOrderFilterConditions(partOrderId, componentDrawingNumber, componentGid));
        List<IEntityData> oneComponentOrder = componentOrderLcp.query(filters);
        if (oneComponentOrder.size() != 1) {
            throw new RuntimeException(String.format("通过部件订单ID:%s,零件清单ID:%s;查询不到或者查询出多个零件订单."
                    , partOrderId, componentGid));
        }
        IEntityData iEntityData = oneComponentOrder.get(0);
        return iEntityData;
    }

    private ArrayList<FilterCondition> getPartPlanOrderFilterConditions(String partOrderId, String jobNumber, String partsDrawingNumber, String momcomponentid) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition jobNumberCondition = new FilterCondition(0, "jobNumber", ExpressCompareType.Equal, jobNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition partsDrawingNumberCondition = new FilterCondition(0, "partsDrawingNumber", ExpressCompareType.Equal, partsDrawingNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentTypeCondition = new FilterCondition(0, "componentType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentOrderPidCondition = new FilterCondition(0, "componentOrderPid", ExpressCompareType.Is, "Null", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition momcomponentidCondition = new FilterCondition(0, "componentGid", ExpressCompareType.Equal, momcomponentid, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(partOrderIdCondition);
        list.add(jobNumberCondition);
        list.add(partsDrawingNumberCondition);
        list.add(componentTypeCondition);
        list.add(componentOrderPidCondition);
        list.add(momcomponentidCondition);
        return list;
    }

    private ArrayList<FilterCondition> getPartPlanOrderFilterConditions(String partOrderId, String componentDrawingNumber, String componentGid) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderId, 0, ExpressRelationType.And, ExpressValueType.Value);
//        FilterCondition componentDrawingNumberCondition = new FilterCondition(0, "componentDrawingNumber", ExpressCompareType.Equal, componentDrawingNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentGidCondition = new FilterCondition(0, "componentGid", ExpressCompareType.Equal, componentGid, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentTypeCondition = new FilterCondition(0, "componentType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentOrderPidCondition = new FilterCondition(0, "componentOrderPid", ExpressCompareType.Is, "Null", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(partOrderIdCondition);
//        list.add(componentDrawingNumberCondition);
        list.add(componentGidCondition);
        list.add(componentTypeCondition);
        list.add(componentOrderPidCondition);
        return list;
    }


    private ArrayList<FilterCondition> getComponentBatchOrderFilterConditions(String partOrderId, String componentOrderId) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentOrderIdsCondition = new FilterCondition(0, "componentOrderIds", ExpressCompareType.Like, componentOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(partOrderIdCondition);
        list.add(componentOrderIdsCondition);
        return list;
    }

    private ArrayList<FilterCondition> getBigScreenComponentOrderFilter(String partOrderId, String componentDrawingNumber,Integer len) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentDrawingCodeCondition = new FilterCondition(0, "componentDrawingNumber", ExpressCompareType.Equal, componentDrawingNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition tubeLengthCondition = new FilterCondition(0, "tubeLength", ExpressCompareType.Equal, String.valueOf(len), 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentTypeCondition = new FilterCondition(0, "componentType", ExpressCompareType.Equal, "1", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(partOrderIdCondition);
        list.add(componentDrawingCodeCondition);
        list.add(tubeLengthCondition);
        list.add(componentTypeCondition);
        return list;
    }



}