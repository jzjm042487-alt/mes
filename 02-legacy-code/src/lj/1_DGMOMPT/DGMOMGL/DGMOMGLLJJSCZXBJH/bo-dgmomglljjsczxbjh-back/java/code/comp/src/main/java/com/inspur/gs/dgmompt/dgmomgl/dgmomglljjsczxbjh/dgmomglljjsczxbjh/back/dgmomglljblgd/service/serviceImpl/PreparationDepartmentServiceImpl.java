package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service.serviceImpl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.entity.ReportWorks;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.entity.ReportWorksVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service.PreparationDepartmentService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.vo.CuttingTaskVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2023/9/6$
 * @see
 */
@Slf4j
public class PreparationDepartmentServiceImpl implements PreparationDepartmentService {
    JDBCUtils jdbcutils = new JDBCUtils();

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    @Override
    public JSONObject getCuttingTaskHomePageFirstData(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getCuttingTaskHomePageDataFirstSql;
            //获取切割任务首页数据
            if (cuttingVo.getPartsdrawingnumber() != null && !cuttingVo.getPartsdrawingnumber().equals("")) {
                sql = sql + " and t.PARTSDRAWINGNUMBER like '%" + cuttingVo.getPartsdrawingnumber() + "%'";//部件图号
            }
            if (cuttingVo.getJobnumber() != null && !cuttingVo.getJobnumber().equals("")) {
                sql = sql + " and t.JOBNUMBER like '%" + cuttingVo.getJobnumber() + "%'";//工作号
            }
//            sql = "SELECT  " +
//                    " id,  " +
//                    " layoutplandate,  " +
//                    " regexp_replace( listagg ( JOBNUMBER, ',' ) within GROUP ( ORDER BY id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) AS JOBNUMBER,  " +
//                    " regexp_replace(listagg ( PARTSDRAWINGNUMBER, '/' ) within GROUP ( ORDER BY id ), '([^/]+)(/\\1)*(/|$)', '\\1\\3' )  PARTSDRAWINGNUMBER, " +
//                    " regexp_replace( listagg ( specifications, ',' ) within GROUP ( ORDER BY id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) AS specifications,  " +
//                    " sum(momnumber) momplannedquantity,  " +
//                    " sum(nvl(MOMBY2,0)) momcompletedquantity  " +
//                    "FROM  " +
//                    " ( " + sql;
            sql = sql + " GROUP BY t.ID,t.JOBNUMBER,t.PARTSDRAWINGNUMBER,t.SPECIFICATIONS,t.layoutplandate ";
            List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql);
            if (cuttingVo.getMomstatus().equals("1"))
                list = list.stream().filter(t -> t.getMomplannedquantity().compareTo(t.getMomcompletedquantity()) <= 0).collect(Collectors.toList());
            else {
                list = list.stream().filter(t -> t.getMomplannedquantity().compareTo(t.getMomcompletedquantity()) == 1).collect(Collectors.toList());
            }
            JS.put("data", list == null ? new ArrayList<>() : list);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getCuttingTaskHomePageData(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getCuttingTaskHomePageDataSqlNew1;
            //获取切割任务首页数据
            if (StringUtils.isNotEmpty(cuttingVo.getId())) {
                sql = sql + " and lb.id= '" + cuttingVo.getId() + "'";//排料id
            }
            if (StringUtils.isNotEmpty(cuttingVo.getMomlength())) {
                sql = sql + " and fb.momLength= '" + cuttingVo.getMomlength() + "'";//长度
            }
            sql = sql + " order by layoutplandate ASC";
            List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql);
            list = list.stream().map(object -> {
                CuttingTask detail = new CuttingTask();
                BeanUtils.copyProperties(object, detail);
                if (detail.getMomcompletedquantity() == null)
                    detail.setMomcompletedquantity(new BigDecimal("0"));
                return detail;
            }).collect(Collectors.toList());
            Map<String, List<CuttingTask>> collect = list.stream().collect(Collectors.groupingBy(s -> s.getJobnumber() + '~' + s.getId() + '~' + s.getMomlength()));//按照工号 用料长度分组
            List<CuttingTaskVo> cuttingTaskVos = new ArrayList<>();
            for (Map.Entry<String, List<CuttingTask>> entry : collect.entrySet()) {
                CuttingTaskVo cuttingTaskVo = new CuttingTaskVo();
                cuttingTaskVo.setJobnumber(entry.getKey().split("~")[0]);
                cuttingTaskVo.setMomlength(entry.getKey().split("~")[2]);
                cuttingTaskVo.setPartsdrawingnumbers("");
                cuttingTaskVo.setSpecifications("");
                cuttingTaskVo.setId(entry.getKey().split("~")[1]);
                cuttingTaskVo.setLayoutplandate(entry.getValue().get(0).getLayoutplandate());
                //拼接相同工作号下的部件图号以及规格材质
                for (int j = 0; j < entry.getValue().size(); j++) {
                    if (cuttingTaskVo.getLayoutplandate().compareTo(entry.getValue().get(j).getLayoutplandate()) == -1) {
                        cuttingTaskVo.setLayoutplandate(entry.getValue().get(j).getLayoutplandate());
                    }
                    if (cuttingTaskVo.getPartsdrawingnumbers().equals("")) {
                        cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers() + entry.getValue().get(j).getPartsdrawingnumber()));//部件图号
                    } else {
                        if (cuttingTaskVo.getPartsdrawingnumbers().contains(entry.getValue().get(j).getPartsdrawingnumber())) {
                            cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers()));
                        } else {
                            cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers() + "/" + entry.getValue().get(j).getPartsdrawingnumber()));
                        }

                    }
                    if (cuttingTaskVo.getSpecifications().equals("")) {
                        cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications() + entry.getValue().get(j).getSpecifications());
                    } else {
                        if (cuttingTaskVo.getSpecifications().contains(entry.getValue().get(j).getSpecifications())) {
                            cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications());//材质规格
                        } else {
                            cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications() + "," + entry.getValue().get(j).getSpecifications());//材质规格
                        }
                    }
                    cuttingVo.setId(entry.getKey().split("~")[1]);
                    cuttingTaskVo.setMomplannedquantitys(new BigDecimal("0"));
                    cuttingTaskVo.setMomcompletedquantitys(new BigDecimal("0"));
                }
                cuttingTaskVos.add(cuttingTaskVo);
            }
            for (int i = 0; i < cuttingTaskVos.size(); i++) {
                List<CuttingTask> list1 = jdbcutils.getForList(conn, CuttingTask.class, getCuttingTaskQTY, cuttingTaskVos.get(i).getId(), cuttingTaskVos.get(i).getMomlength());
                cuttingTaskVos.get(i).setMomplannedquantitys(new BigDecimal("0"));
                cuttingTaskVos.get(i).setMomcompletedquantity(new BigDecimal("0"));
                for (CuttingTask l : list1) {
                    cuttingTaskVos.get(i).setMomplannedquantitys(cuttingTaskVos.get(i).getMomplannedquantitys().add(l.getMomplannedquantity()));
                    cuttingTaskVos.get(i).setMomcompletedquantitys(cuttingTaskVos.get(i).getMomcompletedquantitys().add(l.getMomcompletedquantity()));
                }
                //状态赋值（根据完成数量和计划数量进行判断）
                if (cuttingTaskVos.get(i).getMomcompletedquantitys().compareTo(new BigDecimal("0")) == 0)
                    cuttingTaskVos.get(i).setStatus("0");//
                else if (cuttingTaskVos.get(i).getMomcompletedquantitys().compareTo(cuttingTaskVos.get(i).getMomplannedquantitys()) >= 0) {
                    cuttingTaskVos.get(i).setStatus("2");
                } else
                    cuttingTaskVos.get(i).setStatus("1");
            }
            if (cuttingVo.getMomstatus().equals("1"))
                cuttingTaskVos = cuttingTaskVos.stream().filter(t -> t.getStatus().equals("2")).collect(Collectors.toList());
            else
                cuttingTaskVos = cuttingTaskVos.stream().filter(t -> !t.getStatus().equals("2")).collect(Collectors.toList());
            if (cuttingTaskVos != null) {
                cuttingTaskVos = cuttingTaskVos.stream().sorted(Comparator.comparing(t -> (new BigDecimal(t.getMomlength())))).collect(Collectors.toList());
            }
            JS.put("data", cuttingTaskVos);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getCuttingTaskList(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getCuttingTaskListSqlNew;
            String partsdrawingnumbers = "";
            if (cuttingVo.getPartsdrawingnumbers() != null && !cuttingVo.getPartsdrawingnumbers().equals("")) {
                String[] partsdrawingnumbergroup = cuttingVo.getPartsdrawingnumbers().split("/");

                for (int i = 0; i < partsdrawingnumbergroup.length; i++) {
                    if (i < partsdrawingnumbergroup.length - 1) {
                        partsdrawingnumbers = partsdrawingnumbers + partsdrawingnumbergroup[i] + ",";
                    } else
                        partsdrawingnumbers = partsdrawingnumbers + partsdrawingnumbergroup[i];
                }
                sql = sql + " and jh.MOMPARTDRAWNO like '%" + partsdrawingnumbers + "%'";//部件图号
            }
            if (cuttingVo.getJobnumber() != null && !cuttingVo.getJobnumber().equals("")) {
                sql = sql + " and jh.MOMJOBNUMBER like '%" + cuttingVo.getJobnumber() + "%'";//工作号
            }
            if (cuttingVo.getMomlength() != null && !cuttingVo.getMomlength().equals("")) {
                sql = sql + " and fb.MOMLENGTH = '" + cuttingVo.getJobnumber() + "'";//长度
            }
            if (cuttingVo.getStatus() != null && !cuttingVo.getStatus().equals("")) {
                if (cuttingVo.getStatus().equals("0"))
                    sql = sql + "to_number(nvl( fb.MOMBY2, 0 ))<fb.MOMNUMBER";
                if (cuttingVo.getStatus().equals("1"))
                    sql = sql + "to_number(nvl( fb.MOMBY2, 0 ))>=fb.MOMNUMBER";
            }
            if (cuttingVo.getPipscreen().equals("1")) {//弯管
                String usql = sql.split("where")[0];
                usql = usql + " left join DGMOMPTDGMOMGLLXLLDWG wg on wg.MomJobNumber like '%" +
                        cuttingVo.getJobnumber() +
                        "%' and wg.MomPartDrawingNo like '% " + partsdrawingnumbers + "%' wg.MomMaterial='" +
                        cuttingVo.getSpecifications().split("/")[1] + "' and wg.MomSpecification='" +
                        cuttingVo.getSpecifications().split("/")[0] + "' AND fb.MomPipeSection LIKE '%' || wg.MomRequiredLength || '%' ";
                sql = usql + sql.split("where")[1];
            } else if (cuttingVo.getPipscreen().equals("1")) {//接长管
                String usql = sql.split("where")[0];
                String dsql = sql.split("where")[1];
            }
            List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql);//获取切割任务列表数据
            list.stream().map(object -> {
                CuttingTask detail = new CuttingTask();
                BeanUtils.copyProperties(object, detail);
                if (detail.getMomcompletedquantity() == null)
                    detail.setMomcompletedquantity(new BigDecimal("0"));
                return detail;
            }).collect(Collectors.toList());
            List<CuttingTask> cuttingTaskList = list.stream().filter(distinctByKey(t -> t.getMomlength())).collect(Collectors.toList());//去重获取工作号
            cuttingTaskList.stream().filter(distinctByKey(t -> t.getSpecifications())).collect(Collectors.toList());
            List<CuttingTaskVo> cuttingTaskVos = new ArrayList<>();
            for (int i = 0; i < cuttingTaskList.size(); i++) {
                CuttingTaskVo cuttingTaskVo = new CuttingTaskVo();
                cuttingTaskVo.setSpecifications(cuttingTaskList.get(i).getSpecifications());
                cuttingTaskVo.setMomlength(cuttingTaskList.get(i).getMomlength());

                //拼接相同工作号下的部件图号以及规格材质
                for (int j = 0; j < list.size(); j++) {
                    if (cuttingTaskVo.getMomlength().equals(list.get(j).getMomlength()) && cuttingTaskVo.getSpecifications().equals(list.get(j).getSpecifications())) {
                        cuttingTaskVo.setMomcompletedquantitys(cuttingTaskVo.getMomcompletedquantitys().add(list.get(j).getMomcompletedquantity()));
                    }
                }
                //状态赋值（根据完成数量和计划数量进行判断）
//                if(cuttingTaskVo.getMomcompletedquantitys().compareTo(new BigDecimal("0"))==0)
//                    cuttingTaskVo.setStatus("0");//
//                else if(cuttingTaskVo.getMomcompletedquantitys().compareTo(cuttingTaskVo.getMomplannedquantitys())==0){
//                    cuttingTaskVo.setStatus("2");
//                }else
//                    cuttingTaskVo.setStatus("1");
                cuttingTaskVos.add(cuttingTaskVo);
            }
            JS.put("data", cuttingTaskVos);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getCuttingTaskDetailList(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getCuttingTaskListSqlNew2;
            String partsdrawingnumbers = "";
            if (cuttingVo.getPartsdrawingnumbers() != null && !cuttingVo.getPartsdrawingnumbers().equals("")) {
                String[] partsdrawingnumbergroup = cuttingVo.getPartsdrawingnumbers().split("/");
                for (int i = 0; i < partsdrawingnumbergroup.length; i++) {
                    if (i < partsdrawingnumbergroup.length - 1) {
                        partsdrawingnumbers = partsdrawingnumbers + "'" + partsdrawingnumbergroup[i] + "',";
                    } else
                        partsdrawingnumbers = partsdrawingnumbers + "'" + partsdrawingnumbergroup[i] + "'";
                }
                sql = sql + " and jh.MOMPARTDRAWNO in ( " + partsdrawingnumbers + ")";//部件图号
            }
            if (cuttingVo.getJobnumber() != null && !cuttingVo.getJobnumber().equals("")) {
                sql = sql + " and jh.MOMJOBNUMBER = '" + cuttingVo.getJobnumber() + "'";//工作号
            }
            if (cuttingVo.getMomlength() != null && !cuttingVo.getMomlength().equals("")) {
                sql = sql + " and fb.MOMLENGTH = '" + cuttingVo.getMomlength() + "'";//长度
            }
            if ("1".equals(cuttingVo.getMomstatus())) {
                sql = sql + " AND fb.MOMNUMBER<=to_number(nvl( fb.MOMBY2, 0 ))";
            } else
                sql = sql + " AND fb.MOMNUMBER>to_number(nvl( fb.MOMBY2, 0 ))";
            String usql = sql.split("WHERE")[0];
            String dsql = sql.split("WHERE")[1];
            if (cuttingVo.getPipscreen().equals("1")) {//弯管

                usql = usql + " left join DGMOMPTDGMOMGLLXLLDWG wg on wg.MomJobNumber like '%" +
                        cuttingVo.getJobnumber() +
                        "%' and wg.MomPartDrawingNo in ( " + partsdrawingnumbers + ") and wg.MomMaterial='" +
                        cuttingVo.getSpecifications().split("/")[1] + "' and wg.MomSpecification='" +
                        cuttingVo.getSpecifications().split("/")[0] + "' AND fb.MomPipeSection LIKE '%' || wg.MomRequiredLength || '%' ";
                sql = usql + " WHERE " + dsql;
            } else if (cuttingVo.getPipscreen().equals("2")) {//接长管
                usql = usql + " left join DGMOMPTDGMOMGLLXWLGLLJPFB wg on wg.MomJobNumber like '%" +
                        cuttingVo.getJobnumber() +
                        "%' and wg.MomPartDrawingNo in ( " + partsdrawingnumbers + ") and wg.MomMaterial='" +
                        cuttingVo.getSpecifications().split("/")[1] + "' and wg.MomSpecification='" +
                        cuttingVo.getSpecifications().split("/")[0] + "' AND  fb.MomPipeSection LIKE '%' || wg.MomBlankingLength || '%'";
                sql = usql + " WHERE " + dsql;
            }
            CuttingTask cuttingTask = jdbcutils.getInstance(conn, CuttingTask.class, sql);//获取切割任务详情列表数据
            if (cuttingTask != null && cuttingTask.getId() != null) {
                String sql1 = getCuttingTaskListSqlNew1;
                if ("1".equals(cuttingVo.getMomstatus())) {
                    sql1 = sql1 + " AND fb.MOMNUMBER=to_number(nvl(fb.MOMBY2,0))";
                } else
                    sql1 = sql1 + " AND fb.MOMNUMBER>to_number(nvl(fb.MOMBY2,0))";
                sql1 = sql1 + " and fb.MOMPLJLBID=? and fb.MOMLENGTH=?";
                List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql1, cuttingTask.getId(), cuttingVo.getMomlength());
                if (list != null && list.size() > 0) {
                    list = list.stream().map(object -> {
                        CuttingTask detail = new CuttingTask();
                        BeanUtils.copyProperties(object, detail);
                        if (detail.getMomcompletedquantity() == null)
                            detail.setMomcompletedquantity(new BigDecimal("0"));
                        return detail;
                    }).map(object -> {
                        CuttingTask detail = new CuttingTask();
                        BeanUtils.copyProperties(object, detail);
                        if (detail.getJobnumber() == null)
                            detail.setJobnumber(cuttingVo.getJobnumber());
                        return detail;
                    }).collect(Collectors.toList());
                    //切法列表数量
                    if (list == null) {
                        JS.put("data", null);
                    } else {
                        for (int j = 0; j < list.size(); j++) {
                            String[] pips = list.get(j).getPipscreen().split(",");
                            Map<String, Integer> map = new HashMap<>();
                            for (int t = 0; t < pips.length; t++) {
                                if (map.containsKey(pips[t]))
                                    map.put(pips[t], map.get(pips[t]) + 1);
                                else
                                    map.put(pips[t], 1);
                            }
                            String pip = "";
                            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                                if (entry.getValue() > 1) {
                                    if (pip.equals(""))
                                        pip = pip + entry.getKey() + "*" + entry.getValue() + "+";
                                    else
                                        pip = pip + entry.getKey() + "*" + entry.getValue() + "+";
                                } else {
                                    pip = pip + entry.getKey() + "+";
                                }
                            }
                            //pip=pip.substring(0,pip.length()-1);
                            pip = (pip.substring(pip.length() - 1).equals("+")) ? pip.substring(0, pip.length() - 1) : pip;
                            list.get(j).setMompipesection(pip);
                        }
                    }
                    JS.put("data", list);
                }
            } else {
                JS.put("data", new ArrayList<>());
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public synchronized JSONObject reportingForWork(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info("============报工开始");
            LogUtil.error("切割报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Date d = new Date(); //系统时间
            long time = d.getTime();
            Timestamp timestamp = new Timestamp(time);

            String getCompQtySql = "select nvl(momby2,'0') momby2 from DGMOMPTMOMGLLJWLGLPLJGQFB where id=? for update";
            CuttingTask workShop = jdbcutils.getInstance(conn, CuttingTask.class, "select Workshopld MOMWORKSHOPLD from DGMOMPTMOMGLLJWLGLPLJLB where id=?",cuttingVo.getId());
            CuttingTask compQty = jdbcutils.getInstance(conn, CuttingTask.class, getCompQtySql, cuttingVo.getFid());
            String updateQFBS = "update DGMOMPTMOMGLLJWLGLPLJGQFB set momby2=nvl(MOMBY2,0)+? where id=? and MOMNUMBER>=(to_number(nvl(MOMBY2,0))+?)";
            if (new BigDecimal(cuttingVo.getApplicationsnumber()).add(new BigDecimal(compQty.getMomby2())).compareTo(cuttingVo.getMomplannedquantity()) == 1) {
                throw new RuntimeException("报工数量超过可报数量!");
            }
            if (StringUtils.isNotEmpty(cuttingVo.getId())) {
                String[] pipes = cuttingVo.getPipscreen().split(",");
                //更新备料计划表
//                Integer result0=jdbcutils.update(conn,updateBLJHSql,new BigDecimal(cuttingVo.getApplicationsnumber()),new UserData().getUserData(),timestamp.toString(),cuttingVo.getId());
//                if (result0 == 0) {
//                    throw new RuntimeException("更新备料计划表数据失败！");
//                }
                //更新在制品表
                String selectQtySql = "select id,momnumber  FROM DGMOMPTDGMOMGLLJEJKGLXBK where  " +
                        "MOMDATASTATE='0' and " +
                        "MOMMATERIALQUALITY='" + cuttingVo.getSpecifications().split("/")[0] + "' and " +
                        "MOMSPECIFICATIONS='" + cuttingVo.getSpecifications().split("/")[1] + "' and " +
                        "MOMLENGTH=" + new BigDecimal(cuttingVo.getMomlength()) + " and " +
                        "(MOMMATERIALTYPE='0' or (MOMMATERIALTYPE='1' and MOMRELATEDPROCESSES='切管'))";
                CuttingTask ctask = jdbcutils.getInstance(conn, CuttingTask.class, selectQtySql);

                if (ctask == null || ctask.getMomnumber() == null || ctask.getMomnumber().compareTo(new BigDecimal(cuttingVo.getApplicationsnumber())) == -1) {
                    //throw new RuntimeException("库存不足!");

                    for (String pipe : pipes) {


                        String selectQtySql1 = "select id,MOMNUMBER  from DGMOMPTDGMOMGLLJEJKGLXBK where momjobnumber=? " +
                                " and MOMDATASTATE='0' and " +
                                "MOMMATERIALQUALITY=? and " +
                                "MOMSPECIFICATIONS=? and " +
                                "MOMLENGTH=? and " +
                                "MOMRELATEDPROCESSES='切管'";
                        CuttingTask task = jdbcutils.getInstance(conn, CuttingTask.class, selectQtySql1, cuttingVo.getJobnumber(), cuttingVo.getSpecifications().split("/")[0], cuttingVo.getSpecifications().split("/")[1], new BigDecimal(pipe));
                        if (task == null || task.getId() == null) {
                            String insertSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
                                    "ID, " +
                                    "MOMCREATEEDIT_CREATEDBY," +
                                    " MOMCREATEEDIT_CREATEDON," +
                                    " MOMCREATEEDIT_LASTCHANGEDBY," +
                                    " MOMCREATEEDIT_LASTCHANGEDON," +
                                    " MOMDATASTATE," +
                                    "MOMJOBNUMBER," +
                                    "MOMLENGTH," +
                                    "MOMNUMBER," +
                                    "MOMRELATEDPROCESSES," +
                                    "MOMMATERIALTYPE," +
                                    "MOMMATERIALQUALITY," +
                                    "MOMSPECIFICATIONS)" +
                                    "values(?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?)";
                            Integer result2 = jdbcutils.update(conn, insertSql, UUID.randomUUID().toString(), new UserData().getUserData(), new UserData().getUserData(), cuttingVo.getJobnumber(), new BigDecimal(pipe), new BigDecimal(cuttingVo.getApplicationsnumber()), "切管", "1", cuttingVo.getSpecifications().split("/")[0], cuttingVo.getSpecifications().split("/")[1]);
                            if (result2 == 0) {
                                throw new RuntimeException("新增在制品数据失败！");
                            }
                        } else {
                            String updateSql1 = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                                    " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                                    " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                                    "MOMNUMBER=MOMNUMBER+?" +
                                    "where id=?";
                            Integer result3 = jdbcutils.update(conn, updateSql1, new UserData().getUserData(), new BigDecimal(cuttingVo.getApplicationsnumber()), task.getId());
                            if (result3 == 0) {
                                throw new RuntimeException("修改在制品数据失败！");
                            }
                        }
                    }
                } else {
                    String updateSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-?   where id=?";
                    Integer result1 = jdbcutils.update(conn, updateSql, new BigDecimal(cuttingVo.getApplicationsnumber()), ctask.getId());
                    if (result1 == 0) {
                        throw new RuntimeException("修改在制品数据失败！");
                    }
                    for (String pipe : pipes) {



                        String selectQtySql1 = "select id,MOMNUMBER  from DGMOMPTDGMOMGLLJEJKGLXBK where momjobnumber=? " +
                                " and MOMDATASTATE='0' and " +
                                "MOMMATERIALQUALITY=? and " +
                                "MOMSPECIFICATIONS=? and " +
                                "MOMLENGTH=? and " +
                                "MOMRELATEDPROCESSES='切管'";
                        CuttingTask task = jdbcutils.getInstance(conn, CuttingTask.class, selectQtySql1, cuttingVo.getJobnumber(), cuttingVo.getSpecifications().split("/")[0], cuttingVo.getSpecifications().split("/")[1], new BigDecimal(pipe));
                        if (task == null || task.getId() == null) {
                            String insertSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
                                    "ID, " +
                                    "MOMCREATEEDIT_CREATEDBY," +
                                    " MOMCREATEEDIT_CREATEDON," +
                                    " MOMCREATEEDIT_LASTCHANGEDBY," +
                                    " MOMCREATEEDIT_LASTCHANGEDON," +
                                    " MOMDATASTATE," +
                                    "MOMJOBNUMBER," +
                                    "MOMLENGTH," +
                                    "MOMNUMBER," +
                                    "MOMRELATEDPROCESSES," +
                                    "MOMMATERIALTYPE," +
                                    "MOMMATERIALQUALITY," +
                                    "MOMSPECIFICATIONS)" +
                                    "values(?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?)";
                            Integer result2 = jdbcutils.update(conn, insertSql, UUID.randomUUID().toString(), new UserData().getUserData(), new UserData().getUserData(), cuttingVo.getJobnumber(), new BigDecimal(pipe), new BigDecimal(cuttingVo.getApplicationsnumber()), "切管", "1", cuttingVo.getSpecifications().split("/")[0], cuttingVo.getSpecifications().split("/")[1]);
                            if (result2 == 0) {
                                throw new RuntimeException("新增在制品数据失败！");
                            }
                        } else {
                            String updateSql1 = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                                    " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                                    " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                                    "MOMNUMBER=MOMNUMBER+?" +
                                    "where id=?";
                            Integer result3 = jdbcutils.update(conn, updateSql1, new UserData().getUserData(), new BigDecimal(cuttingVo.getApplicationsnumber()), task.getId());
                            if (result3 == 0) {
                                throw new RuntimeException("修改在制品数据失败！");
                            }
                        }
                    }
                }

              //更新切法数据
                Integer result3 = jdbcutils.update(conn, updateQFB, new BigDecimal(cuttingVo.getApplicationsnumber()), cuttingVo.getFid());
                if (result3 == 0) {
                    throw new RuntimeException("报工数大于可报工数量!");
                }
                if(cuttingVo.getWorkerId()==null||"".equals(cuttingVo.getWorkerId()))
                    cuttingVo.setWorkerId(new UserData().getUserIDData());
                //新增切法报工记录表
                Integer res = jdbcutils.update(conn,insertBGJLBSql,
                        UUID.randomUUID().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        Integer.parseInt(cuttingVo.getApplicationsnumber()),
                        new UserData().getNowTime().toString(),
                        workShop.getMomworkshopld(),
                        cuttingVo.getMomlength(),
                        cuttingVo.getFid(),
                        cuttingVo.getWorkerId(),
                        new UserData().getNowTime().toString(),
                        cuttingVo.getId(),
                        cuttingVo.getLineId()
                );
                if (res == 0)
                    throw new RuntimeException("切法id:" + cuttingVo.getFid() + "添加报工记录失败!");
                for (String pip : pipes) {
                    updateLLDData(conn, cuttingVo.getFid(), cuttingVo.getSpecifications().split("/")[0],
                            cuttingVo.getSpecifications().split("/")[1], new BigDecimal(pip), new BigDecimal(cuttingVo.getApplicationsnumber()));
                    BigDecimal totalNum = new BigDecimal(cuttingVo.getApplicationsnumber());
                    //查询零件订单分批
                    StringBuilder selectLJFPSql = new StringBuilder("SELECT DISTINCT " +
                            " er.PARTORDERPLANID id," +
                            " er.id cid, " +
                            " dis.id pid, " +
                            " il.id ilid," +
                            " bat.QTY momplannedquantity, " +
                            " bat.FINISHQTY momcompletedquantity, " +
                            " bat.id rid," +
                            "to_char(bat.LENGTHNUM) momlength " +
                            "FROM " +
                            "  DGMOMPTCOMPONENTBATCHORDER bat, " +
                            " DGMOMPTCOMPONENTORDER er, " +
                            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
                            " DGMOMPTMOMGLLJWLGLPLJGQFB fb,DGMOMPTDISPATCHORDER dis, " +
                            " DGMOMPTDISPATCHORDERDETAIL il  " +
                            "WHERE " +
                            "  jh.MOMDISCHARGEID = fb.MOMPLJLBID  " +
                            " AND fb.MOMPIPESECTION LIKE '%' || nvl(bat.MERGELENGTH,bat.LENGTHNUM) || '%'  " +
                            " AND jh.MOMDATASTATE = '0'  " +
                            " AND fb.MOMPLJLBID = bat.MOMDISCHARGEID  " +
                            " AND dis.id=il.DISPATCHORDERID " +
                            " AND dis.BATCHCOMPONENTORDERID=bat.id " +
                            " AND dis.PROCESSNAME='切管' " +
                            " AND bat.LJLB = '管段'  " +
                            " AND fb.MOMLENGTH = ?  " +
                            " AND bat.ORDERSTATUS != '2' " +
                            " and bat.qty!=bat.FINISHQTY " +
                            " AND bat.COMPONENTORDERID=er.id " +
                            " AND fb.id=? ");
                    List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, selectLJFPSql.toString(), cuttingVo.getMomlength(), cuttingVo.getFid());

                    for (CuttingTask task : list) {
                        if (task.getMomlength().equals(pip) && totalNum.compareTo(new BigDecimal("0")) == 1) {
                            if ((task.getMomplannedquantity().subtract(task.getMomcompletedquantity())).compareTo(totalNum) == 1) {
                                //修改零件订单分批订单数据
                                Integer result2 = jdbcutils.update(conn, updateBLJSql, totalNum, "1", task.getRid());
                                Integer result1 = jdbcutils.update(conn, updateLJSql, totalNum, "1", task.getCid());
                                //更新部件订单状态
                                String updateBJDDSql = "update DGMOMPTDGMOMGLCLFSCGL set MOMBY1='2' where id=?";
                                Integer result4 = jdbcutils.update(conn, updateBJDDSql, task.getId());

                                //派工单新增报工人统计===================================================
                                CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, StringUtils.isNotEmpty(cuttingVo.getWorkerId()) ? cuttingVo.getWorkerId() : new UserData().getUserIDData());
                                String userName = user.getWorkername();
                                updateDisPUsers(conn, task.getPid(), UserData.getNowTimeFormat(), userName);

                                //更新派工单
                                Integer result6 = jdbcutils.update(conn, updateDisSql, totalNum, task.getPid());
                                //更新派工单明细
                                Integer result7 = jdbcutils.update(conn, updateDisDetail, totalNum, task.getIlid());
                                //更新报工记录
//                                CuttingTask cuttingTask = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, task.getPid(), task.getIlid());
//                                updateBgData(conn, cuttingTask, task.getPid(), task.getIlid(), totalNum, cuttingVo.getFid(), cuttingVo.getWorkerId(), cuttingVo.getFid());
                                if ((result1 == 0) || result2 == 0 || result6 == 0 || result7 == 0) {
                                    throw new RuntimeException("修改零件订单或分批数据失败!");
                                }
                                totalNum = new BigDecimal("0");
                            } else if ((task.getMomplannedquantity().subtract(task.getMomcompletedquantity())).compareTo(totalNum) == -1 || (task.getMomplannedquantity().subtract(task.getMomcompletedquantity())).compareTo(totalNum) == 0) {
                                //修改零件订单分批订单数据
                                Integer result1 = jdbcutils.update(conn, updateBLJSql, task.getMomplannedquantity().subtract(task.getMomcompletedquantity()), "2", task.getRid());
                                Integer result2 = jdbcutils.update(conn, updateLJSql, task.getMomplannedquantity().subtract(task.getMomcompletedquantity()), "2", task.getCid());
                                //更新部件订单状态
                                String updateBJDDSql = "update DGMOMPTDGMOMGLCLFSCGL set MOMBY1='3' where id=?";
                                Integer result4 = jdbcutils.update(conn, updateBJDDSql, task.getId());

                                //派工单新增报工人统计===================================================
                                CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, StringUtils.isNotEmpty(cuttingVo.getWorkerId()) ? cuttingVo.getWorkerId() : new UserData().getUserIDData());
                                String userName = user.getWorkername();
                                updateDisPUsers(conn, task.getPid(), UserData.getNowTimeFormat(), userName);

                                //更新派工单
                                Integer result6 = jdbcutils.update(conn, updateDisSql, task.getMomplannedquantity().subtract(task.getMomcompletedquantity()), task.getPid());
                                //更新派工单明细
                                Integer result7 = jdbcutils.update(conn, updateDisDetail, task.getMomplannedquantity().subtract(task.getMomcompletedquantity()), task.getIlid());
//                                //质检
//                                new GenerateQcTaskServiceImpl().generateNormalQcTask(task.getPid());
                                //更新报工记录
//                                CuttingTask cuttingTask = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, task.getPid(), task.getIlid());
//                                updateBgData(conn, cuttingTask, task.getPid(), task.getIlid(), task.getMomplannedquantity().subtract(task.getMomcompletedquantity()), cuttingVo.getFid(), cuttingVo.getWorkerId(), cuttingVo.getFid());
                                totalNum = totalNum.subtract(task.getMomplannedquantity().subtract(task.getMomcompletedquantity()));
                                if ((result1 == 0) || result2 == 0 || result6 == 0 || result7 == 0) {
                                    throw new RuntimeException("修改零件订单或分批数据失败!");
                                }
                            }

                        } else {
                            break;
                        }
                    }
                }

            } else {
                throw new RuntimeException("报工失败！请联系管理员!");
            }
            JS.put("data", "报工完成！");
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            log.info("============报工结束");
            LogUtil.error("切割报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }
    private void updateLLDData(Connection conn, String pid, String momMaterial, String momSpecification, BigDecimal momLength, BigDecimal reportQty) {
        List<LLDData> list = jdbcutils.getForList(conn, LLDData.class, queryLLDData,
                momSpecification, momMaterial, momLength, pid,
                momSpecification, momMaterial, momLength, pid);
        if (CollectionUtil.isNotEmpty(list)) {
            for (LLDData obj : list) {
                if (reportQty.compareTo(BigDecimal.ZERO) == 0)
                    break;
                if (obj.getMomRequiredNumber().subtract(obj.getCompleteQty()).compareTo(reportQty) >= 0) {
                    Integer res = jdbcutils.update(conn, updateLLDWGData, reportQty, obj.getId());
                    if (res == 0)
                        jdbcutils.update(conn, updateLLDZDHData, reportQty, obj.getId());
                    reportQty = BigDecimal.ZERO;
                } else if (obj.getMomRequiredNumber().subtract(obj.getCompleteQty()).compareTo(reportQty) == -1) {
                    Integer res = jdbcutils.update(conn, updateLLDWGData, obj.getMomRequiredNumber().subtract(obj.getCompleteQty()), obj.getId());
                    if (res == 0)
                        jdbcutils.update(conn, updateLLDZDHData, obj.getMomRequiredNumber().subtract(obj.getCompleteQty()), obj.getId());
                    reportQty = reportQty.subtract(obj.getMomRequiredNumber().subtract(obj.getCompleteQty()));
                }
            }
        }
    }

    @Override
    public JSONObject getChamferHomePageData(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getChamferHomePageDataSqlNew;
            //获取倒角任务首页数据
            if (cuttingVo.getPartsdrawingnumbers() != null && !cuttingVo.getPartsdrawingnumbers().equals("")) {
                sql = sql + " and jh.MOMPARTDRAWNO like '%" + cuttingVo.getPartsdrawingnumbers() + "%'";//部件图号
            }
            if (cuttingVo.getJobnumber() != null && !cuttingVo.getJobnumber().equals("")) {
                sql = sql + " and jh.MOMJOBNUMBER like '%" + cuttingVo.getJobnumber() + "%'";//工作号
            }
            if ("0".equals(cuttingVo.getStatus())) {
                sql = sql + " AND ( " +
                        " ( " +
                        " to_number( nvl( xx.momby1, 0 ) ) < xx.MOMNUMBER  " +
                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMRIGHTCHAMFER IS NULL  " +
                        " )  " +
                        " OR ( " +
                        " to_number( nvl( xx.momby2, 0 ) ) < xx.MOMNUMBER  " +
                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMLEFTCHAMFER IS NULL  " +
                        " )  " +
                        " OR ( " +
                        " to_number( nvl( xx.momby2, 0 ) ) < xx.MOMNUMBER  " +
                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
                        " AND to_number( nvl( xx.momby1, 0 ) ) < xx.MOMNUMBER  " +
                        " )  " +
                        " OR ( " +
                        " to_number( nvl( xx.momby2, 0 ) ) = xx.MOMNUMBER  " +
                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
                        " AND to_number( nvl( xx.momby1, 0 ) ) < xx.MOMNUMBER  " +
                        " ) " +
                        " OR ( " +
                        " to_number( nvl( xx.momby2, 0 ) ) < xx.MOMNUMBER  " +
                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
                        " AND to_number( nvl( xx.momby1, 0 ) ) = xx.MOMNUMBER  " +
                        " ) " +
                        " )";
            } else
                sql = sql + " AND ( " +
                        " ( " +
                        " to_number( nvl( xx.momby1, 0 ) ) = xx.MOMNUMBER  " +
                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMRIGHTCHAMFER IS NULL  " +
                        " )  " +
                        " OR ( " +
                        " to_number( nvl( xx.momby2, 0 ) ) = xx.MOMNUMBER  " +
                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMLEFTCHAMFER IS NULL  " +
                        " )  " +
                        " OR ( " +
                        " to_number( nvl( xx.momby2, 0 ) ) = xx.MOMNUMBER  " +
                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
                        " AND to_number( nvl( xx.momby1, 0 ) ) = xx.MOMNUMBER  " +
                        " )  " +
                        " )";
            sql = sql + " order by layoutplandate ASC";
            List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql);
            List<CuttingTask> ids = list.stream().filter(distinctByKey(t -> t.getId())).collect(Collectors.toList());//去重获取工作号
            List<CuttingTaskVo> cuttingTaskVos = new ArrayList<>();

            for (int i = 0; i < ids.size(); i++) {
                CuttingTaskVo cuttingTaskVo = new CuttingTaskVo();
                cuttingTaskVo.setPartsdrawingnumbers("");
                cuttingTaskVo.setSpecifications("");
                cuttingTaskVo.setStatus(cuttingVo.getMomstatus());
                cuttingTaskVo.setId(ids.get(i).getId());
                //拼接相同工作号下的部件图号以及规格材质
                for (int j = 0; j < list.size(); j++) {
                    if (cuttingTaskVo.getId().equals(list.get(j).getId())) {
                        if (StringUtils.isNotEmpty(cuttingTaskVo.getJobnumber()) && !cuttingTaskVo.getJobnumber().contains(list.get(j).getJobnumber()))
                            cuttingTaskVo.setJobnumber((cuttingTaskVo.getJobnumber() + "/" + list.get(j).getJobnumber()));
                        else if (StringUtils.isEmpty(cuttingTaskVo.getJobnumber()))
                            cuttingTaskVo.setJobnumber(list.get(j).getJobnumber());
                        cuttingTaskVo.setLayoutplandate(list.get(j).getLayoutplandate());
                        if (cuttingTaskVo.getPartsdrawingnumbers().equals("")) {
                            cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers() + list.get(j).getPartsdrawingnumber()));//部件图号
                        } else {
                            if (cuttingTaskVo.getPartsdrawingnumbers().contains(list.get(j).getPartsdrawingnumber()))
                                cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers()));
                            else {
                                if (cuttingTaskVo.getPartsdrawingnumbers().contains(list.get(j).getPartsdrawingnumber()))
                                    cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers()));
                                else
                                    cuttingTaskVo.setPartsdrawingnumbers((cuttingTaskVo.getPartsdrawingnumbers() + "/" + list.get(j).getPartsdrawingnumber()));
                            }
                        }
                        if (cuttingTaskVo.getSpecifications().equals("")) {
                            cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications() + list.get(j).getSpecifications());
                        } else {
                            if (cuttingTaskVo.getSpecifications().contains(list.get(j).getSpecifications()))
                                cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications());//材质规格
                            else {
                                if (cuttingTaskVo.getSpecifications().contains(list.get(j).getSpecifications()))
                                    cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications());//材质规格
                                else
                                    cuttingTaskVo.setSpecifications(cuttingTaskVo.getSpecifications() + "," + list.get(j).getSpecifications());//材质规格
                            }
                        }
                    }
                }

                cuttingTaskVos.add(cuttingTaskVo);
            }
            if (cuttingTaskVos != null)
                cuttingTaskVos = cuttingTaskVos.stream().map(object -> {
                    CuttingTaskVo detail = new CuttingTaskVo();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getStatus() == null)
                        detail.setStatus(cuttingVo.getStatus());
                    return detail;
                }).collect(Collectors.toList());
            JS.put("data", cuttingTaskVos);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getChamferList(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getChamferDetailListSql2;
            String partsdrawingnumbers = "";
            if (cuttingVo.getPartsdrawingnumbers() != null && !cuttingVo.getPartsdrawingnumbers().equals("")) {
                String[] partsdrawingnumbergroup = cuttingVo.getPartsdrawingnumbers().split("/");

                for (int i = 0; i < partsdrawingnumbergroup.length; i++) {
                    if (i < partsdrawingnumbergroup.length - 1) {
                        partsdrawingnumbers = partsdrawingnumbers + "'" + partsdrawingnumbergroup[i] + "',";
                    } else
                        partsdrawingnumbers = partsdrawingnumbers + "'" + partsdrawingnumbergroup[i] + "'";
                }
                sql = sql + " and jh.MOMPARTDRAWNO in ( " + partsdrawingnumbers + ")";//部件图号
            }
            if (cuttingVo.getJobnumber() != null && !cuttingVo.getJobnumber().equals("")) {
                sql = sql + " and jh.MOMJOBNUMBER like '%" + cuttingVo.getJobnumber() + "%'";//工作号
            }
            if (cuttingVo.getMomlength() != null && !cuttingVo.getMomlength().equals("")) {
                sql = sql + " and xx.MOMBLANKINGLENGTH = '" + cuttingVo.getMomlength() + "'";//长度
            }
//            if ("0".equals(cuttingVo.getStatus())) {
//                sql = sql + " AND ( " +
//                        " ( " +
//                        " to_number( nvl( xx.momby1, 0 ) ) < xx.MOMNUMBER  " +
//                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NULL  " +
//                        " )  " +
//                        " OR ( " +
//                        " to_number( nvl( xx.momby2, 0 ) ) < xx.MOMNUMBER  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMLEFTCHAMFER IS NULL  " +
//                        " )  " +
//                        " OR ( " +
//                        " to_number( nvl( xx.momby2, 0 ) ) < xx.MOMNUMBER  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
//                        " AND to_number( nvl( xx.momby1, 0 ) ) < xx.MOMNUMBER  " +
//                        " )  " +
//                        " OR ( " +
//                        " to_number( nvl( xx.momby2, 0 ) ) = xx.MOMNUMBER  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
//                        " AND to_number( nvl( xx.momby1, 0 ) ) < xx.MOMNUMBER  " +
//                        " ) " +
//                        " OR ( " +
//                        " to_number( nvl( xx.momby2, 0 ) ) < xx.MOMNUMBER  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
//                        " AND to_number( nvl( xx.momby1, 0 ) ) = xx.MOMNUMBER  " +
//                        " ) " +
//                        " ))";
//            } else
//                sql = sql + " AND ( " +
//                        " ( " +
//                        " to_number( nvl( xx.momby1, 0 ) ) = xx.MOMNUMBER  " +
//                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NULL  " +
//                        " )  " +
//                        " OR ( " +
//                        " to_number( nvl( xx.momby2, 0 ) ) = xx.MOMNUMBER  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMLEFTCHAMFER IS NULL  " +
//                        " )  " +
//                        " OR ( " +
//                        " to_number( nvl( xx.momby2, 0 ) ) = xx.MOMNUMBER  " +
//                        " AND xx.MOMRIGHTCHAMFER IS NOT NULL  " +
//                        " AND xx.MOMLEFTCHAMFER IS NOT NULL  " +
//                        " AND to_number( nvl( xx.momby1, 0 ) ) = xx.MOMNUMBER  " +
//                        " ))) ";
            sql = sql +
                    " ))  " +
                    "GROUP BY " +
                    " id, " +
                    " JOBNUMBER, " +
                    " PARTSDRAWINGNUMBER, " +
                    " specifications, " +
                    " MOMLENGTH, " +
                    " momleftchamfer, " +
                    " momrightchamfer, " +
                    " momplannedquantity, " +
                    " leftqty, " +
                    " rightqty";
            List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql);//获取切割任务列表数据
            if (list != null && list.size() > 0) {
                list.stream().map(object -> {
                    CuttingTask detail = new CuttingTask();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getMomplannedquantity() == null)
                        detail.setMomplannedquantity(new BigDecimal("0"));
                    if (detail.getMomcompletedquantity() == null)
                        detail.setMomcompletedquantity(new BigDecimal("0"));
                    return detail;
                }).collect(Collectors.toList());
                Map<String, List<CuttingTask>> map = list.stream().collect(Collectors.groupingBy(s -> s.getSpecifications() + '+' + s.getMomlength() + '+' + s.getMomleftchamfer() + '+' + s.getMomrightchamfer() + '+'));//长度、材质、左右倒角分组
                List<CuttingTask> cuttingTaskList = new ArrayList<>();

                for (Map.Entry<String, List<CuttingTask>> detail : map.entrySet()) {

                    CuttingTask cuttingTask = new CuttingTask();
                    List<Chamfer> chamfers = new ArrayList<>();
                    cuttingTask.setId(detail.getValue().get(0).getId());
                    cuttingTask.setJobnumber(detail.getValue().get(0).getJobnumber());
                    cuttingTask.setPartsdrawingnumber(partsdrawingnumbers);
                    String comp = "";
                    for (int i = 0; i < detail.getValue().size(); i++) {
                        comp = comp + detail.getValue().get(i).getComponentdrawingnumber() + ",";
                    }
                    cuttingTask.setComponentdrawingnumber(comp.substring(0, comp.length() - 1));
                    cuttingTask.setSpecifications(detail.getKey().split("\\+")[0]);
                    cuttingTask.setMomlength(detail.getKey().split("\\+")[1]);
                    cuttingTask.setMomcompletedquantity(new BigDecimal("0"));
                    cuttingTask.setMomplannedquantity(new BigDecimal("0"));
                    Integer count = 0;
                    Map<String, BigDecimal> map1 = new HashMap<>();//总数
                    Map<String, BigDecimal> map2 = new HashMap<>();//左数
                    Map<String, BigDecimal> map3 = new HashMap<>();//右数
                    for (CuttingTask task : detail.getValue()) {
                        if (!map1.containsKey(task.getDid()))
                            map1.put(task.getDid(), task.getMomplannedquantity());
                        if (!map2.containsKey(task.getDid()))
                            map2.put(task.getDid(), task.getLeftqty());
                        if (!map3.containsKey(task.getDid()))
                            map3.put(task.getDid(), task.getRightqty());
                    }
                    if (!detail.getKey().split("\\+")[3].equals("null") && (!detail.getKey().split("\\+")[2].equals("null"))) {
                        for (int i = 0; i < 2; i++) {
                            Chamfer chamfer = new Chamfer();
                            chamfer.setPlanNumber(new BigDecimal("0"));
                            chamfer.setCompleteNumber(new BigDecimal("0"));

                            chamfer.setType("1");
                            chamfer.setPlanNumber(map1.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));

                            if (i == 0) {

                                chamfer.setCompleteNumber(map2.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                                chamfer.setLeftChamfer(detail.getKey().split("\\+")[2]);
                            }
                            if (i == 1) {
                                chamfer.setCompleteNumber(map3.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                                chamfer.setRightChamfer(detail.getKey().split("\\+")[3]);
                            }

                            chamfers.add(chamfer);
                        }
                    }
                    if (!detail.getKey().split("\\+")[2].equals("null") && (detail.getKey().split("\\+")[3].equals("null"))) {
                        Chamfer chamfer = new Chamfer();
                        chamfer.setType("0");
                        chamfer.setPlanNumber(new BigDecimal("0"));
                        chamfer.setCompleteNumber(new BigDecimal("0"));
                        chamfer.setPlanNumber(map1.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                        chamfer.setCompleteNumber(map2.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                        chamfer.setLeftChamfer(detail.getKey().split("\\+")[2]);
                        chamfers.add(chamfer);
                    } else {
                        Chamfer chamfer = new Chamfer();
                        chamfers.add(chamfer);
                    }

                    if (!detail.getKey().split("\\+")[3].equals("null") && (detail.getKey().split("\\+")[2].equals("null"))) {
                        Chamfer chamfer = new Chamfer();
                        chamfer.setType("0");
                        chamfer.setPlanNumber(new BigDecimal("0"));
                        chamfer.setCompleteNumber(new BigDecimal("0"));
                        chamfer.setPlanNumber(map1.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                        chamfer.setCompleteNumber(map3.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                        chamfer.setRightChamfer(detail.getKey().split("\\+")[3]);
                        chamfers.add(chamfer);
                    } else {
                        Chamfer chamfer = new Chamfer();
                        chamfers.add(chamfer);
                    }
                    List<Chamfer> chamferList = new ArrayList<>();
                    for (Chamfer chamfer : chamfers) {
                        if ("1".equals(cuttingVo.getStatus()) && chamfer.getPlanNumber() != null && chamfer.getCompleteNumber() != null && chamfer.getPlanNumber().compareTo(chamfer.getCompleteNumber()) == 0) {
                            cuttingTask.setMomplannedquantity(cuttingTask.getMomplannedquantity().add(chamfer.getPlanNumber() == null ? new BigDecimal("0") : chamfer.getPlanNumber()));
                            cuttingTask.setMomcompletedquantity(cuttingTask.getMomcompletedquantity().add(chamfer.getCompleteNumber() == null ? new BigDecimal("0") : chamfer.getCompleteNumber()));
                            chamferList.add(chamfer);
                        } else if ("0".equals(cuttingVo.getStatus()) && chamfer.getPlanNumber() != null && chamfer.getCompleteNumber() != null && chamfer.getPlanNumber().compareTo(chamfer.getCompleteNumber()) == 1) {
                            cuttingTask.setMomplannedquantity(cuttingTask.getMomplannedquantity().add(chamfer.getPlanNumber() == null ? new BigDecimal("0") : chamfer.getPlanNumber()));
                            cuttingTask.setMomcompletedquantity(cuttingTask.getMomcompletedquantity().add(chamfer.getCompleteNumber() == null ? new BigDecimal("0") : chamfer.getCompleteNumber()));
                            chamferList.add(chamfer);
                        } else if (("1".equals(cuttingVo.getStatus()) || "0".equals(cuttingVo.getStatus())) && chamfer.getPlanNumber() == null && chamfer.getCompleteNumber() == null) {
                            cuttingTask.setMomplannedquantity(cuttingTask.getMomplannedquantity().add(chamfer.getPlanNumber() == null ? new BigDecimal("0") : chamfer.getPlanNumber()));
                            cuttingTask.setMomcompletedquantity(cuttingTask.getMomcompletedquantity().add(chamfer.getCompleteNumber() == null ? new BigDecimal("0") : chamfer.getCompleteNumber()));
                            chamferList.add(chamfer);
                        }

                    }
                    cuttingTask.setChamfers(chamferList);
                    if (cuttingTask.getChamfers() != null && cuttingTask.getChamfers().size() > 1 && (cuttingTask.getChamfers().get(0).getPlanNumber() != null || cuttingTask.getChamfers().get(1).getPlanNumber() != null))
                        cuttingTaskList.add(cuttingTask);
                }
                List<CuttingTask> returnData = new ArrayList<>();
                if (cuttingVo.getStatus().equals("0")) {
                    returnData = cuttingTaskList.stream().filter(t -> (t.getMomplannedquantity().compareTo(t.getMomcompletedquantity() == null ? new BigDecimal("0") : t.getMomcompletedquantity())) == 1).collect(Collectors.toList());
                } else if (cuttingVo.getStatus().equals("1")) {
                    returnData = cuttingTaskList.stream().filter(t -> (t.getMomplannedquantity().compareTo(t.getMomcompletedquantity() == null ? new BigDecimal("0") : t.getMomcompletedquantity()) == 0)).collect(Collectors.toList());

                }
                JS.put("data", returnData);
            } else {
                JS.put("data", new ArrayList<>());
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getChamferDetailList(CuttingTaskVo cuttingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String sql = getChamferDetailListSql1;
            if (cuttingVo.getPartsdrawingnumbers() != null && !cuttingVo.getPartsdrawingnumbers().equals("")) {
                String[] partsdrawingnumbergroup = cuttingVo.getPartsdrawingnumbers().split("/");
                String partsdrawingnumbers = "";
                for (int i = 0; i < partsdrawingnumbergroup.length; i++) {
                    if (i < partsdrawingnumbergroup.length - 1) {
                        partsdrawingnumbers = partsdrawingnumbers + "'" + partsdrawingnumbergroup[i] + "',";
                    } else
                        partsdrawingnumbers = partsdrawingnumbers + "'" + partsdrawingnumbergroup[i] + "'";
                }
                sql = sql + " and dis.PARTSDRAWINGNUMBER in( " + partsdrawingnumbers + ")";//部件图号
            }
            if (cuttingVo.getJobnumber() != null && !cuttingVo.getJobnumber().equals("")) {
                sql = sql + " and dis.JOBNUMBER ='" + cuttingVo.getJobnumber() + "'";//工作号
            }
            if (cuttingVo.getMomlength() != null && !cuttingVo.getMomlength().equals("")) {
                sql = sql + " and lb.MOMLENGTH = '" + cuttingVo.getMomlength() + "'";//长度
            }
            List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, sql);//获取切割任务详情列表数据
            List<CuttingTaskDetail> cuttingTaskDetails = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {

                if (list.get(i).getPid().equals(cuttingVo.getPid())) {
                    if (list.get(i).getMomrightchamfer() != null)
                        cuttingVo.setMomrightchamfer(list.get(i).getMomrightchamfer());
                    CuttingTaskDetail cuttingTaskDetail = new CuttingTaskDetail();
                    cuttingTaskDetail.setMomplannedquantity(cuttingVo.getMomplannedquantitys());
                    cuttingTaskDetail.setMomcompletedquantity(cuttingVo.getMomcompletedquantitys());
                    cuttingTaskDetail.setMompipesection(list.get(i).getMomlength());
                    cuttingTaskDetails.add(cuttingTaskDetail);
                }

            }
            cuttingVo.setCuttingTaskDetails(cuttingTaskDetails);
            JS.put("data", cuttingVo);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //报工更新
    private void updateBgData(Connection conn, CuttingTask cuttingTask, String pid, String ilid, BigDecimal applicationsnumber, String fid, String workId, String pfid,String lineId) throws Exception {
        Date d = new Date(); //系统时间
//        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
//        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
//        if(cuttingTask==null||cuttingTask.getBid()==null) {
        String userId = "";
        String userName = "";
        if (StringUtils.isEmpty(workId)) {
            userName = new UserData().getUserData();
            userId = new UserData().getUserIDData();
        } else {
            userId = workId;
            CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, workId);
            userName = user.getWorkername();

        }
        String id = UUID.randomUUID().toString();
        //新增报工记录主表数据
        String reportingForWorkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
                "id," +
                "MOMDISPATCHORDER," +
                "MOMDISPATCHORDERDETAIL," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "MOMDATASTATE," +
                "MOMENDTIME," +
                "momby9," +
                "momqfid," +
                "MomProductionLine " +
                ")  values (?,?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?) ";
        Integer result4 = jdbcutils.update(conn, reportingForWorkMainSql,
                id,
                pid,
                ilid,
                applicationsnumber,
                userName,
                "0",
                fid,
                pfid,
                lineId);
        if (result4 == 0) {
            throw new RuntimeException("新增切法报工记录主表数据失败!");
        }

        //新增报工记录明细数据====================
        String mxid = UUID.randomUUID().toString();
        String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
                "PARENTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "MOMDATASTATE," +
                "MOMEMPLOYEEID) " +
                "values (?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
        Integer result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, id, applicationsnumber, userName, "0", userId);
        if (result5 == 0) {
            throw new RuntimeException("新增切法报工记录明细表数据失败！");
        }

//        }else {
//            //更新报工记录主表数据
//            String reportingForWorkMainSql = "update   DGMOMPTDGMOMGLSCZXBZBG set " +
//                    "MOMCOMPLETEDQUANTNO=MOMCOMPLETEDQUANTNO+?," +
//                    "MOMCREATEEDIT_LASTCHANGEDBY=?," +
//                    "MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
//                    "MOMENDTIME=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')" +
//                    " where id=? ";
//                   Integer result4 = jdbcutils.update(conn, reportingForWorkMainSql,
//                    applicationsnumber,
//                     new UserData().getUserData(),
//                     cuttingTask.getBid());
//            if (result4 == 0) {
//                throw new RuntimeException("新增切法报工记录主表数据失败!");
//            }
//            String mxid = UUID.randomUUID().toString();
//            //新增报工记录明细数据
//            String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
//                    "PARENTID," +
//                    "MOMCOMPLETEDQUANTNO," +
//                    "MOMCREATEEDIT_CREATEDBY," +
//                    "MOMCREATEEDIT_CREATEDON," +
//                    "MOMDATASTATE,) " +
//                    "values (?,?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?)";
//            Integer result5 = jdbcutils.update(conn, reportingForWorkDetailSql, mxid, cuttingTask.getBid(), applicationsnumber, new UserData().getUserData(), "0");
//            if (result5 == 0) {
//                throw new RuntimeException("新增切法报工记录明细表数据失败！");
//            }
//        }
    }

    //在制品库存更新
    private void updateZZPData(Connection conn, CuttingTask cuttingTask, CuttingTaskVo cuttingVo, BigDecimal applicationsnumber, String leftChamfer, String rightChamfer, String type) throws Exception {
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        //更新在制品表
        if (type.equals("0") || (type.equals("1") && !leftChamfer.equals("") && !rightChamfer.equals(""))) {
            String partsdrawingnumber = cuttingVo.getPartsdrawingnumber().replace("'", "");
            String selectQtySql = "select id,MOMNUMBER from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
                    "MOMDATASTATE='0' and " +
                    "MOMJOBNUMBER='" + cuttingVo.getJobnumber() + "' and " +
                    "MOMMATERIALQUALITY='" + cuttingVo.getSpecifications().split("/")[0] + "' and " +
                    "MOMSPECIFICATIONS='" + cuttingVo.getSpecifications().split("/")[1] + "' and " +
                    "MOMLENGTH='" + cuttingVo.getMomlength() + "' and " +
                    "MOMRELATEDPROCESSES='切管'";

            CuttingTask number = jdbcutils.getInstance(conn, CuttingTask.class, selectQtySql);
            if (number == null || number.getMomnumber() == null || number.getMomnumber().compareTo(applicationsnumber) == -1 || number.getId() == null) {
                throw new RuntimeException("在制品数量不足!");

            } else {
                String updateSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-" + applicationsnumber + "   where " +
                        "MOMJOBNUMBER='" + cuttingVo.getJobnumber() + "' and " +
                        "MOMDATASTATE='0' and " +
                        "MOMMATERIALQUALITY='" + cuttingVo.getSpecifications().split("/")[0] + "' and " +
                        " MOMSPECIFICATIONS='" + cuttingVo.getSpecifications().split("/")[1] + "' and " +
                        "MOMLENGTH=" + cuttingVo.getMomlength() + " and " +
                        "MOMRELATEDPROCESSES='切管'";
                Integer result2 = jdbcutils.update(conn, updateSql);
                if (result2 == 0) {
                    throw new RuntimeException("修改在制品数据失败！");
                }
                //倒角
                String selectDJSql = "select id,MOMNUMBER from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
                        "MOMDATASTATE='0' and " +
                        "MOMJOBNUMBER='" + cuttingVo.getJobnumber() + "' and " +
                        "MOMMATERIALQUALITY='" + cuttingVo.getSpecifications().split("/")[0] + "' and " +
                        "MOMSPECIFICATIONS='" + cuttingVo.getSpecifications().split("/")[1] + "' and " +
                        "MOMLENGTH='" + cuttingVo.getMomlength() + "' and " +
                        "MOMCOMPONENTDRAWINGNO='" + partsdrawingnumber + "' and " +
//                        "MOMPARTDRAWINGNUMBER ='" + cuttingVo.getComponentdrawingnumber().replace("\'", "") + "' and " +
                        "MOMRELATEDPROCESSES='倒角' ";
                String ppType = cuttingVo.getMomlength();
                if (leftChamfer != null && !leftChamfer.equals("")) {
                    selectDJSql = selectDJSql + " and MOMLEFTCHAMFER is not null";
                    ppType = leftChamfer + ppType;
                }
                if (rightChamfer != null && !rightChamfer.equals("")) {
                    selectDJSql = selectDJSql + " and MOMRIGHTCHAMFER is not null";
                    ppType = ppType + rightChamfer;
                }
                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, selectDJSql);
                if (cuttingTask1 == null || cuttingTask1.getId() == null) {

                    String insertSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
                            "ID, " +
                            "MOMCREATEEDIT_CREATEDBY," +
                            " MOMCREATEEDIT_CREATEDON," +
                            " MOMCREATEEDIT_LASTCHANGEDBY," +
                            " MOMCREATEEDIT_LASTCHANGEDON," +
                            " MOMDATASTATE," +
                            "MOMJOBNUMBER," +
                            "MOMLENGTH," +
                            "MOMNUMBER," +
                            "MOMRELATEDPROCESSES," +
                            "MOMMATERIALTYPE," +
                            "MOMMATERIALQUALITY," +
                            "MOMSPECIFICATIONS," +
                            "MOMLEFTCHAMFER," +
                            "MOMRIGHTCHAMFER," +
                            "MOMCOMPONENTDRAWINGNO," +
//                            "MOMPARTDRAWINGNUMBER," +
                            "momby10)" +
                            "values(?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?,?,?,?,?)";

                    Integer result3 = jdbcutils.update(conn, insertSql, UUID.randomUUID().toString(), new UserData().getUserData(), new UserData().getUserData(), cuttingVo.getJobnumber(), cuttingVo.getMomlength(), applicationsnumber, "倒角", "1", cuttingVo.getSpecifications().split("/")[0], cuttingVo.getSpecifications().split("/")[1], leftChamfer, rightChamfer, partsdrawingnumber,
//                            cuttingVo.getComponentdrawingnumber().replace("\'", ""),
                            ppType);
                    if (result3 == 0) {
                        throw new RuntimeException("新增在制品数据失败！");
                    }
                } else {

                    String updateSql1 = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                            " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                            " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                            "MOMNUMBER=MOMNUMBER+?" +
                            "where id=?";
                    Integer result3 = jdbcutils.update(conn, updateSql1, new UserData().getUserData(), applicationsnumber, cuttingTask1.getId());
                    if (result3 == 0) {
                        throw new RuntimeException("修改在制品数据失败！");
                    }
                }

            }
        } else if (type.equals("1") && ((!leftChamfer.equals("") && rightChamfer.equals("")) || (leftChamfer.equals("") && !rightChamfer.equals("")))) {
            String selectPFmxSql = "select   MOMLEFTCHAMFER momleftchamfer,  " +
                    " MOMRIGHTCHAMFER momrightchamfer  from DGMOMPTDGMOMGLLXPLDJXXB where id=?";
            CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, selectPFmxSql, cuttingTask.getMid());
            String partsdrawingnumber = cuttingVo.getPartsdrawingnumber().replace("'", "");
            String selectDJDSql = "select id,MOMNUMBER from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
                    "MOMDATASTATE='0' and " +
                    "MOMJOBNUMBER='" + cuttingVo.getJobnumber() + "' and " +
                    "MOMMATERIALQUALITY='" + cuttingVo.getSpecifications().split("/")[0] + "' and " +
                    "MOMSPECIFICATIONS='" + cuttingVo.getSpecifications().split("/")[1] + "' and " +
                    "MOMLENGTH='" + cuttingVo.getMomlength() + "' and " +
                    "MOMCOMPONENTDRAWINGNO='" + partsdrawingnumber + "' and " +
//                    "MOMPARTDRAWINGNUMBER ='" + cuttingVo.getComponentdrawingnumber().replace("\'", "") + "' and " +
                    "MOMRELATEDPROCESSES='倒角'";
            if ((StringUtils.isNotEmpty(rightChamfer))) {
                selectDJDSql = selectDJDSql + " and MOMRIGHTCHAMFER ='" + cuttingTask1.getMomrightchamfer() + "'";
            } else if (StringUtils.isNotEmpty(leftChamfer)) {
                selectDJDSql = selectDJDSql + " and MOMLEFTCHAMFER ='" + cuttingTask1.getMomleftchamfer() + "'";
            }
            String ppType = leftChamfer + cuttingVo.getMomlength() + rightChamfer;
            CuttingTask task = jdbcutils.getInstance(conn, CuttingTask.class, selectDJDSql);
            String deQtySql = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                    " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                    " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                    "MOMNUMBER=MOMNUMBER-?" +
                    "where id=?";
            Integer result3 = jdbcutils.update(conn, deQtySql, new UserData().getUserData(), applicationsnumber, task.getId());
            if (result3 == 0) {
                throw new RuntimeException("更新在制品数据失败!");
            }
            //倒角
            String selectDJSql = "select id,MOMNUMBER from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
                    "MOMDATASTATE='0' and " +
                    "MOMJOBNUMBER='" + cuttingVo.getJobnumber() + "' and " +
                    "MOMMATERIALQUALITY='" + cuttingVo.getSpecifications().split("/")[0] + "' and " +
                    "MOMSPECIFICATIONS='" + cuttingVo.getSpecifications().split("/")[1] + "' and " +
                    "MOMLENGTH='" + cuttingVo.getMomlength() + "' and " +
                    "MOMCOMPONENTDRAWINGNO='" + partsdrawingnumber + "' and " +
//                    "MOMPARTDRAWINGNUMBER ='" + cuttingVo.getComponentdrawingnumber().replace("\'", "") + "' and " +
                    "MOMRELATEDPROCESSES='倒角'";

            selectDJSql = selectDJSql + " and MOMRIGHTCHAMFER ='" + cuttingTask1.getMomrightchamfer() + "'";
            rightChamfer = cuttingTask1.getMomrightchamfer();

            selectDJSql = selectDJSql + " and MOMLEFTCHAMFER ='" + cuttingTask1.getMomleftchamfer() + "'";
            leftChamfer = cuttingTask1.getMomleftchamfer();

            CuttingTask cuttingTask2 = jdbcutils.getInstance(conn, CuttingTask.class, selectDJSql);
            if (cuttingTask2 == null || cuttingTask2.getId() == null) {
                if (leftChamfer.equals("")) {
                }
                String insertSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
                        "ID, " +
                        "MOMCREATEEDIT_CREATEDBY," +
                        " MOMCREATEEDIT_CREATEDON," +
                        " MOMCREATEEDIT_LASTCHANGEDBY," +
                        " MOMCREATEEDIT_LASTCHANGEDON," +
                        " MOMDATASTATE," +
                        "MOMJOBNUMBER," +
                        "MOMLENGTH," +
                        "MOMNUMBER," +
                        "MOMRELATEDPROCESSES," +
                        "MOMMATERIALTYPE," +
                        "MOMMATERIALQUALITY," +
                        "MOMSPECIFICATIONS," +
                        "MOMCOMPONENTDRAWINGNO," +
                        "MOMLEFTCHAMFER," +
                        "MOMRIGHTCHAMFER," +
//                        "MOMPARTDRAWINGNUMBER," +
                        "momby10" +
                        ")" +
                        "values(?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?,?,?,?,?)";
                Integer result4 = jdbcutils.update(conn, insertSql, UUID.randomUUID().toString(), new UserData().getUserData(), new UserData().getUserData(), cuttingVo.getJobnumber(), cuttingVo.getMomlength(), applicationsnumber, "倒角", "1", cuttingVo.getSpecifications().split("/")[0], cuttingVo.getSpecifications().split("/")[1], partsdrawingnumber, leftChamfer, rightChamfer,
//                        cuttingVo.getComponentdrawingnumber().replace("\'", ""),
                        ppType);
                if (result4 == 0) {
                    throw new RuntimeException("新增在制品数据失败！");
                }
            } else {

                String updateSql1 = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
                        " MOMCREATEEDIT_LASTCHANGEDBY=?," +
                        " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF')," +
                        "MOMNUMBER=MOMNUMBER+?" +
                        "where id=?";
                Integer result4 = jdbcutils.update(conn, updateSql1, new UserData().getUserData(), applicationsnumber, cuttingTask2.getId());
                if (result4 == 0) {
                    throw new RuntimeException("修改在制品数据失败！");
                }

            }
        }
    }

    //更新
    private void update(Connection conn, CuttingTaskVo cuttingVo, BigDecimal applicationsnumber) throws Exception {
//        if (applicationsnumber.compareTo(new BigDecimal("0"))==0){
//            throw new RuntimeException("报工数不能为零!");
//        }
//        if(cuttingVo.getChamfers().size()==1) {
//            if (cuttingVo.getChamfers().get(0).getPlanNumber().subtract(cuttingVo.getChamfers().get(0).getCompleteNumber()).compareTo(applicationsnumber) == 0 ||
//                    cuttingVo.getChamfers().get(0).getPlanNumber().subtract(cuttingVo.getChamfers().get(0).getCompleteNumber()).compareTo(applicationsnumber) == 1) {
//                //修改零件订单分批订单数据
//                Integer result = jdbcutils.update(conn, updateBLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "2", cuttingVo.getChamfers().get(0).getRid());
//                Integer result1 = jdbcutils.update(conn, updateLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "2", cuttingVo.getChamfers().get(0).getCid());
//                //更新派工单
//                Integer result6 = jdbcutils.update(conn, updateDisSql, cuttingVo.getApplicationsnumber(), cuttingVo.getChamfers().get(0).getDid());
//                //更新派工单明细
//                Integer result7 = jdbcutils.update(conn, updateDisDetail, cuttingVo.getApplicationsnumber(), cuttingVo.getChamfers().get(0).getIlid());
//                //更新报工记录
//                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, cuttingVo.getChamfers().get(0).getDid(), cuttingVo.getChamfers().get(0).getIlid());
//                updateBgData(conn, cuttingTask1, cuttingVo.getChamfers().get(0).getDid(), cuttingVo.getChamfers().get(0).getIlid(), applicationsnumber);
//                if (result == 0 || result1 == 0 || result6 == 0 || result7 == 0) {
//                    throw new RuntimeException("报工失败！");
//                }
//            } else if (cuttingVo.getChamfers().get(0).getPlanNumber().subtract(cuttingVo.getChamfers().get(0).getCompleteNumber()).compareTo(applicationsnumber) == -1) {
//                //修改零件订单分批订单数据
//                Integer result = jdbcutils.update(conn, updateBLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "1", cuttingVo.getChamfers().get(0).getRid());
//                Integer result1 = jdbcutils.update(conn, updateLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "1", cuttingVo.getChamfers().get(0).getCid());
//                //更新派工单
//                Integer result6 = jdbcutils.update(conn, updateDisSql, cuttingVo.getApplicationsnumber(), cuttingVo.getChamfers().get(0).getDid());
//                //更新派工单明细
//                Integer result7 = jdbcutils.update(conn, updateDisDetail, cuttingVo.getApplicationsnumber(), cuttingVo.getChamfers().get(0).getIlid());
//                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, cuttingVo.getChamfers().get(0).getDid(), cuttingVo.getChamfers().get(0).getIlid());
//                updateBgData(conn, cuttingTask1, cuttingVo.getChamfers().get(0).getDid(), cuttingVo.getChamfers().get(0).getIlid(), applicationsnumber);
//                if (result == 0 || result1 == 0 || result6 == 0 || result7 == 0) {
//                    throw new RuntimeException("报工失败！");
//                }
//                //更新派工单以及明细状态
//                Integer result8=jdbcutils.update(conn,updateDisSql1,cuttingVo.getChamfers().get(0).getDid());
//                Integer result9=jdbcutils.update(conn,updateDisDetail1,cuttingVo.getChamfers().get(0).getIlid());
//            }
//            }else if(cuttingVo.getChamfers().size()>1){
//            Integer result=0;
//            Integer result1=0;
//            if (cuttingVo.getChamfers().get(0).getPlanNumber().subtract(cuttingVo.getChamfers().get(0).getCompleteNumber()).compareTo(applicationsnumber) == 0 ||
//                    cuttingVo.getChamfers().get(0).getPlanNumber().subtract(cuttingVo.getChamfers().get(0).getCompleteNumber()).compareTo(applicationsnumber) == 1) {
//                //修改零件订单分批订单数据
//                result = jdbcutils.update(conn, updateBLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "2", cuttingVo.getChamfers().get(0).getRid());
//                result1 = jdbcutils.update(conn, updateLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "2", cuttingVo.getChamfers().get(0).getCid());
//
//            }else if (cuttingVo.getChamfers().get(0).getPlanNumber().subtract(cuttingVo.getChamfers().get(0).getCompleteNumber()).compareTo(applicationsnumber) == -1) {
//                //修改零件订单分批订单数据
//                result = jdbcutils.update(conn, updateBLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "1", cuttingVo.getChamfers().get(0).getRid());
//                result1 = jdbcutils.update(conn, updateLJSql, new BigDecimal(cuttingVo.getApplicationsnumber()), "1", cuttingVo.getChamfers().get(0).getCid());
//            }
//            for (int i=0;i<cuttingVo.getChamfers().size();i++){
//                //更新派工单
//                Integer result6 = jdbcutils.update(conn, updateDisSql, cuttingVo.getApplicationsnumber(), cuttingVo.getChamfers().get(i).getDid());
//                //更新派工单明细
//                Integer result7 = jdbcutils.update(conn, updateDisDetail, cuttingVo.getApplicationsnumber(), cuttingVo.getChamfers().get(i).getIlid());
//                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, cuttingVo.getChamfers().get(i).getDid(),cuttingVo.getChamfers().get(i).getIlid());
//                updateBgData(conn, cuttingTask1, cuttingVo.getChamfers().get(i).getDid(), cuttingVo.getChamfers().get(i).getIlid(), applicationsnumber);
//                if (result == 0 || result1 == 0 || result6 == 0 || result7 == 0) {
//                    throw new RuntimeException("报工失败！");
//                }
//                //更新派工单以及明细状态
//                Integer result8=jdbcutils.update(conn,updateDisSql1,cuttingVo.getChamfers().get(i).getDid());
//                Integer result9=jdbcutils.update(conn,updateDisDetail1,cuttingVo.getChamfers().get(i).getIlid());
//            }
        //       }


    }

    private BigDecimal updatePFMX(Connection conn, CuttingTask cuttingTask, BigDecimal total, Chamfer chamfer) throws Exception {
        Integer result = 0;
        if (cuttingTask.getQty().compareTo(cuttingTask.getLeftqty()) == 1 || cuttingTask.getQty().compareTo(cuttingTask.getRightqty()) == 1) {
            if (cuttingTask.getMomleftchamfer() != null && cuttingTask.getMomrightchamfer() == null) {
                StringBuilder updateSql = new StringBuilder("update DGMOMPTDGMOMGLLXPLDJXXB set momby1=to_number(nvl(momby1,0))+?,momby2=to_number(nvl(momby2,0))+? where id=?");
                if (cuttingTask.getQty().subtract(cuttingTask.getLeftqty()).compareTo(total) == 1) {
                    result = jdbcutils.update(conn, updateSql.toString(), total, total, cuttingTask.getMid());
                    total = new BigDecimal("0");
                } else {
                    result = jdbcutils.update(conn, updateSql.toString(), cuttingTask.getQty().subtract(cuttingTask.getLeftqty()), cuttingTask.getQty().subtract(cuttingTask.getLeftqty()), cuttingTask.getMid());
                    total = total.subtract(cuttingTask.getQty().subtract(cuttingTask.getLeftqty()));
                }
            } else if (cuttingTask.getMomleftchamfer() == null && cuttingTask.getMomrightchamfer() != null) {
                StringBuilder updateSql = new StringBuilder("update DGMOMPTDGMOMGLLXPLDJXXB set momby2=to_number(nvl(momby2,0))+?,momby1=to_number(nvl(momby1,0))+? where id=?");
                if (cuttingTask.getQty().subtract(cuttingTask.getRightqty()).compareTo(total) == 1) {
                    result = jdbcutils.update(conn, updateSql.toString(), total, total, cuttingTask.getMid());
                    total = new BigDecimal("0");
                } else {
                    result = jdbcutils.update(conn, updateSql.toString(), cuttingTask.getQty().subtract(cuttingTask.getRightqty()), cuttingTask.getQty().subtract(cuttingTask.getRightqty()), cuttingTask.getMid());
                    total = total.subtract(cuttingTask.getQty().subtract(cuttingTask.getRightqty()));
                }
            } else if (cuttingTask.getMomleftchamfer() != null && cuttingTask.getMomrightchamfer() != null) {
                if (chamfer.getLeftChamfer() != null) {
                    StringBuilder updateSql = new StringBuilder("update DGMOMPTDGMOMGLLXPLDJXXB set momby1=to_number(nvl(momby1,0))+? where id=?");
                    if (cuttingTask.getQty().subtract(cuttingTask.getLeftqty()).compareTo(total) == 1) {
                        result = jdbcutils.update(conn, updateSql.toString(), total, cuttingTask.getMid());
                        total = new BigDecimal("0");
                    } else {
                        result = jdbcutils.update(conn, updateSql.toString(), cuttingTask.getQty().subtract(cuttingTask.getLeftqty()), cuttingTask.getMid());
                        total = total.subtract(cuttingTask.getQty().subtract(cuttingTask.getLeftqty()));
                    }
                } else if (chamfer.getRightChamfer() != null) {
                    StringBuilder updateSql = new StringBuilder("update DGMOMPTDGMOMGLLXPLDJXXB set momby2=to_number(nvl(momby2,0))+? where id=?");
                    if (cuttingTask.getQty().subtract(cuttingTask.getRightqty()).compareTo(total) == 1) {
                        result = jdbcutils.update(conn, updateSql.toString(), total, cuttingTask.getMid());
                        total = new BigDecimal("0");
                    } else {
                        result = jdbcutils.update(conn, updateSql.toString(), cuttingTask.getQty().subtract(cuttingTask.getRightqty()), cuttingTask.getMid());
                        total = total.subtract(cuttingTask.getQty().subtract(cuttingTask.getRightqty()));
                    }
                }
            }
        }
        if (result == 0) {
            throw new RuntimeException("报工失败!");
        }
        return total;
    }

    private String getComps(String[] t) {
        String compStr = "";
        for (int i = 0; i < t.length; i++) {
            if (t[i] != null && !"".equals(t[i])) {
                if (i < t.length - 1) {
                    compStr += "'" + t[i] + "',";
                } else if (i == t.length - 1) {
                    compStr += "'" + t[i] + "'";
                }
            }
        }
        return compStr;
    }

    @Override
    public JSONObject reportingForWorkD(CuttingTaskVo cuttingVo) {

        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("倒角报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Date d = new Date(); //系统时间
            long time = d.getTime();
            Timestamp timestamp = new Timestamp(time);
            String specifications = cuttingVo.getSpecifications();
//            specifications=specifications.replace("×","*");
//            specifications=specifications.replace("φ","");
            StringBuilder sql = new StringBuilder(getQFMXDataSql1);
            sql.append(" AND xx.MomBlankingLength='" + cuttingVo.getMomlength() + "' " +
//                    " AND xx.MOMCOMPDRAWINGNO in (" + getComps(cuttingVo.getComponentdrawingnumber().split(",")) + ")" +
                    " AND gl.MOMPARTSDRAWINGNUMBER in (" + cuttingVo.getPartsdrawingnumber() + ")" +
                    " AND xx.MomSpecification='" + specifications.split("/")[1] + "' " +
                    " AND xx.MomMaterial = '" + specifications.split("/")[0] + "' " +
                    " AND gl.MOMJOBNUMBER='" + cuttingVo.getJobnumber() + "'");

            StringBuilder sql1 = new StringBuilder("SELECT " +
                    " dis.id did," +
                    " il.id ilid," +
                    " dis.qty momplannedquantity," +
                    " dis.FINISHEDNUM momcompletedquantity  " +
                    " FROM " +
                    " DGMOMPTCOMPONENTORDER er, " +
                    " DGMOMPTCOMPONENTBATCHORDER bat," +
                    " DGMOMPTDISPATCHORDER dis," +
                    "DGMOMPTDISPATCHORDERDETAIL il  " +
                    "WHERE " +
                    " bat.COMPONENTORDERID = er.id" +
                    " and dis.BATCHCOMPONENTORDERID=bat.id" +
                    " and  dis.id=il.DISPATCHORDERID ");
            sql1.append(" AND er.JOBNUMBER='" + cuttingVo.getJobnumber() + "'" +
                    " AND er.PARTSDRAWINGNUMBER in (" + cuttingVo.getPartsdrawingnumber() + ")" +
//                    " AND er.COMPONENTDRAWINGNUMBER in (" + getComps(cuttingVo.getComponentdrawingnumber().split(",")) + ")" +
                    " AND nvl(bat.MERGELENGTH,bat.LENGTHNUM)='" + cuttingVo.getMomlength() + "'");

            BigDecimal compQty = new BigDecimal("0");
            for (int i = 0; i < cuttingVo.getChamfers().size(); i++) {

                BigDecimal total = new BigDecimal(cuttingVo.getApplicationsnumber());//更新派工单数量变量

                compQty.add(total);
                if (cuttingVo.getChamfers().get(i).getLeftChamfer() != null) {
                    String zSql = sql1 + "  and dis.processname like'%左倒角'";
                    List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, zSql);
                    if (list.size() == 0)
                        throw new RuntimeException("未找到派工单数据!");
                    for (int j = 0; j < list.size(); j++) {
                        Integer result2;
                        Integer result3;
                        if (total.compareTo(new BigDecimal("0")) == 1) {
                            if (list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()).compareTo(total) == 1) {
                                //派工单新增报工人统计===================================================
                                CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, StringUtils.isNotEmpty(cuttingVo.getWorkerId()) ? cuttingVo.getWorkerId() : new UserData().getUserIDData());
                                String userName = user.getWorkername();
                                updateDisPUsers(conn, list.get(j).getDid(), UserData.getNowTimeFormat(), userName);

                                result2 = jdbcutils.update(conn, updateDisSql, total, list.get(j).getDid());
                                //更新派工单明细
                                result3 = jdbcutils.update(conn, updateDisDetail, total, list.get(j).getIlid());
                                //更新报工记录
                                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, list.get(j).getDid(), list.get(j).getIlid());
                                updateBgData(conn, cuttingTask1, list.get(j).getDid(), list.get(j).getIlid(), total, "", cuttingVo.getWorkerId(), "",cuttingVo.getLineId());

                                total = new BigDecimal("0");
                            } else {
                                //派工单新增报工人统计===================================================
                                CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, StringUtils.isNotEmpty(cuttingVo.getWorkerId()) ? cuttingVo.getWorkerId() : new UserData().getUserIDData());
                                String userName = user.getWorkername();
                                updateDisPUsers(conn, list.get(j).getDid(), UserData.getNowTimeFormat(), userName);

                                //更新派工单
                                result2 = jdbcutils.update(conn, updateDisSql, list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()), list.get(j).getDid());
//                                //质检
//                                new GenerateQcTaskServiceImpl().generateNormalQcTask(list.get(j).getPid());
                                //更新派工单明细
                                result3 = jdbcutils.update(conn, updateDisDetail, list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()), list.get(j).getIlid());
                                //更新报工记录
                                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, list.get(j).getDid(), list.get(j).getIlid());
                                updateBgData(conn, cuttingTask1, list.get(j).getDid(), list.get(j).getIlid(), list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()), "", cuttingVo.getWorkerId(), "",cuttingVo.getLineId());

                                total = total.subtract(list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()));
                            }
                            if (result2 == 0 || result3 == 0) {
                                throw new RuntimeException("更新报工记录失败!");
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (cuttingVo.getChamfers().get(i).getRightChamfer() != null) {
                    String ySql = sql1 + "  and dis.processname like'%右倒角'";
                    List<CuttingTask> list = jdbcutils.getForList(conn, CuttingTask.class, ySql);
                    if (list.size() == 0)
                        throw new RuntimeException("未找到派工单数据!");
                    for (int j = 0; j < list.size(); j++) {
                        Integer result2;
                        Integer result3;
                        if (total.compareTo(new BigDecimal("0")) == 1) {
                            if (list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()).compareTo(total) == 1) {
                                // 派工单新增报工人统计===================================================
                                CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, StringUtils.isNotEmpty(cuttingVo.getWorkerId()) ? cuttingVo.getWorkerId() : new UserData().getUserIDData());
                                String userName = user.getWorkername();
                                updateDisPUsers(conn, list.get(j).getDid(), UserData.getNowTimeFormat(), userName);
                                result2 = jdbcutils.update(conn, updateDisSql, total, list.get(j).getDid());
                                //更新派工单明细
                                result3 = jdbcutils.update(conn, updateDisDetail, total, list.get(j).getIlid());
                                //更新报工记录
                                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, list.get(j).getDid(), list.get(j).getIlid());
                                updateBgData(conn, cuttingTask1, list.get(j).getDid(), list.get(j).getIlid(), total, "", cuttingVo.getWorkerId(), "",cuttingVo.getLineId());
//
                                total = new BigDecimal("0");
                            } else {
                                //派工单新增报工人统计===================================================
                                CuttingTaskVo user = jdbcutils.getInstance(conn, CuttingTaskVo.class, getUserNameById, StringUtils.isNotEmpty(cuttingVo.getWorkerId()) ? cuttingVo.getWorkerId() : new UserData().getUserIDData());
                                String userName = user.getWorkername();
                                updateDisPUsers(conn, list.get(j).getDid(), UserData.getNowTimeFormat(), userName);

                                result2 = jdbcutils.update(conn, updateDisSql, list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()), list.get(j).getDid());
                                //更新派工单明细
                                result3 = jdbcutils.update(conn, updateDisDetail, list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()), list.get(j).getIlid());
                                //更新报工记录
                                CuttingTask cuttingTask1 = jdbcutils.getInstance(conn, CuttingTask.class, SelectBGSql, list.get(j).getDid(), list.get(j).getIlid());
                                updateBgData(conn, cuttingTask1, list.get(j).getDid(), list.get(j).getIlid(), list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()), "", cuttingVo.getWorkerId(), "",cuttingVo.getLineId());
                                total = total.subtract(list.get(j).getMomplannedquantity().subtract(list.get(j).getMomcompletedquantity()));
                            }
                            if (result2 == 0 || result3 == 0) {
                                throw new RuntimeException("更新报工记录失败!");
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
            //更新备料计划表
            Integer result0 = jdbcutils.update(conn, updateBLJHSql, compQty, new UserData().getUserData(), timestamp.toString(), cuttingVo.getId());
            if (result0 == 0) {
                throw new RuntimeException("更新备料计划表数据失败！");
            }

            for (int i = 0; i < cuttingVo.getChamfers().size(); i++) {
                if (cuttingVo.getChamfers().get(i).getLeftChamfer() != null && cuttingVo.getChamfers().get(i).getType().equals("0")) {
                    sql.append(" AND xx.MOMLEFTCHAMFER is not null ");
                } else if (cuttingVo.getChamfers().get(i).getRightChamfer() != null && cuttingVo.getChamfers().get(i).getType().equals("0")) {
                    sql.append(" AND xx.MOMRIGHTCHAMFER is not null ");
                } else if (cuttingVo.getChamfers().get(i).getType().equals("1")) {
                    sql.append(" AND xx.MOMLEFTCHAMFER is not null ");
                    sql.append(" AND xx.MOMRIGHTCHAMFER is not null ");
                    break;
                }
            }
            sql.append("AND ( to_number(nvl(xx.momby1,0)) < xx.MOMNUMBER  OR to_number(nvl(xx.momby2,0)) < xx.MOMNUMBER  )");
            List<CuttingTask> cuttingTaskList = jdbcutils.getForList(conn, CuttingTask.class, sql.toString());
            for (int i = 0; i < cuttingVo.getChamfers().size(); i++) {
                BigDecimal total1 = new BigDecimal(cuttingVo.getApplicationsnumber());//更新切法数据变量
                if (cuttingTaskList.size() == 0)
                    throw new RuntimeException("未找到拼法数据!");
                for (int j = 0; j < cuttingTaskList.size(); j++) {

                    if (cuttingVo.getChamfers().get(i).getType().equals("0") && total1.compareTo(new BigDecimal("0")) == 1) {
                        total1 = updatePFMX(conn, cuttingTaskList.get(j), total1, cuttingVo.getChamfers().get(i));

                    } else if (cuttingVo.getChamfers().get(i).getType().equals("1") && total1.compareTo(new BigDecimal("0")) == 1) {
                        if (cuttingTaskList.get(j).getMomleftchamfer() != null && cuttingTaskList.get(j).getMomrightchamfer() != null) {
                            total1 = updatePFMX(conn, cuttingTaskList.get(j), total1, cuttingVo.getChamfers().get(i));
                        }
                    }

                }
            }
            BigDecimal applicationsnumber = new BigDecimal(cuttingVo.getApplicationsnumber());
            String leftChamfer = "";
            String rightChamfer = "";
            //update(conn,cuttingVo,applicationsnumber);
            if (cuttingVo.getChamfers().size() == 1 && cuttingVo.getChamfers().get(0).getLeftChamfer() != null) {
                leftChamfer = cuttingVo.getChamfers().get(0).getLeftChamfer();
            } else if (cuttingVo.getChamfers().size() == 1 && cuttingVo.getChamfers().get(0).getRightChamfer() != null) {
                rightChamfer = cuttingVo.getChamfers().get(0).getRightChamfer();
            } else if (cuttingVo.getChamfers().size() > 1) {
                leftChamfer = cuttingVo.getChamfers().get(0).getLeftChamfer();
                rightChamfer = cuttingVo.getChamfers().get(1).getRightChamfer();
            }
            //更新在制品数据
            if (cuttingTaskList != null && cuttingTaskList.size() > 0)
                updateZZPData(conn, cuttingTaskList.get(0), cuttingVo, applicationsnumber, leftChamfer, rightChamfer, cuttingVo.getChamfers().get(0).getType());

            JS.put("data", "报工完成！");
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            LogUtil.error("倒角报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject autoMaterialReport(ReportWorksVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "自动备料线报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo.getReportWorks() == null || vo.getReportWorks().size() == 0) {
                throw new RuntimeException("ReportWorks不能为空!");
            }
            for (int i = 0; i < vo.getReportWorks().size(); i++) {
                if (StringUtils.isEmpty(vo.getReportWorks().get(i).getPlan_task_id()))
                    throw new RuntimeException("数组下标[" + i + "]的" + "参数plan_task_id为空!");
//                if (StringUtils.isEmpty(vo.getReportWorks().get(i).getTaskID()))
//                    throw new RuntimeException("数组下标[" + i + "]的" + "参数TaskID为空!");
//                if (StringUtils.isEmpty(vo.getReportWorks().get(i).getOrderID()))
//                    throw new RuntimeException("数组下标[" + i + "]的" + "参数OrderID为空!");
                if (vo.getReportWorks().get(i).getNUM() == null)
                    throw new RuntimeException("数组下标[" + i + "]的" + "参数NUM为空!");
                if (vo.getReportWorks().get(i).getCompletedType() == null)
                    throw new RuntimeException("数组下标[" + i + "]的" + "参数CompletedType为空!");
//                if (StringUtils.isEmpty(vo.getReportWorks().get(i).getTeamPlanID()))
//                    throw new RuntimeException("数组下标[" + i + "]的" + "参数TeamPlanID为空!");
                if (StringUtils.isEmpty(vo.getReportWorks().get(i).getWorkers()))
                    throw new RuntimeException("数组下标[" + i + "]的" + "参数Workers为空!");
                if (StringUtils.isEmpty(vo.getReportWorks().get(i).getEndDT()))
                    throw new RuntimeException("数组下标[" + i + "]的" + "参数EndDT为空!");

                Integer repQty = vo.getReportWorks().get(i).getNUM();
                if (vo.getReportWorks().get(i).getCompletedType() == 1) {

                    for (String s : (vo.getReportWorks().get(i).getPlan_task_id().contains(",") ? vo.getReportWorks().get(i).getPlan_task_id().split(",") : new String[]{vo.getReportWorks().get(i).getPlan_task_id()})) {
                        if (repQty > 0) {
                            CuttingTaskVo cuttingTaskVo = new CuttingTaskVo();
                            cuttingTaskVo.setFid(s);
                            StringBuilder sql = new StringBuilder(getCuttingTaskListSqlZD);
                            sql.append(" and fb.id=?");
                            CuttingTask task = jdbcutils.getInstance(conn, CuttingTask.class, sql.toString(), s);//获取切割任务列表数据
                            if(task==null||task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).intValue()==0)
                                throw new RuntimeException("报工数量超出计划数!");
                            if (task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).intValue() > repQty) {
                                cuttingTaskVo.setApplicationsnumber(repQty.toString());
                                repQty = 0;
                            } else {
                                cuttingTaskVo.setApplicationsnumber(task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).toString());
                                repQty -= task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).intValue();
                            }
                            cuttingTaskVo.setMomlength(task.getMomlength());
                            cuttingTaskVo.setSpecifications(task.getSpecifications());
                            cuttingTaskVo.setMomplannedquantity(task.getMomplannedquantity());
                            cuttingTaskVo.setMomplannedquantitys(task.getMomplannedquantity());
                            cuttingTaskVo.setMomcompletedquantity(task.getMomcompletedquantity());
                            cuttingTaskVo.setMomcompletedquantitys(task.getMomcompletedquantitys());
                            cuttingTaskVo.setPipscreen(task.getPipscreen());
                            cuttingTaskVo.setId(task.getId());
                            StringBuilder jobNumberSql = new StringBuilder(getJobNumberSql);
                            CuttingTask cuttingTask = jdbcutils.getInstance(conn, CuttingTask.class, jobNumberSql.toString(), cuttingTaskVo.getId());
                            cuttingTaskVo.setJobnumber(cuttingTask.getJobnumber());
                            cuttingTaskVo.setWorkerId(vo.getReportWorks().get(i).getWorkers());
                            cuttingTaskVo.setLineId(vo.getReportWorks().get(i).getLine_id());
                            JSONObject data = reportingForWork(cuttingTaskVo);
                            if ((Integer) data.get("status") != 200) {
                                throw new RuntimeException("报工失败!" + data.get("info"));
                            }
                        }
                    }
                } else if (vo.getReportWorks().get(i).getCompletedType() != 1) {
                    getChamferDataZD(conn, vo.getReportWorks().get(i), vo.getReportWorks().get(i).getCompletedType());
                }
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            log.error(e.getLocalizedMessage());
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject materialStatistics() {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询备料统计数据开始");
            List<MaterialStatistics> list = jdbcutils.getForList(conn, MaterialStatistics.class, queryMaterialStatisticsSql);
            log.info("查询备料数据为:{}",list);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询备料统计数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询备料统计数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    private void getChamferDataZD(Connection conn, ReportWorks reportWorks, Integer type) throws Exception {
        if(StringUtils.isEmpty(reportWorks.getOrderID()))
            throw new RuntimeException("参数orderID不能为空");
        Integer repQty = reportWorks.getNUM();
        String sql = getLengthDataSql;
        sql += "WHERE IL.ID in( " + StringUtils.conversionDataForIn(reportWorks.getOrderID()) + ")";
        List<CuttingTask> allLength = jdbcutils.getForList(conn, CuttingTask.class, sql);
        Map<String, Long> countMap = allLength.stream().collect(Collectors.groupingBy(CuttingTask::getMomlength, Collectors.counting()));
        if (countMap.size() > 1)
            throw new RuntimeException("多次报工长度不相同!");
        for (String orderId :
                reportWorks.getOrderID().contains(",") ? reportWorks.getOrderID().split(",") : new String[]{reportWorks.getOrderID()}) {
            CuttingTaskVo vo = new CuttingTaskVo();
            log.info(">>>>>>>>>>派工单明细id:" + orderId + "开始倒角报工");
            CuttingTask task = jdbcutils.getInstance(conn, CuttingTask.class, getAutoDataSql, orderId);
            CuttingTask jobAndPartNos = jdbcutils.getInstance(conn, CuttingTask.class, jobAndPartNosSql, reportWorks.getPlan_task_id().contains(",") ? reportWorks.getPlan_task_id().split(",")[0] : reportWorks.getPlan_task_id());
            if (task == null)
                throw new RuntimeException("未找到派工单明细数据!");
            if (task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).intValue() > repQty) {
                vo.setApplicationsnumber(repQty.toString());
                repQty = 0;
            } else {
                vo.setApplicationsnumber(task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).toString());
                repQty -= task.getMomplannedquantity().subtract(task.getMomcompletedquantity()).intValue();
            }
            vo.setJobnumber(jobAndPartNos.getJobnumber());
            vo.setId(task.getId());
            vo.setPartsdrawingnumber(StringUtils.conversionDataForIn(jobAndPartNos.getPartsdrawingnumber()));
            vo.setComponentdrawingnumber(task.getComponentdrawingnumber());
            vo.setMomlength(task.getMomlength());
            vo.setSpecifications(task.getSpecifications());
            vo.setWorkerId(reportWorks.getWorkers());
            vo.setLineId(reportWorks.getLine_id());
            List<Chamfer> chamfers = new ArrayList<>();
            if (124 == type) {
                Chamfer chamfer = new Chamfer();
                chamfer.setLeftChamfer("左倒角");
                chamfers.add(chamfer);
            } else if (125 == type) {
                Chamfer chamfer = new Chamfer();
                chamfer.setRightChamfer("右倒角");
                chamfers.add(chamfer);
            } else {
                Chamfer chamfer = new Chamfer();
                chamfer.setLeftChamfer(task.getMomleftchamfer());
                chamfer.setRightChamfer(task.getMomrightchamfer());
                chamfers.add(chamfer);
            }
            chamfers = chamfers.stream().map(object -> {
                Chamfer detail = new Chamfer();
                BeanUtils.copyProperties(object, detail);
                detail.setPlanNumber(task.getMomplannedquantity());
                detail.setCompleteNumber(task.getMomcompletedquantity());
                return detail;
            }).collect(Collectors.toList());
            if (124 == type || 125 == type) {
                chamfers = chamfers.stream().map(object -> {
                    Chamfer detail = new Chamfer();
                    BeanUtils.copyProperties(object, detail);
                    detail.setType("1");
                    return detail;
                }).collect(Collectors.toList());
            } else {
                chamfers = chamfers.stream().map(object -> {
                    Chamfer detail = new Chamfer();
                    BeanUtils.copyProperties(object, detail);
                    detail.setType("0");
                    return detail;
                }).collect(Collectors.toList());
            }
            vo.setChamfers(chamfers);
            JSONObject data = reportingForWorkD(vo);
            if ((Integer) data.get("status") != 200) {
                throw new RuntimeException("报工失败!" + data.get("info"));
            }
        }

    }
    /**
     * 更新派工单新增报工人统计
     * @param conn
     * @param momDispatchOrderId
     * @param date
     * @param workers
     * @throws Exception
     */
    private void updateDisPUsers(Connection conn, String momDispatchOrderId, String date, String workers) throws Exception {
        String getReportingWorker = " SELECT REPORTINGWORKER FROM DGMOMPTDISPATCHORDER WHERE ID=?";
        ReportingWorker reportingWorker = jdbcutils.getInstance(conn, ReportingWorker.class, getReportingWorker, momDispatchOrderId);
        String workerStr=reportingWorker.getReportingworker();
        if (workerStr != null && StringUtils.isNotEmpty(workerStr)) {
            if (!workerStr.contains(workers + "," + date)) {
                workerStr+= ";" + workers + "," + date;
            }
        } else {
            workerStr=workers + "," + date;
        }
        String sql = " UPDATE DGMOMPTDISPATCHORDER SET REPORTINGWORKER = '" + workerStr + "' WHERE ID = '" + momDispatchOrderId + "'";
        Integer res = jdbcutils.update(conn, sql);
        if (res == 0) {
            throw new Exception("更新派工单报工记录数据失败！");
        }
    }
    public static final String getOrderIdSql = "select * from ( select id from DGMOMPTDISPATCHORDERDETAIL where  DISPATCHNUMBER>REPORTQTY and HASDELETED='0') where rownum=1 ";

    public static final String jobAndPartNosSql="select regexp_replace(MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') JOBNUMBER, MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER " +
            "from DGMOMPTMOMGLLJWLGLPLJLB " +
            "where id = (select MOMPLJLBID from DGMOMPTMOMGLLJWLGLPLJGQFB where id = ?)";
    public static final String getAutoDataSql = "SELECT " +
            " JH.ID," +
            " ER.JOBNUMBER JOBNUMBER, " +
            " ER.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER, " +
            " ER.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
            " CONCAT(CONCAT(BAT.MATERIAL, '/'), BAT.SPECIFICATION) SPECIFICATIONS," +
            " TO_CHAR(BAT.LENGTHNUM) MOMLENGTH," +
            " BAT.LEFTCHAMFER MOMLEFTCHAMFER," +
            " BAT.RIGHTCHAMFER MOMRIGHTCHAMFER," +
            " ER.QTY MOMPLANNEDQUANTITY," +
            " ER.FINISHEDNUM MOMCOMPLETEDQUANTITY " +
            " FROM DGMOMPTDISPATCHORDERDETAIL IL " +
            " LEFT JOIN DGMOMPTDISPATCHORDER ER ON ER.ID = IL.DISPATCHORDERID " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BAT ON BAT.ID = ER.BATCHCOMPONENTORDERID" +
            " LEFT JOIN DGMOMPTDGMOMGLLJJJHGLBLJH JH ON JH.MOMJOBNUMBER = ER.JOBNUMBER " +
            " AND JH.MOMPARTDRAWNO=ER.PARTSDRAWINGNUMBER " +
            "WHERE IL.ID = ? ";
    public static final String getLengthDataSql = "SELECT " +
            " TO_CHAR(BAT.LENGTHNUM) MOMLENGTH " +
            " FROM DGMOMPTDISPATCHORDERDETAIL IL " +
            " LEFT JOIN DGMOMPTDISPATCHORDER ER ON ER.ID = IL.DISPATCHORDERID " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BAT ON BAT.ID = ER.BATCHCOMPONENTORDERID" +
            " LEFT JOIN DGMOMPTDGMOMGLLJJJHGLBLJH JH ON JH.MOMJOBNUMBER = ER.JOBNUMBER " +
            " AND JH.MOMPARTDRAWNO=ER.PARTSDRAWINGNUMBER ";
    public static final String getChamferHomePageDataSqlNew = "SELECT DISTINCT " +
            " jh.MOMDISCHARGEID id," +
            " jh.MOMJOBNUMBER JOBNUMBER, " +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER, " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications, " +
            " to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx  " +
            "WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND xx.MOMPLJLBID=jh.MOMDISCHARGEID " +
            " AND xx.MOMPARTORDERPLANID = jh.MOMPRODUCTIONORDERID  " +
            " AND xx.MOMDATASTATE = '0'";
    public static final String getCuttingTaskHomePageDataSqlNew1 = "SELECT DISTINCT" +
            " jh.id did," +
            " jh.MOMPRODUCTIONORDERID pid," +
            " jh.MOMJOBNUMBER JOBNUMBER," +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER," +
            " to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate," +
            " fb.MOMLENGTH," +
            " fb.mompljlbid id," +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications" +
