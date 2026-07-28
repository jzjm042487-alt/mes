package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

public class TimestampUtil {
    public static String generateTimestamp() {
        // 获取当前时间的毫秒数
        long currentTimeMillis = System.currentTimeMillis();
        // 转换为字符串
        String timestamp = String.valueOf(currentTimeMillis);
        // 如果长度不足13位，则补零
        while (timestamp.length() < 13) {
            timestamp = "0" + timestamp;
        }
        // 截取前13位
        return timestamp.substring(0, 13);
    }
}
