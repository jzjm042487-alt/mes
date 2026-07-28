package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.UserData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;

import java.sql.Connection;

public class BaseUtil {

    public static WorkShop getWokShopIdBySysId(Connection conn, String sysId) throws Exception {

        WorkShop workShop = JDBCUtils.getInstance(conn, WorkShop.class, new UserData().getWokShopIdBySysIdSql(), sysId);
        if(StringUtil.isEmpty(workShop)){
            throw new RuntimeException("根据用户关联的组织未找到车间信息！");
        }

        return workShop;
    }
}
