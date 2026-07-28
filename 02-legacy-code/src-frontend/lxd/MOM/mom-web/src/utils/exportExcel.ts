import ExcelJS from 'exceljs';
import { saveAs } from 'file-saver';
import { ElMessage } from 'element-plus';

/** 导出配置 - 单列定义 */
export interface ExcelColumn {
  /** 表头名称 */
  header: string;
  /** 对应数据字段名 */
  key: string;
  /** 列宽，默认 15 */
  width?: number;
  /** 表头背景色，格式为 'RRGGBB' 或 'AARRGGBB'，默认灰色 */
  headerBgColor?: string;
}

/** 单元格样式配置 */
export interface CellStyle {
  /** 背景色，格式为 'RRGGBB' 或 'AARRGGBB' */
  bgColor?: string;
  /** 字体颜色，格式为 'RRGGBB' */
  color?: string;
  /** 是否加粗 */
  bold?: boolean;
}

/** 单元格样式映射表，用于根据条件设置不同行的样式 */
export type CellStyleMap = Record<string, CellStyle>;

/** 单元格公式配置 */
export interface CellFormula {
  /** Excel 公式，如 '=B2*C2' */
  formula: string;
}

/** 单元格公式映射表，用于设置某列为公式 */
export type CellFormulaMap = Record<string, CellFormula>;

/** 导出配置 */
export interface ExportExcelOptions {
  /** 文件名（不含扩展名） */
  fileName: string;
  /** 列配置 */
  columns: ExcelColumn[];
  /** 数据源 */
  data: Record<string, any>[];
  /** 工作表名称，默认 'Sheet1' */
  sheetName?: string;
  /** 单元格样式映射，key 为字段名，value 为样式配置 */
  cellStyles?: CellStyleMap;
  /** 单元格公式映射，key 为字段名，value 为公式配置（公式中的单元格引用按第一行数据计算） */
  cellFormulas?: CellFormulaMap;
}

/** 导入配置 - 字段映射 */
export interface ImportFieldMapping {
  /** 字段名，用于映射到返回数据的 key */
  field: string;
  /** Excel 列索引（从 0 开始），或者列字母如 'A', 'B' */
  column: number | string;
}

/** 导入配置 */
export interface ImportExcelOptions {
  /** 字段映射配置，指定每个字段从哪一列读取 */
  mappings: ImportFieldMapping[];
  /** 起始行索引（跳过的表头行数），默认 0（从第一行开始） */
  startRow?: number;
  /** 工作表索引，默认 0 */
  sheetIndex?: number;
}

/** 导入返回的数据项 */
export interface ImportedRow {
  [key: string]: any;
}

/**
 * 导出数据为 Excel 文件
 * @param options 导出配置，包含文件名、表头列配置和数据
 */
