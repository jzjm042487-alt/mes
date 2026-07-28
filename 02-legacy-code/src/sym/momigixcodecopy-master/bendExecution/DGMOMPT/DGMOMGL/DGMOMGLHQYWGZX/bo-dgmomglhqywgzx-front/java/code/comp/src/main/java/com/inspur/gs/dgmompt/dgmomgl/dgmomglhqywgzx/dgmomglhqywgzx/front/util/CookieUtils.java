package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class CookieUtils {

    /**
     * 获取请求中的 Cookie 字符串
     * @return Cookie 字符串
     */
    public static String getCookies() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (requestAttributes != null && requestAttributes.getRequest() != null) {
            return requestAttributes.getRequest().getHeader("Cookie");
        }
        // 如果请求上下文不可用，返回 null
        return null;
    }
}
