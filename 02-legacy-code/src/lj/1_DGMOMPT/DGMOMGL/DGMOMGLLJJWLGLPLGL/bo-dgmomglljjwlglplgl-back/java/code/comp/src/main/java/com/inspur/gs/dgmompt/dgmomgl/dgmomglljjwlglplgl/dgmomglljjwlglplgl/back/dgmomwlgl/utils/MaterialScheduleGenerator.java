package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 排料单生成器 - 移植自CAD版本MaterialScheduleExcelGenerator.cs
 * 实现完整的排料单生成逻辑，包括：
 * 1. 多维数量匹配算法（NO分组贪心算法）
 * 2. 磨光任务量计算
 * 3. 倒角内镗计算
 * 4. 通球直径计算（DG1133-2014标准）
 * 5. 弯头精确识别
 */
public class MaterialScheduleGenerator {
    
    private static final Logger logger = LoggerFactory.getLogger(MaterialScheduleGenerator.class);
    
    // 处理日志收集（用于返回给前端显示在浏览器控制台）
    private List<String> processingLogs = new ArrayList<>();
    
    /**
     * 获取处理日志（用于返回给前端）
     */
    public List<String> getProcessingLogs() {
        return processingLogs;
    }
    
    /**
     * 添加处理日志（同时输出到logger和收集列表）
     */
    private void log(String level, String message, Object... args) {
        String formattedMessage = formatMessage(message, args);
        processingLogs.add("[" + level + "] " + formattedMessage);
        
        switch (level) {
            case "INFO":
                logger.info(message, args);
                break;
            case "WARN":
                logger.warn(message, args);
                break;
            case "ERROR":
                logger.error(message, args);
                break;
            default:
                logger.debug(message, args);
        }
    }
    
    private String formatMessage(String message, Object... args) {
        if (args == null || args.length == 0) return message;
        // 简单替换 {} 占位符
        String result = message;
        for (Object arg : args) {
            int idx = result.indexOf("{}");
            if (idx >= 0) {
                result = result.substring(0, idx) + (arg != null ? arg.toString() : "null") + result.substring(idx + 2);
            }
        }
        return result;
    }
    
    // 不锈钢材质集合（需要排除磨光的材质）
    private static final Set<String> STAINLESS_STEEL_SET = new HashSet<>(Arrays.asList(
        "SA-213TP304H", "SA-213TP321H", "SA-213TP347H", "SA-213S30432",
        "SA-213TP347HFG", "12Cr18Ni9", "06Cr19Ni10", "SA-213TP310HCbN",
        "S31008", "SA-213TP316H", "SA-182F316", "SA-213TP316",
        "SB-167N06600", "06Cr25Ni20"
    ));
    
    private String projectNo;
    private List<String> jobNumbers;
    private JSONObject algorithmResults;
    private JSONObject partGeoDataMap;
    private JSONArray manualArgonOptions;
    private Map<String, Boolean> manualArgonSelections = new HashMap<>();
    
    // 按长度匹配的手氩选择：key = partNo|material|spec|length
    private Map<String, Boolean> manualArgonByLength = new HashMap<>();
    
    // 缓存规范化零件号到几何数据的映射
    private Map<String, JSONObject> normalizedPartGeoCache = new HashMap<>();
    
    // 自然排序比较器（与CAD版本BOM树顺序一致）
    private static final Comparator<String> NATURAL_ORDER_COMPARATOR = new NaturalOrderComparator();
    
    public MaterialScheduleGenerator(String projectNo, List<String> jobNumbers,
                                     JSONObject algorithmResults, JSONObject partGeoDataMap,
                                     JSONArray manualArgonOptions) {
        this.projectNo = projectNo;
        this.jobNumbers = jobNumbers;
        this.algorithmResults = algorithmResults;
        this.partGeoDataMap = partGeoDataMap;
        this.manualArgonOptions = manualArgonOptions;
        
        // 初始化规范化零件号缓存
        initNormalizedPartGeoCache();
        
        // 解析手氩选择
        // 由于前端的elementNo和后端贪心算法生成的elementNo可能不一致，
        // 改为按 零件号+材质+规格+长度 来匹配（更可靠）
        if (manualArgonOptions != null) {
            logger.info("解析手氩选择，共 {} 条", manualArgonOptions.size());
            for (int i = 0; i < manualArgonOptions.size(); i++) {
                JSONObject opt = manualArgonOptions.getJSONObject(i);
                String partNo = normalizePartNo(opt.getString("partNo"));
                String material = opt.getString("material");
                String spec = opt.getString("spec");
                double length = opt.getDoubleValue("length");
                boolean isManualArgon = "手氩".equals(opt.getString("weldingType"));
                
                // 按长度匹配（更精确）
                String keyByLength = buildManualArgonKeyByLength(partNo, material, spec, length);
                manualArgonByLength.put(keyByLength, isManualArgon);
                
                // 也保留原有的按段号匹配（兼容性）
                String key = buildManualArgonKey(
                    partNo,
                    opt.getString("elementNo"),
                    material,
                    spec,
                    opt.getIntValue("segmentNo")
                );
                manualArgonSelections.put(key, isManualArgon);
                
                if (isManualArgon) {
                    logger.debug("手氩选择: 零件={}, 材质={}, 规格={}, 长度={}", partNo, material, spec, length);
                }
            }
        }
    }
    
    /**
     * 规范化零件号：去掉后缀 [x/y]，保留基础零件号
     * 例如：'43S211-1-1[1/1]' -> '43S211-1-1'
     */
    private String normalizePartNo(String partNo) {
        if (partNo == null || partNo.isEmpty()) return "";
        // 去掉 [x/y] 后缀
        int bracketIndex = partNo.indexOf('[');
        if (bracketIndex > 0) {
            return partNo.substring(0, bracketIndex).trim();
        }
        return partNo.trim();
    }
    
    /**
     * 初始化规范化零件号缓存
     * 将partGeoDataMap中所有零件号都规范化后存入缓存
     */
    private void initNormalizedPartGeoCache() {
        if (partGeoDataMap == null) return;
        
        for (String key : partGeoDataMap.keySet()) {
            JSONObject geoData = partGeoDataMap.getJSONObject(key);
            if (geoData != null) {
                // 存储原始key
                normalizedPartGeoCache.put(key, geoData);
                
                // 存储规范化后的key
                String normalizedKey = normalizePartNo(key);
                if (!normalizedKey.equals(key)) {
                    normalizedPartGeoCache.put(normalizedKey, geoData);
                }
                
                // 也存储几何数据中的Name字段对应的key
                String geoDataName = geoData.getString("Name");
                if (geoDataName != null && !geoDataName.isEmpty()) {
                    normalizedPartGeoCache.put(geoDataName, geoData);
                    String normalizedName = normalizePartNo(geoDataName);
                    if (!normalizedName.equals(geoDataName)) {
                        normalizedPartGeoCache.put(normalizedName, geoData);
                    }
                }
            }
        }
        
        logger.info("初始化零件几何数据缓存完成，共 {} 个条目", normalizedPartGeoCache.size());
    }
    
    /**
     * 根据零件号获取几何数据（忽略后缀匹配）
     * 支持查询 '43S211-1-1' 或 '43S211-1-1[1/1]' 都能找到数据
     */
    private JSONObject getPartGeoData(String partNo) {
        if (partNo == null || partNo.isEmpty()) return null;
        
        // 1. 直接从缓存查找
        JSONObject result = normalizedPartGeoCache.get(partNo);
        if (result != null) return result;
        
        // 2. 尝试规范化后查找
        String normalizedPartNo = normalizePartNo(partNo);
        result = normalizedPartGeoCache.get(normalizedPartNo);
        if (result != null) return result;
        
        // 3. 遍历查找（忽略大小写和后缀）
        for (String key : normalizedPartGeoCache.keySet()) {
            if (normalizePartNo(key).equalsIgnoreCase(normalizedPartNo)) {
                return normalizedPartGeoCache.get(key);
            }
        }
        
        logger.debug("未找到零件 {} 的几何数据", partNo);
        return null;
    }
    
    /**
     * 生成排料单Excel
     * @return Excel文件的字节数组
     */
    public byte[] generateExcel() throws Exception {
        log("INFO", "========== 开始生成排料单Excel ==========");
        log("INFO", "部件图号: {}", projectNo);
        log("INFO", "算法结果规格数: {}", algorithmResults != null ? algorithmResults.size() : 0);
        log("INFO", "零件几何数据数: {}", partGeoDataMap != null ? partGeoDataMap.size() : 0);
        log("INFO", "手氩选择数: {}", manualArgonOptions != null ? manualArgonOptions.size() : 0);
        
        XSSFWorkbook workbook = new XSSFWorkbook();
        
        // 创建落料单工作表
        log("INFO", "步骤1: 创建落料单工作表...");
        Sheet blankingSheet = workbook.createSheet("落料单");
        createBlankingSheetHeader(blankingSheet, workbook);
        
        // 创建切法工作表
        log("INFO", "步骤2: 创建切法工作表...");
        Sheet cuttingSheet = workbook.createSheet("切法");
        createCuttingSheetHeader(cuttingSheet, workbook);
        
        // 填充数据
        log("INFO", "步骤3: 填充落料单数据（多维数量匹配算法）...");
        int blankingRowNum = fillBlankingSheetData(blankingSheet);
        log("INFO", "  落料单数据填充完成，共 {} 行", blankingRowNum - 1);
        
        log("INFO", "步骤4: 填充切法数据...");
        int cuttingRowNum = fillCuttingSheetData(cuttingSheet);
        log("INFO", "  切法数据填充完成，共 {} 行", cuttingRowNum - 1);
        
        // 磨光任务量计算
        log("INFO", "步骤5: 计算磨光任务量...");
        calculatePolishingTasks(blankingSheet);
        
        // 修正右侧焊口（与Python版本一致）
        log("INFO", "步骤6: 修正右侧焊口...");
        correctRightWeldJoint(blankingSheet);
        
        // 倒角内镗计算
        log("INFO", "步骤7: 计算倒角内镗...");
        calculateChamferAndBoring(blankingSheet);
        
        // 自动调整列宽
        for (int i = 0; i < 25; i++) {
            blankingSheet.autoSizeColumn(i);
        }
        for (int i = 0; i < 17; i++) {
            cuttingSheet.autoSizeColumn(i);
        }
        
        // 写入字节数组
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();
        
        log("INFO", "========== 排料单Excel生成完成 ==========");
        log("INFO", "共收集 {} 条处理日志", processingLogs.size());
        return baos.toByteArray();
    }
    