export async function exportExcel(options: ExportExcelOptions): Promise<void> {
  const {
    fileName,
    columns,
    data,
    sheetName = 'Sheet1',
    cellStyles,
    cellFormulas,
  } = options;

  if (!columns || columns.length === 0) {
    throw new Error('列配置不能为空');
  }

  try {
    const workbook = new ExcelJS.Workbook();
    const worksheet = workbook.addWorksheet(sheetName);

    // 构建列索引到字段名的映射
    const colIndexToField: Record<number, string> = {};
    const fieldToColIndex: Record<string, number> = {};
    columns.forEach((col, index) => {
      colIndexToField[index + 1] = col.key;
      fieldToColIndex[col.key] = index + 1;
    });

    // 设置表头
    const headerRow = worksheet.getRow(1);
    columns.forEach((col, index) => {
      const cell = headerRow.getCell(index + 1);
      cell.value = col.header;
      cell.font = { bold: true };
      cell.alignment = { horizontal: 'center' };
      cell.fill = {
        type: 'pattern',
        pattern: 'solid',
        fgColor: { argb: col.headerBgColor || 'FFE0E0E0' },
      };
      cell.border = {
        top: { style: 'thin' },
        bottom: { style: 'thin' },
        left: { style: 'thin' },
        right: { style: 'thin' },
      };
      worksheet.getColumn(index + 1).width = col.width || 15;
    });

    // 填充数据
    data.forEach((item, rowIndex) => {
      const row = worksheet.getRow(rowIndex + 2);
      columns.forEach((col, colIndex) => {
        const cell = row.getCell(colIndex + 1);
        const fieldName = col.key;

        // 检查是否有公式配置
        if (cellFormulas && cellFormulas[fieldName]) {
          // 使用公式替换模板中的单元格引用
          let formula = cellFormulas[fieldName].formula;
          // 将 {COL_X} 占位符替换为实际的列引用
          formula = formula.replace(/\{COL_(\d+)\}/g, (_, colNum) => {
            const colLetter = getColumnLetter(parseInt(colNum));
            return `${colLetter}${rowIndex + 2}`;
          });
          // 设置公式
          cell.value = { formula };
          // 公式单元格也左对齐
          cell.alignment = { horizontal: 'left' };
        } else {
          // 普通数据值
          const value = item[fieldName];
          // 处理 null、undefined、空字符串，统一为 null
          cell.value = (value !== undefined && value !== null && value !== '') ? value : null;
          // 数据单元格左对齐
          cell.alignment = { horizontal: 'left' };
        }

        // 应用单元格样式
        if (cellStyles) {
          const style = cellStyles[fieldName];
          if (style) {
            if (style.bgColor) {
              cell.fill = {
                type: 'pattern',
                pattern: 'solid',
                fgColor: { argb: style.bgColor },
              };
            }
            if (style.color) {
              cell.font = { color: { argb: style.color } };
            }
            if (style.bold) {
              cell.font = { ...cell.font, bold: true };
            }
          }
        }

        // 设置单元格边框
        cell.border = {
          top: { style: 'thin' },
          bottom: { style: 'thin' },
          left: { style: 'thin' },
          right: { style: 'thin' },
        };
      });
    });

    // 生成 blob 并下载
    const buffer = await workbook.xlsx.writeBuffer();
    const blob = new Blob([buffer], {
      type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
    });
    saveAs(blob, `${fileName}.xlsx`);
    ElMessage.success('Excel 导出成功');
  } catch (error) {
    console.error('Excel 导出失败:', error);
    ElMessage.error('Excel 导出失败，请重试');
    throw error;
  }
}

/**
 * 将列索引转换为 Excel 列字母（如 1 -> A, 2 -> B, 27 -> AA）
 */
function getColumnLetter(colIndex: number): string {
  let result = '';
  while (colIndex > 0) {
    colIndex--;
    result = String.fromCharCode(65 + (colIndex % 26)) + result;
    colIndex = Math.floor(colIndex / 26);
  }
  return result;
}

/**
 * 导出数据为 Excel 文件（支持多行表头合并）
 * @param options 导出配置
 * @param mergedHeaders 多行表头配置，用于需要合并单元格的情况
 */