//            " to_number(fb.MOMNUMBER) momplannedquantity," +
//            " to_number(fb.momby1) momcompletedquantity " +
            " FROM" +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh," +
            "DGMOMPTMOMGLLJWLGLPLJLB lb ," +
            " DGMOMPTMOMGLLJWLGLPLJGQFB fb" +
            " WHERE" +
            " jh.MOMDISCHARGEID = fb.MOMPLJLBID" +
            " AND lb.id = fb.MOMPLJLBID  " +
            " AND fb.MOMDATASTATE = '0' " +
            " AND jh.MOMDATASTATE = '0' ";
    //    public static final String getCuttingTaskHomePageDataSqlNew1 = "SELECT DISTINCT" +
//            " lb.id did," +
////            " jh.MOMPRODUCTIONORDERID pid," +
//            " lb.MOMJOBNUMBER JOBNUMBER," +
//            " lb.MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER," +
////            " to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate," +
//            " fb.MOMLENGTH," +
//            " fb.mompljlbid id," +
//            " CONCAT( concat( lb.momby1, '/' ), lb.momby2 ) AS specifications" +
////            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications" +
////            " to_number(fb.MOMNUMBER) momplannedquantity," +
////            " to_number(fb.momby1) momcompletedquantity " +
//            " FROM" +
//            " DGMOMPTMOMGLLJWLGLPLJLB lb," +
//            " DGMOMPTMOMGLLJWLGLPLJGQFB fb" +
//            " WHERE" +
//            "  fb.MOMDATASTATE = '0' " +
//            " AND fb.MOMPLJLBID=lb.id " +
//            " AND fb.MOMPLJLBID in(select DISTINCT  MOMDISCHARGEID from DGMOMPTDGMOMGLLJJJHGLBLJH where momdatastate='0' ";
    public static final String getCuttingTaskHomePageDataFirstSql = " SELECT " +
            " t.id, " +
            " t.JOBNUMBER, " +
            " t.PARTSDRAWINGNUMBER, " +
            " t.specifications, " +
            " t.layoutplandate," +
            " sum( nvl(fb.MOMNUMBER,0) ) momplannedquantity, " +
            " sum( nvl( fb.MOMBY2, 0 ) ) momcompletedquantity  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " id, " +
            " layoutplandate, " +
            " regexp_replace( listagg ( JOBNUMBER, ',' ) within GROUP ( ORDER BY id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) AS JOBNUMBER, " +
            " regexp_replace( listagg ( PARTSDRAWINGNUMBER, '/' ) within GROUP ( ORDER BY id ), '([^/]+)(/\\1)*(/|$)', '\\1\\3' ) PARTSDRAWINGNUMBER, " +
            " regexp_replace( listagg ( specifications, ',' ) within GROUP ( ORDER BY id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) AS specifications  " +
            " FROM " +
            " ( " +
            " SELECT DISTINCT " +
            " lb.id, " +
            " lb.MOMJOBNUMBER JOBNUMBER, " +
            " lb.MOMCOMPONENTDRAWINGNO PARTSDRAWINGNUMBER, " +
            " to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate, " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTMOMGLLJWLGLPLJLB lb  " +
            " WHERE " +
            " lb.id = jh.MOMDISCHARGEID  " +
            " AND jh.MOMDATASTATE = '0'  " +
            " )  " +
            " GROUP BY " +
            " id, " +
            " layoutplandate  " +
            " ) t " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON t.id = fb.MOMPLJLBID  " +
            " AND fb.MOMDATASTATE = '0'";
    public static final String getCuttingTaskListSqlNew = "SELECT DISTINCT  " +
            "  jh.MOMJOBNUMBER JOBNUMBER,  " +
            "  jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER,  " +
            "  to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate,  " +
            "  fb.MOMLENGTH,  " +
            "  fb.MOMPIPESECTION,  " +
            "  CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications  " +
            "  fb.MOMNUMBER momplannedquantity,  " +
