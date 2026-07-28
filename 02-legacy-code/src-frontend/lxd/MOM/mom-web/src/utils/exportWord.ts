import { ElMessage } from 'element-plus';
import {
  Document,
  Packer,
  Paragraph,
  Table,
  TableRow,
  TableCell,
  TextRun,
  AlignmentType,
  WidthType,
  BorderStyle,
  ShadingType,
  convertMillimetersToTwip,
} from 'docx';
import { saveAs } from 'file-saver';

interface ExportWordOptions {
  pageWidth?: number;  // mm
  pageHeight?: number; // mm
  marginTop?: number;    // mm
  marginRight?: number;  // mm
  marginBottom?: number; // mm
  marginLeft?: number;   // mm
}

/**
 * 将HTML解析为docx文档子元素
 */
function parseHtmlToDocxChildren(element: HTMLElement, options: ExportWordOptions = {}): (Paragraph | Table)[] {
  const children: (Paragraph | Table)[] = [];

  // 遍历所有子元素
  const processNode = (node: Node): (Paragraph | Table | null)[] => {
    const results: (Paragraph | Table | null)[] = [];

    if (node.nodeType === Node.ELEMENT_NODE) {
      const el = node as HTMLElement;

      // 处理表格
      if (el.tagName === 'TABLE') {
        const table = parseTable(el);
        if (table) {
          results.push(table);
        }
        return results;
      }

      // 处理标题行（th）
      if (el.tagName === 'TH') {
        const content = el.textContent?.trim() || '';
        if (content) {
          results.push(
            new Paragraph({
              alignment: AlignmentType.CENTER,
              spacing: { before: 200, after: 100 },
              children: [
                new TextRun({
                  text: content,
                  bold: true,
                  size: 32,
                  font: 'SimSun',
                }),
              ],
            })
          );
        }
        return results;
      }

      // 处理段落
      if (el.tagName === 'P' || el.tagName === 'DIV') {
        // 检查是否是标题容器
        const titleCn = el.querySelector('.title-cn');
        const titleEn = el.querySelector('.title-en');

        if (titleCn && titleEn) {
          // 表格标题区域
          results.push(
            new Paragraph({
              alignment: AlignmentType.LEFT,
              spacing: { before: 100, after: 50 },
              children: [
                new TextRun({
                  text: titleCn.textContent?.trim() || '',
                  bold: true,
                  size: 28,
                  font: 'SimSun',
                }),
              ],
            })
          );
          results.push(
            new Paragraph({
              alignment: AlignmentType.LEFT,
              spacing: { after: 100 },
              children: [
                new TextRun({
                  text: titleEn.textContent?.trim() || '',
                  size: 22,
                  font: 'Times New Roman',
                }),
              ],
            })
          );
          return results;
        }

        // 检查是否是产品信息
        const infoItem = el.querySelector('.info-row, .info-item');
        if (infoItem) {
          const text = el.textContent?.trim() || '';
          if (text) {
            results.push(
              new Paragraph({
                alignment: AlignmentType.RIGHT,
                spacing: { after: 50 },
                children: [
                  new TextRun({
                    text: text,
                    size: 24,
                    font: 'SimSun',
                  }),
                ],
              })
            );
          }
          return results;
        }

        // 普通div/p
        const text = el.textContent?.trim();
        if (text) {
          results.push(
            new Paragraph({
              children: [
                new TextRun({
                  text: text,
                  size: 24,
                  font: 'SimSun',
                }),
              ],
            })
          );
        }
        return results;
      }

      // 处理表头单元格
      if (el.tagName === 'THEAD') {
        const rows = el.querySelectorAll('tr');
        rows.forEach((row) => {
          const cells = row.querySelectorAll('th');
          const cellContents: { text: string; colSpan: number }[][] = [];

          cells.forEach((cell) => {
            const text = cell.textContent?.trim() || '';
            const colspan = parseInt(cell.getAttribute('colspan') || '1');
            if (text) {
              cellContents.push([{ text, colSpan: colspan }]);
            }
          });
        });
      }

      // 递归处理子节点
      el.childNodes.forEach((child) => {
        results.push(...processNode(child).filter(Boolean) as (Paragraph | Table)[]);
      });
    }

    return results;
  };

  // 解析表格
  function parseTable(tableEl: HTMLElement): Table | null {
    const rows: TableRow[] = [];

    // 获取所有行
    const trs = tableEl.querySelectorAll('tr');

    trs.forEach((tr) => {
      const cells = tr.querySelectorAll('th, td');
      const tableCells: TableCell[] = [];

      cells.forEach((cell) => {
        const cellEl = cell as HTMLElement;
        const text = cellEl.textContent?.trim() || '';

        // 获取单元格样式
        const isHeader = cell.tagName === 'TH';
        const bgColor = getComputedStyle(cellEl).backgroundColor;
        const hasBackground = bgColor && bgColor !== 'rgba(0, 0, 0, 0)' && bgColor !== 'transparent';

        // 获取对齐方式
        const align = getComputedStyle(cellEl).textAlign;
        let alignment: typeof AlignmentType[keyof typeof AlignmentType] = AlignmentType.CENTER;
        if (align === 'left') alignment = AlignmentType.LEFT;
        else if (align === 'right') alignment = AlignmentType.RIGHT;

        // 解析colspan
        const colspan = parseInt(cellEl.getAttribute('colspan') || '1');
        const rowspan = parseInt(cellEl.getAttribute('rowspan') || '1');

        // 创建单元格
        const tableCell = new TableCell({
          columnSpan: colspan,
          rowSpan: rowspan,
          shading: isHeader || hasBackground ? {
            type: ShadingType.CLEAR,
            color: 'auto',
            fill: isHeader ? 'F2F2F2' : (hasBackground ? convertColor(bgColor) : undefined),
          } : undefined,
          children: [
            new Paragraph({
              alignment,
              spacing: { before: 50, after: 50 },
              children: [
                new TextRun({
                  text,
                  bold: isHeader,
                  size: 21,
                  font: 'SimSun',
                }),
              ],
            }),
          ],
        });

        tableCells.push(tableCell);
      });

      if (tableCells.length > 0) {
        rows.push(new TableRow({ children: tableCells }));
      }
    });

    if (rows.length === 0) return null;

    return new Table({
      width: { size: 100, type: WidthType.PERCENTAGE },
      rows,
      borders: {
        top: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
        bottom: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
        left: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
        right: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
        insideHorizontal: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
        insideVertical: { style: BorderStyle.SINGLE, size: 1, color: '000000' },
      },
    });
  }

  // 处理子节点
  element.childNodes.forEach((child) => {
    children.push(...processNode(child).filter(Boolean) as (Paragraph | Table)[]);
  });

  return children;
}

