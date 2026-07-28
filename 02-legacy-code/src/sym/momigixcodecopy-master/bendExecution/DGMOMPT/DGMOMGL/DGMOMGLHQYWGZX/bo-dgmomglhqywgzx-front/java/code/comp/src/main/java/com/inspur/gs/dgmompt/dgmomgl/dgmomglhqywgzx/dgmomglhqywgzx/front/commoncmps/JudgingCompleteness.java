package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commoncmps;

import com.inspur.edp.dxc.spi.components.BaseCustomValidateComponent;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commoncmps.vo.JudgingCompletenessVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.JDBCUtils;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

/**
 * 材料齐套表数据写入
 */
@Slf4j
public class JudgingCompleteness extends BaseCustomValidateComponent {
    JDBCUtils jdbcutils = new JDBCUtils();

    public void JudgingCompleteness() throws SQLException {
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = getMainListSql();
            List<JudgingCompletenessVo> list = jdbcutils.getForList(conn, JudgingCompletenessVo.class, mainSql);
            for (JudgingCompletenessVo e : list) {
                String childSql = getQTDataByBjIdAndCodeSql(e.getPARTORDERPLANID(), e.getMRLCODE());
                List<JudgingCompletenessVo> result = jdbcutils.getForList(conn, JudgingCompletenessVo.class, childSql);
                //齐套表已经存在此数据
                if (result.size() > 0) {
                    String sql = getNumberSql(result.get(0));
                    List<JudgingCompletenessVo> number = jdbcutils.getForList(conn, JudgingCompletenessVo.class, sql);
                    log.error("================================根据部件id和材料编码查询WMS库存和领料量==============================\t" + e.getPARTORDERPLANID() + "====" + e.getMRLCODE());
                    String update = " UPDATE DGMOMPTDGMOMGLCLFYCLQT SET  " +
                            " MOMWMSINSTOCK = '" + number.get(0).getMOMWMSINSTOCK()  + "',  " +
                            " MOMPICKINGQUANTITY = '" + number.get(1).getMOMWMSINSTOCK()  + "'  " +
                            "  WHERE ID = '" + result.get(0).getID() + "' ";
                    jdbcutils.update(conn, update);
                    log.error("================================更新齐套WMS库存和领料量==============================\t" + e.getPARTORDERPLANID() + "====" + e.getMRLCODE());
                } else {
                    e.setID(UUID.randomUUID().toString());
                    String updateSql = getUpdateSql(e);
                    int count = jdbcutils.update(conn, updateSql);
                    if (count != 1) {
                        throw new Exception("新增数据失败");
                    }
                    String sql = getNumberSql(e);
                    List<JudgingCompletenessVo> number = jdbcutils.getForList(conn, JudgingCompletenessVo.class, sql);
                    log.error("================================根据部件id和材料编码查询WMS库存和领料量==============================" + e.getPARTORDERPLANID() + "====" + e.getMRLCODE());
                    String update = " UPDATE DGMOMPTDGMOMGLCLFYCLQT SET  " +
                            " MOMWMSINSTOCK = '" + number.get(0).getMOMWMSINSTOCK()  + "',  " +
                            " MOMPICKINGQUANTITY = '" + number.get(1).getMOMWMSINSTOCK()  + "'  " +
                            "  WHERE ID = '" + e.getID() + "' ";
                    jdbcutils.update(conn, update);
                }
            }
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            jdbcutils.dataRollback(conn);
        } finally {
            conn.close();
        }
    }

    public String getNumberSql(JudgingCompletenessVo judgingCompletenessVo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                "       NVL(TO_CHAR(SUM(FQTY)),'0') MOMWMSINSTOCK  " +
                " FROM  " +
                "     MOM_MATERIAL_INVENTORY_INFO  " +
                " WHERE PARTPLANID = '" + judgingCompletenessVo.getPARTORDERPLANID() + "' AND FITEMNO = '" + judgingCompletenessVo.getMRLCODE() + "'  " +
                " UNION ALL  " +
                " SELECT  " +
                "    NVL(TO_CHAR(SUM(MENGE)),'0') MOMPICKINGQUANTITY  " +
                " FROM MOM_ISSUE_MATERIAL_DETAIL  " +
                " where PARTPLANID = '" + judgingCompletenessVo.getPARTORDERPLANID() + "' AND MATNR = '" + judgingCompletenessVo.getMRLCODE() + "' ");
        return sb.toString();
    }

    public String getUpdateSql(JudgingCompletenessVo e) {
        StringBuilder sb = new StringBuilder();
        sb.append(" INSERT INTO DGMOMPTDGMOMGLCLFYCLQT (ID, " +
                "MRLCODE, " +
                "MOMMATERIAL, " +
                "MOMMRL, " +
                "MOMSPECIFICATION, " +
                "MOMUNIT, " +
                "MOMRATEDCONSUMPTION, " +
                "PARTORDERPLANID " +
                ") VALUES ( '" + e.getID() + "','" + e.getMRLCODE() + "','" + e.getMOMMATERIAL() + "'," +
                " '" + e.getMOMMRL() + "','" + e.getMOMSPECIFICATION() + "','" + e.getMOMUNIT() + "'," +
                " '" + e.getMOMSPECIFICATION() + "','" + e.getPARTORDERPLANID() + "')  ");
        return sb.toString();
    }

    public String getQTDataByBjIdAndCodeSql(String partorderplanid, String mrlcode) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID, " +
                " PARTORDERPLANID, " +
                " MRLCODE  " +
                "FROM " +
                " DGMOMPTDGMOMGLCLFYCLQT  " +
                "WHERE " +
                " PARTORDERPLANID = '" + partorderplanid + "' " +
                " AND MRLCODE = '" + mrlcode + "' ");
        return sb.toString();
    }

    public String getMainListSql() {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " x.MOMMRLCODE MRLCODE, " +
                " x.MOMMRLNAME MOMMATERIAL, " +
                " x.MOMMRLRAW MOMMRL, " +
                " x.MOMMRLSPEC MOMSPECIFICATION, " +
                " x.MOMLON MOMUNIT, " +
                " TO_CHAR ( x.MOMQUOTA1 ) MOMRATEDCONSUMPTION, " +
                " y.ID PARTORDERPLANID " +
                " FROM " +
                " DGMOMPTDGMOMGLFGMMATERSUM x, " +
                " DGMOMPTDGMOMGLCLFSCGL y  " +
                " WHERE " +
                " SSBJID = SSBJGUID ");
        return sb.toString();
    }

}