package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * 人工Excel数据导入器（Java版本）
 * 用于将用户手工填写的Excel拼接方案转换为JSON格式
 * 移植自CAD版本ManualExcelImporter.cs
 * 
 * 核心功能：
 * 1. 智能列名匹配（支持"零件号"/"图号"、"元件图号"/"NO"等多种表头）
 * 2. 自动查找表头行（在前10行内搜索）
 * 3. 规格标准化处理（φ45×10 → 45x10）
 * 4. 自动分配jlxh（基于"图号+材质+规格"）
 * 5. 生成完整的WeldingPattern和CuttingPattern数据结构
 */
public class ManualExcelImporter {
    
    private static final Logger logger = LoggerFactory.getLogger(ManualExcelImporter.class);
    
    private Consumer<String> logAction;
    private Map<String, String> materialSpecToJlxh; // "图号+材质+规格"到jlxh的映射
    private int nextJlxh; // 下一个可用的jlxh
    
    /**
     * 构造函数
     * @param logAction 日志输出函数
     * @param startJlxh 起始jlxh值（从数据库中已有的最大jlxh+1）
     */
    public ManualExcelImporter(Consumer<String> logAction, int startJlxh) {
        this.logAction = logAction != null ? logAction : (msg -> logger.info(msg));
        this.materialSpecToJlxh = new HashMap<>();
        this.nextJlxh = startJlxh;
        logAction.accept("自动分配jlxh起始值: " + startJlxh);
    }
    
    /**
     * 构造函数（兼容旧代码，默认从1001开始）
     * @param logAction 日志输出函数
     */
    public ManualExcelImporter(Consumer<String> logAction) {
        this(logAction, 1001);
    }
    
    /**
     * 从Excel输入流导入人工拼接方案
     * @param inputStream Excel文件输入流
     * @param fileName 文件名（用于判断格式）
     * @return 导入的结果汇总列表
     */
    public List<ImportedResultSummary> importFromExcel(InputStream inputStream, String fileName) throws Exception {
        List<ImportedResultSummary> results = new ArrayList<>();
        
        try {
            logAction.accept("开始解析Excel文件: " + fileName);
            
            // 根据文件扩展名创建Workbook
            Workbook workbook;
            if (fileName.endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(inputStream);
            } else if (fileName.endsWith(".xls")) {
                workbook = new HSSFWorkbook(inputStream);
            } else {
                throw new Exception("不支持的文件格式，请使用.xls或.xlsx格式");
            }
            
            // 查找拼接方案工作表（落料单）
            Sheet weldingSheet = findWeldingSheet(workbook);
            if (weldingSheet == null) {
                throw new Exception("Excel文件中没有找到落料单/拼接方案工作表");
            }
            
            logAction.accept("落料单工作表: " + weldingSheet.getSheetName());
            
            // 查找切法工作表
            Sheet cuttingSheet = findCuttingSheet(workbook);
            if (cuttingSheet != null) {
                logAction.accept("✓ 找到切法工作表: " + cuttingSheet.getSheetName());
            } else {
                logAction.accept("⚠️ 警告：未找到切法工作表，将只导入落料单数据");
                logAction.accept("   Excel中共有 " + workbook.getNumberOfSheets() + " 个工作表：");
                for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                    logAction.accept("   - " + workbook.getSheetAt(i).getSheetName());
                }
            }
            
            // 解析落料单数据
            List<ExcelRowData> weldingData = parseExcelData(weldingSheet);
            
            if (weldingData.isEmpty()) {
                throw new Exception("落料单工作表中没有有效数据");
            }
            
            logAction.accept("共解析 " + weldingData.size() + " 行落料单数据");
            
            // 解析切法数据（如果存在）
            Map<MaterialSpecKey, List<CuttingMethodData>> cuttingDataBySpec = null;
            if (cuttingSheet != null) {
                cuttingDataBySpec = parseCuttingData(cuttingSheet);
                int totalCuttings = cuttingDataBySpec.values().stream().mapToInt(List::size).sum();
                logAction.accept("共解析 " + totalCuttings + " 条切法数据");
            }
            
            // 按 图号-材质-规格-jlxh 分组
            Map<MaterialSpecKey, List<ExcelRowData>> groupedData = groupDataByMaterialSpec(weldingData);
            
            logAction.accept("分组后共 " + groupedData.size() + " 个材质规格");
            
            // 为每个分组生成JSON结果
            for (Map.Entry<MaterialSpecKey, List<ExcelRowData>> group : groupedData.entrySet()) {
                ImportedResultSummary summary = convertToImportedResult(
                    group.getKey(), 
                    group.getValue(), 
                    cuttingDataBySpec, 
                    fileName
                );
                results.add(summary);
                
                logAction.accept("✓ 生成: " + summary.getMaterial() + " " + summary.getSpecification() + 
                               " (jlxh: " + group.getKey().getJlxh() + ")");
            }
            
            logAction.accept("\n=== 人工数据解析完成 ===");
            logAction.accept("  共生成 " + results.size() + " 个材质规格方案");
            
            workbook.close();
            
        } catch (Exception ex) {
            logAction.accept("✖ Excel解析失败: " + ex.getMessage());
            logger.error("Excel解析失败", ex);
            throw ex;
        }
        
