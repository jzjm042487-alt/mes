<template>
  <!-- 无损检测委托单弹窗（自定义modals组件） -->
  <modals
    ref="modaldetail"
    modal_title=""
    save_title="打印"
    @save="handlePrint"
    :button_show="true"
    @cancellation="handleClose"
    top="4vh"
    modal_width="70%"
  >
    <!-- 新增：PDF导出专用容器（隐藏，仅用于生成PDF） -->
    <div id="pdf-container" style="display: none;"></div>
    <!-- 分页内容容器（可视化预览，按A4高度拆分） -->
    <div class="preview-container">
      <div 
        class="a4-page" 
        v-for="(page, index) in paginatedContent" 
        :key="index"
        :style="{ height: a4Height + 'px' }"
      >
        <!-- 第一页内容（固定基础信息） -->
        <div v-if="index === 0" class="page-content page-1">
          <!-- 头部基础信息 -->
           <div class="flex" style="justify-content: center;"> 
             <span style="font-size: 17px;font-weight: 600;color:#000">无损检测委托单</span>
           </div>
          <div class="header-info">
            <div class="header-row" style="width: 100%;">
              <div class="header-item">
                <div class="label">工号</div>
                <div class="value">{{ formData.jobNumber }}</div>
              </div>
              <div class="header-item">
                <div class="label">图号</div>
                <div class="value">{{ formData.partDrawingNumber }}</div>
              </div>
              <div class="header-item">
                <div class="label">名称</div>
                <div class="value">{{ formData.name }}</div>
              </div>
              <div class="header-item">
                <div class="label">委托单位</div>
                <div class="value">{{ formData.delegateUnit }}</div>
              </div>
              <div class="header-item">
                <div class="label">坡口形式</div>
                <div class="value">{{ formData.grooveType }}</div>
              </div>
            </div>

            <!-- 检测部位示意图 -->
            <div class="drawing-container">
              <div style="padding-left: 5px;font-weight: 600;font-size: 16px;">检测部位示意图：</div>
              <img style="display: flex;margin: auto;" src="https://gimg3.baidu.com/topone/src=https%3A%2F%2Fbkimg.cdn.bcebos.com%2Fsmart%2Fb3b7d0a20cf431adcbef45b96d6ebbaf2edda2cc32a1-bkimg-process%2Cv_1%2Crw_1%2Crh_1%2Cmaxl_800%2Cpad_1%3Fx-bce-process%3Dimage%2Fresize%2Cm_pad%2Cw_348%2Ch_348%2Ccolor_ffffff&refer=http%3A%2F%2Fwww.baidu.com&app=2011&size=f200,200&n=0&g=0n&er=404&q=75&fmt=auto&maxorilen2heic=2000000?sec=1766250000&t=87a653efdc6f2c1845501a41073ad430" alt="">
              <!-- 附加说明 -->
              <div class="append-note" style="border-bottom: none;">
                <div>附：</div>
                <div>
                  <div>1.如有返修，碳弧气创消缺处100%MT检查 </div>
                  <div>2.根据装炉具体情况，若有热电偶折除修磨处100%MT检查</div>
                </div>
              </div>
            </div>

            <!-- 编制审批信息 -->
            <div class="approve-info" style="border-top:none">
              <div class="approve-item" style="border-right: none;border-bottom: none;">  
                <span class="label">编制人</span>
                <span class="value">{{ formData.editor }}</span>
              </div>
              <div class="approve-item" style="border-bottom: none;">
                <span class="label">编制日期</span>
                <span class="value">{{ formData.editDate }}</span>
              </div>
              <div class="approve-item" style="border-right: none;">
                <span class="label">审批人</span>
                <span class="value">{{ formData.approver || '待审批' }}</span>
              </div>
              <div class="approve-item">
                <span class="label">审批日期</span>
                <span class="value">{{ formData.approveDate || '待审批' }}</span>
              </div>
            </div>
            <!-- 页码 -->
            <div class="page-info">第 {{ index + 1 }} 页 共 {{ paginatedContent.length }} 页</div>
          </div>
        </div>

        <!-- 表格页（动态渲染拆分后的数据） -->
        <div v-else class="page-content page-table">
          <!-- 表格页头部（重复基础信息） -->
          <div class="header-row" style="width: 100%;">
            <div class="header-item">
              <div class="label">工号：</div>
              <div class="value">{{ formData.jobNumber }}</div>
            </div>
            <div class="header-item">
              <div class="label">图号</div>
              <div class="value">{{ formData.partDrawingNumber }}</div>
            </div>
            <div class="header-item">
              <div class="label">名称</div>
              <div class="value">{{ formData.name }}</div>
            </div>
            <div class="header-item">
              <div class="label">委托单位</div>
              <div class="value">{{ formData.delegateUnit }}</div>
            </div>
            <div class="header-item">
              <div class="label">坡口形式</div>
              <div class="value">{{ formData.grooveType }}</div>
            </div>
          </div>
          <!-- 表格（渲染当前页拆分后的数据） -->
          <div class="table-container">
            <el-table
              :data="page.tableData"
              border
              stripe
              :header-cell-style="tableHeaderColor"
              style="width: 100%;"
            >
              <el-table-column label="焊缝编号" width="50"  prop="weldCode" align="center" />
              <el-table-column label="焊接类型" prop="weldTypeName" width="50"  align="center" />
              <el-table-column label="数量" prop="quantity" width="50"  align="center" />
              <el-table-column label="焊接方法" prop="weldCode" align="center" />
              <el-table-column label="部件图号/流转卡号" prop="partNumber" align="center" />
              <el-table-column label="材质" prop="material" align="center" />
              <el-table-column label="规格" prop="specification" align="center" />
              <el-table-column label="检测时机" width="50" prop="detectionTime" align="center" />
              <el-table-column label="检测方法" width="50" prop="detectionMethod" align="center"  />
              <el-table-column label="检测比例" width="50" prop="detectionRatio" align="center"  />
              <el-table-column label="标准/级别"  prop="standard" align="center" />
              <el-table-column label="备注" width="50" prop="remark" align="center" />
            </el-table>
          </div>
          <!-- 页码 -->
          <div class="page-info">第 {{ index + 1 }} 页 共 {{ paginatedContent.length }} 页</div>
        </div>
      </div>
    </div>
  </modals>
