package com.yuejun.springboot.zhzjk.file;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 工艺图文件处理服务。
 *
 * <p>核心职责：</p>
 * <ul>
 *     <li>根据 objOid 请求第三方文件接口。</li>
 *     <li>从第三方响应中提取文件流、文件名、Content-Type 等信息。</li>
     *     <li>先将第三方文件流保存到服务器 E:\工艺图 目录。</li>
     *     <li>本地保存成功后，再从服务器本地文件写回 HTTP 响应，支持浏览器预览或下载。</li>
 * </ul>
 *
 * <p>重要说明：E:\工艺图 是服务端机器路径，不是浏览器用户电脑路径。</p>
 */
@Service
public class DoloadFileServiceImpl {

    private static final Logger logger = LoggerFactory.getLogger(DoloadFileServiceImpl.class);

    /** 第三方工艺图 PDF 获取接口。 */
    private static final String THIRD_PARTY_URL = "http://10.81.201.80:9292/com.dec.rnd.nplm.rest.getPDFDocumentOnSign";

    /** 第三方接口要求的客户端标识请求头。 */
    private static final String CLIENT_ID = "com.dec.mfg.mom";

    /** 第三方接口要求的操作编码请求头。 */
    private static final String OPERATION_CODE = "com.dec.rnd.nplm.rest.getPDFDocumentOnSign";

    /** 工艺图在服务器上的落盘目录，不存在时会自动创建。 */
    private static final Path PROCESS_DRAWING_DIR = Paths.get("E:\\工艺图");

    /**
     * 请求第三方接口获取文件，并同时完成浏览器响应写出和服务器本地保存。
     *
     * <p>处理流程：</p>
     * <ol>
     *     <li>校验 objOid。</li>
     *     <li>按第三方接口要求发送 form-data POST 请求。</li>
     *     <li>校验 HTTP 状态码和响应类型，避免把 JSON 错误体当成文件下载。</li>
     *     <li>提取并清洗文件名，创建 E:\工艺图 目录。</li>
     *     <li>读取第三方输入流，先完整写入服务器本地文件。</li>
     *     <li>本地文件保存成功后，设置响应头并写回浏览器响应流。</li>
     * </ol>
     *
     * @param objOid 第三方接口查询文件使用的对象标识，不能为空
     * @param disposition 浏览器处理方式，仅支持 inline/attachment，其他值会按 attachment 处理
     * @param response 当前接口响应对象，用于将文件流返回给前端
     * @throws IOException 第三方请求失败、文件流读取失败、本地保存失败或响应写出失败时抛出
     */
    public void handleDocument(String objOid, String disposition, HttpServletResponse response) throws IOException {
        logger.info("========== handleDocument 方法开始 ==========");
        logger.info("输入参数: objOid={}, disposition={}",
            objOid != null ? objOid : "null",
            disposition != null ? disposition : "null");

        if (objOid == null || objOid.trim().isEmpty()) {
            throw new IOException("objOid 不能为空");
        }

        HttpResponse httpResponse = null;
        InputStream inputStream = null;

        try {
            logger.info("构建 HTTP POST 请求 (form-data 格式)，请求 URL: {}", THIRD_PARTY_URL);

            HttpRequest request = HttpRequest.post(THIRD_PARTY_URL)
                .header("ClientId", CLIENT_ID)
                .header("OperationCode", OPERATION_CODE)
                .form("objOid", objOid)
                .timeout(60000);

            logger.info("请求头: ClientId={}, OperationCode={}", CLIENT_ID, OPERATION_CODE);
            logger.info("请求体: form-data, objOid={}", objOid);

            long startTime = System.currentTimeMillis();
            httpResponse = request.execute();
            long endTime = System.currentTimeMillis();
            logger.info("HTTP 请求执行完成，耗时: {} ms", endTime - startTime);

            if (httpResponse == null) {
                logger.error("HTTP 响应为空");
                throw new IOException("第三方接口返回空响应");
            }

            int statusCode = httpResponse.getStatus();
            logger.info("响应状态: statusCode={}", statusCode);
            logResponseHeaders(httpResponse.headers());

            if (statusCode != 200) {
                String body = httpResponse.body();
                logger.error("第三方接口返回非200状态码: {}, 响应体: {}", statusCode, body);
                throw new IOException("第三方接口请求失败，状态码: " + statusCode);
            }

            String thirdPartyContentType = normalizeContentType(httpResponse.header("Content-Type"));
            String thirdPartyContentDisposition = httpResponse.header("Content-Disposition");

            if (isJsonResponse(thirdPartyContentType) && isBlank(thirdPartyContentDisposition)) {
                String body = httpResponse.body();
                logger.error("第三方接口返回 JSON 响应，疑似业务错误: {}", body);
                throw new IOException("第三方接口未返回文件流");
            }

            String fileName = sanitizeFileName(extractFileName(thirdPartyContentDisposition, objOid));
            String contentType = resolveDownloadContentType(thirdPartyContentType, fileName);
            Path targetPath = PROCESS_DRAWING_DIR.resolve(fileName);

            Files.createDirectories(PROCESS_DRAWING_DIR);
            logger.info("提取的内容类型: {}, 修正后内容类型: {}, 文件名: {}, 本地保存路径: {}",
                thirdPartyContentType, contentType, fileName, targetPath);

            inputStream = httpResponse.bodyStream();
            long totalBytes = saveThirdPartyStreamToFile(inputStream, targetPath);
            if (totalBytes <= 0) {
                throw new IOException("第三方接口返回空文件流");
            }

            writeLocalFileToResponse(targetPath, fileName, contentType, disposition, response);

            logger.info("文件处理成功，objOid={}, disposition={}, contentType={}, totalBytes={} bytes, 保存路径={}",
                objOid, normalizeDisposition(disposition), contentType, totalBytes, targetPath);
            logger.info("========== handleDocument 方法结束 ==========");
        } catch (IOException e) {
            logger.error("========== handleDocument 方法异常 ==========");
            logger.error("文件处理失败, objOid: {}", objOid, e);
            throw e;
        } finally {
            logger.info("========== 资源清理 ==========");
            try {
                if (inputStream != null) {
                    inputStream.close();
                    logger.info("输入流关闭成功");
                }
                if (httpResponse != null) {
                    httpResponse.close();
                    logger.info("HTTP 响应关闭成功");
                }
            } catch (IOException e) {
                logger.error("关闭资源失败", e);
            }
            logger.info("========== 资源清理完成 ==========");
        }
    }

