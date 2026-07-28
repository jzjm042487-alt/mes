import html2canvas from 'html2canvas';
import JsPDF from 'jspdf';

function htmlPdf(title, wrapDom, tableList, type, headerInfo) {
  const pdf = new JsPDF('p', 'mm', 'a4');
  const a4W = 210;
  const margin = 5;
  const contentWidth = a4W - margin * 2;

  // 封面
  const page1 = document.querySelector('#page1');
  html2canvas(page1, {
    useCORS: true,
    scale: 1.2,
    backgroundColor: '#fff'
  }).then(canvas => {
    const h = canvas.height * (contentWidth / canvas.width);
    pdf.addImage(canvas.toDataURL('image/jpeg'), 'JPEG', margin, margin, contentWidth, h);

    const rowsPerPage = 8;
    const pages = [];
    for (let i = 0; i < tableList.length; i += rowsPerPage) {
      pages.push(tableList.slice(i, i + rowsPerPage));
    }

    let idx = 0;
    function addPage() {
      if (idx >= pages.length) {
        pdf.save(title);
        return;
      }

      const data = pages[idx];
      idx++;

      const dom = document.createElement('div');
      dom.style.width = '200mm';
      dom.style.background = '#fff';

      dom.innerHTML = `
      <div style="display:flex;border-bottom:1px solid #000;padding:4px 0;">
        <div style="width:20%;border-right:1px solid #000;"></div>
        <div style="width:80%;text-align:center;font-weight:bold;">
          <div>表面焊缝无损检测委托单</div>
          <div style="font-size:12px;">NDT Commissioning form for Surface Welds</div>
        </div>
      </div>
      <div style="display:flex;border-bottom:1px solid #000;font-size:12px;">
        <div style="width:10%;padding:3px;border-right:1px solid #000;">产品工号<br/>Job No</div>
        <div style="width:15%;padding:3px;border-right:1px solid #000;">${headerInfo.jobNumber || ''}</div>
        <div style="width:10%;padding:3px;border-right:1px solid #000;">部件图号<br/>Draw No</div>
        <div style="width:15%;padding:3px;border-right:1px solid #000;">${headerInfo.partDrawingNumber || ''}</div>
        <div style="width:10%;padding:3px;border-right:1px solid #000;">部件名称<br/>Name</div>
        <div style="width:15%;padding:3px;border-right:1px solid #000;">${headerInfo.momPartsDrawingName || ''}</div>
        <div style="width:10%;padding:3px;border-right:1px solid #000;">坡口形式</div>
        <div style="width:15%;padding:3px;">U型</div>
      </div>

      <table style="width:100%;border-collapse:collapse;border:1px solid #000;margin-top:5px;font-size:11px;">
        <thead>
          <tr style="background:#f5f7fa;height:28px;">
            <td style="border:1px solid #000;text-align:center;">焊缝类型</td>
            <td style="border:1px solid #000;text-align:center;">母材图号</td>
            <td style="border:1px solid #000;text-align:center;">母材材质</td>
            <td style="border:1px solid #000;text-align:center;">母材规格</td>
            <td style="border:1px solid #000;text-align:center;">子材图号</td>
            <td style="border:1px solid #000;text-align:center;">子材规格</td>
            <td style="border:1px solid #000;text-align:center;">子材材质</td>
            <td style="border:1px solid #000;text-align:center;">检测时机</td>
            <td style="border:1px solid #000;text-align:center;">检测方法</td>
            <td style="border:1px solid #000;text-align:center;">检测比例</td>
            <td style="border:1px solid #000;text-align:center;">标准级别</td>
            <td style="border:1px solid #000;text-align:center;">检测数量</td>
            <td style="border:1px solid #000;text-align:center;">备注</td>
          </tr>
        </thead>
        <tbody>
      `;

      data.forEach(row => {
        const spec1 = (row.baseMetalDiameter || '') + (row.baseMetalThickness || '') || '-';
        const spec2 = (row.sonMetalDiameter || '') + (row.sonMetalThickness || '') || '-';

        dom.innerHTML += `
        <tr style="height:26px;">
          <td style="border:1px solid #000;text-align:center;">${row.weldTypeName || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.pDrawingNumber || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.baseMetal || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${spec1}</td>
          <td style="border:1px solid #000;text-align:center;">${row.sDrawingNumber || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${spec2}</td>
          <td style="border:1px solid #000;text-align:center;">${row.sonMetal || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.timing || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.weldingMethod || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.samplingProportion || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.standardLevel || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.weldTotalNum || '-'}</td>
          <td style="border:1px solid #000;text-align:center;">${row.remark || '-'}</td>
        </tr>
        `;
      });

      dom.innerHTML += `</tbody></table>`;
      document.body.appendChild(dom);

      html2canvas(dom, {
        useCORS: true,
        scale: 1.2,
        backgroundColor: '#fff'
      }).then(can => {
        pdf.addPage();
        const ph = can.height * (contentWidth / can.width);
        pdf.addImage(can.toDataURL('image/jpeg'), 'JPEG', margin, margin, contentWidth, ph);
        document.body.removeChild(dom);
        addPage();
      });
    }

    addPage();
  });
}

export default htmlPdf;