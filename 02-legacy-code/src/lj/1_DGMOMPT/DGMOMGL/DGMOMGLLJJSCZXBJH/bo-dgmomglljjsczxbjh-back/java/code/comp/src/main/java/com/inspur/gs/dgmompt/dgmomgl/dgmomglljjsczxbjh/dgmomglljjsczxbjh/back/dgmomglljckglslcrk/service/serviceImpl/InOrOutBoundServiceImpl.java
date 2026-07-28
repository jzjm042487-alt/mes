package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.service.serviceImpl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.sql.AssemblyPlan106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.dto.MaterialDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.query.MaterialQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.service.InOrOutBoundService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.sql.MaterialManagementSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo.MaterialQueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.ProcessData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.dto.ProcessDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;


import lombok.extern.slf4j.Slf4j;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.activation.DataHandler;
import java.io.*;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2023/8/16$
 * @see
 */
@Slf4j
@Service
public class InOrOutBoundServiceImpl implements InOrOutBoundService {
    JDBCUtils jdbcutils = new JDBCUtils();


    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    /**
     * web焊材首页
     *
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject getInOrOutBoundList(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(getInOrOutBoundListSql);
            StringBuilder totalSql = new StringBuilder("select sum(momquantity)   from (select DISTINCT mx.momquantity,mx.id from DGMOMPTDGMOMGLLJJCKGLSLCRK rk,DGMOMPTLJSLCRKMX mx,DGMOMPTDGMOMGLLXRYFZXX xx where mx.parentid=rk.id and rk.momdatastate='0' and mx.momdatastate='0'  and xx.momdatastate=0 and instr(xx.MOMWAREHOUSEID,rk.MOMWAREHOUSE)>0 ");

            if (queryVo != null) {//查询条件
                if (queryVo.getMomApplicant() != null && !queryVo.getMomApplicant().equals("")) {
                    sql.append(" and rk.MomApplicant like '%" + queryVo.getMomApplicant() + "%'");
                    totalSql.append(" and rk.MomApplicant like '%" + queryVo.getMomApplicant() + "%'");
                }
                if (queryVo.getMomAssignmentGroup() != null && !queryVo.getMomAssignmentGroup().equals("")) {
                    sql.append(" and rk.MomAssignmentGroup like '%" + queryVo.getMomAssignmentGroup() + "%'");
                    totalSql.append(" and rk.MomAssignmentGroup like '%" + queryVo.getMomApplicant() + "%'");
                }
                if (queryVo.getMomComponentDrawing() != null && !queryVo.getMomComponentDrawing().equals("")) {
                    sql.append(" and rk.MomComponentDrawing like '%" + queryVo.getMomComponentDrawing() + "%'");
                    totalSql.append(" and rk.MomComponentDrawing like '%" + queryVo.getMomComponentDrawing() + "%'");
                }
                if (queryVo.getMomDocumentStatus() != null && !queryVo.getMomDocumentStatus().equals("") && !queryVo.getMomDocumentStatus().equals("9")) {
                    sql.append(" and rk.MomDocumentStatus = '" + queryVo.getMomDocumentStatus() + "'");
                    totalSql.append(" and rk.MomDocumentStatus = '" + queryVo.getMomDocumentStatus() + "'");
                }
                if (queryVo.getMomDocumentTime() != null && queryVo.getMomDocumentTime().length == 2) {
                    sql.append(" and TO_CHAR(rk.MomDocumentTime,'yyyy-MM-dd') >='" + queryVo.getMomDocumentTime()[0] + "' and TO_CHAR(rk.MomDocumentTime,'yyyy-MM-dd') <='" + queryVo.getMomDocumentTime()[1] + "'");
                    totalSql.append(" and TO_CHAR(rk.MomDocumentTime,'yyyy-MM-dd') >='" + queryVo.getMomDocumentTime()[0] + "' and TO_CHAR(rk.MomDocumentTime,'yyyy-MM-dd') <='" + queryVo.getMomDocumentTime()[1] + "'");
                }
                if (queryVo.getMomHandledBy() != null && !queryVo.getMomHandledBy().equals("")) {
                    sql.append(" and rk.MomHandledBy like '%" + queryVo.getMomHandledBy() + "%'");
                    totalSql.append(" and rk.MomHandledBy like '%" + queryVo.getMomHandledBy() + "%'");
                }
                if (queryVo.getMomInspectionCode() != null && !queryVo.getMomInspectionCode().equals("")) {
                    sql.append(" and dh.MomInspectionCode like '%" + queryVo.getMomInspectionCode() + "%'");
                    totalSql.append(" and dh.MomInspectionCode like '%" + queryVo.getMomInspectionCode() + "%'");
                }
                if (queryVo.getMomJobNumber() != null && !queryVo.getMomJobNumber().equals("")) {
                    sql.append(" and rk.MomJobNumber like '%" + queryVo.getMomJobNumber() + "%'");
                    totalSql.append(" and rk.MomJobNumber like '%" + queryVo.getMomJobNumber() + "%'");
                }
                if (queryVo.getMomMaterialCode() != null && !queryVo.getMomMaterialCode().equals("")) {
                    sql.append(" and dh.MomMaterialCode like '%" + queryVo.getMomMaterialCode() + "%'");
                    totalSql.append(" and dh.MomMaterialCode like '%" + queryVo.getMomMaterialCode() + "%'");
                }
                if (queryVo.getMomMaterialName() != null && !queryVo.getMomMaterialName().equals("")) {
                    sql.append(" and dh.MomMaterialName like '%" + queryVo.getMomMaterialName() + "%'");
                    totalSql.append(" and dh.MomMaterialName like '%" + queryVo.getMomMaterialName() + "%'");
                }
                if (queryVo.getMomWarehouse() != null && !queryVo.getMomWarehouse().equals("")) {
                    sql.append(" and rk.momwarehousename like '%" + queryVo.getMomWarehouse() + "%'");
                    totalSql.append(" and rk.momwarehousename like '%" + queryVo.getMomWarehouse() + "%'");
                }
                if (queryVo.getMomWeldingMaterialGrade() != null && !queryVo.getMomWeldingMaterialGrade().equals("")) {
                    sql.append(" and dh.MomMark like '%" + queryVo.getMomWeldingMaterialGrade() + "%'");
                    totalSql.append(" and dh.MomMark like '%" + queryVo.getMomWeldingMaterialGrade() + "%'");
                }
                if (queryVo.getMomnumber() != null && !queryVo.getMomnumber().equals("")) {
                    sql.append(" and rk.momnumber like '%" + queryVo.getMomnumber() + "%'");
                    totalSql.append(" and rk.momnumber like '%" + queryVo.getMomnumber() + "%'");
                }
                if (queryVo.getMomDocumentType() != null && !queryVo.getMomDocumentType().equals("")) {
                    sql.append(" and rk.MomDocumentType = '" + queryVo.getMomDocumentType() + "'");
                    totalSql.append(" and rk.MomDocumentType = '" + queryVo.getMomDocumentType() + "'");
                }
                if (queryVo.getMomSpecifications() != null && !queryVo.getMomSpecifications().equals("")) {
                    sql.append(" and dh.MomSpecifications like '%" + queryVo.getMomSpecifications() + "%'");
                    totalSql.append(" and dh.MomSpecifications like '%" + queryVo.getMomSpecifications() + "%'");
                }

            }
            sql.append(getWorkShopIds(conn,"fx.MOMFACTORYID"));
            totalSql.append(getWorkShopIds(conn,"xx.MOMFACTORYID"));
            sql.append(" AND fx.id='" + UserData.getInstance().getUserIDData() + "'");
            totalSql.append(" AND xx.id='" + UserData.getInstance().getUserIDData() + "')");

            BigDecimal total = jdbcutils.getValue(conn, totalSql.toString());
            StringBuilder sql1 = new StringBuilder("select count(*) from ( ");//获取数据总数
            sql1.append(sql + " )");
            StringBuilder sql2 = new StringBuilder("select " +
                    " dk.id," +
                    " dk.momnumber," +
                    " dk.momdocumenttype," +
                    " dk.mommaterialname," +
                    " dk.mommaterialcode," +
                    " dk.momweldingmaterialgrade," +
                    " dk.mominspectioncode," +
                    " dk.momwarehousename," +
                    " to_char(dk.momperiodvalidity,'yyyy-MM-dd hh24:mi:ss') momperiodvalidity," +
                    " dk.MomSpecifications," +
                    " dk.momunit," +
                    " dk.momquantity," +
                    " dk.momgoodsallocationname," +
                    " dk.momhandledby," +
                    " dk.momapplicant," +
                    " dk.momissuedby," +
                    " dk.momassignmentgroup," +
                    " dk.momjobnumber," +
                    " dk.momprocessname," +
                    " dk.momcomponentdrawing," +
                    " dk.momborrowedandreturned," +
                    " dk.momborrowedbutnotreturned," +
                    " dk.momdocumentstatus," +
                    " dk.momborrowandlendunits," +
                    " dk.momborrowandlendunitsname," +
                    " to_char(dk.momdocumenttime,'yyyy-MM-dd hh24:mi:ss') momdocumenttime," +
                    " dk.momnotes," +
                    " dk.momlendtime," +
                    " to_char(dk.MomInOrOutBoundTime,'yyyy-MM-dd hh24:mi:ss') mominoroutboundtime," +
                    " dk.momtranshipmenthwname, " +
                    " dk.momtranshipmentkqname, " +
                    " dk.momtranshipmenthw, " +
                    " dk.momtranshipmentkq," +
                    " dk.canreturnstock  " +
                    " from (" +
                    " select " +
                    " dk.*," +
                    "ROWNUM r" +
                    " from ( " + sql + " ORDER BY rk.momdocumenttime DESC,rk.MOMNUMBER DESC) dk where ROWNUM<=" + queryVo.getPageSize() * queryVo.getCurrentPage() +
                    ")dk where r>=" + (queryVo.getPageSize() * (queryVo.getCurrentPage() - 1) + 1));//列表数据

            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, sql2.toString());
            if (inOrOutBounds != null && inOrOutBounds.size() > 0) {

                Date d = new Date(); //系统时间
                System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
                long time = d.getTime();

                DateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
                if (inOrOutBounds != null && inOrOutBounds.size() > 0) {
                    inOrOutBounds = inOrOutBounds.stream().map(
                            object -> {//赋值借出天数
                                InOrOutBound detail = new InOrOutBound();
                                BeanUtils.copyProperties(object, detail);
                                Date documentdate = null;
                                try {
                                    if (detail.getMomdocumenttime() != null)
                                        documentdate = dft.parse(detail.getMomdocumenttime());
                                    long num = time - documentdate.getTime();
                                    detail.setMomlendtime(new BigDecimal(num / 24 / 60 / 60 / 1000));

                                } catch (ParseException e) {
                                    e.printStackTrace();
                                }
                                return detail;
                            }
                    ).collect(Collectors.toList());
                }
            }
            if (total == null || total.equals("")) {
                total = new BigDecimal("0");
            }
            JS.put("inOrOutBounds", inOrOutBounds);
            JS.put("total", total);
            BigDecimal count = jdbcutils.getValue(conn, sql1.toString());
            JS.put("pageCount", count);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;

    }


    //type:单据类型 codenumber:从数据库获取的最大值 code:编码 nowdate:当前时间(如:20231012) s:当前编码后三位值 integer:当前编码后三位值
    private String setCode(String type, String codenumber, String code, String nowdate, String s, Integer integer) {
        if (codenumber == null || "".equals(codenumber)) {
            code = type + nowdate + "001";
        } else if (codenumber.length() <= 3 && (!codenumber.equals("999") || codenumber == "999")) {

            for (int i = 0; i < (3 - integer.toString().length()); i++) {
                s = "0" + s;
            }
            code = type + nowdate + s;
        } else
            code = type + nowdate + s;

        return code;
    }

    //新增出入库数据
    @Override
    public synchronized JSONObject insertInOrOutBound(InOrOutBound inOrOutBound) {
        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();

        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String jobnumber = "";
            String partdrawNo = "";
            if (inOrOutBound.getMomjobnumber() != null && !inOrOutBound.getMomjobnumber().equals("")) {
                jobnumber = inOrOutBound.getMomjobnumber();
            }
            if (inOrOutBound.getMomcomponentdrawing() != null && !inOrOutBound.getMomcomponentdrawing().equals("")) {
                partdrawNo = inOrOutBound.getMomcomponentdrawing();
            }
            String mid = UUID.randomUUID().toString();
            //检验编号
            StringBuilder noSql = new StringBuilder(documentNoCountSql);
            List<InOrOutBound> countNo = jdbcutils.getForList(conn, InOrOutBound.class, noSql.toString(), inOrOutBound.getMomnumber());
            if (countNo != null && new BigDecimal("0").compareTo(new BigDecimal(countNo.size())) == -1) {
                String code = ((InOrOutBound) getCodeMessage(inOrOutBound.getMomdocumenttime().replace("-", ""), inOrOutBound.getMomdocumenttype()).get("data")).getMomnumber();
                JS.put("info", code);
                inOrOutBound.setMomnumber(code);
            } else {
                JS.put("info", inOrOutBound.getMomnumber());
            }
            String momsteelsealnumber = jdbcutils.getValue(conn, getMomSteelSealNumberSql, inOrOutBound.getMomapplicantid());
            List<InOrOutBoundDetail> details = inOrOutBound.getDetails();
            Integer result = jdbcutils.update(conn, insertInOrOutBoundMainSql,
                    mid,
                    inOrOutBound.getMomnumber(),
                    inOrOutBound.getMomdocumenttype(),
                    inOrOutBound.getMomwarehouse(),
                    inOrOutBound.getMomwarehousename(),
                    inOrOutBound.getMomhandledby(),
                    inOrOutBound.getMomapplicant(),
                    inOrOutBound.getMomissuedby(),
                    inOrOutBound.getMomassignmentgroup(),
                    jobnumber,
                    inOrOutBound.getMomprocessname(),
                    partdrawNo,
                    inOrOutBound.getMomdocumentstatus(),
                    inOrOutBound.getMomdocumenttime(),
                    inOrOutBound.getMomborrowandlendunits(),
                    inOrOutBound.getMomborrowandlendunitsname(),
                    0,
                    inOrOutBound.getMomnotes(),
                    inOrOutBound.getMomreportlossestype(),
                    inOrOutBound.getMomreviewer(),
                    inOrOutBound.getMomscrapno(),
                    inOrOutBound.getMomprocessnumber(),
                    inOrOutBound.getMomcompdrawno(),
                    inOrOutBound.getMomweldedparts(),
                    momsteelsealnumber,
                    inOrOutBound.getMomapplicantid(),
                    inOrOutBound.getTaskId(),
                    UserData.getInstance().getUserData(),
                    new UserData().getNowTime().toString(),
                    inOrOutBound.getMomClaimType(),
                    inOrOutBound.getMomWps(),
                    inOrOutBound.getMomProcessNo(),
                    inOrOutBound.getMomProcessContent(),
                    inOrOutBound.getMomWeldNumber(),
                    inOrOutBound.getMomTransferCardNumber(),
                    inOrOutBound.getMomWelderId(),
                    inOrOutBound.getMomWelderName()
            );//新增出入库主表数据
            if (result == 0) {
                JS.put("status", 511);
                JS.put("info", "新增数据失败!");
                throw new RuntimeException("新增数据失败!");
            }
            for (InOrOutBoundDetail detail : details) {
                String sid = UUID.randomUUID().toString();


                String wlMessageSql = "select MomMaterialName  mommaterialname from DGMOMPTDGMOMGLLJJCKGLJCSJWH where id=? ";
                MaterialMessage wlMessage = jdbcutils.getInstance(conn, MaterialMessage.class, wlMessageSql, detail.getMommaterialid());
                Date d;
                if (wlMessage != null && wlMessage.getMommaterialname().contains("焊丝") && inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("0")) {
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                    d = format.parse("2999-01-01");
                } else {
                    d = new Date(); //系统时间
                }
                long time = d.getTime();
                Timestamp timestamp = new Timestamp(time);
                String momperiodvalidity = detail.getMomperiodvalidity() == null || detail.getMomperiodvalidity().equals("") ? timestamp.toString() : detail.getMomperiodvalidity();
                if (detail.getMomborrowedandreturned() == null) {
                    detail.setMomborrowedandreturned(new BigDecimal(0));
                }
                if (detail.getMomborrowedbutnotreturned() == null) {
                    detail.setMomborrowedbutnotreturned(new BigDecimal(0));
                }
                if (detail.getMomavailablestock() == null) {
                    detail.setMomavailablestock(new BigDecimal(0));
                }
                DateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
                Date documentdate = dft.parse(inOrOutBound.getMomdocumenttime());
                long num = time - documentdate.getTime();
                detail.setMomlendtime(new BigDecimal(num / 24 / 60 / 60 / 1000));
                if (detail.getMomredrush() == null || "".equals(detail.getMomredrush())) {
                    detail.setMomredrush("0");
                }
                if (detail.getMomperiodvalidity() == null || "".equals(detail.getMomperiodvalidity())) {
                    detail.setMomperiodvalidity(timestamp.toString());
                }
                if (detail.getMomborrowedandreturned() == null || "".equals(detail.getMomborrowedandreturned())) {
                    detail.setMomborrowedandreturned(new BigDecimal("0"));
                }
                if (detail.getMomborrowedbutnotreturned() == null || "".equals(detail.getMomborrowedbutnotreturned())) {
                    detail.setMomborrowedbutnotreturned(new BigDecimal("0"));
                }
                BigDecimal count = detail.getMomquantity();
                BigDecimal reduceQty = new BigDecimal("0");
                BigDecimal addQty = new BigDecimal("0");
                if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("0")) {
                    String selectQtySql = "select id,MomWeight momquantity from DGMOMPTDGMOMGLLJJJCSJWLMX where MomMaterialId='" + detail.getMommaterialid() + "' and MomQcNo='" + detail.getMominspectioncode() + "' and MomSku='" + detail.getMommaterialcode() + "' ORDER BY MOMORDERNO ";
                    List<MaterialMessage> qtys = jdbcutils.getForList(conn, MaterialMessage.class, selectQtySql);
                    if (qtys != null) {
                        for (MaterialMessage qty : qtys) {
                            if (count.compareTo(new BigDecimal("0")) == 0) {
                                break;
                            }
                            if (qty.getMomquantity().compareTo(count) >= 0) {
                                reduceQty = detail.getMomquantity();
                                count = new BigDecimal("0");
                            } else {
                                reduceQty = qty.getMomquantity();
                                addQty = count.subtract(reduceQty);
                                count = detail.getMomquantity().subtract(reduceQty);
                            }
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJJCSJWLMX set MomWeight=MomWeight-" + reduceQty + " where id='" + qty.getId() + "'";
                            Integer result4 = jdbcutils.update(conn, updateQtySql);
                        }

                    } else {
                        addQty = detail.getMomquantity().subtract(reduceQty);
                    }

                }
                String sql = "insert into DGMOMPTLJSLCRKMX(" +
                        "id," +
                        "ParentID," +
                        "mommaterialid," +
                        "momavailablestock," +
                        "momquantity," +
                        "momgoodsallocation," +
                        "momreservoirarea," +
                        "Momborrowedandreturned," +
                        "Momborrowedbutnotreturned," +
                        "momgoodsallocationname," +
                        "momreservoirareaname," +
                        "momInOrOutBoundTime," +
                        "mominspectioncode," +
                        "MomWorkOrderRemarks," +
                        "momredrush," +
                        "momlendtime," +
                        "momdatastate," +
                        "momperiodvalidity," +
                        "momwarehousingtype," +
                        "MomDeductionsQty," +
                        "MomWeldedParts," +
                        "MomTranshipmentHW," +
                        "MomTranshipmentKQ," +
                        "momisspecialuse," +
                        "momjobnumber," +
                        "MomComponentDrawing," +
                        "MomBakingCount," +
                        "MomOutboundId," +
                        "mominitialqty " +
                        ") values('" + sid + "','" + mid + "',?," + detail.getMomavailablestock().floatValue() + "," + detail.getMomquantity().floatValue() + ",?,?," + detail.getMomborrowedandreturned().floatValue() + "," + detail.getMomborrowedbutnotreturned().floatValue() + ",?,?,TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?," + detail.getMomredrush() + ",?,'0',TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,?,?)";
                Integer result1 = jdbcutils.update(conn, sql,
                        detail.getMommaterialid(),
                        detail.getMomgoodsallocation(),
                        detail.getMomreservoirarea(),
                        detail.getMomgoodsallocationname(),
                        detail.getMomreservoirareaname(),
                        detail.getMominspectioncode(),
                        detail.getMomnotes(),
                        detail.getMomlendtime(),
                        detail.getMomwarehousingtype(),
                        addQty.negate(),
                        detail.getMomweldedparts(),
                        detail.getMomtranshipmenthw(),
                        detail.getMomtranshipmentkq(),
                        detail.getMomisspecialuse(),
                        detail.getMomjobnumber(),
                        detail.getMomcomponentdrawing(),
                        detail.getMombakingcount() == null ? new BigDecimal("0") : detail.getMombakingcount(),
                        detail.getMomoutboundid(),
                        detail.getMominitialqty()
                );//新增出入库明细数据
                if (result1 == 0) {
                    JS.put("status", 511);
                    JS.put("info", "新增数据失败!");
                    throw new RuntimeException("新增数据失败!");
                }

                //焊材定额
//                if(inOrOutBound.getMomdocumentstatus().equals("3") && (inOrOutBound.getMomdocumenttype().equals("1"))){
//                    MaterialMessage message=jdbcutils.getInstance(conn,MaterialMessage.class,"select mommaterialname,MomMark momweldingmaterialgrade,MomSpecifications momspecifications from DGMOMPTDGMOMGLLJJCKGLJCSJWH where id=?",detail.getMommaterialid());
//                    BigDecimal useQty=jdbcutils.getValue(conn,"select nvl(sum(MOMINITIALQTY),0)  from DGMOMPTLJSLCRKMX mx,DGMOMPTDGMOMGLLJJCKGLSLCRK rk where rk.momdatastate=0 and mx.momdatastate=0 and  rk.id=mx.parentid and rk.MomDocumentStatus=1 and rk.MomDocumentType=1 and mx.MomMaterialId=? and mx.MomComponentDrawing=? ",detail.getMommaterialid(),partdrawNo);
//                    BigDecimal qty=jdbcutils.getValue(conn,"SELECT " +
//                            " *  " +
//                            "FROM " +
//                            " ( SELECT nvl(to_number(QUOTA),0) FROM DGMOMPTDGMOMGLFGMMATERSUM WHERE MOMPARTSDRAWINGNUMBER = ? AND MOMMRLNAME = ? AND instr(MOMMRLSPEC,?)>0  AND MOMMRLRAW = ? ORDER BY CREATEDATE DESC ) " +
//                            "WHERE " +
//                            " ROWNUM = 1",partdrawNo,message.getMommaterialname(),message.getMomspecifications(),message.getMomweldingmaterialgrade());
//                    if(useQty.compareTo(qty)>0)
//                        throw new RuntimeException("超出定额数量!");
//                }

                if (inOrOutBound.getMomdocumentstatus().equals("1") && (inOrOutBound.getMomdocumenttype().equals("0") || inOrOutBound.getMomdocumenttype().equals("6") || inOrOutBound.getMomdocumenttype().equals("7"))) {


                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        String did = UUID.randomUUID().toString();
                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                " ID , " +
                                " MOMAVAILABLESTOCK , " +
                                " MOMCREATEEDIT_CREATEDBY , " +
                                " MOMCREATEEDIT_CREATEDON , " +
                                " MOMDATASTATE , " +
                                " MOMLNOROUTBOUNDID , " +
                                " MOMLSABANDON , " +
                                " MOMPHYSICALLNVENTORY , " +
                                " MOMMATERIALID , " +
                                " MOMRESERVOIRAREAID , " +
                                " MOMWAREHOUSEID , " +
                                " MOMGOODSALLOCATIONID," +
                                " MomInspectionCode," +
                                " MomPeriodValidity," +
                                " MomBakingCount," +
                                " momjobnumber," +
                                "  MomPartNo," +
                                "MomIsGrant," +
                                "MomIsSpecialUse  " +
                                ") " +
                                "VALUES " +
                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),0,?,?,?,?)";
                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                                (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "0" : "1", detail.getMomisspecialuse());
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    } else {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                detail.getMomquantity() +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("1") && (inOrOutBound.getMomdocumenttype().equals("5") || inOrOutBound.getMomdocumenttype().equals("8"))) {
                    String selectQtySql = "select id,MOMPHYSICALLNVENTORY Momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) < 0) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        }
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                detail.getMomquantity() +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("6") && inOrOutBound.getMomdocumenttype().equals("4")) {//借入

                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());

                    Integer result2;
                    if (detail.getMomborrowedandreturned().compareTo(new BigDecimal("0")) == 0) {
                        if (InOrOutBound == null) {
                            String did = UUID.randomUUID().toString();
                            String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                    " ID , " +
                                    " MOMAVAILABLESTOCK , " +
                                    " MOMCREATEEDIT_CREATEDBY , " +
                                    " MOMCREATEEDIT_CREATEDON , " +
                                    " MOMDATASTATE , " +
                                    " MOMLNOROUTBOUNDID , " +
                                    " MOMLSABANDON , " +
                                    " MOMPHYSICALLNVENTORY , " +
                                    " MOMMATERIALID , " +
                                    " MOMRESERVOIRAREAID , " +
                                    " MOMWAREHOUSEID , " +
                                    " MOMGOODSALLOCATIONID,   " +
                                    " MomInspectionCode," +
                                    " MomPeriodValidity," +
                                    " Momjobnumber," +
                                    " mompartno," +
                                    "MomIsGrant  " +
                                    ") " +
                                    "VALUES " +
                                    " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                    detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
                            Integer result3 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                                    (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "1" : "0");
                            if (result3 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        } else {
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                    detail.getMomquantity() +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                    detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            Integer result4 = jdbcutils.update(conn, updateQtySql);
                            if (result4 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        }
                    } else {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("5") && inOrOutBound.getMomdocumenttype().equals("3")) {//借出
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        Integer result2;
                        if (detail.getMomborrowedandreturned().compareTo(new BigDecimal("0")) == 0) {
                            if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) == -1) {
                                JS.put("status", 511);
                                JS.put("info", "库存不足!");
                                throw new RuntimeException("库存不足!");
                            }
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                    detail.getMomquantity() +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                    detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            result2 = jdbcutils.update(conn, updateQtySql);

                        } else {
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                    detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                    detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            result2 = jdbcutils.update(conn, updateQtySql);
                        }
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("7") && inOrOutBound.getMomdocumenttype().equals("9")) {//转运
                    String selectKYQtySql = "select id,MOMAVAILABLESTOCK momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?  and MOMWAREHOUSEID=? and momdatastate='0' ";
                    List<InOrOutBound> InOrOutBound = jdbcutils.getForList(conn, InOrOutBound.class, selectKYQtySql, detail.getMommaterialid(), inOrOutBound.getMomborrowandlendunits());
                    String selectSWQtySql = "select id,MomPhysicallnventory momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and momdatastate='0' ";
                    InOrOutBound InOrOutBound1 = jdbcutils.getInstance(conn, InOrOutBound.class, selectSWQtySql, detail.getMommaterialid(), detail.getMomtranshipmentkq(), inOrOutBound.getMomborrowandlendunits(), detail.getMomtranshipmenthw(), detail.getMominspectioncode());

                    if (InOrOutBound == null || InOrOutBound1 == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        StringBuilder ids = new StringBuilder();
                        for (InOrOutBound in : InOrOutBound) {
                            ids.append("'" + in.getId() + "',");
                        }
                        String idstr = ids.substring(0, ids.length() - 1);
                        Integer result2;
                        String updateSWQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomquantity() + ",MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound1.getId() + "'";
                        result2 = jdbcutils.update(conn, updateSWQtySql);
                        String updateKYQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                detail.getMomquantity() +
                                ",MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id in(" + idstr + ")";
                        result2 = jdbcutils.update(conn, updateKYQtySql);
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("9")) {//转运

                    String selectKYQtySql = "select id,MOMAVAILABLESTOCK momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' ";
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectKYQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    String selectSWQtySql = "select id,MomPhysicallnventory momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' ";
                    InOrOutBound InOrOutBound1 = jdbcutils.getInstance(conn, InOrOutBound.class, selectSWQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound != null && InOrOutBound1 != null) {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                detail.getMomquantity() +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        jdbcutils.update(conn, updateQtySql);

                    } else {
                        String did = UUID.randomUUID().toString();
                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                " ID , " +
                                " MOMAVAILABLESTOCK , " +
                                " MOMCREATEEDIT_CREATEDBY , " +
                                " MOMCREATEEDIT_CREATEDON , " +
                                " MOMDATASTATE , " +
                                " MOMLNOROUTBOUNDID , " +
                                " MOMLSABANDON , " +
                                " MOMPHYSICALLNVENTORY , " +
                                " MOMMATERIALID , " +
                                " MOMRESERVOIRAREAID , " +
                                " MOMWAREHOUSEID , " +
                                " MOMGOODSALLOCATIONID," +
                                " MomInspectionCode," +
                                " MomPeriodValidity," +
                                " MomBakingCount  " +
                                ") " +
                                "VALUES " +
                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),0)";
                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                }
//                else if (inOrOutBound.getMomdocumentstatus().equals("4") && inOrOutBound.getMomdocumenttype().equals("2")) {
//                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?  and MOMWAREHOUSEID=?  ";
//                    List<InOrOutBound> InOrOutBound = jdbcutils.getForList(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), inOrOutBound.getMomwarehouse());
//
//                    if (InOrOutBound == null) {
//                        String did = UUID.randomUUID().toString();
//                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
//                                " ID , " +
//                                " MOMAVAILABLESTOCK , " +
//                                " MOMCREATEEDIT_CREATEDBY , " +
//                                " MOMCREATEEDIT_CREATEDON , " +
//                                " MOMDATASTATE , " +
//                                " MOMLNOROUTBOUNDID , " +
//                                " MOMLSABANDON , " +
//                                " MOMPHYSICALLNVENTORY , " +
//                                " MOMMATERIALID , " +
//                                " MOMRESERVOIRAREAID , " +
//                                " MOMWAREHOUSEID , " +
//                                " MOMGOODSALLOCATIONID," +
//                                " MomInspectionCode," +
//                                " MomPeriodValidity," +
//                                " MomBakingCount  " +
//                                ") " +
//                                "VALUES " +
//                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0',0" + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),0)";
//                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
//                        if (result2 == 0) {
//                            JS.put("status", 511);
//                            JS.put("info", "新增数据失败!");
//                            throw new RuntimeException("新增数据失败!");
//                        }
//                    } else {
//                        StringBuilder ids = new StringBuilder();
//                        for (InOrOutBound in : InOrOutBound) {
//                            ids.append("'" + in.getId() + "',");
//                        }
//                        String idstr = ids.substring(0, ids.length() - 1);
//                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
//                                detail.getMomquantity() + " ,MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id in(" + idstr + ")";
//                        Integer result2 = jdbcutils.update(conn, updateQtySql);
//                        if (result2 == 0) {
//                            JS.put("status", 511);
//                            JS.put("info", "新增数据失败!");
//                            throw new RuntimeException("新增数据失败!");
//                        }
//                    }
//                }
                else if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("2")) {
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF')  and MOMPHYSICALLNVENTORY>0 and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "") +
                            ((detail.getMombakingcount() != null && !detail.getMombakingcount().equals("")) == true ? (" AND MomBakingCount='" + detail.getMombakingcount() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        String did = UUID.randomUUID().toString();
                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                " ID , " +
                                " MOMAVAILABLESTOCK , " +
                                " MOMCREATEEDIT_CREATEDBY , " +
                                " MOMCREATEEDIT_CREATEDON , " +
                                " MOMDATASTATE , " +
                                " MOMLNOROUTBOUNDID , " +
                                " MOMLSABANDON , " +
                                " MOMPHYSICALLNVENTORY , " +
                                " MOMMATERIALID , " +
                                " MOMRESERVOIRAREAID , " +
                                " MOMWAREHOUSEID , " +
                                " MOMGOODSALLOCATIONID," +
                                " MomInspectionCode," +
                                " MomPeriodValidity," +
                                " MomBakingCount," +
                                " momjobnumber," +
                                "  MomPartNo," +
                                "MomIsGrant," +
                                "MomIsSpecialUse  " +
                                ") " +
                                "VALUES " +
                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?)";
                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode(), detail.getMombakingcount(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                                (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "0" : "1", detail.getMomisspecialuse());
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    } else {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                detail.getMomquantity() + " ,MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                }
//                else if (inOrOutBound.getMomdocumentstatus().equals("3") && inOrOutBound.getMomdocumenttype().equals("1")) {//库存 待出库
//                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?  and MOMWAREHOUSEID=? ";
//                    List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), inOrOutBound.getMomwarehouse());
//                    StringBuilder ids = new StringBuilder();
//                    for (InOrOutBound in : inOrOutBounds) {
//                        ids.append("'" + in.getId() + "',");
//                    }
//                    String idstr = ids.substring(0, ids.length() - 1);
//                    String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
//                            detail.getMomquantity() + " ,MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id in(" + idstr + ") and MOMAVAILABLESTOCK>0";
//                    Integer result2 = jdbcutils.update(conn, updateQtySql);
//                    if (result2 == 0) {
//                        JS.put("status", 511);
//                        JS.put("info", "新增数据失败!");
//                        throw new RuntimeException("新增数据失败!");
//                    }
//                }
                else if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("1")) {
                    String selectQtySql = "select id,momphysicallnventory momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MomPhysicallnventory>0 and momdatastate='0' " +
//                            (StringUtil.isNotEmpty(detail.getMomjobnumber()) ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
//                            (StringUtil.isNotEmpty(detail.getMomcomponentdrawing()) ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "") +
                            (StringUtil.isNotEmpty(detail.getMombakingcount()) ? (" AND MomBakingCount='" + detail.getMombakingcount() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) < 0) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        }
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + new Timestamp(new Date().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "' and MOMPHYSICALLNVENTORY>0";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                        // 查询是否需要更新烘机状态
                        String hjSql = "select count(1) count from DGMOMPTDGMOMGLLJJCKGLKCMX where (MOMWAREHOUSEID, MOMRESERVOIRAREAID) in (select MOMWAREHOUSEID,MOMRESERVOIRAREAID from DGMOMPTDGMOMGLLJJCKGLKCMX where ID = ?) and MOMPHYSICALLNVENTORY > 0";
                        BigDecimal countHj = jdbcutils.getValue(conn, hjSql, InOrOutBound.getId());
                        if (countHj == null || countHj.compareTo(BigDecimal.ZERO) == 0) {
                            //     count > 0 不改状态  count = 0 状态改为空闲中
                            String updateHjStatusSql = "update DGMOMPTDGMOMGLSYMHJGL set MOMDRYINGMACHINESTATUS = '0', MOMCREATEEDIT_LASTCHANGEDON = sysdate,  MOMCREATEEDIT_LASTCHANGEDBY = ? where MOMDATASTATE = 0 and MOMRESERVOIRAREAID = ?  and MOMWAREHOUSEID = ?";
                            jdbcutils.update(conn, updateHjStatusSql, curSession.getUserName(), detail.getMomreservoirarea(), InOrOutBound.getMomwarehouse());
                        }
                    }
                }
                Integer result3 = 1;
                if (detail.getMomquantity().compareTo(detail.getMomborrowedandreturned()) == 0) {
                    String updateDetailSql = " update DGMOMPTLJSLCRKMX set MomBy1='1' where id='" + sid + "'";
                    result3 = jdbcutils.update(conn, updateDetailSql);
                }

                if (result3 == 0) {
                    JS.put("status", 511);
                    JS.put("info", "新增数据失败!");
                    throw new RuntimeException("新增数据失败!");
                }
//                if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("1")) {
//                    String selectHBQtysql = "SELECT  " +
//                            "  sum( mx.MomPhysicallnventory )   " +
//                            "FROM  " +
//                            "  DGMOMPTDGMOMGLLJJCKGLKCMX mx,  " +
//                            "  DGMOMPTDGMOMGLLJJCKGLKQXX xx   " +
//                            "WHERE  " +
//                            "  mx.MOMRESERVOIRAREAID = xx.id   " +
////                            "  AND xx.MomReservoirAreaName LIKE '%烘焙%'   " +
//                            "  AND mx.MOMRESERVOIRAREAID = ?   " +
//                            "  AND mx.MOMDATASTATE = '0'";
//                    BigDecimal res = jdbcutils.getValue(conn, selectHBQtysql, detail.getMomreservoirarea());
//                    if (res != null && new BigDecimal("0").compareTo(res) == 0) {
//                        String updateStats = "update DGMOMPTDGMOMGLSYMHJGL set MomDryingMachineStatus='0' where MomReservoirAreaId=?";
//                        Integer res1 = jdbcutils.update(conn, updateStats, detail.getMomreservoirarea());
//                        if (res1 == 0) {
//                            JS.put("status", 511);
//                            JS.put("info", "新增数据失败!");
//                            throw new RuntimeException("新增数据失败!");
//                        }
//                    }
//                }
            }

            String selectMomBy1Sql = "select momBy1 from DGMOMPTLJSLCRKMX where parentid='" + mid + "'";
            List<InOrOutBoundDetail> list = jdbcutils.getForList(conn, InOrOutBoundDetail.class, selectMomBy1Sql);
            if (list.size() == 1 && list.get(0).getMomby1() != null && "1".equals(list.get(0).getMomby1())) {
                String updateDetailSql = " update DGMOMPTDGMOMGLLJJCKGLSLCRK set MomDocumentStatus='1' where id='" + mid + "'";
                Integer result3 = jdbcutils.update(conn, updateDetailSql);
                if (result3 == 0) {
                    JS.put("status", 511);
                    JS.put("info", "新增数据失败!");
                    throw new RuntimeException("新增数据失败!");
                }
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject insertInOrOutBound(Connection conn, InOrOutBound inOrOutBound) throws Exception {
        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("status", 200);
        try {
            String jobnumber = "";
            String partdrawNo = "";
            if (inOrOutBound.getMomjobnumber() != null && !inOrOutBound.getMomjobnumber().equals("")) {
                jobnumber = inOrOutBound.getMomjobnumber();
            }
            if (inOrOutBound.getMomcomponentdrawing() != null && !inOrOutBound.getMomcomponentdrawing().equals("")) {
                partdrawNo = inOrOutBound.getMomcomponentdrawing();
            }
            String mid = UUID.randomUUID().toString();
            //检验编号
            StringBuilder noSql = new StringBuilder(documentNoCountSql);
            List<InOrOutBound> countNo = jdbcutils.getForList(conn, InOrOutBound.class, noSql.toString(), inOrOutBound.getMomnumber());
            if (countNo != null && new BigDecimal("0").compareTo(new BigDecimal(countNo.size())) == -1) {
                String code = ((InOrOutBound) getCodeMessage(inOrOutBound.getMomdocumenttime().replace("-", ""), inOrOutBound.getMomdocumenttype()).get("data")).getMomnumber();
                JS.put("info", code);
                inOrOutBound.setMomnumber(code);
            } else {
                JS.put("info", inOrOutBound.getMomnumber());
            }
            String momsteelsealnumber = jdbcutils.getValue(conn, getMomSteelSealNumberSql, inOrOutBound.getMomapplicantid());
            List<InOrOutBoundDetail> details = inOrOutBound.getDetails();
            Integer result = jdbcutils.update(conn, insertInOrOutBoundMainSql,
                    mid,
                    inOrOutBound.getMomnumber(),
                    inOrOutBound.getMomdocumenttype(),
                    inOrOutBound.getMomwarehouse(),
                    inOrOutBound.getMomwarehousename(),
                    inOrOutBound.getMomhandledby(),
                    inOrOutBound.getMomapplicant(),
                    inOrOutBound.getMomissuedby(),
                    inOrOutBound.getMomassignmentgroup(),
                    jobnumber,
                    inOrOutBound.getMomprocessname(),
                    partdrawNo,
                    inOrOutBound.getMomdocumentstatus(),
                    inOrOutBound.getMomdocumenttime(),
                    inOrOutBound.getMomborrowandlendunits(),
                    inOrOutBound.getMomborrowandlendunitsname(),
                    0,
                    inOrOutBound.getMomnotes(),
                    inOrOutBound.getMomreportlossestype(),
                    inOrOutBound.getMomreviewer(),
                    inOrOutBound.getMomscrapno(),
                    inOrOutBound.getMomprocessnumber(),
                    inOrOutBound.getMomcompdrawno(),
                    inOrOutBound.getMomweldedparts(),
                    momsteelsealnumber,
                    inOrOutBound.getMomapplicantid(),
                    inOrOutBound.getTaskId(),
                    UserData.getInstance().getUserData(),
                    new UserData().getNowTime().toString(),
                    inOrOutBound.getMomClaimType(),
                    inOrOutBound.getMomWps(),
                    inOrOutBound.getMomProcessNo(),
                    inOrOutBound.getMomProcessContent(),
                    inOrOutBound.getMomWeldNumber(),
                    inOrOutBound.getMomTransferCardNumber(),
                    inOrOutBound.getMomWelderId(),
                    inOrOutBound.getMomWelderName()
            );//新增出入库主表数据
            if (result == 0) {
                JS.put("status", 511);
                JS.put("info", "新增数据失败!");
                throw new RuntimeException("新增数据失败!");
            }
            for (InOrOutBoundDetail detail : details) {
                String sid = UUID.randomUUID().toString();
                Date d = new Date(); //系统时间

                long time = d.getTime();

                Timestamp timestamp = new Timestamp(time);
                String momperiodvalidity = detail.getMomperiodvalidity() == null || detail.getMomperiodvalidity().equals("") ? timestamp.toString() : detail.getMomperiodvalidity();
                if (detail.getMomborrowedandreturned() == null) {
                    detail.setMomborrowedandreturned(new BigDecimal(0));
                }
                if (detail.getMomborrowedbutnotreturned() == null) {
                    detail.setMomborrowedbutnotreturned(new BigDecimal(0));
                }
                if (detail.getMomavailablestock() == null) {
                    detail.setMomavailablestock(new BigDecimal(0));
                }
                DateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
                Date documentdate = dft.parse(inOrOutBound.getMomdocumenttime());
                long num = time - documentdate.getTime();
                detail.setMomlendtime(new BigDecimal(num / 24 / 60 / 60 / 1000));
                if (detail.getMomredrush() == null || "".equals(detail.getMomredrush())) {
                    detail.setMomredrush("0");
                }
                if (detail.getMomperiodvalidity() == null || "".equals(detail.getMomperiodvalidity())) {
                    detail.setMomperiodvalidity(timestamp.toString());
                }
                if (detail.getMomborrowedandreturned() == null || "".equals(detail.getMomborrowedandreturned())) {
                    detail.setMomborrowedandreturned(new BigDecimal("0"));
                }
                if (detail.getMomborrowedbutnotreturned() == null || "".equals(detail.getMomborrowedbutnotreturned())) {
                    detail.setMomborrowedbutnotreturned(new BigDecimal("0"));
                }
                BigDecimal count = detail.getMomquantity();
                BigDecimal reduceQty = new BigDecimal("0");
                BigDecimal addQty = new BigDecimal("0");
                if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("0")) {
                    String selectQtySql = "select id,MomWeight momquantity from DGMOMPTDGMOMGLLJJJCSJWLMX where MomMaterialId='" + detail.getMommaterialid() + "' and MomQcNo='" + detail.getMominspectioncode() + "' and MomSku='" + detail.getMommaterialcode() + "' ORDER BY MOMORDERNO ";
                    List<MaterialMessage> qtys = jdbcutils.getForList(conn, MaterialMessage.class, selectQtySql);
                    if (qtys != null) {
                        for (MaterialMessage qty : qtys) {
                            if (count.compareTo(new BigDecimal("0")) == 0) {
                                break;
                            }
                            if (qty.getMomquantity().compareTo(count) >= 0) {
                                reduceQty = detail.getMomquantity();
                                count = new BigDecimal("0");
                            } else {
                                reduceQty = qty.getMomquantity();
                                addQty = count.subtract(reduceQty);
                                count = detail.getMomquantity().subtract(reduceQty);
                            }
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJJCSJWLMX set MomWeight=MomWeight-" + reduceQty + " where id='" + qty.getId() + "'";
                            Integer result4 = jdbcutils.update(conn, updateQtySql);
                        }

                    } else {
                        addQty = detail.getMomquantity().subtract(reduceQty);
                    }

                }
                String sql = "insert into DGMOMPTLJSLCRKMX(" +
                        "id," +
                        "ParentID," +
                        "mommaterialid," +
                        "momavailablestock," +
                        "momquantity," +
                        "momgoodsallocation," +
                        "momreservoirarea," +
                        "Momborrowedandreturned," +
                        "Momborrowedbutnotreturned," +
                        "momgoodsallocationname," +
                        "momreservoirareaname," +
                        "momInOrOutBoundTime," +
                        "mominspectioncode," +
                        "MomWorkOrderRemarks," +
                        "momredrush," +
                        "momlendtime," +
                        "momdatastate," +
                        "momperiodvalidity," +
                        "momwarehousingtype," +
                        "MomDeductionsQty," +
                        "MomWeldedParts," +
                        "MomTranshipmentHW," +
                        "MomTranshipmentKQ," +
                        "momisspecialuse," +
                        "momjobnumber," +
                        "MomComponentDrawing," +
                        "MomBakingCount," +
                        "MomOutboundId," +
                        "mominitialqty " +
                        ") values('" + sid + "','" + mid + "',?," + detail.getMomavailablestock().floatValue() + "," + detail.getMomquantity().floatValue() + ",?,?," + detail.getMomborrowedandreturned().floatValue() + "," + detail.getMomborrowedbutnotreturned().floatValue() + ",?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?," + detail.getMomredrush() + ",?,'0',TO_TIMESTAMP('" + detail.getMomperiodvalidity() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,?,?)";
                Integer result1 = jdbcutils.update(conn, sql,
                        detail.getMommaterialid(),
                        detail.getMomgoodsallocation(),
                        detail.getMomreservoirarea(),
                        detail.getMomgoodsallocationname(),
                        detail.getMomreservoirareaname(),
                        detail.getMominspectioncode(),
                        detail.getMomnotes(),
                        detail.getMomlendtime(),
                        detail.getMomwarehousingtype(),
                        addQty.negate(),
                        detail.getMomweldedparts(),
                        detail.getMomtranshipmenthw(),
                        detail.getMomtranshipmentkq(),
                        detail.getMomisspecialuse(),
                        detail.getMomjobnumber(),
                        detail.getMomcomponentdrawing(),
                        detail.getMombakingcount() == null ? new BigDecimal("0") : detail.getMombakingcount(),
                        detail.getMomoutboundid(),
                        detail.getMominitialqty()
                );//新增出入库明细数据
                if (result1 == 0) {
                    JS.put("status", 511);
                    JS.put("info", "新增数据失败!");
                    throw new RuntimeException("新增数据失败!");
                }
                if (inOrOutBound.getMomdocumentstatus().equals("1") && (inOrOutBound.getMomdocumenttype().equals("0") || inOrOutBound.getMomdocumenttype().equals("6") || inOrOutBound.getMomdocumenttype().equals("7"))) {
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        String did = UUID.randomUUID().toString();
                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                " ID , " +
                                " MOMAVAILABLESTOCK , " +
                                " MOMCREATEEDIT_CREATEDBY , " +
                                " MOMCREATEEDIT_CREATEDON , " +
                                " MOMDATASTATE , " +
                                " MOMLNOROUTBOUNDID , " +
                                " MOMLSABANDON , " +
                                " MOMPHYSICALLNVENTORY , " +
                                " MOMMATERIALID , " +
                                " MOMRESERVOIRAREAID , " +
                                " MOMWAREHOUSEID , " +
                                " MOMGOODSALLOCATIONID," +
                                " MomInspectionCode," +
                                " MomPeriodValidity," +
                                " MomBakingCount," +
                                " momjobnumber," +
                                "  MomPartNo," +
                                "MomIsGrant," +
                                "MomIsSpecialUse  " +
                                ") " +
                                "VALUES " +
                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),0,?,?,?,?)";
                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                                (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "0" : "1", detail.getMomisspecialuse());
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    } else {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                detail.getMomquantity() +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("1") && (inOrOutBound.getMomdocumenttype().equals("5") || inOrOutBound.getMomdocumenttype().equals("8"))) {
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF')" +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
//                        if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) < 0) {
//                            JS.put("status", 511);
//                            JS.put("info", "库存不足!");
//                            throw new RuntimeException("库存不足!");
//                        }
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                detail.getMomquantity() +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("6") && inOrOutBound.getMomdocumenttype().equals("4")) {//借入

                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());

                    Integer result2;
                    if (detail.getMomborrowedandreturned().compareTo(new BigDecimal("0")) == 0) {
                        if (InOrOutBound == null) {
                            String did = UUID.randomUUID().toString();
                            String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                    " ID , " +
                                    " MOMAVAILABLESTOCK , " +
                                    " MOMCREATEEDIT_CREATEDBY , " +
                                    " MOMCREATEEDIT_CREATEDON , " +
                                    " MOMDATASTATE , " +
                                    " MOMLNOROUTBOUNDID , " +
                                    " MOMLSABANDON , " +
                                    " MOMPHYSICALLNVENTORY , " +
                                    " MOMMATERIALID , " +
                                    " MOMRESERVOIRAREAID , " +
                                    " MOMWAREHOUSEID , " +
                                    " MOMGOODSALLOCATIONID,   " +
                                    " MomInspectionCode," +
                                    " MomPeriodValidity," +
                                    " Momjobnumber," +
                                    " mompartno," +
                                    "MomIsGrant  " +
                                    ") " +
                                    "VALUES " +
                                    " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                    detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
                            Integer result3 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                                    (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "1" : "0");
                            if (result3 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        } else {
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                    detail.getMomquantity() +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                    detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            Integer result4 = jdbcutils.update(conn, updateQtySql);
                            if (result4 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        }
                    } else {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("5") && inOrOutBound.getMomdocumenttype().equals("3")) {//借出
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        Integer result2;
                        if (detail.getMomborrowedandreturned().compareTo(new BigDecimal("0")) == 0) {
                            if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) == -1) {
                                JS.put("status", 511);
                                JS.put("info", "库存不足!");
                                throw new RuntimeException("库存不足!");
                            }
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                    detail.getMomquantity() +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                    detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            result2 = jdbcutils.update(conn, updateQtySql);

                        } else {
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                    detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                    detail.getMomborrowedandreturned().subtract(detail.getHasreturned()) + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            result2 = jdbcutils.update(conn, updateQtySql);
                        }
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("7") && inOrOutBound.getMomdocumenttype().equals("9")) {//转运
                    String selectKYQtySql = "select id,MOMAVAILABLESTOCK momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?  and MOMWAREHOUSEID=? and momdatastate='0' ";
                    List<InOrOutBound> InOrOutBound = jdbcutils.getForList(conn, InOrOutBound.class, selectKYQtySql, detail.getMommaterialid(), inOrOutBound.getMomborrowandlendunits());
                    String selectSWQtySql = "select id,MomPhysicallnventory momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and momdatastate='0' ";
                    InOrOutBound InOrOutBound1 = jdbcutils.getInstance(conn, InOrOutBound.class, selectSWQtySql, detail.getMommaterialid(), detail.getMomtranshipmentkq(), inOrOutBound.getMomborrowandlendunits(), detail.getMomtranshipmenthw(), detail.getMominspectioncode());

                    if (InOrOutBound == null || InOrOutBound1 == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        StringBuilder ids = new StringBuilder();
                        for (InOrOutBound in : InOrOutBound) {
                            ids.append("'" + in.getId() + "',");
                        }
                        String idstr = ids.substring(0, ids.length() - 1);
                        Integer result2;
                        String updateSWQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                detail.getMomquantity() + ",MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound1.getId() + "'";
                        result2 = jdbcutils.update(conn, updateSWQtySql);
                        String updateKYQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                detail.getMomquantity() +
                                ",MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id in(" + idstr + ")";
                        result2 = jdbcutils.update(conn, updateKYQtySql);
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("9")) {//转运

                    String selectKYQtySql = "select id,MOMAVAILABLESTOCK momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' ";
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectKYQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    String selectSWQtySql = "select id,MomPhysicallnventory momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' ";
                    InOrOutBound InOrOutBound1 = jdbcutils.getInstance(conn, InOrOutBound.class, selectSWQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound != null && InOrOutBound1 != null) {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                detail.getMomquantity() +
                                " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        jdbcutils.update(conn, updateQtySql);

                    } else {
                        String did = UUID.randomUUID().toString();
                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                " ID , " +
                                " MOMAVAILABLESTOCK , " +
                                " MOMCREATEEDIT_CREATEDBY , " +
                                " MOMCREATEEDIT_CREATEDON , " +
                                " MOMDATASTATE , " +
                                " MOMLNOROUTBOUNDID , " +
                                " MOMLSABANDON , " +
                                " MOMPHYSICALLNVENTORY , " +
                                " MOMMATERIALID , " +
                                " MOMRESERVOIRAREAID , " +
                                " MOMWAREHOUSEID , " +
                                " MOMGOODSALLOCATIONID," +
                                " MomInspectionCode," +
                                " MomPeriodValidity," +
                                " MomBakingCount  " +
                                ") " +
                                "VALUES " +
                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),0)";
                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                }
//                else if (inOrOutBound.getMomdocumentstatus().equals("4") && inOrOutBound.getMomdocumenttype().equals("2")) {
//                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?  and MOMWAREHOUSEID=?  ";
//                    List<InOrOutBound> InOrOutBound = jdbcutils.getForList(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), inOrOutBound.getMomwarehouse());
//
//                    if (InOrOutBound == null) {
//                        String did = UUID.randomUUID().toString();
//                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
//                                " ID , " +
//                                " MOMAVAILABLESTOCK , " +
//                                " MOMCREATEEDIT_CREATEDBY , " +
//                                " MOMCREATEEDIT_CREATEDON , " +
//                                " MOMDATASTATE , " +
//                                " MOMLNOROUTBOUNDID , " +
//                                " MOMLSABANDON , " +
//                                " MOMPHYSICALLNVENTORY , " +
//                                " MOMMATERIALID , " +
//                                " MOMRESERVOIRAREAID , " +
//                                " MOMWAREHOUSEID , " +
//                                " MOMGOODSALLOCATIONID," +
//                                " MomInspectionCode," +
//                                " MomPeriodValidity," +
//                                " MomBakingCount  " +
//                                ") " +
//                                "VALUES " +
//                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0',0" + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),0)";
//                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
//                        if (result2 == 0) {
//                            JS.put("status", 511);
//                            JS.put("info", "新增数据失败!");
//                            throw new RuntimeException("新增数据失败!");
//                        }
//                    } else {
//                        StringBuilder ids = new StringBuilder();
//                        for (InOrOutBound in : InOrOutBound) {
//                            ids.append("'" + in.getId() + "',");
//                        }
//                        String idstr = ids.substring(0, ids.length() - 1);
//                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
//                                detail.getMomquantity() + " ,MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id in(" + idstr + ")";
//                        Integer result2 = jdbcutils.update(conn, updateQtySql);
//                        if (result2 == 0) {
//                            JS.put("status", 511);
//                            JS.put("info", "新增数据失败!");
//                            throw new RuntimeException("新增数据失败!");
//                        }
//                    }
//                }
                else if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("2")) {
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MOMPHYSICALLNVENTORY>0 and momdatastate='0' " +
                            ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                            ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "") +
                            ((detail.getMombakingcount() != null && !detail.getMombakingcount().equals("")) == true ? (" AND MomBakingCount='" + detail.getMombakingcount() + "'") : "");
                    InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (InOrOutBound == null) {
                        String did = UUID.randomUUID().toString();
                        String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                                " ID , " +
                                " MOMAVAILABLESTOCK , " +
                                " MOMCREATEEDIT_CREATEDBY , " +
                                " MOMCREATEEDIT_CREATEDON , " +
                                " MOMDATASTATE , " +
                                " MOMLNOROUTBOUNDID , " +
                                " MOMLSABANDON , " +
                                " MOMPHYSICALLNVENTORY , " +
                                " MOMMATERIALID , " +
                                " MOMRESERVOIRAREAID , " +
                                " MOMWAREHOUSEID , " +
                                " MOMGOODSALLOCATIONID," +
                                " MomInspectionCode," +
                                " MomPeriodValidity," +
                                " MomBakingCount," +
                                " momjobnumber," +
                                "  MomPartNo," +
                                "MomIsGrant," +
                                "MomIsSpecialUse  " +
                                ") " +
                                "VALUES " +
                                " ('" + did + "'," + detail.getMomquantity().floatValue() + ",'" + curSession.getUserName() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + sid + "','0'," +
                                detail.getMomquantity().floatValue() + ",?,?,?,?,?,TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?)";
                        Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode(), detail.getMombakingcount(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                                (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "0" : "1", detail.getMomisspecialuse());
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    } else {
                        String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                detail.getMomquantity() + " ,MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                        Integer result2 = jdbcutils.update(conn, updateQtySql);
                        if (result2 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("3") && inOrOutBound.getMomdocumenttype().equals("1")) {//库存 待出库
                    String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?  and MOMWAREHOUSEID=? and momdatastate='0' ";
                    List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), inOrOutBound.getMomwarehouse());
                    StringBuilder ids = new StringBuilder();
                    for (InOrOutBound in : inOrOutBounds) {
                        ids.append("'" + in.getId() + "',");
                    }
                    String idstr = ids.substring(0, ids.length() - 1);
                    String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                            detail.getMomquantity() + " ,MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id in(" + idstr + ") and MOMAVAILABLESTOCK>0";
                    Integer result2 = jdbcutils.update(conn, updateQtySql);
                    if (result2 == 0) {
                        JS.put("status", 511);
                        JS.put("info", "新增数据失败!");
                        throw new RuntimeException("新增数据失败!");
                    }
                } else if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("1")) {

                    String selectQtySql = "select id,momphysicallnventory momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF') and MomPhysicallnventory>0 and momdatastate='0' order by momquantity ";
                    List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                    if (inOrOutBounds == null) {
                        JS.put("status", 511);
                        JS.put("info", "库存不足!");
                        throw new RuntimeException("库存不足!");
                    } else {
                        BigDecimal momquantity = inOrOutBounds.stream().map(InOrOutBound::getMomquantity).reduce(BigDecimal.ZERO, BigDecimal::add);
                        BigDecimal reMomQuantity = detail.getMomquantity();


                        if (momquantity.compareTo(detail.getMomquantity()) < 0) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        }
                        for (InOrOutBound in : inOrOutBounds) {
                            BigDecimal updateMomQuantity = reMomQuantity;
                            if (reMomQuantity.compareTo(BigDecimal.ZERO) == 0)
                                break;
                            if (reMomQuantity.compareTo(in.getMomquantity()) == 1) {
                                updateMomQuantity = in.getMomquantity();
                            }
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                    updateMomQuantity + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id=? and MomPhysicallnventory>0";
                            Integer result2 = jdbcutils.update(conn, updateQtySql, in.getId());
                            if (result2 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                            // 查询是否需要更新烘机状态
                            String hjSql = "select count(1) count from DGMOMPTDGMOMGLLJJCKGLKCMX where (MOMWAREHOUSEID, MOMRESERVOIRAREAID) in (select MOMWAREHOUSEID,MOMRESERVOIRAREAID from DGMOMPTDGMOMGLLJJCKGLKCMX where ID = ?) and MOMPHYSICALLNVENTORY > 0";
                            BigDecimal countHj = jdbcutils.getValue(conn, hjSql, in.getId());
                            if (countHj == null || countHj.compareTo(BigDecimal.ZERO) == 0) {
                                //     count > 0 不改状态  count = 0 状态改为空闲中
                                String updateHjStatusSql = "update DGMOMPTDGMOMGLSYMHJGL set MOMDRYINGMACHINESTATUS = '0', MOMCREATEEDIT_LASTCHANGEDON = sysdate,  MOMCREATEEDIT_LASTCHANGEDBY = ? where MOMDATASTATE = 0 and MOMRESERVOIRAREAID = ?  and MOMWAREHOUSEID = ?";
                                jdbcutils.update(conn, updateHjStatusSql, curSession.getUserName(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse());
                            }
                            reMomQuantity = reMomQuantity.subtract(updateMomQuantity);
                        }

                    }
                }
                Integer result3 = 1;
                if (detail.getMomquantity().compareTo(detail.getMomborrowedandreturned()) == 0) {
                    String updateDetailSql = " update DGMOMPTLJSLCRKMX set MomBy1='1' where id='" + sid + "'";
                    result3 = jdbcutils.update(conn, updateDetailSql);
                }

                if (result3 == 0) {
                    JS.put("status", 511);
                    JS.put("info", "新增数据失败!");
                    throw new RuntimeException("新增数据失败!");
                }
                if (inOrOutBound.getMomdocumentstatus().equals("1") && inOrOutBound.getMomdocumenttype().equals("1")) {
                    String selectHBQtysql = "SELECT  " +
                            "  sum( mx.MomPhysicallnventory )   " +
                            "FROM  " +
                            "  DGMOMPTDGMOMGLLJJCKGLKCMX mx,  " +
                            "  DGMOMPTDGMOMGLLJJCKGLKQXX xx   " +
                            "WHERE  " +
                            "  mx.MOMRESERVOIRAREAID = xx.id   " +
                            "  AND xx.MomReservoirAreaName LIKE '%烘焙%'   " +
                            "  AND mx.MOMRESERVOIRAREAID = ?   " +
                            "  AND mx.MOMDATASTATE = '0'";
                    BigDecimal res = jdbcutils.getValue(conn, selectHBQtysql, detail.getMomreservoirarea());
                    if (res != null && new BigDecimal("0").compareTo(res) == 0) {
                        String updateStats = "update DGMOMPTDGMOMGLSYMHJGL set MomDryingMachineStatus='0' where MomReservoirAreaId=?";
                        Integer res1 = jdbcutils.update(conn, updateStats, detail.getMomreservoirarea());
                        if (res1 == 0) {
                            JS.put("status", 511);
                            JS.put("info", "新增数据失败!");
                            throw new RuntimeException("新增数据失败!");
                        }
                    }
                }
            }

            String selectMomBy1Sql = "select momBy1 from DGMOMPTLJSLCRKMX where parentid='" + mid + "'";
            List<InOrOutBoundDetail> list = jdbcutils.getForList(conn, InOrOutBoundDetail.class, selectMomBy1Sql);
            if (list.size() == 1 && list.get(0).getMomby1() != null && "1".equals(list.get(0).getMomby1())) {
                String updateDetailSql = " update DGMOMPTDGMOMGLLJJCKGLSLCRK set MomDocumentStatus='1' where id='" + mid + "'";
                Integer result3 = jdbcutils.update(conn, updateDetailSql);
                if (result3 == 0) {
                    JS.put("status", 511);
                    JS.put("info", "新增数据失败!");
                    throw new RuntimeException("新增数据失败!");
                }
            }

        } finally {
            return JS;
        }
    }

    //    private InOrOutBound saveQty(Connection conn,InOrOutBound  inOrOutBound,InOrOutBoundDetail detail) throws RuntimeException{
//        String selectQtySql="select id,MOMAVAILABLESTOCK momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=?";
//        InOrOutBound InOrOutBound= jdbcutils.getInstance(conn,InOrOutBound.class,selectQtySql,detail.getMommaterialid(), detail.getMomreservoirarea(),inOrOutBound.getMomwarehouse(),detail.getMomgoodsallocation());
//        if(InOrOutBound==null) {
//            JS.put("status", 511);
//            JS.put("info", "库存不足!");
//            throw new RuntimeException("库存不足!");
//        }else {
//            if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) == -1) {
//                JS.put("status", 511);
//                JS.put("info", "库存不足!");
//                throw new RuntimeException("库存不足!");
//            }
//        }
//    }

    /**
     * 获取编码
     *
     * @param nowdate
     * @param status
     * @return
     */
    @Override
    public JSONObject getCodeMessage(String nowdate, String status) {
        CafSession curSession = CAFContext.current.getCurrentSession();
        InOrOutBound inOrOutBound = new InOrOutBound();
        if ("0".equals(status) || "5".equals(status) || "6".equals(status) || "7".equals(status) || "4".equals(status) || "3".equals(status) || "9".equals(status)) {
            inOrOutBound.setMomhandledby(curSession.getUserName());//经手人
        } else if ("1".equals(status) || "2".equals(status) || "8".equals(status)) {
            inOrOutBound.setMomapplicant(curSession.getUserName());//申请人
            inOrOutBound.setMomhandledby(curSession.getUserName());//经手人
            inOrOutBound.setMomapplicantid(curSession.getUserId());
        }

        // warehousingData.setMomhandledbyid(curSession.getUserId());
        JSONObject JS = new JSONObject();
        JS.put("info", "获取编码成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取当天新增前的最大编码
            String nowdate1 = "%" + nowdate + "%";
            String codenumber;
            if (status.equals("0") || status.equals("1") || status.equals("7") || status.equals("8"))
                codenumber = jdbcutils.getValue(conn, getMaxCodeSql, 14, status, nowdate1);
            else
                codenumber = jdbcutils.getValue(conn, getMaxCodeSql, 12, status, nowdate1);
            String code = "";
            Integer integer = 0;
            if (codenumber != null && !"".equals(codenumber)) {
                integer = Integer.parseInt(codenumber) + 1;
            }
            String s = integer.toString();
            if (status.equals("0") || Integer.parseInt(status) == 0 || status == "0") {//生成入库编码
                code = setCode("SLRKD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("1") || Integer.parseInt(status) == 1 || status == "1") {//生成出库编码
                code = setCode("SLCKD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("2") || Integer.parseInt(status) == 2 || status == "2") {//生成退库编码
                code = setCode("TKD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("3") || Integer.parseInt(status) == 3 || status == "3") {//生成借出编码
                code = setCode("JCD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("4") || Integer.parseInt(status) == 4 || status == "4") {//生成借入编码
                code = setCode("JRD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("5") || Integer.parseInt(status) == 5 || status == "5") {//生成报损编码
                code = setCode("BSD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("6") || Integer.parseInt(status) == 6 || status == "6") {//生成报溢编码
                code = setCode("BYD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("7") || Integer.parseInt(status) == 7 || status == "7") {
                code = setCode("QTRKD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("8") || Integer.parseInt(status) == 8 || status == "8") {
                code = setCode("QTCKD", codenumber, code, nowdate, s, integer);
            } else if (status.equals("9") || Integer.parseInt(status) == 9 || status == "9") {
                code = setCode("ZYD", codenumber, code, nowdate, s, integer);
            }
            inOrOutBound.setMomnumber(code);
            Date d = new Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602,这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
            inOrOutBound.setMomdocumenttype(status);//单据类型
            inOrOutBound.setMomdocumenttime(timestamp.toString());//生成单据时间
            inOrOutBound.setMomassignmentgroup(jdbcutils.getValue(conn, sql1, curSession.getUserId()));//获取所属班组
            InOrOutBound houseData = jdbcutils.getInstance(conn, InOrOutBound.class, " select MOMWAREHOUSEID momwarehouse,MOMWAREHOUSENAME momwarehousename from DGMOMPTDGMOMGLLXRYFZXX where id=?", new UserData().getUserIDData());
            if (houseData != null) {
                inOrOutBound.setMomwarehouse(StringUtil.isNotEmpty(houseData.getMomwarehouse()) ? "" : (houseData.getMomwarehouse().contains(",") ? houseData.getMomwarehouse().split(",")[0] : houseData.getMomwarehouse()));
                inOrOutBound.setMomwarehousename(StringUtil.isNotEmpty(houseData.getMomwarehouse()) ? "" : (houseData.getMomwarehouse().contains(",") ? houseData.getMomwarehouse().split(",")[0] : houseData.getMomwarehouse()));
                inOrOutBound.setMomborrowandlendunits(StringUtil.isNotEmpty(houseData.getMomwarehouse()) ? "" : (houseData.getMomwarehouse().contains(",") ? houseData.getMomwarehouse().split(",")[0] : houseData.getMomwarehouse()));
                inOrOutBound.setMomborrowandlendunitsname(StringUtil.isNotEmpty(houseData.getMomwarehouse()) ? "" : (houseData.getMomwarehouse().contains(",") ? houseData.getMomwarehouse().split(",")[0] : houseData.getMomwarehouse()));
            }
            String momreviewer = jdbcutils.getValue(conn, "SELECT DISTINCT " +
                    " gu.NAME_CHS momreviewer " +
                    "FROM " +
                    " DGMOMPTABOUTUSERS rs " +
                    " LEFT JOIN GSPUSER gu ON gu.id = rs.MOMEMPLOYEEID  " +
                    "WHERE " +
                    " PARENTID IN ( SELECT PARENTID FROM DGMOMPTABOUTUSERS WHERE MOMEMPLOYEEID = ? AND MOMDATASTATE = 0 AND ROWNUM = 1 )  " +
                    " AND MOMISTEAMLEADER =1", curSession.getUserId());
            if (StringUtil.isNotEmpty(momreviewer))
                inOrOutBound.setMomreviewer(momreviewer);
            else
                throw new RuntimeException("未查到用户班组长，请设置后重试!");
            JS.put("data", inOrOutBound);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            } else
                JS.put("info", "编码获取失败！");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //复制
    @Override
    public JSONObject copyInOrOutBound(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "复制数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            InOrOutBound inOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, getInOrOutBoundListSqlById, id);//通过id获取主表数据
            List<InOrOutBoundDetail> details = jdbcutils.getForList(conn, InOrOutBoundDetail.class, getInOrOutBoundSubListSqlById, id);//通过id获取子表数据
            inOrOutBound.setDetails(details);
            LocalDate date = LocalDate.now();
            JSONObject js = getCodeMessage(date.toString().replace("-", ""), inOrOutBound.getMomdocumenttype());//获取编码
            inOrOutBound.setMomnumber(((InOrOutBound) js.get("data")).getMomnumber());//单据编号
            if (inOrOutBound.getMomdocumenttype().equals("0") || inOrOutBound.getMomdocumenttype().equals("5") || inOrOutBound.getMomdocumenttype().equals("6")) {
                inOrOutBound.setMomhandledby(((InOrOutBound) js.get("data")).getMomhandledby());//经手人
            } else if (inOrOutBound.getMomdocumenttype().equals("1") || inOrOutBound.getMomdocumenttype().equals("3") || inOrOutBound.getMomdocumenttype().equals("2") || inOrOutBound.getMomdocumenttype().equals("4")) {
                inOrOutBound.setMomapplicant(((InOrOutBound) js.get("data")).getMomapplicant());//申请人
            }

            inOrOutBound.setMomdocumentstatus("0");//单据状态
            for (int i = 0; i < details.size(); i++) {
                if (inOrOutBound.getMomdocumenttype().equals("3") || inOrOutBound.getMomdocumenttype().equals("4")) {
                    details.get(i).setMomborrowedandreturned(new BigDecimal("0"));
                    details.get(i).setMomborrowedbutnotreturned(details.get(i).getMomquantity());
                }
                details.get(i).setMomredrush("0");//设置子表红冲状态
            }
            inOrOutBound.setMomassignmentgroup(((InOrOutBound) js.get("data")).getMomassignmentgroup());//所属班组
            JSONObject json = insertInOrOutBound(inOrOutBound);//调用insertInOrOutBound方法进行数据新增
            if ((Integer) json.get("status") == 200) {
                conn.commit();
            } else {
                JS.put("info", "复制数据失败!");
                JS.put("status", 510);
                return JS;
            }
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //更新出入库数据
    @Override
    public  JSONObject updateInOrOutBound(InOrOutBound inOrOutBound) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改入库数据成功!");
        JS.put("status", 200);
        CafSession curSession = CAFContext.current.getCurrentSession();
        if (inOrOutBound.getMomdocumenttype().equals("0")) {//判断当前用户是否是数据创建人
            if (!curSession.getUserName().equals(inOrOutBound.getMomhandledby())) {
                JS.put("info", "非创建人不得修改!");
                JS.put("status", 511);
                return JS;
            }
        }
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if ("2".equals(inOrOutBound.getMomdocumenttype()) && "1".equals(inOrOutBound.getMomdocumentstatus())) {
                for (int i = 0; i < inOrOutBound.getDetails().size(); i++) {
                    String sql = "select Momoutboundid,MomQuantity from DGMOMPTLJSLCRKMX  where id=?";
                    InOrOutBoundDetail detail = jdbcutils.getInstance(conn, InOrOutBoundDetail.class, sql, inOrOutBound.getDetails().get(i).getId());
                    Integer result = jdbcutils.update(conn, updateDetailSqlById, inOrOutBound.getDetails().get(i).getMomquantity().subtract(detail.getMomquantity()), detail.getMomoutboundid());

                }
            }
            String sql1 = "update   DGMOMPTLJSLCRKMX set momdatastate='1' where parentid='" + inOrOutBound.getId() + "'";
            Integer result = jdbcutils.update(conn, sql1);
            String sql2 = "update   DGMOMPTDGMOMGLLJJCKGLSLCRK set momdatastate='1' where id='" + inOrOutBound.getId() + "'";
            Integer result1 = jdbcutils.update(conn, sql2);
            JSONObject jsonObject = insertInOrOutBound(conn, inOrOutBound);//调用insertInOrOutBound方法进行数据新增
            if (result == 0 || result1 == 0) {
                throw new RuntimeException("保存失败!");
            }
            if ((Integer) jsonObject.get("status") == 200) {
                conn.commit();
            } else {
                JS.put("info", jsonObject.get("info").toString());
                JS.put("status", 510);
                throw new RuntimeException(JS.get("info").toString());
            }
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

    /**
     * 红冲
     *
     * @param inOrOutBound
     * @return
     */
    @Override
    public JSONObject redFlush(InOrOutBound inOrOutBound) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改入库数据成功!");
        JS.put("status", 200);
        CafSession curSession = CAFContext.current.getCurrentSession();
//        if (inOrOutBound.getMomdocumenttype().equals("0")){
//            if(!curSession.getUserName().equals(inOrOutBound.getMomhandledby())){
//                JS.put("info", "非创建人不得修改!");
//                JS.put("status", 511);
//                return JS;
//            }
//        }else if (inOrOutBound.getMomdocumenttype().equals("1")){
//            if(!curSession.getUserName().equals(inOrOutBound.getMomapplicant())){
//                JS.put("info", "非创建人不得修改!");
//                JS.put("status", 511);
//                return JS;
//            }
//        }
        Connection conn = null;
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);


        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (inOrOutBound != null && inOrOutBound.getDetails() != null) {

                for (InOrOutBoundDetail detail : inOrOutBound.getDetails()) {
                    String momperiodvalidity = detail.getMomperiodvalidity() == null || detail.getMomperiodvalidity().equals("") ? timestamp.toString() : detail.getMomperiodvalidity();
                    String mid = UUID.randomUUID().toString();
                    String sql = "insert into DGMOMPTLJSLCRKMX(" +
                            "id," +
                            "ParentID," +
                            "mommaterialid," +
                            "momavailablestock," +
                            "momquantity," +
                            "momgoodsallocation," +
                            "momreservoirarea," +
                            "Momborrowedandreturned," +
                            "Momborrowedbutnotreturned," +
                            "momgoodsallocationname," +
                            "momreservoirareaname," +
                            "momInOrOutBoundTime," +
                            "mominspectioncode," +
                            "MomWorkOrderRemarks," +
                            "momredrush," +
                            "momlendtime," +
                            "momdatastate," +
                            "MOMCREATEEDIT_CREATEDBY," +
                            "MOMCREATEEDIT_CREATEDON," +
                            "MomPeriodValidity," +
                            "momisspecialuse," +
                            "momjobnumber," +
                            "MomComponentDrawing " +
                            ") values('" + mid + "','" + inOrOutBound.getId() + "',?," + detail.getMomavailablestock().floatValue() + "," + detail.getMomquantity().negate() + ",?,?," + detail.getMomborrowedandreturned().floatValue() + "," + detail.getMomborrowedbutnotreturned().floatValue() + ",?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,'2',?,'0',?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + detail.getMomperiodvalidity() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
                    Integer result1 = jdbcutils.update(conn, sql,
                            detail.getMommaterialid(),
                            detail.getMomgoodsallocation(),
                            detail.getMomreservoirarea(),
                            detail.getMomgoodsallocationname(),
                            detail.getMomreservoirareaname(),
                            detail.getMominspectioncode(),
                            detail.getMomnotes(),
                            detail.getMomlendtime(),
                            curSession.getUserName(),
                            detail.getMomisspecialuse(),
                            detail.getMomjobnumber(),
                            detail.getMomcomponentdrawing());//新增红冲数据

                    if (result1 == 0) {
                        JS.put("status", 511);
                        JS.put("info", "新增数据失败!");
                        throw new RuntimeException("新增数据失败!");
                    }
                    String sql2 = "update DGMOMPTLJSLCRKMX set momredrush='1' where id='" + detail.getId() + "'";//修改子表数据的红冲状态为被红冲
                    Integer result = jdbcutils.update(conn, sql2);
                    if (result == 0) {
                        JS.put("status", 511);
                        JS.put("info", "红冲数据失败!");
                        throw new RuntimeException("红冲数据失败!");
                    }
                    if ("0".equals(detail.getMomredrush()) && inOrOutBound.getMomdocumentstatus().equals("1") && (inOrOutBound.getMomdocumenttype().equals("6") || inOrOutBound.getMomdocumenttype().equals("0") || inOrOutBound.getMomdocumenttype().equals("2") || inOrOutBound.getMomdocumenttype().equals("7"))) {
                        String selectQtySql = "select id,MOMPHYSICALLNVENTORY Momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF')" +
                                ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                                ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                        selectQtySql += "AND MOMBAKINGCOUNT='" + detail.getMombakingcount() + "' " +
                                " and MOMPHYSICALLNVENTORY>0 ";
                        InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                        if (InOrOutBound == null) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        } else {
                            if (detail.getMomquantity().compareTo(InOrOutBound.getMomquantity()) == 1)
                                throw new RuntimeException("库存不足!");
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                    detail.getMomquantity() +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                    detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            Integer result2 = jdbcutils.update(conn, updateQtySql);
                            if (result2 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        }
                    } else if ("0".equals(detail.getMomredrush()) && inOrOutBound.getMomdocumentstatus().equals("1") && (inOrOutBound.getMomdocumenttype().equals("5") || inOrOutBound.getMomdocumenttype().equals("1") || inOrOutBound.getMomdocumenttype().equals("8"))) {
                        String selectQtySql = "select id FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF')" +
                                ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                                ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                        selectQtySql += "AND MOMBAKINGCOUNT='" + detail.getMombakingcount() + "' "
//                                " and MOMPHYSICALLNVENTORY>0 "
                        ;
                        InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                        if (InOrOutBound == null) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        } else {
                            String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                    detail.getMomquantity() +
                                    " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                    detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                            Integer result2 = jdbcutils.update(conn, updateQtySql);
                            if (result2 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        }
                    } else if (inOrOutBound.getMomdocumentstatus().equals("6") && inOrOutBound.getMomdocumenttype().equals("4")) {//借入
                        String selectQtySql = "select id,MOMAVAILABLESTOCK Momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF')" +
                                ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                                ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                        InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                        if (InOrOutBound == null) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        } else {
                            if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity().subtract(detail.getMomborrowedandreturned())) == -1) {
                                JS.put("status", 511);
                                JS.put("info", "库存不足!");
                                throw new RuntimeException("库存不足!");
                            }
                            Integer result2;
                            if (detail.getMomborrowedandreturned().compareTo(new BigDecimal("0")) == 0) {
                                String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                        detail.getMomquantity() +
                                        " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                        detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                                result2 = jdbcutils.update(conn, updateQtySql);
                            } else {
                                String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK-" +
                                        detail.getMomquantity().subtract(detail.getMomborrowedandreturned()) +
                                        " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY-" +
                                        detail.getMomquantity().subtract(detail.getMomborrowedandreturned()) + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                                result2 = jdbcutils.update(conn, updateQtySql);
                            }
                            if (result2 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        }
                    } else if (inOrOutBound.getMomdocumentstatus().equals("5") && inOrOutBound.getMomdocumenttype().equals("3")) {//借出
                        String selectQtySql = "select id,MOMAVAILABLESTOCK Momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + momperiodvalidity + "','YYYY-MM-DD HH24:MI:SS.FF')" +
                                ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                                ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "");
                        InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                        if (InOrOutBound == null) {
                            JS.put("status", 511);
                            JS.put("info", "库存不足!");
                            throw new RuntimeException("库存不足!");
                        } else {
                            if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity().subtract(detail.getMomborrowedandreturned())) == -1) {
                                JS.put("status", 511);
                                JS.put("info", "库存不足!");
                                throw new RuntimeException("库存不足!");
                            }
                            Integer result2;
                            if (detail.getMomborrowedandreturned().compareTo(new BigDecimal("0")) == 0) {
                                String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                        detail.getMomquantity() +
                                        " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                        detail.getMomquantity() + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                                result2 = jdbcutils.update(conn, updateQtySql);
                            } else {
                                String updateQtySql = "update DGMOMPTDGMOMGLLJJCKGLKCMX set MOMAVAILABLESTOCK=MOMAVAILABLESTOCK+" +
                                        detail.getMomquantity().subtract(detail.getMomborrowedandreturned()) +
                                        " ,MOMPHYSICALLNVENTORY=MOMPHYSICALLNVENTORY+" +
                                        detail.getMomquantity().subtract(detail.getMomborrowedandreturned()) + ", MOMCREATEEDIT_LASTCHANGEDBY='" + curSession.getUserName() + "',MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') where id='" + InOrOutBound.getId() + "'";
                                result2 = jdbcutils.update(conn, updateQtySql);
                            }
                            if (result2 == 0) {
                                JS.put("status", 511);
                                JS.put("info", "新增数据失败!");
                                throw new RuntimeException("新增数据失败!");
                            }
                        }
                    }
                }
                String sql3 = "SELECT COUNT(*) FROM ( SELECT DISTINCT momredrush FROM DGMOMPTLJSLCRKMX  where PARENTID='" + inOrOutBound.getId() + "')";
                BigDecimal count = jdbcutils.getValue(conn, sql3);
                if (new BigDecimal("2").compareTo(count) == 0) {//当子表数据红冲状态全为1,2时，说明本张单据为已红冲单据
                    String bqlStatement = "update  DGMOMPTDGMOMGLLJJCKGLSLCRK set " +
                            "momdocumentstatus=?" +
                            " where id=?";
                    Integer result = jdbcutils.update(conn, bqlStatement,
                            2
                            , inOrOutBound.getId()
                    );//修改单据状态为已红冲
                    if (result == 0) {
                        JS.put("status", 511);
                        JS.put("info", "红冲数据失败!");
                        throw new RuntimeException("红冲数据失败!");
                    }
                }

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

    //获取焊材数据
    @Override
    public JSONObject selectMaterialMangement(MaterialQueryVo queryVo) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "查询物料数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(getMaterialList);
            if (queryVo != null && !queryVo.equals("")) {//查询条件
                if (queryVo.getMominspectioncode() != null && !queryVo.getMominspectioncode().equals("")) {
                    sql.append(" and wh.Mominspectioncode like '%" + queryVo.getMominspectioncode() + "%'");
                }
                if (queryVo.getMommaterialname() != null && !queryVo.getMommaterialname().equals("")) {
                    sql.append(" and wh.Mommaterialname like '%" + queryVo.getMommaterialname() + "%'");
                }
                if (queryVo.getMommaterialcode() != null && !queryVo.getMommaterialcode().equals("")) {
                    sql.append(" and wh.Mommaterialcode like '%" + queryVo.getMommaterialcode() + "%'");
                }
                if (queryVo.getMomspecifications() != null && !queryVo.getMomspecifications().equals("")) {
                    sql.append(" and wh.Momspecifications like '%" + queryVo.getMomspecifications() + "%'");
                }
                if (queryVo.getMomweldingmaterialgrade() != null && !queryVo.getMomweldingmaterialgrade().equals("")) {
                    sql.append(" and wh.MomMark like '%" + queryVo.getMomweldingmaterialgrade() + "%'");
                }
                if (queryVo.getMomhouseid() != null && !queryVo.getMomhouseid().equals("")) {
                    sql.append(" and bd.MOMWAREHOUSENAME = '" + queryVo.getMomhouseid() + "'");
                }
//                if (queryVo.getMomdistributiontimes()!=null&&queryVo.getMomdistributiontimes().length==2){
//                    sql.append(" and TO_CHAR(Momdistributiontime,'yyyy-MM-dd') >='"+queryVo.getMomdistributiontimes()[0]+"' and TO_CHAR(Momdistributiontime,'yyyy-MM-dd') <='"+queryVo.getMomdistributiontimes()[1]+"'");
//                }
            }
            String countSql = "select count(*)  from (" + sql + ")";//总数
            String dataSql = "SELECT DISTINCT " +
                    "dk.id," +
                    "dk.mommaterialname," +
                    "dk.mommaterialcode," +
                    "dk.momweldingmaterialgrade," +
                    "dk.momspecifications," +
                    "dk.momunit," +
                    "dk.momoverduetime," +
                    "dk.mominspectioncode," +
                    "dk.momquantity," +
                    "dk.momisspecialuse," +
                    "dk.momjobnumber," +
                    " dk.momgoodsallocationid, " +
                    " dk.momgoodsallocation, " +
                    " dk.momreservoirareaid, " +
                    " dk.momreservoirareaname " +
//                    "dk.momavailablestock" +
                    " FROM ( select d.*,ROWNUM r from (" + sql;
            dataSql = dataSql +
                    " ) d " +
                    "WHERE" +
                    " ROWNUM <=  " + queryVo.getPageSize() * queryVo.getCurrentPage() +
                    ") dk " +
                    " WHERE" +
                    " dk.R >=" + (queryVo.getPageSize() * (queryVo.getCurrentPage() - 1) + 1);
            List<MaterialMessage> data = jdbcutils.getForList(conn, MaterialMessage.class, dataSql);
            BigDecimal totality = jdbcutils.getValue(conn, countSql);
            for (int i = 0; i < data.size(); i++) {
                StringBuilder getQtySql = new StringBuilder("select sum(MOMPHYSICALLNVENTORY)  from DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=?");
                BigDecimal qty = jdbcutils.getValue(conn, getQtySql.toString(), data.get(i).getId());
                if (qty == null || new BigDecimal("0").compareTo(qty) == 0)
                    qty = new BigDecimal("0");
                data.get(i).setMomavailablestock(qty);
            }
            JS.put("data", data);
            JS.put("totality", totality);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "查询物料数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //获取出入库仓库
    @Override
    public JSONObject getInOrOutBoundWarehouse() {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取入库或出库数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取出入库仓库数据
            StringBuilder sql = new StringBuilder(getWarehouseMessage);
            sql.append(getWorkShopIds(conn,"xx.MOMFACTORYID"));
            List<WarehouseMessage> data = jdbcutils.getForList(conn, WarehouseMessage.class, sql.toString(), new UserData().getUserIDData());
            JS.put("data", data);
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

    //编辑出入库信息
    @Override
    public JSONObject modifyInOrOutBoundData(String id, String type) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            InOrOutBound inOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, getInOrOutBoundListSqlById, id);
            CafSession curSession = CAFContext.current.getCurrentSession();
            if (StringUtil.isEmpty(type)) {
                if ((inOrOutBound.getMomdocumenttype().equals("1") && "3".equals(inOrOutBound.getMomdocumentstatus())) ||
                        (inOrOutBound.getMomdocumenttype().equals("2") && "4".equals(inOrOutBound.getMomdocumentstatus()))) {
                    inOrOutBound.setMomhandledby(UserData.getInstance().getUserData());
                } else if ((inOrOutBound.getMomdocumenttype().equals("1") && "1".equals(inOrOutBound.getMomdocumentstatus())) ||
                        (inOrOutBound.getMomdocumenttype().equals("2") && "1".equals(inOrOutBound.getMomdocumentstatus()))) {
                    inOrOutBound.setMomapplicant(UserData.getInstance().getUserData());
                    inOrOutBound.setMomapplicantid(UserData.getInstance().getUserIDData());
                }
            }
            StringBuilder sql = new StringBuilder(getInOrOutBoundSubSqlById + " order by instr('0,1,2',momredrush) ASC");
            List<InOrOutBoundDetail> inOrOutBoundDetails = jdbcutils.getForList(conn, InOrOutBoundDetail.class, sql.toString(), id);
            Date d = new Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();

            DateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
            Date documentdate = dft.parse(inOrOutBound.getMomdocumenttime());
            long num = time - documentdate.getTime();
            if (inOrOutBoundDetails != null) {
                for (int i = 0; i < inOrOutBoundDetails.size(); i++) {
                    if (StringUtil.isNotEmpty(inOrOutBoundDetails.get(i).getMomoutboundid())) {
                        BigDecimal outQty = jdbcutils.getValue(conn, "select sum(momquantity) from DGMOMPTLJSLCRKMX where id=?", inOrOutBoundDetails.get(i).getMomoutboundid());
                        inOrOutBoundDetails.get(i).setCanreturnqty(outQty);
                    }
                }
                inOrOutBoundDetails = inOrOutBoundDetails.stream().map(
                        object -> {//完成数量赋值
                            InOrOutBoundDetail detail = new InOrOutBoundDetail();
                            BeanUtils.copyProperties(object, detail);
                            detail.setHasreturned(detail.getMomborrowedandreturned());
                            detail.setCanreturnstock(detail.getMomquantity().subtract(detail.getMomby10()));
                            return detail;
                        }
                ).map(
                        object -> {//赋值借出天数
                            InOrOutBoundDetail detail = new InOrOutBoundDetail();
                            BeanUtils.copyProperties(object, detail);
                            detail.setMomlendtime(new BigDecimal(num / 24 / 60 / 60 / 1000));
                            return detail;
                        }
                ).map(
                        object -> {
                            InOrOutBoundDetail detail = new InOrOutBoundDetail();
                            BeanUtils.copyProperties(object, detail);
                            detail.setHasreturned(detail.getMomborrowedandreturned());
                            return detail;
                        }
                ).map(
                        object -> {
                            InOrOutBoundDetail detail = new InOrOutBoundDetail();
                            BeanUtils.copyProperties(object, detail);
                            detail.setMomborrowedbutnotreturned(detail.getMomquantity().subtract(detail.getMomborrowedandreturned()));
                            detail.setCanreturnstock(detail.getMomquantity().subtract(detail.getMomby10()));
                            return detail;
                        }
                ).collect(Collectors.toList());
            }
            inOrOutBound.setDetails(inOrOutBoundDetails);

            JS.put("data", inOrOutBound);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    //获取库区信息
    public JSONObject getReservoirAreaData(String id) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取入库或出库数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(getReservoirAreaSql);
            List<ReservoirAreaData> data = jdbcutils.getForList(conn, ReservoirAreaData.class, sql.toString(), id);

            JS.put("data", data);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取入库或出库数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    //获取货位信息、实物库存
    public JSONObject getGoodsAllocationData(String houseid, String type, String materialid, String code, String momisspecialuse) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取入库或出库数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<GoodsAllocationData> data = new ArrayList<>();
            if (type.equals("1") || type.equals("3") || type.equals("5") || type.equals("8") || type.equals("9")) {
                StringBuilder sql = new StringBuilder();
                //获取该仓库id下的货位信息
                if (materialid != null && !materialid.equals("")) {
                    sql = new StringBuilder("select hw.id ,hw.MomGoodsAllocation name,mx.momphysicallnventory,to_char(mx.momperiodvalidity,'yyyy-MM-dd hh24:mi:ss') momperiodvalidity,mx.mombakingcount,mx.MOMINSPECTIONCODE mominspectioncode,mx.MOMJOBNUMBER,mx.MOMPARTNO,mx.MOMISSPECIALUSE from DGMOMPTDGMOMGLLJJCKGLHWXX hw,DGMOMPTDGMOMGLLJJCKGLKQXX  kq ,DGMOMPTDGMOMGLLJJCKGLKCMX mx where mx.MOMWAREHOUSEID=? and hw.MOMDATASTATE='0' and kq.MOMDATASTATE='0' and hw.MOMRESERVOIRAREAMESSAGE=kq.id  ");
                    sql.append(" and mx.MOMGOODSALLOCATIONID=hw.id and mx.MOMPHYSICALLNVENTORY>0 and mx.MomMaterialId=? and mx.MOMINSPECTIONCODE=? and mx.MOMDATASTATE='0'");
                    if (type.equals("1")) {
                        sql.append(" and mx.MomIsGrant='1' ");
                    }
                    if ("1".equals(momisspecialuse)) {
                        sql.append(" and mx.momisspecialuse='1' ");
                    } else {
                        sql.append(" and (mx.momisspecialuse='0' or mx.momisspecialuse is null) ");
                    }
                    sql.append(" order by instr('1,0,2,3',kq.MomReservoirAreaType) ASC,mx.mombakingcount DESC");
                    data = jdbcutils.getForList(conn, GoodsAllocationData.class, sql.toString(), houseid, materialid, code);
                } else {
                    sql = new StringBuilder(getGoodsAllocationSql);
                    sql.append(" order by instr('1,0,2,3',kq.MomReservoirAreaType) ASC ");
                    data = jdbcutils.getForList(conn, GoodsAllocationData.class, sql.toString(), houseid);
                }

                if (data.size() > 0)
                    for (int i = 0; i < data.size(); i++) {
                        //获取该货位id的库区信息
                        StringBuilder reservoirArea = new StringBuilder(getReservoirAreaSql);
                        reservoirArea.append(" order by instr('1,0,2,3',kq.MomReservoirAreaType) ASC ");
                        List<ReservoirAreaData> data1 = jdbcutils.getForList(conn, ReservoirAreaData.class, reservoirArea.toString(), data.get(i).getId());
                        data.get(i).setReservoirAreaData(data1);
                    }
            } else {
                //获取该仓库id下的货位信息
                StringBuilder sql = new StringBuilder(getGoodsAllocationSql);
                sql.append(" and kq.MomReservoirAreaType='0'  ");
                data = jdbcutils.getForList(conn, GoodsAllocationData.class, sql.toString(), houseid);
                for (int i = 0; i < data.size(); i++) {
                    //获取该货位id的库区信息
                    StringBuilder reservoirArea = new StringBuilder(getReservoirAreaSql);
                    reservoirArea.append(" and kq.MomReservoirAreaType='0' ");
                    List<ReservoirAreaData> data1 = jdbcutils.getForList(conn, ReservoirAreaData.class, reservoirArea.toString(), data.get(i).getId());
                    data.get(i).setReservoirAreaData(data1);
                }
            }
            if (data != null && data.size() > 0) {
                data = data.stream().map(object -> {
                    GoodsAllocationData detail = new GoodsAllocationData();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getMombakingcount() == null)
                        detail.setMombakingcount(new BigDecimal("0"));
                    return detail;
                }).collect(Collectors.toList());
            }
            JS.put("data", data);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取入库或出库数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //库存增减
    @Override
    public JSONObject returnStock(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "退库成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            InOrOutBound inOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, getInOrOutBoundListSqlById, id);//通过id获取主表数据
            List<InOrOutBoundDetail> details = jdbcutils.getForList(conn, InOrOutBoundDetail.class, getInOrOutBoundSubListSqlById, id);//通过id获取子表数据
            inOrOutBound.setDetails(details);
            LocalDate date = LocalDate.now();
            JSONObject js = getCodeMessage(date.toString().replace("-", ""), "2");//获取编码
            inOrOutBound.setMomnumber(((InOrOutBound) js.get("data")).getMomnumber());//单据编号
            inOrOutBound.setMomdocumenttype("2");
            inOrOutBound.setMomdocumentstatus("4");//单据状态

            for (InOrOutBoundDetail detail : inOrOutBound.getDetails()) {
                detail.setMomredrush("0");//设置子表红冲状态
            }
            inOrOutBound.setMomassignmentgroup(((InOrOutBound) js.get("data")).getMomassignmentgroup());
            JSONObject json = insertInOrOutBound(inOrOutBound);//调用insertInOrOutBound方法进行数据新增
            if ((Integer) json.get("status") == 200) {
                conn.commit();
            } else {
                JS.put("info", "退库失败!");
                JS.put("status", 510);
                return JS;
            }
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * App退库功能
     *
     * @param inOrOutBound
     * @return
     */
    @Override
    public JSONObject returnStockApp(InOrOutBound inOrOutBound) {
        JSONObject JS = new JSONObject();
        JS.put("info", "退库成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            LocalDate date = LocalDate.now();
            JSONObject js = getCodeMessage(date.toString().replace("-", ""), "2");//获取编码
            inOrOutBound.setMomnumber(((InOrOutBound) js.get("data")).getMomnumber());//单据编号
            inOrOutBound.setMomdocumenttype("2");
            inOrOutBound.setMomdocumentstatus("4");//单据状态
//            Integer res = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLSLCRK set momdocumentstatus='9' where id=? ", inOrOutBound.getId());
//            if (res == 0)
//                throw new RuntimeException("修改状态退库已完成失败!");
            for (InOrOutBoundDetail detail : inOrOutBound.getDetails()) {

                Integer result = jdbcutils.update(conn, updateDetailSqlById, detail.getQty(), detail.getId());
                if (result == 0) {
                    throw new RuntimeException("退库失败!");
                }
            }
            for (InOrOutBoundDetail detail : inOrOutBound.getDetails()) {
                detail.setMomredrush("0");//设置子表红冲状态
                detail.setMomquantity(detail.getQty());
                detail.setMomoutboundid(detail.getId());
            }
            inOrOutBound.setMomassignmentgroup(((InOrOutBound) js.get("data")).getMomassignmentgroup());
            JSONObject json = insertInOrOutBound(conn, inOrOutBound);//调用insertInOrOutBound方法进行数据新增
            if ((Integer) json.get("status") == 200) {
                conn.commit();
            } else {
                JS.put("info", "退库失败!");
                JS.put("status", 510);
                return JS;
            }
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "退库失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getBasicData(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(selectWlmxDataSql);
            if (queryVo != null) {
                if (StringUtil.isNotEmpty(queryVo.getMomMaterialName())) {
                    sql.append(" and MOMSKUDESCR like '%" + queryVo.getMomMaterialName() + "%'");
                }
                if (StringUtil.isNotEmpty(queryVo.getMomMaterialCode())) {
                    sql.append(" and MomSku like '%" + queryVo.getMomMaterialCode() + "%'");
                }
                if (queryVo.getMomDocumentTime() != null && queryVo.getMomDocumentTime().length == 2) {
                    sql.append(" and TO_CHAR(MomShipTime,'yyyy-MM-dd') >='" + queryVo.getMomDocumentTime()[0] + "' and TO_CHAR(MomShipTime,'yyyy-MM-dd') <='" + queryVo.getMomDocumentTime()[1] + "'");
                }
                if (StringUtil.isNotEmpty(queryVo.getMomInspectionCode())) {
                    sql.append(" and MOMQCNO like '%" + queryVo.getMomInspectionCode() + "%'");
                }
                if (StringUtil.isNotEmpty(queryVo.getMomWeldingMaterialGrade())) {
                    sql.append(" and MomMaterialQuality like '%" + queryVo.getMomWeldingMaterialGrade() + "%'");
                }
                if (StringUtil.isNotEmpty(queryVo.getMomSpecifications())) {
                    sql.append(" and MomSpecifications like '%" + queryVo.getMomSpecifications() + "%'");
                }
            }
            sql.append(" and workshopld in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
            List<InOrOutBoundDetail> data = jdbcutils.getForList(conn, InOrOutBoundDetail.class, PublicDataSql.pageDataSql(sql.toString(), queryVo.getPageSize(), queryVo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(sql.toString()));
            JS.put("data", data);
            JS.put("total", total);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getBasicDataGroup(String queryData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(selectWlmxDataSql);
            if (StringUtil.isNotEmpty(queryData)) {
                sql.append(" and (MOMQCNO like '%" + queryData + "%' or MomSpecifications like '%" + queryData + "%' or MomMaterialQuality like '%" + queryData + "%')");
            }
            sql.append(" and workshopld in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
            List<InOrOutBoundDetail> data = jdbcutils.getForList(conn, InOrOutBoundDetail.class, sql.toString());
            Map<String, List<InOrOutBoundDetail>> map = data.stream().collect(Collectors.groupingBy(InOrOutBoundDetail::getMommaterialname));
            JS.put("data", map);
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除出入库数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject inspectDocumentNo(String documentNo, String nowDate, String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(documentNoCountSql);
            List<InOrOutBound> count = jdbcutils.getForList(conn, InOrOutBound.class, sql.toString(), documentNo);
            if (count != null && new BigDecimal("0").compareTo(new BigDecimal(count.size())) == -1) {
                String code = ((InOrOutBound) getCodeMessage(nowDate, status).get("data")).getMomnumber();
                JS.put("data", code);
            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>检验单据编号结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deletedData(String type, String status, String nowTime) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除数据开始");
            log.info(">>>>>>>>>>>>>>>>>>>>>>deletedData接口接收参数为:type:{},status:{},nowTime:{}", type, status, nowTime);
            jdbcutils.update(conn, deletedDataSql, type, status);
            jdbcutils.update(conn, deletedData104Sql, type, status);
            jdbcutils.update(conn, deletedData102Sql, type, status);
            jdbcutils.update(conn, deletedData201Sql, type, status);
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 报废保存
     *
     * @param inOrOutBound
     * @return
     */
    @Override
    public JSONObject saveBFData(InOrOutBound inOrOutBound) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据开始");
            StringBuilder zbSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJJCKGLBFJL (ID," +
                    " MOMAUTHOR, MOMBFCK, MOMDOCUMENTTIME, MOMNUMBER, MOMREMARK, MOMSTATUS, MOMSUBMISSIONTIME, VERSION,momdatastate) " +
                    "VALUES (?, ?,?, TO_TIMESTAMP('" + inOrOutBound.getMomdocumenttime() + "','YYYY-MM-DD HH24:MI:SS.FF'),  ?,  ?, ?, TO_TIMESTAMP('" + new UserData().getNowTime().toString() + "','YYYY-MM-DD HH24:MI:SS.FF'), TO_TIMESTAMP('" + new UserData().getNowTime().toString() + "','YYYY-MM-DD HH24:MI:SS.FF'),'0')");
            String zId = UUID.randomUUID().toString();
            Integer res = jdbcutils.update(conn, zbSql.toString(),
                    zId,
                    new UserData().getUserData(),
                    inOrOutBound.getMomwarehouse(),
                    inOrOutBound.getMomnumber(),
                    inOrOutBound.getMomnotes(),
                    "0"
            );
            StringBuilder mxSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJJCKGLBFMX (ID, MOMBFQTY, MOMMATERIALID, MOMXKCMXID, MOMYKCMXID, PARENTID) VALUES (?, ?, ?, ?, ?, ?)");

            //报废库区id
            String kqId = jdbcutils.getValue(conn, "select id from DGMOMPTDGMOMGLLJJCKGLKQXX where MomWarehouseName=? and MomReservoirAreaType='4' and MomDataState='0'", inOrOutBound.getMomwarehouse());
            //报废货位id
            String hwId = jdbcutils.getValue(conn, "select id from DGMOMPTDGMOMGLLJJCKGLHWXX where MomReservoirAreaMessage=?  and MomDataState='0'", kqId);
            if (StringUtil.isEmpty(kqId))
                throw new RuntimeException("未找到报废库区!");
            if (StringUtil.isEmpty(hwId))
                throw new RuntimeException("未找到报废货位!");
            for (InOrOutBoundDetail detail : inOrOutBound.getDetails()) {
                String selectQtySql = "select id,MOMPHYSICALLNVENTORY Momquantity FROM DGMOMPTDGMOMGLLJJCKGLKCMX where MOMMATERIALID=? and MOMRESERVOIRAREAID=? and MOMWAREHOUSEID=? and MOMGOODSALLOCATIONID=? and MomInspectionCode=? and MomPeriodValidity=TO_TIMESTAMP('" + detail.getMomperiodvalidity() + "','YYYY-MM-DD HH24:MI:SS.FF')" +
                        ((detail.getMomjobnumber() != null && !detail.getMomjobnumber().equals("")) == true ? (" AND momjobnumber='" + detail.getMomjobnumber() + "'") : "") +
                        ((detail.getMomcomponentdrawing() != null && !detail.getMomcomponentdrawing().equals("")) == true ? (" AND MomPartNo='" + detail.getMomcomponentdrawing() + "'") : "") +
                        ((detail.getMombakingcount() != null && !detail.getMombakingcount().equals("")) == true ? (" AND MomBakingCount='" + detail.getMombakingcount() + "'") : "");
                InOrOutBound InOrOutBound = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), detail.getMomreservoirarea(), inOrOutBound.getMomwarehouse(), detail.getMomgoodsallocation(), detail.getMominspectioncode());
                if (InOrOutBound.getMomquantity().compareTo(detail.getMomquantity()) == -1)
                    throw new RuntimeException("库存不足!");
                InOrOutBound newIn = jdbcutils.getInstance(conn, InOrOutBound.class, selectQtySql, detail.getMommaterialid(), kqId, inOrOutBound.getMomwarehouse(), hwId, detail.getMominspectioncode());
                String did;
                if (newIn == null || StringUtil.isEmpty(newIn.getId())) {
                    did = UUID.randomUUID().toString();
                    String insertQtySql = "INSERT INTO  DGMOMPTDGMOMGLLJJCKGLKCMX  ( " +
                            " ID , " +
                            " MOMCREATEEDIT_CREATEDBY , " +
                            " MOMCREATEEDIT_CREATEDON , " +
                            " MOMDATASTATE , " +
                            " MOMLSABANDON , " +
                            " MOMPHYSICALLNVENTORY , " +
                            " MOMMATERIALID , " +
                            " MOMRESERVOIRAREAID , " +
                            " MOMWAREHOUSEID , " +
                            " MOMGOODSALLOCATIONID," +
                            " MomInspectionCode," +
                            " MomPeriodValidity," +
                            " MomBakingCount," +
                            " momjobnumber," +
                            "  MomPartNo," +
                            "MomIsGrant," +
                            "MomIsSpecialUse  " +
                            ") " +
                            "VALUES " +
                            " ('" + did + "','" + new UserData().getUserData() + "',TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','0',0,?,?,?,?,?,TO_TIMESTAMP('" + detail.getMomperiodvalidity() + "','YYYY-MM-DD HH24:MI:SS.FF'),0,?,?,?,?)";
                    Integer result2 = jdbcutils.update(conn, insertQtySql, detail.getMommaterialid(), kqId, inOrOutBound.getMomwarehouse(), hwId, detail.getMominspectioncode(), detail.getMomjobnumber(), detail.getMomcomponentdrawing(),
                            (detail.getMommaterialname().contains("焊条") || detail.getMommaterialname().contains("焊剂")) ? "0" : "1", detail.getMomisspecialuse());
                    if (result2 == 0) {
                        throw new RuntimeException("新增库存明细数据失败!");
                    }
                } else {
                    did = newIn.getId();
                }
                Integer res1 = jdbcutils.update(conn, mxSql.toString(),
                        UUID.randomUUID().toString(),
                        detail.getMomquantity(),
                        detail.getMommaterialid(),
                        did,
                        InOrOutBound.getId(),
                        zId
                );
                if (res1 == 0)
                    throw new RuntimeException("新增报废明细数据失败!");
            }

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 报废查询
     *
     * @param bfData
     * @return
     */
    @Override
    public JSONObject queryBFData(BFData bfData) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    " jl.id, " +
                    " jl.MomNumber, " +
                    " TO_CHAR(jl.MomDocumentTime,'yyyy-MM-dd') MomDocumentTime, " +
                    " ck.MomWarehouseName, " +
                    " jl.MomStatus, " +
                    " dh.mommaterialname, " +
                    " dh.mommaterialcode, " +
                    " dh.MomMark momweldingmaterialgrade, " +
                    " dh.MomSpecifications, " +
                    " kcmx.mominspectioncode, " +
                    " TO_CHAR(kcmx.momperiodvalidity,'YYYY-MM-DD HH24:MI:SS.FF') momperiodvalidity, " +
                    " kcmx.MomBakingCount, " +
                    " dh.MomUnit, " +
                    " mx.MomBFQty, " +
                    " jl.MomAuthor, " +
                    " TO_CHAR(jl.MomSubmissionTime,'YYYY-MM-DD HH24:MI:SS.FF') MomSubmissionTime, " +
                    " jl.MomReviewer, " +
                    " TO_CHAR(jl.MomReviewerTime,'YYYY-MM-DD HH24:MI:SS.FF') MomReviewerTime, " +
                    " jl.MomReMark  " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJJCKGLBFJL jl " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLBFMX mx ON jl.ID = mx.PARENTID " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKCMX kcmx ON kcmx.id = mx.MomYKCMXId " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON ck.id = jl.MomBFCK " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH dh ON dh.id = mx.MomMaterialId " +
                    " WHERE " +
                    " jl.momdatastate='0'");
            if (StringUtil.isNotEmpty(bfData.getMomnumber()))//编号
                sql.append(" and jl.momnumber like '" + bfData.getMomnumber() + "'");
            if (StringUtil.isNotEmpty(bfData.getMomweldingmaterialgrade()))//牌号
                sql.append(" and dh.MomMark like '" + bfData.getMomweldingmaterialgrade() + "'");
            if (StringUtil.isNotEmpty(bfData.getMomspecifications()))//规格
                sql.append(" and dh.MomSpecifications like '" + bfData.getMomspecifications() + "'");
            if (StringUtil.isNotEmpty(bfData.getMominspectioncode()))//检验编码
                sql.append(" and kcmx.mominspectioncode like '" + bfData.getMominspectioncode() + "'");
            if (StringUtil.isNotEmpty(bfData.getMomwarehousename()))//仓库
                sql.append(" and ck.MomWarehouseName like '" + bfData.getMomwarehousename() + "'");
            if (StringUtil.isNotEmpty(bfData.getMomauthor()))//提交人
                sql.append(" and jl.MomAuthor like '" + bfData.getMomauthor() + "'");
            if (StringUtil.isNotEmpty(bfData.getTimes()))//单据时间
            {
                if (StringUtil.isNotEmpty(bfData.getTimes()[0]))
                    sql.append(" and TO_CHAR(jl.MomDocumentTime,'yyyy-MM-dd') >='" + bfData.getTimes()[0]);
                if (StringUtil.isNotEmpty(bfData.getTimes()[1]))
                    sql.append(" and TO_CHAR(jl.MomDocumentTime,'yyyy-MM-dd') <='" + bfData.getTimes()[1]);

            }
            if (StringUtil.isNotEmpty(bfData.getMomstatus()))//单据状态
                sql.append(" and jl.MomStatus = '" + bfData.getMomstatus() + "'");

            StringBuilder sql1 = new StringBuilder("select count(*) from ( ");//获取数据总数
            sql1.append(sql + " )");
            BigDecimal total = jdbcutils.getValue(conn, sql1.toString());
            JS.put("total", total);
            StringBuilder sql2 = new StringBuilder("select " +
                    " * " +
                    " from (" +
                    " select " +
                    " dk.*," +
                    "ROWNUM r" +
                    " from ( " + sql + " ORDER BY MomDocumentTime DESC,jl.MOMNUMBER DESC) dk where ROWNUM<=" + bfData.getPageSize() * bfData.getCurrentPage() +
                    ")dk where r>=" + (bfData.getPageSize() * (bfData.getCurrentPage() - 1) + 1));//列表数据
            List<BFData> bfDataList = jdbcutils.getForList(conn, BFData.class, sql2.toString());
            JS.put("data", bfDataList == null ? new ArrayList<>() : bfDataList);
            conn.setAutoCommit(false);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 报废审批
     *
     * @param ids
     * @return
     */
    @Override
    public JSONObject approvalBFData(String ids) {
        JSONObject JS = new JSONObject();
        JS.put("info", "审批数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            String[] idsStr = ids.split(",");
            StringBuilder sql = new StringBuilder("select mx.id,mx.mombfqty,mx.momykcmxid,mx.momxkcmxid from DGMOMPTDGMOMGLLJJCKGLBFJL jl " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLBFMX mx ON jl.ID = mx.PARENTID where jl.id=? and jl.momdatastate='0' and jl.momstatus='0'");
            for (String id : idsStr) {
                List<BFData> bfDataList = jdbcutils.getForList(conn, BFData.class, sql.toString(), id);
                if (bfDataList == null && bfDataList.size() == 0)
                    throw new RuntimeException("报废主表id:" + id + "未找到数据!");
                for (BFData data : bfDataList) {
                    BigDecimal qty = jdbcutils.getValue(conn, "select MomPhysicallnventory qty from DGMOMPTDGMOMGLLJJCKGLKCMX where id=?", data.getMomykcmxid());
                    if (qty == null || new BigDecimal("0").compareTo(qty) == 0 || qty.compareTo(data.getMombfqty()) == -1)
                        throw new RuntimeException("报废明细id:" + data.getId() + "报废失败,库存不足");
                    Integer res = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLKCMX set  MomPhysicallnventory=MomPhysicallnventory-? where id=?", data.getMombfqty(), data.getMomykcmxid());
                    Integer res1 = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLKCMX set  MomPhysicallnventory=MomPhysicallnventory+? where id=?", data.getMombfqty(), data.getMomxkcmxid());
                    Integer res2 = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLBFJL set momstatus='1',MomReviewer=?,MomReviewerTime=TO_TIMESTAMP('" + new UserData().getNowTime() + "','YYYY-MM-DD HH24:MI:SS.FF') where id=?",
                            new UserData().getUserData(),
                            id);
                    if (res == 0)
                        throw new RuntimeException("更新报废原库存明细数据失败!");
                    if (res1 == 0)
                        throw new RuntimeException("更新报废现库存明细数据失败!");
                    if (res2 == 0)
                        throw new RuntimeException("更新报废记录表数据失败!");
                }
            }
            conn.setAutoCommit(false);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>审批数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //删除
    @Override
    public JSONObject deleteInOrOutBound(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            Integer result = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLSLCRK set momdatastate='1' where id=" + id);//逻辑删除单据
            Integer result2 = jdbcutils.update(conn, "update DGMOMPTLJSLCRKMX set momdatastate='1' where parentid=" + id);//逻辑删除单据明细
            if (result == 0 || result2 == 0) {
                JS.put("status", 511);
                JS.put("info", "删除数据失败!");
                throw new RuntimeException("删除数据失败!");
            }
            conn.setAutoCommit(false);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除出入库数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    //获取出库、退库物料信息
    public JSONObject getOutBoundData(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            //通过基础物料信息id获取物料信息
            StringBuilder outSql = new StringBuilder("SELECT DISTINCT " +
                    "  s.id,  " +
                    "  s.mommaterialname,  " +
                    "  s.mommaterialcode,  " +
                    "  s.MomMark momweldingmaterialgrade,  " +
                    "  s.momspecifications,  " +
                    "  s.MomInspectionCode,  " +
                    "  s.momunit,  " +
                    "  to_char( s.momperiodvalidity, 'YYYY-MM-DD HH24:MI:SS.FF' ) momperiodvalidity,  " +
                    "  s.momisspecialuse,  " +
                    "  s.MomReservoirAreaId,  " +
                    "  s.MomGoodsAllocationId,  " +
                    "  s.MomGoodsAllocation," +
                    "  s.MOMRESERVOIRAREANAME," +
                    "  s.mombakingcount," +
                    "  s.MOMPHYSICALLNVENTORY  " +
                    "FROM  " +
                    "  (  " +
                    "  SELECT  " +
                    "      wh.id,  " +
                    "  wh.mommaterialname,  " +
                    "  wh.mommaterialcode,  " +
                    "  wh.MomMark,  " +
                    "  wh.momspecifications,  " +
                    "  mx.MomInspectionCode,  " +
                    "  wh.momunit,  " +
                    "  mx.momperiodvalidity,  " +
                    "  nvl(wh.momisspecialuse,0) momisspecialuse,  " +
                    "  mx.MomReservoirAreaId, " +
                    "  kq.MOMRESERVOIRAREANAME, " +
                    "  mx.MomGoodsAllocationId,  " +
                    "  hw.MomGoodsAllocation," +
                    "  mx.mombakingcount," +
                    "  mx.MOMPHYSICALLNVENTORY,  " +
                    "  row_number ( ) over ( partition BY wh.id,mx.MOMINSPECTIONCODE order by instr('1,0,2,3',kq.MomReservoirAreaType) ) AS group_idx   " +
                    "  FROM  " +
                    "  DGMOMPTDGMOMGLLJJCKGLKCMX MX,  " +
                    "  DGMOMPTDGMOMGLLJJCKGLHWXX hw,  " +
                    "  DGMOMPTDGMOMGLLJJCKGLJCSJWH wh,  " +
                    "  DGMOMPTDGMOMGLLJJCKGLKQXX  kq      " +
                    "  WHERE  " +
                    "  WH.ID = MX.MomMaterialId   " +
                    "  AND mx.MOMGOODSALLOCATIONID = hw.id   " +
                    "  AND hw.MOMRESERVOIRAREAMESSAGE=kq.id  " +
                    "  AND mx.MomWarehouseId='" + id + "' " +
                    "  AND mx.MOMPHYSICALLNVENTORY>0 " +
                    "  and kq.MOMRESERVOIRAREANAME !='报废库区'" +
                    "  ) s   " +
                    "WHERE  " +
                    "  s.group_idx = 1");
            List<MaterialMessage> data = jdbcutils.getForList(conn, MaterialMessage.class, outSql.toString());//
            for (int i = 0; i < data.size(); i++) {
                StringBuilder getQtySql = new StringBuilder("select  DISTINCT " +
                        "sum(nvl(MOMPHYSICALLNVENTORY,0)) " +
                        " FROM DGMOMPTDGMOMGLLJJCKGLKCMX MX, " +
                        " DGMOMPTDGMOMGLLJJCKGLJCSJWH wh where  WH.ID=MX.MomMaterialId and wh.MomMaterialCode=? and mx.MomWarehouseId='" + id + "' and mx.MOMPHYSICALLNVENTORY>0");
                BigDecimal data1 = jdbcutils.getValue(conn, getQtySql.toString(), data.get(i).getMommaterialcode());//
                data.get(i).setMomavailablestock(data1);
            }
            JS.put("data", data);

        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 手持物料分组
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getOutBoundDataApp(String id, String query) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        List<MaterialMessage> data = (List<MaterialMessage>) getOutBoundData(id).get("data");
//        for (int i = 0; i < data.size(); i++) {
//            BigDecimal avQty=getGoodsAllocationData(id,"5",data.get(i).getId(),data.get(i).getMominspectioncode(),"").get();
//        }
        Map<String, List<MaterialMessage>> returnMap = new HashMap<>();
        if (data != null && data.size() > 0) {
            if (StringUtil.isNotEmpty(query)) {
                data = data.stream().filter(t -> t.getMomweldingmaterialgrade().contains(query) || t.getMominspectioncode().contains(query) || t.getMomgoodsallocation().contains(query)).collect(Collectors.toList());
            }
            returnMap = data.stream().collect(Collectors.groupingBy(t -> t.getMommaterialname()));
        }
        JS.put("data", returnMap);
        return JS;
    }

    /**
     * 获取入库货位以及库区
     * @param momMaterialId
     * @param houseId
     * @return
     */
//    @Override
//    public JSONObject getStorageFreight(String momMaterialId, String houseId) {
//        Connection conn = null;
//        JSONObject JS = new JSONObject();
//        JS.put("info", "获取数据成功!");
//        JS.put("status", 200);
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//            StringBuilder hwSql = new StringBuilder("select hw.id ,hw.MomGoodsAllocation name from DGMOMPTDGMOMGLLJJCKGLHWBD bd  left join  DGMOMPTDGMOMGLLJJCKGLHWXX hw on bd.MOMGOODSALLOCATION=hw.id where  ");
//            List<GoodsAllocationData> hwData=jdbcutils.getForList(conn,GoodsAllocationData,hwSql,momMaterialId,houseId);
//           JS.put("data", );
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            JS.put("info", "获取数据失败!");
//            JS.put("status", 510);
//
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//        }
//        return JS;
//    }

    /**
     * 获取检验编码、可用库存
     *
     * @param mommaterialcode
     * @param houseId
     */
    @Override
    public JSONObject getInCodeData(String mommaterialcode, String houseId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            //通过物料编码、仓库id获取检验编码以及可用库存
            StringBuilder outSql = new StringBuilder("select  DISTINCT " +
                    "wh.id," +
                    "mx.MomAvailableStock," +
                    "wh.MomInspectionCode " +
                    " FROM DGMOMPTDGMOMGLLJJCKGLKCMX MX, " +
                    " DGMOMPTDGMOMGLLJJCKGLJCSJWH wh where  WH.ID=MX.MomMaterialId and wh.MomMaterialCode='" + mommaterialcode + "' and mx.MomWarehouseId='" + houseId + "'  ");
            List<MaterialMessage> data = jdbcutils.getForList(conn, MaterialMessage.class, outSql.toString());//
            data.stream().map(
                    object -> {//完成数量赋值
                        MaterialMessage detail = new MaterialMessage();
                        BeanUtils.copyProperties(object, detail);
                        if (detail.getMomquantity() == null)
                            detail.setMomquantity(new BigDecimal("0"));
                        return detail;
                    }).map(
                    object -> {//完成数量赋值
                        MaterialMessage detail = new MaterialMessage();
                        BeanUtils.copyProperties(object, detail);
                        if (detail.getMomavailablestock() == null)
                            detail.setMomavailablestock(new BigDecimal("0"));
                        return detail;
                    }).collect(Collectors.toList());
            JS.put("data", data);

        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取出库编码下拉
     *
     * @param mommaterialid
     * @param houseId
     * @return
     */
    @Override
    public JSONObject getOutCodeData(String mommaterialid, String houseId, String momjobnumber, String mompartno) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            //通过物料编码、仓库id获取检验编码以及可用库存
            StringBuilder outSql = new StringBuilder("" +
                    "select * from(" +
                    "select  DISTINCT " +
                    "wh.id," +
                    "mx.MomPhysicallnventory MomAvailableStock," +
                    "mx.MomInspectionCode," +
                    "mx.mombakingcount, " +
                    " hw.id momtranshipmenthw, " +
                    " hw.MOMGOODSALLOCATION momtranshipmenthwname, " +
                    "to_char(mx.momperiodvalidity, 'YYYY-MM-DD' ) momperiodvalidity," +
                    " kq.id momtranshipmentkq, " +
                    " kq.MOMRESERVOIRAREANAME  momtranshipmentkqname, " +
                    " hw.id momgoodsallocationid, " +
                    " hw.MOMGOODSALLOCATION momgoodsallocation, " +
                    " kq.id momreservoirareaid, " +
                    " kq.MOMRESERVOIRAREANAME  momreservoirareaname," +
                    " mx.momjobnumber," +
                    " mx.mompartno," +
                    " mx.momisspecialuse  " +
                    " FROM " +
                    " DGMOMPTDGMOMGLLJJCKGLKCMX MX " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH wh ON WH.ID = MX.MomMaterialId  and wh.momdatastate='0' " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON mx.MOMGOODSALLOCATIONID = hw.ID and hw.momdatastate='0' " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON kq.id = mx.MOMRESERVOIRAREAID and kq.momdatastate='0' " +
                    "where  wh.id='" + mommaterialid + "' and mx.MomWarehouseId='" + houseId + "' and mx.MOMPHYSICALLNVENTORY>0 and mx.MomIsGrant='1' and mx.momdatastate='0' ");
            if ("49d8b6d4-21e8-4110-988a-d5e4a694296d".equals(houseId)) {
                if (StringUtil.isNotEmpty(momjobnumber))
                    outSql.append(" and ( (mx.momjobnumber like '%" + momjobnumber + "%'  and mx.momisspecialuse='1') or (mx.momisspecialuse ='0' or mx.momisspecialuse is null))");

            } else if (StringUtil.isNotEmpty(momjobnumber) && StringUtil.isNotEmpty(mompartno)) {
                outSql.append(" and ( (mx.momjobnumber='" + momjobnumber + "' and mx.mompartno='" + mompartno + "' and mx.momisspecialuse='1') or (mx.momisspecialuse ='0' or mx.momisspecialuse is null))");
            }
            outSql.append(") ");
            List<MaterialMessage> data = jdbcutils.getForList(conn, MaterialMessage.class, outSql.toString());//
            if (data != null && data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    StringBuilder sql = new StringBuilder("select DISTINCT BATCHNO batno,MANUFACTURER vendor,QCNO,SAPORDERNO,SUPPLIERNAME,WELDVALIDITY from  DGMOMPTDGMOMGLHQYSCZXCCGLMX where QCNO=? ");
                    MaterialMessage message = jdbcutils.getInstance(conn, MaterialMessage.class, sql.toString(), data.get(i).getMominspectioncode());
                    if (message != null) {
                        data.get(i).setBatno(message.getBatno());
                        data.get(i).setVendor(message.getVendor());
                    }
                }
                data = data.stream().map(
                        object -> {//完成数量赋值
                            MaterialMessage detail = new MaterialMessage();
                            BeanUtils.copyProperties(object, detail);
                            if (detail.getMomquantity() == null)
                                detail.setMomquantity(new BigDecimal("0"));
                            return detail;
                        }).map(
                        object -> {//完成数量赋值
                            MaterialMessage detail = new MaterialMessage();
                            BeanUtils.copyProperties(object, detail);
                            if (detail.getMomavailablestock() == null)
                                detail.setMomavailablestock(new BigDecimal("0"));
                            return detail;
                        }).collect(Collectors.toList());
            }
            JS.put("data", data == null ? new ArrayList<>() : data);

        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e instanceof RuntimeException) {
                JS.put("info", e.getMessage());
            }
            JS.put("info", "查询数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 批量删除
     *
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject deleteBatData(QueryVo queryVo) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder ids = new StringBuilder("");
            //去重
            Map<String, Integer> map = new HashMap<>();
            for (int i = 0; i < queryVo.getIds().size(); i++) {
                if (!map.containsKey(queryVo.getIds().get(i)))
                    map.put(queryVo.getIds().get(i), 1);
            }
            //整合删除ids
            for (Map.Entry<String, Integer> id : map.entrySet()) {
                ids.append("'" + id.getKey() + "',");
            }
            ids = (ids.substring(ids.length() - 1).equals(",")) ? new StringBuilder(ids.substring(0, ids.length() - 1)) : ids;
            String deleteSql = " update DGMOMPTDGMOMGLLJJCKGLSLCRK set momdatastate='1' where id in (" + ids + ")";//逻辑删除出入库主表数据
            String deleteDetailSql = "update DGMOMPTLJSLCRKMX set momdatastate='1' where parentid in (" + ids + ")";//逻辑删除出入库子表数据
            Integer result = jdbcutils.update(conn, deleteSql);
            Integer result1 = jdbcutils.update(conn, deleteDetailSql);
            if (result == 0 || result1 == 0) {
                throw new RuntimeException("删除数据失败!");
            }
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "删除数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 工号下拉框
     *
     * @return
     */
    @Override
    public JSONObject getJobNumbers() {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder jobNumbers = new StringBuilder("select DISTINCT MOMJOBNUMBER from DGMOMPTDGMOMGLCLFSCGL where momworkshopld in(" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ") and hasdeleted=0");
            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, jobNumbers.toString());
            inOrOutBounds = inOrOutBounds.stream().filter(inOrOutBound -> inOrOutBound.getMomjobnumber() != null).sorted(Comparator.comparing(InOrOutBound::getMomjobnumber)).collect(Collectors.toList());
            JS.put("data", inOrOutBounds);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);

        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 部件图号下拉框
     *
     * @return
     */
    @Override
    public JSONObject getPartDrawNo(String jobnumber) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder partDrawNos = new StringBuilder("select DISTINCT MOMPARTSDRAWINGNUMBER momcomponentdrawing,MOMPARTSDRAWINGNAME momcomponentdrawname from DGMOMPTDGMOMGLCLFSCGL where MOMJOBNUMBER=? and  momworkshopld in(" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ") and hasdeleted=0");
            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, partDrawNos.toString(), jobnumber);
            inOrOutBounds = inOrOutBounds.stream().filter(inOrOutBound -> inOrOutBound.getMomcomponentdrawing() != null).filter(inOrOutBound -> inOrOutBound.getMomcomponentdrawname() != null).sorted(Comparator.comparing(InOrOutBound::getMomcomponentdrawname)).collect(Collectors.toList());
            JS.put("data", inOrOutBounds);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getProcessNumber(String jobnumber) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    " mx.MOMCODENUMBER MOMPROCESSNUMBER," +
                    " mx.MOMDRAWING MOMCompDrawNo," +
                    " bz.Mompartsdrawingnumber momcomponentdrawing " +
                    "FROM " +
                    " DGMOMPTDGMOMGLHQYSCZXBHBZ bz  " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX mx on mx.PARENTID=bz.id " +
                    "WHERE " +
                    " bz.MOMJOBNUMBER =? " +
//                " and bz.MOMPARTSDRAWINGNUMBER=? " +
                    " and mx.MOMDRAWING is not null " +
                    " and mx.MOMDATASTATE=0 " +
                    " and bz.MOMDATASTATE=0 " +
                    " and bz.MOMFACTORYID='27c506db-db09-4e6d-a44e-02eaa9eb41e6' " +
                    " ORDER BY " +
                    " TO_NUMBER(REGEXP_REPLACE(mx.MOMCODENUMBER, '[^0-9]', ''))");
            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, sql.toString(), jobnumber);
            JS.put("data", inOrOutBounds);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getCompDrawNo(String jobnumber, String processnumber) {
        if (StringUtil.isEmpty(jobnumber))
            throw new RuntimeException("请输入工号");
        if (StringUtil.isEmpty(processnumber))
            throw new RuntimeException("请输入流程号");
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    " mx.MOMDRAWING MOMCompDrawNo," +
                    " bz.Mompartsdrawingnumber momcomponentdrawing " +
                    "FROM " +
                    " DGMOMPTDGMOMGLHQYSCZXBHBZ bz  " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX mx on mx.PARENTID=bz.id " +
                    "WHERE " +
                    " bz.MOMJOBNUMBER =? " +
                    " and mx.MOMCODENUMBER=? " +
                    " and mx.MOMDRAWING is not null " +
                    " and mx.MOMDATASTATE=0 " +
                    " and bz.MOMDATASTATE=0 " +
                    " ORDER BY " +
                    " TO_NUMBER(REGEXP_REPLACE(mx.MOMCODENUMBER, '[^0-9]', ''))");
            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, sql.toString(), jobnumber, processnumber);
            JS.put("data", inOrOutBounds);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * App焊材申领出库首页查询数据
     *
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject getInOrOutBoundListApp(QueryVo queryVo) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //焊材申领出入库主表数据sql
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    " rk.id," +
                    " rk.MOMNUMBER, " +
                    " to_char( rk.MOMDOCUMENTTIME,'yyyy-mm-dd')  MOMDOCUMENTTIME, " +
                    "  rk.MOMJOBNUMBER, " +
                    "  rk.MOMCOMPONENTDRAWING, " +
                    "  rk.MOMDOCUMENTSTATUS, " +
                    "  rk.MOMHANDLEDBY, " +
                    "  rk.MOMAPPLICANT, " +
                    "  rk.MOMASSIGNMENTGROUP," +
                    "  rk.momprocessnumber," +
                    "  rk.momcompdrawno, " +
                    "  rk.momwarehousename " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJJCKGLSLCRK rk " +
                    " LEFT JOIN DGMOMPTDGMOMGLLXRYFZXX xx on instr(xx.MOMWAREHOUSEID,rk.MOMWAREHOUSE)>0 " +
                    " WHERE " +
                    "  rk.MOMDATASTATE='0' ");
            if (queryVo.getMomJobNumber() != null && !queryVo.getMomJobNumber().equals("")) {
                sql.append(" and  rk.MOMJOBNUMBER like '%" + queryVo.getMomJobNumber() + "%'");
            }
            if (queryVo.getMomComponentDrawing() != null && !queryVo.getMomComponentDrawing().equals("")) {
                sql.append(" and  rk.MOMCOMPONENTDRAWING like '%" + queryVo.getMomComponentDrawing() + "%'");
            }
            if (queryVo.getMomApplicant() != null && !queryVo.getMomApplicant().equals("")) {
                sql.append(" and  rk.MomApplicant like '%" + queryVo.getMomApplicant() + "%'");
            }
            if (queryVo.getMomnumber() != null && !queryVo.getMomnumber().equals("")) {
                sql.append(" and  rk.MOMNUMBER like '%" + queryVo.getMomnumber() + "%'");
            }
            if (queryVo.getMomDocumentStatus() != null && !queryVo.getMomDocumentStatus().equals("") && !queryVo.getMomDocumentStatus().equals("9")) {
                if(queryVo.getMomDocumentStatus().equals("3"))
                    sql.append(" and  rk.MOMDOCUMENTSTATUS in ('3','11')");
                else
                    sql.append(" and  rk.MOMDOCUMENTSTATUS ='" + queryVo.getMomDocumentStatus() + "'");
            }

            if (queryVo.getMomDocumentTime() != null) {
                if (queryVo.getMomDocumentTime().length == 2)
                    sql.append(" and rk.MomDocumentTime >=to_TIMESTAMP('" + queryVo.getMomDocumentTime()[0] + " 00:00:00" + "','yyyy-mm-dd HH24:MI:SS.FF') and MomDocumentTime <to_TIMESTAMP('" + queryVo.getMomDocumentTime()[1] + " 23:59:59" + "','yyyy-mm-dd HH24:MI:SS.FF')");
//                else if (queryVo.getMomDocumentTime().length == 1 || (queryVo.getMomDocumentTime().length == 2 && queryVo.getMomDocumentTime()[0].equals(queryVo.getMomDocumentTime()[1]))) {
//                    sql.append(" and instr(to_char( rk.MOMDOCUMENTTIME, 'yyyy-mm-dd' ),'"+queryVo.getMomDocumentTime()[0]+"') >0");
//                }
            }
            if (queryVo.getMomDocumentType() != null && !queryVo.getMomDocumentType().equals("")) {
                sql.append(" and  rk.MomDocumentType = '" + queryVo.getMomDocumentType() + "'");
            }
            sql.append(getWorkShopIds(conn,"xx.MOMFACTORYID"));
            StringBuilder countSql = new StringBuilder(sql);
            countSql.insert(0, "select count(*)  from (");
            countSql.append(" )");
            //总数
            BigDecimal total = jdbcutils.getValue(conn, countSql.toString());
            //分页
            sql.insert(0, "SELECT " +
                    " id," +
                    " MOMNUMBER, " +
                    " MOMDOCUMENTTIME, " +
                    " MOMJOBNUMBER, " +
                    " MOMCOMPONENTDRAWING, " +
                    " MOMDOCUMENTSTATUS, " +
                    " MOMHANDLEDBY, " +
                    " MOMAPPLICANT, " +
                    " MOMASSIGNMENTGROUP," +
                    " momprocessnumber," +
                    " momcompdrawno, " +
                    " momwarehousename " +
                    " FROM ( select d.*,ROWNUM r from (");
            if ("1".equals(queryVo.getMomDocumentStatus())) {
                sql.append("  order by MOMDOCUMENTTIME DESC,MOMNUMBER");
            } else {
                sql.append("  order by MOMNUMBER");
            }
            sql.append(
                    " ) d " +
                            "WHERE" +
                            " ROWNUM <=  " + queryVo.getPageSize() * queryVo.getCurrentPage() +
                            "  ) dk " +
                            " WHERE" +
                            " dk.R >=" + (queryVo.getPageSize() * (queryVo.getCurrentPage() - 1) + 1));
            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, sql.toString());
            JS.put("inOrOutBounds", inOrOutBounds == null ? new ArrayList<InOrOutBound>() : inOrOutBounds);
            JS.put("total", total == null ? 0 : total);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 焊材退库为待退库首页数据App
     *
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject returnStockDataApp(QueryVo queryVo) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //焊材申领出入库主表数据sql
            StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                    "   rk.id, " +
                    "   rk.MOMNUMBER, " +
                    "   to_char(rk.MOMDOCUMENTTIME, 'yyyy-mm-dd' ) MOMDOCUMENTTIME, " +
                    "   rk.MOMJOBNUMBER, " +
                    "   rk.MOMCOMPONENTDRAWING, " +
                    "   rk.MOMDOCUMENTSTATUS, " +
                    "   rk.MOMHANDLEDBY, " +
                    "   rk.MOMAPPLICANT, " +
                    "   rk.MOMASSIGNMENTGROUP," +
                    "   rk.MOMWAREHOUSENAME," +
                    "   rk.momprocessnumber," +
                    "   rk.momweldedparts," +
                    "   rk.momsteelsealnumber," +
                    "   mx.momspecifications," +
                    "   mx.momweldingmaterialgrade  " +
                    "  FROM " +
                    "   DGMOMPTDGMOMGLLJJCKGLSLCRK rk " +
                    "   LEFT JOIN (" +
                    " SELECT " +
                    " sum( kmx.momquantity ) momquantity, " +
                    " sum( to_number( nvl( kmx.momby10, 0 ) ) ) momby10, " +
                    " kmx.ParentID, " +
                    " REGEXP_REPLACE( LISTAGG ( TO_CHAR( wh.MOMSPECIFICATIONS ), ',' ) WITHIN GROUP ( ORDER BY PARENTID ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) momspecifications, " +
                    " REGEXP_REPLACE( LISTAGG ( TO_CHAR( wh.MomMark ), ',' ) WITHIN GROUP ( ORDER BY PARENTID ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) momweldingmaterialgrade  " +
                    "FROM " +
                    " DGMOMPTLJSLCRKMX kmx " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH wh ON wh.id = kmx.MOMMATERIALID  " +
                    " AND wh.MOMDATASTATE = 0  " +
                    "WHERE " +
                    " kmx.MOMDATASTATE = '0'  " +
                    "GROUP BY " +
                    " kmx.PARENTID" +
                    ") mx ON mx.PARENTID=rk.id  " +
                    " LEFT JOIN DGMOMPTDGMOMGLLXRYFZXX xx on instr(xx.MOMWAREHOUSEID,rk.MOMWAREHOUSE)>0 " +
                    "where rk.momdatastate='0' " +
                    "  AND mx.momquantity > mx.momby10");
            if (StringUtil.isNotEmpty(queryVo.getMomJobNumber())) {
                sql.append(" and rk.MOMJOBNUMBER like '%" + queryVo.getMomJobNumber() + "%'");
            }
            if (StringUtil.isNotEmpty(queryVo.getMomComponentDrawing())) {
                sql.append(" and rk.MOMCOMPONENTDRAWING like '%" + queryVo.getMomComponentDrawing() + "%'");
            }
            if (StringUtil.isNotEmpty(queryVo.getMomDocumentStatus()) && !queryVo.getMomDocumentStatus().equals("9") && !queryVo.getMomDocumentStatus().equals("8")) {
                sql.append(" and rk.MOMDOCUMENTSTATUS ='" + queryVo.getMomDocumentStatus() + "'");
            }
            if (StringUtil.isNotEmpty(queryVo.getMomnumber())) {
                sql.append(" and rk.MOMNUMBER like '%" + queryVo.getMomnumber() + "%'");
            }
            if (queryVo.getMomDocumentStatus() != null && !"".equals(queryVo.getMomDocumentStatus()) && queryVo.getMomDocumentStatus().equals("8")) {
                sql.append(" and rk.MOMDOCUMENTSTATUS in('1','4')");
            }
            if (queryVo.getMomDocumentTime() != null) {
                if (queryVo.getMomDocumentTime().length == 2)
                    sql.append(" and rk.MomDocumentTime >=to_TIMESTAMP('" + queryVo.getMomDocumentTime()[0] + " 00:00:00" + "','yyyy-mm-dd HH24:MI:SS.FF') and MomDocumentTime <to_TIMESTAMP('" + queryVo.getMomDocumentTime()[1] + " 23:59:59" + "','yyyy-mm-dd HH24:MI:SS.FF')");
//                else if (queryVo.getMomDocumentTime().length == 1 || (queryVo.getMomDocumentTime().length == 2 && queryVo.getMomDocumentTime()[0].equals(queryVo.getMomDocumentTime()[1]))) {
//                    sql.append(" and instr(to_char( rk.MOMDOCUMENTTIME, 'yyyy-mm-dd' ),'"+queryVo.getMomDocumentTime()[0]+"') >0");
//                }
            }
            if(StringUtil.isNotEmpty(queryVo.getMomWarehouse()))
                sql.append(" and instr(rk.MOMWAREHOUSE,'" + queryVo.getMomWarehouse() + "')>0");
            if (StringUtil.isNotEmpty(queryVo.getMomDocumentType())) {
                sql.append(" and rk.MomDocumentType = '" + queryVo.getMomDocumentType() + "'");
            }
            if (StringUtil.isNotEmpty(queryVo.getMomApplicant())) {
                sql.append(" and rk.momapplicant = '" + queryVo.getMomApplicant() + "'");
            }
            String userName = new UserData().getUserData();
            String dataAuthResultFilter = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dataAuthResultFilter = dataAuthResultFilter.replaceAll("SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  \\(  \\(ID in \\(", "").replaceAll("\\)\\) \\)", "");
            if (!dataAuthResultFilter.contains("a25ba54e-3a09-479b-aaff-d6b4181bce86")) {
                if ("1".equals(queryVo.getType()) && StringUtil.isEmpty(queryVo.getMomApplicant()) && StringUtil.isEmpty(queryVo.getMomComponentDrawing())) {
                    sql.append(" and rk.momapplicant='" + userName + "'");
                }
            }
            if (StringUtil.isNotEmpty(queryVo.getMomsteelsealnumber())) {
                sql.append(" and rk.momsteelsealnumber like '%" + queryVo.getMomsteelsealnumber() + "%'");
            }

            sql.append(getWorkShopIds(conn,"xx.MOMFACTORYID"));
            sql.append(" and  xx.name ='" + userName + "'");

            StringBuilder countSql = new StringBuilder(sql);
            countSql.insert(0, "select count(*)  from (");
            countSql.append(" )");
            //总数
            BigDecimal total = jdbcutils.getValue(conn, countSql.toString());
            //分页
            sql.insert(0, "SELECT " +
                    " id," +
                    " MOMNUMBER, " +
                    " MOMDOCUMENTTIME, " +
                    " MOMJOBNUMBER, " +
                    " MOMCOMPONENTDRAWING, " +
                    " MOMDOCUMENTSTATUS, " +
                    " MOMHANDLEDBY, " +
                    " MOMAPPLICANT, " +
                    " MOMASSIGNMENTGROUP," +
                    " MOMWAREHOUSENAME," +
                    " momweldingmaterialgrade," +
                    " momspecifications," +
                    " momsteelsealnumber," +
                    " momprocessnumber," +
                    " momweldedparts " +
                    " FROM ( select d.*,ROWNUM r from (");
            sql.append(
                    " order by MOMNUMBER ) d " +
                            "WHERE" +
                            " ROWNUM <=  " + queryVo.getPageSize() * queryVo.getCurrentPage() +
                            "  ) dk " +
                            " WHERE" +
                            " dk.R >=" + (queryVo.getPageSize() * (queryVo.getCurrentPage() - 1) + 1));
            List<InOrOutBound> inOrOutBounds = jdbcutils.getForList(conn, InOrOutBound.class, sql.toString());
            JS.put("inOrOutBounds", inOrOutBounds == null ? new ArrayList<InOrOutBound>() : inOrOutBounds);
            JS.put("total", total == null ? 0 : total);
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * App物料选择
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject materialSelect(QueryVo vo) {
        Connection conn = null;
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder materialDataSql = new StringBuilder("SELECT " +
                    " wh.id, " +
                    " wh.MOMMARK momweldingmaterialgrade, " +
                    " wh.MOMMATERIALNAME mommaterialname, " +
                    " wh.MOMSPECIFICATIONS momspecifications, " +
                    " wh.MOMUNIT momunit," +
                    " wh.MomDistributionQtyMax," +
                    " mx.momisspecialuse,  " +
                    " SUM(mx.MomPhysicallnventory) momavailablestock " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJJCKGLKCMX mx " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH wh ON wh.id = mx.MOMMATERIALID  " +
                    "WHERE " +
                    " mx.MOMWAREHOUSEID = ?  " +
                    " AND mx.MOMDATASTATE = '0'  " +
                    " AND wh.MOMDATASTATE = '0'  " +
                    " AND mx.MomPhysicallnventory>0 " +
                    " AND mx.MomIsGrant='1' ");
            StringBuilder alternativeSql = new StringBuilder("SELECT " +
                    " jc.id, " +
                    " gl.MOMJOBNUMBER, " +
                    " gl.MOMPARTSDRAWINGNUMBER mompartdrawingno, " +
                    " jc.MOMMATERIALNAME mommaterialname,  " +
                    " jc.MOMMARK momweldingmaterialgrade, " +
                    " jc.MOMSPECIFICATIONS momspecifications, " +
                    " dy.MOMSUBSTITUTETYPE, " +
                    " qty momavailablestock," +
                    " jc.MomDistributionQtyMax," +
                    " z.momisspecialuse " +
//                    " jc.MOMUNIT momunit " +
                    "FROM " +
                    " DGMOMPTDGMOMGLHCDYMX mx " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH jc ON jc.id = MX.MOMSUBSTITUTEMATERIALLD  " +
                    " AND jc.MOMDATASTATE = '0'  " +
                    " LEFT JOIN ( " +
                    " SELECT " +
                    " sum( MomPhysicallnventory ) qty, " +
                    " MOMMATERIALID, " +
                    " MOMDATASTATE," +
                    " MomIsGrant," +
                    " momisspecialuse   " +
                    " FROM " +
                    " DGMOMPTDGMOMGLLJJCKGLKCMX  " +
                    " WHERE " +
                    " MOMDATASTATE = '0'  " +
                    " AND MOMWAREHOUSEID = ?  " +
                    " AND MOMDATASTATE = '0'  ");
            if (StringUtil.isNotEmpty(vo.getQuery())) {

                if (vo.getQuery().contains("/")) {
                    materialDataSql.append(" and ( ");
                    String[] query = vo.getQuery().split(",");
                    String queryGg = "";
                    String queryPh = "";
                    for (int i = 0; i < query.length; i++) {
                        String gg = query[i].split("/")[1];
                        String ph = query[i].split("/")[0];
                        if (StringUtil.isNotEmpty(gg) && StringUtil.isNotEmpty(ph) && !gg.equals("null")) {
                            materialDataSql.append("(wh.MOMSPECIFICATIONS like '%" + gg.replace("Φ", "").replace("φ", "") + "%' and wh.MOMMARK='" + ph + "') ");
                        }
                        if ((StringUtil.isEmpty(gg) || gg.equals("null")) && StringUtil.isNotEmpty(ph))
                            materialDataSql.append("(wh.MOMMARK='" + ph + "' and (wh.MOMSPECIFICATIONS is null or wh.MOMSPECIFICATIONS='')) ");
                        if (i < query.length - 1)
                            materialDataSql.append(" or ");
                    }
                    materialDataSql.append(")");
                } else
                    materialDataSql.append(" and (wh.MOMSPECIFICATIONS like '%" + vo.getQuery() + "%' or wh.MOMMARK like '%" + vo.getQuery() + "%') ");
            }
            if ("49d8b6d4-21e8-4110-988a-d5e4a694296d".equals(vo.getHouseId()) || (StringUtils.isNotEmpty(vo.getMomWarehouse())&&vo.getMomWarehouse().startsWith("201"))) {
                if (StringUtil.isNotEmpty(vo.getMomJobNumber())) {
                    materialDataSql.append(" and ( (mx.momjobnumber like '%" + vo.getMomJobNumber() + "%'  and mx.momisspecialuse='1') or (mx.momisspecialuse ='0' or mx.momisspecialuse is null)) ");
                    alternativeSql.append(" and ( (momjobnumber like '%" + vo.getMomJobNumber() + "%'  and momisspecialuse='1') or (momisspecialuse ='0' or momisspecialuse is null)) ");
                }
            } else if (StringUtil.isNotEmpty(vo.getMomJobNumber()) && StringUtil.isNotEmpty(vo.getMomComponentDrawing())) {
                materialDataSql.append(" and ( (mx.momjobnumber='" + vo.getMomJobNumber() + "' and mx.mompartno='" + vo.getMomComponentDrawing() + "' and mx.momisspecialuse='1') or (mx.momisspecialuse ='0' or mx.momisspecialuse is null)) ");
                alternativeSql.append(" and ( (momjobnumber='" + vo.getMomJobNumber() + "' and mompartno='" + vo.getMomComponentDrawing() + "' and momisspecialuse='1') or (momisspecialuse ='0' or momisspecialuse is null)) ");
            }
            alternativeSql.append(" GROUP BY " +
                    " MOMMATERIALID, " +
                    " MOMDATASTATE," +
                    " MomIsGrant," +
                    " momisspecialuse  " +
                    " ) z ON z.MOMDATASTATE = '0'  " +
                    " AND mx.MOMSUBSTITUTEMATERIALLD = z.MOMMATERIALID  " +
                    " LEFT JOIN DGMOMPTDGMOMGLHCDY DY ON dy.id=mx.PARENTID " +
                    " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON dy.MOMPARTPLANLD = gl.id  " +
                    "WHERE " +
                    " parentid in ( SELECT PARENTID FROM DGMOMPTDGMOMGLHCDYMX WHERE MOMSUBSTITUTEMATERIALLD = ? )  " +
                    " AND mx.MOMSUBSTITUTEMATERIALLD != ?" +
                    " AND MomIsGrant='1' " +
                    " AND qty>0");
            materialDataSql.append("GROUP BY " +
                    " wh.id, " +
                    " wh.MOMMARK, " +
                    " wh.MOMMATERIALNAME, " +
                    " wh.MOMSPECIFICATIONS, " +
                    " wh.MOMUNIT," +
                    " wh.MomDistributionQtyMax," +
                    " mx.momisspecialuse  ");
            List<MaterialMessage> materialMessages = jdbcutils.getForList(conn, MaterialMessage.class, materialDataSql.toString(), vo.getHouseId());

            String getOutQty = "SELECT " +
                    " sum(mx.MOMQUANTITY)  " +
                    "FROM " +
                    " DGMOMPTLJSLCRKMX mx, " +
                    " DGMOMPTDGMOMGLLJJCKGLSLCRK rk  " +
                    "WHERE " +
                    " rk.MOMDATASTATE = '0'  " +
                    " AND mx.MOMDATASTATE = '0'  " +
                    " AND mx.ParentID = rk.id  " +
                    " AND rk.MomDocumentStatus = '3'  " +
                    " AND rk.MomDocumentType = '1'  " +
                    " AND mx.MomRedRush = '0'  " +
                    " AND mx.MomMaterialId =?  " +
                    " AND rk.MomWarehouse =? " +
                    " AND mx.momisspecialuse=?";
            Map<String, MaterialMessage> map1 = new HashMap<>();
            for (MaterialMessage materialMessage : materialMessages) {
                if (!map1.containsKey(materialMessage.getId())) {
                    map1.put(materialMessage.getId(), materialMessage);
                } else {
                    if ("0".equals(map1.get(materialMessage.getId()).getMomisspecialuse()) && "1".equals(materialMessage.getMomisspecialuse())) {
                        map1.put(materialMessage.getId(), materialMessage);
                    }
                }
            }
            List<MaterialMessage> mapList = new ArrayList<>();
            for (Map.Entry<String, MaterialMessage> m : map1.entrySet()) {
                mapList.add(m.getValue());
            }
            materialMessages = mapList;
            if (materialMessages != null && materialMessages.size() > 0) {

                for (int i = 0; i < materialMessages.size(); i++) {
                    BigDecimal subQty = jdbcutils.getValue(conn, getOutQty, materialMessages.get(i).getId(), vo.getHouseId(), materialMessages.get(i).getMomisspecialuse());
                    if (subQty != null)
                        materialMessages.get(i).setMomavailablestock(materialMessages.get(i).getMomavailablestock().subtract(subQty));
                    List<Alternative> alternativeList = jdbcutils.getForList(conn, Alternative.class, alternativeSql.toString(), vo.getHouseId(), materialMessages.get(i).getId(), materialMessages.get(i).getId());
                    List<Alternative> alternativeZD = new ArrayList<>();
                    List<Alternative> alternativePT = new ArrayList<>();
                    if (alternativeList != null && alternativeList.size() > 0) {

                        for (int j = 0; j < alternativeList.size(); j++) {
                            if (materialMessages.get(i).getMomisspecialuse().equals(alternativeList.get(j).getMomisspecialuse())) {
                                BigDecimal subAltQty = jdbcutils.getValue(conn, getOutQty, alternativeList.get(j).getId(), vo.getHouseId(), alternativeList.get(j).getMomisspecialuse());
                                if (subAltQty != null && subAltQty.compareTo(new BigDecimal("0")) == 1)
                                    alternativeList.get(j).setMomavailablestock(alternativeList.get(j).getMomavailablestock().subtract(subAltQty));
                                if (alternativeList.get(j).getMomsubstitutetype().equals("0"))
                                    alternativeZD.add(alternativeList.get(j));
                                else
                                    alternativePT.add(alternativeList.get(j));
                            }
                        }
                    }
//                    if (alternativeZD.size() != 0)
//                        alternativeZD = alternativeZD.stream().filter(t -> t.getMomavailablestock().compareTo(new BigDecimal("0")) == 1).collect(Collectors.toList());
//                    if (alternativePT.size() != 0)
//                        alternativePT = alternativePT.stream().filter(t -> t.getMomavailablestock().compareTo(new BigDecimal("0")) == 1).collect(Collectors.toList());

                    materialMessages.get(i).setAlternativeList((alternativeZD.size() == 0 ? alternativePT : alternativeZD).size() == 0 ? null : (alternativeZD.size() == 0 ? alternativePT : alternativeZD));
                }

                Map<String, List<MaterialMessage>> map = materialMessages.stream().filter(t -> t.getMomavailablestock().compareTo(new BigDecimal("0")) == 1).sorted(Comparator.comparing(MaterialMessage::getMomweldingmaterialgrade))
                        .collect(Collectors.groupingBy(MaterialMessage::getMommaterialname));
                JS.put("data", map == null ? new HashMap<String, List<MaterialMessage>>() : map);
            } else {
                throw new RuntimeException("未查到物料信息!");
            }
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

    //数据统计新增或修改
    @Override
    public JSONObject insertMenuQty(String menuId, String qty) {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据统计新增或修改成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String selectMenuQtySql = "SELECT count(*) FROM DGMOMPTDGMOMGLLJJCKGLSJTJB WHERE MOMMENUID=? ";
            String insertMenuQtySql = "INSERT INTO DGMOMPTDGMOMGLLJJCKGLSJTJB(ID,MOMMENUID,MOMQTY) VALUES(?,?,?) ";
            int result = 1;
            BigDecimal count = jdbcutils.getValue(conn, selectMenuQtySql, menuId);
            if (count != null && count.compareTo(new BigDecimal("0")) == 1) {
                result = jdbcutils.update(conn, "UPDATE DGMOMPTDGMOMGLLJJCKGLSJTJB SET MOMQTY=MOMQTY+? WHERE MOMMENUID=? ", new BigDecimal(qty), menuId);
            } else
                result = jdbcutils.update(conn, insertMenuQtySql, UUID.randomUUID().toString(), menuId, qty);
            if (result == 0) {
                JS.put("status", 511);
                JS.put("info", "数据统计新增或修改失败!");
                throw new RuntimeException("数据统计新增或修改失败!");
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>数据统计新增或修改成功");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    //数据统计删除
    @Override
    public JSONObject updateMenuQty(String menuId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "删除数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Integer result = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLSJTJB set momqty=0 where mommenuid=?", menuId);
            if (result == 0) {
                JS.put("status", 511);
                JS.put("info", "删除数据失败!");
                throw new RuntimeException("删除数据失败!");
            }

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>数据统计删除结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject selectMenuQty() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Menu> result = jdbcutils.getForList(conn, Menu.class, "select mommenuid,momqty from  DGMOMPTDGMOMGLLJJCKGLSJTJB where momqty>0");
            JS.put("data", result == null ? new ArrayList<>() : result);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据成功结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject importMaterialData(MultipartBody file) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Map<String, Object>> dto = getMaterialDataDto(conn, file);
            PreparedStatement ps = null;
            ps = conn.prepareStatement(insertKCMXSql);
            for (Map<String, Object> map : dto) {
                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, new UserData().getUserData());
                ps.setObject(3, new UserData().getNowTime().toString());
                ps.setObject(4, map.get("momphysicallnventory"));
                ps.setObject(5, new UserData().getNowTime().toString());
                ps.setObject(6, map.get("materialId"));
                ps.setObject(7, map.get("kqId"));
                ps.setObject(8, map.get("houseId"));
                ps.setObject(9, map.get("hwId"));
                ps.setObject(10, map.get("inspectionCode"));
                ps.setObject(11, map.get("periodvalidity"));
                ps.setObject(12, map.get("bakingcount"));
                ps.setObject(13, map.get("momisgrant"));
                ps.setObject(14, map.get("momisspecialuse"));
                ps.setObject(15, map.get("momjobnumber"));
                ps.setObject(16, map.get("mompartno"));
                ps.addBatch();
            }

            JS.put("info", "导入数据成功!");
            JS.put("status", 200);
            ps.executeBatch();
            ps.close();
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>导入数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @NotNull
    private List<Map<String, Object>> getMaterialDataDto(Connection conn, MultipartBody file) throws RuntimeException, IOException {
        List<Map<String, Object>> returnList = new ArrayList<>();
        List<Attachment> attachments = file.getAllAttachments();
        for (Attachment attachment : attachments) {
            Map<Object, List<List<Object>>> listValuesMap = getObjectListMap(attachment);
            List<List<Object>> list = listValuesMap.get(0);
            int i = 0;
            for (List<Object> columnValue : list) {
                if (i > 0) {
                    Map<String, Object> map = new HashMap<>();
                    extracted(i, columnValue);
                    String houseId = jdbcutils.getValue(conn, "select id from DGMOMPTDGMOMGLLJJCKGLCKXX where instr(MOMWAREHOUSENAME,?)>0 and momdatastate='0'", columnValue.get(0));
                    map.put("houseId", StringUtils.isEmpty(houseId) ? "" : houseId);
                    String kqId = jdbcutils.getValue(conn, "select id from DGMOMPTDGMOMGLLJJCKGLKQXX where instr(MOMRESERVOIRAREANAME,?)>0 and momdatastate='0' " + (StringUtil.isNotEmpty(houseId) ? " and MOMWAREHOUSENAME='" + houseId + "'" : ""), columnValue.get(1));
                    map.put("kqId", StringUtils.isEmpty(kqId) ? "" : kqId);

                    StringBuilder materialSql = new StringBuilder("select id from DGMOMPTDGMOMGLLJJCKGLJCSJWH where  momdatastate='0' ");
                    if (ObjectUtil.isNotEmpty(columnValue.get(3))) {
                        String materialMark = columnValue.get(3).toString();
                        materialMark = materialMark.replaceAll(" ", "");
                        materialSql.append(" and MOMMARK= '" + materialMark + "'");
                    }
                    if (ObjectUtil.isNotEmpty(columnValue.get(2))) {
                        materialSql.append(" and MOMMATERIALNAME= '" + columnValue.get(2) + "'");
                    }
                    if (ObjectUtil.isNotEmpty(columnValue.get(4))) {
                        materialSql.append(" and instr(MOMSPECIFICATIONS,'" + ((String) columnValue.get(4)).replace("φ", "") + "')>0 ");
                    } else {
                        materialSql.append(" and MOMSPECIFICATIONS is null ");
                    }
                    String materialId = jdbcutils.getValue(conn, materialSql.toString());
//
                    if (StringUtils.isEmpty(materialId)) {
                        throw new RuntimeException("第" + i + "行未找到物料基础信息");
                    }

                    map.put("materialId", materialId);
                    String hwId = jdbcutils.getValue(conn, "select id from DGMOMPTDGMOMGLLJJCKGLHWXX where instr(MOMGOODSALLOCATION,?)>0 and momdatastate='0' " + (StringUtil.isNotEmpty(houseId) ? " and MOMWAREHOUSENAME='" + houseId + "'" : "") + (StringUtil.isNotEmpty(kqId) ? " and MOMRESERVOIRAREAMESSAGE='" + kqId + "'" : ""), columnValue.get(9));
                    map.put("hwId", StringUtils.isEmpty(hwId) ? "" : hwId);
                    map.put("inspectionCode", columnValue.get(5));
                    map.put("periodvalidity", ObjectUtil.isEmpty(columnValue.get(6)) ? "2999-01-01" : columnValue.get(6));
                    map.put("bakingcount", columnValue.get(7));
                    map.put("momphysicallnventory", columnValue.get(8));
                    map.put("momjobnumber", columnValue.get(10));
                    map.put("mompartno", columnValue.get(11));
                    map.put("momisgrant", columnValue.get(12).equals("否") ? 0 : 1);
                    map.put("momisspecialuse", columnValue.get(13).equals("否") ? 0 : 1);
                    returnList.add(map);
                }
                i++;
            }
        }

        return returnList;
    }

    @NotNull
    private Map<Object, List<List<Object>>> getObjectListMap(Attachment attachment) throws IOException {

        try {
            Map<Object, List<List<Object>>> listValuesMap = null;
            DataHandler dataHandler = attachment.getDataHandler();
            //文件名称
            String fileName = dataHandler.getDataSource().getName();
            //文件类型
            String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
            InputStream inputStream = dataHandler.getInputStream();
            // 使用inputStream创建Workbook
            Workbook workbook = WorkbookFactory.create(inputStream);
            // 处理workbook...
            listValuesMap = ExcelUtil.readDataFromExcels(workbook, 0);

            if (StringUtil.isEmpty(listValuesMap) || listValuesMap.size() > 1) {
                throw new RuntimeException("上传的文件sheet页不能大于1个");
            }
            return listValuesMap;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void extracted(int i, List<Object> columnValue) throws RuntimeException {
        if (StringUtil.isEmpty(columnValue.get(0)))
            throw new RuntimeException("第" + (i + 1) + "行,仓库为空");
        if (StringUtil.isEmpty(columnValue.get(1)))
            throw new RuntimeException("第" + (i + 1) + "行,库区为空");
        if (StringUtil.isEmpty(columnValue.get(2)))
            throw new RuntimeException("第" + (i + 1) + "行,名称为空");
        if (StringUtil.isEmpty(columnValue.get(3)))
            throw new RuntimeException("第" + (i + 1) + "行,规格为空");
        if (StringUtil.isEmpty(columnValue.get(5)))
            throw new RuntimeException("第" + (i + 1) + "行,检验编码为空");
        if (StringUtil.isEmpty(columnValue.get(8)))
            throw new RuntimeException("第" + (i + 1) + "行,库存量为空");
        if (StringUtil.isEmpty(columnValue.get(9)))
            throw new RuntimeException("第" + (i + 1) + "行,货位为空");
        if (StringUtil.isEmpty(columnValue.get(12)))
            throw new RuntimeException("第" + (i + 1) + "行,是否可下发为空");
        if (StringUtil.isEmpty(columnValue.get(13)))
            throw new RuntimeException("第" + (i + 1) + "行,是否专用为空");
    }
//    @Override
//    public JSONObject getDetail(String id) {
//        Connection conn = null;
//        JSONObject JS = new JSONObject();
//        JS.put("info", "获取数据成功!");
//        JS.put("status", 200);
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//            StringBuilder materialDataSql=new StringBuilder("");
//            List<MaterialMessage> materialMessages=jdbcutils.getForList(conn,MaterialMessage.class,materialDataSql.toString(),id);
//            Map<String, List<MaterialMessage>> map = materialMessages.stream()
//                    .collect(Collectors.groupingBy(MaterialMessage::getMommaterialname));
//            JS.put("data",map==null?new HashMap<String,List<MaterialMessage>>():map);
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            JS.put("info", "获取数据失败!");
//            JS.put("status", 510);
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//        }
//        return JS;
//    }


    @Override
    public JSONObject updateStatus(String id) {
        JSONObject JS = new JSONObject();
        JS.put("info", "修改数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Integer result = jdbcutils.update(conn, "update DGMOMPTDGMOMGLLJJCKGLSLCRK set momdocumentstatus='10' where id=? ", id);
            if (result == 0)
                throw new RuntimeException("修改数据失败!");
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>修改数据结束");
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject queryWpsNumber(String partDrawNo, String weldSeamType) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询wps数据, 输入参数partDrawNo:{},weldSeamType:{}", partDrawNo,weldSeamType);
            if (StringUtil.isEmpty(partDrawNo))
                throw new RuntimeException("输入参数partDrawNo为空");

            if(StringUtil.isEmpty(weldSeamType))
                throw new RuntimeException("输入参数weldSeamType为空");
            List<WpsNumber> wpsNumberList = JDBCUtils.getForList(conn,WpsNumber.class,queryWpsNumberSql,partDrawNo, weldSeamType);
            JS.put("data",wpsNumberList);
            JS.put("info", "查询数据成功!");
            return JS;
        });
    }
    @Override
    public JSONObject queryProducerData(String momInspectionCode) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询生产数据, 输入参数momInspectionCode:{}", momInspectionCode);
            if(StringUtils.isEmpty(momInspectionCode))
                throw new RuntimeException("输入参数momInspectionCode为空");
            MaterialMessage message = jdbcutils.getInstance(conn, MaterialMessage.class, queryProducerSql, momInspectionCode);
            JS.put("data",message);
            return JS;
        });
    }
    @Override
    public JSONObject updatePrintPersonAndTime(String id) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始修改打印人及打印时间, 输入参数id:{}", id);
            InOrOutBoundDetail detail = JDBCUtils.getInstance(conn, InOrOutBoundDetail.class, selectDYDataSql, id);
            //打印人
            String printer =detail.getMomPrinter();
            //打印时间
            String printTime = detail.getMomPrintTime();
            if(StringUtil.isEmpty(detail.getMomPrinter()))
                printTime = new UserData().getNowTime().toString();
            else
                printTime = printTime+ "," + new UserData().getNowTime().toString();
            if(StringUtil.isEmpty(detail.getMomPrinter()))
                printer = UserData.getInstance().getUserData();
            else
                printer = printer+","+UserData.getInstance().getUserData();

            Integer result = JDBCUtils.update(conn, updateDYDataSql, printer, printTime, id);
            if (result == 0)
                throw new RuntimeException("修改数据失败!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>修改打印人及打印时间结束");
            JS.put("info", "修改数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject materialApprovalDataApp(QueryVo queryVo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询焊材审批数据, 输入参数queryVo:{}", queryVo);
            List<InOrOutBound> materialApprovalDataApps = JDBCUtils.getForList(conn, InOrOutBound.class, MaterialManagementSql.queryMaterialApprovalDataApp(queryVo),
                    new UserData().getUserData());
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询焊材审批数据结束");
            JS.put("data",materialApprovalDataApps);
            return JS;
        });
    }


    @Override
    public JSONObject updateMaterialApprovalStatus(String id) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始修改焊材审批数据, 输入参数id:{}", id);
            Integer res = JDBCUtils.update(conn, MaterialManagementSql.updateMaterialApprovalStatus.replace("#{id}",StringUtil.conversionDataForIn( id)),new UserData().getUserData());
            if(res<=0)
                throw new RuntimeException("修改审批数据失败!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>修改焊材审批数据结束");
            JS.put("info", "修改审批数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject sendMaterialApplyMessage() {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始发送焊材申请消息");
            List<User> user = JDBCUtils.getForList(conn, User.class, MaterialManagementSql.queryPersonSql, UserData.getInstance().getUserIDData());
            if (CollectionUtil.isEmpty(user))
                throw new RuntimeException("未查到该用户的班组长或作业长信息");
            for (User u : user) {
                String url = processData(HttpUtil.sendMessageToUser, u);
                String str = HttpRequest
                        .post(url)
                        .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                        .execute().body();
                log.error("发送焊材申领消息url:{}", url);
                log.error("发送焊材申领消息结果:{}", str);
            }
            log.info(">>>>>>>>>>>>>>>>>>>>>>发送焊材申请消息结束");
            JS.put("info", "发送焊材申请消息成功!");
            return JS;
        });
    }


    @Override
    public JSONObject queryTransferCardAndWeldingPart(String taskId, String processNo, String weldingNo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询流转卡号以及焊接部位开始");
            if(StringUtil.isEmpty(taskId))
                throw new RuntimeException("派工单ID不能为空!");
            Map<String, String> map = new HashMap<>();
            //查询流转卡号
            String transferCard = JDBCUtils.getValue(conn, MaterialManagementSql.queryTransferCardSql, taskId);
            //拼接流转卡号+工序号+焊接号
            StringBuilder weldingPartBuilder = new StringBuilder();
            if (StringUtils.isNotEmpty(transferCard)) {
                weldingPartBuilder.append(transferCard);
            }
            if (StringUtils.isNotEmpty(processNo)) {
                if (weldingPartBuilder.length() > 0) {
                    weldingPartBuilder.append("+");
                }
                weldingPartBuilder.append(processNo);
            }
            if (StringUtils.isNotEmpty(weldingNo)) {
                if (weldingPartBuilder.length() > 0) {
                    weldingPartBuilder.append("+");
                }
                weldingPartBuilder.append(weldingNo);
            }

            map.put("transferCard", transferCard);
            map.put("weldingPart", weldingPartBuilder.toString());
            JS.put("data",map);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询流转卡号以及焊接部位结束");
            JS.put("info", "查询流转卡号以及焊接部位成功!");
            return JS;
        });
    }

    @Override
    public JSONObject queryInspectionCode(String grade, String specification) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询检验编号(根据牌号/规格)开始");
            if(StringUtil.isEmpty(grade))
                throw new RuntimeException("牌号不能为空!");
            if(StringUtil.isEmpty(specification))
                throw new RuntimeException("规格不能为空!");
            Map<String, String> map = new HashMap<>();
            //查询流转卡号
            List<Map<String,Object>> inspectionCode = JDBCUtils.queryForList(conn, MaterialManagementSql.queryInspectionCodeSql, grade,specification);
            JS.put("data",CollectionUtil.isEmpty(inspectionCode)?new ArrayList<>():inspectionCode);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询检验编号(根据牌号/规格)结束");
            JS.put("info", "查询检验编号(根据牌号/规格)成功!");
            return JS;
        });
    }
    /**
     * 通过WPS号查询关联焊材
     */
    @Override
    public JSONObject queryWeldingMaterialByWps(String wpsNumber) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>通过WPS号查询关联焊材开始");
            if(StringUtil.isEmpty(wpsNumber))
                throw new RuntimeException("WPS号不能为空!");
            List<Map<String,Object>> weldingMaterial = JDBCUtils.queryForList(conn, MaterialManagementSql.queryWeldingMaterialByWpsSql, wpsNumber);
            JS.put("data",CollectionUtil.isEmpty(weldingMaterial)?new ArrayList<>():weldingMaterial);
            return JS;
        });
    }
    @Override
    public JSONObject getTeam104Members() {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询104班组人员开始");
            List<Map<String, Object>> teamMembers = JDBCUtils.queryForList(conn, MaterialManagementSql.getTeam104MembersSql);
            JS.put("data", CollectionUtil.isEmpty(teamMembers) ? new ArrayList<>() : teamMembers);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询104班组人员结束，共查询到{}条记录", teamMembers == null ? 0 : teamMembers.size());
            JS.put("info", "查询104班组人员成功!");
            JS.put("status", 200);
            return JS;
        });
    }
    @Override
    public JSONObject queryDispatchOrderInfoByApplyId(String applyId) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据焊材申领id查询派工单数据开始");
            if (StringUtil.isEmpty(applyId))
                throw new RuntimeException("焊材申领ID不能为空!");
            Map<String, Object> data = JDBCUtils.queryForMap(conn, MaterialManagementSql.queryDataByApplyIdSql, applyId);
            JS.put("data", data);
            JS.put("info", "焊材申领id查询派工单数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据焊材申领id查询派工单数据结束");
            return JS;
        });
    }

    @Override
    public JSONObject getCompDrawNoByPartDrawNo(String jobnumber, String partdrawno) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号查询零件图号数据开始");
            if (StringUtil.isEmpty(jobnumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtil.isEmpty(partdrawno))
                throw new RuntimeException("部件图号不能为空!");
            List<Map<String, Object>> data = JDBCUtils.queryForList(conn, MaterialManagementSql.getQueryCompDrawNoData(), jobnumber, partdrawno);
            JS.put("data", CollectionUtil.isEmpty(data)?new ArrayList<>():data);
            JS.put("info", "查询零件图号数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号查询零件图号数据结束");
            return JS;
        });
    }

    @Override
    public JSONObject getCurrentUserWarehouse() {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询当前登录人所属仓库数据开始");
            List<Map<String, Object>> data = JDBCUtils.queryForList(conn, MaterialManagementSql.queryCurrentUserWarehouseSql, UserData.getInstance().getUserIDData());
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "查询当前登录人所属仓库数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询当前登录人所属仓库数据结束");
            return JS;
        });
    }

    @Override
    public JSONObject queryWpsNumberBySsbjguidAndGxbm(MaterialQuery query) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据ssbjguid、gxbm查询wps号数据开始");
            if (ObjectUtil.isEmpty(query))
                throw new IllegalArgumentException("参数不能为空!");
            if (StringUtil.isEmpty(query.getSsbjguid()))
                throw new IllegalArgumentException("ssbjguid不能为空!");
            if (StringUtil.isEmpty(query.getGxbm()))
                throw new IllegalArgumentException("gxbm不能为空!");
            List<Map<String, Object>> data = JDBCUtils.queryForList(conn, MaterialManagementSql.queryWpsNumberSql, query.getSsbjguid(), query.getGxbm());
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "查询wps号数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据ssbjguid、gxbm查询wps号数据结束");
            return JS;
        });
    }
    @Override
    public JSONObject queryMaterialInfo(MaterialQuery query) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询焊材信息开始");
            if (ObjectUtil.isEmpty(query))
                throw new IllegalArgumentException("参数不能为空!");
            if (StringUtil.isEmpty(query.getWpsNumber()))
                throw new IllegalArgumentException("wps号不能为空!");
            if (StringUtil.isEmpty(query.getCompDrawNo()))
                throw new IllegalArgumentException("零件图号不能为空!");
            if (StringUtil.isEmpty(query.getGxbm()))
                throw new IllegalArgumentException("工序编码不能为空!");
            if (StringUtil.isEmpty(query.getSsbjguid()))
                throw new IllegalArgumentException("所属部件GUID不能为空!");
            if (StringUtil.isEmpty(query.getMomWarehouseId()))
                throw new IllegalArgumentException("所属仓库ID不能为空!");

            List<MaterialMessage> materialList;

            if (StringUtil.isNotEmpty(query.getMomDispatchOrderId())) {
                log.info(">>>>>>>>>>>>>>>>>>>>>>使用派工单ID查询组合焊材记录: {}", query.getMomDispatchOrderId());

                List<Map<String, Object>> combinedMaterialIdsList = JDBCUtils.queryForList(conn,
                        MaterialManagementSql.queryCombinedWeldingMaterialIdsSql,
                        query.getMomDispatchOrderId(), query.getWpsNumber());
                List<String> combinedMaterialIds = combinedMaterialIdsList.stream().map(map -> map.get("MOMMATERIALID").toString()).collect(Collectors.toList());
                if (combinedMaterialIds != null && !combinedMaterialIds.isEmpty()) {
                    log.info(">>>>>>>>>>>>>>>>>>>>>>从组合焊材记录表中找到{}条物料记录", combinedMaterialIds.size());
                    JS.put("status", "1");
                    Object[] params = new Object[combinedMaterialIds.size() + 1];
                    for (int i = 0; i < combinedMaterialIds.size(); i++) {
                        params[i] = combinedMaterialIds.get(i);
                    }
                    params[combinedMaterialIds.size()] = query.getMomWarehouseId();

                    materialList = JDBCUtils.getForList(conn, MaterialMessage.class,
                            MaterialManagementSql.queryMaterialInfoByMomDispatchOrderIdSql(combinedMaterialIds),
                            params);
                } else {
                    log.info(">>>>>>>>>>>>>>>>>>>>>>组合焊材记录表中未找到数据，使用原逻辑查询");
                    JS.put("status", "0");
                    materialList = JDBCUtils.getForList(conn, MaterialMessage.class,
                            MaterialManagementSql.queryMaterialInfo(query));
                }
            } else {
                log.info(">>>>>>>>>>>>>>>>>>>>>>未提供派工单ID，使用原逻辑查询");
                JS.put("status", "0");
                materialList = JDBCUtils.getForList(conn, MaterialMessage.class,
                        MaterialManagementSql.queryMaterialInfo(query));
            }

            if (materialList == null || materialList.size() == 0) {
                JS.put("data", new ArrayList<>());
                JS.put("info", "未查询到焊材信息!");
                return JS;
            }

            Map<String, MaterialMessage> map1 = new HashMap<>();
            for (MaterialMessage material : materialList) {

                    if (!map1.containsKey(material.getId())) {
                        map1.put(material.getId(), material);
                    } else {
                        if ("0".equals(map1.get(material.getId()).getMomisspecialuse())
                                && "1".equals(material.getMomisspecialuse())) {
                            map1.put(material.getMomisspecialuse(), material);
                        }
                    }

            }
            List<MaterialMessage> filteredList = new ArrayList<>(map1.values());

            for (int i = 0; i < filteredList.size(); i++) {
                MaterialMessage material = filteredList.get(i);

                BigDecimal subQty = JDBCUtils.getValue(conn,
                        MaterialManagementSql.queryOutQtySql,
                        material.getId(),
                        query.getMomWarehouseId(),
                        material.getMomisspecialuse());

                if (subQty != null) {
                    material.setMomavailablestock(material.getMomavailablestock().subtract(subQty));
                }

                List<Alternative> alternativeList = JDBCUtils.getForList(conn,
                        Alternative.class,
                        MaterialManagementSql.queryAlternativeMaterialSql,
                        query.getMomWarehouseId(),
                        material.getId(),
                        material.getId());

                List<Alternative> alternativeZD = new ArrayList<>();
                List<Alternative> alternativePT = new ArrayList<>();

                if (alternativeList != null && alternativeList.size() > 0) {
                    for (int j = 0; j < alternativeList.size(); j++) {
                        Alternative alt = alternativeList.get(j);
                        if (material.getMomisspecialuse().equals(alt.getMomisspecialuse())) {
                            BigDecimal subAltQty = JDBCUtils.getValue(conn,
                                    MaterialManagementSql.queryOutQtySql,
                                    alt.getId(),
                                    query.getMomWarehouseId(),
                                    alt.getMomisspecialuse());

                            if (subAltQty != null && subAltQty.compareTo(new BigDecimal("0")) == 1) {
                                alt.setMomavailablestock(alt.getMomavailablestock().subtract(subAltQty));
                            }

                            if ("0".equals(alt.getMomsubstitutetype())) {
                                alternativeZD.add(alt);
                            } else {
                                alternativePT.add(alt);
                            }
                        }
                    }
                }
                if("0".equals(material.getSubstituteStatus()))
                material.setAlternativeList(
                        (alternativeZD.size() == 0 ? alternativePT : alternativeZD).size() == 0
                                ? null
                                : (alternativeZD.size() == 0 ? alternativePT : alternativeZD)
                );
            }

            List<MaterialMessage> result = filteredList.stream()
                    .filter(t -> t.getMomavailablestock().compareTo(new BigDecimal("0")) == 1)
                    .sorted(Comparator.comparing(MaterialMessage::getMomweldingmaterialgrade, Comparator.nullsLast(Comparator.naturalOrder())))
                    .collect(Collectors.toList());

            JS.put("data", result);
            JS.put("info", "查询焊材信息成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询焊材信息结束，共查询到{}条记录", result.size());
            return JS;
        });
    }
    @Override
    public JSONObject queryCombinedData(MaterialQuery query) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询组合焊材信息开始");
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询组合焊材信息参数：{}", query);
            JSONObject JS = new JSONObject();
            if (ObjectUtil.isEmpty(query))
                throw new IllegalArgumentException("参数不能为空!");
            if (StringUtil.isEmpty(query.getMomWarehouseId()))
                throw new IllegalArgumentException("所属仓库ID不能为空!");
            List<MaterialMessage> data = JDBCUtils.getForList(conn, MaterialMessage.class,
                    MaterialManagementSql.queryCombinedDataSql, query.getMomWarehouseId());
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询组合焊材信息结束，共查询到{}条记录", data.size());
            return JS;
        });
    }

    @Override
    public JSONObject saveCombinedWeldingData(MaterialDataDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据至组合焊材记录表开始");
            if (ObjectUtil.isEmpty(dto))
                throw new IllegalArgumentException("参数不能为空!");
            if(StringUtil.isEmpty(dto.getMaterialIds()))
                throw new IllegalArgumentException("物料不能为空!");
            if(StringUtil.isEmpty(dto.getMomDispatchOrderId()))
                throw new IllegalArgumentException("派工单ID不能为空!");
            List<Map<String, Object>> combinedMaterialIdsList = JDBCUtils.queryForList(conn,
                    MaterialManagementSql.queryCombinedWeldingMaterialIdsSql,
                    dto.getMomDispatchOrderId(), dto.getMomWpsNumber());
            if(CollectionUtil.isNotEmpty(combinedMaterialIdsList)&&combinedMaterialIdsList.size()>0)
                throw new IllegalArgumentException("该工单已存在组合焊材数据!");

            Integer failCount = 0;
            Integer successCount = 0;
            Integer totalCount = dto.getMaterialIds().size();

            for (String momMaterialId : dto.getMaterialIds()) {
                try {
                    Integer res = JDBCUtils.update(conn, MaterialManagementSql.saveCombinedWeldingDataSql,
                            UUID.randomUUID().toString(),
                            UserData.getInstance().getUserData(),
                            UserData.getInstance().getUserIDData(),
                            new UserData().getNowTime(),
                            dto.getMomDispatchOrderId(),
                            momMaterialId,
                            dto.getMomWpsNumber(),
                            new UserData().getNowTime()
                    );
                    if (res > 0) {
                        successCount++;
                    } else {
                        failCount++;
                        log.warn(">>>>>>>>>>>>>>>>>>>>>>物料ID:{} 插入失败", momMaterialId);
                    }
                } catch (Exception e) {
                    failCount++;
                    log.error(">>>>>>>>>>>>>>>>>>>>>>物料ID:{} 插入异常:{}", momMaterialId, e.getMessage(), e);
                }
            }

            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据至组合焊材记录表结束，总数:{}, 成功:{}, 失败:{}",
                    totalCount, successCount, failCount);

            if (failCount > 0) {
                JS.put("code", 1);
                JS.put("info", String.format("保存完成! 成功%d条, 失败%d条", successCount, failCount));
            } else {
                JS.put("code", 0);
                JS.put("info", "保存数据成功!");
            }
            JS.put("successCount", successCount);
            JS.put("failCount", failCount);
            JS.put("totalCount", totalCount);

            return JS;
        });
    }

    private String processData(String message, User user) throws RuntimeException {
        if (user == null) {
            return "";
        }

        String userCode = user.getCode();
        String mobilePhone = user.getMobilePhone();
        String userData = UserData.getInstance().getUserData();

        if (userData == null || userCode == null) {
            return "";
        }

        try {
            String encodedMessageText = URLEncoder.encode("您有来自【" + userData + "】的焊材申请,请及时处理", "UTF-8");
            String encodedUrlText = URLEncoder.encode("", "UTF-8");
            String encodedUrl = URLEncoder.encode("", "UTF-8");

            StringBuilder res = new StringBuilder(message);
            res.append("?")
                    .append("messageText=").append(encodedMessageText)
                    .append("&usercode=").append(URLEncoder.encode(userCode, "UTF-8"));

            if (mobilePhone != null && !mobilePhone.isEmpty()) {
                res.append("&phoneString=").append(URLEncoder.encode(mobilePhone, "UTF-8"));
            }

            res.append("&urlText=").append(encodedUrlText)
                    .append("&url=").append(encodedUrl)
                    .append("&systemKey=guard_001");

            return res.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("URL编码失败", e);
        }
    }
    public static String getWorkShopIds(Connection conn,String fieldName) throws Exception {
        List<WorkShop> workShops = JDBCUtils.getForList(conn, WorkShop.class, LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId());
        if (workShops == null || workShops.size() == 0)
            throw new RuntimeException("该用户未找到车间信息");
        String returnStr = "  AND EXISTS (  " +
                "  SELECT  " +
                "    1   " +
                "  FROM  " +
                "    DGMOMPTGCJMSYMGCGL f   " +
                "  WHERE  " +
                "    f.ID IN ( "+StringUtils.conversionDataForIn(workShops.stream().map(WorkShop::getAodata).collect(Collectors.joining(",")))+" )   " +
                "  AND REGEXP_LIKE ( "+fieldName+", '(^|,)' || f.ID || '(,|$)' )   " +
                "  ) ";
        return returnStr;

    }

    //将clob转string
    public String ClobToString(Clob clob) throws SQLException, IOException {
        String reString = "";
        Reader is = clob.getCharacterStream();// 得到流
        BufferedReader br = new BufferedReader(is);
        String s = br.readLine();
        StringBuffer sb = new StringBuffer();
        while (s != null) {// 执行循环将字符串全部取出付值给StringBuffer由StringBuffer转成STRING
            sb.append(s);
            s = br.readLine();
        }
        reString = sb.toString();
        return reString;//返回转换完的字符串
    }

    public static final String selectDYDataSql="select MomPrinter,MomPrintTime from  DGMOMPTLJSLCRKMX where id=?";
    public static final String updateDYDataSql="update DGMOMPTLJSLCRKMX set MomPrinter=?,MomPrintTime=? where id=?";
    public static final String insertKCMXSql = "INSERT INTO DGMOMPTDGMOMGLLJJCKGLKCMX " +
            "(ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON,  " +
            "MOMDATASTATE, MOMLSABANDON, MOMPHYSICALLNVENTORY, VERSION,  " +
            "MOMMATERIALID, MOMRESERVOIRAREAID, MOMWAREHOUSEID," +
            " MOMGOODSALLOCATIONID,MOMINSPECTIONCODE, MOMPERIODVALIDITY,  " +
            "MOMBAKINGCOUNT,  MOMISGRANT, MOMISSPECIALUSE, MOMJOBNUMBER, MOMPARTNO) " +
            "VALUES (?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0','0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?)";
    public static final String selectWlmxDataSql = "SELECT " +
            " MOMMATERIALID ID, " +
            " MOMSKUDESCR MOMMATERIALNAME, " +
            " MomSku MOMMATERIALCODE, " +
            " momorderno , " +
            " MomSpecifications momspecifications, " +
            " MomMaterialQuality momweldingmaterialgrade, " +
            " MOMQCNO mominspectioncode, " +
            " momunit, " +
            " MomWeight momquantity, " +
            " to_char(MomWeldValidity，'yyyy-mm-dd') momperiodvalidity, " +
            " to_char(MomShipTime,'yyyy-mm-dd') MomShipTime," +
            " MomJobNumber," +
            " MomPartNo MomComponentDrawing," +
            " MomIsSpecialUse momisspecialuse " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJJCSJWLMX  " +
            "WHERE " +
            " MOMTYPE = '0' and" +
            " momweight >0 ";
