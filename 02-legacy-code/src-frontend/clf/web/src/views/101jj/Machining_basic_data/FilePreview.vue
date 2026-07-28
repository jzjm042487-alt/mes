<template>
  <el-dialog
    title="文件预览"
    :visible.sync="previewVisible"
    :close-on-click-modal="false"
    width="60%"
    top="4vh"
    append-to-body
    @close="handleClose"
    @closed="handleClosed"
  >
    <div style="">
      <!-- 加载中 -->
      <div v-if="loading" class="loading">
        <i class="el-icon-loading"></i> 加载中...
      </div>
      <div>
        <!-- TXT 预览 -->
        <div v-show="fileType === 'txt'" class="preview-content txt-content">
          {{ txtContent }}
        </div>
        <!-- PDF 预览 -->
        <div v-if="fileType === 'pdf'" class="preview-content pdf-content">
          <iframe
            :src="pdfUrl"
            width="100%"
            height="700px"
            frameborder="0"
          ></iframe>
        </div>
        <!-- DOCX 预览 -->
        <div
          v-show="fileType === 'docx'"
          ref="docxContainer"
          class="preview-content docx-content"
        ></div>

        <!-- Excel 预览 -->
        <div v-show="fileType === 'xlsx'" class="preview-content excel-content">
          <el-table
            :data="excelData"
            border
            style="width: 100%"
            v-loading="excelLoading"
          >
            <el-table-column
              v-for="(key, index) in excelHeaders"
              :key="index"
              :prop="key"
              :label="key"
            />
          </el-table>
        </div>
 
      </div>
    </div>

    <!-- 不支持的格式 -->
    <div v-show="!['txt','pdf','docx'].includes(fileType)" class="preview-content">不支持该文件格式预览</div>
  </el-dialog>
</template>

<script>
import axios from "axios";
import { renderAsync } from "docx-preview";
// import XLSX from "xlsx";
import util from '@/utils/utils'
import * as XLSX from 'xlsx'
import { NetCDFReader } from 'netcdfjs' // 导入NC解析库