//            "  fb.momby1 momcompletedquantity   " +
            "FROM  " +
            "  DGMOMPTDGMOMGLLJJJHGLBLJH jh,  " +
            "  DGMOMPTMOMGLLJWLGLPLJGQFB fb  " +
            "WHERE  " +
            "  jh.MOMDISCHARGEID = fb.MOMPLJLBID   " +
            "  AND fb.MOMDATASTATE = '0'   " +
            "  AND jh.MOMDATASTATE = '0' ";
    public static final String getCuttingTaskListSqlZD = "SELECT DISTINCT " +
            " fb.id fid," +
            " fb.mompljlbid id," +
            " fb.MOMLENGTH," +
            " CONCAT( concat( fb.MOMMATERIALQUALITY, '/' ), fb.MOMSPECIFICATIONS ) AS specifications, " +
            " to_number(fb.MOMNUMBER) momplannedquantity," +
            " to_number(nvl(fb.momby2,0)) momcompletedquantity, " +
            " fb.MOMPIPESECTION pipscreen " +
            "FROM " +
            " DGMOMPTMOMGLLJWLGLPLJGQFB fb " +
            "WHERE " +
            " fb.MOMDATASTATE = '0'  ";
    public static final String getJobNumberSql = "select regexp_replace(MOMJOBNUMBER,'([^,]+)(,\\1)*(,|$)', '\\1\\3') jobnumber " +
            "from DGMOMPTMOMGLLJWLGLPLJLB " +
            "where id = ?  ";
    public static final String getCuttingTaskQTY = "select " +
            "to_number(nvl(fb.MOMNUMBER,0)) momplannedquantity," +
            "to_number(nvl(fb.momby2,0)) momcompletedquantity" +
            " from DGMOMPTMOMGLLJWLGLPLJGQFB fb " +
            " where fb.mompljlbid=?" +
            " and fb.momlength=? " +
            " and fb.momdatastate='0'";
    public static final String getCuttingTaskListSqlNew1 = "SELECT DISTINCT " +
            " fb.id fid," +
            " fb.mompljlbid id," +
            " fb.MOMLENGTH," +
            " CONCAT( concat( fb.MOMMATERIALQUALITY, '/' ), fb.MOMSPECIFICATIONS ) AS specifications, " +
            " to_number(fb.MOMNUMBER) momplannedquantity," +
            " to_number(nvl(fb.momby2,0)) momcompletedquantity, " +
            " fb.MOMPIPESECTION pipscreen " +
            "FROM " +
            " DGMOMPTMOMGLLJWLGLPLJGQFB fb " +
            "WHERE " +
            " fb.MOMDATASTATE = '0'  ";
    public static final String getCuttingTaskListSqlNew2 = "SELECT DISTINCT " +
            "JH.MOMDISCHARGEID  id " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTMOMGLLJWLGLPLJGQFB fb " +
            "WHERE " +
            " jh.MOMDISCHARGEID = fb.MOMPLJLBID  " +
            " AND fb.MOMDATASTATE = '0'  " +
            " AND jh.MOMDATASTATE = '0'  ";
    //    public static final String getChamferDetailListSql2="SELECT DISTINCT  " +
