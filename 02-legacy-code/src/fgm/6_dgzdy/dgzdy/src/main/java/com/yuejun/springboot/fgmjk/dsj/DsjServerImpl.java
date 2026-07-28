package com.yuejun.springboot.fgmjk.dsj;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import cn.hutool.http.HttpRequest;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.JSONUtils;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;

@Service
public class DsjServerImpl {


    JDBCUtils jdbcutils = new JDBCUtils();


    public static final String updateXbkRepairTimeSql = " update DGMOMPTDGMOMGLLJEJKGLXBK set MOMREPAIRFREQUENCY = ? where ID = ? ";
    public static final String insertRepairTaskDetailSql = "INSERT INTO DGMOMPTDGMOMGLLXFXRWMXB(ID,PARENTID,WELDDETAILID,WELDQCTASKID,WELDTYPENAME,WELDLOCATION,MATERIALGROUP,SPECIFICATIONGROUP,PHOTONUMBER,MOMLSREPAIR,MOMLSABANDON,MOMDATASTATE,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID,MOMBY1,MOMBY2,MOMBY3) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    public static final String updateXbkScadaSql = " update DGMOMPTDGMOMGLLJEJKGLXBK set MOMTOSCADAPARAM = ?,MOMTOSCADASTATUS = ?,QUALIFIED = ?,MomFilmReviewReturnMessage = ? where ID = ? ";
    public static final String insertDispatchOrderDetailSql = "INSERT INTO DGMOMPTDISPATCHORDERDETAIL(ID,DISPATCHDATE,DISPATCHNUMBER,DISPATCHORDERID,DISPATCHTYPE,HASDELETED,PLANDATE,PLANENDDATE,STARTSTATUS,VERSION,MOMCREATEEDIT_CREATEDON,MOMWORKSHOPLD,ZZPID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
    public static final String insertRepairTaskSql = "INSERT INTO DGMOMPTDGMOMGLLXFXRW(ID,MOMEXTENSIONPLANID,MOMBATCHCOMPONENTORDERID,MOMPARTORDERPLANID,MOMJOBNUMBER,MOMPROJECTNAME,MOMPARTDRAWINGNO,MOMPARTNAME,MOMCOMPONENTDRAWINGNO,MOMCOMPONENTNAME,MOMZZPID,MOMNONUMBER,MOMHEADERCODE,MOMTAILCODE,MOMDETECTIONTIME,MOMDETECTIONUSER,MOMREPAIRSTATUS,MOMLSABANDON,MOMDATASTATE,VERSION,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    public static final String insertQcDefectRecordSql = "INSERT INTO DGMOMPTQCDEFECTRECORD(ID,VERSION,DEFECTDESC,WELDQCTASKID,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,MOMWORKSHOPID,MOMBY1,MOMBY2,MOMBY3) VALUES (?,?,?,?,?,?,?,?,?,?)";

    public DsjServerImpl() {


    }

