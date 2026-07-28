package com.yuejun.springboot.fgmjk.util;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/6/17$
 * @see
 */
public class IpConfig{

    public static final String IP32 = "10.81.132.32";
    public static final String IP31 = "192.168.132.31";
    public static final String IP33 = "10.81.132.33";
    public static final String IP30 = "10.81.132.30";
    public static final String LOCAL_IP = "127.0.0.1";

    public static String getIp() throws RuntimeException {
        String ip = "";
        try {
            Set<String> localIp4Address = NetWorkUtil.getLocalIp4Address();
            String ips = localIp4Address.stream().collect(Collectors.joining("|"));
            System.out.println("本机网络地址为:"+ips);
            if(ips.contains("10.81.132.32")){
                System.out.println("当前数据库是:【32】");
                ip=IP32;
            }else if(ips.contains("10.81.132.33") || ips.contains("10.81.132.30")){
                System.out.println("当前数据库是:【NEW_31】");
                ip=IP31;
            }else{
                System.out.println("当前数据库是:【NEW_31】");
                ip=IP31;
            }
        } catch (SocketException e) {
            e.printStackTrace();
            System.out.println("获取本机网络地址异常!!!");
        }
        if(StringUtils.isEmpty( ip)){
            System.out.println("获取本机网络地址异常!!!");
            throw new RuntimeException("获取本机网络地址异常!!!");
        }
        return ip;
    }
    public static String getRealIp() throws RuntimeException {
        String ip="";
        InetAddress addr = getLocalHostExactAddress();
        ip=addr.getHostAddress();
        System.out.println("本机真实IP:"+ip);
        return ip;
    }
    public static InetAddress getLocalHostExactAddress() {
        try {
            InetAddress candidateAddress = null;

            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface iface = networkInterfaces.nextElement();
                // 该网卡接口下的ip会有多个，也需要一个个的遍历，找到自己所需要的
                for (Enumeration<InetAddress> inetAddrs = iface.getInetAddresses(); inetAddrs.hasMoreElements(); ) {
                    InetAddress inetAddr = inetAddrs.nextElement();
                    // 排除loopback回环类型地址（不管是IPv4还是IPv6 只要是回环地址都会返回true）
                    if (!inetAddr.isLoopbackAddress()) {
                        if (inetAddr.isSiteLocalAddress()) {
                            // 如果是site-local地址，就是它了 就是我们要找的
                            // ~~~~~~~~~~~~~绝大部分情况下都会在此处返回你的ip地址值~~~~~~~~~~~~~
                            return inetAddr;
                        }

                        // 若不是site-local地址 那就记录下该地址当作候选
                        if (candidateAddress == null) {
                            candidateAddress = inetAddr;
                        }

                    }
                }
            }

            // 如果出去loopback回环地之外无其它地址了，那就回退到原始方案吧
            return candidateAddress == null ? InetAddress.getLocalHost() : candidateAddress;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
