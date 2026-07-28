package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.sql;

public class QualityCertificateSql {
    public static StringBuilder queryQualityCertificateSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMPARTORDERPLANID,MOMPROJECTNAME,MOMJOBNUMBER,MOMPARTDRAWINGNO,MOMPARTDRAWINGNAME,MOMCOMPONENTDRAWINGNO," +
                "MOMITEM,MOMISGENERATEFILE,MOMGENERATOR,to_char( MOMGENERATIONTIME, 'yyyy-MM-dd hh24:mi:ss' ) MOMGENERATIONTIME," +
                "MOMFILEID,MOMFINALUSER,MOMORDERINGUNIT,MOMSERIALNUMBER from DGMOMPTDGMOMGLLXZLZMS " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryCountSql() {
        StringBuilder sql = new StringBuilder("select COUNT(1) from DGMOMPTDGMOMGLLXZLZMS " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder addQualityCertificateSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXZLZMS" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMPARTORDERPLANID,MOMPROJECTNAME,MOMJOBNUMBER,MOMPARTDRAWINGNO,MOMPARTDRAWINGNAME,MOMCOMPONENTDRAWINGNO,MOMITEM," +
                "MOMISGENERATEFILE,MOMGENERATOR,MOMGENERATIONTIME,MOMFILEID,MOMFINALUSER,MOMORDERINGUNIT,MOMSERIALNUMBER) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateQualityCertificateSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXZLZMS set MOMISGENERATEFILE = ?,MOMGENERATOR = ?,MOMGENERATIONTIME= ?,MOMFILEID= ? where ID = ? ");
        return sql;
    }

    public static StringBuilder addQualityCertificateApprovalSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXZLZMSSP" +
                "(ID,VERSION,MOMPARTORDERPLANID,MOMPROJECTNAME,MOMJOBNUMBER,MOMPARTDRAWINGNO,MOMPARTDRAWINGNAME,QualityCertificateId) " +
                "values (?,?,?,?,?,?,?,?) ");
        return sql;
    }
}
