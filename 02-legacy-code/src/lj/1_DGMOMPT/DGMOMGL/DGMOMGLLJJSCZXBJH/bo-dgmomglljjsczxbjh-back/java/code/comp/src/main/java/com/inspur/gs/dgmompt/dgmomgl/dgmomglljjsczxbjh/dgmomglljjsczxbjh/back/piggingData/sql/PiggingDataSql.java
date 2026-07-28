package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.MaterialAndSpe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.dto.PiggingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.SqlUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

import java.util.HashMap;


/**
 * @author LJ
 * @date 2025/5/16$
 * @see
 */
public class PiggingDataSql {
    public static final String getPartOrderDataSql =
            " FROM " +
                    " DGMOMPTDGMOMGLCLFSCGL  " +
                    "WHERE " +
                    " HASDELETED = '0'  " +
                    " AND MOMORDERSTATUS != '1'";
    public static final String insertTQSql = "INSERT INTO " +
            "DGMOMPTDGMOMGLLJJSCZXTQB (ID, " +
            " MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, " +
            "MOMDATASTATE, MOMJOBNUMBER, MOMLSABANDON, MOMPARTDRAWNO, MOMPARTORDERID, momHoldingTime, momTestPressure," +
            " momWaterTemperature, MOMPROJECTPLAN, VERSION, WORKSHOPLD,momPartDrawName,MOMWORKPRESSURE) " +
            "VALUES (?,  ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?,?,?)";