//            "  jh.id," +
//            "  mx.id mid," +
//            "  pf.id did," +
//            "  jh.MOMJOBNUMBER JOBNUMBER,  " +
//            "  jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER," +
//            "  pf.MOMCOMPONENTDRAWINGNO componentdrawingnumber," +
//            "  CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications,  " +
//            "  to_char( mx.MOMLENGTH ) MOMLENGTH,  " +
//            "  pf.MOMROOTNUMBER momplannedquantity,  " +
//            "  mx.MOMLEFTCHAMFER momleftchamfer,  " +
//            "  mx.MOMRIGHTCHAMFER momrightchamfer," +
//            "  pf.MOMROOTNUMBER qty,   " +
//            " to_number(nvl(mx.momby1,0)) leftqty, " +
//            " to_number(nvl(mx.momby2,0)) rightqty " +
//            "FROM  " +
//            "  DGMOMPTDGMOMGLLJJJHGLBLJH jh,  " +
//            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf,  " +
//            "  DGMOMPTDGMOMGLLXWLGLLJPFBMX mx  " +
//            "WHERE  " +
//            "  jh.MOMDATASTATE = '0'   " +
//            "  AND pf.momdatastate='0'" +
//            "  AND mx.momdatastate='0'" +
//            "  AND pf.id = mx.PARENTID   " +
//            "  AND pf.MOMPARTORDERPLANID = jh.MOMPRODUCTIONORDERID   " +
//            "  AND pf.MOMPLJLBID=jh.MOMDISCHARGEID";
    public static final String getChamferDetailListSql2 = "SELECT DISTINCT " +
            " id, " +
            " JOBNUMBER, " +
            " PARTSDRAWINGNUMBER, " +
            " LISTAGG ( to_char( componentdrawingnumber ), ',' ) WITHIN GROUP ( ORDER BY specifications, MOMLENGTH, momleftchamfer, momrightchamfer ) componentdrawingnumber, " +
            " specifications, " +
            " MOMLENGTH, " +
            " momleftchamfer, " +
            " momrightchamfer, " +
            " momplannedquantity, " +
            " leftqty, " +
            " rightqty  " +
            "FROM " +
            " (" +
            "SELECT DISTINCT " +
            " id, " +
            " JOBNUMBER, " +
            " PARTSDRAWINGNUMBER, " +
            " componentdrawingnumber, " +
            " specifications, " +
            " MOMLENGTH, " +
            " momleftchamfer, " +
            " momrightchamfer, " +
            " sum( nvl( qty, 0 ) ) over ( PARTITION BY specifications, MOMLENGTH, momleftchamfer, momrightchamfer ) momplannedquantity, " +
            " sum( nvl( leftqty, 0 ) ) over ( PARTITION BY specifications, MOMLENGTH, momleftchamfer, momrightchamfer ) leftqty, " +
            " sum( nvl( rightqty, 0 ) ) over ( PARTITION BY specifications, MOMLENGTH, momleftchamfer, momrightchamfer ) rightqty " +
            " from ( " +
            "SELECT DISTINCT " +
            " jh.id, " +
            " xx.id fid, " +
            " jh.MOMJOBNUMBER JOBNUMBER, " +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER, " +
            " xx.MOMCOMPDRAWINGNO componentdrawingnumber, " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications, " +
            " to_char( xx.MOMBLANKINGLENGTH ) MOMLENGTH, " +
            " xx.MOMNUMBER momplannedquantity, " +
            " xx.MOMLEFTCHAMFER momleftchamfer, " +
            " xx.MOMRIGHTCHAMFER momrightchamfer, " +
            " xx.MOMNUMBER qty, " +
            " to_number( nvl( xx.momby1, 0 ) ) leftqty, " +
            " to_number( nvl( xx.momby2, 0 ) ) rightqty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx  " +
            "WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND xx.momdatastate = '0'  " +
            " AND xx.MOMPLJLBID = jh.MOMDISCHARGEID  " +
            " AND xx.MOMPARTORDERPLANID = jh.MOMPRODUCTIONORDERID";
    public static final String getChamferDetailListSql1 = "SELECT DISTINCT " +
            " dis.id did," +
            " bat.id rid," +
            " bat.COMPONENTORDERID cid, " +
            " il.id ilid," +
            " jh.MOMJOBNUMBER JOBNUMBER, " +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER, " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications, " +
            " to_char(mx.MOMLENGTH) MOMLENGTH, " +
            " dis.qty momplannedquantity, " +
            " dis.finishedNum momcompletedquantity, " +
            " dis.PROCESSNAME," +
            " mx.MOMLEFTCHAMFER momleftchamfer," +
            " mx.MOMRIGHTCHAMFER momrightchamfer " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf, " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx," +
            " DGMOMPTDISPATCHORDERDETAIL il " +
            " WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND jh.MOMDISCHARGEID = bat.MOMDISCHARGEID  " +
            " AND dis.BATCHCOMPONENTORDERID = bat.id  " +
            " AND (dis.PROCESSNAME = '左倒角' or dis.PROCESSNAME = '右倒角')  " +
            " AND pf.MOMPLJLBID = bat.MOMDISCHARGEID  " +
            " AND pf.id = mx.PARENTID  " +
            " AND pf.MOMPARTORDERPLANID = jh.MOMPRODUCTIONORDERID  " +
            " AND jh.MOMPRODUCTIONORDERID = pf.MOMPARTORDERPLANID  " +
            " AND bat.LENGTHNUM=mx.MOMLENGTH" +
            " AND il.DISPATCHORDERID=dis.id";
    public static final String getPGDataSql1 = "";
    //    public static final String getQFMXDataSql1="SELECT " +