    public JSONObject queryWeldData(String headCode, String line) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        JDBCUtils var10000;
        try {
            var10000 = this.jdbcutils;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Date now = new Date();
            SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
            String day = sf.format(now);
            List<QcTaskPhoto> photoList = new ArrayList();
            List<Map> weldDataMapList = new ArrayList();
            Map gqMap = new HashMap();
            LineManagement lineManagement = this.getStreamCode(conn, line);
            String code = lineManagement.getSerialnumber();
            StringBuilder xbkSql = new StringBuilder(" SELECT xbk.MOMTUBECOILTAILCODE,xbk.MOMTUBECOILTOPCODE,xbk.MOMBY2,xbk.MOMBY11   FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk   WHERE xbk.MOMDATASTATE = '0' AND ( xbk.MOMTUBECOILTAILCODE = '" + headCode + "' OR xbk.MOMTUBECOILTOPCODE = '" + headCode + "' ) and xbk.MOMMATERIALSTATE = '0'  ");
            WeldData weldData111 = (WeldData) JDBCUtils.getInstance(conn, WeldData.class, xbkSql.toString(), new Object[0]);
            if (weldData111 == null) {
                throw new RuntimeException("头码或者尾码为" + headCode + "的数据不存在！");
            } else {
                String px = "asc";
                if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11()) && weldData111.getMOMBY2().contains("机焊") && weldData111.getMomtubecoiltopcode().contains(headCode) && weldData111.getMOMBY11().contains("0")) {
                    px = "asc";
                } else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11()) && weldData111.getMOMBY2().contains("机焊") && weldData111.getMomtubecoiltailcode().contains(headCode) && weldData111.getMOMBY11().contains("0")) {
                    px = "desc";
                } else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11()) && weldData111.getMOMBY2().contains("机焊") && weldData111.getMomtubecoiltailcode().contains(headCode) && weldData111.getMOMBY11().contains("1")) {
                    px = "asc";
                } else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11()) && weldData111.getMOMBY2().contains("机焊") && weldData111.getMomtubecoiltopcode().contains(headCode) && weldData111.getMOMBY11().contains("1")) {
                    px = "desc";
                } else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11()) && weldData111.getMOMBY2().contains("集控") && weldData111.getMOMBY11().contains("0")) {
                    px = "asc";
                } else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11()) && weldData111.getMOMBY2().contains("集控") && weldData111.getMOMBY11().contains("1")) {
                    px = "desc";
                }

                StringBuilder queryWeldSql = new StringBuilder("select pf.MOMNONUMBER,xb.MOMJOBNUMBER,xb.MOMTUBECOILTOPCODE,xb.MOMTUBECOILTAILCODE,xb.MOMPARTDRAWINGNUMBER as componentdrawingnumber,wt.ID as qctaskid,wt.QUALIFIED,wt.PARTDRAWINGNAME,wt.PARTDRAWINGNUMBER,wt.QCSTANDARDNAME,hf.MOMPARENTMATERIAL,hf.MOMPARENTWALLTHICKNESS,hf.MOMPARENTOUTSIDEDIAMETER,hf.MOMSUBMATERIAL,hf.MOMSUBOUTSIDEDIAMETER,hf.MOMSUBWALLTHICKNESS,hfm.MOMWELDCODE,hfm.ID,hf.MOMWELDINGMETHOD,xb.MOMCREATEID,xb.MOMMODIFYID,xb.MOMCUTTINGLENGTH,xb.MOMWELDERMARK,xb.MOMWORKCELL,gu.NAME_CHS CREATE_NAME,gu.NAME_CHS MODIFY_NAME,TO_CHAR(xb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') CREATE_DATE,TO_CHAR(xb.MOMCREATEEDIT_LASTCHANGEDON, 'YYYY-MM-DD HH24:MI:SS') MODIFY_DATE,COALESCE(xb.MOMREPAIRFREQUENCY,0) MOMREPAIRFREQUENCY,xb.id xbkid,hfm.HKWZXH,xb.MOMBY11,jcbjh.MOMSPELLINGID from DGMOMPTDGMOMGLLJEJKGLXBK xb ");
                queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jcbjh ON jcbjh.ID = xb.MOMBY1 ");
                queryWeldSql.append(" left join DGMOMPTWELDQCTASK  wt on xb.id = wt.ZZPID ");
                queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFMXB hfm on hfm.id = wt.WELDDETAILID ");
                queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFB hf on hf.id = hfm.PARENTID ");
                queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON jcbjh.MOMSPELLINGID = pf.id ");
                queryWeldSql.append(" LEFT JOIN GSPUSER gu on gu.id = xb.MOMCREATEID ");
                queryWeldSql.append(" LEFT JOIN GSPUSER gu2 on gu.id = xb.MOMMODIFYID ");
                queryWeldSql.append(" where (xb.MOMTUBECOILTAILCODE = '" + headCode + "' or xb.MOMTUBECOILTOPCODE = '" + headCode + "')" +
                        " AND xb.MOMDATASTATE = '0'");
                queryWeldSql.append(" and wt.FLAWNODE = '热处理前' and wt.FLAWTYPE = 'RT' order by to_number(hfm.HKWZXH,'999999') " + px + "   ");
                List<WeldData> weldDataList = JDBCUtils.getForList(conn, WeldData.class, queryWeldSql.toString());
                if (StringUtils.isNotEmpty(weldDataList) && weldDataList.size() > 0) {
                    WeldData weldData = (WeldData) weldDataList.get(0);
                    String hjfx = weldData.getMOMBY11();
                    String momspellingid = weldData.getMOMSPELLINGID();
                    StringBuilder sql_fgm = new StringBuilder(" select xb.MOMFILMREVIEWRETURNMESSAGE  from DGMOMPTDGMOMGLLJEJKGLXBK xb  where xb.id = '" + weldData.getXbkid() + "'  ");
                    WeldData instance_fgm = (WeldData) JDBCUtils.getInstanceClob(conn, WeldData.class, "MOMFILMREVIEWRETURNMESSAGE", sql_fgm.toString());
                    String specification;
                    if (instance_fgm != null && instance_fgm.getMomfilmreviewreturnmessage() != null) {
                        specification = instance_fgm.getMomfilmreviewreturnmessage();
                        if (!StringUtils.isNull(specification)) {
                            gqMap = JSONObject.parseObject(specification);
                        }
                    }

                    if (gqMap != null && ((Map) gqMap).size() > 0) {
                        System.out.println("存在平片数据,不在走封装数据逻辑");
                    } else {
                        ((Map) gqMap).put("JOB_NUMBER", weldData.getMomjobnumber());
                        ((Map) gqMap).put("PARTS_DRAWING_NAME", weldData.getPartdrawingname());
                        ((Map) gqMap).put("PARTS_DRAWING_NUMBER", weldData.getPartdrawingnumber());
                        ((Map) gqMap).put("COMPONENT_DRAWING_NUMBER", weldData.getComponentdrawingnumber());
                        ((Map) gqMap).put("CHECK_STANDARD_NAME", weldData.getQcstandardname());
                        ((Map) gqMap).put("SEGMENT_NUMBER", "");
                        ((Map) gqMap).put("HEAD_CODE", weldData.getMomtubecoiltopcode());
                        ((Map) gqMap).put("TAIL_CODE", weldData.getMomtubecoiltailcode());
                        ((Map) gqMap).put("ELEMENT_NUMBER", weldData.getMomNoNumber());
                        ((Map) gqMap).put("WELD_COUNT", weldDataList.size());
                        ((Map) gqMap).put("DETECTION_NUMBER", (Object) null);
                        if (hjfx != null && hjfx.equals("1")) {
                            ((Map) gqMap).put("MRL_RAW", weldData.getMomsubmaterial() + "," + weldData.getMomparentmaterial());
                            specification = "φ" + weldData.getMomsuboutsidediameter() + "×" + weldData.getMomsubwallthickness() + ",φ" + weldData.getMomparentoutsidediameter() + "×" + weldData.getMomparentwallthickness();
                            ((Map) gqMap).put("MRL_SPEC", specification);
                        } else {
                            ((Map) gqMap).put("MRL_RAW", weldData.getMomparentmaterial() + "," + weldData.getMomsubmaterial());
                            specification = "φ" + weldData.getMomparentoutsidediameter() + "×" + weldData.getMomparentwallthickness() + ",φ" + weldData.getMomsuboutsidediameter() + "×" + weldData.getMomsubwallthickness();
                            ((Map) gqMap).put("MRL_SPEC", specification);
                        }
                        StringBuilder findPfMxSql = new StringBuilder(" SELECT    pfmx.MOMMATERIAL,    pfmx.MOMSPECIFICATION,    pfmx.MOMSERIALNUMBER,    pfmx.MOMLENGTH   FROM    DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   WHERE    pfmx.PARENTID = '" + momspellingid + "'    AND pfmx.MOMDATASTATE = '0' ORDER BY TO_NUMBER(pfmx.MOMSERIALNUMBER, '9999') ");
                        List<WeldData> forList = JDBCUtils.getForList(conn, WeldData.class, findPfMxSql.toString(), new Object[0]);
                        Integer hkh = 0;
                        Iterator var26 = weldDataList.iterator();
                        while (var26.hasNext()) {
                            WeldData param = (WeldData) var26.next();
                            hkh = hkh + 1;
                            if (hkh < forList.size()) {
                                Map weldDataMap = new HashMap();
                                weldDataMap.put("ID", param.getQctaskid());
                                WeldData weldData1;
                                WeldData weldData2;
                                if (hjfx != null && hjfx.equals("1")) {
                                    weldData1 = (WeldData) forList.get(forList.size() - hkh);
                                    weldData2 = (WeldData) forList.get(forList.size() - hkh - 1);
                                    weldDataMap.put("MRL_RAW", weldData1.getMOMMATERIAL() + "," + weldData2.getMOMMATERIAL());
                                    weldDataMap.put("MRL_SPEC", weldData1.getMOMSPECIFICATION() + "," + weldData2.getMOMSPECIFICATION());
                                    weldDataMap.put("length", weldData1.getMOMLENGTH().intValue() + "," + weldData2.getMOMLENGTH().intValue());
                                } else {
                                    weldData1 = (WeldData) forList.get(hkh - 1);
                                    weldData2 = (WeldData) forList.get(hkh);
                                    weldDataMap.put("MRL_RAW", weldData1.getMOMMATERIAL() + "," + weldData2.getMOMMATERIAL());
                                    weldDataMap.put("MRL_SPEC", weldData1.getMOMSPECIFICATION() + "," + weldData2.getMOMSPECIFICATION());
                                    weldDataMap.put("length", weldData1.getMOMLENGTH().intValue() + "," + weldData2.getMOMLENGTH().intValue());
                                }

                                weldDataMap.put("WELDED_JUNCTION", hkh);
                                weldDataMap.put("WELD_JOINT_TYPE", param.getMomweldingmethod());



                                //对探伤任务记录图片编号数据
                                //查询是判断探伤任务QUALIFIED状态，不为不合格，已有图片编号取原来的值，没有则生成新的流水号新增
                                //探伤任务不合格，新生成图片编码
                                if (StringUtils.isNotEmpty(param.getQualified()) && "1".equals(param.getQualified())) {
                                    Integer streamCode = Integer.valueOf(code) + 1;
                                    code = streamCode.toString();
                                    while (code.length() <= 4) {
                                        code = "0" + code;
                                    }
                                    weldDataMap.put("PHOTO_NUMBER", lineManagement.getMomlinecode() + "-" + day + "-" + code);
                                    QcTaskPhoto photo = getQcTaskPhoto(param.getQctaskid(), lineManagement.getMomlinecode() + "-" + day + "-" + code);
                                    photoList.add(photo);
                                } else {
                                    //查询是否已有照片编码，没有则新增
                                    StringBuilder sql = new StringBuilder(" SELECT * FROM (select WELDQCTASKID,PHOTONUMBER from DGMOMPTDGMOMGLQCTASKPHOTO where WELDQCTASKID = '" + param.getQctaskid() + "'");
                                    sql.append(" and MOMDATASTATE = '0' order by MOMCREATEEDIT_CREATEDON desc ) where ROWNUM= 1");
                                    QcTaskPhoto qcTaskPhoto = JDBCUtils.getInstance(conn, QcTaskPhoto.class, sql.toString());
                                    if (qcTaskPhoto != null) {
                                        weldDataMap.put("PHOTO_NUMBER", qcTaskPhoto.getPhotonumber());
                                    } else {
                                        Integer streamCode = Integer.valueOf(code) + 1;
                                        code = streamCode.toString();
                                        while (code.length() <= 4) {
                                            code = "0" + code;
                                        }
                                        weldDataMap.put("PHOTO_NUMBER", lineManagement.getMomlinecode() + "-" + day + "-" + code);
                                        QcTaskPhoto photo = getQcTaskPhoto(param.getQctaskid(), lineManagement.getMomlinecode() + "-" + day + "-" + code);
                                        photoList.add(photo);
                                    }
                                }


                                if (StringUtils.isEmpty(param.getMommodifyid())) {
                                    weldDataMap.put("MODIFY_ID", param.getMomcreateid());
                                    weldDataMap.put("MODIFY_NAME", param.getCreate_name());
                                } else {
                                    weldDataMap.put("MODIFY_ID", param.getMommodifyid());
                                    weldDataMap.put("MODIFY_NAME", param.getModify_name());
                                }

                                if (StringUtils.isEmpty(param.getModify_date())) {
                                    weldDataMap.put("MODIFY_DATE", param.getCreate_date());
                                } else {
                                    weldDataMap.put("MODIFY_DATE", param.getModify_date());
                                }

                                weldDataMap.put("CREATE_ID", param.getMomcreateid());
                                weldDataMap.put("CREATE_NAME", param.getCreate_name());
                                weldDataMap.put("CREATE_DATE", param.getCreate_date());
                                weldDataMap.put("WELDER_MARK", param.getMomweldermark());
                                weldDataMap.put("CUTTING_LENGTH", param.getMomcuttinglength());
                                weldDataMap.put("WORK_CELL", param.getMomworkcell());
                                weldDataMap.put("WELDE_JOINT_WALL_THICKNESS", param.getMomparentwallthickness() + "," + param.getMomsubwallthickness());
                                weldDataMap.put("QUALIFIED", "");
                                weldDataMap.put("REPAIR_NUMBER", param.getMomrepairfrequency());
                                weldDataMap.put("DEFECT_LENGTH", "0.00");
                                weldDataMapList.add(weldDataMap);
                            }

                        }
                        ((Map) gqMap).put("WELD_DATA", weldDataMapList);
                    }

                    System.out.println(JSONUtils.map2Json((Map)gqMap));
                    lineManagement.setSerialnumber(code);
                    StringBuilder updateLmSql = new StringBuilder(" update DGMOMPTDGYJYLINEMANAGEMENT set currentDate= ?,serialNumber=? where ID=?");
                    JDBCUtils.update(conn, updateLmSql.toString(), new Object[]{lineManagement.getCurrentdate(), lineManagement.getSerialnumber(), lineManagement.getId()});
                    if (StringUtils.isNotEmpty(photoList) && photoList.size() > 0) {
                        hjfx = null;
                        StringBuilder insertPhotoSql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLQCTASKPHOTO(ID,VERSION,WELDQCTASKID,PHOTONUMBER,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID)  VALUES (?,?,?,?,?,?,?,?,?)");
                        PreparedStatement ps = conn.prepareStatement(insertPhotoSql.toString());
                        Iterator var41 = photoList.iterator();

                        while(var41.hasNext()) {
                            QcTaskPhoto insert = (QcTaskPhoto)var41.next();
                            ps.setObject(1, insert.getId());
                            ps.setObject(2, insert.getVersion());
                            ps.setObject(3, insert.getWeldqctaskid());
                            ps.setObject(4, insert.getPhotonumber());
                            ps.setObject(5, insert.getMomdatastate());
                            ps.setObject(6, insert.getMomlsabandon());
                            ps.setObject(7, insert.getMomcreateedit_createdon());
                            ps.setObject(8, insert.getMomcreateedit_createdby());
                            ps.setObject(9, insert.getWorkshopid());
                            ps.addBatch();
                        }

                        ps.executeBatch();
                    }

                    conn.commit();
                    JS.put("data", gqMap);
                } else {
                    throw new RuntimeException("头码或者尾码为" + headCode + "的数据不存在！");
                }
            }
        } catch (Exception var36) {
            var10000 = this.jdbcutils;
            JDBCUtils.dataRollback(conn);
            var36.printStackTrace();
            JS.put("info", var36.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            var10000 = this.jdbcutils;
            JDBCUtils.closeResource(conn, (Statement) null, (ResultSet) null);
            return JS;
        }
    }

    public JSONObject updateWeldPpResult(Map weldResult) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        System.out.println(JSONUtils.map2Json(weldResult));
        Connection conn = null;

        JDBCUtils var10000;
        try {
            var10000 = this.jdbcutils;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            PreparedStatement ps = null;
            RepairTask repairTask = new RepairTask();
            List<RepairTaskDetail> detailList = new ArrayList();
            boolean flag = false;
            int count = 0;
            WeldData result = null;
            String pid = UUID.randomUUID().toString();
            List<WeldQcTask> taskList = new ArrayList();
            List<QcDefectRecord> qcDefectRecordList = new ArrayList();
            List<Map<String, Object>> weldDataList = (List) weldResult.get("WELD_DATA");
            Iterator var14 = weldDataList.iterator();

            String message;
            String defect_length;
            QcDefectRecord insert;
            while (var14.hasNext()) {
                Map<String, Object> weldData = (Map) var14.next();
                String id = (String) weldData.get("ID");
                message = (String) weldData.get("QUALIFIED");
                defect_length = null;
                if (weldData.get("DEFECT_LENGTH") == null) {
                    defect_length = "0";
                } else {
                    defect_length = weldData.get("DEFECT_LENGTH").toString();
                }

                WeldQcTask task = new WeldQcTask();
                task.setId(id);
                task.setQualified(message);
                if ("0".equals(message)) {
                    task.setRepairStatus("0");
                }

                taskList.add(task);
                insert = new QcDefectRecord();
                insert.setId(UUID.randomUUID().toString());
                insert.setVersion(new Timestamp((new Date()).getTime()));
                insert.setMomcreateedit_createdon(new Timestamp((new Date()).getTime()));
                insert.setDefectDesc((String) weldData.get("DEFECT"));
                insert.setWeldQcTaskId(id);
                insert.setMomby1(defect_length);
                insert.setMomby2((String) weldData.get("QUALIFIED"));
                if (weldData.containsKey("REPAIR_METHOD")) {
                    insert.setMomby3((String) weldData.get("REPAIR_METHOD"));
                } else {
                    insert.setMomby3("无");
                }

                qcDefectRecordList.add(insert);
                //if (StringUtils.isEmpty(result)) {
                if (result == null) {
                    StringBuilder queryWeldSql = new StringBuilder("select xb.MOMPARTDRAWINGNUMBER AS componentdrawingnumber,xb.MOMPARTNAME as componentdrawingname,xb.MOMBY1,xb.MOMTUBECOILTAILCODE ,xb.MOMTUBECOILTOPCODE,wt.ID as qctaskid,wt.QUALIFIED,wt.JOBNUMBER as momjobnumber,wt.PROJECTNAME,wt.PARTDRAWINGNAME,wt.PARTDRAWINGNUMBER,wt.QCSTANDARDNAME,hfm.MOMWELDCODE,hfm.ID,hf.MOMWELDINGMETHOD,hf.MOMWELDTYPEID,wt.PARTORDERID as partplanid,jc.MOMBATCHPRODUCTIONORDERID as mombatchcomponentorderid,wt.ZZPID,jc.MOMBATCHPRODUCTIONORDERID,jc.MOMSPELLINGID,pf.MOMNONUMBER,sc.MOMWORKSHOPLD,pf.MOMBLANKINGLENGTH,xb.id as zzpid,COALESCE(xb.MOMREPAIRFREQUENCY,0) MOMREPAIRFREQUENCY from DGMOMPTDGMOMGLLJEJKGLXBK xb ");
                    queryWeldSql.append(" left join DGMOMPTWELDQCTASK  wt on xb.id = wt.ZZPID ");
                    queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFMXB hfm on hfm.id = wt.WELDDETAILID ");
                    queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFB hf on hf.id = hfm.PARENTID ");
                    queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jc on jc.id = xb.MOMBY1 ");
                    queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id = jc.MOMSPELLINGID ");
                    queryWeldSql.append("   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc on sc.id = wt.PARTORDERID ");
                    queryWeldSql.append(" where wt.id = '" + id + "' ");
                    result = (WeldData) JDBCUtils.getInstance(conn, WeldData.class, queryWeldSql.toString(), new Object[0]);
                }

                if ("0".equals(message)) {
                    if (count == 0) {
                        repairTask.setId(pid);
                        repairTask.setMomPartOrderPlanId(result.getPartplanid());
                        repairTask.setMomBatchComponentOrderId(result.getMombatchcomponentorderid());
                        repairTask.setMomExtensionPlanId(result.getMomby1());
                        repairTask.setMomZzpId(result.getZzpid());
                        repairTask.setMomJobNumber(result.getMomjobnumber());
                        repairTask.setMomPartDrawingNo(result.getPartdrawingnumber());
                        repairTask.setMomPartName(result.getPartdrawingname());
                        repairTask.setMomComponentDrawingNo(result.getComponentdrawingnumber());
                        repairTask.setMomComponentName(result.getComponentdrawingname());
                        repairTask.setMomProjectName(result.getProjectname());
                        repairTask.setMomSpellingId(result.getMomSpellingId());
                        repairTask.setMomNoNumber(result.getMomNoNumber());
                        repairTask.setMomHeaderCode(result.getMomtubecoiltopcode());
                        repairTask.setMomTailCode(result.getMomtubecoiltailcode());
                        repairTask.setMomDetectionTime(new Timestamp((new Date()).getTime()));
                        repairTask.setMomRepairStatus("0");
                        repairTask.setMomlsabandon("0");
                        repairTask.setMomdatastate("0");
                        repairTask.setMomcreateedit_createdby("吕霞");
                        repairTask.setMomcreateedit_createdon(new Timestamp((new Date()).getTime()));
                        repairTask.setWorkshopid(result.getMomWorkShopLd());
                    }

                    RepairTaskDetail detail = new RepairTaskDetail();
                    detail.setId(UUID.randomUUID().toString());
                    detail.setParentid(pid);
                    detail.setWeldQcTaskId(id);
                    detail.setWeldDetailId(result.getId());
                    detail.setWeldTypeName("管子对接焊缝");
                    detail.setMaterialGroup((String) weldData.get("MRL_RAW"));
                    detail.setSpecificationGroup((String) weldData.get("MRL_SPEC"));
                    detail.setPhotoNumber((String) weldData.get("PHOTO_NUMBER"));
                    detail.setMomLsRepair("1");
                    detail.setMomlsabandon("0");
                    detail.setMomdatastate("0");
                    detail.setMomcreateedit_createdby("吕霞");
                    detail.setMomcreateedit_createdon(new Timestamp((new Date()).getTime()));
                    detail.setWorkshopid(result.getMomWorkShopLd());
                    detail.setWeldLocation(weldData.get("WELDED_JUNCTION").toString());
                    detail.setMomby2(weldData.get("DEFECT").toString());
                    detail.setMomby1(defect_length);
                    if (weldData.containsKey("REPAIR_METHOD")) {
                        detail.setMomby3((String) weldData.get("REPAIR_METHOD"));
                    } else {
                        detail.setMomby3("无");
                    }

                    detailList.add(detail);
                    flag = true;
                    ++count;
                }
            }

            Map<String, Object> postMap = new HashMap();
            StringBuilder findXBK = new StringBuilder(" SELECT    xbk.MOMLINEID,to_char( xbk.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd HH24:MI' ) WELDTIME    FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk    WHERE xbk.MOMMATERIALFORM = '0'  AND ( xbk.MOMTUBECOILTAILCODE = '" + weldResult.get("HEAD_CODE") + "' OR MOMTUBECOILTOPCODE = '" + weldResult.get("HEAD_CODE") + "' )  AND ROWNUM = 1 ");
            WeldData instance1 = (WeldData) JDBCUtils.getInstance(conn, WeldData.class, findXBK.toString(), new Object[0]);
            if (instance1 != null) {
                postMap.put("line_id", instance1.getMOMLINEID());
                postMap.put("weld_time", instance1.getWELDTIME());
            }

            postMap.put("WELD_DATA", weldDataList);
            postMap.put("BARCODE", (String) weldResult.get("HEAD_CODE"));
            postMap.put("task_id", result.getMombatchcomponentorderid());
            postMap.put("Part_no", (String) weldResult.get("JOB_NUMBER"));
            postMap.put("Part_drawing_no", (String) weldResult.get("PARTS_DRAWING_NUMBER"));
            postMap.put("DrawingNum", (String) weldResult.get("COMPONENT_DRAWING_NUMBER"));
            postMap.put("Length", result.getMomblankinglength());
            postMap.put("through_result", 1);
            message = "";
            defect_length = "";
            if (!flag) {
                message = this.addDispatchOrderDetail(conn, result);
                postMap.put("detection_results", 0);
                defect_length = "1";
            } else {
                message = this.addRepairTask(conn, ps, repairTask, detailList, result);
                postMap.put("detection_results", 1);
                defect_length = "0";
            }

            if (StringUtils.isNotEmpty(message)) {
                JS.put("info", message);
            }

            if (StringUtils.isNotEmpty(taskList) && taskList.size() > 0) {
                StringBuilder updateTaskSql = new StringBuilder(" update DGMOMPTWELDQCTASK set QUALIFIED=?,REPAIRSTATUS=?,MOMCREATEEDIT_LASTCHANGEDON=? where ID =? ");
                updateTaskSql.append(" and FLAWNODE = '热处理前' and FLAWTYPE = 'RT' ");
                ps = conn.prepareStatement(updateTaskSql.toString());
                Iterator var39 = taskList.iterator();

                while (var39.hasNext()) {
                    WeldQcTask update = (WeldQcTask) var39.next();
                    if (Integer.parseInt(update.getQualified()) == 0) {
                        ps.setObject(1, "1");
                    } else if (Integer.parseInt(update.getQualified()) == 1) {
                        ps.setObject(1, "0");
                    }

                    ps.setObject(2, update.getRepairStatus());
                    ps.setObject(3, new java.sql.Date((new Date()).getTime()));
                    ps.setObject(4, update.getId());
                    ps.addBatch();
                }

                ps.executeBatch();
            }

            if (StringUtils.isNotEmpty(qcDefectRecordList) && qcDefectRecordList.size() > 0) {
                ps = conn.prepareStatement("INSERT INTO DGMOMPTQCDEFECTRECORD(ID,VERSION,DEFECTDESC,WELDQCTASKID,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,MOMWORKSHOPID,MOMBY1,MOMBY2,MOMBY3) VALUES (?,?,?,?,?,?,?,?,?,?)");
                Iterator var37 = qcDefectRecordList.iterator();

                while (var37.hasNext()) {
                    insert = (QcDefectRecord) var37.next();
                    ps.setObject(1, insert.getId());
                    ps.setObject(2, insert.getVersion());
                    ps.setObject(3, insert.getDefectDesc());
                    ps.setObject(4, insert.getWeldQcTaskId());
                    ps.setObject(5, insert.getMomcreateedit_createdon());
                    ps.setObject(6, insert.getMomcreateedit_createdby());
                    ps.setObject(7, insert.getMomWorkshopId());
                    ps.setObject(8, insert.getMomby1());
                    ps.setObject(9, insert.getMomby2());
                    ps.setObject(10, insert.getMomby3());
                    ps.addBatch();
                }

                ps.executeBatch();
            }

            String head_code = (String) weldResult.get("HEAD_CODE");
            StringBuilder gzzx = new StringBuilder(" SELECT       gzzz.MOMWORKCENTERNAME     FROM       DGMOMPTDGYJYLINEMANAGEMENT line       LEFT JOIN DGMOMPTGCJMHQYGZZXGL gzzz ON line.MOMWORKCENTERNAME = gzzz.ID     WHERE     line.MOMDATASTATE = 0       and gzzz.MOMDATASTATE = 0       and line.ID = ( SELECT MOMLINEID FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk  WHERE xbk.MOMTUBECOILTOPCODE = '" + head_code + "' AND xbk.MOMDATASTATE = 0 ) ");
            QcDefectRecord instance = (QcDefectRecord) JDBCUtils.getInstance(conn, QcDefectRecord.class, gzzx.toString(), new Object[0]);
            if (instance != null && instance.getMomworkcentername() != null && instance.getMomworkcentername().contains("自动组焊线")) {
                System.out.println("=================走接口==============");
                //走接口
                //自动组焊线
                try {
                    String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.102.PostBendTask";
                    String str = HttpRequest
                            .post(url)
                            .header("Content-Type", "application/json")
                            .header("Accept-Language", "zh-CHS")
                            .header("Connection", "keep-alive")
                            .header("Accept-Encoding", "gzip,deflate,br")
                            .header("Accept", "*/*")
                            .header("ClientId", "com.dec.mfg.scada")
                            .header("OperationCode", "com.dec.mfg.mdc.102.PostBendTask")
                            .body(JSONObject.toJSONString(postMap))
                            .execute()
                            .body();
                    JSONObject data = JSON.parseObject(str);
                    Integer code = (Integer) data.get("code");
                    if (100 != code) {
                        JS.put("info", (String) data.get("mesg"));
                        result.setMomtoscadastatus("1");
                    } else {
                        result.setMomtoscadastatus("0");
                    }
                } catch (Exception e) {
                    result.setMomtoscadastatus("1");
                    e.printStackTrace();
                }

            }

            result.setMomtoscadaparam(JSONObject.toJSONString(postMap));

            int updateCount = JDBCUtils.update(conn, " update DGMOMPTDGMOMGLLJEJKGLXBK set MOMTOSCADAPARAM = ?,MOMTOSCADASTATUS = ?,QUALIFIED = ?,MomFilmReviewReturnMessage = ? where ID = ? ", new Object[]{result.getMomtoscadaparam(), result.getMomtoscadastatus(), defect_length, JSONUtils.map2Json(weldResult), result.getZzpid()});
            if (updateCount == 0) {
                message = "记录scada参数sql失败！！";
            }

            conn.commit();
        } catch (Exception var31) {
            var10000 = this.jdbcutils;
            JDBCUtils.dataRollback(conn);
            var31.printStackTrace();
            JS.put("info", var31.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            var10000 = this.jdbcutils;
            JDBCUtils.closeResource(conn, (Statement) null, (ResultSet) null);
            return JS;
        }
    }

    private LineManagement getStreamCode(Connection conn, String line) throws Exception {
        Date now = new Date();
        SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
        String day = sf.format(now);
        StringBuilder sql = new StringBuilder(" select ID,MOMLINECODE,currentDate,serialNumber from DGMOMPTDGYJYLINEMANAGEMENT where ID = '" + line + "'");
        LineManagement lineManagement = (LineManagement) JDBCUtils.getInstance(conn, LineManagement.class, sql.toString());
        //if (StringUtil.isEmpty(lineManagement)) {
        if (lineManagement == null) {
            throw new RuntimeException("当前产线不存在！");
        } else {
            String streamCode = "";
            if (day.equals(lineManagement.getCurrentdate())) {
                streamCode = lineManagement.getSerialnumber();
            } else {
                for (streamCode = "0"; streamCode.length() <= 4; streamCode = "0" + streamCode) {
                }
            }

            lineManagement.setCurrentdate(day);
            lineManagement.setSerialnumber(streamCode);
            return lineManagement;
        }
    }

    private String addDispatchOrderDetail(Connection conn, WeldData result) {
        String message = "";
        String queryDispatchOrder = "select id from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = '" + result.getMombatchcomponentorderid() + "' and PROCESSNAME = '探伤后通球' ";
        String dispatchOrderId = (String) JDBCUtils.getValue(conn, queryDispatchOrder, new Object[0]);
        if (StringUtils.isEmpty(dispatchOrderId)) {
            message = "没有找到工序名称为 探伤后通球 的派工单！";
            return message;
        } else {
            DispatchOrderDetail dispatchOrderDetail = new DispatchOrderDetail();
            dispatchOrderDetail.setId(UUID.randomUUID().toString());
            dispatchOrderDetail.setDispatchDate(new Timestamp((new Date()).getTime()));
            dispatchOrderDetail.setDispatchNumber(1);
            dispatchOrderDetail.setDispatchOrderId(dispatchOrderId);
            dispatchOrderDetail.setZzpid(result.getZzpid());
            dispatchOrderDetail.setDispatchType("1");
            dispatchOrderDetail.setHasDeleted("0");
            dispatchOrderDetail.setMomWorkShopLd(result.getMomWorkShopLd());
            dispatchOrderDetail.setPlanDate(new Timestamp((new Date()).getTime()));
            dispatchOrderDetail.setPlanEndDate(new Timestamp((new Date()).getTime()));
            dispatchOrderDetail.setStartStatus("0");
            dispatchOrderDetail.setVersion(new Timestamp((new Date()).getTime()));
            dispatchOrderDetail.setMomcreateedit_createdon(new Timestamp((new Date()).getTime()));
            dispatchOrderDetail.setMomcreateedit_createdby("吕霞");
            JDBCUtils var10000 = this.jdbcutils;
            int count1 = JDBCUtils.update(conn, "INSERT INTO DGMOMPTDISPATCHORDERDETAIL(ID,DISPATCHDATE,DISPATCHNUMBER,DISPATCHORDERID,DISPATCHTYPE,HASDELETED,PLANDATE,PLANENDDATE,STARTSTATUS,VERSION,MOMCREATEEDIT_CREATEDON,MOMWORKSHOPLD,ZZPID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)", new Object[]{dispatchOrderDetail.getId(), dispatchOrderDetail.getDispatchDate(), dispatchOrderDetail.getDispatchNumber(), dispatchOrderDetail.getDispatchOrderId(), dispatchOrderDetail.getDispatchType(), dispatchOrderDetail.getHasDeleted(), dispatchOrderDetail.getPlanDate(), dispatchOrderDetail.getPlanEndDate(), dispatchOrderDetail.getStartStatus(), dispatchOrderDetail.getVersion(), dispatchOrderDetail.getMomcreateedit_createdon(), dispatchOrderDetail.getMomWorkShopLd(), dispatchOrderDetail.getZzpid()});
            if (count1 == 0) {
                message = "生成派工单明细Sql异常！";
                return message;
            } else {
                return message;
            }
        }
    }

    private QcTaskPhoto getQcTaskPhoto(String qctaskid, String photoNumber) {
        QcTaskPhoto photo = new QcTaskPhoto();
        photo.setId(UUID.randomUUID().toString());
        photo.setMomlsabandon("0");
        photo.setMomdatastate("0");
        photo.setMomcreateedit_createdon(new Timestamp((new Date()).getTime()));
        photo.setVersion(new Timestamp((new Date()).getTime()));
        photo.setWeldqctaskid(qctaskid);
        photo.setPhotonumber(photoNumber);
        return photo;
    }

    private String addRepairTask(Connection conn, PreparedStatement ps, RepairTask repairTask, List<RepairTaskDetail> detailList, WeldData result) throws SQLException {
        String message = "";
        if (StringUtils.isNotEmpty(detailList) && detailList.size() > 0) {
            JDBCUtils var10000 = this.jdbcutils;
            JDBCUtils.update(conn, "INSERT INTO DGMOMPTDGMOMGLLXFXRW(ID,MOMEXTENSIONPLANID,MOMBATCHCOMPONENTORDERID,MOMPARTORDERPLANID,MOMJOBNUMBER,MOMPROJECTNAME,MOMPARTDRAWINGNO,MOMPARTNAME,MOMCOMPONENTDRAWINGNO,MOMCOMPONENTNAME,MOMZZPID,MOMNONUMBER,MOMHEADERCODE,MOMTAILCODE,MOMDETECTIONTIME,MOMDETECTIONUSER,MOMREPAIRSTATUS,MOMLSABANDON,MOMDATASTATE,VERSION,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)", new Object[]{repairTask.getId(), repairTask.getMomExtensionPlanId(), repairTask.getMomBatchComponentOrderId(), repairTask.getMomPartOrderPlanId(), repairTask.getMomJobNumber(), repairTask.getMomProjectName(), repairTask.getMomPartDrawingNo(), repairTask.getMomPartName(), repairTask.getMomComponentDrawingNo(), repairTask.getMomComponentName(), repairTask.getMomZzpId(), repairTask.getMomNoNumber(), repairTask.getMomHeaderCode(), repairTask.getMomTailCode(), repairTask.getMomDetectionTime(), repairTask.getMomDetectionUser(), repairTask.getMomRepairStatus(), repairTask.getMomlsabandon(), repairTask.getMomdatastate(), repairTask.getVersion(), repairTask.getMomcreateedit_createdon(), repairTask.getMomcreateedit_createdby(), repairTask.getWorkshopid()});
            ps = conn.prepareStatement("INSERT INTO DGMOMPTDGMOMGLLXFXRWMXB(ID,PARENTID,WELDDETAILID,WELDQCTASKID,WELDTYPENAME,WELDLOCATION,MATERIALGROUP,SPECIFICATIONGROUP,PHOTONUMBER,MOMLSREPAIR,MOMLSABANDON,MOMDATASTATE,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID,MOMBY1,MOMBY2,MOMBY3) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            Iterator var7 = detailList.iterator();

            while (var7.hasNext()) {
                RepairTaskDetail insert = (RepairTaskDetail) var7.next();
                ps.setObject(1, insert.getId());
                ps.setObject(2, insert.getParentid());
                ps.setObject(3, insert.getWeldDetailId());
                ps.setObject(4, insert.getWeldQcTaskId());
                ps.setObject(5, insert.getWeldTypeName());
                ps.setObject(6, insert.getWeldLocation());
                ps.setObject(7, insert.getMaterialGroup());
                ps.setObject(8, insert.getSpecificationGroup());
                ps.setObject(9, insert.getPhotoNumber());
                ps.setObject(10, insert.getMomLsRepair());
                ps.setObject(11, insert.getMomlsabandon());
                ps.setObject(12, insert.getMomdatastate());
                ps.setObject(13, insert.getMomcreateedit_createdon());
                ps.setObject(14, insert.getMomcreateedit_createdby());
                ps.setObject(15, insert.getWorkshopid());
                ps.setObject(16, insert.getMomby1());
                ps.setObject(17, insert.getMomby2());
                ps.setObject(18, insert.getMomby3());
                ps.addBatch();
            }

            ps.executeBatch();
        }

        result.setMomrepairfrequency(result.getMomrepairfrequency().add(new BigDecimal(1)));
        int updateCount = JDBCUtils.update(conn, " update DGMOMPTDGMOMGLLJEJKGLXBK set MOMREPAIRFREQUENCY = ? where ID = ? ", new Object[]{result.getMomrepairfrequency(), result.getZzpid()});
        if (updateCount == 0) {
            message = "更新问题排料状态失败！";
        }

        return message;
    }
}