    /**
     * 创建落料单表头（25列）
     */
    private void createBlankingSheetHeader(Sheet sheet, XSSFWorkbook workbook) {
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        String[] headers = {
            "工号", "部件图号", "零件号", "元件图号", "段号", "材质", "规格", "代用情况",
            "下料长度", "下料数量", "左倒角", "左内镗", "右倒角", "右内镗",
            "左磨光", "右磨光", "左缩口", "右缩口", "右侧焊口", "弯头数",
            "挤压数", "是否手弯", "弯管半径", "通球直径", "焊缝类型", "备注"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
    }
    
    /**
     * 创建切法表头（17列）
     */
    private void createCuttingSheetHeader(Sheet sheet, XSSFWorkbook workbook) {
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        String[] headers = {
            "切法编号", "用料长度", "用料数量", "材质", "规格",
            "长度1", "数量1", "长度2", "数量2", "长度3", "数量3",
            "长度4", "数量4", "长度5", "数量5", "长度6", "数量6"
        };

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
    }
    
    /**
     * 填充落料单数据 - 与CAD版本一致，基于partGeoDataMap遍历所有零件
     * 关键改动：CAD版本遍历componentData.Data中所有零件，而不是从algorithmResults提取
     */
    private int fillBlankingSheetData(Sheet sheet) {
        int rowNum = 1;
        
        // ===== 关键修改：与CAD版本一致，从partGeoDataMap获取所有零件 =====
        if (partGeoDataMap == null || partGeoDataMap.isEmpty()) {
            logger.warn("零件几何数据(partGeoDataMap)为空，无法生成落料单");
            return rowNum;
        }
        
        logger.info("开始填充落料单数据（CAD版本逻辑）");
        logger.info("  - partGeoDataMap包含 {} 个零件", partGeoDataMap.size());
        logger.info("  - algorithmResults包含 {} 个规格", algorithmResults != null ? algorithmResults.size() : 0);
        
        // 收集所有已处理的零件
        Set<String> processedParts = new HashSet<>();
        
        // ===== 关键：对零件号进行自然排序（与CAD版本BOM树顺序一致）=====
        List<String> sortedPartNos = new ArrayList<>(partGeoDataMap.keySet());
        sortedPartNos.sort(NATURAL_ORDER_COMPARATOR);
        logger.info("零件号已按自然排序排列，前5个: {}", 
            sortedPartNos.subList(0, Math.min(5, sortedPartNos.size())));
        
        // ===== 主循环：按排序后的顺序遍历零件 =====
        for (String partNo : sortedPartNos) {
            JSONObject geoData = partGeoDataMap.getJSONObject(partNo);
            if (geoData == null) {
                logger.debug("零件 {} 的几何数据为空，跳过", partNo);
                continue;
            }
            
            // 清理零件号
            String cleanPartNo = cleanPartNumber(partNo);
            if (processedParts.contains(cleanPartNo)) {
                logger.debug("零件 {} 已处理，跳过", cleanPartNo);
                continue;
            }
            processedParts.add(cleanPartNo);
            
            logger.info("处理零件: {} (原始: {})", cleanPartNo, partNo);
            
            // 检查PipeList
            JSONObject pipeList = geoData.getJSONObject("PipeList");
            if (pipeList == null) pipeList = geoData.getJSONObject("pipeList");
            if (pipeList == null || pipeList.isEmpty()) {
                logger.warn("零件 {} 没有PipeList数据", cleanPartNo);
                continue;
            }
            
            logger.info("零件 {} 包含 {} 个管段", cleanPartNo, pipeList.size());
            
            // 为该零件生成料单行
            rowNum = generatePartRows(sheet, rowNum, cleanPartNo);
        }
        
        // ===== 补充：检查算法结果中是否有额外零件 =====
        if (algorithmResults != null && !algorithmResults.isEmpty()) {
            Set<String> partsFromAlgorithm = extractPartsFromAlgorithmResults();
            for (String algPartNo : partsFromAlgorithm) {
                String cleanPartNo = cleanPartNumber(algPartNo);
                if (!processedParts.contains(cleanPartNo)) {
                    logger.info("从算法结果发现额外零件: {}", cleanPartNo);
                    processedParts.add(cleanPartNo);
                    rowNum = generatePartRows(sheet, rowNum, cleanPartNo);
                }
            }
        }
        
        logger.info("落料单数据填充完成，共处理 {} 个零件，生成 {} 行", processedParts.size(), rowNum - 1);
        return rowNum;
    }
    
    /**
     * 从算法结果中提取所有零件号
     * 与CAD版本一致：从WeldingPattern.WeldingPipe[]中提取FigureNumber
     */
    private Set<String> extractPartsFromAlgorithmResults() {
        Set<String> parts = new HashSet<>();
        if (algorithmResults == null) return parts;
        
        for (String specKey : algorithmResults.keySet()) {
            JSONObject specResult = algorithmResults.getJSONObject(specKey);
            if (specResult == null) continue;
            
            // getWeldingPatterns现在直接返回WeldingPipe数组
            JSONArray weldingPipes = getWeldingPatterns(specResult);
            if (weldingPipes == null) continue;
            
            for (int i = 0; i < weldingPipes.size(); i++) {
                JSONObject pipe = weldingPipes.getJSONObject(i);
                if (pipe == null) continue;
                
                // 从WeldingPipe中获取零件号（FigureNumber字段）
                String pipeId = pipe.getString("FigureNumber");
                if (pipeId == null) pipeId = pipe.getString("figureNumber");
                if (pipeId == null) pipeId = pipe.getString("Id");
                if (pipeId == null) pipeId = pipe.getString("id");
                
                if (pipeId != null) {
                    String partNo = pipeId.split("_")[0];
                    parts.add(cleanPartNumber(partNo));
                }
            }
        }
        return parts;
    }
    
    /**
     * 从specResult中获取WeldingPipe数组（与CAD版本一致）
     * CAD版本结构：Result.WeldingPattern.WeldingPipe[]
     * 每个WeldingPipe包含：FigureNumber(零件号), jlxh, Pattern[]
     * 
     * 前端传递的数据结构：
     * - weldingPatterns: [{ WeldingPipe: [...] }]  // 是WeldingPattern对象数组，不是WeldingPipe数组！
     * 
     * 支持多种数据结构：
     * 1. specResult.weldingPatterns[].WeldingPipe (前端处理后的格式)
     * 2. specResult.result.WeldingPattern.WeldingPipe (CAD原始结构)
     * 3. specResult.result.Result.WeldingPattern.WeldingPipe
     * 4. specResult.actualResult.WeldingPattern.WeldingPipe
     */
    private JSONArray getWeldingPatterns(JSONObject specResult) {
        JSONArray weldingPipes = null;
        
        // 1. 尝试从weldingPatterns数组中提取WeldingPipe
        // 前端传递的格式: weldingPatterns = [{ WeldingPipe: [...] }]
        JSONArray weldingPatternsArr = specResult.getJSONArray("weldingPatterns");
        if (weldingPatternsArr != null && !weldingPatternsArr.isEmpty()) {
            // 遍历每个WeldingPattern对象，提取WeldingPipe
            JSONArray allWeldingPipes = new JSONArray();
            for (int i = 0; i < weldingPatternsArr.size(); i++) {
                Object item = weldingPatternsArr.get(i);
                if (item instanceof JSONObject) {
                    JSONObject wpObj = (JSONObject) item;
                    JSONArray pipes = wpObj.getJSONArray("WeldingPipe");
                    if (pipes == null) pipes = wpObj.getJSONArray("weldingPipe");
                    if (pipes != null) {
                        allWeldingPipes.addAll(pipes);
                        logger.debug("从weldingPatterns[{}]提取到{}个WeldingPipe", i, pipes.size());
                    }
                }
            }
            if (!allWeldingPipes.isEmpty()) {
                logger.debug("从weldingPatterns数组获取到共{}个WeldingPipe", allWeldingPipes.size());
                return allWeldingPipes;
            }
        }
        
        // 2. 尝试从result.WeldingPattern.WeldingPipe获取 (CAD原始结构)
        JSONObject resultObj = specResult.getJSONObject("result");
        if (resultObj != null) {
            // CAD结构：WeldingPattern是对象，包含WeldingPipe数组
            JSONObject weldingPatternObj = resultObj.getJSONObject("WeldingPattern");
            if (weldingPatternObj == null) weldingPatternObj = resultObj.getJSONObject("weldingPattern");
            if (weldingPatternObj != null) {
                weldingPipes = weldingPatternObj.getJSONArray("WeldingPipe");
                if (weldingPipes == null) weldingPipes = weldingPatternObj.getJSONArray("weldingPipe");
                if (weldingPipes != null && !weldingPipes.isEmpty()) {
                    logger.debug("从result.WeldingPattern.WeldingPipe获取数据，共{}条", weldingPipes.size());
                    return weldingPipes;
                }
            }
            
            // 3. 尝试从result.Result.WeldingPattern.WeldingPipe获取
            JSONObject innerResult = resultObj.getJSONObject("Result");
            if (innerResult == null) innerResult = resultObj.getJSONObject("result");
            if (innerResult != null) {
                weldingPatternObj = innerResult.getJSONObject("WeldingPattern");
                if (weldingPatternObj == null) weldingPatternObj = innerResult.getJSONObject("weldingPattern");
                if (weldingPatternObj != null) {
                    weldingPipes = weldingPatternObj.getJSONArray("WeldingPipe");
                    if (weldingPipes == null) weldingPipes = weldingPatternObj.getJSONArray("weldingPipe");
                    if (weldingPipes != null && !weldingPipes.isEmpty()) {
                        logger.debug("从result.Result.WeldingPattern.WeldingPipe获取数据，共{}条", weldingPipes.size());
                        return weldingPipes;
                    }
                }
            }
        }
        
        // 4. 尝试从actualResult.WeldingPattern.WeldingPipe获取
        JSONObject actualResult = specResult.getJSONObject("actualResult");
        if (actualResult != null) {
            JSONObject weldingPatternObj = actualResult.getJSONObject("WeldingPattern");
            if (weldingPatternObj == null) weldingPatternObj = actualResult.getJSONObject("weldingPattern");
            if (weldingPatternObj != null) {
                weldingPipes = weldingPatternObj.getJSONArray("WeldingPipe");
                if (weldingPipes == null) weldingPipes = weldingPatternObj.getJSONArray("weldingPipe");
                if (weldingPipes != null && !weldingPipes.isEmpty()) {
                    logger.debug("从actualResult.WeldingPattern.WeldingPipe获取数据，共{}条", weldingPipes.size());
                    return weldingPipes;
                }
            }
        }
        
        logger.warn("未找到WeldingPattern.WeldingPipe数据");
        return null;
    }
    
    /**
     * 为一个零件生成料单行 - 使用多维数量匹配算法
     */
    private int generatePartRows(Sheet sheet, int startRow, String partNo) {
        int row = startRow;
        
        // 1. 收集该零件的所有段信息
        List<PartSegment> segments = collectPartSegments(partNo);
        if (segments.isEmpty()) {
            logger.warn("零件 {} 没有找到段信息", partNo);
            return row;
        }
        
        logger.info("零件 {} 收集到 {} 个segment", partNo, segments.size());
        
        // 2. 为每个segment创建分配器
        List<SegmentAllocator> allocators = new ArrayList<>();
        for (int i = 0; i < segments.size(); i++) {
            PartSegment seg = segments.get(i);
            if (seg.patterns != null && !seg.patterns.isEmpty()) {
                SegmentAllocator allocator = new SegmentAllocator();
                allocator.segmentIndex = i;
                allocator.segment = seg;
                allocator.patterns = new ArrayList<>();
                allocator.currentPatternIndex = 0;
                
                for (JSONObject pattern : seg.patterns) {
                    PatternInfo info = new PatternInfo();
                    info.originalQty = pattern.getIntValue("Number");
                    info.remainingQty = info.originalQty;
                    info.pattern = pattern;
                    allocator.patterns.add(info);
                }
                
                allocators.add(allocator);
            }
        }
        
        if (allocators.isEmpty()) {
            logger.warn("零件 {} 没有可用的分配器", partNo);
            return row;
        }
        
        // 3. 贪心算法：生成NO分组
        List<NOAllocation> noAllocations = new ArrayList<>();
        int noCounter = 1;
        
        logger.info("开始贪心匹配...");
        
        while (true) {
            // 找到所有segment当前可提供的最小数量
            int minAvailable = Integer.MAX_VALUE;
            boolean allExhausted = true;
            
            for (SegmentAllocator allocator : allocators) {
                int available = allocator.getCurrentAvailable();
                if (available > 0) {
                    allExhausted = false;
                    minAvailable = Math.min(minAvailable, available);
                }
            }
            
            if (allExhausted || minAvailable == 0 || minAvailable == Integer.MAX_VALUE) {
                logger.info("分配完成，共生成 {} 个NO", noAllocations.size());
                break;
            }
            
            // 创建一个新的NO
            NOAllocation noAlloc = new NOAllocation();
            noAlloc.noNumber = noCounter++;
            noAlloc.quantity = minAvailable;
            noAlloc.segmentAllocations = new ArrayList<>();
            
            logger.info("[No{}] 分配 {} 支", noAlloc.noNumber, minAvailable);
            
            // 从每个segment分配这个数量
            for (SegmentAllocator allocator : allocators) {
                SegmentAllocation segAlloc = allocator.allocate(minAvailable);
                if (segAlloc != null) {
                    noAlloc.segmentAllocations.add(segAlloc);
                }
            }
            
            noAllocations.add(noAlloc);
        }
        
        if (noAllocations.isEmpty()) {
            logger.warn("零件 {} 未生成任何NO", partNo);
            return row;
        }
        
        // 4. 为每个NO生成料单行（使用智能匹配获取几何数据）
        JSONObject partGeoData = getPartGeoData(partNo);
        if (partGeoData != null) {
            logger.debug("找到零件 {} 的几何数据", partNo);
        } else {
            logger.warn("未找到零件 {} 的几何数据，弯头识别和通球直径计算可能不准确", partNo);
        }
        
        for (NOAllocation noAlloc : noAllocations) {
            String elementNo = "No" + noAlloc.noNumber;
            int segmentNo = 1;
            
            // 计算该NO的最小通球直径
            String minimumBallDiameter = calculateMinimumBallDiameterForNO(segments, noAlloc, partGeoData);
            
            for (SegmentAllocation segAlloc : noAlloc.segmentAllocations) {
                PartSegment segment = segAlloc.segment;
                
                for (PatternUsage usage : segAlloc.patternUsages) {
                    JSONObject selectedPattern = usage.pattern;
                    String partStr = selectedPattern.getString("Part");
                    if (partStr == null) continue;
                    
                    String[] lengths = partStr.trim().split("\\s+");
                    double currentPositionInPipe = 0;
                    
                    for (String lengthStr : lengths) {
                        if (lengthStr.isEmpty()) continue;
                        
                        double length = 0;
                        try {
                            length = Double.parseDouble(lengthStr);
                        } catch (NumberFormatException e) {
                            continue;
                        }
                        
                        // 弯头识别
                        List<Double> elbowRadii = getElbowRadiiInSegment(partGeoData, segment.pipeListKey, 
                            currentPositionInPipe, length);
                        int elbowCount = elbowRadii.size();
                        String bendRadius = formatBendRadius(elbowRadii);
                        
                        // 判断焊接类型（传入长度用于精确匹配）
                        String weldType = getWeldingType(partNo, elementNo, segmentNo, 
                            segment.material, segment.specification, length);
                        
                        // 右侧焊口（最后一段不填）
                        boolean isLastSegment = (segAlloc == noAlloc.segmentAllocations.get(noAlloc.segmentAllocations.size() - 1) 
                            && usage == segAlloc.patternUsages.get(segAlloc.patternUsages.size() - 1)
                            && lengthStr.equals(lengths[lengths.length - 1]));
                        String rightWeldType = isLastSegment ? "" : weldType;
                        
                        // 是否手弯
                        String isHandBend = "";
                        if (!bendRadius.isEmpty()) {
                            isHandBend = "手氩".equals(rightWeldType) ? "1" : "0";
                        }
                        
                        // 填充行数据
                        Row dataRow = sheet.createRow(row);
                        int col = 0;
                        
                        dataRow.createCell(col++).setCellValue(jobNumbers != null && !jobNumbers.isEmpty() ? jobNumbers.get(0) : ""); // 工号
                        dataRow.createCell(col++).setCellValue(cleanComponentNumber(projectNo)); // 部件图号
                        dataRow.createCell(col++).setCellValue(partNo); // 零件号
                        dataRow.createCell(col++).setCellValue(elementNo); // 元件图号
                        dataRow.createCell(col++).setCellValue(segmentNo); // 段号
                        dataRow.createCell(col++).setCellValue(normalizeMaterial(segment.material)); // 材质
                        dataRow.createCell(col++).setCellValue(convertSpecificationForExport(segment.specification)); // 规格
                        dataRow.createCell(col++).setCellValue(""); // 代用情况
                        dataRow.createCell(col++).setCellValue(length); // 下料长度
                        dataRow.createCell(col++).setCellValue(usage.usedQty); // 下料数量
                        dataRow.createCell(col++).setCellValue(""); // 左倒角
                        dataRow.createCell(col++).setCellValue(""); // 左内镗
                        dataRow.createCell(col++).setCellValue(""); // 右倒角
                        dataRow.createCell(col++).setCellValue(""); // 右内镗
                        dataRow.createCell(col++).setCellValue(""); // 左磨光
                        dataRow.createCell(col++).setCellValue(""); // 右磨光
                        dataRow.createCell(col++).setCellValue(""); // 左缩口
                        dataRow.createCell(col++).setCellValue(""); // 右缩口
                        dataRow.createCell(col++).setCellValue(rightWeldType); // 右侧焊口
                        dataRow.createCell(col++).setCellValue(elbowCount > 0 ? String.valueOf(elbowCount) : ""); // 弯头数
                        dataRow.createCell(col++).setCellValue(""); // 挤压数
                        dataRow.createCell(col++).setCellValue(isHandBend); // 是否手弯
                        dataRow.createCell(col++).setCellValue(bendRadius); // 弯管半径
                        // 通球直径只在段号1填写
                        dataRow.createCell(col++).setCellValue(segmentNo == 1 ? minimumBallDiameter : ""); // 通球直径
                        dataRow.createCell(col++).setCellValue("C"); // 焊缝类型（固定为C）
                        dataRow.createCell(col++).setCellValue(""); // 备注
                        
                        currentPositionInPipe += length;
                        segmentNo++;
                        row++;
                    }
                }
            }
        }
        
        return row;
    }
    
    /**
     * 收集零件的所有段信息 - 与CAD版本一致
     * CAD版本逻辑：按材质+规格匹配WeldingPipe，而不是按pipeListKey
     */
    private List<PartSegment> collectPartSegments(String partNo) {
        List<PartSegment> segments = new ArrayList<>();
        
        log("INFO", "========== 收集零件 {} 的段信息 ==========", partNo);
        
        // ===== 步骤1：从算法结果收集该零件的所有WeldingPipe =====
        // CAD版本逻辑：先收集所有WeldingPipe，按jlxh排序
        List<WeldingPipeInfo> allWeldingPipes = new ArrayList<>();
        
        if (algorithmResults != null && !algorithmResults.isEmpty()) {
            log("INFO", "[步骤1] 从算法结果收集WeldingPipe，共 {} 个规格", algorithmResults.size());
            
            for (String specKey : algorithmResults.keySet()) {
                JSONObject specResult = algorithmResults.getJSONObject(specKey);
                if (specResult == null) continue;
                
                // 获取材质规格信息
                JSONObject problem = specResult.getJSONObject("problem");
                String algMaterial = "";
                String algSpec = "";
                
                if (problem != null) {
                    algMaterial = problem.getString("mommaterial");
                    if (algMaterial == null) algMaterial = "";
                    String outsideDiameter = problem.getString("momoutsidediameter");
                    String wallThickness = problem.getString("momwallthickness");
                    if (outsideDiameter == null) outsideDiameter = "";
                    if (wallThickness == null) wallThickness = "";
                    algSpec = outsideDiameter + "×" + wallThickness;
                    
                    log("INFO", "  规格 {}: 材质={}, 规格={}", specKey, algMaterial, algSpec);
                }
                
                // 获取WeldingPipe数组
                JSONArray weldingPipes = getWeldingPatterns(specResult);
                if (weldingPipes == null || weldingPipes.isEmpty()) {
                    log("WARN", "  规格 {} 无WeldingPipe数据", specKey);
                    continue;
                }
                
                log("INFO", "  规格 {} 有 {} 个WeldingPipe", specKey, weldingPipes.size());
                
                for (int i = 0; i < weldingPipes.size(); i++) {
                    JSONObject pipe = weldingPipes.getJSONObject(i);
                    if (pipe == null) continue;
                    
                    // 获取零件号
                    String pipeId = pipe.getString("FigureNumber");
                    if (pipeId == null) pipeId = pipe.getString("figureNumber");
                    if (pipeId == null) continue;
                    
                    String cleanPipePartNo = cleanPartNumber(pipeId);
                    
                    // 只收集该零件的WeldingPipe
                    if (cleanPipePartNo.equals(partNo)) {
                        String jlxh = pipe.getString("Jlxh");
                        if (jlxh == null) jlxh = pipe.getString("jlxh");
                        if (jlxh == null) jlxh = "0";
                        
                        // ===== 关键：从WeldingPipe获取材质，而不是从problem =====
                        // WeldingPipe中有自己的Material字段，与几何数据的材质应该一致
                        String pipeMaterial = pipe.getString("Material");
                        if (pipeMaterial == null) pipeMaterial = pipe.getString("material");
                        if (pipeMaterial == null || pipeMaterial.isEmpty()) {
                            pipeMaterial = algMaterial;  // 回退到problem中的材质
                        }
                        
                        // 收集Pattern数组
                        List<JSONObject> patterns = new ArrayList<>();
                        JSONArray pipePatterns = pipe.getJSONArray("Pattern");
                        if (pipePatterns == null) pipePatterns = pipe.getJSONArray("pattern");
                        
                        if (pipePatterns != null && !pipePatterns.isEmpty()) {
                            for (int p = 0; p < pipePatterns.size(); p++) {
                                JSONObject srcPattern = pipePatterns.getJSONObject(p);
                                if (srcPattern != null) {
                                    patterns.add(srcPattern);
                                    log("INFO", "    Pattern[{}]: Part=\"{}\", Number={}", 
                                        p, srcPattern.getString("Part"), srcPattern.get("Number"));
                                }
                            }
                        }
                        
                        WeldingPipeInfo wpInfo = new WeldingPipeInfo();
                        wpInfo.jlxh = jlxh;
                        wpInfo.material = pipeMaterial;  // 使用WeldingPipe的材质
                        wpInfo.spec = algSpec;
                        wpInfo.patterns = patterns;
                        allWeldingPipes.add(wpInfo);
                        
                        log("INFO", "  ✓ 收集WeldingPipe: 零件={}, jlxh={}, 材质={}, 规格={}, Pattern数={}", 
                            pipeId, jlxh, pipeMaterial, algSpec, patterns.size());
                    }
                }
            }
        } else {
            log("WARN", "[步骤1] algorithmResults 为空或无数据");
        }
        
        // 按jlxh排序
        allWeldingPipes.sort((a, b) -> {
            int jlxhA = 0, jlxhB = 0;
            try { jlxhA = Integer.parseInt(a.jlxh); } catch (Exception e) {}
            try { jlxhB = Integer.parseInt(b.jlxh); } catch (Exception e) {}
            return Integer.compare(jlxhA, jlxhB);
        });
        
        log("INFO", "[步骤1完成] 零件 {} 从算法结果收集到 {} 个WeldingPipe", partNo, allWeldingPipes.size());
        for (int i = 0; i < allWeldingPipes.size(); i++) {
            WeldingPipeInfo wp = allWeldingPipes.get(i);
            log("INFO", "  WeldingPipe[{}]: jlxh={}, 材质=\"{}\", 规格=\"{}\", Pattern数={}", 
                i, wp.jlxh, wp.material, wp.spec, wp.patterns.size());
        }
        
        // ===== 步骤2：从几何数据按PipeList顺序匹配WeldingPipe =====
        // CAD版本逻辑：遍历PipeList，按材质+规格匹配WeldingPipe
        log("INFO", "[步骤2] 从几何数据按PipeList顺序匹配WeldingPipe");
        
        JSONObject geoData = getPartGeoData(partNo);
        Set<Integer> usedWeldingPipes = new HashSet<>();
        
        if (geoData != null) {
            JSONObject pipeList = geoData.getJSONObject("PipeList");
            if (pipeList == null) pipeList = geoData.getJSONObject("pipeList");
            
            if (pipeList != null && !pipeList.isEmpty()) {
                // 按PipeList键排序
                List<String> orderedKeys = new ArrayList<>(pipeList.keySet());
                orderedKeys.sort((a, b) -> {
                    int keyA = 0, keyB = 0;
                    try { keyA = Integer.parseInt(a); } catch (Exception e) {}
                    try { keyB = Integer.parseInt(b); } catch (Exception e) {}
                    return Integer.compare(keyA, keyB);
                });
                
                log("INFO", "  几何数据中有 {} 个管段", orderedKeys.size());
                
                for (int idx = 0; idx < orderedKeys.size(); idx++) {
                    String pipeKey = orderedKeys.get(idx);
                    JSONObject pipe = pipeList.getJSONObject(pipeKey);
                    if (pipe == null) continue;
                    
                    // 获取材质规格
                    JSONObject mObj = pipe.getJSONObject("M");
                    if (mObj == null) mObj = pipe.getJSONObject("m");
                    
                    String geoMaterial = "";
                    String geoSpec = "";
                    if (mObj != null) {
                        geoMaterial = mObj.getString("Material");
                        if (geoMaterial == null) geoMaterial = mObj.getString("material");
                        if (geoMaterial == null) geoMaterial = "";
                        
                        geoSpec = mObj.getString("Spec");
                        if (geoSpec == null) geoSpec = mObj.getString("spec");
                        if (geoSpec == null) geoSpec = "";
                    }
                    
                    int pipeListKey = 0;
                    try {
                        pipeListKey = Integer.parseInt(pipeKey);
                    } catch (NumberFormatException e) {
                        pipeListKey = idx;
                    }
                    
                    // 标准化规格用于匹配
                    String normalizedGeoSpec = normalizeSpecForMatch(geoSpec);
                    
                    log("INFO", "  PipeList[{}]: 材质=\"{}\", 规格=\"{}\" (标准化=\"{}\")", 
                        pipeKey, geoMaterial, geoSpec, normalizedGeoSpec);
                    
                    // 在未使用的WeldingPipe中查找匹配项（按材质+规格匹配）
                    boolean matched = false;
                    for (int wpIdx = 0; wpIdx < allWeldingPipes.size(); wpIdx++) {
                        if (usedWeldingPipes.contains(wpIdx)) continue;
                        
                        WeldingPipeInfo wp = allWeldingPipes.get(wpIdx);
                        String normalizedWpSpec = normalizeSpecForMatch(wp.spec);
                        
                        // 详细输出匹配比较
                        logger.debug("    比较: 几何材质=\"{}\" vs WP材质=\"{}\", 几何规格=\"{}\" vs WP规格=\"{}\"",
                            geoMaterial, wp.material, normalizedGeoSpec, normalizedWpSpec);
                        
                        // 按材质+规格匹配
                        if (geoMaterial.equals(wp.material) && normalizedGeoSpec.equals(normalizedWpSpec)) {
                            // 匹配成功
                            PartSegment segment = new PartSegment();
                            segment.jlxh = wp.jlxh;
                            segment.material = geoMaterial;
                            segment.specification = geoSpec;  // 使用几何数据的原始规格
                            segment.pipeListKey = pipeListKey;
                            segment.patterns = new ArrayList<>();
                            segment.patternsFromAlgorithm = true;
                            
                            // 复制Pattern
                            for (JSONObject srcPattern : wp.patterns) {
                                JSONObject patternObj = new JSONObject();
                                String partStr = srcPattern.getString("Part");
                                if (partStr == null) partStr = srcPattern.getString("part");
                                patternObj.put("Part", partStr != null ? partStr : "");
                                
                                Object numObj = srcPattern.get("Number");
                                if (numObj == null) numObj = srcPattern.get("number");
                                int demand = 1;
                                if (numObj instanceof String) {
                                    try { demand = Integer.parseInt((String) numObj); } catch (Exception e) {}
                                } else if (numObj instanceof Number) {
                                    demand = ((Number) numObj).intValue();
                                }
                                patternObj.put("Number", demand);
                                
                                segment.patterns.add(patternObj);
                            }
                            
                            segments.add(segment);
                            usedWeldingPipes.add(wpIdx);
                            
                            log("INFO", "  ✓ PipeList[{}] 匹配到WeldingPipe[{}]: jlxh={}", pipeKey, wpIdx, wp.jlxh);
                            for (JSONObject p : wp.patterns) {
                                log("INFO", "    Pattern: Part=\"{}\", Number={}", 
                                    p.getString("Part"), p.get("Number"));
                            }
                            
                            matched = true;
                            break;
                        }
                    }
                    
                    if (!matched) {
                        // 未匹配到WeldingPipe，输出详细原因并跳过该段
                        // 原因：算法没有计算这个材质规格，说明不需要处理，强行使用默认值会导致NO之间数据不一致
                        log("WARN", "  ⚠ PipeList[{}] 未匹配到WeldingPipe，跳过该段（不输出到落料单）", pipeKey);
                        log("WARN", "    原因分析：几何数据 材质=\"{}\" 规格=\"{}\"", geoMaterial, geoSpec);
                        for (int wpIdx = 0; wpIdx < allWeldingPipes.size(); wpIdx++) {
                            if (usedWeldingPipes.contains(wpIdx)) continue;
                            WeldingPipeInfo wp = allWeldingPipes.get(wpIdx);
                            boolean materialMatch = geoMaterial.equals(wp.material);
                            boolean specMatch = normalizeSpecForMatch(geoSpec).equals(normalizeSpecForMatch(wp.spec));
                            log("WARN", "    WeldingPipe[{}]: 材质=\"{}\"({}) 规格=\"{}\"({})",
                                wpIdx, wp.material, materialMatch ? "✓" : "✗",
                                wp.spec, specMatch ? "✓" : "✗");
                        }
                        
                        // 不再创建默认segment，直接跳过
                        // 这样可以避免NO之间段数不一致的问题
                        log("WARN", "    该段将不会出现在落料单中");
                    }
                }
            }
        } else {
            logger.warn("[步骤2] 零件 {} 无几何数据", partNo);
        }
        
        // 如果没有几何数据，直接使用算法结果
        if (segments.isEmpty() && !allWeldingPipes.isEmpty()) {
            logger.warn("零件 {} 没有几何数据，直接使用算法结果", partNo);
            for (int wpIdx = 0; wpIdx < allWeldingPipes.size(); wpIdx++) {
                WeldingPipeInfo wp = allWeldingPipes.get(wpIdx);
                
                PartSegment segment = new PartSegment();
                segment.jlxh = wp.jlxh;
                segment.material = wp.material;
                segment.specification = wp.spec;
                segment.pipeListKey = wpIdx;
                segment.patterns = new ArrayList<>();
                segment.patternsFromAlgorithm = true;
                
                for (JSONObject srcPattern : wp.patterns) {
                    JSONObject patternObj = new JSONObject();
                    String partStr = srcPattern.getString("Part");
                    if (partStr == null) partStr = srcPattern.getString("part");
                    patternObj.put("Part", partStr != null ? partStr : "");
                    
                    Object numObj = srcPattern.get("Number");
                    if (numObj == null) numObj = srcPattern.get("number");
                    int demand = 1;
                    if (numObj instanceof String) {
                        try { demand = Integer.parseInt((String) numObj); } catch (Exception e) {}
                    } else if (numObj instanceof Number) {
                        demand = ((Number) numObj).intValue();
                    }
                    patternObj.put("Number", demand);
                    
                    segment.patterns.add(patternObj);
                }
                
                segments.add(segment);
            }
        }
        
        log("INFO", "[步骤2完成] 零件 {} 共收集到 {} 个段", partNo, segments.size());
        for (int i = 0; i < segments.size(); i++) {
            PartSegment seg = segments.get(i);
            String patternInfo = seg.patterns.isEmpty() ? "无Pattern" : 
                (seg.patterns.get(0).getString("Part") + " x" + seg.patterns.get(0).get("Number"));
            log("INFO", "  段[{}]: 材质=\"{}\", 规格=\"{}\", Pattern来自算法={}, Pattern=\"{}\"",
                i, seg.material, seg.specification, seg.patternsFromAlgorithm, patternInfo);
        }
        return segments;
    }
    
    /**
     * WeldingPipe信息（用于临时存储）
     */
    private static class WeldingPipeInfo {
        String jlxh;
        String material;
        String spec;
        List<JSONObject> patterns;
    }
    
    /**
     * 标准化规格用于匹配（去掉φ，统一乘号）
     */
    private String normalizeSpecForMatch(String spec) {
        if (spec == null) return "";
        return spec.replace("φ", "").replace("Φ", "")
                   .replace("×", "x").replace("✕", "x").replace("⨯", "x").replace("*", "x")
                   .replaceAll("\\s+", "").trim();
    }
    
    /**
     * 计算管段的总长度（从Line和Circle累加）
     */
    private double calculatePipeLength(JSONObject pipe) {
        double totalLength = 0;
        
        // 累加Line长度
        JSONObject lineObj = pipe.getJSONObject("Line");
        if (lineObj == null) lineObj = pipe.getJSONObject("line");
        if (lineObj != null) {
            for (String lineKey : lineObj.keySet()) {
                JSONObject line = lineObj.getJSONObject(lineKey);
                if (line != null) {
                    double len = line.getDoubleValue("Length");
                    if (len == 0) len = line.getDoubleValue("length");
                    totalLength += len;
                }
            }
        }
        
        // 累加Circle长度（使用Length_D，弯头展开长度）
        JSONObject circleObj = pipe.getJSONObject("Circle");
        if (circleObj == null) circleObj = pipe.getJSONObject("circle");
        if (circleObj != null) {
            for (String circleKey : circleObj.keySet()) {
                JSONObject circle = circleObj.getJSONObject(circleKey);
                if (circle != null) {
                    double len = circle.getDoubleValue("Length_D");
                    if (len == 0) len = circle.getDoubleValue("length_d");
                    if (len == 0) len = circle.getDoubleValue("Length");
                    if (len == 0) len = circle.getDoubleValue("length");
                    totalLength += len;
                }
            }
        }
        
        return totalLength;
    }
    
    private PartSegment findOrCreateSegment(List<PartSegment> segments, String material, String spec, int pipeListKey) {
        for (PartSegment seg : segments) {
            if (seg.material.equals(material) && seg.specification.equals(spec) && seg.pipeListKey == pipeListKey) {
                return seg;
            }
        }
        PartSegment newSeg = new PartSegment();
        newSeg.material = material;
        newSeg.specification = spec;
        newSeg.pipeListKey = pipeListKey;
        newSeg.patterns = new ArrayList<>();
        newSeg.patternsFromAlgorithm = false;
        segments.add(newSeg);
        return newSeg;
    }
    
    /**
     * 填充切法数据 - 与CAD版本一致
     * CAD版本结构：CuttingPattern.CuttingPipe[] 每个CuttingPipe包含：
     *   - Length: 用料长度（原材料长度）
     *   - Number: 用料数量（多少根原料）
     *   - Part: 切段长度列表（空格分隔，如"1200 1200 800"）
     */
    private int fillCuttingSheetData(Sheet sheet) {
        int rowNum = 1;
        int cuttingNo = 1;
        Set<String> processedSpecs = new HashSet<>();
        
        if (algorithmResults == null) {
            logger.warn("算法结果为空，无法生成切法表");
            return rowNum;
        }
        
        logger.info("开始填充切法数据（CAD版本逻辑）");
        
        for (String specKey : algorithmResults.keySet()) {
            JSONObject specResult = algorithmResults.getJSONObject(specKey);
            if (specResult == null) continue;
            
            // 获取材质规格信息
            JSONObject problem = specResult.getJSONObject("problem");
            String material = "";
            String spec = "";
            
            if (problem != null) {
                material = problem.getString("mommaterial");
                if (material == null) material = "";
                String outsideDiameter = problem.getString("momoutsidediameter");
                String wallThickness = problem.getString("momwallthickness");
                if (outsideDiameter == null) outsideDiameter = "";
                if (wallThickness == null) wallThickness = "";
                spec = outsideDiameter + "×" + wallThickness;
            }
            
            String specIdentifier = material + "|" + spec;
            if (processedSpecs.contains(specIdentifier)) {
                logger.debug("[切法去重] 跳过重复的材质规格: {} {}", material, spec);
                continue;
            }
            processedSpecs.add(specIdentifier);
            
            // 获取CuttingPipe数组（与CAD版本结构一致）
            JSONArray cuttingPipes = getCuttingPipeArray(specResult);
            if (cuttingPipes == null || cuttingPipes.isEmpty()) {
                logger.debug("规格 {} 没有CuttingPipe数据", specKey);
                continue;
            }
            
            logger.info("规格 {} 有 {} 个CuttingPipe", specKey, cuttingPipes.size());
            
            // 遍历每个切割方案（与CAD版本一致）
            for (int i = 0; i < cuttingPipes.size(); i++) {
                JSONObject cuttingPipe = cuttingPipes.getJSONObject(i);
                if (cuttingPipe == null) continue;
                
                Row dataRow = sheet.createRow(rowNum);
                int col = 0;
                
                // ===== CAD版本字段读取 =====
                // Length: 用料长度（原材料长度）
                String lengthStr = cuttingPipe.getString("Length");
                if (lengthStr == null) lengthStr = cuttingPipe.getString("length");
                double stockLength = 0;
                if (lengthStr != null && !lengthStr.isEmpty()) {
                    try {
                        stockLength = Double.parseDouble(lengthStr);
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }
                
                // Number: 用料数量（多少根原料）
                String numberStr = cuttingPipe.getString("Number");
                if (numberStr == null) numberStr = cuttingPipe.getString("number");
                int demand = 0;
                if (numberStr != null && !numberStr.isEmpty()) {
                    try {
                        demand = Integer.parseInt(numberStr);
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }
                
                // Part: 切段长度列表（空格分隔，如"1200 1200 800"）
                String partStr = cuttingPipe.getString("Part");
                if (partStr == null) partStr = cuttingPipe.getString("part");
                
                dataRow.createCell(col++).setCellValue(cuttingNo++); // 切法编号
                dataRow.createCell(col++).setCellValue(stockLength); // 用料长度
                dataRow.createCell(col++).setCellValue(demand); // 用料数量
                dataRow.createCell(col++).setCellValue(normalizeMaterial(material)); // 材质
                dataRow.createCell(col++).setCellValue(convertSpecificationForExport(spec)); // 规格
                
                // ===== 解析Part字符串，统计每个长度的出现次数（与CAD版本一致） =====
                Map<Double, Integer> lengthCounts = new LinkedHashMap<>();
                
                if (partStr != null && !partStr.trim().isEmpty()) {
                    String[] parts = partStr.trim().split("\\s+");
                    for (String part : parts) {
                        if (part.isEmpty()) continue;
                        try {
                            double partLength = Double.parseDouble(part);
                            lengthCounts.merge(partLength, 1, Integer::sum);
                        } catch (NumberFormatException e) {
                            // ignore invalid parts
                        }
                    }
                }
                
                logger.debug("切法 {}: 用料长度={}, 数量={}, Part=\"{}\", 解析得到 {} 种长度",
                    cuttingNo - 1, stockLength, demand, partStr, lengthCounts.size());
                
                // 填写长度-数量对（最多6对）
                int pairCount = 0;
                for (Map.Entry<Double, Integer> entry : lengthCounts.entrySet()) {
                    if (pairCount >= 6) break;
                    dataRow.createCell(col++).setCellValue(entry.getKey()); // 长度
                    dataRow.createCell(col++).setCellValue(entry.getValue()); // 数量
                    pairCount++;
                }
                
                // 填充剩余空列
                while (pairCount < 6) {
                    dataRow.createCell(col++).setCellValue("");
                    dataRow.createCell(col++).setCellValue("");
                    pairCount++;
                }
                
                rowNum++;
            }
        }
        
        logger.info("切法数据填充完成，共 {} 行", rowNum - 1);
        return rowNum;
    }
    
    /**
     * 从specResult中获取CuttingPipe数组
     * CAD版本结构：Result.CuttingPattern.CuttingPipe[]
     */
    private JSONArray getCuttingPipeArray(JSONObject specResult) {
        // 1. 尝试 result.CuttingPattern.CuttingPipe (CAD原始结构)
        JSONObject resultObj = specResult.getJSONObject("result");
        if (resultObj != null) {
            JSONObject cuttingPattern = resultObj.getJSONObject("CuttingPattern");
            if (cuttingPattern == null) cuttingPattern = resultObj.getJSONObject("cuttingPattern");
            if (cuttingPattern != null) {
                JSONArray cuttingPipes = cuttingPattern.getJSONArray("CuttingPipe");
                if (cuttingPipes == null) cuttingPipes = cuttingPattern.getJSONArray("cuttingPipe");
                if (cuttingPipes != null && !cuttingPipes.isEmpty()) {
                    logger.debug("从result.CuttingPattern.CuttingPipe获取数据");
                    return cuttingPipes;
                }
            }
            
            // 2. 尝试 result.Result.CuttingPattern.CuttingPipe
            JSONObject innerResult = resultObj.getJSONObject("Result");
            if (innerResult == null) innerResult = resultObj.getJSONObject("result");
            if (innerResult != null) {
                JSONObject cuttingPattern2 = innerResult.getJSONObject("CuttingPattern");
                if (cuttingPattern2 == null) cuttingPattern2 = innerResult.getJSONObject("cuttingPattern");
                if (cuttingPattern2 != null) {
                    JSONArray cuttingPipes = cuttingPattern2.getJSONArray("CuttingPipe");
                    if (cuttingPipes == null) cuttingPipes = cuttingPattern2.getJSONArray("cuttingPipe");
                    if (cuttingPipes != null && !cuttingPipes.isEmpty()) {
                        logger.debug("从result.Result.CuttingPattern.CuttingPipe获取数据");
                        return cuttingPipes;
                    }
                }
            }
        }
        
        // 3. 尝试 actualResult.CuttingPattern.CuttingPipe
        JSONObject actualResult = specResult.getJSONObject("actualResult");
        if (actualResult != null) {
            JSONObject cuttingPattern = actualResult.getJSONObject("CuttingPattern");
            if (cuttingPattern == null) cuttingPattern = actualResult.getJSONObject("cuttingPattern");
            if (cuttingPattern != null) {
                JSONArray cuttingPipes = cuttingPattern.getJSONArray("CuttingPipe");
                if (cuttingPipes == null) cuttingPipes = cuttingPattern.getJSONArray("cuttingPipe");
                if (cuttingPipes != null && !cuttingPipes.isEmpty()) {
                    logger.debug("从actualResult.CuttingPattern.CuttingPipe获取数据");
                    return cuttingPipes;
                }
            }
        }
        
        // 4. 尝试前端处理后的格式 cuttingPatterns (直接是CuttingPipe数组)
        JSONArray cuttingPatterns = specResult.getJSONArray("cuttingPatterns");
        if (cuttingPatterns != null && !cuttingPatterns.isEmpty()) {
            logger.debug("从cuttingPatterns获取数据（前端处理后格式）");
            return cuttingPatterns;
        }
        
        logger.warn("未找到CuttingPipe数据");
        return null;
    }
    
    
    /**
     * 修正右侧焊口 - 与Python版本一致
     * Python版本逻辑（ModiRightWeld方法）：
     * 1. 当下一行段号为1时（新零件开始），清空当前行右侧焊口
     * 2. 最后一行右侧焊口清空
     */
    private void correctRightWeldJoint(Sheet sheet) {
        int maxRow = sheet.getLastRowNum();
        if (maxRow <= 0) return;
        
        logger.info("开始修正右侧焊口（Python版本逻辑）");
        
        // 遍历所有数据行（从第2行开始，索引1）
        for (int rowIdx = 1; rowIdx < maxRow; rowIdx++) {
            Row currentRow = sheet.getRow(rowIdx);
            Row nextRow = sheet.getRow(rowIdx + 1);
            if (currentRow == null || nextRow == null) continue;
            
            // 获取下一行的段号（列5，索引4）
            String nextSegmentNo = getCellStringValue(nextRow, 4);
            
            // 如果下一行段号为1（新零件开始），清空当前行右侧焊口
            if ("1".equals(nextSegmentNo) || "1.0".equals(nextSegmentNo)) {
                Cell rightWeldCell = currentRow.getCell(18);
                if (rightWeldCell == null) {
                    rightWeldCell = currentRow.createCell(18);
                }
                rightWeldCell.setCellValue("");
                logger.debug("第{}行：下一行段号为1，清空右侧焊口", rowIdx + 1);
            }
        }
        
        // 最后一行右侧焊口清空
        Row lastRow = sheet.getRow(maxRow);
        if (lastRow != null) {
            Cell rightWeldCell = lastRow.getCell(18);
            if (rightWeldCell == null) {
                rightWeldCell = lastRow.createCell(18);
            }
            rightWeldCell.setCellValue("");
            logger.debug("最后一行（第{}行）：清空右侧焊口", maxRow + 1);
        }
        
        logger.info("右侧焊口修正完成");
    }
    
    /**
     * 磨光任务量计算
     * 对应CAD版本的CalculatePolishingTasks方法
     */
    private void calculatePolishingTasks(Sheet sheet) {
        int maxRow = sheet.getLastRowNum();
        if (maxRow <= 0) return;
        
        logger.info("开始磨光任务量计算，共 {} 行数据", maxRow);
        
        // 1. 首先根据右侧焊口生成磨光任务
        for (int rowIdx = 1; rowIdx < maxRow; rowIdx++) {
            Row currentRow = sheet.getRow(rowIdx);
            Row nextRow = sheet.getRow(rowIdx + 1);
            if (currentRow == null || nextRow == null) continue;
            
            String rightWeld = getCellStringValue(currentRow, 18); // 右侧焊口（列19，索引18）
            
            if (rightWeld != null && !rightWeld.isEmpty()) {
                // 本行右磨光（列16，索引15）
                currentRow.createCell(15).setCellValue(1);
                // 下一行左磨光（列15，索引14）
                nextRow.createCell(14).setCellValue(1);
            }
        }
        
        // 2. 对不锈钢材质，以及小于500的管段，磨光任务更改为不生成
        for (int rowIdx = 1; rowIdx <= maxRow; rowIdx++) {
            Row row = sheet.getRow(rowIdx);
            if (row == null) continue;
            
            String tubeMaterial = getCellStringValue(row, 5); // 材质（列6，索引5）
            String tubeLenStr = getCellStringValue(row, 8); // 下料长度（列9，索引8）
            
            boolean shouldClear = false;
            
            // 检查是否为不锈钢材质
            if (tubeMaterial != null && STAINLESS_STEEL_SET.contains(tubeMaterial)) {
                shouldClear = true;
            }
            
            // 检查长度是否 < 500
            if (!shouldClear && tubeLenStr != null && !tubeLenStr.isEmpty()) {
                try {
                    double tubeLen = Double.parseDouble(tubeLenStr);
                    if (tubeLen < 500) {
                        shouldClear = true;
                    }
                } catch (NumberFormatException e) {
                    // ignore
                }
            }
            
            // 如果需要清除，将本行左、右磨光的值设为空
            if (shouldClear) {
                Cell rightPolish = row.getCell(15);
                Cell leftPolish = row.getCell(14);
                if (rightPolish != null) rightPolish.setCellValue("");
                if (leftPolish != null) leftPolish.setCellValue("");
            }
        }
        
        logger.info("磨光任务量计算完成");
    }
    
    /**
     * 倒角内镗计算
     * 对应CAD版本的CalculateChamferAndBoring方法
     */
    private void calculateChamferAndBoring(Sheet sheet) {
        int maxRow = sheet.getLastRowNum();
        if (maxRow <= 0) return;
        
        logger.info("开始倒角计算（暂不输出内镗值），共 {} 行数据", maxRow);
        
        for (int rowIdx = 1; rowIdx < maxRow; rowIdx++) {
            Row currentRow = sheet.getRow(rowIdx);
            Row nextRow = sheet.getRow(rowIdx + 1);
            if (currentRow == null || nextRow == null) continue;
            
            String rightWeld = getCellStringValue(currentRow, 18); // 右侧焊口
            if (rightWeld == null || rightWeld.isEmpty()) continue;
            
            String currentSpec = getCellStringValue(currentRow, 6); // 当前行规格（列7，索引6）
            String nextSpec = getCellStringValue(nextRow, 6); // 下一行规格
            
            if (currentSpec == null || nextSpec == null) continue;
            
            // 解析规格
            double[] currentParsed = parseSpecification(currentSpec);
            double[] nextParsed = parseSpecification(nextSpec);
            
            if (currentParsed == null || nextParsed == null) continue;
            
            double currentDiam = currentParsed[0];
            double currentThick = currentParsed[1];
            double nextDiam = nextParsed[0];
            double nextThick = nextParsed[1];
            
            if ("机焊".equals(rightWeld)) {
                // 机焊：倒角类型为∠Ｕ
                currentRow.createCell(12).setCellValue("∠Ｕ"); // 右倒角（列13，索引12）
                nextRow.createCell(10).setCellValue("∠Ｕ"); // 下一行左倒角（列11，索引10）
                
                // ===== 暂时不输出内镗值 =====
                // 内镗计算：内径 = 外径 - 1.84 × 壁厚，取两段较大值
                // double currentInnerDiam = currentDiam - 1.84 * currentThick;
                // double nextInnerDiam = nextDiam - 1.84 * nextThick;
                // double boringValue = Math.max(currentInnerDiam, nextInnerDiam);
                // boringValue = Math.round(boringValue * 100.0) / 100.0;
                // currentRow.createCell(13).setCellValue(boringValue); // 右内镗（列14，索引13）
                // nextRow.createCell(11).setCellValue(boringValue); // 下一行左内镗（列12，索引11）
                
                logger.debug("第{}行（机焊）: 已设置倒角∠Ｕ，内镗值暂不输出", rowIdx + 1);
            } else if ("手氩".equals(rightWeld)) {
                // 手氩：倒角类型为∠25°
                currentRow.createCell(12).setCellValue("∠25°"); // 右倒角
                nextRow.createCell(10).setCellValue("∠25°"); // 下一行左倒角
                
                // ===== 暂时不输出内镗值 =====
                // 内镗计算：内径 = 外径 - 2 × 壁厚
                // double currentInnerDiam = currentDiam - 2.0 * currentThick;
                // double nextInnerDiam = nextDiam - 2.0 * nextThick;
                // currentInnerDiam = Math.round(currentInnerDiam * 100.0) / 100.0;
                // nextInnerDiam = Math.round(nextInnerDiam * 100.0) / 100.0;
                // if (nextInnerDiam > currentInnerDiam) {
                //     currentRow.createCell(13).setCellValue(nextInnerDiam); // 右内镗
                // } else if (nextInnerDiam < currentInnerDiam) {
                //     nextRow.createCell(11).setCellValue(currentInnerDiam); // 下一行左内镗
                // }
                
                logger.debug("第{}行（手氩）: 已设置倒角∠25°，内镗值暂不输出", rowIdx + 1);
            }
        }
        
        logger.info("倒角计算完成（内镗值已暂停输出）");
    }
    
    /**
     * 计算指定NO组的最小通球直径（DG1133-2014标准）
     */
    private String calculateMinimumBallDiameterForNO(List<PartSegment> segments, NOAllocation noAlloc, JSONObject partGeoData) {
        List<Double> allBallDiameters = new ArrayList<>();
        boolean hasWeld = false;
        double innerDiameter = 0;
        double outerDiameter = 0;
        int totalSubSegments = 0;
        
        for (SegmentAllocation segAlloc : noAlloc.segmentAllocations) {
            PartSegment segment = segAlloc.segment;
            
            double[] parsed = parseSpecification(segment.specification);
            if (parsed != null) {
                outerDiameter = parsed[0];
                double wallThickness = parsed[1];
                innerDiameter = outerDiameter - 2 * wallThickness;
                
                for (PatternUsage usage : segAlloc.patternUsages) {
                    JSONObject selectedPattern = usage.pattern;
                    String partStr = selectedPattern.getString("Part");
                    if (partStr == null) continue;
                    
                    String[] lengths = partStr.trim().split("\\s+");
                    totalSubSegments += lengths.length;
                    
                    if (lengths.length > 1) {
                        hasWeld = true;
                    }
                    
                    // 遍历每个拼接小段，计算弯头通球直径
                    double currentPositionInPipe = 0;
                    for (String lengthStr : lengths) {
                        if (lengthStr.isEmpty()) continue;
                        try {
                            double length = Double.parseDouble(lengthStr);
                            List<Double> elbowRadii = getElbowRadiiInSegment(partGeoData, segment.pipeListKey, 
                                currentPositionInPipe, length);
                            
                            for (Double radius : elbowRadii) {
                                double rDwRatio = radius / outerDiameter;
                                double bendDiameter = calculateBendBallDiameter(innerDiameter, rDwRatio);
                                allBallDiameters.add(bendDiameter);
                            }
                            
                            currentPositionInPipe += length;
                        } catch (NumberFormatException e) {
                            // ignore
                        }
                    }
                }
            }
        }
        
        // 如果有多个段或段内有拼接，说明有焊缝
        if (segments.size() > 1 || totalSubSegments > segments.size()) {
            hasWeld = true;
        }
        
        // 如果有焊缝，计算焊缝通球直径
        if (hasWeld && innerDiameter > 0) {
            double seamDiameter = calculateSeamBallDiameter(innerDiameter);
            allBallDiameters.add(seamDiameter);
        }
        
        // 取最小值
        if (!allBallDiameters.isEmpty()) {
            double minDiameter = Collections.min(allBallDiameters);
            return String.format("%.2f", minDiameter);
        }
        
        return "";
    }
    
    /**
     * 计算仅有拼接焊缝的管子通球直径 (DG1133-2014)
     */
    private double calculateSeamBallDiameter(double innerDiameter) {
        double coef;
        if (innerDiameter <= 25) coef = 0.75;
        else if (innerDiameter <= 40) coef = 0.80;
        else if (innerDiameter <= 55) coef = 0.85;
        else coef = 0.90;
        return innerDiameter * coef;
    }
    
    /**
     * 计算仅有弯头的管子通球直径 (DG1133-2014)
     */
    private double calculateBendBallDiameter(double innerDiameter, double rDwRatio) {
        double coef;
        if (rDwRatio <= 1.0) coef = 0.65;
        else if (rDwRatio < 1.4) coef = 0.70;
        else if (rDwRatio < 1.8) coef = 0.75;
        else if (rDwRatio < 2.5) coef = 0.80;
        else if (rDwRatio < 3.5) coef = 0.85;
        else coef = 0.90;
        return innerDiameter * coef;
    }
    
    /**
     * 精确计算指定长度段内的弯头及其半径
     */
    private List<Double> getElbowRadiiInSegment(JSONObject partGeoData, int pipeListKey, 
                                                 double segmentStartPos, double segmentLength) {
        List<Double> radii = new ArrayList<>();
        
        if (partGeoData == null) return radii;
        
        JSONObject pipeList = partGeoData.getJSONObject("PipeList");
        if (pipeList == null) return radii;
        
        JSONObject pipe = pipeList.getJSONObject(String.valueOf(pipeListKey));
        if (pipe == null) return radii;
        
        JSONObject circleMap = pipe.getJSONObject("Circle");
        if (circleMap == null || circleMap.isEmpty()) return radii;
        
        double segmentEndPos = segmentStartPos + segmentLength;
        
        // 遍历所有圆弧
        for (String key : circleMap.keySet()) {
            JSONObject circle = circleMap.getJSONObject(key);
            if (circle == null) continue;
            
            double circleStartPos = circle.getDoubleValue("Length_total");
            double circleLength = circle.getDoubleValue("Length");
            double circleEndPos = circleStartPos + circleLength;
            
            // 判断圆弧是否与当前段有交集
            if (circleEndPos > segmentStartPos && circleStartPos < segmentEndPos) {
                double radius = circle.getDoubleValue("Radius");
                if (radius > 0) {
                    radii.add(radius);
                    logger.debug("弯头识别: PipeList[{}]段范围[{}-{}mm]包含圆弧，半径R{}", 
                        pipeListKey, segmentStartPos, segmentEndPos, radius);
                }
            }
        }
        
        return radii;
    }
    
    /**
     * 格式化弯管半径字符串
     */
    private String formatBendRadius(List<Double> radii) {
        if (radii == null || radii.isEmpty()) return "";
        
        // 统计每个半径出现的次数
        Map<Integer, Integer> radiusCount = new LinkedHashMap<>();
        for (Double radius : radii) {
            int r = (int) Math.round(radius);
            radiusCount.merge(r, 1, Integer::sum);
        }
        
        // 按半径排序
        List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(radiusCount.entrySet());
        sorted.sort(Map.Entry.comparingByKey());
        
        if (sorted.size() == 1) {
            return "R" + sorted.get(0).getKey();
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < sorted.size(); i++) {
                if (i > 0) sb.append("/");
                sb.append("R").append(sorted.get(i).getKey())
                  .append("(").append(sorted.get(i).getValue()).append(")");
            }
            return sb.toString();
        }
    }
    
    /**
     * 获取焊接类型
     * 优先使用长度匹配（更可靠），其次使用段号匹配
     */
    private String getWeldingType(String partNo, String elementNo, int segmentNo, 
                                   String material, String specification, double length) {
        // 规范化零件号
        String normalizedPartNo = normalizePartNo(partNo);
        
        // 1. 优先按长度匹配（贪心算法后的精确匹配）
        String keyByLength = buildManualArgonKeyByLength(normalizedPartNo, material, specification, length);
        Boolean isManualArgon = manualArgonByLength.get(keyByLength);
        if (isManualArgon != null) {
            logger.debug("按长度匹配焊接类型: {} -> {}", keyByLength, isManualArgon ? "手氩" : "机焊");
            return isManualArgon ? "手氩" : "机焊";
        }
        
        // 2. 尝试不精确长度匹配（允许±1mm误差）
        for (String key : manualArgonByLength.keySet()) {
            if (key.startsWith(normalizedPartNo + "|" + material + "|" + specification + "|")) {
                String lengthStr = key.substring(key.lastIndexOf("|") + 1);
                try {
                    double storedLength = Double.parseDouble(lengthStr);
                    if (Math.abs(storedLength - length) <= 1.0) {
                        Boolean result = manualArgonByLength.get(key);
                        if (result != null) {
                            logger.debug("按近似长度匹配焊接类型: {} ≈ {} -> {}", length, storedLength, result ? "手氩" : "机焊");
                            return result ? "手氩" : "机焊";
                        }
                    }
                } catch (NumberFormatException e) {
                    // ignore
                }
            }
        }
        
        // 3. 回退到原有的段号匹配（兼容性）
        String key = buildManualArgonKey(normalizedPartNo, elementNo, material, specification, segmentNo);
        isManualArgon = manualArgonSelections.get(key);
        if (isManualArgon != null && isManualArgon) {
            logger.debug("按段号匹配焊接类型: {} -> 手氩", key);
            return "手氩";
        }
        
        // 4. 默认机焊
        return "机焊";
    }
    
    /**
     * 构建按长度匹配的key
     */
    private String buildManualArgonKeyByLength(String partNo, String material, String specification, double length) {
        // 规范化规格
        String normalizedSpec = convertSpecificationForExport(specification);
        return normalizePartNo(partNo) + "|" + material + "|" + normalizedSpec + "|" + String.format("%.0f", length);
    }
    
    private String buildManualArgonKey(String partNo, String elementNo, String material, 
                                        String specification, int segmentNo) {
        return partNo + "|" + elementNo + "|" + material + "|" + specification + "|段" + segmentNo;
    }
    
    // ========== 辅助方法 ==========
    
    /**
     * 清理零件号（去掉[1/1]等后缀）
     */
    private String cleanPartNumber(String partNo) {
        if (partNo == null) return "";
        int bracketIndex = partNo.indexOf('[');
        if (bracketIndex > 0) {
            return partNo.substring(0, bracketIndex);
        }
        return partNo;
    }
    
    /**
     * 清理部件图号（去掉-C等后缀，只保留到MX）
     */
    private String cleanComponentNumber(String componentNo) {
        if (componentNo == null) return "";
        int mxIndex = componentNo.indexOf("MX");
        if (mxIndex >= 0) {
            return componentNo.substring(0, mxIndex + 2);
        }
        return componentNo;
    }
    
    /**
     * 标准化材质名称
     */
    private String normalizeMaterial(String material) {
        if (material == null) return "";
        // 去掉 "M " 和多余空格
        material = material.replace("M ", "").replace("M\t", "");
        while (material.contains("  ")) {
            material = material.replace("  ", " ");
        }
        return material.trim();
    }
    
    /**
     * 将规格转换为标准格式（φ外径×壁厚）
     * 与CAD版本保持一致
     */
    private String convertSpecificationForExport(String spec) {
        if (spec == null || spec.isEmpty()) return "";
        
        // 先做基本的字符替换
        String result = spec
                .replace("φφ", "φ")   // 去除重复的φ
                .replace("ΦΦ", "φ")   // 去除重复的大写Φ
                .replace("Φ", "φ")    // 大写Φ → 小写φ
                .replace("×", "x")    // 先统一为小写x
                .replace("✕", "x")    // 重乘号
                .replace("⨯", "x")    // 矢量乘号
                .replace("X", "x")
                .replace("*", "x")
                .trim();
        
        // 再将x转换为中文乘号×（与CAD版本一致）
        result = result.replace("x", "×");
        
        // 如果规格以数字开头（缺少φ符号），则添加φ前缀
        if (!result.isEmpty() && Character.isDigit(result.charAt(0))) {
            result = "φ" + result;
        }
        
        return result;
    }
    
    /**
     * 解析规格字符串，返回[外径, 壁厚]
     * 支持多种格式：φ45×10, 45×10, φ45x10, 45*10等
     */
    private double[] parseSpecification(String spec) {
        if (spec == null || spec.isEmpty()) return null;
        
        try {
            // 去除所有φ/Φ符号和空格
            spec = spec.replace("φ", "").replace("Φ", "").replace(" ", "");
            // 使用正则匹配所有可能的乘号分隔符
            String[] parts = spec.split("[×xX*✕⨯]");
            if (parts.length >= 2) {
                double outerDiameter = Double.parseDouble(parts[0].trim());
                double wallThickness = Double.parseDouble(parts[1].trim());
                return new double[]{outerDiameter, wallThickness};
            }
        } catch (NumberFormatException e) {
            logger.warn("规格解析失败: {}", spec);
        }
        return null;
    }
    
    /**
     * 获取单元格字符串值
     */
    private String getCellStringValue(Row row, int colIndex) {
        if (row == null) return null;
        Cell cell = row.getCell(colIndex);
        if (cell == null) return null;
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());
            default:
                return cell.toString();
        }
    }
    