//            "  mx.id mid, " +
//            " fb.MOMROOTNUMBER qty, " +
//            " to_number(nvl(mx.momby1,0)) leftqty, " +
//            " to_number(nvl(mx.momby2,0)) rightqty," +
//            " mx.MOMLEFTCHAMFER," +
//            " mx.MOMRIGHTCHAMFER  " +
//            "FROM " +
//            " DGMOMPTDGMOMGLLXWLGLLJPFB fb, " +
//            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx where mx.PARENTID = fb.id " +
//            " AND fb.momdatastate='0' " ;
    public static final String getQFMXDataSql1 = "SELECT " +
            " xx.id mid, " +
            " xx.MOMNUMBER qty, " +
            " to_number( nvl( xx.momby1, 0 ) ) leftqty, " +
            " to_number( nvl( xx.momby2, 0 ) ) rightqty, " +
            " xx.MOMLEFTCHAMFER, " +
            " xx.MOMRIGHTCHAMFER  " +
            "FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx," +
            " DGMOMPTDGMOMGLCLFSCGL gl " +
            "WHERE " +
            "  gl.HASDELETED = '0'" +
            " and xx.momdatastate='0'" +
            " and gl.id=xx.MOMPARTORDERPLANID ";
    public static final String getDataSql = "SELECT DISTINCT " +
            " dis.id pid, " +
            " bat.id rid," +
            " il.id ilid," +
            " bat.COMPONENTORDERID cid, " +
            " dis.qty momplannedquantity, " +
            " dis.finishedNum momcompletedquantity," +
            " dis.PROCESSNAME " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTCOMPONENTBATCHORDER bat, " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf, " +
            " DGMOMPTDISPATCHORDERDETAIL il," +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx  " +
            "WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND jh.MOMDISCHARGEID = bat.MOMDISCHARGEID  " +
            " AND dis.BATCHCOMPONENTORDERID = bat.id  " +
            " AND dis.PROCESSNAME = '%倒角'  " +
            " AND pf.MOMPLJLBID = bat.MOMDISCHARGEID  " +
            " AND pf.id = mx.PARENTID  " +
            " AND pf.MOMPARTORDERPLANID = jh.MOMPRODUCTIONORDERID  " +
            " AND jh.MOMPRODUCTIONORDERID = pf.MOMPARTORDERPLANID  " +
            " AND bat.LENGTHNUM = mx.MOMLENGTH " +
            " AND il.DISPATCHORDERID=dis.id";

    public static final String updateDisSql = "update DGMOMPTDISPATCHORDER set finishedNum=finishedNum+?,PRODUCTIONSTATUS='1' where id=? and finishedNum<qty";
    public static final String updateDisDetail = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+?,REPORTSTATUS='1' where id=?";
    public static final String updateBLJSql = "update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=FINISHQTY+?,ORDERSTATUS=? where id=?";
    public static final String updateLJSql = "update DGMOMPTCOMPONENTORDER set FINISHQTY=FINISHQTY+?,ORDERSTATUS=? where id=?";
    public static final String updateDisSql1 = "update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS='2' where id=? and FINISHEDNUM=QTY";
    public static final String updateDisDetail1 = "update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS='2' where id=? and REPORTQTY=DISPATCHNUMBER";
    public static final String updateQFB = "update DGMOMPTMOMGLLJWLGLPLJGQFB set momby2=nvl(MOMBY2,0)+? where id=? ";
    public static final String SelectBGSql = "select id bid from   DGMOMPTDGMOMGLSCZXBZBG   where MOMDISPATCHORDER=? and MOMDISPATCHORDERDETAIL=?";
    public static final String updateBLJHSql = "update DGMOMPTDGMOMGLLJJJHGLBLJH set MOMCOMPLETEQTY=MOMCOMPLETEQTY+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=?";
    public static final String updateDisDetail2 = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+?,REPORTSTATUS='1' where DISPATCHORDERID=?";

    public static final String getCuttingTaskHomePageDataSql = "SELECT DISTINCT " +
            " dis.JOBNUMBER, " +
            " dis.PARTSDRAWINGNUMBER, " +
            " er.ENDDATE layoutplandate, " +
            " lb.MOMLENGTH, " +
            " CONCAT( concat( lb.MOMSPECIFICATIONS, '/' ), lb.MOMMATERIALQUALITY ) AS specifications, " +
            " dis.qty momplannedquantity, " +
            " dis.finishedNum momcompletedquantity " +
            "FROM " +
            " DGMOMPTDISPATCHORDERDETAIL il " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON il.DISPATCHORDERID = dis.id  " +
            " AND dis.processName = '切管' " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER er ON dis.BATCHCOMPONENTORDERID = er.id " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON er.MOMDISCHARGEID = fb.MOMPLJLBID  " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLYCLB lb ON lb.MOMPLJLBID=er.MOMDISCHARGEID " +
            "WHERE " +
            " dis.JOBNUMBER IS NOT NULL " +
            " AND dis.PARTSDRAWINGNUMBER IS NOT NULL " +
            " AND lb.MOMLENGTH  IS NOT NULL ";
    public static final String getCuttingTaskHomePageDataSqlNew = "  SELECT DISTINCT " +
            " jh.MOMJOBNUMBER JOBNUMBER, " +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER, " +
            " to_char(jh.MOMCOMPETETIME,'YYYY-MM-DD') layoutplandate, " +
            " fb.MOMLENGTH, " +
            " dis.qty momplannedquantity, " +
            " dis.finishedNum momcompletedquantity, " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications " +
            "  from DGMOMPTDGMOMGLLJJJHGLBLJH jh " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il on il.id=jh.MomDispatchingDetailOrderId  and jh.MOMDATASTATE='0' " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON jh.MOMDISCHARGEID=fb.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis on dis.id=il.DISPATCHORDERID AND dis.processName = '切管'" +
            " where ";
    public static final String updataLjSql = "update DGMOMPTCOMPONENTORDER set dischargedqty=nvl(dischargedqty,0)+";
    //    public static final String getChamferHomePageDataSql="SELECT DISTINCT  " +
