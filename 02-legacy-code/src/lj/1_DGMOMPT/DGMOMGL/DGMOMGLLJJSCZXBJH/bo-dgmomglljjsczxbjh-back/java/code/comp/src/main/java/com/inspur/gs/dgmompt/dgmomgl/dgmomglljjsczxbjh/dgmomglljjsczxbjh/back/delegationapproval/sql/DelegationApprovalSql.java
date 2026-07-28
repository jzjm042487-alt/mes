package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationapproval.sql;

import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/29$
 * @see
 */
@Slf4j
public class DelegationApprovalSql {
    public static final String queryTypeSql="select MOMTYPE from  DGMOMPTDGMOMGLLJWTXFSP where id = ?";
    public static final String queryDetailTaskIdSql="select MOMTASKID from  DGMOMPTDGMOMGLLJWTXFSPMX where PARENTID = ? and MOMDATASTATE ='0'";
    public static final String updateQcTaskStatusSql=" update DGMOMPTWELDQCTASK set DELEGATEISSUE='0',DELEGATEPLAN='0' where id = ? ";
}
