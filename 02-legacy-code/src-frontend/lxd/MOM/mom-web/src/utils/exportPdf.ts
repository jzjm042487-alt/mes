import html2canvas from 'html2canvas';
import jsPDF from 'jspdf';

interface ExportElement {
  id: string;
  name: string;
}

/**
 * 导出单个元素的PDF
 * @param elementId 要导出的 DOM id
 * @param fileName 文件名
 */
export async function exportQualityPdf(
  elementId: string,
  fileName = '质保书.pdf'
) {
  const element = document.getElementById(elementId);
  if (!element) return;

  const canvas = await html2canvas(element, {
    scale: 2,
    useCORS: true,
    backgroundColor: '#fff'
  });

  const imgData = canvas.toDataURL('image/png');
  const pdf = new jsPDF('p', 'mm', 'a4');

  const pageWidth = 210;
  const pageHeight = 297;

  const imgProps = pdf.getImageProperties(imgData);
  const imgWidth = pageWidth;
  const imgHeight = (imgProps.height * imgWidth) / imgProps.width;

  if (imgHeight < pageHeight) {
    pdf.addImage(imgData, 'PNG', 0, 0, imgWidth, imgHeight);
  } else {
    let remainingHeight = imgHeight;
    let position = 0;
    while (remainingHeight > 0) {
      pdf.addImage(imgData, 'PNG', 0, position, imgWidth, imgHeight);
      remainingHeight -= pageHeight;
      position -= pageHeight;
      if (remainingHeight > 0) {
        pdf.addPage();
      }
    }
  }

  pdf.save(fileName);
}

/**
 * 导出多个元素合并到一个PDF
 * @param elements 要导出的元素列表
 * @param fileName 文件名
 */
export async function exportMultiElementPdf(
  elements: ExportElement[],
  fileName = '合并文档.pdf'
) {
  if (elements.length === 0) {
    throw new Error('没有要导出的元素');
  }

  const pdf = new jsPDF('p', 'mm', 'a4');
  const pageWidth = 210;
  const pageHeight = 297;
  const margin = 10;

  for (let i = 0; i < elements.length; i++) {
    const { id } = elements[i];
    const element = document.getElementById(id);

    if (!element) {
      console.warn(`元素 ${id} 未找到，跳过`);
      continue;
    }

    const canvas = await html2canvas(element, {
      scale: 2,
      useCORS: true,
      backgroundColor: '#fff'
    });

    const imgData = canvas.toDataURL('image/png');
    const imgProps = pdf.getImageProperties(imgData);

    const availableWidth = pageWidth - margin * 2;
    const imgWidth = availableWidth;
    const imgHeight = (imgProps.height * imgWidth) / imgProps.width;

    if (i > 0) {
      pdf.addPage();
    }

    let yOffset = margin;
    let remainingHeight = imgHeight;

    while (remainingHeight > 0) {
      const pageContentHeight = pageHeight - margin * 2;

      pdf.addImage(
        imgData,
        'PNG',
        margin,
        yOffset - (imgHeight - remainingHeight),
        imgWidth,
        imgHeight,
        undefined,
        'FAST'
      );

      remainingHeight -= pageContentHeight;
      if (remainingHeight > 0) {
        pdf.addPage();
        yOffset = margin;
      }
    }
  }

  pdf.save(fileName);
}

/**
 * 导出单个元素到指定页面的PDF
 * @param elementId DOM元素ID
 * @param pageSize 页面大小
 * @param orientation 方向 'p' | 'l'
 */
export async function exportToPdf(
  elementId: string,
  fileName: string,
  options: {
    pageSize?: 'a4' | 'a3' | 'letter';
    orientation?: 'p' | 'l';
    scale?: number;
  } = {}
) {
  const { pageSize = 'a4', orientation = 'p', scale = 2 } = options;

  const element = document.getElementById(elementId);
  if (!element) {
    throw new Error(`元素 ${elementId} 未找到`);
  }

  const canvas = await html2canvas(element, {
    scale,
    useCORS: true,
    backgroundColor: '#ffffff'
  });

  const imgData = canvas.toDataURL('image/png');
  const pdf = new jsPDF(orientation, 'mm', pageSize);

  const pageWidth = orientation === 'p' ? 210 : 297;
  const pageHeight = orientation === 'p' ? 297 : 210;

  const imgProps = pdf.getImageProperties(imgData);
  const imgWidth = pageWidth;
  const imgHeight = (imgProps.height * imgWidth) / imgProps.width;

  if (imgHeight <= pageHeight) {
    pdf.addImage(imgData, 'PNG', 0, 0, imgWidth, imgHeight);
  } else {
    let remainingHeight = imgHeight;
    let position = 0;
    while (remainingHeight > 0) {
      pdf.addImage(imgData, 'PNG', 0, position, imgWidth, imgHeight);
      remainingHeight -= pageHeight;
      position -= pageHeight;
      if (remainingHeight > 0) {
        pdf.addPage();
      }
    }
  }

  pdf.save(fileName);
}
