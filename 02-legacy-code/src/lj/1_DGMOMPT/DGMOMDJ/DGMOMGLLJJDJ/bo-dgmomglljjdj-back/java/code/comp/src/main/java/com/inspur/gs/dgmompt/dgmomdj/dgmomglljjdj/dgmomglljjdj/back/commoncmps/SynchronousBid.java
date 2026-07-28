package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.commoncmps;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.val;

import java.util.List;

public class SynchronousBid {
    public void synchronousBid() {
        String DGMOMGLLJJSCZXBSPZ = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.DGMOMGLLJJSCZXBSPZ";
        String DGMOMGLXMBSJSB = "com.inspurgs.dgmomptdgmomgldgmomglljjwglplgl.dgmomglljjwlglplgl.back.DGMOMGLXMBSJSB";
        String queryData = "SELECT DISTINCT\n" +
                "\tRFQCODE \n" +
                "FROM\n" +
                "\tDGMOMPTDGMOMGLXMBSJSB sb\n" +
                "WHERE\n" +
                " NOT EXISTS (SELECT 1 FROM DGMOMPTDGMOMGLLJJSCZXBSPZ pz WHERE pz.MOMBIDNUMBER=sb.RFQCODE)";
        String queryManufacturerSql="select DISTINCT suppliername from DGMOMPTDGMOMGLXMBSJSB where RFQCODE='%s'";

        System.out.print("开始同步标书配置");
        // 创建 session
        IBefSessionManager sessionManager = SpringBeanUtils.getBean(IBefSessionManager.class);
        sessionManager.createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IBqlExecuter bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
            List<DynamicResultRow> statement = bqlExecuter.executeSelectStatement(queryData);
//            for (DynamicResultRow dynamicResultRow : statement) {
//                IEntityData mainData = pzLcp.retrieveDefault();
//                ModifyChangeDetail changeDetail=new ModifyChangeDetail(mainData.getID());
//                ModifyChangeDetail childChangeDetail=new ModifyChangeDetail(mainData.getID());
//
//                changeDetail.getPropertyChanges().put("MOMBIDNUMBER", dynamicResultRow.get("RFQCODE"));
//                List<DynamicResultRow> manufacturers = bqlExecuter.executeSelectStatement(queryData);
//                for (DynamicResultRow dynamicResultRow1 : manufacturers) {
//                    childChangeDetail.getPropertyChanges().put("MomManufacturer", dynamicResultRow1.get("suppliername"));
//                    changeDetail.addChildChangeSet("DGMOMPTDGMOMGLLJJSCZXBSMX", childChangeDetail);
//                }
//                pzLcp.modify(changeDetail);
//            }
//            pzLcp.save();
            System.out.print(statement);
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
        } finally {
            // 关闭 session
            sessionManager.closeCurrentSession();
        }

    }
}