//    public static final String deletedDataSql = "UPDATE DGMOMPTDGMOMGLLJJCKGLSLCRK  " +
//            "SET MOMDATASTATE = 1 , " +
//            "    MOMCREATEEDIT_CREATEDON = sysdate " +
//            "WHERE " +
//            "  MOMDOCUMENTTYPE = ?  " +
//            "  AND MOMDOCUMENTSTATUS = ?  " +
//            "  AND to_char(MomDocumentTime,'yyyy-mm-dd')<?" +
//            "  AND MOMDATASTATE = 0";
    public static final String deletedDataSql ="UPDATE DGMOMPTDGMOMGLLJJCKGLSLCRK \n" +
        "SET MOMDATASTATE = '1'\n" +
        "WHERE\n" +
        "    MOMDOCUMENTTYPE = ? \n" +
        "    AND MOMDOCUMENTSTATUS = ? \n" +
        "    AND MOMCREATEEDIT_CREATEDON < SYSDATE - INTERVAL '1' HOUR\n" +
        "    AND MOMDATASTATE = '0' AND (instr(MOMWAREHOUSENAME,'103')>0 or instr(MOMWAREHOUSENAME,'106')>0 ) ";
    public static final String deletedData104Sql ="UPDATE DGMOMPTDGMOMGLLJJCKGLSLCRK \n" +
            "SET MOMDATASTATE = '1'\n" +
            "WHERE\n" +
            "    MOMDOCUMENTTYPE = ? \n" +
            "    AND MOMDOCUMENTSTATUS = ? \n" +
            "    AND MOMCREATEEDIT_CREATEDON < SYSDATE - INTERVAL '6' HOUR\n" +
            "    AND MOMDATASTATE = '0' AND (instr(MOMWAREHOUSENAME,'104')>0)  ";
    public static final String deletedData102Sql = "UPDATE DGMOMPTDGMOMGLLJJCKGLSLCRK \n" +
            "SET MOMDATASTATE = '1'\n" +
            "WHERE\n" +
            "    MOMDOCUMENTTYPE = ? \n" +
            "    AND MOMDOCUMENTSTATUS = ? \n" +
            "    AND MOMCREATEEDIT_CREATEDON < SYSDATE - INTERVAL '1' DAY \n" +
            "    AND MOMDATASTATE = '0' AND ( instr(MOMWAREHOUSENAME,'102')>0 )  ";
    public static final String deletedData201Sql = "UPDATE DGMOMPTDGMOMGLLJJCKGLSLCRK \n" +
            "SET MOMDATASTATE = '1'\n" +
            "WHERE\n" +
            "    MOMDOCUMENTTYPE = ? \n" +
            "    AND MOMDOCUMENTSTATUS = ? \n" +
            "    AND MOMCREATEEDIT_CREATEDON < SYSDATE - INTERVAL '2' DAY \n" +
            "    AND MOMDATASTATE = '0' AND (instr(MOMWAREHOUSENAME,'201')>0 )  ";
    public static final String documentNoCountSql = "select id from DGMOMPTDGMOMGLLJJCKGLSLCRK where MOMNUMBER=? and momdatastate='0' for update";
    public static final String updateDetailSqlById = "update DGMOMPTLJSLCRKMX set momby10=nvl(momby10,0)+(?) where id=?";
    public static final String getGoodsAllocationSql = "select hw.id ,hw.MomGoodsAllocation name from DGMOMPTDGMOMGLLJJCKGLHWXX hw,DGMOMPTDGMOMGLLJJCKGLKQXX  kq where hw.MOMWAREHOUSENAME=? and hw.MOMDATASTATE='0' and kq.MOMDATASTATE='0' and hw.MOMRESERVOIRAREAMESSAGE=kq.id  ";//通过仓库id查询货位
    public static final String getReservoirAreaSql = "select kq.id ,kq.MomReservoirAreaName name  from DGMOMPTDGMOMGLLJJCKGLKQXX kq left join DGMOMPTDGMOMGLLJJCKGLHWXX hw on hw.MOMRESERVOIRAREAMESSAGE=kq.id and kq.MOMDATASTATE='0'  where hw.id=?  and hw.MOMDATASTATE='0'  ";//通过仓库id查询库区
    public static final String getWarehouseMessage = "SELECT DISTINCT " +
            " ck.id, " +
            " ck.momwarehousename  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJCKGLCKXX  ck  " +
            " LEFT JOIN DGMOMPTDGMOMGLLXRYFZXX xx on instr(xx.MOMWAREHOUSEID,ck.id)>0 " +
            "WHERE " +
            " ck.momdatastate = '0'  " +
            " AND ck.momwarehousename LIKE '%焊材%' " +
            " AND xx.MOMDATASTATE=0" +
            " AND xx.id=? ";//查询仓库
    //    public static final String getMaterialList = "select " +