/**
 * 转换颜色格式 rgba/rgb转hex
 */
function convertColor(color: string): string {
  if (color.startsWith('#')) return color.slice(1);

  const rgba = color.match(/[\d.]+/g);
  if (!rgba || rgba.length < 3) return 'FFFFFF';

  const r = parseInt(rgba[0]).toString(16).padStart(2, '0');
  const g = parseInt(rgba[1]).toString(16).padStart(2, '0');
  const b = parseInt(rgba[2]).toString(16).padStart(2, '0');

  return `${r}${g}${b}`.toUpperCase();
}

/**
 * 导出DOM元素为Word文档
 */
export async function exportWord(
  elementId: string,
  fileName: string,
  options: ExportWordOptions = {}
): Promise<void> {
  const element = document.getElementById(elementId);
  if (!element) {
    throw new Error(`元素 ${elementId} 未找到`);
  }

  try {
    const children = parseHtmlToDocxChildren(element, options);
    const doc = new Document({
      sections: [
        {
          properties: {
            page: {
              size: {
                width: convertMillimetersToTwip(options.pageWidth || 210),
                height: convertMillimetersToTwip(options.pageHeight || 297),
              },
              margin: {
                top: convertMillimetersToTwip(options.marginTop || 20),
                right: convertMillimetersToTwip(options.marginRight || 20),
                bottom: convertMillimetersToTwip(options.marginBottom || 20),
                left: convertMillimetersToTwip(options.marginLeft || 20),
              },
            },
          },
          children,
        },
      ],
    });
    const blob = await Packer.toBlob(doc);
    saveAs(blob, fileName);
    ElMessage.success('Word文档导出成功');
  } catch (error) {
    console.error('导出Word失败:', error);
    ElMessage.error('导出Word失败，请重试');
    throw error;
  }
}

/**
 * 导出多个元素合并为一个Word文档
 */
export async function exportMultiElementWord(
  elements: { id: string; name: string }[],
  fileName: string,
  options: ExportWordOptions = {}
): Promise<void> {
  try {
    const allChildren: (Paragraph | Table)[] = [];

    elements.forEach((item, index) => {
      const element = document.getElementById(item.id);
      if (!element) {
        console.warn(`元素 ${item.id} 未找到，跳过`);
        return;
      }

      // 解析当前元素
      const children = parseHtmlToDocxChildren(element, options);

      // 添加到总内容
      allChildren.push(...children);

      // 添加分页（最后一页不加分页符）
      if (index < elements.length - 1) {
        allChildren.push(
          new Paragraph({
            pageBreakBefore: true,
            children: [],
          })
        );
      }
    });

    if (allChildren.length === 0) {
      throw new Error('没有可导出的元素');
    }

    const doc = new Document({
      sections: [
        {
          properties: {
            page: {
              size: {
                width: convertMillimetersToTwip(options.pageWidth || 210),
                height: convertMillimetersToTwip(options.pageHeight || 297),
              },
              margin: {
                top: convertMillimetersToTwip(options.marginTop || 20),
                right: convertMillimetersToTwip(options.marginRight || 20),
                bottom: convertMillimetersToTwip(options.marginBottom || 20),
                left: convertMillimetersToTwip(options.marginLeft || 20),
              },
            },
          },
          children: allChildren,
        },
      ],
    });

    const blob = await Packer.toBlob(doc);
    saveAs(blob, fileName);
    ElMessage.success('Word文档导出成功');
  } catch (error) {
    console.error('导出Word失败:', error);
    ElMessage.error('导出Word失败，请重试');
    throw error;
  }
}