        return results;
    }
    
    /**
     * 查找拼接方案工作表
     */
    private Sheet findWeldingSheet(Workbook workbook) {
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            Sheet sheet = workbook.getSheetAt(i);
            String name = sheet.getSheetName();
            if (name.contains("落") || name.contains("落料") || name.contains("拼接") || name.contains("人工")) {
                return sheet;
            }
        }
        // 如果没找到，返回第一个工作表
        return workbook.getNumberOfSheets() > 0 ? workbook.getSheetAt(0) : null;
    }
    
    /**
     * 查找切法工作表
     */
    private Sheet findCuttingSheet(Workbook workbook) {
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            Sheet sheet = workbook.getSheetAt(i);
            String name = sheet.getSheetName();
            if (name.contains("切法") || name.contains("切割")) {
                return sheet;
            }
        }
        return null;
    }
    
    /**
     * 解析Excel数据
     */
    private List<ExcelRowData> parseExcelData(Sheet sheet) throws Exception {
        List<ExcelRowData> data = new ArrayList<>();
        
        // 查找表头行
        int headerRow = findHeaderRow(sheet);
        if (headerRow == -1) {
            throw new Exception("无法找到表头行，请确保Excel包含：图号、NO、材质、规格、段号、下料长度、数量");
        }
        
        logAction.accept("表头在第 " + (headerRow + 1) + " 行");
        
        // 获取列索引
        Map<String, Integer> columnIndices = getColumnIndices(sheet, headerRow);
        
        // 从表头下一行开始读取数据
        int maxRow = sheet.getLastRowNum();
        for (int rowNum = headerRow + 1; rowNum <= maxRow; rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row == null) continue;
            
            try {
                // 检查是否为空行
                if (isEmptyRow(row, columnIndices)) {
                    continue;
                }
                
                // 读取原始数据
                String rawSpec = getCellValue(row, columnIndices.get("规格"));
                
                ExcelRowData rowData = new ExcelRowData();
                rowData.setRowNumber(rowNum + 1);
                rowData.setFigureNumber(getCellValue(row, columnIndices.get("图号")));
                rowData.setNo(getCellValue(row, columnIndices.get("NO")));
                rowData.setMaterial(getCellValue(row, columnIndices.get("材质")));
                rowData.setSpecification(normalizeSpecification(rawSpec));
                rowData.setSegmentNo(getCellValue(row, columnIndices.get("段号")));
                rowData.setLength(getCellValue(row, columnIndices.get("下料长度")));
                rowData.setQuantity(getCellValue(row, columnIndices.get("数量")));
                
                // 记录规格标准化（如果有变化）
                if (rawSpec != null && !rawSpec.isEmpty() && !rawSpec.equals(rowData.getSpecification())) {
                    logAction.accept("  规格标准化: " + rawSpec + " → " + rowData.getSpecification());
                }
                
                // 获取jlxh（如果Excel中有该列）
                if (columnIndices.containsKey("jlxh")) {
                    rowData.setJlxh(getCellValue(row, columnIndices.get("jlxh")));
                }
                
                // 验证必填字段
                if (isEmpty(rowData.getFigureNumber()) || isEmpty(rowData.getNo()) ||
                    isEmpty(rowData.getMaterial()) || isEmpty(rowData.getSpecification()) ||
                    isEmpty(rowData.getSegmentNo()) || isEmpty(rowData.getLength()) ||
                    isEmpty(rowData.getQuantity())) {
                    logAction.accept("⚠ 第 " + (rowNum + 1) + " 行数据不完整，跳过");
                    continue;
                }
                
                // 如果jlxh为空，自动分配（基于图号+材质+规格）
                if (isEmpty(rowData.getJlxh())) {
                    rowData.setJlxh(assignJlxh(rowData.getFigureNumber(), rowData.getMaterial(), rowData.getSpecification()));
                }
                
                data.add(rowData);
                
            } catch (Exception ex) {
                logAction.accept("⚠ 第 " + (rowNum + 1) + " 行解析失败: " + ex.getMessage());
            }
        }
        
        return data;
    }
    
    /**
     * 查找表头行
     */
    private int findHeaderRow(Sheet sheet) {
        int maxRow = Math.min(10, sheet.getLastRowNum() + 1);
        
        logAction.accept(">>> 开始查找表头行（前" + maxRow + "行）");
        
        for (int rowNum = 0; rowNum < maxRow; rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row == null) continue;
            
            String firstCell = getCellValue(row, 0);
            String secondCell = getCellValue(row, 1);
            String thirdCell = getCellValue(row, 2);
            String fourthCell = getCellValue(row, 3);
            
            logAction.accept("  第" + (rowNum + 1) + "行: [" + firstCell + "] [" + secondCell + "] [" + thirdCell + "] [" + fourthCell + "] ...");
            
            // 查找包含"图号"或"NO"或"零件号"或"元件图号"的行
            if (containsAny(firstCell, "图号", "零件号", "元件") || 
                containsAny(secondCell, "图号", "NO", "元件") ||
                containsAny(thirdCell, "图号", "NO") ||
                containsAny(fourthCell, "图号", "NO", "元件")) {
                logAction.accept("  >>> 找到表头行: 第" + (rowNum + 1) + "行");
                return rowNum;
            }
        }
        
        logAction.accept("  >>> 未找到表头行！");
        return -1;
    }
    
    /**
     * 获取列索引映射
     */
    private Map<String, Integer> getColumnIndices(Sheet sheet, int headerRow) throws Exception {
        Map<String, Integer> indices = new HashMap<>();
        
        // 定义列名映射关系
        Map<String, String[]> columnMappings = new LinkedHashMap<>();
        columnMappings.put("图号", new String[]{"零件号", "图号"});
        columnMappings.put("NO", new String[]{"元件图号", "NO"});
        columnMappings.put("段号", new String[]{"段号"});
        columnMappings.put("材质", new String[]{"材质"});
        columnMappings.put("规格", new String[]{"规格"});
        columnMappings.put("下料长度", new String[]{"下料长度"});
        columnMappings.put("数量", new String[]{"下料数量", "数量"});
        columnMappings.put("jlxh", new String[]{"jlxh", "计料序号"});
        
        Row row = sheet.getRow(headerRow);
        if (row == null) {
            throw new Exception("表头行为空");
        }
        
        int maxCol = row.getLastCellNum();
        
        // 输出所有表头信息用于调试
        logAction.accept(">>> 表头行第" + (headerRow + 1) + "行，共" + maxCol + "列");
        for (int c = 0; c < maxCol; c++) {
            String h = getCellValue(row, c);
            logAction.accept("  列" + (c + 1) + ": [" + h + "]");
        }
        
        Set<Integer> usedColumns = new HashSet<>();
        
        // 第一轮：精确匹配
        logAction.accept(">>> 第一轮：精确匹配");
        for (Map.Entry<String, String[]> mapping : columnMappings.entrySet()) {
            String systemName = mapping.getKey();
            String[] userNames = mapping.getValue();
            
            for (int col = 0; col < maxCol; col++) {
                if (usedColumns.contains(col)) continue;
                
                String header = getCellValue(row, col);
                String headerLower = header.toLowerCase();
                
                for (String userName : userNames) {
                    if (headerLower.equals(userName.toLowerCase())) {
                        indices.put(systemName, col);
                        usedColumns.add(col);
                        logAction.accept("  列映射(精确): [" + header + "] → " + systemName + " (列" + (col + 1) + ")");
                        break;
                    }
                }
                
                if (indices.containsKey(systemName)) break;
            }
        }
        
        // 第二轮：包含匹配
        logAction.accept(">>> 第二轮：包含匹配");
        for (Map.Entry<String, String[]> mapping : columnMappings.entrySet()) {
            String systemName = mapping.getKey();
            if (indices.containsKey(systemName)) continue;
            
            String[] userNames = mapping.getValue();
            
            for (int col = 0; col < maxCol; col++) {
                if (usedColumns.contains(col)) continue;
                
                String header = getCellValue(row, col);
                String headerLower = header.toLowerCase();
                
                for (String userName : userNames) {
                    if (headerLower.contains(userName.toLowerCase())) {
                        indices.put(systemName, col);
                        usedColumns.add(col);
                        logAction.accept("  列映射(包含): [" + header + "] → " + systemName + " (列" + (col + 1) + ")");
                        break;
                    }
                }
                
                if (indices.containsKey(systemName)) break;
            }
        }
        
        // 检查必需列
        String[] requiredColumns = {"图号", "NO", "材质", "规格", "段号", "下料长度", "数量"};
        List<String> missingColumns = new ArrayList<>();
        
        for (String required : requiredColumns) {
            if (!indices.containsKey(required)) {
                String[] possibleNames = columnMappings.get(required);
                missingColumns.add(required + "（可使用：" + String.join("或", possibleNames) + "）");
            }
        }
        
        if (!missingColumns.isEmpty()) {
            logAction.accept("\n>>> 已成功匹配的列：");
            for (Map.Entry<String, Integer> idx : indices.entrySet()) {
                logAction.accept("  " + idx.getKey() + " → 列" + (idx.getValue() + 1));
            }
            
            logAction.accept("\n>>> 未匹配的必需列：");
            for (String missing : missingColumns) {
                logAction.accept("  " + missing);
            }
            
            throw new Exception("未找到必需列: " + String.join(", ", missingColumns));
        }
        
        logAction.accept("\n>>> 所有必需列匹配成功！");
        
        // jlxh为可选列
        if (!indices.containsKey("jlxh")) {
            logAction.accept("Excel中未找到jlxh列，将根据图号+材质+规格自动分配");
        }
        
        return indices;
    }
    
    /**
     * 标准化规格格式
     */
    private String normalizeSpecification(String spec) {
        if (spec == null || spec.trim().isEmpty()) {
            return "";
        }
        
        return spec
            .replace("φφ", "φ")
            .replace("Φ", "φ")
            .replace("×", "x")
            .replace("✕", "x")
            .replace("⨯", "x")
            .replace("∗", "x")
            .replace("＊", "x")
            .replace("X", "x")
            .replace("*", "x")
            .replace("·", "x")
            .replace("•", "x")
            .replace(" ", "")
            .trim();
    }
    
    /**
     * 为图号+材质+规格分配jlxh
     */
    private String assignJlxh(String figureNumber, String material, String specification) {
        String key = figureNumber + "|" + material + "|" + specification;
        
        if (!materialSpecToJlxh.containsKey(key)) {
            materialSpecToJlxh.put(key, String.valueOf(nextJlxh));
            logAction.accept("为 [" + figureNumber + "] [" + material + "] [" + specification + "] 分配 jlxh: " + nextJlxh);
            nextJlxh++;
        }
        
        return materialSpecToJlxh.get(key);
    }
    
    /**
     * 获取单元格值
     */
    private String getCellValue(Row row, int colIndex) {
        if (row == null || colIndex < 0) return "";
        
        Cell cell = row.getCell(colIndex);
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    double value = cell.getNumericCellValue();
                    // 如果是整数，不显示小数点
                    if (value == (long) value) {
                        return String.valueOf((long) value);
                    } else {
                        return String.valueOf(value);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue().trim();
                } catch (Exception e) {
                    return String.valueOf(cell.getNumericCellValue());
                }
            default:
                return "";
        }
    }
    
    /**
     * 检查是否为空行
     */
    private boolean isEmptyRow(Row row, Map<String, Integer> columnIndices) {
        for (Integer col : columnIndices.values()) {
            String value = getCellValue(row, col);
            if (!isEmpty(value)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * 按材质规格分组（与CAD版本一致：按图号+材质+规格+jlxh）
     */
    private Map<MaterialSpecKey, List<ExcelRowData>> groupDataByMaterialSpec(List<ExcelRowData> data) {
        Map<MaterialSpecKey, List<ExcelRowData>> grouped = new LinkedHashMap<>();
        
        for (ExcelRowData row : data) {
            // 使用完整的图号+材质+规格+jlxh作为分组键（与CAD版本一致）
            MaterialSpecKey key = new MaterialSpecKey(
                row.getFigureNumber(),
                row.getMaterial(),
                row.getSpecification(),
                row.getJlxh()
            );
            
            grouped.computeIfAbsent(key, k -> new ArrayList<>()).add(row);
        }
        
        return grouped;
    }
    
    /**
     * 查找切法表的表头行
     */
    private int findCuttingHeaderRow(Sheet sheet) {
        int maxRow = Math.min(10, sheet.getLastRowNum() + 1);
        
        logAction.accept(">>> 开始查找切法表头行（前" + maxRow + "行）");
        
        for (int rowNum = 0; rowNum < maxRow; rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row == null) continue;
            
            String firstCell = getCellValue(row, 0);
            String secondCell = getCellValue(row, 1);
            String thirdCell = getCellValue(row, 2);
            String fourthCell = getCellValue(row, 3);
            String fifthCell = getCellValue(row, 4);
            
            logAction.accept("  第" + (rowNum + 1) + "行: [" + firstCell + "] [" + secondCell + "] [" + thirdCell + "] [" + fourthCell + "] [" + fifthCell + "] ...");
            
            // 切法表的特征：包含"切法"、"编号"、"用料"、"长度"、"数量"、"材质"、"规格"等关键词
            String rowText = firstCell + " " + secondCell + " " + thirdCell + " " + fourthCell + " " + fifthCell;
            
            // 检查是否包含切法表的关键列名
            boolean hasCuttingKeyword = rowText.contains("切法") || rowText.contains("编号");
            boolean hasMaterialKeyword = rowText.contains("材质") || rowText.contains("规格");
            boolean hasLengthKeyword = rowText.contains("长度") || rowText.contains("用料");
            
            if ((hasCuttingKeyword || hasMaterialKeyword) && hasLengthKeyword) {
                logAction.accept("  >>> 找到切法表头行: 第" + (rowNum + 1) + "行");
                return rowNum;
            }
        }
        
        logAction.accept("  >>> 未找到切法表头行！");
        return -1;
    }
    
    /**
     * 解析切法数据（横向格式）
     */
    private Map<MaterialSpecKey, List<CuttingMethodData>> parseCuttingData(Sheet sheet) {
        Map<MaterialSpecKey, List<CuttingMethodData>> result = new LinkedHashMap<>();
        
        // 查找切法表的表头行
        int headerRow = findCuttingHeaderRow(sheet);
        if (headerRow == -1) {
            logAction.accept("⚠ 切法表未找到表头行，跳过");
            return result;
        }
        
        logAction.accept("切法表头在第 " + (headerRow + 1) + " 行");
        
        // 获取固定列的索引
        Map<String, Integer> fixedColumns = new HashMap<>();
        Row headerRowObj = sheet.getRow(headerRow);
        if (headerRowObj == null) return result;
        
        int maxCol = headerRowObj.getLastCellNum();
        
        logAction.accept(">>> 开始解析切法表列名（共" + maxCol + "列）");
        
        for (int col = 0; col < maxCol; col++) {
            String header = getCellValue(headerRowObj, col);
            if (isEmpty(header)) continue;
            
            logAction.accept("  列" + (col + 1) + ": [" + header + "]");
            
            // 更精确的列名匹配
            if ((header.contains("切法") && header.contains("编号")) || header.equals("切法编号") || header.equals("NO")) {
                fixedColumns.put("NO", col);
                logAction.accept("    → 识别为：切法编号");
            } else if (header.contains("用料长度") || header.contains("原材料长度") || header.contains("原料长度")) {
                fixedColumns.put("RawLength", col);
                logAction.accept("    → 识别为：用料长度");
            } else if (header.contains("用料数量") || header.contains("加工数量") || header.contains("产生数量")) {
                fixedColumns.put("ProducedQty", col);
                logAction.accept("    → 识别为：用料数量");
            } else if (header.equals("材质") || header.contains("材质")) {
                fixedColumns.put("Material", col);
                logAction.accept("    → 识别为：材质");
            } else if (header.equals("规格") || header.contains("规格")) {
                fixedColumns.put("Specification", col);
                logAction.accept("    → 识别为：规格");
            }
        }
        
        logAction.accept("\n>>> 切法表列映射结果：");
        for (Map.Entry<String, Integer> col : fixedColumns.entrySet()) {
            logAction.accept("  " + col.getKey() + " → 列" + (col.getValue() + 1));
        }
        
        if (!fixedColumns.containsKey("Material") || !fixedColumns.containsKey("Specification")) {
            logAction.accept("⚠ 切法表缺少材质或规格列");
            return result;
        }
        
        // 读取数据行
        int maxRow = sheet.getLastRowNum();
        for (int rowNum = headerRow + 1; rowNum <= maxRow; rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row == null) continue;
            
            try {
                String material = getCellValue(row, fixedColumns.get("Material"));
                String rawSpec = getCellValue(row, fixedColumns.get("Specification"));
                String normalizedSpec = normalizeSpecification(rawSpec);
                
                if (isEmpty(material) || isEmpty(normalizedSpec)) {
                    continue;
                }
                
                // 记录规格标准化（如果有变化）
                if (!isEmpty(rawSpec) && !rawSpec.equals(normalizedSpec)) {
                    logAction.accept("  切法规格标准化: " + rawSpec + " → " + normalizedSpec);
                }
                
                CuttingMethodData cuttingMethod = new CuttingMethodData();
                cuttingMethod.setRowNumber(rowNum + 1);
                cuttingMethod.setCuttingMethodNo(fixedColumns.containsKey("NO") ? 
                    getCellValue(row, fixedColumns.get("NO")) : String.valueOf(rowNum - headerRow));
                cuttingMethod.setRawMaterialLength(fixedColumns.containsKey("RawLength") ? 
                    getCellValue(row, fixedColumns.get("RawLength")) : "");
                cuttingMethod.setProducedQuantity(fixedColumns.containsKey("ProducedQty") ? 
                    getCellValue(row, fixedColumns.get("ProducedQty")) : "");
                cuttingMethod.setMaterial(material);
                cuttingMethod.setSpecification(normalizedSpec);
                
                // 解析长度-数量对（长度1, 数量1, 长度2, 数量2, ...）
                List<CuttingPartData> parts = new ArrayList<>();
                for (int col = 0; col < maxCol; col++) {
                    String header = getCellValue(headerRowObj, col);
                    
                    if (header.startsWith("长度")) {
                        String lengthValue = getCellValue(row, col);
                        if (!isEmpty(lengthValue)) {
                            // 查找对应的数量列
                            String numberPart = header.replace("长度", "");
                            int quantityCol = -1;
                            
                            for (int qCol = col; qCol < maxCol && qCol <= col + 5; qCol++) {
                                String qHeader = getCellValue(headerRowObj, qCol);
                                if (qHeader.equals("数量" + numberPart)) {
                                    quantityCol = qCol;
                                    break;
                                }
                            }
                            
                            String quantityValue = quantityCol > 0 ? getCellValue(row, quantityCol) : "1";
                            
                            CuttingPartData partData = new CuttingPartData();
                            partData.setLength(lengthValue);
                            partData.setQuantity(quantityValue);
                            parts.add(partData);
                        }
                    }
                }
                cuttingMethod.setParts(parts);
                
                // 分组
                MaterialSpecKey key = new MaterialSpecKey("", material, normalizedSpec, "");
                result.computeIfAbsent(key, k -> new ArrayList<>()).add(cuttingMethod);
                
                logAction.accept("✓ 解析切法: " + material + " " + normalizedSpec + " - 切法" + 
                               cuttingMethod.getCuttingMethodNo() + " (" + parts.size() + "段)");
                
            } catch (Exception ex) {
                logAction.accept("⚠ 第 " + (rowNum + 1) + " 行切法数据解析失败: " + ex.getMessage());
            }
        }
        
        return result;
    }
    
    /**
     * 转换为导入结果
     */
    private ImportedResultSummary convertToImportedResult(
            MaterialSpecKey key,
            List<ExcelRowData> rows,
            Map<MaterialSpecKey, List<CuttingMethodData>> cuttingDataBySpec,
            String sourceFile) {
        
        ImportedResultSummary summary = new ImportedResultSummary();
        summary.setMaterial(key.getMaterial());
        summary.setSpecification(key.getSpecification());
        summary.setSourceFile(sourceFile);
        summary.setImportTime(new Date());
        
        // 构建AlgorithmResultData（完整的JSON结构）
        JSONObject resultData = new JSONObject();
        resultData.put("id", UUID.randomUUID().toString());
        resultData.put("material", key.getMaterial());
        resultData.put("specifications", key.getSpecification());
        
        // 构建Result对象
        JSONObject result = new JSONObject();
        
        // 构建WeldingPattern
        JSONObject weldingPattern = buildWeldingPattern(rows);
        result.put("WeldingPattern", weldingPattern);
        
        // 构建CuttingPattern（如果有切法数据）
        if (cuttingDataBySpec != null) {
            logAction.accept(">>> 开始处理切法数据，cuttingDataBySpec共有 " + cuttingDataBySpec.size() + " 个材质规格");
            
            // 查找匹配的切法数据（按材质+规格匹配）
            MaterialSpecKey matchKey = null;
            for (MaterialSpecKey k : cuttingDataBySpec.keySet()) {
                if (k.getMaterial().equals(key.getMaterial()) && 
                    k.getSpecification().equals(key.getSpecification())) {
                    matchKey = k;
                    break;
                }
            }
            
            if (matchKey != null && !cuttingDataBySpec.get(matchKey).isEmpty()) {
                logAction.accept("  ✓ 找到匹配的切法数据：" + matchKey.getMaterial() + " " + 
                               matchKey.getSpecification() + "，共 " + cuttingDataBySpec.get(matchKey).size() + " 条");
                
                JSONObject cuttingPattern = buildCuttingPattern(cuttingDataBySpec.get(matchKey));
                result.put("CuttingPattern", cuttingPattern);
            } else {
                logAction.accept("  ⚠️ 未找到匹配的切法数据：" + key.getMaterial() + " " + key.getSpecification());
                logAction.accept("     cuttingDataBySpec中的key:");
                for (MaterialSpecKey k : cuttingDataBySpec.keySet()) {
                    logAction.accept("       - " + k.getMaterial() + " " + k.getSpecification());
                }
            }
        } else {
            logAction.accept("⚠️ cuttingDataBySpec为null，没有切法数据");
        }
        
        resultData.put("Result", result);
        
        summary.setResultData(resultData);
        
        return summary;
    }
    
    /**
     * 构建WeldingPattern（与CAD版本一致）
     * 关键逻辑：
     * 1. 按NO分组（每个NO对应一个Pattern）
     * 2. 每个Pattern包含该NO下所有段的长度（空格分隔的字符串）
     * 3. 所有Pattern放在一个WeldingPipe中
     */
    private JSONObject buildWeldingPattern(List<ExcelRowData> rows) {
        JSONObject weldingPattern = new JSONObject();
        JSONArray weldingPipeArray = new JSONArray();
        
        if (rows.isEmpty()) {
            weldingPattern.put("WeldingPipe", weldingPipeArray);
            return weldingPattern;
        }
        
        // 按NO分组
        Map<String, List<ExcelRowData>> byNo = rows.stream()
            .collect(Collectors.groupingBy(
                ExcelRowData::getNo,
                LinkedHashMap::new,
                Collectors.toList()
            ));
        
        // 创建所有Pattern（每个NO对应一个Pattern）
        JSONArray patterns = new JSONArray();
        int totalPipeCount = 0;
        int totalWeldCount = 0;
        int segmentCount = 0;
        
        for (Map.Entry<String, List<ExcelRowData>> noGroup : byNo.entrySet()) {
            String no = noGroup.getKey();
            List<ExcelRowData> noRows = noGroup.getValue();
            
            // 按段号排序
            noRows.sort(Comparator.comparing(r -> parseSegmentNo(r.getSegmentNo())));
            
            // 获取数量（同一NO的数量应该相同）
            int quantity = parseInteger(noRows.get(0).getQuantity());
            
            // 生成 Part 字符串（空格分隔，格式如 "2066 2086 "）
            List<String> partLengths = new ArrayList<>();
            for (ExcelRowData row : noRows) {
                partLengths.add(row.getLength());
            }
            String partStr = String.join(" ", partLengths) + " ";
            
            // 创建Pattern（与算法JSON格式一致）
            JSONObject pattern = new JSONObject();
            pattern.put("Part", partStr);  // 字符串格式，空格分隔
            pattern.put("Number", String.valueOf(quantity));
            
            patterns.add(pattern);
            logAction.accept("  ✓ 创建Pattern #" + patterns.size() + ": NO=" + no + ", Part=\"" + partStr + "\", Number=" + quantity);
            
            totalPipeCount += quantity;
            totalWeldCount += (noRows.size() - 1) * quantity; // 焊口数 = (段数-1) × 数量
            segmentCount = Math.max(segmentCount, noRows.size()); // 取最大段数
        }
        
        // 创建一个WeldingPipe，包含所有Pattern（与算法JSON格式一致）
        ExcelRowData firstRow = rows.get(0);
        JSONObject weldingPipe = new JSONObject();
        weldingPipe.put("FigureNumber", firstRow.getFigureNumber());
        weldingPipe.put("Material", firstRow.getMaterial());
        weldingPipe.put("Length", "");  // 总长度（可选）
        weldingPipe.put("InPipeNumber", String.valueOf(segmentCount));  // 段数
        weldingPipe.put("Jlxh", firstRow.getJlxh());
        weldingPipe.put("Pattern", patterns);
        
        weldingPipeArray.add(weldingPipe);
        
        logAction.accept("  ✓ 创建WeldingPipe: FigureNumber=" + firstRow.getFigureNumber() + 
                       ", Jlxh=" + firstRow.getJlxh() + ", Pattern数=" + patterns.size());
        logAction.accept("    - Material=" + firstRow.getMaterial() + 
                       ", Specification=" + firstRow.getSpecification() + 
                       ", InPipeNumber=" + segmentCount);
        
        // 验证：输出所有Pattern的详细内容
        for (int pi = 0; pi < patterns.size(); pi++) {
            JSONObject p = patterns.getJSONObject(pi);
            logAction.accept("    - Pattern[" + pi + "]: Part=\"" + p.getString("Part") + 
                           "\", Number=" + p.getString("Number"));
        }
        
        weldingPattern.put("WeldingPipe", weldingPipeArray);
        
        return weldingPattern;
    }
    
    /**
     * 构建CuttingPattern（与CAD版本一致）
     */
    private JSONObject buildCuttingPattern(List<CuttingMethodData> cuttingData) {
        JSONObject cuttingPattern = new JSONObject();
        JSONArray cuttingPipeArray = new JSONArray();
        
        for (CuttingMethodData cutting : cuttingData) {
            // 生成 Part 字符串（空格分隔，格式如 "2066 2066 2086 "）
            List<String> partStrings = new ArrayList<>();
            for (CuttingPartData part : cutting.getParts()) {
                int qty = parseInteger(part.getQuantity());
                for (int i = 0; i < qty; i++) {
                    partStrings.add(part.getLength());
                }
            }
            String partStr = String.join(" ", partStrings) + " ";
            
            JSONObject cuttingPipe = new JSONObject();
            cuttingPipe.put("Length", cutting.getRawMaterialLength());  // 字符串格式
            cuttingPipe.put("Part", partStr);  // 空格分隔的字符串
            cuttingPipe.put("TrimLoss", "");  // 人工数据暂不计算余料
            cuttingPipe.put("Number", cutting.getProducedQuantity());  // 字符串格式
            
            cuttingPipeArray.add(cuttingPipe);
            
            logAction.accept("    切法: 原料长度=" + cutting.getRawMaterialLength() + 
                           ", 下料=" + partStr.trim() + 
                           ", 数量=" + cutting.getProducedQuantity());
        }
        
        cuttingPattern.put("CuttingPipe", cuttingPipeArray);
        
        logAction.accept("  ✓ 切法数据转换完成，共 " + cuttingPipeArray.size() + " 条CuttingPipe");
        
        return cuttingPattern;
    }
    
    // ==================== 辅助方法 ====================
    
    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    private boolean containsAny(String str, String... keywords) {
        if (str == null) return false;
        for (String keyword : keywords) {
            if (str.contains(keyword)) return true;
        }
        return false;
    }
    
    private int parseSegmentNo(String segmentNo) {
        if (segmentNo == null) return 0;
        // 提取数字部分（例如："段1" → 1）
        String numStr = segmentNo.replaceAll("\\D", "");
        try {
            return Integer.parseInt(numStr);
        } catch (Exception e) {
            return 0;
        }
    }
    
    private double parseDouble(String str) {
        if (str == null || str.trim().isEmpty()) return 0.0;
        try {
            return Double.parseDouble(str.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }
    
    private int parseInteger(String str) {
        if (str == null || str.trim().isEmpty()) return 0;
        try {
            return Integer.parseInt(str.trim());
        } catch (Exception e) {
            return 0;
        }
    }
    
    // ==================== 内部数据类 ====================
    
    /**
     * Excel行数据
     */
    public static class ExcelRowData {
        private int rowNumber;
        private String figureNumber;
        private String no;
        private String material;
        private String specification;
        private String segmentNo;
        private String length;
        private String quantity;
        private String jlxh;
        
        // Getters and Setters
        public int getRowNumber() { return rowNumber; }
        public void setRowNumber(int rowNumber) { this.rowNumber = rowNumber; }
        
        public String getFigureNumber() { return figureNumber; }
        public void setFigureNumber(String figureNumber) { this.figureNumber = figureNumber; }
        
        public String getNo() { return no; }
        public void setNo(String no) { this.no = no; }
        
        public String getMaterial() { return material; }
        public void setMaterial(String material) { this.material = material; }
        
        public String getSpecification() { return specification; }
        public void setSpecification(String specification) { this.specification = specification; }
        
        public String getSegmentNo() { return segmentNo; }
        public void setSegmentNo(String segmentNo) { this.segmentNo = segmentNo; }
        
        public String getLength() { return length; }
        public void setLength(String length) { this.length = length; }
        
        public String getQuantity() { return quantity; }
        public void setQuantity(String quantity) { this.quantity = quantity; }
        
        public String getJlxh() { return jlxh; }
        public void setJlxh(String jlxh) { this.jlxh = jlxh; }
    }
    
    /**
     * 材质规格键（用于分组）
     */
    public static class MaterialSpecKey {
        private String figureNumber;
        private String material;
        private String specification;
        private String jlxh;
        
        public MaterialSpecKey(String figureNumber, String material, String specification, String jlxh) {
            this.figureNumber = figureNumber;
            this.material = material;
            this.specification = specification;
            this.jlxh = jlxh;
        }
        
        public String getFigureNumber() { return figureNumber; }
        public String getMaterial() { return material; }
        public String getSpecification() { return specification; }
        public String getJlxh() { return jlxh; }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MaterialSpecKey that = (MaterialSpecKey) o;
            return Objects.equals(figureNumber, that.figureNumber) &&
                   Objects.equals(material, that.material) &&
                   Objects.equals(specification, that.specification) &&
                   Objects.equals(jlxh, that.jlxh);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(figureNumber, material, specification, jlxh);
        }
    }
    
    /**
     * 切法数据
     */
    public static class CuttingMethodData {
        private int rowNumber;
        private String cuttingMethodNo;
        private String rawMaterialLength;
        private String producedQuantity;
        private String material;
        private String specification;
        private List<CuttingPartData> parts;
        
        // Getters and Setters
        public int getRowNumber() { return rowNumber; }
        public void setRowNumber(int rowNumber) { this.rowNumber = rowNumber; }
        
        public String getCuttingMethodNo() { return cuttingMethodNo; }
        public void setCuttingMethodNo(String cuttingMethodNo) { this.cuttingMethodNo = cuttingMethodNo; }
        
        public String getRawMaterialLength() { return rawMaterialLength; }
        public void setRawMaterialLength(String rawMaterialLength) { this.rawMaterialLength = rawMaterialLength; }
        
        public String getProducedQuantity() { return producedQuantity; }
        public void setProducedQuantity(String producedQuantity) { this.producedQuantity = producedQuantity; }
        
        public String getMaterial() { return material; }
        public void setMaterial(String material) { this.material = material; }
        
        public String getSpecification() { return specification; }
        public void setSpecification(String specification) { this.specification = specification; }
        
        public List<CuttingPartData> getParts() { return parts; }
        public void setParts(List<CuttingPartData> parts) { this.parts = parts; }
    }
    
    /**
     * 切法段数据
     */
    public static class CuttingPartData {
        private String length;
        private String quantity;
        
        // Getters and Setters
        public String getLength() { return length; }
        public void setLength(String length) { this.length = length; }
        
        public String getQuantity() { return quantity; }
        public void setQuantity(String quantity) { this.quantity = quantity; }
    }
    
    /**
     * 导入结果汇总
     */
    public static class ImportedResultSummary {
        private String material;
        private String specification;
        private String sourceFile;
        private Date importTime;
        private JSONObject resultData;
        
        // Getters and Setters
        public String getMaterial() { return material; }
        public void setMaterial(String material) { this.material = material; }
        
        public String getSpecification() { return specification; }
        public void setSpecification(String specification) { this.specification = specification; }
        
        public String getSourceFile() { return sourceFile; }
        public void setSourceFile(String sourceFile) { this.sourceFile = sourceFile; }
        
        public Date getImportTime() { return importTime; }
        public void setImportTime(Date importTime) { this.importTime = importTime; }
        
        public JSONObject getResultData() { return resultData; }
        public void setResultData(JSONObject resultData) { this.resultData = resultData; }
    }
}