</template>

<script>
import html2canvas from 'html2canvas';
import JSPDF from 'jspdf';
import modals from "@/components/modal/modal.vue";

export default {
  name: 'DetectionOrderDialog',
  components: { modals },
  props: {
    formData: {
      type: Object,
      default: () => ({
        jobNumber: '119105',
        partDrawingNumber: '53S2412',
        name: '后竖井包墙集箱',
        delegateUnit: '自贡集箱检查站',
        grooveType: 'U型',
        appendNote: '1.如有返修，碳弧气创消缺处100%MT检查 2.根据装炉具体情况，若有热电偶折除修磨处100%MT检查',
        editor: '金训涛',
        editDate: '2025-12-03',
        approver: '',
        approveDate: ''
      })
    },
    detectionList: {
      type: Array,
      default: () => [
        { weldCode: '1', weldTypeName: '角缝', quantity: '各54', weldingMethod: '手工焊、气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoVG', specification: 'φ57×15', detectionTime: '退火前', detectionMethod: 'MT', detectionRatio: '100%', standard: 'DG1416-2015I', remark: '' },
        { weldCode: '2', weldTypeName: '角缝', quantity: '各54', weldingMethod: '手工焊、气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoVG', specification: 'φ57×15', detectionTime: '退火后', detectionMethod: 'MT', detectionRatio: '100%', standard: 'DG1416-2015I', remark: '' },
        { weldCode: '3', weldTypeName: '角缝', quantity: '各54', weldingMethod: '手工焊、气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoVG', specification: 'φ57×15', detectionTime: '退火前', detectionMethod: 'PA', detectionRatio: '10%', standard: 'DG1444.2-2025', remark: '' },
        { weldCode: '4', weldTypeName: '角缝', quantity: '各55', weldingMethod: '手工焊、气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoVG', specification: 'φ38.1×9', detectionTime: '退火前', detectionMethod: 'MT', detectionRatio: '100%', standard: 'DG1416-2015I', remark: '' },
        { weldCode: '5', weldTypeName: '角缝', quantity: '各55', weldingMethod: '手工焊、气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoVG', specification: 'φ38.1×9', detectionTime: '退火后', detectionMethod: 'MT', detectionRatio: '100%', standard: 'DG1416-2015I', remark: '' },
        { weldCode: '6', weldTypeName: '角缝', quantity: '各55', weldingMethod: '手工焊、气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoVG', specification: 'φ38.1×9', detectionTime: '退火前', detectionMethod: 'PA', detectionRatio: '10%', standard: 'DG1444.2-2025', remark: '' },
        { weldCode: '7', weldTypeName: '角缝', quantity: '各54', weldingMethod: '气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoV', specification: '68', detectionTime: '退火前', detectionMethod: 'MT', detectionRatio: '10%', standard: 'DG1416-2015', remark: '' },
        { weldCode: '8', weldTypeName: '角缝', quantity: '各54', weldingMethod: '气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoV', specification: '68', detectionTime: '退火前', detectionMethod: 'MT', detectionRatio: '10%', standard: 'DG1416-2015', remark: '' },
        { weldCode: '9', weldTypeName: '角缝', quantity: '各54', weldingMethod: '气体保护焊', partNumber: '0/112#/113 53S2412-8-#', material: '12Cr1MoV', specification: '68', detectionTime: '退火前', detectionMethod: 'MT', detectionRatio: '10%', standard: 'DG1416-2015', remark: '' },
      ]
    }
  },
  data() {
    return {
      drawingFileList: [],
      a4Height: 1123, // A4纵向高度（96DPI），固定值
      a4Width: 794,   // A4横向宽度（96DPI），固定值
      paginatedContent: [], // 动态分页数据（[{tableData: []}, ...]）
      rowHeight: 40, // 表格行高度（估算，根据实际样式调整）
      tableHeaderHeight: 50, // 表格表头高度（估算）
      pageHeaderHeight: 80, // 表格页头部基础信息高度（估算）
      pageFooterHeight: 30 // 页码高度（估算）
    };
  },
  watch: {
    // 监听detectionList变化，自动分页
    detectionList: {
      handler() {
        this.autoPaginateTableData();
      },
      immediate: true,
      deep: true
    }
  },
  methods: {
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:#000;background-color:#F0F0F1;font-size:13px";
      }
    },

    // 核心：自动分页逻辑
    autoPaginateTableData() {
      const tableData = this.detectionList || [];
      if (tableData.length === 0) {
        this.paginatedContent = [1, { tableData: [] }]; // 至少保留2页
        return;
      }

      // 计算单页表格最大可容纳行数
      const pageUsableHeight = this.a4Height - this.pageHeaderHeight - this.pageFooterHeight; // 页面可用高度
      const maxRowsPerPage = Math.floor((pageUsableHeight - this.tableHeaderHeight) / this.rowHeight);

      if (maxRowsPerPage <= 0) {
        this.paginatedContent = [1, { tableData: tableData }]; // 异常时默认一页
        return;
      }

      // 拆分表格数据
      const tablePages = [];
      for (let i = 0; i < tableData.length; i += maxRowsPerPage) {
        tablePages.push({
          tableData: tableData.slice(i, i + maxRowsPerPage)
        });
      }

      // 组合分页内容（第一页为基础信息，后续为表格页）
      this.paginatedContent = [1, ...tablePages];
    },

    // 初始化弹窗
    init() {
      setTimeout(() => {
        this.$refs.modaldetail.handchange(true);
      }, 100);
    },

    // 关闭弹窗
    handleClose() {
      this.$refs.modaldetail.handchange(false);
    },

    // 打印委托单（按A4分页打印）
    handlePrint() {
      const printWindow = window.open('', '_blank');
      const printStyle = `
        <style>
          @media print {
            @page {
              size: A4 portrait; /* 强制A4纵向打印 */
              margin: 15mm; /* A4默认边距 */
            }
            body { 
              font-family: "Microsoft YaHei", sans-serif; 
              margin: 0; 
              padding: 0; 
            }
            .a4-page {
              width: ${this.a4Width}px; 
              height: ${this.a4Height}px; 
              margin: 0 auto 15px; 
              page-break-after: always; /* 每页后自动分页 */
              overflow: hidden;
            }
            .page-table:last-child {
              page-break-after: avoid; /* 最后一页不加分页符 */
            }
            .page-content {
              padding: 20px;
              height: 100%;
              box-sizing: border-box;
            }
            /* 表格样式适配 */
            .el-table { width: 100%; font-size: 12px; }
            .el-table th { padding: 6px; }
            .el-table td { padding: 4px; }
            .page-info { text-align: right; margin-top: 10px; color: #606266; }
          }
        </style>
      `;

      // 生成打印内容
      let printContent = `
        <html>
          <head>
            <meta charset="UTF-8">
            <title>无损检测委托单</title>
            <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/element-ui/2.15.13/theme-chalk/index.css">
            ${printStyle}
          </head>
          <body>
      `;

      // 第一页（基础信息）
      printContent += `
        <div class="a4-page">
          <div class="page-content">
            ${this.generatePage1Content()}
          </div>
        </div>
      `;

      // 表格页（动态生成）
      this.paginatedContent.slice(1).forEach((page, idx) => {
        printContent += `
          <div class="a4-page ${idx === this.paginatedContent.slice(1).length - 1 ? 'page-table:last-child' : 'page-table'}">
            <div class="page-content">
              ${this.generateTablePageContent(page.tableData, idx + 2)}
            </div>
          </div>
        `;
      });

      printContent += `
          </body>
        </html>
      `;

      printWindow.document.write(printContent);
      printWindow.document.close();
      printWindow.print();
    },

    // 导出PDF（按A4分页导出）
    handleExportPdf() {
      this.$loading({ text: '正在导出PDF，请稍候...' });
      const pdfContainer = document.getElementById('pdf-container');
      pdfContainer.innerHTML = '';

      // 1. 生成所有A4页面（插入隐藏容器）
      // 第一页（基础信息）
      const page1 = this.createA4PageElement(this.generatePage1Content(), 1);
      pdfContainer.appendChild(page1);

      // 表格页（动态生成）
      this.paginatedContent.slice(1).forEach((page, idx) => {
        const tablePage = this.createA4PageElement(
          this.generateTablePageContent(page.tableData, idx + 2),
          idx + 2
        );
        pdfContainer.appendChild(tablePage);
      });

      // 2. 按页生成PDF
      const pdf = new JSPDF('p', 'px', [this.a4Width, this.a4Height]); // 'p'=纵向，A4尺寸
      const pages = pdfContainer.querySelectorAll('.a4-page');

      // 递归生成每一页PDF
      const generatePdfPage = async (index = 0) => {
        if (index >= pages.length) {
          // 所有页生成完成，保存PDF
          const fileName = `无损检测委托单_${this.formData.jobNumber}_${this.formData.partDrawingNumber}.pdf`;
          pdf.save(fileName);
          this.$loading().close();
          this.$message.success('PDF导出成功！');
          return;
        }

        // 生成当前页canvas
        const canvas = await html2canvas(pages[index], {
          scale: 2, // 提高清晰度（避免模糊）
          useCORS: true,
          allowTaint: false,
          logging: false
        });
        const imgData = canvas.toDataURL('image/jpeg', 1.0);

        // 添加当前页到PDF（第一页无需添加新页，后续页需添加）
        if (index > 0) pdf.addPage();
        pdf.addImage(imgData, 'JPEG', 0, 0, this.a4Width, this.a4Height);

        // 生成下一页
        generatePdfPage(index + 1);
      };

      generatePdfPage().catch(error => {
        this.$loading().close();
        this.$message.error('PDF导出失败：' + error.message);
        console.error('导出失败：', error);
      });
    },

    // 生成A4页面DOM元素
    createA4PageElement(content, pageIndex) {
      const div = document.createElement('div');
      div.className = `a4-page ${pageIndex === this.paginatedContent.length ? 'page-last' : ''}`;
      div.style.width = `${this.a4Width}px`;
      div.style.height = `${this.a4Height}px`;
      div.style.padding = '20px';
      div.style.boxSizing = 'border-box';
      div.style.overflow = 'hidden';
      div.innerHTML = content;
      return div;
    },

    // 生成第一页内容（基础信息）
    generatePage1Content() {
      return `
        <div class="header-info">
          <div class="header-row">
            <div class="header-item"><span class="label">工号：</span><span class="value">${this.formData.jobNumber}</span></div>
            <div class="header-item"><span class="label">图号：</span><span class="value">${this.formData.partDrawingNumber}</span></div>
            <div class="header-item"><span class="label">名称：</span><span class="value">${this.formData.name}</span></div>
            <div class="header-item"><span class="label">委托单位：</span><span class="value">${this.formData.delegateUnit}</span></div>
            <div class="header-item"><span class="label">坡口形式：</span><span class="value">${this.formData.grooveType}</span></div>
          </div>
          <div class="drawing-container">
            <span class="label">检测部位示意图：</span>
            <div class="drawing-upload"><img src="https://gimg3.baidu.com/topone/src=https%3A%2F%2Fbkimg.cdn.bcebos.com%2Fsmart%2Fb3b7d0a20cf431adcbef45b96d6ebbaf2edda2cc32a1-bkimg-process%2Cv_1%2Crw_1%2Crh_1%2Cmaxl_800%2Cpad_1%3Fx-bce-process%3Dimage%2Fresize%2Cm_pad%2Cw_348%2Ch_348%2Ccolor_ffffff&refer=http%3A%2F%2Fwww.baidu.com&app=2011&size=f200,200&n=0&g=0n&er=404&q=75&fmt=auto&maxorilen2heic=2000000?sec=1766250000&t=87a653efdc6f2c1845501a41073ad430" style="max-height: 300px;margin: 10px auto;display: block;" alt=""></div>
          </div>
          <div class="append-note"><span class="label">附：</span><span class="content">${this.formData.appendNote}</span></div>
          <div class="approve-info">
            <div class="approve-item"><span class="label">编制人：</span><span class="value">${this.formData.editor}</span></div>
            <div class="approve-item"><span class="label">编制日期：</span><span class="value">${this.formData.editDate}</span></div>
            <div class="approve-item"><span class="label">审批人：</span><span class="value">${this.formData.approver || '待审批'}</span></div>
            <div class="approve-item"><span class="label">审批日期：</span><span class="value">${this.formData.approveDate || '待审批'}</span></div>
          </div>
          <div class="page-info">第 1 页 共 ${this.paginatedContent.length} 页</div>
        </div>
      `;
    },

    // 生成表格页内容
    generateTablePageContent(tableData, pageIndex) {
      const tableRows = tableData.map(item => `
        <tr>
          <td align="center">${item.weldCode || ''}</td>
          <td align="center">${item.weldTypeName || ''}</td>
          <td align="center">${item.quantity || ''}</td>
          <td align="center">${item.weldingMethod || ''}</td>
          <td align="center">${item.partNumber || ''}</td>
          <td align="center">${item.material || ''}</td>
          <td align="center">${item.specification || ''}</td>
          <td align="center">${item.detectionTime || ''}</td>
          <td align="center">${item.detectionMethod || ''}</td>
          <td align="center">${item.detectionRatio || ''}</td>
          <td align="center">${item.standard || ''}</td>
          <td align="center">${item.remark || ''}</td>
        </tr>
      `).join('');

      return `
        <div class="table-header">
          <div class="header-row">
            <div class="header-item"><span class="label">工号：</span><span class="value">${this.formData.jobNumber}</span></div>
            <div class="header-item"><span class="label">图号：</span><span class="value">${this.formData.partDrawingNumber}</span></div>
            <div class="header-item"><span class="label">名称：</span><span class="value">${this.formData.name}</span></div>
            <div class="header-item"><span class="label">委托单位：</span><span class="value">${this.formData.delegateUnit}</span></div>
            <div class="header-item"><span class="label">坡口形式：</span><span class="value">${this.formData.grooveType}</span></div>
          </div>
        </div>
        <div class="table-container">
          <table border="1" cellpadding="4" cellspacing="0" style="width:100%;border-collapse:collapse;font-size:12px;">
            <thead>
              <tr style="background-color:#F0F0F1;">
                <<th align="center">焊缝编号</</th>
                <<th align="center">焊接类型</</th>
                <<th align="center">数量</</th>
                <<th align="center">焊接方法</</th>
                <<th align="center">部件图号/流转卡号</</th>
                <<th align="center">材质</</th>
                <<th align="center">规格</</th>
                <<th align="center">检测时机</</th>
                <<th align="center">检测方法</</th>
                <<th align="center">检测比例</</th>
                <<th align="center">标准/级别</</th>
                <<th align="center">备注</</th>
              </tr>
            </thead>
            <tbody>${tableRows}</tbody>
          </table>
        </div>
        <div class="page-info">第 ${pageIndex} 页 共 ${this.paginatedContent.length} 页</div>
      `;
    },

    // 预览检测部位示意图
    handlePreviewDrawing(file) {
      this.$previewImage([file.url]);
    },

    // 图片上传超出限制
    handleExceed() {
      this.$message.warning('仅支持上传1张检测部位示意图');
    }
  }
};
</script>

