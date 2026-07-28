package com.yuejun.springboot.fgmjk.util;

import javax.servlet.http.HttpServletRequest;

public class HeaderUtils {

    /**
     * 从请求头获取指定参数
     * @param request HttpServletRequest对象
     * @param headerName 请求头名称
     * @return 请求头值，如果不存在返回null
     */
    public static String getHeader(HttpServletRequest request, String headerName) {
        return request.getHeader(headerName);
    }

    /**
     * 从请求头获取指定参数，带默认值
     * @param request HttpServletRequest对象
     * @param headerName 请求头名称
     * @param defaultValue 默认值
     * @return 请求头值，如果不存在返回默认值
     */
    public static String getHeader(HttpServletRequest request, String headerName, String defaultValue) {
        String value = request.getHeader(headerName);
        return value != null ? value : defaultValue;
    }


//    // 使用示例
//    public void processRequest(HttpServletRequest request) {
//        // 获取单个请求头
//        String token = getHeader(request, "Authorization");
//        String userAgent = getHeader(request, "User-Agent");
//        String contentType = getHeader(request, "Content-Type", "application/json");
//
//        // 获取所有请求头名称
//        java.util.Enumeration<String> headerNames = request.getHeaderNames();
//        while (headerNames.hasMoreElements()) {
//            String name = headerNames.nextElement();
//            String value = request.getHeader(name);
//            System.out.println(name + ": " + value);
//        }
//    }



}