export async function exportExcelWithMergedHeader(
  options: ExportExcelOptions,
  mergedHeaders?: { title: string; colspan: number; rowspan?: number }[][]
): Promise<void> {
  const {
    fileName,
    columns,
    data,
    sheetName = 'Sheet1',
    cellStyles,
    cellFormulas,
  } = options;

  if (!columns || columns.length === 0) {
    throw new Error('列配置不能为空');
  }

  try {
    const workbook = new ExcelJS.Workbook();
    const worksheet = workbook.addWorksheet(sheetName);

    // 构建列索引到字段名的映射
    const colIndexToField: Record<number, string> = {};
    const fieldToColIndex: Record<string, number> = {};
    columns.forEach((col, index) => {
      colIndexToField[index + 1] = col.key;
      fieldToColIndex[col.key] = index + 1;
    });

    // 如果有多行表头，先添加合并表头
    if (mergedHeaders && mergedHeaders.length > 0) {
      mergedHeaders.forEach((row, rowIndex) => {
        const headerRow = worksheet.getRow(rowIndex + 1);
        let colIndex = 1;
        row.forEach((cell) => {
          const cellRef = headerRow.getCell(colIndex);
          cellRef.value = cell.title;
          cellRef.font = { bold: true };
          cellRef.alignment = { horizontal: 'center', vertical: 'middle' };
          cellRef.fill = {
            type: 'pattern',
            pattern: 'solid',
            fgColor: { argb: 'FFD9D9D9' },
          };
          cellRef.border = {
            top: { style: 'thin' },
            bottom: { style: 'thin' },
            left: { style: 'thin' },
            right: { style: 'thin' },
          };
          // 设置合并单元格
          if (cell.colspan > 1 || (cell.rowspan && cell.rowspan > 1)) {
            const endCol = colIndex + cell.colspan - 1;
            const endRow = rowIndex + (cell.rowspan || 1);
            worksheet.mergeCells(rowIndex + 1, colIndex, endRow, endCol);
          }
          colIndex += cell.colspan;
        });
      });
    }

    // 添加数据列的表头（紧接在合并表头之后）
    const headerRowIndex = mergedHeaders ? mergedHeaders.length + 1 : 1;
    const headerRow = worksheet.getRow(headerRowIndex);
    columns.forEach((col, index) => {
      const cell = headerRow.getCell(index + 1);
      cell.value = col.header;
      cell.font = { bold: true };
      cell.alignment = { horizontal: 'center' };
      cell.fill = {
        type: 'pattern',
        pattern: 'solid',
        fgColor: { argb: col.headerBgColor || 'FFE0E0E0' },
      };
      cell.border = {
        top: { style: 'thin' },
        bottom: { style: 'thin' },
        left: { style: 'thin' },
        right: { style: 'thin' },
      };
      worksheet.getColumn(index + 1).width = col.width || 15;
    });

    // 填充数据
    data.forEach((item, rowIndex) => {
      const row = worksheet.getRow(headerRowIndex + 1 + rowIndex);
      columns.forEach((col, colIndex) => {
        const cell = row.getCell(colIndex + 1);
        const fieldName = col.key;

        // 检查是否有公式配置
        if (cellFormulas && cellFormulas[fieldName]) {
          // 使用公式替换模板中的单元格引用
          let formula = cellFormulas[fieldName].formula;
          // 将 {COL_X} 占位符替换为实际的列引用
          formula = formula.replace(/\{COL_(\d+)\}/g, (_, colNum) => {
            const colLetter = getColumnLetter(parseInt(colNum));
            return `${colLetter}${rowIndex + 1 + headerRowIndex}`;
          });
          // 设置公式
          cell.value = { formula };
          // 公式单元格也左对齐
          cell.alignment = { horizontal: 'left' };
        } else {
          // 普通数据值
          const value = item[fieldName];
          // 处理 null、undefined、空字符串，统一为 null
          cell.value = (value !== undefined && value !== null && value !== '') ? value : null;
          // 数据单元格左对齐
          cell.alignment = { horizontal: 'left' };
        }

        // 应用单元格样式
        if (cellStyles) {
          const style = cellStyles[fieldName];
          if (style) {
            if (style.bgColor) {
              cell.fill = {
                type: 'pattern',
                pattern: 'solid',
                fgColor: { argb: style.bgColor },
              };
            }
            if (style.color) {
              cell.font = { color: { argb: style.color } };
            }
            if (style.bold) {
              cell.font = { ...cell.font, bold: true };
            }
          }
        }

        // 设置单元格边框
        cell.border = {
          top: { style: 'thin' },
          bottom: { style: 'thin' },
          left: { style: 'thin' },
          right: { style: 'thin' },
        };
      });
    });

    // 生成 blob 并下载
    const buffer = await workbook.xlsx.writeBuffer();
    const blob = new Blob([buffer], {
      type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
    });
    saveAs(blob, `${fileName}.xlsx`);
    ElMessage.success('Excel 导出成功');
  } catch (error) {
    console.error('Excel 导出失败:', error);
    ElMessage.error('Excel 导出失败，请重试');
    throw error;
  }
}

/**
 * 从 Excel 列字母转换为列索引（从 1 开始）
 * @param columnLetter 列字母，如 'A', 'AB', 'ABC'
 */
function columnLetterToIndex(columnLetter: string): number {
  let index = 0;
  for (let i = 0; i < columnLetter.length; i++) {
    index = index * 26 + (columnLetter.charCodeAt(i) - 64);
  }
  return index;
}

/**
 * 解析 column 参数，支持数字或字母
 * @param column 列索引（从 0 开始）或列字母
 */
function resolveColumnIndex(column: number | string): number {
  if (typeof column === 'number') {
    return column + 1; // 转换为 1-based
  }
  return columnLetterToIndex(column.toUpperCase());
}

/**
 * 导入 Excel 文件
 * @param file File 对象或 Blob
 * @param options 导入配置，包含字段映射和起始行
 * @returns Promise<ImportedRow[]> 解析后的数据数组
 */