    /**
     * 将第三方二进制文件流先完整保存到服务器本地。
     *
     * <p>先落盘再响应浏览器，可以避免本地文件写入失败后响应已经提交，导致前端只能拿到中断文件流。</p>
     */
    private long saveThirdPartyStreamToFile(InputStream inputStream, Path targetPath) throws IOException {
        logger.info("开始读取第三方文件流，并写入本地文件: {}", targetPath);
        Path tempPath = targetPath.resolveSibling(targetPath.getFileName().toString() + ".tmp");
        byte[] buffer = new byte[8192];
        int bytesRead;
        long totalBytes = 0L;
        int readCount = 0;
        long readStartTime = System.currentTimeMillis();

        try (OutputStream fileOutputStream = Files.newOutputStream(tempPath,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING,
            StandardOpenOption.WRITE)) {
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                fileOutputStream.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
                readCount++;

                if (readCount % 100 == 0) {
                    logger.info("读取进度: 已读取 {} 次, 共 {} bytes", readCount, totalBytes);
                }
            }
            fileOutputStream.flush();
        } catch (IOException e) {
            Files.deleteIfExists(tempPath);
            throw e;
        }

        Files.move(tempPath, targetPath, StandardCopyOption.REPLACE_EXISTING);
        long readEndTime = System.currentTimeMillis();
        logger.info("本地文件保存完成，读取次数: {}, 总字节数: {} bytes, 耗时: {} ms, 保存路径: {}",
            readCount, totalBytes, readEndTime - readStartTime, targetPath);
        return totalBytes;
    }

    /**
     * 本地文件保存成功后，再把本地文件输出给浏览器用于预览或下载。
     */
    private void writeLocalFileToResponse(Path targetPath, String fileName, String contentType,
                                          String disposition, HttpServletResponse response) throws IOException {
        long fileSize = Files.size(targetPath);
        logger.info("开始将本地文件写入 HTTP 响应, fileName={}, contentType={}, fileSize={}", fileName, contentType, fileSize);

        response.reset();
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(contentType);
        response.setHeader("Content-Disposition", buildContentDisposition(disposition, fileName));
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        response.setHeader("Content-Length", String.valueOf(fileSize));

        try (InputStream localInputStream = Files.newInputStream(targetPath);
             OutputStream responseOutputStream = response.getOutputStream()) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = localInputStream.read(buffer)) != -1) {
                responseOutputStream.write(buffer, 0, bytesRead);
            }
            responseOutputStream.flush();
        }

        logger.info("本地文件写入 HTTP 响应完成, fileName={}, fileSize={}", fileName, fileSize);
    }

    /**
     * 打印第三方响应头，排除 authorization/token 等敏感字段，便于排查第三方接口返回内容。
     */
    private void logResponseHeaders(Map<String, List<String>> headers) {
        logger.info("响应头列表:");
        if (headers == null || headers.isEmpty()) {
            logger.info("  响应头为空");
            return;
        }

        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            String key = entry.getKey();
            if (key == null) {
                continue;
            }
            List<String> values = entry.getValue();
            String value = values != null && !values.isEmpty() ? values.get(0) : "";
            if (!key.toLowerCase().contains("authorization") && !key.toLowerCase().contains("token")) {
                logger.info("  {}: {}", key, value);
            } else {
                logger.info("  {}: **** (敏感信息已隐藏)", key);
            }
        }
    }

    /**
     * 规范 Content-Type，只保留 MIME 类型本身，缺失时使用二进制流兜底。
     */
    private String normalizeContentType(String contentType) {
        if (contentType != null && contentType.contains(";")) {
            contentType = contentType.substring(0, contentType.indexOf(";"));
        }
        if (isBlank(contentType)) {
            return "application/octet-stream";
        }
        return contentType.trim();
    }

    /**
     * 根据第三方 Content-Type 和文件名推断最终返回给浏览器的 Content-Type。
     */
    private String resolveDownloadContentType(String contentType, String fileName) {
        if (!isBlank(fileName) && fileName.toLowerCase().endsWith(".pdf")) {
            return "application/pdf";
        }
        return normalizeContentType(contentType);
    }

    /**
     * 判断响应是否为 JSON。第三方如果返回 JSON，通常代表业务错误信息而不是文件流。
     */
    private boolean isJsonResponse(String contentType) {
        return contentType != null && contentType.toLowerCase().contains("json");
    }

    /**
     * 规范浏览器处理方式，防止前端传入非法值直接拼接到响应头造成安全风险。
     */
    private String normalizeDisposition(String disposition) {
        if ("inline".equalsIgnoreCase(disposition)) {
            return "inline";
        }
        if ("attachment".equalsIgnoreCase(disposition)) {
            return "attachment";
        }
        return "attachment";
    }

    /**
     * 构建 Content-Disposition 响应头。
     *
     * <p>filename 用于兼容旧浏览器，filename* 按 RFC 5987 方式处理 UTF-8 文件名，
     * 可以更好支持中文、空格和特殊字符。</p>
     */
    private String buildContentDisposition(String disposition, String fileName) throws IOException {
        String safeDisposition = normalizeDisposition(disposition);
        String safeFileName = sanitizeFileName(fileName);
        String encodedFileName = URLEncoder.encode(safeFileName, StandardCharsets.UTF_8.toString()).replace("+", "%20");
        return safeDisposition + "; filename=\"" + encodedFileName + "\"; filename*=UTF-8''" + encodedFileName;
    }

    /**
     * 从第三方 Content-Disposition 中提取文件名。
     *
     * <p>优先读取 filename*，因为它通常携带 UTF-8 编码信息；如果没有 filename*，
     * 再读取普通 filename。第三方未返回文件名时，使用 objOid 生成默认 PDF 文件名。</p>
     */
    private String extractFileName(String contentDisposition, String objOid) throws IOException {
        if (!isBlank(contentDisposition)) {
            String filenameStar = extractFilenameStar(contentDisposition);
            if (!isBlank(filenameStar)) {
                return filenameStar;
            }

            Pattern pattern = Pattern.compile("filename[^;=\\n]*=(([\"']).*?\\2|[^;\\n]*)");
            Matcher matcher = pattern.matcher(contentDisposition);
            if (matcher.find()) {
                String fileName = matcher.group(1).replace("\"", "").replace("'", "").trim();
                if (!isBlank(fileName)) {
                    return fileName;
                }
            }
        }
        return "document_" + objOid + ".pdf";
    }

    /**
     * 提取并解码 filename* 参数，例如 filename*=UTF-8''%E5%B7%A5%E8%89%BA%E5%9B%BE.pdf。
     */
    private String extractFilenameStar(String contentDisposition) throws IOException {
        Pattern pattern = Pattern.compile("filename\\*=([^;\\n]+)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(contentDisposition);
        if (!matcher.find()) {
            return null;
        }

        String value = matcher.group(1).trim().replace("\"", "");
        int index = value.indexOf("''");
        if (index >= 0 && index + 2 < value.length()) {
            value = value.substring(index + 2);
        }
        return URLDecoder.decode(value, StandardCharsets.UTF_8.toString());
    }

    /**
     * 清洗文件名，替换 Windows 文件名非法字符，避免路径穿越和响应头换行注入。
     */
    private String sanitizeFileName(String fileName) {
        if (isBlank(fileName)) {
            return "document.pdf";
        }
        String safeFileName = fileName.replaceAll("[\\\\/:*?\"<>|\\r\\n]", "_").trim();
        if (safeFileName.isEmpty() || ".".equals(safeFileName) || "..".equals(safeFileName)) {
            return "document.pdf";
        }
        return safeFileName;
    }

    /**
     * 兼容低版本 JDK/Spring 项目中可能没有 StringUtils.hasText 的场景。
     */
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