    // ========== 内部类 ==========
    
    /**
     * 零件段信息
     */
    private static class PartSegment {
        String jlxh;           // 计量序号
        String material;       // 材质
        String specification;  // 规格
        int pipeListKey;       // PipeList的键
        List<JSONObject> patterns;  // Pattern列表
        boolean patternsFromAlgorithm; // 标记patterns是否来自算法结果（用于覆盖默认值）
    }
    
    /**
     * Pattern信息
     */
    private static class PatternInfo {
        int originalQty;
        int remainingQty;
        JSONObject pattern;
    }
    
    /**
     * Pattern使用记录
     */
    private static class PatternUsage {
        int patternIndex;
        int usedQty;
        JSONObject pattern;
    }
    
    /**
     * Segment分配记录
     */
    private static class SegmentAllocation {
        int segmentIndex;
        PartSegment segment;
        List<PatternUsage> patternUsages;
    }
    
    /**
     * NO分配记录
     */
    private static class NOAllocation {
        int noNumber;
        int quantity;
        List<SegmentAllocation> segmentAllocations;
    }
    
    /**
     * 自然排序比较器
     * 与CAD版本BOM树顺序一致：数字部分按数值排序，而非字典序
     * 例如：43S211-1-1, 43S211-1-2, 43S211-1-10（正确）
     * 而非：43S211-1-1, 43S211-1-10, 43S211-1-2（字典序，错误）
     */
    private static class NaturalOrderComparator implements Comparator<String> {
        private static final Pattern SPLIT_PATTERN = Pattern.compile("(\\d+|\\D+)");
        
