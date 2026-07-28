package com.yuejun.springboot.fgmjk;

public class ConstantAllocation {
    /**
     * 103 立库转库任务下发
     */
    public static final String POSTTRANSHIPPEDORDER = "com.dec.mfg.mdc.dg103.PostTranshippedOrder";
    /**
     * 103  提交管屏任务
     */
    public static final String POSTTUBESCREENORDER = "com.dec.mfg.mdc.dg103.PostTubeScreenOrder";


    /**
     *
     * 同步任务给，下料软件；
     *
     *
     */
    public static final String  GETNESTPLAN = "com.dec.mfg.xs.api.getNestplan";


    /**
     * ESB接口地址；正式环境
     */
    public static final String ESB_ZS = "http://10.81.201.80:9292";

    /**
     * 数据库地址
     */
    public static final String ORACLE_JDBC_INFO32 = "jdbc:oracle:thin:@10.81.132.32:1521:ORCL";



    /**
     * 数据库地址
     */
    public static final String ORACLE_JDBC_INFO33 = "jdbc:oracle:thin:@10.81.132.33:1521:ORCL";



    /**
     * 自己服务地址
     */

    public static final String JKADDRESS = "http://10.81.132.33:5200";

    /**
     * 数据库地址
     */
    public static final String ORACLE_JDBC_INFO_NEW_31 = "jdbc:oracle:thin:@192.168.132.31:1521:ORCL";




//      public static final String JKADDRESS = "http://192.168.101.5:8081";


    /**
     * 工艺路线生成接口
     */

    public static final String GYLXJKDZ = "http://10.81.132.31:6300";




    /**
     * ESB接口地址；
     */
    public static final String ESB = "http://10.81.132.3:9292";




    
    
    /**
     * APS接口地址；
     */

    public static final String APS = "http://192.168.132.30:8104";



    /**
     * 自己接口权限参数
     */
    public static final String CAF_WEB_SESSION = "caf_web_session=NzY2ZWUxZDYtNDBmZS00ZDFiLWJhYjItNzFhOTgwZWNhMDc0";

    /**
     * 根据零件订单分批ID生成派工单地址
     */
    public static final String PGD_BY_COMPONENT_ID = "http://10.81.132.33:5200";





}
