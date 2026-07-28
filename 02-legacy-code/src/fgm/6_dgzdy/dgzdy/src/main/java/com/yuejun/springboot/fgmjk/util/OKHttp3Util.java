package com.yuejun.springboot.fgmjk.util;
import okhttp3.*;

import java.io.IOException;

public class OKHttp3Util {

    private static String JKADDRESS = "http://10.81.132.31:5200";

//    private static String JKADDRESS = "http://127.0.0.1:5200";

    private static String CAF_WEB_SESSION = "caf_web_session=YTM2OWI3ODAtNDliYi00ZjkwLTgzZGQtODc3YzljZTBhZTQ0";
    private static final OkHttpClient client = new OkHttpClient();

    public static String get(String url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .build();
        try (Response response = client.newCall(request).execute()) {
            return response.body().string();
        }
    }


    public static String post(String url, String json) throws IOException {
        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), json);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();
        try (Response response = client.newCall(request).execute()) {
            return response.body().string();
        }
    }



    public static String put(String json) throws IOException {
        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), json);
        Request request = new Request.Builder()
                .url(JKADDRESS+"/api/dgmompt/dgmomgl/v1.0/dgmomglljfpdd_frm/service/batchgeneratedispatchlist")
                .method("PUT", body)
                .addHeader("Content-Type", "application/json")
                    .addHeader("Cookie", CAF_WEB_SESSION)
                .build();
        try (Response response = client.newCall(request).execute()) {
            return response.body().string();
        }
    }

}
