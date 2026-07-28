package com.yuejun.springboot.fgmjk.util;

import com.alibaba.druid.pool.DruidDataSource;
import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.ExtensionPlan.ExtensionPlanServiceImpl102;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.sql.SQLException;
import java.util.Set;
import java.util.stream.Collectors;


public class DruidDataSourceYJ {

    private static final Logger syslog = LoggerFactory.getLogger(DruidDataSourceYJ.class);

    public static final DruidDataSource dataSource = new DruidDataSource();

    static {

        try {

            Set<String> localIp4Address = NetWorkUtil.getLocalIp4Address();
            String ips = localIp4Address.stream().collect(Collectors.joining("|"));
            System.out.println("本机网络地址为:"+ips);
//            dataSource.setUrl(ConstantAllocation.ORACLE_JDBC_INFO32);

//            if(ips.contains("10.81.132.32")){
//            dataSource.setUrl(ConstantAllocation.ORACLE_JDBC_INFO32);
//            }else if(ips.contains("10.81.132.33") || ips.contains("10.81.132.30")){
              dataSource.setUrl(ConstantAllocation.ORACLE_JDBC_INFO_NEW_31);
//            }else{
//                dataSource.setUrl(ConstantAllocation.ORACLE_JDBC_INFO33);
//            }



        } catch (SocketException e) {
            e.printStackTrace();
            syslog.info("获取本机网络地址异常!!!");
        }
        if(dataSource.getUrl()==null){
            syslog.info("获取本机网络地址异常!!!");
            throw new RuntimeException("获取本机网络地址异常!!!");
        }
        // 设置数据库连接参数
        dataSource.setDriverClassName("oracle.jdbc.OracleDriver");
        dataSource.setUsername("bfdev0");
        dataSource.setPassword("aaaaaa");
        dataSource.setInitialSize(10);
        dataSource.setMaxActive(25);
        dataSource.setMinIdle(10);
        dataSource.setMaxWait(60000);
        dataSource.setPoolPreparedStatements(true);
        dataSource.setMaxPoolPreparedStatementPerConnectionSize(20);
        dataSource.setValidationQuery("SELECT 1 FROM DUAL");
        dataSource.setValidationQueryTimeout(60000);
        dataSource.setTestOnBorrow(false);
        dataSource.setTestOnReturn(false);
        dataSource.setTestWhileIdle(true);
        dataSource.setRemoveAbandonedTimeoutMillis(60000);
        dataSource.setMinEvictableIdleTimeMillis(300000);
        // 初始化连接池
        try {
            dataSource.init();
        } catch (SQLException e) {
            e.printStackTrace();
            syslog.info("初始化连接池异常!!!");
            throw new RuntimeException("初始化连接池异常!!!");
        }


    }


}