//            "wh.id," +
//            "wh.mommaterialname," +
//            "wh.mommaterialcode," +
//            "wh.MomMark momweldingmaterialgrade," +
//            "wh.momspecifications," +
//            "wh.momunit," +
//            "to_char(wh.momperiodvalidity,'YYYY-MM-DD HH24:MI:SS.FF') momoverduetime," +
//            "wh.mominspectioncode," +
//            "wh.MomWeigth momquantity," +
//            "wh.momisspecialuse," +
//            "wh.momjobnumber" +
////            "wh.momweigth momavailablestock" +
//            " from DGMOMPTDGMOMGLLJJCKGLJCSJWH wh where wh.MomDataState='0' ";
    public static final String getMaterialList = "SELECT DISTINCT " +
            " wh.id, " +
            " wh.mommaterialname, " +
            " wh.mommaterialcode, " +
            " wh.MomMark momweldingmaterialgrade, " +
            " wh.momspecifications, " +
            " wh.momunit, " +
            " to_char( wh.momperiodvalidity, 'YYYY-MM-DD HH24:MI:SS.FF' ) momoverduetime, " +
            " wh.mominspectioncode, " +
            " wh.MomWeigth momquantity, " +
            " wh.momisspecialuse, " +
            " wh.momjobnumber, " +
            " hw.id momgoodsallocationid, " +
            " hw.MOMGOODSALLOCATION momgoodsallocation, " +
            " kq.id momreservoirareaid, " +
            " kq.MOMRESERVOIRAREANAME  momreservoirareaname " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJCKGLJCSJWH wh  " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWBD bd on bd.MOMMATERIALID=wh.id  " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw on bd.MOMGOODSALLOCATION=hw.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq on kq.id=bd.MOMRESERVOIRAREAMASSAGE  " +
            "WHERE " +
            " wh.MomDataState = '0' ";
    public static final String getInOrOutBoundSubListSqlById = "select " +
            "mx.id," +
            "mx.ParentID," +
            "mx.mommaterialid," +
            "dh.mommaterialname," +
            "dh.mommaterialcode," +
            "dh.MomMark momweldingmaterialgrade," +
            "dh.momspecifications," +
            "mx.mominspectioncode," +
            "dh.momunit," +
            "mx.momavailablestock," +
            "mx.momquantity," +
            "dh.momisspecialuse," +
            "mx.momgoodsallocation," +
            "mx.momreservoirarea," +
            "mx.momgoodsallocationname," +
            "mx.momreservoirareaname," +
            "to_char(mx.momperiodvalidity,'YYYY-MM-DD HH24:MI:SS.FF') momperiodvalidity," +
            "mx.MOMWORKORDERREMARKS momnotes," +
            "mx.momredrush," +
            "mx.momlendtime," +
            "to_number(nvl(mx.momby10,0)) momby10," +
            " xx.MOMGOODSALLOCATION momtranshipmenthwname, " +
            " kq.MOMRESERVOIRAREANAME momtranshipmentkqname, " +
            " xx.id momtranshipmenthw, " +
            " kq.id momtranshipmentkq," +
            " mx.mombakingcount " +
            " from DGMOMPTLJSLCRKMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX xx ON xx.id=mx.momtranshipmenthw " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq on kq.id= mx.momtranshipmentkq " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH dh on dh.id = mx.mommaterialid  " +
            " where mx.parentid= ? and mx.momredrush!=2 and dh.id=mx.mommaterialid ";//除开红冲状态
    public static final String getInOrOutBoundSubSqlById = "select " +
            "mx.id," +
            "mx.ParentID," +
            "mx.mommaterialid," +
            "dh.mommaterialname," +
            "dh.mommaterialcode," +
            "dh.MomMark momweldingmaterialgrade," +
            "dh.momspecifications," +
            "mx.mominspectioncode," +
            "dh.momunit," +
            "mx.momavailablestock momavailablestock," +
            "mx.momquantity," +
            "mx.momisspecialuse," +
            "mx.momgoodsallocationname," +
            "mx.momreservoirareaname," +
            "mx.momgoodsallocation," +
            "mx.momreservoirarea," +
            "mx.Momborrowedandreturned," +
            "mx.Momborrowedbutnotreturned," +
            "to_char(mx.momperiodvalidity,'YYYY-MM-DD HH24:MI:SS.FF') momperiodvalidity," +
            "mx.MOMWORKORDERREMARKS momnotes," +
            "mx.momredrush," +
            "mx.momlendtime," +
            "mx.MOMCREATEEDIT_CREATEDBY redrusher," +
            "mx.MomWorkOrderRemarks momnotes," +
            "to_char(mx.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') redrushtime," +
            "to_number(nvl(mx.momby10,0)) momby10," +
            " xx.MOMGOODSALLOCATION momtranshipmenthwname, " +
            " kq.MOMRESERVOIRAREANAME momtranshipmentkqname, " +
            " xx.id momtranshipmenthw, " +
            " kq.id momtranshipmentkq," +
            " mx.momjobnumber," +
            " mx.momcomponentdrawing," +
            " mx.mombakingcount," +
            " mx.momoutboundid ," +
            " mx.momcomponentdrawing," +
            " mx.momisspecialuse," +
            " mx.momPrinter," +
            " mx.momPrintTime " +
            " from DGMOMPTLJSLCRKMX mx " +
            "left join DGMOMPTDGMOMGLLJJCKGLJCSJWH dh on dh.id=mx.mommaterialid " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX xx ON xx.id=mx.momtranshipmenthw " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq on kq.id= mx.momtranshipmentkq " +
            "where mx.parentid= ?  ";
    public static final String getInOrOutBoundListSqlById = "select " +
            " sl.id," +
            " sl.momnumber," +
            " sl.momdocumenttype," +
            " sl.momdocumentstatus, " +
            " sl.momwarehouse," +
            " sl.momhandledby," +
            " sl.momassignmentgroup," +
            " sl.momhandledby, " +
            " sl.momapplicant," +
            " sl.momjobnumber, " +
            " sl.momprocessname, " +
            " sl.momcomponentdrawing," +
            " sl.momborrowandlendunits," +
            " ck.MOMWAREHOUSENAME momborrowandlendunitsname," +
            " sl.momwarehousename," +
            " to_char(sl.momdocumenttime,'YYYY-MM-DD HH24:MI:SS.FF') momdocumenttime," +
            " sl.MomReportLossesType," +
            " sl.momnotes," +
            " sl.momprocessnumber," +
            " sl.momcompdrawno," +
            " sl.momweldedparts," +
            " sl.momsteelsealnumber," +
            " sl.momapplicantid," +
            " sl.momreviewer " +
            " from DGMOMPTDGMOMGLLJJCKGLSLCRK sl " +
            " left join DGMOMPTDGMOMGLLJJCKGLCKXX ck on ck.id= sl.momborrowandlendunits" +
            " where sl.id= ? and sl.momdatastate='0'";
    public static final String getInOrOutBoundListSql = "SELECT DISTINCT " +
            " rk.id, " +
            " rk.momnumber, " +
            " rk.momdocumenttype, " +
            " rk.momborrowandlendunits, " +
            " rk.momborrowandlendunitsname, " +
            " dh.mommaterialname, " +
            " dh.mommaterialcode, " +
            " dh.MomMark momweldingmaterialgrade, " +
            " mx.mominspectioncode, " +
            " dh.MomSpecifications, " +
            " dh.MomUnit, " +
            " mx.MomQuantity, " +
            " mx.momperiodvalidity, " +
            " rk.momwarehousename, " +
            " mx.momreservoirarea, " +
            " t.MOMGOODSALLOCATION momgoodsallocationname, " +
            " mx.Momborrowedandreturned, " +
            " mx.Momborrowedbutnotreturned, " +
            " mx.MomInOrOutBoundTime, " +
            " rk.momhandledby, " +
            " rk.momapplicant, " +
            " rk.momissuedby, " +
            " rk.momassignmentgroup, " +
            " rk.momjobnumber, " +
            " rk.momprocessname, " +
            " rk.momcomponentdrawing, " +
            " rk.momdocumentstatus, " +
            " rk.momdocumenttime, " +
            " rk.momnotes, " +
            " mx.momlendtime, " +
            " xx.MOMGOODSALLOCATION momtranshipmenthwname, " +
            " kq.MOMRESERVOIRAREANAME momtranshipmentkqname, " +
            " xx.id momtranshipmenthw, " +
            " kq.id momtranshipmentkq," +
            " mx.MomQuantity-nvl(mx.momby10,0) canreturnstock " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJCKGLSLCRK rk " +
            " LEFT JOIN DGMOMPTLJSLCRKMX mx on rk.ID = mx.PARENTID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX xx ON xx.id=mx.momtranshipmenthw " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq on kq.id= mx.momtranshipmentkq " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH dh on dh.id = mx.mommaterialid  " +
            " LEFT JOIN (SELECT mx.id,xx.MOMGOODSALLOCATION FROM DGMOMPTDGMOMGLLJJCKGLHWXX xx LEFT JOIN DGMOMPTLJSLCRKMX mx ON mx.momgoodsallocation=xx.id WHERE xx.MOMDATASTATE='0') t on t.id=mx.id " +
            " LEFT JOIN DGMOMPTDGMOMGLLXRYFZXX fx on instr(fx.MOMWAREHOUSEID,rk.MOMWAREHOUSE)>0 and fx.momdatastate=0 " +
            "WHERE " +
            " rk.MOMDATASTATE = '0'  " +
            " AND mx.momredrush != '2'";

    public static final String insertInOrOutBoundMainSql = "insert into DGMOMPTDGMOMGLLJJCKGLSLCRK(" +
            "id," +
            "momnumber," +
            "momdocumenttype," +
            "momwarehouse," +
            "momwarehousename," +
            "momhandledby," +
            "momapplicant," +
            "momissuedby," +
            "momassignmentgroup," +
            "momjobnumber," +
            "momprocessname," +
            "momcomponentdrawing," +
            "momdocumentstatus," +
            "momdocumenttime," +
            "momborrowandlendunits," +
            "momborrowandlendunitsname," +
            "momdatastate," +
            "momnotes," +
            "momreportlossestype," +
            "momreviewer,momscrapno,momprocessnumber,MOMCompDrawNo,momweldedparts,momsteelsealnumber,momapplicantid," +
            "momby1,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MomClaimType,momWps,momProcessNo,momProcessContent,momWeldNumber,momTransferCardNumber,MomWelderId,MomWelderName" +
            ") values(?,?,?,?,?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?)";
    public static final String insertInOrOutBoundSubSql = "insert into DGMOMPTLJSLCRKMX(" +
            "id," +
            "ParentID," +
            "mommaterialid," +
            "momavailablestock," +
            "momquantity," +
            "momgoodsallocation," +
            "momreservoirarea," +
            "Momborrowedandreturned," +
            "Momborrowedbutnotreturned," +
            "momgoodsallocationname," +
            "momreservoirareaname," +
            "momInOrOutBoundTime," +
            "MomWorkOrderRemarks," +
            "momredrush" +
            ") values(?,?,?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
    public static final String getMaxCodeSql = "SELECT " +
            " max( dx.SB ) momnumber" +
            " FROM " +
            "( SELECT SUBSTR( xx.momnumber, ?, length( xx.momnumber ) - 2 ) sb FROM DGMOMPTDGMOMGLLJJCKGLSLCRK xx where xx.momdocumenttype=? and xx.momnumber like ? and xx.momdatastate='0') dx ";
    public static final String sql1 = "select dl.MOMTEAMNAME from DGMOMPTABOUTUSERS ds,DGMOMPTDGMOMGLHQYBZGL dl where ds.MOMEMPLOYEEID=? and ds.PARENTID=dl.id and ds.momdatastate=0";
    public static final String updateInOrOutBoundMainSql = "update  DGMOMPTDGMOMGLLJCKGLWLRK set " +
            " momdocumentstatus=?," +
            " momassignmentgroup=?," +
            " mombranch=?," +
            " momdocumenttype=?," +
            " momhandledby=?," +
            " momhandledbyid=?," +
            " momwarehousingwarehouse=?," +
            " Momworkorderremarks=?," +
            " Momnumber=?," +
            " Momwarehousingunit=?," +
            " Momdocumenttime=?," +
            "momwarehousingtime=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')," +
            " momtotallength=?," +
            " momtotalnumber=?" +
            " where id=?";

    public static final String getMomSteelSealNumberSql = "select momsteelsealnumber from DGMOMPTDGMOMGLLXHGZZ where MOMUSERID=? and MOMDATASTATE=0";
    public static final String queryWpsNumberSql="SELECT DISTINCT " +
            "  dhfmx.WPSNUMBER " +
            "FROM " +
            " DGMOMPTSYNCWELDING dhf " +
            " LEFT JOIN DGMOMPTSYNCWELDINGDETAIL dhfmx ON dhfmx.idoftheprimarytable = dhf.id  " +
            "WHERE  " +
            " dhf.SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTSYNCWELDING WHERE LJQDTH = ? ORDER BY SSBJBB DESC FETCH FIRST 1 ROW ONLY ) " +
            " and dhfmx.GXTYPE   in（'非标准焊接工序','标准焊接工序'） " +
            " and dhfmx.hflx=?";
    public static final String queryProducerSql="select DISTINCT BATCHNO batno,MANUFACTURER vendor,QCNO,SAPORDERNO,SUPPLIERNAME,WELDVALIDITY from  DGMOMPTDGMOMGLHQYSCZXCCGLMX where QCNO=?";

}
