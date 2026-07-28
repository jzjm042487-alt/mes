package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.util;

import io.netty.util.internal.StringUtil;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.cglib.beans.BeanMap;

import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelUtil {
    public final static String excel2003L = "xls"; // 2003- 版本的excel
    public final static String excel2007U = "xlsx"; // 2007+ 版本的excel

    /**
     * 将对象装换为map
     *
     * @param bean
     * @return
     */
    public static <T> Map<String, Object> beanToMap(T bean) {
        Map<String, Object> map = new HashMap<>();
        if (bean != null) {
            BeanMap beanMap = BeanMap.create(bean);
            for (Object key : beanMap.keySet()) {
                map.put(key + "", beanMap.get(key));
            }
        }
        return map;
    }

    /**
     * 将map装换为javabean对象
     *
     * @param map
     * @param bean
     * @return
     */
    public static <T> T mapToBean(Map<String, Object> map, T bean) {
        BeanMap beanMap = BeanMap.create(bean);
        beanMap.putAll(map);
        return bean;
    }



    /**
     * 描述：获取IO流中的数据，组装成List<List<Object>>对象
     *
     * @param in,fileName
     * @return
     * @throws IOException
     */
    public static List<List<Object>> readDataFromExcel(InputStream in, String fileName, int start, int end,
                                                       Workbook work) throws Exception {

        List<List<Object>> list = null;
        // Workbook work = null;
        // if (start == 0) {
        // work = null;
        // }
        // 创建Excel工作薄
        if (null == work) {
            work = getWorkbook(in, fileName);
        }
        Sheet sheet = null;
        Row row = null;
        Cell cell = null;

        list = new ArrayList<List<Object>>();
        // 遍历Excel中所有的sheet
        for (int i = 0; i < work.getNumberOfSheets(); i++) {
            sheet = work.getSheetAt(i);

            if (sheet == null || sheet.getLastRowNum() == 0) {
                continue;
            }

            // 遍历当前sheet中的所有行
            // for (int j = sheet.getFirstRowNum(); j < sheet.getLastRowNum(); j++) {
            if (end > sheet.getLastRowNum()) {
                end = sheet.getLastRowNum();
            }
            for (int j = start; j <= end; j++) {
                row = sheet.getRow(j);
                if (row == null || j == 0) {
                    continue;
                }

                // 遍历所有的列
                List<Object> li = new ArrayList<Object>();
                for (int y = 0; y < sheet.getRow(0).getLastCellNum(); y++) {
                    cell = row.getCell(y);
                    li.add(getCellValue(cell));
                }
                list.add(li);
            }
        }

        return list;
    }

    /**
     * 描述：根据文件后缀，自适应上传文件的版本
     *
     * @return
     * @throws Exception
     */
    private static String getSuffix(String fileName) throws Exception {
        if (fileName.contains(".")) {
            return fileName.substring(fileName.lastIndexOf(".") + 1);
        } else {
            return fileName;
        }
    }

    private static String getExcelType(String fileName) throws Exception {
        String fileType = null;
        switch (getSuffix(fileName).toLowerCase()) {
            case excel2003L: {
                fileType = excel2003L;
                break;
            }
            case excel2007U: {
                fileType = excel2007U;
                break;
            }
            default: {
                throw new Exception("无法判断Excel版本");
            }
        }
        return fileType;
    }

    /**
     * 描述：根据文件后缀，自适应上传文件的版本
     *
     * @return
     * @throws Exception
     */
    public static Workbook getWorkbook(String fileName) throws Exception {
        return getWorkbook(null, fileName);
    }

    /**
     * 描述：根据文件后缀，自适应上传文件的版本
     *
     * @param inStr,fileName
     * @return
     * @throws Exception
     */
    public static Workbook getWorkbook(InputStream inStr, String fileName) throws Exception {
        String fileType = null;
        Workbook work = null;
        if (fileName.contains(".")) {
            fileType = getExcelType(fileName);
        } else {
            fileType = fileName;
        }
        if (excel2003L.equals(fileType)) {
            if (inStr == null) {
                work = new HSSFWorkbook(); // 2003-
            } else {
                work = new HSSFWorkbook(inStr); // 2003-
            }
        } else if (excel2007U.equals(fileType)) {
            if (inStr == null) {
                work = new XSSFWorkbook(); // 2007+
            } else {
                work = new XSSFWorkbook(inStr); // 2007+
            }
        } else {
            throw new Exception("解析的文件格式有误！");
        }
        return work;
    }
    private static FormulaEvaluator evaluator;
    /**
     * 描述：对表格中数值进行格式化
     *
     * @param cell
     * @return
     */
    public static Object getCellValue(Cell cell) {
        Object value = null;
        DecimalFormat df = new DecimalFormat("0"); // 格式化number String字符
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // 日期格式化
        SimpleDateFormat sdf2 = new SimpleDateFormat("HH:mm:ss");
        SimpleDateFormat ymdhms = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (cell == null || "null".equals(cell)) {
            value = "";
        } else {

                CellType cellType = cell.getCellType();
                // 处理字符串类型的单元格值
                if (cellType == CellType.STRING) {
                    value = cell.getStringCellValue();

                    // 处理数值类型的单元格值
                } else if (cellType == CellType.NUMERIC) {
                    String dfs = cell.getCellStyle().getDataFormatString();
                    if ("General".equals(dfs)) {
                        double val = cell.getNumericCellValue();
                        long longVal = Math.round(val);
                        if (Double.parseDouble(longVal + ".0") == val) {
                            value = df.format(cell.getNumericCellValue());
                        } else {
                            value = new BigDecimal(String.valueOf(val)).toPlainString();
                        }
                    }
                    else if (StringUtil.isNullOrEmpty(dfs) && ("m/d/yy".equals(dfs) || dfs.indexOf("yyyy") != -1 || dfs.indexOf("yyyy/m") != -1 || dfs.indexOf("m/d") != -1)) {
                        value = cell.getDateCellValue();
                        value = ymdhms.format(value);
                    } else if (StringUtil.isNullOrEmpty(dfs) && ("h:mm:ss".equals(dfs) || dfs.indexOf("h:mm") != -1)) {
                        value = sdf2.format(cell.getDateCellValue());
                    } else {
                        value = new BigDecimal(String.valueOf(cell.getNumericCellValue())).toPlainString();
                    }

                }else if (cellType == CellType.FORMULA) {
                    Workbook wbk = cell.getSheet().getWorkbook();
                    CreationHelper crateHelper = wbk.getCreationHelper();
                    FormulaEvaluator evaluator = crateHelper.createFormulaEvaluator();
                    try {
//                        value = getCellValue(evaluator.evaluateInCell(cell));
                        //执行公式，此处cell的值就是公式
                        CellValue evaluate = evaluator.evaluate(cell);
                        System.out.println(evaluate.formatAsString());
                        value = evaluate.formatAsString();
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
        }

        return value;
    }

    /**
     * 获取表格行数
     *
     * @return
     * @throws Exception
     */
    public static int getLastRowNum(String file, Workbook work) throws Exception {
        // 创建Excel工作薄
        if (work == null) {
            FileInputStream in = new FileInputStream(file);
            work = getWorkbook(in, file);
        }

        if (null == work) {
            throw new Exception("创建Excel工作薄为空！");
        }
        Sheet sheet = null;
        int end = 0;
        // 遍历Excel中所有的sheet
        for (int i = 0; i < work.getNumberOfSheets(); i++) {
            sheet = work.getSheetAt(i);
            if (sheet == null) {
                continue;
            }
            end += sheet.getLastRowNum();
        }
        return end;
    }

    public static boolean isRowEmpty(Row row) {
        for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
            Cell cell = row.getCell(c);
            if (cell != null && cell.getCellType() != CellType.BLANK)
                return false;
        }
        return true;
    }

    public static Map<Object,List<List<Object>>> readDataFromExcels(Workbook wb) {
        Map<Object,List<List<Object>>> dataMap = new HashMap<>();

        int sheetNumber = wb.getNumberOfSheets();
        for(int sIndex=0;sIndex<sheetNumber;sIndex++){
            List<List<Object>> list = new ArrayList<>();

            //开始解析
            Sheet sheet = wb.getSheetAt(sIndex);     //读取sheet
            int firstRowIndex = sheet.getFirstRowNum();   //从第一行开始读
            int lastRowIndex = sheet.getLastRowNum() + 1; //总行数
            int finalIndex = lastRowIndex;
            if (lastRowIndex == firstRowIndex) {
                throw new RuntimeException("表格为空，请检查数据");
            }
            try {

                for (int rIndex = firstRowIndex; rIndex < lastRowIndex; rIndex++) {
                    //获取行数据:一行为一个对象
                    Row row = sheet.getRow(rIndex);
                    if (row == null) continue;
                    if (ExcelUtil.isRowEmpty(row)) {
                        finalIndex--;
                        continue;
                    }
                    int firstCellIndex = row.getFirstCellNum();  //从0开始
                    int lastCellIndex = row.getLastCellNum();
                    // 遍历所有的列
                    List<Object> li = new ArrayList<Object>();
                    for (int cIndex = firstCellIndex; cIndex < lastCellIndex; cIndex++) {   //遍历列
                        Cell cell = row.getCell(cIndex);
                        li.add(ExcelUtil.getCellValue(cell));
                    }
                    list.add(li);
                }
                dataMap.put(sIndex,list);
            }catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("服务器内部错误，上传失败");
            }
        }

        return dataMap;
    }

    public static Map<Object,List<List<Object>>> readDataFromExcels(Workbook wb,int rowNum) {
        Map<Object,List<List<Object>>> dataMap = new HashMap<>();

        int sheetNumber = wb.getNumberOfSheets();
        for(int sIndex=0;sIndex<sheetNumber;sIndex++){
            List<List<Object>> list = new ArrayList<>();

            //开始解析
            Sheet sheet = wb.getSheetAt(sIndex);     //读取sheet
            int firstRowIndex = sheet.getFirstRowNum() + rowNum;   //从第二行开始读
            int lastRowIndex = sheet.getLastRowNum() + 1; //总行数
            int finalIndex = lastRowIndex;
            if (lastRowIndex == firstRowIndex) {
                throw new RuntimeException("表格为空，请检查数据");
            }
            try {
                for (int rIndex = firstRowIndex; rIndex < lastRowIndex; rIndex++) {
                    //获取行数据:一行为一个对象
                    Row row = sheet.getRow(rIndex);
                    if (row == null) continue;
                    if (ExcelUtil.isRowEmpty(row)) {
                        finalIndex--;
                        continue;
                    }
                    int firstCellIndex = row.getFirstCellNum();  //从0开始
                    int lastCellIndex = row.getLastCellNum();
                    // 遍历所有的列
                    List<Object> li = new ArrayList<Object>();
                    for (int cIndex = firstCellIndex; cIndex < lastCellIndex; cIndex++) {   //遍历列
                        Cell cell = row.getCell(cIndex);
                        li.add(ExcelUtil.getCellValue(cell));
                    }
                    list.add(li);
                }
                dataMap.put(sIndex,list);
            }catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("服务器内部错误，上传失败");
            }
        }

        return dataMap;
    }



}
