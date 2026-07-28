package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils;

import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author LJ
 * @date 2023/12/1$
 * @see
 */
public class UserData {
    private static volatile UserData instance;

    // 私有构造函数，防止外部实例化
//    private UserData() {
//    }

    // 获取单例实例的方法
    public static UserData getInstance() {
        if (instance == null) {
            synchronized (UserData.class) {
                if (instance == null) {
                    instance = new UserData();
                }
            }
        }
        return instance;
    }


    //获取当前用户名称
    public String getUserData(){
        CafSession curSession = CAFContext.current.getCurrentSession();
        String userName=curSession.getUserName();
        return userName;
    }
    //获取当前用户id
    public String getUserIDData(){
        CafSession curSession = CAFContext.current.getCurrentSession();
        String userId= curSession.getUserId();
        return userId;
    }
//    //获取当前用户所属工厂
//    public String getUserFactoryIDData(){
//        String userId="3dde2342-21dc-4157-8282-33b0bb29e340";
//        StringBuilder factorySql=new StringBuilder("select id from DGMOMPTDGMOMGLHQYBZGL where ");
//        return userId;
//    }
    //获取当前时间
    public Timestamp getNowTime(){
        Date d = new Date(); //系统时间
        System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
        long time = d.getTime();
        System.out.println(time); //1671011534602,这其实是以毫秒为单位的
        Timestamp timestamp = new Timestamp(time);
        return timestamp;
    }

    //获取当前时间(年-月-日)
    public static String getNowTimeFormat() {
        Date date = new Date(new UserData().getNowTime().getTime());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = sdf.format(date);
        return formattedDate;
    }
    public String getPartWokShopIdByIdSql(){
        StringBuilder partWokShopIdSql=new StringBuilder("select MOMWORKSHOPLD from DGMOMPTDGMOMGLCLFSCGL where ID=?");
        return partWokShopIdSql.toString();
    }
    public String getPartWokShopIdSql() {
        StringBuilder partWokShopIdSql = new StringBuilder("select MOMWORKSHOPLD from DGMOMPTDGMOMGLCLFSCGL where MOMJOBNUMBER=? and MOMPARTSDRAWINGNUMBER=? and HASDELETED='0'");
        return partWokShopIdSql.toString();
    }
    public String getWokShopIdBySysIdSql(){
        StringBuilder wokShopIdBySysIdSql=new StringBuilder("select ID as MOMWORKSHOPLD from DGMOMPTGCJMSYMGCGL where MOMSYSID=?");
        return wokShopIdBySysIdSql.toString();
    }
    //获取当前用户组织
    public String getSysIDData(){
        CafSession curSession = CAFContext.current.getCurrentSession();
        String sysId=curSession.getSysOrgId();
        return sysId;
    }
}
