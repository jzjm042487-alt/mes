package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.spectrumInspect.sql;

/**
 * @author LJ
 * @date 2025/2/19$
 * @see
 */
public class SpectrumInspectSql {
    public static final String selectSpectrumInspectDataSql="SELECT " +
            " ID, " +
            " MOMCHECKNO, " +
            " MOMCOMPDRAWNO, " +
            " MOMCOMPDRAWNOP, " +
            " MOMCOMPID, " +
            " MOMCOMPORDERID, " +
            " MOMCOMPORDERPID, " +
            " MOMDATASTATE, " +
            " MOMJOBNUMBER, " +
            " MOMMATERIAL, " +
            " to_Number(MOMNUMBER) MOMNUMBER, " +
            " MOMPARTDRAWNO, " +
            " MOMCOMPNAME, " +
            " MOMPROCESSNUMBER, " +
            " MOMSPECIFICATION " +
            "FROM " +
            " DGMOMPTDGMOMGLLJSCZXZJLGB  " +
            "WHERE " +
            " MOMDATASTATE = 0 " +
//            " and MOMMATERIAL IN ( SELECT MOMMATERIALQUALITY FROM DGMOMPTDGMOMGLHQYCZGL WHERE MOMMATERIALTYPE = 0 AND MOMWORKSHOP = '27c506db-db09-4e6d-a44e-02eaa9eb41e6' )  " +
            " AND MOMJOBNUMBER=? and MOMPARTDRAWNO=?" +
            " order by " +
            " to_number( REPLACE ( MOMPROCESSNUMBER, '#', '' ) ) ";
    public static final String selectDataSql = "SELECT " +
            " t.jh MOMCOMPDRAWNOP, " +
            " t.JOBNUMBER MOMJOBNUMBER, " +
            " t.PARTSDRAWINGNUMBER MOMPARTDRAWNO, " +
            " t.DRAWING MOMCOMPDRAWNO, " +
            " t.MRL MOMMATERIAL, " +
            " t.PLMNAME MOMCOMPNAME, " +
            " t.gg MOMSPECIFICATION, " +
            " t.MOMCODENUMBER MOMPROCESSNUMBER, " +
            " t.id MOMCOMPORDERID, " +
            " t.COMPONENTORDERPID MOMCOMPORDERPID, " +
            " t.COMPONENTGID MOMCOMPID, " +
            " sum( t.sl ) MOMNUMBER  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " a.DRAWING jh, " +
            " a.JOBNUMBER, " +
            " a.PARTSDRAWINGNUMBER, " +
            " a.COMPONENTDRAWINGNUMBER, " +
            " b.DRAWING, " +
            " b.MRL, " +
            " CASE " +
            "  WHEN CREATEID='一体化平台' THEN " +
            " b.COMPNAME " +
            " else b.plmname end as plmname," +
            " a.id, " +
            " a.COMPONENTORDERPID, " +
            " a.COMPONENTGID, " +
            " CASE " +
            "  WHEN INSTR(b.PLMGUIGE, ';') > 0 THEN " +
            "  SUBSTR(b.PLMGUIGE, 1, INSTR(b.PLMGUIGE, ';') - 1) " +
            "  ELSE " +
            "  b.PLMGUIGE " +
            "  END AS gg, " +
            " b.QTY / a.QTY sl, " +
            " c.MOMCODENUMBER  " +
            " FROM " +
            " ( " +
            " SELECT " +
            "  com.DRAWING, " +
            "  com.SEQNO, " +
            "  com.SSBJGUID, " +
            "  com.QTY, " +
            "  co.id, " +
            "  co.COMPONENTORDERPID, " +
            "  co.COMPONENTGID, " +
            "  co.JOBNUMBER, " +
            "  co.PARTSDRAWINGNUMBER, " +
            "  co.COMPONENTDRAWINGNUMBER  " +
            " FROM " +
            "  DGMOMPTDGFGMCOMPONENT com, " +
            "  DGMOMPTCOMPONENTORDER co  " +
            " WHERE " +
            "  1 = 1  " +
            "  AND com.id = co.COMPONENTGID  " +
            "  AND co.JOBNUMBER = ?  " +
            "  AND co.PARTSDRAWINGNUMBER = ?  " +
            "  AND co.LEVELCODE = 2  " +
            "  AND co.COMPONENTDRAWINGNUMBER LIKE '%-0'  " +
            " ) a " +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT b ON a.SSBJGUID = b.SSBJGUID  " +
            " AND instr( b.SEQNO, a.SEQNO || '/' ) > 0 " +
            " LEFT JOIN ( " +
            " SELECT " +
            "  a.id, " +
            "  a.momJOBNUMBER, " +
            "  a.MOMPARTSDRAWINGNUMBER, " +
            "  b.MOMDRAWING, " +
            "  b.MOMCODENUMBER  " +
            " FROM " +
            "  DGMOMPTDGMOMGLHQYSCZXBHBZ a " +
            "  LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX b ON a.id = b.parentid  " +
            "  AND b.MOMDATASTATE = 0  " +
            " where b.MOMCODENUMBER not like '%-%' " +
            " ) c ON a.JOBNUMBER = c.MOMJOBNUMBER  " +
            " AND c.MOMPARTSDRAWINGNUMBER = a.PARTSDRAWINGNUMBER  " +
            " AND c.MOMDRAWING = a.COMPONENTDRAWINGNUMBER  " +
            " WHERE " +
            " 1 = 1  " +
            " ) t  " +
            "GROUP BY " +
            " t.jh, " +
            " t.JOBNUMBER, " +
            " t.PARTSDRAWINGNUMBER, " +
            " t.DRAWING, " +
            " t.MRL, " +
            " t.PLMNAME, " +
            " t.gg, " +
            " t.MOMCODENUMBER, " +
            " t.id, " +
            " t.COMPONENTORDERPID, " +
            " t.COMPONENTGID " +
            "  " +
            "ORDER BY " +
            " to_number( REPLACE ( t.MOMCODENUMBER, '#', '' ) )";
    public static final String queryExistSql = " select count(*) from DGMOMPTDGMOMGLLJSCZXZJLGB where momjobnumber = ? and mompartdrawno = ? and momdatastate=0";
    public static final String insertDataToZJLGBSql = "INSERT INTO DGMOMPTDGMOMGLLJSCZXZJLGB ( " +
            " ID, " +
            " MOMCHECKNO, " +
            " MOMCOMPDRAWNO, " +
            " MOMCOMPDRAWNOP, " +
            " MOMCOMPID, " +
            " MOMCOMPNAME, " +
            " MOMCOMPORDERID, " +
            " MOMCOMPORDERPID, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " MOMJOBNUMBER, " +
            " MOMMATERIAL, " +
            " MOMNUMBER, " +
            " MOMPARTDRAWNO, " +
            " MOMPARTNAME, " +
            " MOMPROCESSNUMBER, " +
            " MOMSPECIFICATION, " +
            " VERSION, " +
            " WORKSHOPLD  " +
            " ) " +
            "VALUES " +
            " ( ?, ?, ?,  ?,?, ?,  ?, ?,  ?, ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?, ?,  ?, ?, ? )";

    public static final String updateDataToZJLGBSql = "UPDATE DGMOMPTDGMOMGLLJSCZXZJLGB SET " +
            " MOMMATERIAL=?, " +
            " MOMSPECIFICATION=?, " +
            " MOMNUMBER=?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=? where id=?";
}