<style scoped>
/* 预览页样式（按A4高度固定） */
.preview-container {
  padding: 10px;
  background-color: #f8f8f8;
  overflow-y: auto;
  max-height: 75vh;
}

.a4-page {
  width: 794px; /* A4宽度（96DPI） */
  margin: 0 auto 20px;
  background: #fff;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
  overflow: hidden;
}

.page-content {
  padding: 20px;
  height: 100%;
  box-sizing: border-box;
}

/* 头部信息样式 */
.header-info { margin-bottom: 15px; font-size: 12px;}
.approve-info {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}
.approve-info>.approve-item {
  width: 50%;
  border: 2px solid #aaabad;
  height: 38px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-sizing: border-box;
}
.header-row {
  display: flex;
  flex-wrap: wrap;
  font-size: 12px;
  width: 100%;
}
.header-item {
  border: 2px solid #aaabad;
  border-left: none;
  width: 20%;
  display: flex;
  align-items: center;
  justify-content: center;
  height: 38px;
  box-sizing: border-box;
}
/* 单独给第一个.header-item添加左侧边框 */
.header-row .header-item:first-child {
  border-left: 2px solid #aaabad;
}
/* 最后一个.header-item添加右侧边框（修复边框缺失） */
.header-row .header-item:last-child {
  border-right: 2px solid #aaabad;
}