    public static final String insertTQMxSql = "INSERT INTO DGMOMPTDGMOMGLLJJSCZXTQMXB " +
            "(ID,  MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, " +
            "MOMDATASTATE, MOMDIAMETER, MOMDIAMETERBEND, MOMDIAMETERDOCK, MOMLSABANDON, MOMMIMDIAMETER, MOMPIPEBEND," +
            " MOMPIPEDOCK, MOMRESULT, PARENTID, WORKSHOPLD,momPipeNominalDn,momPipeNominalDw,momPipeNominalThick,momBendRadius,MomUUId,MomThreadHeight,momSelectBall)" +
            " VALUES (?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?,?,?,?,?,?)";
    public static final String getQueryTQMxSql = "SELECT DISTINCT-- 提取第一个数字（33.4）\n" +
            "REGEXP_SUBSTR( SUBSTR( nt.PLMGUIGE, 1, INSTR( nt.PLMGUIGE || ';', ';' ) - 1 ), '[0-9]+\\.?[0-9]*' ) AS momPipeNominalDw,\n" +
            "-- 提取第二个数字（7）\n" +
            "REGEXP_SUBSTR(\n" +
            "\tSUBSTR( nt.PLMGUIGE, 1, INSTR( nt.PLMGUIGE || ';', ';' ) - 1 ),\n" +
            "\t'[0-9]+\\.?[0-9]*',\n" +
            "\t1,\n" +
            "\t2 \n" +
            ") AS momPipeNominalThick,\n" +
            "'0' momBendRadius \n" +
            "FROM\n" +
            "\tDGMOMPTDGFGMCOMPONENT nt \n" +
            "WHERE\n" +
            "\tSSBJGUID = ( SELECT SSBJGUID FROM ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = ? ORDER BY SSBJBB DESC ) WHERE ROWNUM = 1 ) \n" +
            "\tAND LJLB = '管子' \n" +
            "UNION \n" +
            "SELECT DISTINCT\n" +
            "\tREGEXP_SUBSTR( SUBSTR( MOMSPECIFICATION, 1, INSTR( MOMSPECIFICATION || ';', ';' ) - 1 ), '[0-9]+\\.?[0-9]*' ) AS momPipeNominalDw,\n" +
            "-- 提取第二个数字（7）\n" +
            "REGEXP_SUBSTR( SUBSTR( MOMSPECIFICATION, 1, INSTR( MOMSPECIFICATION || ';', ';' ) - 1 ), '[0-9]+\\.?[0-9]*', 1, 2 ) AS momPipeNominalThick,\n" +
            "MOMBENDINGRADIUS momBendRadius \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXLLDWG \n" +
            "WHERE\n" +
            "\tMOMPARTDRAWINGNO = ?\n" +
            "UNION \n" +
            "\tSELECT DISTINCT\n" +
            "\tREGEXP_SUBSTR( SUBSTR( MOMSPECIFICATION, 1, INSTR( MOMSPECIFICATION || ';', ';' ) - 1 ), '[0-9]+\\.?[0-9]*' ) AS momPipeNominalDw,\n" +
            "-- 提取第二个数字（7）\n" +
            "REGEXP_SUBSTR( SUBSTR( MOMSPECIFICATION, 1, INSTR( MOMSPECIFICATION || ';', ';' ) - 1 ), '[0-9]+\\.?[0-9]*', 1, 2 ) AS momPipeNominalThick,\n" +
            "MOMISBENDING momBendRadius \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXLLDZDH \n" +
            "WHERE\n" +
            "\tMOMPARTDRAWINGNO = ?";
    public static final String queryTQSql = "SELECT " +
            " tq.ID, " +
            " tq.MOMJOBNUMBER, " +
            " tq.MOMPARTDRAWNO, " +
            " tq.momHoldingTime, " +
            " tq.momTestPressure," +
            " tq.momWorkPressure, " +
            " tq.momWaterTemperature, " +
            " tq.MOMPROJECTPLAN, " +
            " tq.WORKSHOPLD MOMWORKSHOPID," +
            " tq.momPartDrawName,tq.MOMPARTORDERID  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJSCZXTQB tq " +
            " left join  DGMOMPTDGMOMGLCLFSCGL sc on tq.MOMPARTORDERID=sc.id " +
            " WHERE " +
            " tq.MOMDATASTATE = '0' ";
    public static final String updateTQSql = "update DGMOMPTDGMOMGLLJJSCZXTQB set " +
            " momHoldingTime=?, momTestPressure=?,momWaterTemperature=?," +
            " MOMCREATEEDIT_LASTCHANGEDBY=?, " +
            " MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            "WHERE " +
            " ID = ? ";
    public static final String deletedTQMxSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXTQMXB set MOMDATASTATE='1' where PARENTID=? ";
    public static final String queryTQMxSql = "SELECT " +
            " ID, " +
            " MOMDIAMETER, " +
            " MOMDIAMETERBEND, " +
            " MOMDIAMETERDOCK, " +
            " MOMMIMDIAMETER, " +
            " MOMPIPEBEND, " +
            " MOMPIPEDOCK, " +
            " MOMRESULT,momSelectBall, " +
            " PARENTID " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJSCZXTQMXB  " +
            "WHERE " +
            " MOMDATASTATE = '0' " +
            " and MomUUId=?";
    public static final String queryMaterialSpeMxSql = "SELECT DISTINCT " +
            " MOMUUID, " +
            " momPipeNominalDn,momPipeNominalDw,momPipeNominalThick,momBendRadius,MomThreadHeight " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJSCZXTQMXB  " +
            "WHERE " +
            " MOMDATASTATE = '0' " +
            " and parentId=?";
    public static final String updateMXSql = " update DGMOMPTDGMOMGLLJJSCZXTQMXB set " +
            " MOMDIAMETER=?, " +
            " MOMDIAMETERBEND=?, " +
            " MOMDIAMETERDOCK=?, " +
            " MOMMIMDIAMETER=?, " +
            " MOMPIPEBEND=?, " +
            " MOMPIPEDOCK=?, " +
            " MOMRESULT=?, " +
            " MOMCREATEEDIT_LASTCHANGEDBY=?, " +
            " MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            " where id=?";
    public static final String getWorkPressureDataSql = "SELECT DISTINCT\n" +
            "\tWORKPRESSURE momWorkPressure,\n" +
            "\tWATERPRESSURE momTestPressure \n" +
            "FROM\n" +
            "\tDGMOMPTDGFGMCOMPONENT \n" +
            "WHERE\n" +
            "\tSSBJGUID = ( SELECT SSBJGUID FROM ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = ? ORDER BY SSBJBB DESC ) WHERE ROWNUM = 1 ) \n" +
            "\tAND WORKPRESSURE IS NOT NULL \n" +
            "\tAND WATERPRESSURE IS NOT NULL";

