package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils;


import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.*;

/**
 *  fgm
 */
public class NetWorkUtil {


    /**
     * 获取本机地址
     * @return
     */
    public static Set<String> getLocalIp4Address() throws SocketException {
        Set<String> result = new HashSet<>();
        List<Inet4Address> list = null;
        list = getLocalIp4AddressFromNetworkInterface();
        list.forEach(d -> {
            result.add(d.toString().replaceAll("/", ""));
        });
        return result;
    }

    /**
     * 获取本机所有网卡信息   得到所有IPv4信息
     * @return Inet4Address>
     */
    public static List<Inet4Address> getLocalIp4AddressFromNetworkInterface() throws SocketException {
        List<Inet4Address> addresses = new ArrayList<>(8);
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces == null) {
            return addresses;
        }
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterface = networkInterfaces.nextElement();
            Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddress = inetAddresses.nextElement();
                if (inetAddress instanceof Inet4Address) {
                    addresses.add((Inet4Address) inetAddress);
                }
            }
        }
        return addresses;
    }

}