export default {
  name: "FilePreview",
  props: {
    // 父组件控制显示隐藏
    visible: {
      type: Boolean,
      default: false,
    },
    // 文件地址（接口地址或全路径）
    fileUrl: {
      type: String,
      required: true,
    },
    // 文件名（用于判断后缀）
    fileName: {
      type: String,
      required: true,
    },
  },
  data() {
    return {
      previewVisible: false,
      loading: false,
      fileType: "", // txt/pdf/docx/xlsx/doc
      txtContent: "",
      pdfUrl: "",
      excelData: [], // Excel 解析后的数据
      excelHeaders: [], // Excel 表头
      excelLoading: false,
       // NC 文件相关状态
      ncLoading: false,
      ncData: {
        dimensions: [], // 维度信息
        variables: [],  // 变量信息
        globalAttributes: [] // 全局属性
      }
    };
  },
  watch: {
    // 监听父组件的 visible 属性
    visible(val) {
      this.previewVisible = val;
      if (val) {
        this.getFileType(); // 解析文件格式
        this.previewFile(); // 执行预览逻辑
      }
    },
  },
  methods: {
     handleClosed() {
      // 1. 重置所有预览状态
      this.txtContent = ''
      this.pdfUrl = ''
      this.excelData = []
      this.excelHeaders = []
      this.fileType = ''
         // 重置NC状态
      this.ncData = { dimensions: [], variables: [], globalAttributes: [] }
      this.ncLoading = false
      // 2. 释放所有blob URL，避免内存泄漏
     if (Array.isArray(this.blobUrls)) { // 兜底判断
        this.blobUrls.forEach(url => {
        // 额外判断url是否为有效Blob URL，避免无效释放
        if (typeof url === 'string' && url.startsWith('blob:')) {
            window.URL.revokeObjectURL(url)
        }
        })
        this.blobUrls = [] // 清空数组
    }

      // 3. 清空docx容器
      if (this.$refs.docxContainer) {
        this.$refs.docxContainer.innerHTML = ''
      }
    },
    // 1. 从文件名获取文件类型
    getFileType() {
      const suffix = this.fileName?this.fileName.split(".").pop().toLowerCase():'';
      this.fileType = suffix||'';
    },

    // 2. 核心预览逻辑
    async previewFile() {
      this.loading = true;
      try {
        switch (this.fileType) {
          case "txt":
            await this.previewTxt();
            break;
          case "pdf":
            await this.previewPdf();
            break;
          case "docx":
            await this.previewDocx();
            break;
          case "xlsx":
            await this.previewExcel();
            break;
          case 'nc': // 新增NC预览分支
            // await this.previewNc()
            break
          case "doc":
            // doc 无需请求，直接提示
            break;
          default:
            this.$message.warning("不支持的文件格式");
        }
      } catch (error) {
        this.$message.error(`预览失败：${error.message}`);
        console.error(error);
      } finally {
        this.loading = false;
      }
    },

    // ========== 各格式预览实现 ==========
    // 预览 TXT
    async previewTxt() {
      const response = await axios.get(this.fileUrl, {
        responseType: "text", // 强制返回文本格式
      });
      this.txtContent = response.data;
    },

    // 预览 PDF（iframe 方案，简单高效）
    async previewPdf() {
      this.pdfUrl = this.fileUrl;
    },
    // 新增：NC 文件解析预览方法
    async previewNc() {
      this.ncLoading = true
      try {
        // 1. 请求NC文件二进制数据
        const response = await axios.get(this.fileUrl, { responseType: 'arraybuffer' })
        const data = new Uint8Array(response.data)
        
        // 2. 用netcdfjs解析文件
        const reader = new NetCDFReader(data)
        
        // 3. 提取维度信息
        this.ncData.dimensions = Object.keys(reader.dimensions).map(name => ({
          name,
          size: reader.dimensions[name].size
        }))
        
        // 4. 提取变量信息
        this.ncData.variables = reader.variables.map(v => ({
          name: v.name,
          type: v.type,
          dimensions: v.dimensions.join(', '),
          attributes: JSON.stringify(v.attributes)
        }))
        
        // 5. 提取全局属性
        this.ncData.globalAttributes = Object.keys(reader.globalAttributes).map(name => ({
          name,
          value: reader.globalAttributes[name]
        }))

      } catch (err) {
        this.$message.error(`NC 文件解析失败：${err.message}`)
        console.error(err)
      } finally {
        this.ncLoading = false
      }
    },
    // 预览 DOCX
    async previewDocx() {
      const response = await axios.get(this.fileUrl, {
        responseType: "arraybuffer",
      });
      // 等待 DOM 渲染完成
      await this.$nextTick();
      // 加一层判断，避免 refs 不存在
      if (!this.$refs.docxContainer) {
        this.$message.error("预览容器未加载");
        return;
      }
      // 清空容器 + 渲染
      this.$refs.docxContainer.innerHTML = "";
      await renderAsync(new Blob([response.data]), this.$refs.docxContainer);
    },

    // 预览 Excel
    async previewExcel() {
      this.excelLoading = true;
      const response = await axios.get(this.fileUrl, {
        responseType: "arraybuffer",
      });
      // 1. 转换为 Uint8Array
      const data = new Uint8Array(response.data);
      // 2. 解析 Excel 文件
      const workbook = XLSX.read(data, { type: "array" });
      // 3. 取第一个工作表
      const worksheet = workbook.Sheets[workbook.SheetNames[0]];
      // 4. 转换为 JSON 格式（header:1 表示第一行是表头）
      const jsonData = XLSX.utils.sheet_to_json(worksheet, { header: 1 });
      // 5. 提取表头和数据
      this.excelHeaders = jsonData.shift(); // 第一行作为表头
      this.excelData = jsonData.map((item) => {
        const obj = {};
        this.excelHeaders.forEach((key, index) => {
          obj[key] = item[index] || "";
        });
        return obj;
      });
      this.excelLoading = false;
    },

    // 关闭弹窗时清理资源
    handleClose() {
      this.txtContent = "";
      this.pdfUrl = "";
      this.excelData = [];
      this.excelHeaders = [];
      // 释放 PDF Blob URL 内存
      if (this.pdfUrl && this.pdfUrl.startsWith("blob:")) {
        window.URL.revokeObjectURL(this.pdfUrl);
      }

      // 通知父组件关闭
      this.$emit("update:visible", false);
    },
  },
};
</script>

<style scoped>
.loading {
  text-align: center;
  padding: 50px 0;
  font-size: 16px;
  color: #666;
}
.loading i {
  margin-right: 8px;
  font-size: 20px;
}

.preview-content {
  width: 100%;
  box-sizing: border-box;
}

.txt-content {
  white-space: pre-wrap;
  line-height: 1.6;
  max-height: 700px;
  overflow: auto;
  padding: 20px;
  border: 1px solid #ebeef5;
}

.pdf-content {
  border: none;
}

.docx-content {
  line-height: 1.6;
  max-height: 700px;
  overflow: auto;
  padding: 10px;
}

.excel-content {
  max-height: 700px;
  overflow: auto;
}

.doc-tip {
  color: #f56c6c;
  text-align: center;
  padding: 50px 0;
}
</style>
