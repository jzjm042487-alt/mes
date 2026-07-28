package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomglljplgl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.OutSourcingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.OutSourcingSettlementDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl.MaterialMangementServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.*;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class SyncSettlementDetail {
    public void syncSettlementDetail() {
        long timestamp = new Date().getTime() / 1000L;

        System.out.println("结算======" + new Date().getTime());
        Connection conn = null;
        try {
            conn= JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询收货数量以及结算明细
            String querySql =  "select ID,NVL(RECEIPTNUM,0) RECEIPTNUM,NVL(SETTLEMENTNUM,0) SETTLEMENTNUM from DGMOMPTOUTSOURCINGDETAIL where NVL(RECEIPTNUM,0) > NVL(SETTLEMENTNUM,0) ";
            List<OutSourcingDetail> detailList = JDBCUtils.getForList(conn,OutSourcingDetail.class,querySql);
            if(StringUtil.isNotEmpty(detailList) && detailList.size() > 0){

                for(OutSourcingDetail detail:detailList){
                    //查询对应的结算数据
                    StringBuilder queryJsmxSql = new StringBuilder("select sum(INITIATEDSETTLEMENTNUMBER) from DGMOMPTDGMOMGLLXWXWWJSMX where MOMDATASTATE = '0' ");
                    queryJsmxSql.append(" and MOMSETTLEMENTSTATUS = '0' ");
                    queryJsmxSql.append(" and OUTSOURINGPLANDETAILID = '" + detail.getId() + "'");
                    BigDecimal initiatedsettlementnumber = JDBCUtils.getValue(conn,queryJsmxSql.toString());
                    if(StringUtil.isEmpty(initiatedsettlementnumber) || initiatedsettlementnumber.compareTo(BigDecimal.ZERO) == 0){
                        continue;
                    }
                    //查询已结算和结算中的数量
                    StringBuilder queryJsmxSql2 = new StringBuilder("select sum(INITIATEDSETTLEMENTNUMBER) from DGMOMPTDGMOMGLLXWXWWJSMX where MOMDATASTATE = '0' ");
                    queryJsmxSql2.append(" and MOMSETTLEMENTSTATUS in ('1','2','5') ");
                    queryJsmxSql2.append(" and OUTSOURINGPLANDETAILID = '" + detail.getId() + "'");
                    BigDecimal settlementnumber = JDBCUtils.getValue(conn,queryJsmxSql2.toString());
                    if(StringUtil.isEmpty(settlementnumber)){
                        settlementnumber = BigDecimal.ZERO;
                    }
//                    BigDecimal unsettlednumber = detail.getReceiptnum().subtract(initiatedsettlementnumber);
                    BigDecimal unsettlednumber = detail.getReceiptnum().subtract(settlementnumber);
                    if(unsettlednumber.compareTo(BigDecimal.ZERO) >0){
                        MaterialMangementServiceImpl materialMangementService=new MaterialMangementServiceImpl();
                        OutSourcingSettlementDetail param = new OutSourcingSettlementDetail();
                        param.setOutsouringplandetailid(detail.getId());
                        param.setReceiptnum(unsettlednumber);
                        //解析排料结果存入数据库
                        materialMangementService.updateSettlementDetail(param);
                    }
                }

            }
        }catch (Exception e) {
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            e.printStackTrace();
            throw new RuntimeException(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }
}
