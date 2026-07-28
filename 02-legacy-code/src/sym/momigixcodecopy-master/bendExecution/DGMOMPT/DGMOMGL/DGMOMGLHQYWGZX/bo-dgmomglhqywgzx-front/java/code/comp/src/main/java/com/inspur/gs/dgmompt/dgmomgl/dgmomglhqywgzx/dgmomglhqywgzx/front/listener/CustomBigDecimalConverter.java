package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.listener;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import org.apache.commons.lang3.StringUtils;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

/**
 * 自定义BigDecimal转换器，处理Excel中各种格式的数字解析
 * 支持：文本型数字、带千分位的数字、带货币符号的数字、科学计数法等
 */
public class CustomBigDecimalConverter implements Converter<BigDecimal> {

    @Override
    public Class<BigDecimal> supportJavaTypeKey() {
        return BigDecimal.class;
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        // 支持多种Excel单元格类型
        return CellDataTypeEnum.STRING;
    }

    /**
     * 将Excel单元格数据转换为BigDecimal
     */
    @Override
    public BigDecimal convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, 
                                       GlobalConfiguration globalConfiguration) throws ParseException {
        // 1. 获取单元格原始值
        String cellValue = getCellValue(cellData);
        if (StringUtils.isBlank(cellValue)) {
            return null;
        }
        
        // 2. 预处理：去除首尾空格
        String processedValue = cellValue.trim();
        
        // 3. 处理特殊格式
        processedValue = preprocessSpecialFormat(processedValue);
        
        // 4. 尝试多种方式解析
        try {
            // 方式1：直接转换（适用于标准数字格式）
            return new BigDecimal(processedValue);
        } catch (NumberFormatException e1) {
            try {
                // 方式2：使用数字格式化解析（适用于带千分位、货币符号等格式）
                NumberFormat format = NumberFormat.getInstance(Locale.US); // 支持国际格式
                Number number = format.parse(processedValue);
                return BigDecimal.valueOf(number.doubleValue());
            } catch (ParseException e2) {
                // 方式3：尝试处理科学计数法
                try {
                    return new BigDecimal(Double.parseDouble(processedValue));
                } catch (NumberFormatException e3) {
                    throw new ParseException("无法解析数字格式: " + cellValue, 0);
                }
            }
        }
    }

    /**
     * 获取单元格的原始值
     */
    private String getCellValue(ReadCellData<?> cellData) {
        if (cellData.getType() == CellDataTypeEnum.NUMBER) {
            // 如果是数字类型，直接转换为字符串
            return cellData.getNumberValue().toString();
        } else if (cellData.getType() == CellDataTypeEnum.STRING) {
            // 如果是字符串类型，直接获取
            return cellData.getStringValue();
        } else {
            // 其他类型（如布尔值）转换为字符串
            return cellData.toString();
        }
    }

    /**
     * 预处理特殊格式
     */
    private String preprocessSpecialFormat(String value) {
        // 去除千分位逗号
        value = value.replaceAll(",", "");
        
        // 去除货币符号（支持常见货币符号）
        value = value.replaceAll("[$¥€£]", "");
        
        // 去除百分号并转换（如"10%" -> "0.1"）
        if (value.contains("%")) {
            value = value.replace("%", "");
            try {
                BigDecimal decimal = new BigDecimal(value);
                return decimal.divide(new BigDecimal(100)).toString();
            } catch (NumberFormatException e) {
                // 保留原始值，后续解析会报错
            }
        }
        
        // 去除可能的空格
        return value.replaceAll("\\s+", "");
    }
}
