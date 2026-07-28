<template>
  <div class="file-preview">
    <!-- 图片预览区域 -->
    <div v-if="fileType === 'image'" class="image-preview">
      <div v-if="!imageUrl && !loading" class="empty-tip">
        图片文件加载失败
      </div>
      <img 
        v-if="imageUrl" 
        :src="imageUrl" 
        alt="预览图片" 
        class="preview-img"
        @error="handleImageError"
      >
    </div>

    <!-- Excel 预览区域 -->
    <div v-if="fileType === 'xlsx'" class="excel-preview">
      <div v-if="Object.keys(excelData).length === 0 && !loading" class="empty-tip">
        该Excel文件无数据
      </div>
      <table 
        v-for="(sheet, sheetName) in excelData" 
        :key="sheetName" 
        class="excel-table"
        v-if="sheet.length > 0"
      >
        <caption style="font-weight: bold; margin: 10px 0; font-size: 16px;">{{ sheetName }}</caption>
        <thead>
          <tr>
            <th v-for="(header, index) in sheet[0]" :key="index">{{ header || '-' }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(row, rowIndex) in sheet" :key="rowIndex" v-if="rowIndex > 0">
            <td v-for="(cell, cellIndex) in row" :key="cellIndex">{{ cell || '-' }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Word 预览区域 -->
    <div v-if="fileType === 'docx'" class="docx-preview">
      <div v-if="!docxHtml && !loading" class="empty-tip">
        该Word文件无内容
      </div>
      <div v-html="docxHtml"></div>
    </div>

    <!-- 加载提示 -->
    <div v-if="loading" class="loading">
      <i class="el-icon-loading el-icon--loading"></i>
      <span>正在加载文件...</span>
    </div>

    <!-- 错误提示 -->
    <div v-if="errorMsg" class="error-tip">
      <i class="el-icon-error"></i>
      {{ errorMsg }}
    </div>
  </div>
</template>

<script>
const XLSX = require('xlsx');
import mammoth from 'mammoth';

// 防抖函数（防止watch重复触发）
function debounce(fn, delay) {
  let timer = null;
  return function(...args) {
    if (timer) clearTimeout(timer);
    timer = setTimeout(() => {
      fn.apply(this, args);
    }, delay);
  };
}

// 图片类型判断
const IMAGE_TYPES = ['jpg', 'jpeg', 'png', 'gif', 'bmp', 'webp'];

export default {
  name: 'FilePreview',
  props: {
    // 文件 URL 或 File 对象
    fileUrl: {
      type: String,
      required: true
    },
    // 文件类型（xlsx/docx/image）
    fileType: {
      type: String,
      required: true,
      validator: (val) => ['xlsx', 'docx', 'image'].includes(val)
    }
  },
  watch: {
    // 防抖监听fileUrl变化，避免重复解析
    fileUrl: debounce(function(newVal) {
      if (newVal) {
        // 取消上一次的请求/解析
        if (this.abortController) {
          this.abortController.abort();
        }
        // 清空旧数据
        this.excelData = {};
        this.docxHtml = '';
        this.imageUrl = '';
        this.errorMsg = '';
        // 重新加载
        this.loadFile();
      }
    }, 300) // 300ms防抖，避免快速切换文件
  },
  data() {
    return {
      excelData: {},
      docxHtml: '',
      imageUrl: '', // 图片预览地址
      loading: false,
      errorMsg: '',
      abortController: null // 用于取消fetch请求
    };
  },
  mounted() {
    this.loadFile();
  },
  beforeDestroy() {
    // 组件销毁时取消请求，避免内存泄漏
    if (this.abortController) {
      this.abortController.abort();
    }
    // 释放图片URL内存
    if (this.imageUrl) {
      URL.revokeObjectURL(this.imageUrl);
    }
  },
  methods: {
    // 加载文件（异步+取消请求+大小限制）
    async loadFile() {
      // 限制文件大小：图片最大5MB，文档最大10MB
      const MAX_SIZE = this.fileType === 'image' ? 10 * 1024 * 1024 : 30 * 1024 * 1024;
      this.loading = true;
      this.errorMsg = '';

      try {
        if (!this.fileUrl) {
          throw new Error('文件地址为空');
        }

        // 创建取消控制器
        this.abortController = new AbortController();
        const signal = this.abortController.signal;

        // 1. 图片文件直接加载（无需解析）
        if (this.fileType === 'image') {
          // 方式1：直接使用URL（简单）
          // this.imageUrl = this.fileUrl;
          
          // 方式2：转为Base64（避免跨域，推荐）
          const response = await fetch(this.fileUrl, {
            method: 'GET',
            signal,
            headers: { 'Accept': '*/*' }
          });

          if (!response.ok) {
            throw new Error(`图片请求失败：${response.status} ${response.statusText}`);
          }

          const blob = await response.blob();
          // 验证图片类型
          if (!blob.type.startsWith('image/')) {
            // throw new Error('文件类型不是图片');
          }
          // 验证文件大小
          if (blob.size > MAX_SIZE) {
            throw new Error(`图片过大（${(blob.size/1024/1024).toFixed(1)}MB），仅支持10MB以内的图片`);
          }
          // 创建预览URL
          this.imageUrl = URL.createObjectURL(blob);
          this.loading = false;
          return;
        }

        // 2. 文档文件（XLSX/DOCX）处理逻辑
        // 先请求文件头，获取文件大小
        const headResponse = await fetch(this.fileUrl, {
          method: 'HEAD',
          signal,
          headers: { 'Accept': '*/*' }
        });

        if (!headResponse.ok) {
          throw new Error(`文件请求失败：${headResponse.status} ${headResponse.statusText}`);
        }

        // 获取文件大小
        const fileSize = Number(headResponse.headers.get('Content-Length'));
        if (fileSize > MAX_SIZE) {
          throw new Error(`文件过大（${(fileSize/1024/1024).toFixed(1)}MB），仅支持30MB以内的文件`);
        }

        // 下载文件（带取消信号）
        const response = await fetch(this.fileUrl, {
          method: 'GET',
          signal,
          headers: { 'Accept': '*/*' }
        });

        const arrayBuffer = await response.arrayBuffer();

        // 异步解析
        if (this.fileType === 'xlsx') {
          setTimeout(() => {
            this.parseExcel(arrayBuffer);
            this.loading = false;
          }, 0);
        } else if (this.fileType === 'docx') {
          await this.parseDocx(arrayBuffer);
          this.loading = false;
        }
      } catch (err) {
        if (err.name !== 'AbortError') { // 忽略取消请求的错误
          this.errorMsg = err.message;
          this.$message.error(`文件加载失败：${err.message}`);
          console.error('文件加载失败：', err);
        }
        this.loading = false;
      }
    },

    // 解析Excel（优化：分片解析大表格）
    parseExcel(arrayBuffer) {
      try {
        const workbook = XLSX.read(arrayBuffer, {
          type: 'array',
          cellText: false,
          cellDates: true,
          sheetRows: 1000 // 只解析前1000行
        });
        const excelData = {};

        // 异步遍历工作表
        const parseSheet = (sheetNames, index = 0) => {
          if (index >= sheetNames.length) {
            this.excelData = excelData;
            return;
          }

          const sheetName = sheetNames[index];
          const sheet = XLSX.utils.sheet_to_json(workbook.Sheets[sheetName], { header: 1 });
          excelData[sheetName] = sheet;

          setTimeout(() => parseSheet(sheetNames, index + 1), 0);
        };

        parseSheet(workbook.SheetNames);
      } catch (err) {
        this.loading = false;
        this.errorMsg = `Excel 解析失败：${err.message}`;
        this.$message.error(this.errorMsg);
      }
    },

    // 解析Word（适配 mammoth@1.12.0）
    async parseDocx(arrayBuffer) {
      try {
        const result = await mammoth.convertToHtml({ arrayBuffer }, {
          convertImage: mammoth.images.ignore, // 忽略图片（不加括号）
          styleMap: [
            "p[style-name='Normal'] => p",
            "h1 => h1",
            "h2 => h2",
            "list-item => li"
          ],
          includeDefaultStyleMap: false
        });
        
        this.docxHtml = result.value;

        // 统计图片数量
        const imageMessages = result.messages.filter(msg => msg.type === 'image');
        if (imageMessages.length > 0) {
          this.$message.info(`解析完成，包含 ${imageMessages.length} 张图片（已忽略图片渲染）`);
        }
      } catch (err) {
        const errorMsg = err.message.includes('Unsupported file format') 
          ? '不支持的Word格式（仅支持.docx，不支持.doc）' 
          : `Word 解析失败：${err.message}`;
        throw new Error(errorMsg);
      }
    },

    // 图片加载失败处理
    handleImageError() {
      this.errorMsg = '图片加载失败，请检查文件地址';
      this.imageUrl = '';
    }
  }
};
</script>

<style scoped>
.file-preview {
  padding: 20px;
  max-height: 80vh;
  overflow-y: auto;
  background: #fff;
  border-radius: 4px;
  text-align: center; /* 图片预览居中 */
}

/* 加载样式 */
.loading {
  text-align: center;
  padding: 50px 0;
  color: #666;
  font-size: 16px;
}
.loading i {
  font-size: 24px;
  margin-right: 8px;
  color: #409eff;
}

/* 空数据/错误提示 */
.empty-tip, .error-tip {
  text-align: center;
  padding: 50px 0;
  font-size: 14px;
}
.empty-tip {
  color: #999;
}
.error-tip {
  color: #f56c6c;
}
.error-tip i {
  margin-right: 8px;
}

/* 图片预览样式 */
.image-preview {
  padding: 20px 0;
}
.preview-img {
  max-width: 100%;
  max-height: 70vh;
  object-fit: contain;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

/* Excel 表格样式 */
.excel-preview {
  text-align: left; /* 表格左对齐 */
}
.excel-table {
  border-collapse: collapse;
  width: 100%;
  margin-bottom: 30px;
  border: 1px solid #e6e6e6;
  background: #fff;
}
.excel-table th, .excel-table td {
  border: 1px solid #e6e6e6;
  padding: 10px 12px;
  text-align: left;
  min-width: 80px;
  font-size: 14px;
}
.excel-table th {
  background-color: #f8f9fa;
  font-weight: 600;
  color: #333;
}
.excel-table td {
  color: #666;
}

/* Word 预览样式 */
.docx-preview {
  text-align: left; /* Word左对齐 */
  line-height: 1.8;
  color: #333;
  font-size: 14px;
}
.docx-preview p {
  margin: 10px 0;
}
.docx-preview ul, .docx-preview ol {
  margin: 10px 0 10px 20px;
}
.docx-preview img {
  max-width: 100%;
  margin: 10px 0;
  border-radius: 4px;
}
.docx-preview h1, .docx-preview h2, .docx-preview h3 {
  margin: 15px 0 10px;
  font-weight: 600;
}
</style>