//
//    JDBCUtils jdbcutils = new JDBCUtils();
//
//    //更新线边库返修次数
//    public static final String updateXbkRepairTimeSql = " update DGMOMPTDGMOMGLLJEJKGLXBK set MOMREPAIRFREQUENCY = ? where ID = ? ";
//
//
//    //插入返修任务明细表
//    public static final String insertRepairTaskDetailSql = "INSERT INTO DGMOMPTDGMOMGLLXFXRWMXB(ID,PARENTID,WELDDETAILID,WELDQCTASKID,WELDTYPENAME,WELDLOCATION,MATERIALGROUP," +
//            "SPECIFICATIONGROUP,PHOTONUMBER,MOMLSREPAIR," +
//            "MOMLSABANDON,MOMDATASTATE,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID,MOMBY1,MOMBY2,MOMBY3)" +
//            " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
//
//    //记录传输给scada的参数及是否成功
//    public static final String updateXbkScadaSql = " update DGMOMPTDGMOMGLLJEJKGLXBK set MOMTOSCADAPARAM = ?,MOMTOSCADASTATUS = ?,QUALIFIED = ?,MomFilmReviewReturnMessage = ? where ID = ? ";
//
//
//    //插入派工单明细表
//    public static final String insertDispatchOrderDetailSql = "INSERT INTO DGMOMPTDISPATCHORDERDETAIL(ID,DISPATCHDATE,DISPATCHNUMBER,DISPATCHORDERID,DISPATCHTYPE,HASDELETED" +
//            ",PLANDATE,PLANENDDATE,STARTSTATUS,VERSION,MOMCREATEEDIT_CREATEDON,MOMWORKSHOPLD,ZZPID)" +
//            " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
//
//    //插入返修任务主表
//    public static final String insertRepairTaskSql = "INSERT INTO DGMOMPTDGMOMGLLXFXRW(ID,MOMEXTENSIONPLANID,MOMBATCHCOMPONENTORDERID,MOMPARTORDERPLANID,MOMJOBNUMBER,MOMPROJECTNAME,MOMPARTDRAWINGNO," +
//            "MOMPARTNAME,MOMCOMPONENTDRAWINGNO,MOMCOMPONENTNAME,MOMZZPID,MOMNONUMBER,MOMHEADERCODE,MOMTAILCODE,MOMDETECTIONTIME,MOMDETECTIONUSER,MOMREPAIRSTATUS," +
//            "MOMLSABANDON,MOMDATASTATE,VERSION,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID)" +
//            " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
//
//    //插入质检缺陷记录
//    public static final String insertQcDefectRecordSql = "INSERT INTO DGMOMPTQCDEFECTRECORD(ID,VERSION,DEFECTDESC,WELDQCTASKID,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,MOMWORKSHOPID,MOMBY1,MOMBY2,MOMBY3)" +
//            " VALUES (?,?,?,?,?,?,?,?,?,?)";
//
//
//    public JSONObject queryWeldData(String headCode, String line) {
//        JSONObject JS = new JSONObject();
//        JS.put("info", "查询成功!");
//        JS.put("status", 200);
//
//        Connection conn = null;
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//
//            Date now = new Date();
//            SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
//            String day = sf.format(now);
//
//            List<QcTaskPhoto> photoList = new ArrayList<>();
//            List<Map> weldDataMapList = new ArrayList<>();
//            Map gqMap = new HashMap();
//            LineManagement lineManagement = getStreamCode(conn, line);
//            String code = lineManagement.getSerialnumber();
//            //根据条码，查询线边库；
//            StringBuilder xbkSql = new StringBuilder(" SELECT xbk.MOMTUBECOILTAILCODE,xbk.MOMTUBECOILTOPCODE,xbk.MOMBY2,xbk.MOMBY11   " +
//                    "FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
//                    "WHERE xbk.MOMDATASTATE = '0' AND ( xbk.MOMTUBECOILTAILCODE = '"+headCode+"' OR xbk.MOMTUBECOILTOPCODE = '"+headCode+"' ) and xbk.MOMMATERIALSTATE = '0'  ");
//            WeldData weldData111 = JDBCUtils.getInstance(conn, WeldData.class, xbkSql.toString());
//            if(weldData111==null){
//                throw new RuntimeException("头码或者尾码为" + headCode + "的数据不存在！");
//            }
//
////          机焊产生
////          正焊   头码  反焊 尾码 --》正向排序
////          正焊   尾码  反焊 头码 --》逆向排序
//            String px = "asc";
//            if(StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11())
//                    && weldData111.getMOMBY2().contains("机焊")
//                    &&  weldData111.getMomtubecoiltopcode().contains(headCode) && weldData111.getMOMBY11().contains("0")){
//                px = "asc";
//            }else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11())
//                    && weldData111.getMOMBY2().contains("机焊")
//                    &&  weldData111.getMomtubecoiltailcode().contains(headCode) && weldData111.getMOMBY11().contains("0")){
//                px = "desc";
//            }else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11())
//                    && weldData111.getMOMBY2().contains("机焊")
//                    &&  weldData111.getMomtubecoiltailcode().contains(headCode) && weldData111.getMOMBY11().contains("1")){
//                px = "asc";
//            }else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11())
//                    && weldData111.getMOMBY2().contains("机焊")
//                    &&  weldData111.getMomtubecoiltopcode().contains(headCode) && weldData111.getMOMBY11().contains("1")) {
//                px = "desc";
////          集控产生--》判断正反焊 ，正焊 --》 正向给码；反焊 --》反向赋值（desc）
//            }else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11())
//                    && weldData111.getMOMBY2().contains("集控")
//                    && weldData111.getMOMBY11().contains("0")){
//                px = "asc";
//            }else if (StringUtils.isNotEmpty(weldData111.getMOMBY2()) && StringUtils.isNotEmpty(weldData111.getMOMBY11())
//                    && weldData111.getMOMBY2().contains("集控")
//                    && weldData111.getMOMBY11().contains("1")) {
//                px = "desc";
//            }
//
//
//
//            //根据头/尾码查询
////            StringBuilder queryWeldSql = new StringBuilder("select pf.MOMNONUMBER,xb.MOMJOBNUMBER,xb.MOMTUBECOILTOPCODE,xb.MOMTUBECOILTAILCODE,xb.MOMPARTDRAWINGNUMBER as componentdrawingnumber" +
////                    ",wt.ID as qctaskid,wt.QUALIFIED,wt.PARTDRAWINGNAME,wt.PARTDRAWINGNUMBER,wt.QCSTANDARDNAME" +
////                    ",hf.MOMPARENTMATERIAL,hf.MOMPARENTWALLTHICKNESS,hf.MOMPARENTOUTSIDEDIAMETER,hf.MOMSUBMATERIAL" +
////                    ",hf.MOMSUBOUTSIDEDIAMETER,hf.MOMSUBWALLTHICKNESS,hfm.MOMWELDCODE,hfm.ID,hf.MOMWELDINGMETHOD" +
////                    ",xb.MOMCREATEID,xb.MOMMODIFYID,xb.MOMCUTTINGLENGTH,xb.MOMWELDERMARK,xb.MOMWORKCELL,gu.NAME_CHS CREATE_NAME,gu.NAME_CHS MODIFY_NAME" +
////                    ",TO_CHAR(xb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') CREATE_DATE,TO_CHAR(xb.MOMCREATEEDIT_LASTCHANGEDON, 'YYYY-MM-DD HH24:MI:SS') MODIFY_DATE" +
////                    ",COALESCE(xb.MOMREPAIRFREQUENCY,0) MOMREPAIRFREQUENCY,xb.id xbkid,hfm.HKWZXH," +
////                    " hfm.HKWZXH,xb.MOMBY11,jcbjh.MOMSPELLINGID  from DGMOMPTDGMOMGLLJEJKGLXBK xb ");
////            queryWeldSql.append(" left join DGMOMPTWELDQCTASK  wt on xb.id = wt.ZZPID ");
////            queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFMXB hfm on hfm.id = wt.WELDDETAILID ");
////            queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFB hf on hf.id = hfm.PARENTID ");
////            queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON xb.MOMSPELLINGID = pf.id ");
////            queryWeldSql.append(" LEFT JOIN GSPUSER gu on gu.id = xb.MOMCREATEID ");
////            queryWeldSql.append(" LEFT JOIN GSPUSER gu2 on gu.id = xb.MOMMODIFYID ");
////            queryWeldSql.append(" where xb.MOMTUBECOILTAILCODE = '" + headCode + "' or xb.MOMTUBECOILTOPCODE = '" + headCode + "' ");
////            queryWeldSql.append(" and wt.FLAWNODE = '热处理前' and wt.FLAWTYPE = 'RT' order by to_number(hfm.HKWZXH,'999999') "+px+"   ");
//            StringBuilder queryWeldSql = new StringBuilder("select pf.MOMNONUMBER,xb.MOMJOBNUMBER,xb.MOMTUBECOILTOPCODE,xb.MOMTUBECOILTAILCODE,xb.MOMPARTDRAWINGNUMBER as componentdrawingnumber,wt.ID as qctaskid,wt.QUALIFIED,wt.PARTDRAWINGNAME,wt.PARTDRAWINGNUMBER,wt.QCSTANDARDNAME,hf.MOMPARENTMATERIAL,hf.MOMPARENTWALLTHICKNESS,hf.MOMPARENTOUTSIDEDIAMETER,hf.MOMSUBMATERIAL,hf.MOMSUBOUTSIDEDIAMETER,hf.MOMSUBWALLTHICKNESS,hfm.MOMWELDCODE,hfm.ID,hf.MOMWELDINGMETHOD,xb.MOMCREATEID,xb.MOMMODIFYID,xb.MOMCUTTINGLENGTH,xb.MOMWELDERMARK,xb.MOMWORKCELL,gu.NAME_CHS CREATE_NAME,gu.NAME_CHS MODIFY_NAME,TO_CHAR(xb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') CREATE_DATE,TO_CHAR(xb.MOMCREATEEDIT_LASTCHANGEDON, 'YYYY-MM-DD HH24:MI:SS') MODIFY_DATE,COALESCE(xb.MOMREPAIRFREQUENCY,0) MOMREPAIRFREQUENCY,xb.id xbkid,hfm.HKWZXH,xb.MOMBY11,jcbjh.MOMSPELLINGID from DGMOMPTDGMOMGLLJEJKGLXBK xb ");
//            queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jcbjh ON jcbjh.ID = xb.MOMBY1 ");
//            queryWeldSql.append(" left join DGMOMPTWELDQCTASK  wt on xb.id = wt.ZZPID ");
//            queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFMXB hfm on hfm.id = wt.WELDDETAILID ");
//            queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFB hf on hf.id = hfm.PARENTID ");
//            queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON jcbjh.MOMSPELLINGID = pf.id ");
//            queryWeldSql.append(" LEFT JOIN GSPUSER gu on gu.id = xb.MOMCREATEID ");
//            queryWeldSql.append(" LEFT JOIN GSPUSER gu2 on gu.id = xb.MOMMODIFYID ");
//            queryWeldSql.append(" where xb.MOMTUBECOILTAILCODE = '" + headCode + "' or xb.MOMTUBECOILTOPCODE = '" + headCode + "' ");
//            queryWeldSql.append(" and wt.FLAWNODE = 'and wt.FLAWTYPE = 'RT' order by to_number(hfm.HKWZXH,'999999') " + px + "   ");
//            List<WeldData> weldDataList = JDBCUtils.getForList(conn, WeldData.class, queryWeldSql.toString());
//
////            if (StringUtil.isNotEmpty(weldDataList) && weldDataList.size() > 1) {
////                throw new RuntimeException("条码：" + headCode + "，通过条码查询到多根管子，请去除重复条码后操作！");
////            }
//
//
//            if (StringUtils.isNotEmpty(weldDataList) && weldDataList.size() > 0) {
//                WeldData weldData = weldDataList.get(0);
//                //查询线边库上是否有平片结果；
//                //xb.MOMFILMREVIEWRETURNMESSAGE
//                //查看请求参数
//                StringBuilder sql_fgm = new StringBuilder(" select xb.MOMFILMREVIEWRETURNMESSAGE " +
//                        " from DGMOMPTDGMOMGLLJEJKGLXBK xb " +
//                        " where xb.id = '"+weldData.getXbkid()+"'  ");
//                WeldData instance_fgm = JDBCUtils.getInstanceClob(conn, WeldData.class,"MOMFILMREVIEWRETURNMESSAGE",sql_fgm.toString());
//                if(instance_fgm != null && instance_fgm.getMomfilmreviewreturnmessage()!=null){
//                    String blobValues = instance_fgm.getMomfilmreviewreturnmessage();
//                    if(!StringUtils.isNull(blobValues)){
//                        gqMap = JSONObject.parseObject(blobValues);
//                    }
//                }
//                if(gqMap != null && gqMap.size() > 0) {
//                    //存在平片数据；
//                    //不在封装数据；
//                    System.out.println("存在平片数据,不在走封装数据逻辑");
//                }else{
//                    gqMap.put("JOB_NUMBER", weldData.getMomjobnumber());
//                    gqMap.put("PARTS_DRAWING_NAME", weldData.getPartdrawingname());
//                    gqMap.put("PARTS_DRAWING_NUMBER", weldData.getPartdrawingnumber());
//                    //零件图号
//                    gqMap.put("COMPONENT_DRAWING_NUMBER", weldData.getComponentdrawingnumber());
//                    //检测标准
//                    gqMap.put("CHECK_STANDARD_NAME", weldData.getQcstandardname());
//                    //段号
//                    gqMap.put("SEGMENT_NUMBER", "");
//                    //头码
//                    gqMap.put("HEAD_CODE", weldData.getMomtubecoiltopcode());
//                    //尾码
//                    gqMap.put("TAIL_CODE", weldData.getMomtubecoiltailcode());
//                    //No1
//                    gqMap.put("ELEMENT_NUMBER",weldData.getMomNoNumber());
//                    //焊口数
//                    gqMap.put("WELD_COUNT", weldDataList.size());
//
//                    gqMap.put("DETECTION_NUMBER", null);
//
//                    //材质 MRL_RAW
//                    gqMap.put("MRL_RAW", weldData.getMomparentmaterial() + "," + weldData.getMomsubmaterial());
//                    //规格 φ45×12.5,φ45×12.5
//                    String specification = "φ" + weldData.getMomparentoutsidediameter() + "×" + weldData.getMomparentwallthickness() + "," +
//                            "φ" + weldData.getMomsuboutsidediameter() + "×" + weldData.getMomsubwallthickness();
//                    gqMap.put("MRL_SPEC", specification);
//                    Integer hkh = 0;
//                    //焊缝信息
//                    for (WeldData param : weldDataList) {
//                        hkh += 1;
//                        Map weldDataMap = new HashMap();
//                        //ID
//                        weldDataMap.put("ID", param.getQctaskid());
//                        //材质 MRL_RAW
//                        weldDataMap.put("MRL_RAW", param.getMomparentmaterial() + "," + param.getMomsubmaterial());
//                        //规格 φ45×12.5,φ45×12.5
//                        String specification1 = "φ" + param.getMomparentoutsidediameter() + "×" + param.getMomparentwallthickness() + "," +
//                                "φ" + param.getMomsuboutsidediameter() + "×" + param.getMomsubwallthickness();
//                        weldDataMap.put("MRL_SPEC", specification1);
//                        //焊口号
//                        weldDataMap.put("WELDED_JUNCTION", hkh);
//
//                        //焊口类型
//                        weldDataMap.put("WELD_JOINT_TYPE", param.getMomweldingmethod());
//
//                        //对探伤任务记录图片编号数据
//                        //查询是判断探伤任务QUALIFIED状态，不为不合格，已有图片编号取原来的值，没有则生成新的流水号新增
//                        //探伤任务不合格，新生成图片编码
//                        if (StringUtils.isNotEmpty(param.getQualified()) && "1".equals(param.getQualified())) {
//                            Integer streamCode = Integer.valueOf(code) + 1;
//                            code = streamCode.toString();
//                            while (code.length() <= 4) {
//                                code = "0" + code;
//                            }
//                            weldDataMap.put("PHOTO_NUMBER", lineManagement.getMomlinecode() + "-" + day + "-" + code);
//                            QcTaskPhoto photo = getQcTaskPhoto(param.getQctaskid(), lineManagement.getMomlinecode() + "-" + day + "-" + code);
//                            photoList.add(photo);
//                        } else {
//                            //查询是否已有照片编码，没有则新增
//                            StringBuilder sql = new StringBuilder(" SELECT * FROM (select WELDQCTASKID,PHOTONUMBER from DGMOMPTDGMOMGLQCTASKPHOTO where WELDQCTASKID = '" + param.getQctaskid() + "'");
//                            sql.append(" and MOMDATASTATE = '0' order by MOMCREATEEDIT_CREATEDON desc ) where ROWNUM= 1");
//                            QcTaskPhoto qcTaskPhoto = JDBCUtils.getInstance(conn, QcTaskPhoto.class, sql.toString());
//                            //if (StringUtils.isNotEmpty(qcTaskPhoto)) {
//                            if (qcTaskPhoto != null) {
//                                weldDataMap.put("PHOTO_NUMBER", qcTaskPhoto.getPhotonumber());
//                            } else {
//                                Integer streamCode = Integer.valueOf(code) + 1;
//                                code = streamCode.toString();
//                                while (code.length() <= 4) {
//                                    code = "0" + code;
//                                }
//                                weldDataMap.put("PHOTO_NUMBER", lineManagement.getMomlinecode() + "-" + day + "-" + code);
//                                QcTaskPhoto photo = getQcTaskPhoto(param.getQctaskid(), lineManagement.getMomlinecode() + "-" + day + "-" + code);
//                                photoList.add(photo);
//                            }
//                        }
//
//
//                        if (StringUtils.isEmpty(param.getMommodifyid())) {
//                            weldDataMap.put("MODIFY_ID", param.getMomcreateid());
//                            weldDataMap.put("MODIFY_NAME", param.getCreate_name());
//                        } else {
//                            weldDataMap.put("MODIFY_ID", param.getMommodifyid());
//                            weldDataMap.put("MODIFY_NAME", param.getModify_name());
//                        }
//                        if (StringUtils.isEmpty(param.getModify_date())) {
//                            weldDataMap.put("MODIFY_DATE", param.getCreate_date());
//                        } else {
//                            weldDataMap.put("MODIFY_DATE", param.getModify_date());
//                        }
//
//                        weldDataMap.put("CREATE_ID", param.getMomcreateid());
//                        weldDataMap.put("CREATE_NAME", param.getCreate_name());
//                        weldDataMap.put("CREATE_DATE", param.getCreate_date());
//                        //焊工钢印
//                        weldDataMap.put("WELDER_MARK", param.getMomweldermark());
//                        //长度
//                        weldDataMap.put("CUTTING_LENGTH", param.getMomcuttinglength());
//                        //工作中心
//                        weldDataMap.put("WORK_CELL", param.getMomworkcell());
//                        weldDataMap.put("WELDE_JOINT_WALL_THICKNESS", param.getMomparentwallthickness() + "," + param.getMomsubwallthickness());
//                        weldDataMap.put("QUALIFIED", "");
//                        weldDataMap.put("REPAIR_NUMBER", param.getMomrepairfrequency());
//
//                        weldDataMap.put("DEFECT_LENGTH","0.00");
//
//
//                        weldDataMapList.add(weldDataMap);
//                    }
//                    gqMap.put("WELD_DATA", weldDataMapList);
//                }
//            }else{
//                throw new RuntimeException("头码或者尾码为" + headCode + "的数据不存在！");
//            }
//
//            System.out.println(JSONUtils.map2Json(gqMap));
//            //更新产线表的日期和流水号
//            lineManagement.setSerialnumber(code);
//            StringBuilder updateLmSql = new StringBuilder(" update DGMOMPTDGYJYLINEMANAGEMENT set currentDate= ?,serialNumber=? where ID=?");
//            JDBCUtils.update(conn, updateLmSql.toString(), lineManagement.getCurrentdate(), lineManagement.getSerialnumber(), lineManagement.getId());
//
//            //新增
//            if (StringUtils.isNotEmpty(photoList) && photoList.size() > 0) {
//                PreparedStatement ps = null;
//                StringBuilder insertPhotoSql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLQCTASKPHOTO(ID,VERSION,WELDQCTASKID,PHOTONUMBER" +
//                        ",MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,WORKSHOPID)" +
//                        "  VALUES (?,?,?,?,?,?,?,?,?)");
//
//                ps = conn.prepareStatement(insertPhotoSql.toString());
//                for (QcTaskPhoto insert : photoList) {
//                    ps.setObject(1, insert.getId());
//                    ps.setObject(2, insert.getVersion());
//                    ps.setObject(3, insert.getWeldqctaskid());
//                    ps.setObject(4, insert.getPhotonumber());
//                    ps.setObject(5, insert.getMomdatastate());
//                    ps.setObject(6, insert.getMomlsabandon());
//                    ps.setObject(7, insert.getMomcreateedit_createdon());
//                    ps.setObject(8, insert.getMomcreateedit_createdby());
//                    ps.setObject(9, insert.getWorkshopid());
//
//                    ps.addBatch();
//                }
//                ps.executeBatch();
//            }
//
//            conn.commit();//jdbc提交
//
//            JS.put("data", gqMap);
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 500);
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//            return JS;
//        }
//    }
//
//    public JSONObject updateWeldPpResult(Map weldResult) {
//
//        JSONObject JS = new JSONObject();
//        JS.put("info", "操作成功!");
//        JS.put("status", 200);
//        System.out.println(JSONUtils.map2Json(weldResult));
//
//        Connection conn = null;
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//
//            PreparedStatement ps = null;
//            RepairTask repairTask = new RepairTask();
//            List<RepairTaskDetail> detailList = new ArrayList<>();
//            boolean flag = false;
//            int count = 0;
//            WeldData result = null;
//            String pid = UUID.randomUUID().toString();
//            //探伤任务List
//            List<WeldQcTask> taskList = new ArrayList<>();
//            //质检缺陷记录List
//            List<QcDefectRecord> qcDefectRecordList = new ArrayList<>();
//
//            //获取WELD_DATA对探伤任务进行更新
//            List<Map<String, Object>> weldDataList = (List<Map<String, Object>>) weldResult.get("WELD_DATA");
//
//            //String DETECTION_NUMBER = (String) weldResult.get("DETECTION_NUMBER");
//
//            for (Map<String, Object> weldData : weldDataList) {
//                //探伤任务id
//                String id = (String) weldData.get("ID");
//                //是否合格(0否 1是)
//                String qualified = (String) weldData.get("QUALIFIED");  // 1合格  0合格
//
//
//
//                String defect_length = null;
//                if(weldData.get("DEFECT_LENGTH") == null){
//                    defect_length = "0";
//                }else{
//                    defect_length = weldData.get("DEFECT_LENGTH").toString();
//                }
//
//
//                //更新探伤任务表状态
//                WeldQcTask task = new WeldQcTask();
//                task.setId(id);
//                task.setQualified(qualified);
//                //不合格，返修状态置为待返修
//                if ("0".equals(qualified)) {
//                    task.setRepairStatus("0");
//                }
//                taskList.add(task);
//
//                //新增缺陷表数据
//                QcDefectRecord qcDefectRecord = new QcDefectRecord();
//                qcDefectRecord.setId(UUID.randomUUID().toString());
//                qcDefectRecord.setVersion(new Timestamp(new Date().getTime()));
//                qcDefectRecord.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
////                qcDefectRecord.setMomcreateedit_createdby(curSession.getUserName());
////                qcDefectRecord.setMomWorkshopId(curSession.getSysOrgId());
//                qcDefectRecord.setDefectDesc((String) weldData.get("DEFECT"));
//                qcDefectRecord.setWeldQcTaskId(id);
//
//
//                qcDefectRecord.setMomby1(defect_length);
//
//
//                //根据探伤id，查询缺陷表；查询最新的数据，判断momby2  =
//                //是否新探伤
//
//
//
//                qcDefectRecord.setMomby2((String) weldData.get("QUALIFIED"));
//
//                if(weldData.containsKey("REPAIR_METHOD")){
//                    qcDefectRecord.setMomby3((String) weldData.get("REPAIR_METHOD"));
//                }else{
//                    qcDefectRecord.setMomby3("无");
//                }
//
//
//
//
//
//
//
//                qcDefectRecordList.add(qcDefectRecord);
//
//                //if (StringUtils.isEmpty(result)) {
//                if (result == null) {
//                    StringBuilder queryWeldSql = new StringBuilder("select xb.MOMPARTDRAWINGNUMBER AS componentdrawingnumber,xb.MOMPARTNAME as componentdrawingname" +
//                            ",xb.MOMBY1,xb.MOMTUBECOILTAILCODE ,xb.MOMTUBECOILTOPCODE" +
//                            ",wt.ID as qctaskid,wt.QUALIFIED,wt.JOBNUMBER as momjobnumber,wt.PROJECTNAME,wt.PARTDRAWINGNAME,wt.PARTDRAWINGNUMBER,wt.QCSTANDARDNAME" +
//                            ",hfm.MOMWELDCODE,hfm.ID,hf.MOMWELDINGMETHOD,hf.MOMWELDTYPEID,wt.PARTORDERID as partplanid," +
//                            "jc.MOMBATCHPRODUCTIONORDERID as mombatchcomponentorderid,wt.ZZPID,jc.MOMBATCHPRODUCTIONORDERID" +
//                            ",jc.MOMSPELLINGID,pf.MOMNONUMBER,sc.MOMWORKSHOPLD,pf.MOMBLANKINGLENGTH,xb.id as zzpid,COALESCE(xb.MOMREPAIRFREQUENCY,0) MOMREPAIRFREQUENCY from DGMOMPTDGMOMGLLJEJKGLXBK xb ");
//                    queryWeldSql.append(" left join DGMOMPTWELDQCTASK  wt on xb.id = wt.ZZPID ");
//                    queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFMXB hfm on hfm.id = wt.WELDDETAILID ");
//                    queryWeldSql.append(" left join DGMOMPTDGMOMGLLXHFB hf on hf.id = hfm.PARENTID ");
//                    queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jc on jc.id = xb.MOMBY1 ");
//                    queryWeldSql.append(" LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id = jc.MOMSPELLINGID ");
//                    queryWeldSql.append("   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc on sc.id = wt.PARTORDERID ");
//                    queryWeldSql.append(" where wt.id = '" + id + "' ");
//                    result = JDBCUtils.getInstance(conn, WeldData.class, queryWeldSql.toString());
//                }
//
//                //不合格，生成返修明细
//                if ("0".equals(qualified)) {
//
//                    if (count == 0) {
//
//                        repairTask.setId(pid);
//                        repairTask.setMomPartOrderPlanId(result.getPartplanid());
//                        repairTask.setMomBatchComponentOrderId(result.getMombatchcomponentorderid());
//                        repairTask.setMomExtensionPlanId(result.getMomby1());
//                        repairTask.setMomZzpId(result.getZzpid());
//                        repairTask.setMomJobNumber(result.getMomjobnumber());
//                        repairTask.setMomPartDrawingNo(result.getPartdrawingnumber());
//                        repairTask.setMomPartName(result.getPartdrawingname());
//                        repairTask.setMomComponentDrawingNo(result.getComponentdrawingnumber());
//                        repairTask.setMomComponentName(result.getComponentdrawingname());
//                        repairTask.setMomProjectName(result.getProjectname());
//                        repairTask.setMomSpellingId(result.getMomSpellingId());
//                        repairTask.setMomNoNumber(result.getMomNoNumber());
//                        repairTask.setMomHeaderCode(result.getMomtubecoiltopcode());
//                        repairTask.setMomTailCode(result.getMomtubecoiltailcode());
//                        repairTask.setMomDetectionTime(new Timestamp(new Date().getTime()));
//                        repairTask.setMomRepairStatus("0");
//                        repairTask.setMomlsabandon("0");
//                        repairTask.setMomdatastate("0");
//                        repairTask.setMomcreateedit_createdby("吕霞");
//                        repairTask.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
//                        repairTask.setWorkshopid(result.getMomWorkShopLd());
//                    }
//
//
//                    RepairTaskDetail detail = new RepairTaskDetail();
//                    detail.setId(UUID.randomUUID().toString());
//                    detail.setParentid(pid);
//                    detail.setWeldQcTaskId(id);
//                    //焊缝明细id
//                    detail.setWeldDetailId(result.getId());
//                    //焊缝类型
//                    detail.setWeldTypeName("管子对接焊缝");
//                    detail.setMaterialGroup((String) weldData.get("MRL_RAW"));
//                    detail.setSpecificationGroup((String) weldData.get("MRL_SPEC"));
//                    detail.setPhotoNumber((String) weldData.get("PHOTO_NUMBER"));
//                    detail.setMomLsRepair("1");
//                    detail.setMomlsabandon("0");
//                    detail.setMomdatastate("0");
//                    detail.setMomcreateedit_createdby("吕霞");
//                    detail.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
//                    detail.setWorkshopid(result.getMomWorkShopLd());
//
//                    //焊缝位置
//                    detail.setWeldLocation(weldData.get("WELDED_JUNCTION").toString());
//                    detail.setMomby2(weldData.get("DEFECT").toString());
//
//
//
//                    detail.setMomby1(defect_length);
//
//
//
//                    if(weldData.containsKey("REPAIR_METHOD")){
//                        detail.setMomby3((String) weldData.get("REPAIR_METHOD"));
//                    }else{
//                        detail.setMomby3("无");
//                    }
//
//
//
//
//                    detailList.add(detail);
//
//                    flag = true;
//                    count++;
//                }
//            }
//
//
//
//
//
//            Map<String, Object> postMap = new HashMap<>();
//
//
//            StringBuilder findXBK = new StringBuilder(" SELECT  " +
//                    "  xbk.MOMLINEID,to_char( xbk.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd HH24:MI' ) WELDTIME   " +
//                    " FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
//                    " WHERE xbk.MOMMATERIALFORM = '0' " +
//                    " AND ( xbk.MOMTUBECOILTAILCODE = '"+weldResult.get("HEAD_CODE")+"' OR MOMTUBECOILTOPCODE = '"+weldResult.get("HEAD_CODE")+"' ) " +
//                    " AND ROWNUM = 1 ");
//            WeldData instance1 = JDBCUtils.getInstance(conn, WeldData.class, findXBK.toString());
//            if(instance1 != null){
//                postMap.put("line_id", instance1.getMOMLINEID());
//                postMap.put("weld_time", instance1.getWELDTIME());
//            }
//
//
//            postMap.put("WELD_DATA", weldDataList);
//
//
//            //管圈条码
//            postMap.put("BARCODE", (String) weldResult.get("HEAD_CODE"));
//            //管圈的分批id
//            postMap.put("task_id", result.getMombatchcomponentorderid());
//            //工号
//            postMap.put("Part_no", (String) weldResult.get("JOB_NUMBER"));
//            //部件图号
//            postMap.put("Part_drawing_no", (String) weldResult.get("PARTS_DRAWING_NUMBER"));
//            //零件图号
//            postMap.put("DrawingNum", (String) weldResult.get("COMPONENT_DRAWING_NUMBER"));
//            //管圈长度
//            postMap.put("Length", result.getMomblankinglength());
//            //通球结果（0合格1不合格）
//            postMap.put("through_result", 1);
//            String message = "";
//            //0：不合格  1：合格
//            String momqualified = "";
//            //如果都合格，生成通球任务，有不合格，生成管圈返修任务
//            //都合格
//            if (!flag) {
////                //生成派工单明细
//                message = addDispatchOrderDetail(conn, result);
//                //探伤结果（0合格1不合格）
//                postMap.put("detection_results", 0);
//                momqualified = "1";
//
//            } else {
////                //新增返修任务
//                message = addRepairTask(conn, ps, repairTask, detailList, result);
//                //探伤结果（0合格1不合格）
//                postMap.put("detection_results", 1);
//                momqualified = "0";
//            }
//            if (StringUtils.isNotEmpty(message)) {
//                JS.put("info", message);
//            }
//
//            //更新探伤任务是否合格状态以及是否返修状态
//            if (StringUtils.isNotEmpty(taskList) && taskList.size() > 0) {
//                StringBuilder updateTaskSql = new StringBuilder(" update DGMOMPTWELDQCTASK set QUALIFIED=?,REPAIRSTATUS=?,MOMCREATEEDIT_LASTCHANGEDON=? where ID =? ");
//                updateTaskSql.append(" and FLAWNODE = '热处理前' and FLAWTYPE = 'RT' ");
//                ps = conn.prepareStatement(updateTaskSql.toString());
//                for (WeldQcTask update : taskList) {
//                    if(Integer.parseInt(update.getQualified()) == 0){
//                        ps.setObject(1, "1");  //0合格
//                    } else if(Integer.parseInt(update.getQualified()) == 1){
//                        ps.setObject(1, "0");  //不合格
//                    }
//                    ps.setObject(2, update.getRepairStatus());
//                    ps.setObject(3, new java.sql.Date(new Date().getTime()));
//                    ps.setObject(4, update.getId());
//                    ps.addBatch();
//                }
//                ps.executeBatch();
//            }
//            //在缺陷表中添加记录
//            if (StringUtils.isNotEmpty(qcDefectRecordList) && qcDefectRecordList.size() > 0) {
//                ps = conn.prepareStatement(insertQcDefectRecordSql);
//                for (QcDefectRecord insert : qcDefectRecordList) {
//                    ps.setObject(1, insert.getId());
//                    ps.setObject(2, insert.getVersion());
//                    ps.setObject(3, insert.getDefectDesc());
//                    ps.setObject(4, insert.getWeldQcTaskId());
//                    ps.setObject(5, insert.getMomcreateedit_createdon());
//                    ps.setObject(6, insert.getMomcreateedit_createdby());
//                    ps.setObject(7, insert.getMomWorkshopId());
//                    ps.setObject(8, insert.getMomby1());
//                    ps.setObject(9, insert.getMomby2());
//                    ps.setObject(10, insert.getMomby3());
//
//                    ps.addBatch();
//                }
//                ps.executeBatch();
//            }
//            //System.out.println(JSONObject.toJSONString(postMap));
//
//
//            //=============================判断是否要通知========================
//            String head_code = (String) weldResult.get("HEAD_CODE");
//            //根据头码，查询产线对应的工作中心；
//            StringBuilder gzzx = new StringBuilder(" SELECT   " +
//                    "    gzzz.MOMWORKCENTERNAME    " +
//                    " FROM   " +
//                    "    DGMOMPTDGYJYLINEMANAGEMENT line   " +
//                    "    LEFT JOIN DGMOMPTGCJMHQYGZZXGL gzzz ON line.MOMWORKCENTERNAME = gzzz.ID    " +
//                    " WHERE   " +
//                    "  line.MOMDATASTATE = 0   " +
//                    "    and gzzz.MOMDATASTATE = 0   " +
//                    "    and line.ID = ( SELECT MOMLINEID FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk " +
//                    " WHERE xbk.MOMTUBECOILTOPCODE = '"+head_code+"' AND xbk.MOMDATASTATE = 0 ) ");
//            QcDefectRecord instance = JDBCUtils.getInstance(conn, QcDefectRecord.class, gzzx.toString());
//            if(instance!=null && instance.getMomworkcentername()!=null && instance.getMomworkcentername().contains("自动组焊线")) {
//                System.out.println("=================走接口==============");
//                //走接口
//                //自动组焊线
//                try {
//                    String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.102.PostBendTask";
//                    String str = HttpRequest
//                            .post(url)
//                            .header("Content-Type", "application/json")
//                            .header("Accept-Language", "zh-CHS")
//                            .header("Connection", "keep-alive")
//                            .header("Accept-Encoding", "gzip,deflate,br")
//                            .header("Accept", "*/*")
//                            .header("ClientId", "com.dec.mfg.scada")
//                            .header("OperationCode", "com.dec.mfg.mdc.102.PostBendTask")
//                            .body(JSONObject.toJSONString(postMap))
//                            .execute()
//                            .body();
//                    JSONObject data = JSON.parseObject(str);
//                    Integer code = (Integer) data.get("code");
//                    if (100 != code) {
////                throw new Exception((String) data.get("mesg"));
//                        JS.put("info", (String) data.get("mesg"));
//                        result.setMomtoscadastatus("1");
//                    } else {
//                        result.setMomtoscadastatus("0");
//                    }
//                } catch (Exception e) {
//                    result.setMomtoscadastatus("1");
//                    e.printStackTrace();
//                }
//            }
//
//            result.setMomtoscadaparam(JSONObject.toJSONString(postMap));
//            //数据传输失败，在对应的线边库数据中记录参数及是否成功
//            int updateCount = JDBCUtils.update(conn, updateXbkScadaSql, result.getMomtoscadaparam(), result.getMomtoscadastatus(), momqualified, JSONUtils.map2Json(weldResult), result.getZzpid());
//            if (updateCount == 0) {
//                message = "记录scada参数sql失败！！";
//            }
//
//            //int i = 0/0;
//
//            conn.commit();//jdbc提交
//
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 500);
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//            return JS;
//        }
//    }
//
//
//    private LineManagement getStreamCode(Connection conn, String line) throws Exception {
//        //照片编号，根据线路自动生成流水号
//        //查询产线表当天最大流水号
//        //当前时间
//        Date now = new Date();
//        SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
//        String day = sf.format(now);
//        StringBuilder sql = new StringBuilder(" select ID,MOMLINECODE,currentDate,serialNumber from DGMOMPTDGYJYLINEMANAGEMENT where ID = '" + line + "'");
//        LineManagement lineManagement = JDBCUtils.getInstance(conn, LineManagement.class, sql.toString());
//        //if (StringUtils.isEmpty(lineManagement)) {
//        if (lineManagement == null ) {
//            throw new RuntimeException("当前产线不存在！");
//        }
//        String streamCode = "";
//        if (day.equals(lineManagement.getCurrentdate())) {
////            Integer serialnumber = Integer.valueOf(lineManagement.getSerialnumber()) + 1;
////            streamCode = serialnumber.toString();
//            streamCode = lineManagement.getSerialnumber();
//        } else {
////            streamCode = "1";
//            streamCode = "0";
//            while (streamCode.length() <= 4) {
//                streamCode = "0" + streamCode;
//            }
//        }
//
//        lineManagement.setCurrentdate(day);
//        lineManagement.setSerialnumber(streamCode);
//        return lineManagement;
//    }
//
//    private String addDispatchOrderDetail(Connection conn, WeldData result) {
//        String message = "";
//        //查询 探伤后通球 的派工单生成派工单明细
//        String queryDispatchOrder = "select id from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = '" + result.getMombatchcomponentorderid() + "' " +
//                "and PROCESSNAME = '探伤后通球' ";
//        String dispatchOrderId = JDBCUtils.getValue(conn, queryDispatchOrder);
//        if (StringUtils.isEmpty(dispatchOrderId)) {
////            throw new RuntimeException("没有找到工序名称为 探伤后通球 的派工单！");
//            message = "没有找到工序名称为 探伤后通球 的派工单！";
//            return message;
//        }
//        DispatchOrderDetail dispatchOrderDetail = new DispatchOrderDetail();
//        dispatchOrderDetail.setId(UUID.randomUUID().toString());
//        dispatchOrderDetail.setDispatchDate(new Timestamp(new Date().getTime()));
//        dispatchOrderDetail.setDispatchNumber(1);
//        dispatchOrderDetail.setDispatchOrderId(dispatchOrderId);
//        dispatchOrderDetail.setZzpid(result.getZzpid());
//        dispatchOrderDetail.setDispatchType("1");
//        dispatchOrderDetail.setHasDeleted("0");
//        dispatchOrderDetail.setMomWorkShopLd(result.getMomWorkShopLd());
//        dispatchOrderDetail.setPlanDate(new Timestamp(new Date().getTime()));
//        dispatchOrderDetail.setPlanEndDate(new Timestamp(new Date().getTime()));
//        dispatchOrderDetail.setStartStatus("0");
//        dispatchOrderDetail.setVersion(new Timestamp(new Date().getTime()));
//        dispatchOrderDetail.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
//        dispatchOrderDetail.setMomcreateedit_createdby("吕霞");
//
//        //新增派工单明细
//        int count1 = jdbcutils.update(conn, insertDispatchOrderDetailSql, dispatchOrderDetail.getId(), dispatchOrderDetail.getDispatchDate(), dispatchOrderDetail.getDispatchNumber(),
//                dispatchOrderDetail.getDispatchOrderId(), dispatchOrderDetail.getDispatchType(), dispatchOrderDetail.getHasDeleted(), dispatchOrderDetail.getPlanDate(),
//                dispatchOrderDetail.getPlanEndDate(), dispatchOrderDetail.getStartStatus(),
//                dispatchOrderDetail.getVersion(), dispatchOrderDetail.getMomcreateedit_createdon(), dispatchOrderDetail.getMomWorkShopLd(),
//                dispatchOrderDetail.getZzpid());
//        if (count1 == 0) {
////            throw new RuntimeException("生成派工单明细Sql异常！");
//            message = "生成派工单明细Sql异常！";
//            return message;
//        }
//        return message;
//    }
//
//    private QcTaskPhoto getQcTaskPhoto(String qctaskid, String photoNumber) {
//        QcTaskPhoto photo = new QcTaskPhoto();
//        photo.setId(UUID.randomUUID().toString());
//        photo.setMomlsabandon("0");
//        photo.setMomdatastate("0");
////        photo.setMomcreateedit_createdby(curSession.getUserName());
//        photo.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
//        photo.setVersion(new Timestamp(new Date().getTime()));
//        photo.setWeldqctaskid(qctaskid);
//        photo.setPhotonumber(photoNumber);
////        photo.setWorkshopid(curSession.getSysOrgId());
//
//        return photo;
//    }
//
//    private String addRepairTask(Connection conn, PreparedStatement ps, RepairTask repairTask, List<RepairTaskDetail> detailList, WeldData result) throws SQLException {
//
//        String message = "";
//        //插入返修任务主表
//        if (StringUtils.isNotEmpty(detailList) && detailList.size() > 0) {
//            jdbcutils.update(conn, insertRepairTaskSql, repairTask.getId(), repairTask.getMomExtensionPlanId(), repairTask.getMomBatchComponentOrderId(),
//                    repairTask.getMomPartOrderPlanId(), repairTask.getMomJobNumber(), repairTask.getMomProjectName(), repairTask.getMomPartDrawingNo(), repairTask.getMomPartName(),
//                    repairTask.getMomComponentDrawingNo(), repairTask.getMomComponentName(), repairTask.getMomZzpId(), repairTask.getMomNoNumber(),
//                    repairTask.getMomHeaderCode(), repairTask.getMomTailCode(), repairTask.getMomDetectionTime(),
//                    repairTask.getMomDetectionUser(), repairTask.getMomRepairStatus(), repairTask.getMomlsabandon(), repairTask.getMomdatastate(),
//                    repairTask.getVersion(), repairTask.getMomcreateedit_createdon(), repairTask.getMomcreateedit_createdby(), repairTask.getWorkshopid());
//
//            //插入返修任务明细表
//            ps = conn.prepareStatement(insertRepairTaskDetailSql);
//            for (RepairTaskDetail insert : detailList) {
//                ps.setObject(1, insert.getId());
//                ps.setObject(2, insert.getParentid());
//                ps.setObject(3, insert.getWeldDetailId());
//                ps.setObject(4, insert.getWeldQcTaskId());
//                ps.setObject(5, insert.getWeldTypeName());
//                ps.setObject(6, insert.getWeldLocation());
//                ps.setObject(7, insert.getMaterialGroup());
//                ps.setObject(8, insert.getSpecificationGroup());
//                ps.setObject(9, insert.getPhotoNumber());
//                ps.setObject(10, insert.getMomLsRepair());
//                ps.setObject(11, insert.getMomlsabandon());
//                ps.setObject(12, insert.getMomdatastate());
//                ps.setObject(13, insert.getMomcreateedit_createdon());
//                ps.setObject(14, insert.getMomcreateedit_createdby());
//                ps.setObject(15, insert.getWorkshopid());
//                ps.setObject(16, insert.getMomby1());
//                ps.setObject(17, insert.getMomby2());
//                ps.setObject(18, insert.getMomby3());
//                ps.addBatch();
//            }
//            ps.executeBatch();
//        }
//        //更新线边库的返修次数
//        result.setMomrepairfrequency(result.getMomrepairfrequency().add(new BigDecimal(1)));
//        int updateCount = JDBCUtils.update(conn, updateXbkRepairTimeSql, result.getMomrepairfrequency(), result.getZzpid());
//        if (updateCount == 0) {
////            throw new RuntimeException("更新问题排料状态失败！");
//            message = "更新问题排料状态失败！";
//        }
//
//        return message;
//    }
//
//
//}