        @Override
        public int compare(String s1, String s2) {
            if (s1 == null && s2 == null) return 0;
            if (s1 == null) return -1;
            if (s2 == null) return 1;
            
            // 清理零件号后缀 [x/y]
            s1 = cleanPartNumberForSort(s1);
            s2 = cleanPartNumberForSort(s2);
            
            List<String> parts1 = splitIntoParts(s1);
            List<String> parts2 = splitIntoParts(s2);
            
            int minLen = Math.min(parts1.size(), parts2.size());
            
            for (int i = 0; i < minLen; i++) {
                String part1 = parts1.get(i);
                String part2 = parts2.get(i);
                
                int cmp;
                // 如果两部分都是数字，按数值比较
                if (isNumeric(part1) && isNumeric(part2)) {
                    try {
                        long num1 = Long.parseLong(part1);
                        long num2 = Long.parseLong(part2);
                        cmp = Long.compare(num1, num2);
                    } catch (NumberFormatException e) {
                        cmp = part1.compareTo(part2);
                    }
                } else {
                    // 否则按字符串比较（忽略大小写）
                    cmp = part1.compareToIgnoreCase(part2);
                }
                
                if (cmp != 0) return cmp;
            }
            
            // 如果所有部分都相等，较短的排前面
            return Integer.compare(parts1.size(), parts2.size());
        }
        