//            "dis.JOBNUMBER," +
//            "dis.PARTSDRAWINGNUMBER," +
//            "CONCAT(concat(CONCAT(concat(bz.momdiameter, 'x'), bz.MOMWALLTHICKNESS),'/'),bz.MOMMATERIAL) as specifications," +
//            "er.ENDDATE layoutplandate from" +
//            " DGMOMPTDISPATCHORDERDETAIL il " +
//            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON il.DISPATCHORDERID = dis.id  " +
//            " AND dis.processName = '倒角' " +
//            " LEFT JOIN DGMOMPTDGFGMBZCOMPONENT bz ON dis.MATERIALID = bz.id " +
//            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER er ON dis.BATCHCOMPONENTORDERID = er.id " +
//            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON er.MOMDISCHARGEID = fb.MOMPLJLBID " +
//            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLYCLB lb ON lb.MOMPLJLBID=fb.MOMPLJLBID " +
//            "WHERE " +
//            " dis.JOBNUMBER IS NOT NULL " +
//            " AND dis.PARTSDRAWINGNUMBER IS NOT NULL " +
//            " AND lb.MOMLENGTH  IS NOT NULL";
    public static final String insertBGJLBSql = "INSERT INTO DGMOMPTDGMOMGLLJBLGDQFBGJLB ( " +
            " ID, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " MOMJOBBOOKINGNUMBER, " +
            " MOMLSABANDON, " +
            " VERSION, " +
            " WORKSHOPLD, " +
            " MOMLENGTH, " +
