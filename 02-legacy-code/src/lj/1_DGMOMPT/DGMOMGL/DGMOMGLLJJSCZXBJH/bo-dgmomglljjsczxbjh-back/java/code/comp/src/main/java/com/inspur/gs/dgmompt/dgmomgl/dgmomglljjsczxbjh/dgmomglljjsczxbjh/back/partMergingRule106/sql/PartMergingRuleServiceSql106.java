package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.sql;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class PartMergingRuleServiceSql106 {

    public static final String queryDataSql = "select id,MomRuleName,MomNotes,MOMDATASTATE,MOMCREATEEDIT_CREATEDBY,to_char(MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') MOMCREATEEDIT_CREATEDON,momCreateEdit_lastChangedBy,to_char(momCreateEdit_lastChangedOn,'YYYY-MM-DD HH24:MI:SS.FF') momCreateEdit_lastChangedOn from DGMOMPTDGMOMGLLJBJHBGZ106 where momdatastate='0' ";
    public static final String queryDataDetailSql = "select * from DGMOMPTDGMOMGLLJBJHBGZMX106 where momdatastate='0' and parentid=?";
    public static final String updateDataSql = "update DGMOMPTDGMOMGLLJBJHBGZ106 set MomRuleName=?,MomNotes=?,momCreateEdit_lastChangedBy=?,momCreateEdit_lastChangedOn=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? ";
    public static final String updateDetailDataSql = "update DGMOMPTDGMOMGLLJBJHBGZMX106 set MomPartDrawNo=? where id=? ";
    public static final String insertDataSql = "insert into DGMOMPTDGMOMGLLJBJHBGZ106 (" +
            "id,MomRuleName,MomNotes,MOMDATASTATE,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON" +
            ") values (?,?,?,'0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))";
    public static final String insertDetailDataSql = "insert into DGMOMPTDGMOMGLLJBJHBGZMX106 (" +
            "id,MomPartDrawNo,ParentID,momdatastate" +
            ") values (?,?,?,'0')";
    public static final String deleteDataSql = "update DGMOMPTDGMOMGLLJBJHBGZ106 set momdatastate='1' where id=? ";
    public static final String deleteDetailDataSql = "update DGMOMPTDGMOMGLLJBJHBGZMX106 set momdatastate='1' where id=? ";
    public static final String deleteDetailDataByParentIdSql = "update DGMOMPTDGMOMGLLJBJHBGZMX106 set momdatastate='1' where parentid=? ";
    public static final String isExitDataSql = "select count(1) from DGMOMPTDGMOMGLLJBJHBGZ106 where MomRuleName=? and momdatastate='0'";
    public static final String isExitDetailDataSql = "select count(1) from DGMOMPTDGMOMGLLJBJHBGZMX106 where MomPartDrawNo=? and momdatastate='0'";


    public static final String querySCGLDataSql = "SELECT MOMJOBNUMBER momJobNumber,MOMPARTSDRAWINGNUMBER momPartDrawNo FROM DGMOMPTDGMOMGLCLFSCGL WHERE HASDELETED='0' AND ID=?";
    //删除部件订单数据
    public static final String updateSCGLDataSql = "UPDATE DGMOMPTDGMOMGLCLFSCGL SET HASDELETED='1' WHERE ID=?" ;
    //删除排料记录表数据
    public static final String updatePLJLBDataSql = "UPDATE DGMOMPTMOMGLLJWLGLPLJLB set MOMDATASTATE='1' WHERE INSTR(MOMPRODUCTIONORDERID, ?)>0";
    //删除拼法表数据
    public static final String updatePFBDataSql = "UPDATE DGMOMPTDGMOMGLLXWLGLLJPFB set MOMDATASTATE='1' WHERE MOMPARTORDERPLANID=?";
    //删除零件订单数据
    public static final String updateCOMPDataSql = "UPDATE DGMOMPTCOMPONENTORDER SET HASDELETED='1' WHERE PARTORDERPLANID=?";
    //删除派工单数据
    public static final String updateDISDataSql = "UPDATE DGMOMPTDISPATCHORDER SET HASDELETED='1' WHERE PARTORDERPLANID=?";
    //删除料单数据表数据
    public static final String updateSJBDataSql =  "UPDATE DGMOMPTDGMOMGLLJJWLGLLDSJB SET MOMDATASTATE='1' WHERE MOMJOBNUMBER=? AND MOMPARTDRAWNO=?";
    //删除焊缝表数据
    public static final String updateHFBDataSql =  "UPDATE DGMOMPTDGMOMGLLXHFB SET MOMDATASTATE='1' WHERE MOMPARTORDERPLANID=?";
    //删除焊缝探伤表数据
    public static final String updateQCTASKDataSql =   "DELETE DGMOMPTWELDQCTASK WHERE PARTORDERID=?";
    //删除订单分批表数据
    public static final String updateBATDataSql =   "UPDATE DGMOMPTCOMPONENTBATCHORDER SET HASDELETED='1' WHERE PARTORDERPLANID=?";
    //删除排料原材料表数据
    public static final String updateYCLBDataSql =   "UPDATE DGMOMPTMOMGLLJWLGLPLYCLB set MOMDATASTATE='1' WHERE MOMPLJLBID=(SELECT id FROM DGMOMPTMOMGLLJWLGLPLJLB WHERE INSTR(MOMPRODUCTIONORDERID, ?)>0 ) ";

}
