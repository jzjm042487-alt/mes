package com.yuejun.springboot.zhzjk.file;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 工艺图文件预览/下载入口。
 *
 * <p>该控制器不直接读取第三方文件流，具体请求第三方接口、文件落盘、响应流写出
 * 都交给 {@link DoloadFileServiceImpl} 处理。Controller 只负责接收前端参数和兜底
 * 返回异常响应。</p>
 */
@RestController
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/mom")
public class DoloadFileController {

    private static final Logger logger = LoggerFactory.getLogger(DoloadFileController.class);

    @Autowired
    private DoloadFileServiceImpl doloadFileService;

    /**
     * 预览或下载工艺图文件。
     *
     * <p>请求示例：</p>
     * <pre>
     * GET /api/dgmompt/dgmomgl/v1.0/mom/previewOrDownload?objOid=xxx&disposition=inline
     * GET /api/dgmompt/dgmomgl/v1.0/mom/previewOrDownload?objOid=xxx&disposition=attachment
     * </pre>
     *
     * <p>参数说明：</p>
     * <ul>
     *     <li>objOid：第三方接口查询文件所需的对象标识，不能为空。</li>
     *     <li>disposition：浏览器处理方式，inline 表示尽量在线预览，attachment 表示触发下载。</li>
     * </ul>
     *
     * <p>注意：disposition 不是本地保存路径，文件保存到服务器 E:\工艺图 目录的逻辑在 Service 中完成。</p>
     */
    @GetMapping("/previewOrDownload")
    public void previewOrDownload(
            @RequestParam String objOid,
            @RequestParam(defaultValue = "inline") String disposition,
            HttpServletResponse response) {
        logger.info("收到工艺图预览/下载请求, objOid={}, disposition={}", objOid, disposition);
        try {
            doloadFileService.handleDocument(objOid, disposition, response);
        } catch (IOException e) {
            logger.error("文件预览或下载失败, objOid: {}", objOid, e);

            /*
             * 如果文件流已经开始写给浏览器，响应可能已经提交，此时不能再 reset 或改状态码。
             * 只有响应尚未提交时，才返回统一 JSON 错误，避免前端拿到空白 500 响应。
             */
            if (!response.isCommitted()) {
                try {
                    response.reset();
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    response.setContentType("application/json;charset=UTF-8");
                    String message = e.getMessage() == null ? "文件预览或下载失败" : e.getMessage();
                    response.getWriter().write("{\"code\":500,\"msg\":\"" + escapeJson(message) + "\"}");
                    response.getWriter().flush();
                } catch (IOException writeException) {
                    logger.error("写入错误响应失败, objOid: {}", objOid, writeException);
                }
            }
        }
    }

    /**
     * 转义异常信息，保证手写 JSON 响应格式合法。
     */
    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n");
    }
}
