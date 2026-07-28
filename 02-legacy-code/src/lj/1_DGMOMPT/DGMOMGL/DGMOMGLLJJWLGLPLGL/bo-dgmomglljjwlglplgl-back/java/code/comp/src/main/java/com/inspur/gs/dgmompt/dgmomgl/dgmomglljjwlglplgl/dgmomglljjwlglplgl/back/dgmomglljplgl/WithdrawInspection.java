package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomglljplgl;

import cn.hutool.core.date.DateUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomLxProblemDisasm;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.MomProductionOrderIds;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Order;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl.MaterialMangementServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JSONUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.ProblemDisasmVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.UserData;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class WithdrawInspection {
    public void withdrawInspection() {

        long timestamp = new Date().getTime() / 1000L;

        System.out.println(new Date().getTime());
        Connection conn = null;
        try {
            conn= JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 获取当前时间
            Calendar calendar = Calendar.getInstance();
            Date now = calendar.getTime();

            // 计算前两天的时间
            calendar.add(Calendar.DAY_OF_MONTH, -2);
            Date twoDaysAgo = calendar.getTime();
            calendar.add(Calendar.DAY_OF_MONTH, -5);
            Date sevenDaysAgo = calendar.getTime();
            String workShopId106 = "3192aa47-9441-44ad-b494-87a3d17d3c9a";
            String workShopId104 = "a25ba54e-3a09-479b-aaff-d6b4181bce86";

            // 格式化输出
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            System.out.println("当前时间: " + sdf.format(now));
            System.out.println("前两天时间: " + sdf.format(twoDaysAgo) + " 前七天时间: " + sdf.format(sevenDaysAgo));
            //查询已报检状态但是还未报检完成且超过报检时间两天的数据
            StringBuilder querySql = new StringBuilder("select dd.id as detailid from DGMOMPTDISPATCHORDER dor LEFT JOIN DGMOMPTDISPATCHORDERDETAIL dd on dd.DISPATCHORDERID = dor.id ");
            querySql.append(" where (dd.qcTaskStatus = 0 or dd.qcTaskStatus is null) and dd.HASDELETED='0' and dor.HASDELETED='0' and dd.REPORTSTATUS = '3' ");
            querySql.append(" and ((TO_CHAR(dd.INSPECTIONDATE, 'YYYY-MM-DD HH24:MI:SS') <= '" + sdf.format(twoDaysAgo) + "' and dor.MOMWORKSHOPLD = '" + workShopId104 + "') " +
                    "or (TO_CHAR(dd.INSPECTIONDATE, 'YYYY-MM-DD HH24:MI:SS') <= '" + sdf.format(sevenDaysAgo) + "' and dor.MOMWORKSHOPLD = '" + workShopId106 + "')) ");
            querySql.append(" and ROWNUM <=100  order by dd.INSPECTIONDATE asc ");

            List<Order> detailList = JDBCUtils.getForList(conn, Order.class, querySql.toString());

            if(StringUtil.isNotEmpty(detailList) && detailList.size() > 0 ){
//                String detailIds = detailList.stream().map(Order::getDetailid).collect(Collectors.joining(","));
                System.out.println("更新撤回数据");
                //更新派工单状态
                String updateDispatchOrderSql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS = ? where ID = ? ";
                PreparedStatement ps = null;
                ps = conn.prepareStatement(updateDispatchOrderSql);
                for (Order detail : detailList) {
                    ps.setObject(1, "2");
                    ps.setObject(2, detail.getDetailid());

                    ps.addBatch();
                }
                ps.executeBatch();
            }
            conn.commit();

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
