package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.sql;

public class ContractSql {

    public static StringBuilder queryPersonSql() {
        StringBuilder sql = new StringBuilder(" select qz.ID,qz.userId,qz.displayName,qz.idCardType,qz.idCardNum,qz.type,qz.phone,qz.account,qz.esignature,qz.WORKSHOPID,qz.MOMDATASTATE,qz.MOMLSABANDON," +
                "qz.MOMCREATEEDIT_CREATEDBY as momcreateeditCreatedby," +
                "to_char( qz.MOMCREATEEDIT_CREATEDON, 'yyyy-MM-dd hh24:mi:ss' ) momcreateeditCreatedon,qz.authType,qz.authResult,qz.inviteUserId,gc.enterpriseId " +
                " from DGMOMPTDGMOMGLLXQZYH qz left join DGMOMPTGCJMSYMGCGL gc on qz.enterpriseId = gc.enterpriseId where 1=1 ");
        return sql;
    }

    public static StringBuilder queryPersonCountSql() {
        StringBuilder sql = new StringBuilder(" select count(*) from DGMOMPTDGMOMGLLXQZYH where 1=1 ");
        return sql;
    }

    public static StringBuilder queryPersonByConditionSql() {
        StringBuilder sql = new StringBuilder(" select ID,userId,displayName,idCardType,idCardNum,type,phone,account,esignature,WORKSHOPID,AUTHTYPE,AUTHRESULT,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON " +
                " from DGMOMPTDGMOMGLLXQZYH where 1=1 ");
        return sql;
    }

    public static StringBuilder saveUser() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXQZYH" +
                "(ID,VERSION,userId,displayName,idCardType,idCardNum,type,phone,account,esignature,WORKSHOPID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateUser() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXQZYH set displayName=?,idCardNum=?,phone=?,account=?,esignature=? where userId = ?");
        return updateSql;
    }

    public static StringBuilder updateAuthInfo() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXQZYH set AUTHTYPE=?,AUTHRESULT=? where userId = ?");
        return updateSql;
    }

    public static StringBuilder updateFactoryEnterpriseInfo() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set UNITCODE=?,REGISTEREDNO=?,LEGALPERSONNAME=?,LEGALIDCARDNUM=?,LEGALPHONE=?,SOCIALCODE=?,ELECTRONICSEAL=?,ENTERPRISEID = ? where ID = ?");
        return updateSql;
    }

    public static StringBuilder updateFactoryByEnterpriseId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set UNITCODE=?,REGISTEREDNO=?,LEGALPERSONNAME=?,LEGALIDCARDNUM=?,LEGALPHONE=?,SOCIALCODE=?,ELECTRONICSEAL=? where ENTERPRISEID = ?");
        return updateSql;
    }

    public static StringBuilder updateFactoryAuthInfo() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set AUTHTYPE=?,AUTHRESULT=?,INTENTIONID=? where ENTERPRISEID = ?");
        return updateSql;
    }

    public static StringBuilder updateFactoryLegalUserId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set LEGALUSERID=? where ENTERPRISEID = ?");
        return updateSql;
    }

    public static StringBuilder queryFactoryByEnterpriseId() {
        StringBuilder sql = new StringBuilder(" select ID,UNITCODE,REGISTEREDNO,LEGALPERSONNAME,LEGALIDCARDNUM,LEGALPHONE,ENTERPRISEID,SOCIALCODE,ELECTRONICSEAL,AUTHTYPE,AUTHRESULT " +
                " from DGMOMPTGCJMSYMGCGL where 1=1 ");
        return sql;
    }

    public static StringBuilder queryEnterpriseListSql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMFACTORYCODE,MOMFACTORYNAME_CHS as momFactoryNameChs,AUTHRESULT,SOCIALCODE,ELECTRONICSEAL,LEGALPERSONNAME,LEGALIDCARDNUM,LEGALPHONE,ENTERPRISEID,AUTHTYPE " +
                " from DGMOMPTGCJMSYMGCGL where ENTERPRISEID is not null ");
        return sql;
    }

    public static StringBuilder queryEnterpriseCountSql() {
        StringBuilder sql = new StringBuilder(" select count(*) from DGMOMPTGCJMSYMGCGL where ENTERPRISEID is not null ");
        return sql;
    }

    public static StringBuilder updateUserEnterpriseInfo() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXQZYH set INVITEUSERID=?,ENTERPRISEID=? where USERID = ?");
        return updateSql;
    }

    public static StringBuilder updateUserEnterpriseId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXQZYH set ENTERPRISEID=? where USERID = ?");
        return updateSql;
    }

    public static StringBuilder updateContractInfoByApproveId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXJSSPB set CONTRACTID=?, CREATERESPONSE=? where ID = ?");
        return updateSql;
    }

    public static StringBuilder updateSignerIdsByApproveId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXJSSPB set SIGNERID=?, SIGNERRESPONSE=? where ID = ?");
        return updateSql;
    }

    public static StringBuilder queryApproveInfoById() {
        StringBuilder sql = new StringBuilder(" select CONTRACTID,CREATERESPONSE,SIGNERSPARAM,SIGNERS from DGMOMPTDGMOMGLLXJSSPB where ID = ? ");
        return sql;
    }

    public static StringBuilder updateFactoryCertId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set CERTID=? where ENTERPRISEID = ?");
        return updateSql;
    }

    public static StringBuilder updateSignersByApproveId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTDGMOMGLLXJSSPB set SIGNERSPARAM=?,SIGNERS=? where ID = ?");
        return updateSql;
    }

    public static StringBuilder updateSealIdByEnterpriseId() {
        StringBuilder updateSql = new StringBuilder(" update DGMOMPTGCJMSYMGCGL set MOMBY1=? where ENTERPRISEID = ?");
        return updateSql;
    }

    public static StringBuilder queryApproveDetailByParentId() {
        StringBuilder sql = new StringBuilder(" select ID,FACTORYID from DGMOMPTDGMOMGLLXJSSPMXB where PARENTID = ? and MOMDATASTATE = '0' and rownum = 1");
        return sql;
    }
}
