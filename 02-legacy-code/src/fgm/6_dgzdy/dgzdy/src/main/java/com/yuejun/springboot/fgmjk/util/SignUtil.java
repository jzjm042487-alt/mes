package com.yuejun.springboot.fgmjk.util;

import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;
import org.apache.commons.lang3.StringUtils;
import java.util.*;

public class SignUtil {
    private static final String CARRIAGE_RETURN = "\n";
    private static final String CONTENT_TYPE = "Content-Type";
    private static final String X_MC_PREFIX = "x-mc-";

    private static final String AK = "SUEWNDZMTWKUVB4DVMAS";
    private static final String SK = "TvJ3u6yRREuiK_SxEca3KSf_rctyO8_dGfPdAJ_m9U7XI6hsNFCvTA";

    public static void signHeader(String uri,
                                  String methodName,
                                  Map<String, String> headerMap,
                                  Map<String, Object> queryMap) {
        StringBuffer sb = buildSignSource(uri, methodName, headerMap, queryMap);
        System.out.println("签名源内容：\n" + sb);

        HmacUtils hmacSha256 = new HmacUtils(HmacAlgorithms.HMAC_SHA_256, SK);
        String signature = hmacSha256.hmacHex(sb.toString());

        String finalSignature = "Sign " + AK + "-" + signature;
        headerMap.put("Authorization", finalSignature);
    }

    private static StringBuffer buildSignSource(String uri,
                                                String methodName,
                                                Map<String, String> headerMap,
                                                Map<String, Object> queryMap) {
        StringBuffer signStr = new StringBuffer();
        // HTTP Method
        signStr.append(methodName.toUpperCase(Locale.ROOT)).append(CARRIAGE_RETURN);
        // URI
        signStr.append(uri).append(CARRIAGE_RETURN);
        // Content-Type
        signStr.append(getContentType(headerMap)).append(CARRIAGE_RETURN);
        // Query String
        signStr.append(buildCanonicalQuery(queryMap)).append(CARRIAGE_RETURN);
        // Headers
        signStr.append(buildCanonicalHeaders(headerMap)).append(CARRIAGE_RETURN);
        return signStr;
    }

    private static String getContentType(Map<String, String> headers) {
        return headers.entrySet().stream()
                .filter(e -> CONTENT_TYPE.equalsIgnoreCase(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse("application/json");
    }

    private static String buildCanonicalQuery(Map<String, Object> queryMap) {
        if (queryMap == null || queryMap.isEmpty()) return "";

        TreeMap<String, Object> sorted = new TreeMap<>();
        queryMap.forEach((k, v) -> sorted.put(k.toLowerCase(Locale.ROOT), v));

        StringBuilder sb = new StringBuilder();
        sorted.forEach((k, v) -> {
            if (sb.length() > 0) sb.append("&");
            sb.append(k).append("=").append(v);
        });
        return sb.toString();
    }

    private static String buildCanonicalHeaders(Map<String, String> headers) {
        TreeMap<String, String> sorted = new TreeMap<>();

        headers.forEach((k, v) -> {
            if (k.toLowerCase(Locale.ROOT).startsWith(X_MC_PREFIX)) {
                String normalizedKey = k.toLowerCase(Locale.ROOT);
                String normalizedValue = (v != null) ? v.trim() : "";
                sorted.put(normalizedKey, normalizedValue);
            }
        });

        StringBuilder sb = new StringBuilder();
        sorted.forEach((k, v) -> {
            if (sb.length() > 0) sb.append(";");
            sb.append(k).append(":").append(v);
        });
        return sb.toString();
    }




    // ======= 示例用法 =======
    public static void main(String[] args) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        Map<String, Object> query = new HashMap<>();
        query.put("current", 1);
        query.put("pageSize", 100);
        // 注意：uri应为相对路径部分
        String uri = "/os/open-api/auth/v1/users";
        signHeader(uri, "GET", headers, query);
        System.out.println("Authorization: " + headers.get("Authorization"));
    }


//    AK: SUEWNDZMTWKUVB4DVMAS | SK: TvJ3u6yRREuiK_SxEca3KSf_rctyO8_dGfPdAJ_m9U7XI6hsNFCvTA


}