//            " MOMPARTORDERID, " +
//            " MOMQFDETAILID, " +
            " MOMQFID, " +
            " MOMWORKERS, " +
            " MOMWORKTIME," +
            " MOMPLJLBID," +
            " MOMLINEID  " +
            ") " +
            "VALUES " +
            " ( ?, " +
            "  ?, " +
            "  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "  ?, " +
            "  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "  '0', " +
            "  ?, " +
            "  '0', " +
            "  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "  ?, " +
            "  ?, " +
//            "  ?, " +
//            "  ?, " +
            "  ?, " +
            " ?, " +
            " TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
    public static final String getChamferDetailListSql = "SELECT DISTINCT" +
            " dis.id pid," +
            " jh.MOMJOBNUMBER JOBNUMBER,  " +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER, " +
            " to_char(mx.MOMLENGTH) MOMLENGTH, " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications, " +
            " to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate," +
            " dis.qty momplannedquantity, " +
            " dis.finishedNum momcompletedquantity" +
            " FROM" +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh," +
            " DGMOMPTDISPATCHORDER dis," +
            " DGMOMPTCOMPONENTBATCHORDER er," +
            " DGMOMPTMOMGLLJWLGLPLJGQFB fb," +
            " DGMOMPTMOMGLLJWLGLPLYCLB lb," +
            " DGMOMPTDISPATCHORDERDETAIL il," +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pb," +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx" +
            " WHERE" +
            " jh.MOMDATASTATE='0'" +
            " AND  dis.PARTORDERPLANID=jh.MOMPRODUCTIONORDERID  " +
            " and dis.PROCESSNAME='倒角'" +
            " AND dis.BATCHCOMPONENTORDERID = er.id" +
            " AND er.MOMDISCHARGEID = fb.MOMPLJLBID" +
            " AND lb.MOMPLJLBID=fb.MOMPLJLBID " +
            " AND il.DISPATCHORDERID = dis.id" +
            " AND pb.MOMPLJLBID=fb.MOMPLJLBID" +
            " AND pb.id=mx.PARENTID";
    public static final String getChamferListSql = "SELECT DISTINCT dis.id did," +
            "il.id pid," +
            "lb.MOMLENGTH," +
            " dis.JOBNUMBER, " +
            " dis.PARTSDRAWINGNUMBER, " +
            "CONCAT( concat( lb.MOMSPECIFICATIONS, '/' ), lb.MOMMATERIALQUALITY ) AS specifications," +
            "dis.qty momplannedquantity," +
            "dis.finishedNum momcompletedquantity" +
            " FROM " +
            " DGMOMPTDISPATCHORDERDETAIL il " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON il.DISPATCHORDERID = dis.id  " +
            " AND dis.processName = '倒角' " +
            " LEFT JOIN DGMOMPTDGFGMBZCOMPONENT bz ON dis.MATERIALID = bz.id " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER er ON dis.BATCHCOMPONENTORDERID = er.id " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON er.MOMDISCHARGEID = fb.MOMPLJLBID  " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLYCLB lb ON lb.MOMPLJLBID=fb.MOMPLJLBID " +
            "WHERE " +
            " dis.JOBNUMBER IS NOT NULL " +
            " AND dis.PARTSDRAWINGNUMBER IS NOT NULL " +
            " AND lb.MOMLENGTH  IS NOT NULL ";
    public static final String getChamferListSqlNew = "   SELECT DISTINCT " +
            " dis.id pid," +
            " il.id ilid," +
            " jh.MOMJOBNUMBER JOBNUMBER,   " +
            " jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER,  " +
            " lb.MOMLENGTH,  " +
            " CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications,  " +
            " to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate, " +
            " dis.qty momplannedquantity,  " +
            " dis.finishedNum momcompletedquantity " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJJHGLBLJH jh, " +
            " DGMOMPTDISPATCHORDER dis, " +
            " DGMOMPTCOMPONENTBATCHORDER er, " +
            " DGMOMPTMOMGLLJWLGLPLJGQFB fb, " +
            " DGMOMPTMOMGLLJWLGLPLYCLB lb, " +
            " DGMOMPTDISPATCHORDERDETAIL il, " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pb, " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " WHERE " +
            " jh.MOMDATASTATE='0' " +
            " AND  dis.PARTORDERPLANID=jh.MOMPRODUCTIONORDERID" +
            " AND fb.MOMPLJLBID=jh.MOMDISCHARGEID" +
            " and dis.PROCESSNAME='倒角' " +
            " AND dis.BATCHCOMPONENTORDERID = er.id " +
            " AND er.MOMDISCHARGEID = fb.MOMPLJLBID " +
            " AND lb.MOMPLJLBID=fb.MOMPLJLBID  " +
            " AND il.DISPATCHORDERID = dis.id " +
            " AND pb.MOMPLJLBID=fb.MOMPLJLBID " +
            " AND pb.id=mx.PARENTID";
    public static final String getCuttingTaskListSql = "SELECT DISTINCT dis.id did,il.id lid," +
            "lb.MOMLENGTH," +
            "dis.JOBNUMBER," +
            "dis.PARTSDRAWINGNUMBER," +
            "CONCAT( concat( lb.MOMSPECIFICATIONS, '/' ), lb.MOMMATERIALQUALITY ) AS specifications," +
            "dis.qty momplannedquantity," +
            "dis.finishedNum momcompletedquantity," +
            "fb.MOMPIPESECTION " +
            "FROM " +
            " DGMOMPTDISPATCHORDERDETAIL il " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON il.DISPATCHORDERID = dis.id  " +
            " AND dis.processName = '切管' " +
            " LEFT JOIN DGMOMPTDGFGMBZCOMPONENT bz ON dis.MATERIALID = bz.id " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER er ON dis.BATCHCOMPONENTORDERID = er.id " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON er.MOMDISCHARGEID = fb.MOMPLJLBID  " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLYCLB lb ON lb.MOMPLJLBID=fb.MOMPLJLBID " +
            " WHERE " +
            " dis.JOBNUMBER IS NOT NULL " +
            " AND dis.PARTSDRAWINGNUMBER IS NOT NULL " +
            " AND lb.MOMLENGTH  IS NOT NULL ";
    public static final String getUserNameById = "select NAME_CHS workername  from GSPUSER where id=?";
    //    public static final String getChamferHomePageDataSqlNew=" SELECT DISTINCT " +