.label {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 40%;
  border-right: 2px solid #aaabad;
  height: 100%;
  white-space: nowrap;
}
.value { 
  display: flex;
  align-items: center;
  justify-content: center;
  width: 60%;
  height: 100%;
  padding: 0 5px;
  box-sizing: border-box;
  text-align: center;
 }

/* 检测部位示意图样式 */
.drawing-container {
  width: 100%;
  height: 300px; /* 调整示意图区域高度，避免占用过多空间 */
  font-size: 14px;
  border-right: 2px solid #aaabad;
  border-left: 2px solid #aaabad;
  border-top: none;
  box-sizing: border-box;
  padding: 10px;
}
.drawing-container img {
  max-height: 250px;
  max-width: 100%;
  object-fit: contain;
}

/* 附加说明样式 */
.append-note {
  display: flex;
  width: 100%;
  text-align: left;
  font-size: 14px;
  line-height: 1.5;
  color: #000;
  padding: 10px;
  /* border: 2px solid #aaabad; */
  border-top: none;
  box-sizing: border-box;
}
.append-note>div:first-child {
  font-weight: 600;
  margin-right: 10px;
  white-space: nowrap;
}

/* 表格容器样式 */
.table-container {
  max-height: calc(100% - 120px); /* 预留头部和页码高度 */
  overflow-y: auto;
  margin-top: 10px;
}
.el-table { font-size: 13px; }
.el-table th { font-size: 14px; padding: 8px; }
.el-table td { padding: 6px; }

/* 页码信息样式 */
.page-info {
  text-align: center;
  color: #606266;
  font-size: 14px;
  margin-top: 8px;
}

/* 响应式适配（移动端预览） */
@media (max-width: 768px) {
  .a4-page { width: 100%; }
  .header-item { min-width: 120px; font-size: 13px; }
  .el-table { font-size: 12px; }
}
</style>