    public static String getPartOrderDataSql(PiggingDto dto) {
        String partOrderDataSql = PiggingDataSql.getPartOrderDataSql;
        if (ObjectUtil.isNotEmpty(dto))
            if ("0".equals(dto.getStatus())) {
                partOrderDataSql = "SELECT DISTINCT  MOMJOBNUMBER " + partOrderDataSql;
            } else {
                partOrderDataSql = "SELECT DISTINCT  ID,MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER MOMPARTDRAWNO,MOMPARTSDRAWINGNAME momPartDrawName,MOMPROJECTPLAN,MOMWORKSHOPLD MOMWORKSHOPID " + partOrderDataSql;
            }
        if (ObjectUtil.isNotEmpty(dto.getMomJobNumber()))
            partOrderDataSql += " AND MOMJOBNUMBER like '%" + dto.getMomJobNumber() + "%'";
        if (ObjectUtil.isNotEmpty(dto.getMomPartDrawNo()))
            partOrderDataSql += " AND MOMPARTSDRAWINGNUMBER like '%" + dto.getMomPartDrawNo() + "%'";
        return partOrderDataSql;
    }

    public static String getData(String sql, PiggingDto dto) {
        if (ObjectUtil.isNotEmpty(dto))
            if (ObjectUtil.isNotEmpty(dto.getMomJobNumber()))
                sql += " and tq.MOMJOBNUMBER Like '%" + dto.getMomJobNumber() + "%'";
        if (ObjectUtil.isNotEmpty(dto.getMomPartDrawNo()))
            sql += " and tq.MOMPARTDRAWNO Like '%" + dto.getMomPartDrawNo() + "%'";
        //项目日期筛选
        if (StringUtils.isNotEmpty(dto.getStarttime())) {
            sql += " and sc.MOMPLANYEAR = '" + dto.getStarttime() + "'";
        }
        if (StringUtils.isNotEmpty(dto.getEndtime())) {
            sql += " and sc.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn(dto.getEndtime()) + ") ";
        }
        return sql;
    }

    public static String deletedDataSql(String ids) {
        return "update  DGMOMPTDGMOMGLLJJSCZXTQB set momdatastate='1' WHERE ID IN (" + StringUtils.conversionDataForIn(ids) + ")";
    }

    public static String getSqlData(String sql,MaterialAndSpe spe) {
        HashMap<String, String> param = new HashMap<>();
        param.put("MOMJOBNUMBER", spe.getMomJobNumber());
        param.put("MOMPARTDRAWINGNO", spe.getMomPartNumber());
        param.put("MOMCOMPONENTDRAWINGNO", spe.getMomComponentNumber().substring(0, spe.getMomComponentNumber().length() - 2));
        return SqlUtils.getSaveSql(sql, param);
    }

    public static final String getSpeSql = "SELECT DISTINCT\n" +
            "\tMOMSPECIFICATION \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXLLDWG \n" +
            "WHERE\n" +
            "\tMOMJOBNUMBER = #{MOMJOBNUMBER} \n" +
            "\tAND MOMPARTDRAWINGNO = #{MOMPARTDRAWINGNO} \n" +
            "\tAND MOMCOMPONENTDRAWINGNO like #{MOMCOMPONENTDRAWINGNO}||'%'\n" +
            "\tAND MOMDATASTATE='0' UNION\n" +
            "SELECT DISTINCT\n" +
            "\tMOMSPECIFICATION \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXLLDBL \n" +
            "WHERE\n" +
            "\tMOMJOBNUMBER = #{MOMJOBNUMBER} \n" +
            "\tAND MOMPARTDRAWINGNO = #{MOMPARTDRAWINGNO} \n" +
            "\tAND MOMCOMPONENTDRAWINGNO like #{MOMCOMPONENTDRAWINGNO}||'%' \n" +
            "\tAND MOMDATASTATE='0' UNION\n" +
            "SELECT DISTINCT\n" +
            "\tMOMSPECIFICATION \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXLLDZDH \n" +
            "WHERE\n" +
            "\tMOMJOBNUMBER = #{MOMJOBNUMBER} \n" +
            "\tAND MOMPARTDRAWINGNO = #{MOMPARTDRAWINGNO} \n" +
            "\tAND MOMCOMPONENTDRAWINGNO like #{MOMCOMPONENTDRAWINGNO}||'%'\n" +
            "\tAND MOMDATASTATE='0'";
    public static final String getMomBendingRadiusSql=  "SELECT DISTINCT\n" +
            "\tMomBendingRadius \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXLLDWG \n" +
            "WHERE\n" +
            "\tMOMJOBNUMBER = #{MOMJOBNUMBER} \n" +
            "\tAND MOMPARTDRAWINGNO = #{MOMPARTDRAWINGNO} \n" +
            "\tAND MOMCOMPONENTDRAWINGNO like #{MOMCOMPONENTDRAWINGNO}||'%' \n" +
            "\tAND MOMDATASTATE='0' \n" ;
}