//            "jh.MOMJOBNUMBER JOBNUMBER," +
//            "jh.MOMPARTDRAWNO PARTSDRAWINGNUMBER," +
//            "CONCAT( concat( jh.MOMMATERIALQUALITY, '/' ), jh.MOMSPECIFICATIONS ) AS specifications," +
//            "to_char( jh.MOMCOMPETETIME, 'YYYY-MM-DD' ) layoutplandate " +
//            " FROM " +
//            "  DGMOMPTDGMOMGLLJJJHGLBLJH jh,  " +
//            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf,  " +
//            "  DGMOMPTDGMOMGLLXWLGLLJPFBMX mx  " +
//            " WHERE " +
//            "jh.MOMDATASTATE = '0' " +
//            "  AND pf.id = mx.PARENTID   " +
//            "  AND pf.MOMPARTORDERPLANID = jh.MOMPRODUCTIONORDERID   " +
//            "  AND pf.MOMPLJLBID=jh.MOMDISCHARGEID" +
//            "  AND pf.MOMDATASTATE='0' " +
//            " AND mx.MOMDATASTATE='0'";
    public static final String queryMaterialStatisticsSql="WITH bg AS ( " +
            " SELECT " +
            " MOMLINEID, " +
            " MOMPLJLBID, " +
            " MOMWORKTIME, " +
            " row_number ( ) over ( partition BY MOMLINEID ORDER BY MOMWORKTIME DESC ) rn  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJBLGDQFBGJLB  " +
            " WHERE " +
            " MOMDATASTATE = 0  " +
            " AND MOMLINEID IS NOT NULL  " +
            " ), " +
            " result AS ( " +
            " SELECT " +
            " bg.MOMLINEID, " +
            " bg.MOMPLJLBID, " +
            " pl.MOMJOBNUMBER, " +
            " pl.MOMCOMPONENTDRAWINGNO MOMPARTDRAWNO, " +
            " sum( ( LENGTH( qf.MOMPIPESECTION ) - LENGTH( REPLACE ( qf.MOMPIPESECTION, ',', '' ) ) ) * qf.MOMNUMBER ) TOTALQTY, " +
            " sum( " +
            "  ( LENGTH( qf.MOMPIPESECTION ) - LENGTH( REPLACE ( qf.MOMPIPESECTION, ',', '' ) ) ) * TO_NUMBER( nvl( qf.MOMBY2, 0 ) )  " +
            " ) compQty  " +
            " FROM " +
            " DGMOMPTMOMGLLJWLGLPLJGQFB qf " +
            " LEFT JOIN bg ON bg.MOMPLJLBID = qf.MOMPLJLBID " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON pl.id = qf.MOMPLJLBID  " +
            " WHERE " +
            " qf.MOMDATASTATE = 0  " +
            " AND bg.RN = 1  " +
            " GROUP BY " +
            " bg.MOMLINEID, " +
            " bg.MOMPLJLBID, " +
            " pl.MOMJOBNUMBER, " +
            " pl.MOMCOMPONENTDRAWINGNO  " +
            " ), " +
            " result1 AS ( " +
            " SELECT " +
            " MOMLINEID, " +
            " MOMPLJLBID, " +
            " REGEXP_REPLACE( MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) MOMJOBNUMBER, " +
            " MOMPARTDRAWNO, " +
            " TOTALQTY, " +
            " COMPQTY, " +
            " ROUND( COMPQTY / nvl( TOTALQTY, 0 ), 4 )*100 AS RATE  " +
//            " row_number ( ) over ( partition BY MOMPLJLBID ORDER BY MOMPLJLBID DESC ) rn  " +
            " FROM " +
            " result  " +
            " )  " +
            " SELECT " +
            " MOMJOBNUMBER, " +
            " MOMPARTDRAWNO, " +
            " to_char(TOTALQTY) TOTALQTY, " +
            " to_char(COMPQTY) COMPQTY, " +
            " RATE  " +
            "FROM " +
            " result1  " ;
//            "WHERE " +
//            " rn =1";
private static final String queryLLDData = "SELECT " +
        " wg.id, " +
        " wg.MOMREQUIREDNUMBER,  " +
        " TO_NUMBER(nvl(wg.momby5,0)) completeQty " +
        "FROM " +
        " DGMOMPTDGMOMGLLXLLDWG wg " +
        " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB qf ON instr( qf.MOMPRODUCTIONORDERID,wg.MOMPARTORDERPLANID) > 0  " +
        "WHERE " +
        " wg.MOMSPECIFICATION = ?  " +
        " AND wg.MOMMATERIAL = ?  " +
        " AND wg.MOMBLANKINGLENGTH = ? " +
        " AND wg.MOMDATASTATE = '0' " +
        " AND qf.id=? " +
        " AND wg.MOMREQUIREDNUMBER>TO_NUMBER(nvl(wg.momby5,0)) " +
        " UNION ALL " +
        " SELECT " +
        " zdh.id, " +
        " zdh.MOMREQUIREDNUMBER, " +
        " TO_NUMBER(nvl(zdh.momby5,0)) completeQty " +
        "FROM " +
        " DGMOMPTDGMOMGLLXLLDZDH zdh " +
        " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB qf ON instr( qf.MOMPRODUCTIONORDERID,zdh.MOMPARTORDERPLANID) > 0  " +
        "WHERE " +
        " zdh.MOMSPECIFICATION = ?  " +
        " AND zdh.MOMMATERIAL = ?  " +
        " AND zdh.MOMREQUIREDLENGTH = ? " +
        " AND zdh.MOMDATASTATE = '0' " +
        " AND qf.id=? " +
        " AND zdh.MOMREQUIREDNUMBER>TO_NUMBER(nvl(zdh.momby5,0))";
    private static final String updateLLDWGData = "update DGMOMPTDGMOMGLLXLLDWG set momby5=to_number(nvl(momby5,0))+? where id=?";
    private static final String updateLLDZDHData = "update DGMOMPTDGMOMGLLXLLDZDH set momby5=to_number(nvl(momby5,0))+? where id=?";
}
