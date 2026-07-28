package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils;

import jodd.util.StringUtil;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class FilesUtils {
    private static final String[] VALID_FILE_TYPE = {"jpg","png","pdf"};
    // /** 文件名称类型 */
    // private static final String ZIP_TYPE = ".zip";
    private static final String    HTML_TYPE = ".html";
    private static final String    HTM_TYPE  = ".htm";
    private static final String    JSP_TYPE  = ".jsp";
    // private static final String JS_TYPE = ".js";
    // private static final String CSS_TYPE = ".css";
    // private static final String SCSS_TYPE = ".SCSS";
    // private static final String LESS_TYPE = ".less";
    // private static final String DOC_TYPE = ".doc";
    // private static final String DOCX_TYPE = ".docx";
    // private static final String RTF_TYPE = ".rtf";
    // private static final String WPS_TYPE = ".wps";
    // private static final String XLS_TYPE = ".xls";
    // private static final String XLSX_TYPE = ".xlsx";
    private static final String    CSV_TYPE  = ".csv";
    // private static final String XML_TYPE = ".xml";
    // private static final String JSON_TYPE = ".json";
    // private static final String TXT_TYPE = ".txt";
    // /** 图片名称类型 */
    // private static final String JPG_TYPE = ".jpg";
    // private static final String PNG_TYPE = ".png";
    // private static final String GIF_TYPE = ".gif";
    // private static final String BPM_TYPE = ".bpm";
    // private static final String SVG_TYPE = ".svg";
    // /** 字体名称类型 */
    // private static final String WOFF2_TYPE = ".woff2";
    // private static final String WOFF_TYPE = ".woff";
    // private static final String TTF_TYPE = ".ttf";
    // private static final String EOT_TYPE = ".eot";
    // private static final String OTF_TYPE = ".otf";

    private static ZipFile         zipFile;
    private static ZipOutputStream zos;

    private static Map<String, String> CONTENT_TYPE = new HashMap<>();

    static {
        CONTENT_TYPE.put("pdf", "application/pdf");

        // 图片
        CONTENT_TYPE.put("jpg", "image/jpeg");
        CONTENT_TYPE.put("jpeg", "image/jpeg");
        CONTENT_TYPE.put("png", "image/png");
        CONTENT_TYPE.put("gif", "image/gif");
        CONTENT_TYPE.put("bmp", "image/bmp");
        CONTENT_TYPE.put("svg", "image/svg+xml");

        // 文档
        CONTENT_TYPE.put("txt", "text/plain");
        CONTENT_TYPE.put("html", "text/html");
        CONTENT_TYPE.put("js", "application/javascript");

        CONTENT_TYPE.put("doc", "application/msword");
        CONTENT_TYPE.put("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");

        CONTENT_TYPE.put("xls", "application/vnd.ms-excel");
        CONTENT_TYPE.put("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        CONTENT_TYPE.put("ppt", "application/vnd.ms-powerpoint");
        CONTENT_TYPE.put("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");

        CONTENT_TYPE.put("rtf", "application/rtf");

        // 视频
        CONTENT_TYPE.put("mp4", "video/mp4");
        CONTENT_TYPE.put("mov", "video/quicktime");
        CONTENT_TYPE.put("avi", "video/x-msvideo");
        CONTENT_TYPE.put("wmv", "video/x-ms-wmv");
        CONTENT_TYPE.put("flv", "video/x-flv");
        CONTENT_TYPE.put("mkv", "video/x-matroska");
        CONTENT_TYPE.put("webm", "video/webm");

        // 音频
        CONTENT_TYPE.put("mp3", "audio/mpeg");
        CONTENT_TYPE.put("wav", "audio/wav");
        CONTENT_TYPE.put("aac", "audio/aac");
        CONTENT_TYPE.put("flac", "audio/flac");
        CONTENT_TYPE.put("ogg", "audio/ogg");
        CONTENT_TYPE.put("m4a", "audio/mp4");
    }

    public static String headerByExtension(String extension) {
        if (StringUtil.isEmpty(extension)) return null;
        return CONTENT_TYPE.get(extension.toLowerCase());
    }

    public static String deleteFile(File file) {
        FileUtils.deleteQuietly(file);
        return null;
    }

    public static String deleteDir(File file) throws IOException {
        FileUtils.deleteDirectory(file);
        return null;
    }

    /**
     * 文件拷贝
     *
     * @param file
     * @param filePath
     * @return
     */
    public static String writeFile(File file, String filePath) {
        String message = null;
        try {
            FileUtils.copyFile(file, new File(filePath));
            return message;
        } catch (IOException e) {
            e.printStackTrace();
            return e.getMessage();
        }
    }

    /**
     * 文件压缩
     *
     * @param file
     * @param dir
     * @throws IOException
     */
    public static Boolean zipFile(File file, String dir, String fileName) throws IOException {
        if (!dir.endsWith("\\")) {
            dir += "\\";
        }
        zos = new ZipOutputStream(new FileOutputStream(dir + fileName));
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            for (File f : files) {
                zipFile(f, dir, fileName);
            }
        } else {
            String entryName = null;
            if (!"".equals(dir)) {
                entryName = dir + fileName;
            } else {
                entryName = fileName;
            }
            ZipEntry entry = new ZipEntry(entryName);
            zos.putNextEntry(entry);
            InputStream is = new FileInputStream(file);
            int len = 0;
            while ((len = is.read()) != -1) {
                zos.write(len);
            }
            is.close();
        }
        return true;
    }

    /**
     * 文件解压缩
     *
     * @param unZipPath
     * @return
     * @throws IOException
     */
    public static Boolean unZipFile(File file, String unZipPath) throws IOException {
        if (file != null && file.exists() && unZipPath != null && unZipPath.length() != 0
                && new File(unZipPath).isDirectory()) {
            zipFile = new ZipFile(file);
            // 实例化ZipFile，每一个zip压缩文件都可以表示为一个ZipFile
            // 实例化一个Zip压缩文件的ZipInputStream对象，可以利用该类的getNextEntry()方法依次拿到每一个ZipEntry对象
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
            ZipEntry zipEntry = null;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                String fileName = zipEntry.getName();
                File temp = new File(unZipPath + fileName);
                if (!temp.getParentFile().exists()) {
                    temp.getParentFile().mkdirs();
                }
                OutputStream os = new FileOutputStream(temp);
                // 通过ZipFile的getInputStream方法拿到具体的ZipEntry的输入流
                InputStream is = zipFile.getInputStream(zipEntry);
                int len = 0;
                while ((len = is.read()) != -1)
                    os.write(len);
                os.close();
                is.close();
            }
            zipInputStream.close();
            return true;
        } else {
            return false;
        }
    }

    /**
     * 判断文件类型是不是图片
     *
     * @param filename
     * @return
     */
    public static boolean isPics(String filename) {
        boolean flag = false;

        if (filename != null && filename.endsWith(".jpg") || filename.endsWith(".gif") || filename.endsWith(".bmp")
                || filename.endsWith(".png"))
            flag = true;

        return flag;
    }

    /**
     * 判断文件类型是不是zip
     *
     * @param filename
     * @return
     */
    public static boolean isZip(String filename) {
        boolean flag = false;
        if (filename != null && filename.endsWith(".zip"))
            flag = true;
        return flag;
    }

    /**
     * 判断文件类型是不是指定类型
     *
     * @param filename
     * @return
     */
    public static boolean isValidType(String filename, String fileType) {
        boolean flag = false;
        if (filename != null && filename.endsWith(fileType))
            flag = true;
        return flag;
    }

    /**
     * 判断是否正确的html格式命名
     *
     * @param htmlName
     * @return
     */
    public static boolean isRightHtml(String htmlName) {
        if (htmlName != null && htmlName.length() != 0) {
            return htmlName.endsWith(HTML_TYPE) || htmlName.endsWith(HTM_TYPE)
                    || htmlName.endsWith(HTML_TYPE.toUpperCase()) || htmlName.endsWith(HTM_TYPE.toUpperCase());
        } else {
            return false;
        }
    }

    /**
     * 判断是否正确的jsp格式
     *
     * @param htmlName
     * @return
     */
    public static boolean isRightJsp(String htmlName) {
        if (htmlName != null && htmlName.length() != 0) {
            return htmlName.endsWith(JSP_TYPE) || htmlName.endsWith(JSP_TYPE.toUpperCase());
        } else {
            return false;
        }
    }

    public static File getFile(String filepath) throws FileNotFoundException {
        File file = new File(filepath);
        if (file.exists()) {
            return file;
        } else {
            throw new FileNotFoundException();
        }
    }

    public static boolean isCSVFile(File file) {
        return file.getName().toLowerCase().endsWith(CSV_TYPE);
    }

    public static Integer getFileLineNo(String path) throws IOException {
        FileReader in = new FileReader(path);
        LineNumberReader reader = new LineNumberReader(in);
        String s = reader.readLine();
        int lines = 0;
        while (s != null) {
            lines++;
            s = reader.readLine();
        }
        reader.close();
        in.close();
        return lines;
    }

    /**
     * 获取jar运行路径
     *
     * @param classObj
     * @return
     */
    public static URL getRootURL(Class<?> classObj) {
        return classObj.getResource("/");
    }// getAppPath定义结束

    /**
     * 获取类路径
     *
     * @param classObj
     * @return
     */
    public static URL getClassURL(Class<?> classObj) {
        return classObj.getResource("");
    }// getAppPath定义结束

    /**
     * 获取jar运行对象
     *
     * @param classObj
     * @return
     * @throws URISyntaxException
     */
    public static File getRootFile(Class<?> classObj) throws URISyntaxException {
        return new File(getRootURL(classObj).toURI());
    }// getAppPath定义结束

    /**
     * 获取类对象
     *
     * @param classObj
     * @return
     * @throws URISyntaxException
     */
    public static File getClassFile(Class<?> classObj) throws URISyntaxException {
        return new File(getClassURL(classObj).toURI());
    }// getAppPath定义结束

    /**
     * 获取jar运行对象
     *
     * @param classObj
     * @return
     * @throws URISyntaxException
     */
    public static String getRootPath(Class<?> classObj) throws URISyntaxException {
        return getRootFile(classObj).getAbsolutePath();
    }// getAppPath定义结束

    /**
     * 获取类对象
     *
     * @param classObj
     * @return
     * @throws URISyntaxException
     */
    public static String getClassPath(Class<?> classObj) throws URISyntaxException {
        return getClassFile(classObj).getPath();
    }// getAppPath定义结束

    /**
     * 读取指定路径下文件的全部内容，并以字符串对象返回
     *
     * @param path
     * @return
     * @throws IOException
     */
    public static String readerAllFile(String path) throws IOException {
        return new String(Files.readAllBytes(Paths.get(path)));
    }

    public static void main(String[] args) throws Exception {
        checkFileExtension("fasdfas.jpg.html");
    }

    /**
     * 使用MultipartFile做文件上传后校验
     * @param multipartFile
     * @throws Exception
     */
    public static void checkMultipartFile(MultipartFile multipartFile) throws Exception {
        String originalFilename = multipartFile.getOriginalFilename();
        checkFileExtension(originalFilename);
        //魔数校验 todo
    }

    public static void checkFileExtension(String fileName) throws Exception {
        String extension = FilenameUtils.getExtension(fileName);
        if (Arrays.stream(VALID_FILE_TYPE).noneMatch(ft -> ft.equalsIgnoreCase(extension))) {
            throw new RuntimeException(String.format("不能上传文件[%s]类型,请上传规定文件类型[%s].",extension,String.join(",",VALID_FILE_TYPE)));
        }
    }
}
