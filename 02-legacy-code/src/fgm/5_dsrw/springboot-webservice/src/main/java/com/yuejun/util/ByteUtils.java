package com.yuejun.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class ByteUtils {

    // 文本字符串 → byte[] (UTF-8)
    public static byte[] stringToBytes(String text) {
        return text.getBytes(StandardCharsets.UTF_8);
    }

    // Base64字符串 → byte[]
    public static byte[] base64ToBytes(String base64) {
        String clean = base64.replaceAll("[^A-Za-z0-9+/=]", "");
        return Base64.getDecoder().decode(clean);
    }

}

//    // 使用示例
//    byte[] textData = ByteUtils.stringToBytes("普通文本");
//    byte[] binData = ByteUtils.base64ToBytes("U3VwZXJEYXRh");
