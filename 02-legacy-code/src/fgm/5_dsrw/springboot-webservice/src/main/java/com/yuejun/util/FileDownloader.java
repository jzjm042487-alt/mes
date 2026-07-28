package com.yuejun.util;

import okhttp3.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileDownloader {

    public static void downloadFileWithName(String url, String saveDir) throws IOException {
        OkHttpClient client = new OkHttpClient().newBuilder()
        .build();

        RequestBody body111 = new MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("fileId","718465555675693056")
                .build();

        Request request = new Request.Builder()
                .url(url)
                .method("POST", body111)
                .addHeader("ClientId", "com.dec.mfg.mom")
                .addHeader("OperationCode", "com.dec.rnd.nplm.rest.downloadFileByFileId")
                .build();

        // 确保目录存在
        File dir = new File(saveDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("下载失败: HTTP " + response.code());
            }

            ResponseBody body = response.body();
            if (body == null) {
                throw new IOException("响应体为空");
            }

            // 1. 尝试从Content-Disposition获取文件名
            String fileName = null;
            String contentDisposition = response.header("Content-Disposition");
            if (contentDisposition != null) {
                Pattern pattern = Pattern.compile("filename=[\"']?([^\"';]+)[\"']?");
                Matcher matcher = pattern.matcher(contentDisposition);
                if (matcher.find()) {
                    fileName = matcher.group(1);
                }
            }

            // 2. 如果未获取到，尝试从URL提取
            if (fileName == null || fileName.isEmpty()) {
                String path = new File(url).getName();
                if (path.contains("?")) {
                    path = path.substring(0, path.indexOf("?"));
                }
                fileName = path;
            }

            // 3. 生成最终保存路径
            File outputFile = new File(saveDir, fileName);

            try (InputStream inputStream = body.byteStream();
                 FileOutputStream outputStream = new FileOutputStream(outputFile)) {

                byte[] buffer = new byte[4096];
                int bytesRead;

                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                System.out.println("文件下载成功: " + outputFile.getAbsolutePath());
            }
        }
    }

    public static void main(String[] args) {
        String fileUrl = "http://10.81.132.3:9292/com.dec.rnd.nplm.rest.downloadFileByFileId";
        String saveDirectory = "D:/Users/m1662/Desktop/file";

        try {
            downloadFileWithName(fileUrl, saveDirectory);
        } catch (IOException e) {
            System.err.println("下载出错: " + e.getMessage());
            e.printStackTrace();
        }
    }
}



//    public static void downloadFile(String url, String savePath) throws IOException {
//        OkHttpClient client = new OkHttpClient().newBuilder()
//                .build();
//
//        RequestBody body111 = new MultipartBody.Builder().setType(MultipartBody.FORM)
//                .addFormDataPart("fileId","697924563647905792")
//                .build();
//
//        Request request = new Request.Builder()
//                .url(url)
//                .method("POST", body111)
//                .addHeader("ClientId", "com.dec.mfg.mom")
//                .addHeader("OperationCode", "com.dec.rnd.nplm.rest.downloadFileByFileId")
//                .build();
//
//
//        // 确保父目录存在
//        File outputFile = new File(savePath);
//        File parentDir = outputFile.getParentFile();
//        if (parentDir != null && !parentDir.exists()) {
//            parentDir.mkdirs();
//        }
//
//        try (Response response = client.newCall(request).execute()) {
//            if (!response.isSuccessful()) {
//                throw new IOException("下载失败: HTTP " + response.code());
//            }
//
//            ResponseBody body = response.body();
//            if (body == null) {
//                throw new IOException("响应体为空");
//            }
//
//            try (InputStream inputStream = body.byteStream();
//                 FileOutputStream outputStream = new FileOutputStream(outputFile)) {
//
//                byte[] buffer = new byte[4096];
//                int bytesRead;
//
//                while ((bytesRead = inputStream.read(buffer)) != -1) {
//                    outputStream.write(buffer, 0, bytesRead);
//                }
//
//                System.out.println("文件下载成功: " + savePath);
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        String fileUrl = "http://10.81.132.3:9292/com.dec.rnd.nplm.rest.downloadFileByFileId";
//        String savePath = "D:/Users/m1662/Desktop/file";
//
//        try {
//            downloadFile(fileUrl, savePath);
//        } catch (IOException e) {
//            System.err.println("下载出错: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