        private String cleanPartNumberForSort(String partNo) {
            if (partNo == null) return "";
            int bracketIndex = partNo.indexOf('[');
            if (bracketIndex > 0) {
                return partNo.substring(0, bracketIndex);
            }
            return partNo;
        }
        
        private List<String> splitIntoParts(String s) {
            List<String> parts = new ArrayList<>();
            Matcher matcher = SPLIT_PATTERN.matcher(s);
            while (matcher.find()) {
                parts.add(matcher.group());
            }
            return parts;
        }
        
        private boolean isNumeric(String s) {
            if (s == null || s.isEmpty()) return false;
            for (char c : s.toCharArray()) {
                if (!Character.isDigit(c)) return false;
            }
            return true;
        }
    }
    
    /**
     * Segment分配器
     */
    private static class SegmentAllocator {
        int segmentIndex;
        PartSegment segment;
        List<PatternInfo> patterns;
        int currentPatternIndex;
        
        int getCurrentAvailable() {
            if (currentPatternIndex >= patterns.size()) return 0;
            return patterns.get(currentPatternIndex).remainingQty;
        }
        
        SegmentAllocation allocate(int requestedQty) {
            SegmentAllocation segAlloc = new SegmentAllocation();
            segAlloc.segmentIndex = this.segmentIndex;
            segAlloc.segment = this.segment;
            segAlloc.patternUsages = new ArrayList<>();
            
            int stillNeed = requestedQty;
            
            while (stillNeed > 0 && currentPatternIndex < patterns.size()) {
                PatternInfo currentPattern = patterns.get(currentPatternIndex);
                
                if (currentPattern.remainingQty >= stillNeed) {
                    PatternUsage usage = new PatternUsage();
                    usage.patternIndex = currentPatternIndex;
                    usage.usedQty = stillNeed;
                    usage.pattern = currentPattern.pattern;
                    segAlloc.patternUsages.add(usage);
                    
                    currentPattern.remainingQty -= stillNeed;
                    stillNeed = 0;
                    
                    if (currentPattern.remainingQty == 0) {
                        currentPatternIndex++;
                    }
                } else if (currentPattern.remainingQty > 0) {
                    PatternUsage usage = new PatternUsage();
                    usage.patternIndex = currentPatternIndex;
                    usage.usedQty = currentPattern.remainingQty;
                    usage.pattern = currentPattern.pattern;
                    segAlloc.patternUsages.add(usage);
                    
                    stillNeed -= currentPattern.remainingQty;
                    currentPattern.remainingQty = 0;
                    currentPatternIndex++;
                } else {
                    currentPatternIndex++;
                }
            }
            
            if (stillNeed > 0) {
                return null;
            }
            
            return segAlloc;
        }
    }
}