export async function importExcel(
  file: File | Blob,
  options: ImportExcelOptions
): Promise<ImportedRow[]> {
  const {
    mappings,
    startRow = 0,
    sheetIndex = 1,
  } = options;

  if (!mappings || mappings.length === 0) {
    throw new Error('字段映射配置不能为空');
  }

  try {
    const workbook = new ExcelJS.Workbook();
    await workbook.xlsx.load(file);

    const worksheet = workbook.getWorksheet(sheetIndex);
    if (!worksheet) {
      throw new Error(`工作表 ${sheetIndex} 不存在`);
    }

    const results: ImportedRow[] = [];

    // 遍历数据行（从 startRow 开始）
    worksheet.eachRow((row: { getCell: (arg0: number) => any; }, rowIndex: number) => {
      // 跳过表头行
      if (rowIndex <= startRow) {
        return;
      }

      const rowData: ImportedRow = {};

      // 根据映射配置提取数据
      mappings.forEach((mapping) => {
        const colIndex = resolveColumnIndex(mapping.column);
        const cell = row.getCell(colIndex);
        rowData[mapping.field] = cell.value !== undefined ? cell.value : null;
      });

      // 只添加非空行
      const hasValue = Object.values(rowData).some(
        (v) => v !== null && v !== undefined && v !== ''
      );
      if (hasValue) {
        results.push(rowData);
      }
    });

    return results;
  } catch (error) {
    console.error('Excel 导入失败:', error);
    ElMessage.error('Excel 导入失败，请检查文件格式');
    throw error;
  }
}

/**
 * 导入 Excel 文件（自动识别表头映射）
 * @param file File 对象或 Blob
 * @param fieldMapping 字段名到表头名的映射，如 { name: '姓名', age: '年龄' }
 * @param startRow 起始行索引，默认 1（跳过第一行表头）
 * @param sheetIndex 工作表索引，默认 0
 */
export async function importExcelAutoMatch(
  file: File | Blob,
  fieldMapping: Record<string, string>,
  startRow: number = 1,
  sheetIndex: number = 0
): Promise<ImportedRow[]> {
  try {
    const workbook = new ExcelJS.Workbook();
    await workbook.xlsx.load(file);

    const worksheet = workbook.getWorksheet(sheetIndex);
    if (!worksheet) {
      throw new Error(`工作表 ${sheetIndex} 不存在`);
    }

    // 第一行作为表头行，建立列索引到表头名的映射
    const headerRow = worksheet.getRow(1);
    const columnToHeader: Record<number, string> = {};

    headerRow.eachCell((cell: { value: any; }, colNumber: string | number) => {
      if (cell.value) {
        columnToHeader[colNumber as number] = String(cell.value);
      }
    });

    // 建立表头名到列索引的反向映射
    const headerToColumn: Record<string, number> = {};
    for (const [colIndex, header] of Object.entries(columnToHeader)) {
      headerToColumn[header] = parseInt(colIndex);
    }

    // 根据 fieldMapping 生成 mappings 配置
    const mappings: ImportFieldMapping[] = [];
    for (const [field, headerName] of Object.entries(fieldMapping)) {
      const colIndex = headerToColumn[headerName];
      if (colIndex !== undefined) {
        mappings.push({ field, column: colIndex - 1 }); // 转换为 0-based
      }
    }

    // 使用 mappings 解析数据
    return await importExcel(file, { mappings, startRow, sheetIndex });
  } catch (error) {
    console.error('Excel 导入失败:', error);
    ElMessage.error('Excel 导入失败，请检查文件格式');
    throw error;
  }
}

/**
 * 读取 Excel 文件的表头（第一行）
 * @param file File 对象或 Blob
 * @param sheetIndex 工作表索引，默认 0
 */
export async function readExcelHeaders(
  file: File | Blob,
  sheetIndex: number = 0
): Promise<string[]> {
  try {
    const workbook = new ExcelJS.Workbook();
    await workbook.xlsx.load(file);

    const worksheet = workbook.getWorksheet(sheetIndex);
    if (!worksheet) {
      throw new Error(`工作表 ${sheetIndex} 不存在`);
    }

    const headerRow = worksheet.getRow(1);
    const headers: string[] = [];

    headerRow.eachCell((cell: { value: undefined; }) => {
      headers.push(cell.value !== undefined ? String(cell.value) : '');
    });

    return headers;
  } catch (error) {
    console.error('读取 Excel 表头失败:', error);
    throw error;
  }
}
