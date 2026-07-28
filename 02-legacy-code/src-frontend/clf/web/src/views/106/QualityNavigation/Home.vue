<template>
  <div style="">
    
    <!-- 筛选方案 -->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted" >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="formInline" ref="searchForm" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 150px"
                v-model="formInline.jobnumber"
                clearable
                @keyup.enter.native="searchdata2"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div>
              部件图号：
              <el-input
                style="width: 150px"
                v-model="formInline.partsDrawingNumber"
                clearable
                @keyup.enter.native="searchdata2"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="searchdata2">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetting" >
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <div class="main-table">
    <!-- 功能栏 -->
    <div class="table-header fx-b-c">
      <div class="fx" style="align-items: center">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        
        <h4>质量导航菜单106</h4>
      </div>
      <el-pagination
        background
        style="text-align: right; padding: 5px 0;right: 20px;"
        @size-change="(e) => handlePageSize(e)"
        @current-change="(e) => handlePageNumber(e)"
        :small="true"
        :current-page="isPagination.pageNumber"
        :page-sizes="isPagination.pageSizeOptions"
        :page-size="isPagination.pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="isPagination.total"
      />
    </div>
    <!-- 主表 -->
    <div style="padding: 0 16px 10px 16px; ">
      <el-table
        :data="tableData" border
        :height="tableHeight"
        @expand-change="expandchange"
        :header-cell-style="onetableHeaderColor"
      >
        <el-table-column type="expand">
          <template slot-scope="{ row }">
            <div class="tree-table" style="padding: 0 0% 0 1%">
              <el-table
                :data="childrenData[row.id]"
                size="small" border
                @expand-change="expandchange"
                :header-cell-style="twotableHeaderColor"
              >
                <el-table-column type="expand" align="center">
                  <template slot-scope="{ row }">
                    <div class="tree-table" style="padding: 0 0% 0 2%">
                      <el-table
                        :data="childrenData2[row.id]"
                        size="small" border
                        :header-cell-style="threetableHeaderColor"
                      >
                        <el-table-column label="工号" align="center" prop="jobnumber">
                        </el-table-column>
                        <el-table-column label="部件图号" align="center" prop="partdrawing">
                        </el-table-column>
                        <el-table-column label="零件图号" align="center" prop="drawing">
                        </el-table-column>
                        <el-table-column label="表单名称" align="center" prop="qcname">
                        </el-table-column>
                        <el-table-column label="流程号" align="center" prop="batchno">
                        </el-table-column>
                        <el-table-column
                          label="生产批次号" align="center"
                          prop="momfurnacebatch"
                        >
                        </el-table-column>
                        <el-table-column label="报工人" align="center" prop="reporter">
                        </el-table-column>
                        <el-table-column label="报工时间" align="center" prop="reporttime">
                        </el-table-column>

                        <el-table-column label="报工结果" align="center" prop="result">
                          <!-- 0合格，1不合格，2未检 -->
                          <template slot-scope="scope">
                            <span v-if="scope.row.result">{{
                              scope.row.result
                            }}</span>
                            <span v-else>未检</span>
                          </template>
                        </el-table-column>
                        <el-table-column label="操作" align="center" prop="" width="110px">
                          <template slot-scope="scope">
                            <el-button
                              type="primary"
                              @click="reportView(scope.row, 3)"
                              size="mini"
                              >报告查看</el-button
                            >
                          </template>
                        </el-table-column>
                      </el-table>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="工号" align="center" prop="jobnumber">
                </el-table-column>
                <el-table-column label="部件号" align="center" prop="partdrawing">
                </el-table-column>
                <el-table-column label="表单名称" align="center" prop="qcname">
                </el-table-column>
                <el-table-column label="表单数量" align="center" prop="totalqty">
                  <template slot-scope="scope">
                    <span>{{ scope.row.reported + scope.row.unreport }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="已完成量" align="center" prop="reported">
                </el-table-column>
                <el-table-column label="状态" align="center" prop="status">
                  <template slot-scope="scope">
                    <span v-if="scope.row.status == 0">已完成</span>
                    <span v-else>待完成</span>
                  </template>
                </el-table-column>
                <el-table-column label="操作" align="center" prop="" width="170px">
                  <template slot-scope="scope">
                    <el-button
                      type="primary"
                      @click="reportView(scope.row)"
                      size="mini"
                      >报告查看</el-button
                    >
                     <el-button
                      type="primary"
                      @click="ArchiveWithdrawal(scope.row, 1)"
                      size="mini"
                      :disabled="isguidangbtn(scope.row)"
                      >归档</el-button
                    >
                    <!--
                    <el-button
                      type="primary"
                      @click="ArchiveWithdrawal(scope.row, 0)"
                      size="mini"
                      >撤回</el-button
                    > -->
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="工号" align="center" prop="jobnumber"> </el-table-column>
        <el-table-column label="部件号" align="center" prop="partdrawing"> </el-table-column>
        <el-table-column label="是否完检" align="center" prop="status">
          <!-- //第一层（1为未完检，0为完检）   第二层（0-已完成，1待完成）  第三层-是否合格（0合格，1不合格，2未检） -->
          <template slot-scope="scope">
            <span v-if="scope.row.status == 0">已完检</span>
            <span v-else>未完检</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" align="center" prop="">
          <template slot-scope="scope">
            <div style="text-align: center">
              <!-- <el-button type="primary" @click="zlEdit(scope.row)" size="mini"
                >质量数据编辑</el-button
              > -->
               <el-button type="primary" @click="zlEdit(scope.row)" size="mini"
                >汇总资料查看</el-button
              >
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>
    </div>
    <!-- 模态框 -->
    <el-dialog
      width="95%"
      top="0vh"
      :fullscreen="false"
      :show-close="false"
      title="质量保证书"
      :visible.sync="dialogFormVisiblegpcheck"
    >
      <div>
        <!-- 筛选 -->
        <div>
          <!-- 筛选方案 -->
          <div
            class="fxspace-between"
            style="height: 8%; padding: 10px 0 0 16px"
          >
            <el-form
              label-position="left"
              :model="formInline2"
              label-width="100px"
              class="fx fx-warp"
              ref="searchForm"
            >
              <el-form-item class="mr30" label="工号:" prop="momJobNumber">
                <el-input
                  v-model="formInline2.momJobNumber"
                  placeholder=""
                  clearable
                  disabled
                ></el-input>
              </el-form-item>
              <el-form-item class="mr30" label="部件图号:" prop="momPartDrawNo">
                <el-input
                  v-model="formInline2.momPartDrawNo"
                  placeholder=""
                  clearable
                  disabled
                ></el-input>
              </el-form-item>
            </el-form>
          </div>
        </div>
        <!--  质量数据编辑-->
        <div>
          <!-- 功能栏 -->
          <div class="fx-b-c" style="padding: 12px 0px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>质量数据编辑</h4>
            </div>
            <div class="fx fx-group">
              <!-- <el-button type="primary" @click="addmotherrow" size="mini">添加行</el-button>
                            <el-button type="primary" @click="delmotherrow" size="mini">删除行</el-button> -->
            </div>
          </div>
          <div style="">
            <VTable
              :isBorder="true"
              isType=""
              :columns="gpjceditcolumns"
              :table-data="tableData2"
              :maxheight="maxheight"
              :height="height"
              :highlightselectionrow="highlightcurrentrow"
        
            >
              <template
                slot="momprocessnumber"
                slot-scope="scope"
              >
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momprocessnumber"
                  disabled
                  clearable
                >
                </el-input>
              </template>
              <template
                slot="momcompdrawno"
                slot-scope="scope"
              >
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momcompdrawno"
                  disabled
                  clearable
                >
                </el-input>
              </template>
              <template slot="momcompname" slot-scope="scope">
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momcompname"
                  disabled
                  clearable
                >
                </el-input>
              </template>
              <template slot="mommaterial" slot-scope="scope">
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.mommaterial"
                  clearable
                >
                </el-input>
              </template>
              <template slot="momspecification" slot-scope="scope" >
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momspecification"
                  clearable
                >
                </el-input>
              </template>
              <template slot="momnumber" slot-scope="scope">
                <div style="width: 100%">
                  <el-input-number
                    v-model="scope.row.momnumber"
                    :min="0"
                    label="数量"
                    style="width: 100%"
                  ></el-input-number>
                </div>
              </template>
            </VTable>
          </div>
        </div>
      </div>
      <div slot="footer" class="dialog-footer" style="text-align: center">
        <el-button @click="resettingmodel">取 消</el-button>
        <el-button type="primary" @click="savecardmodel">确 定</el-button>
      </div>
    </el-dialog>
    <!-- 返回顶部 -->
    <div class="toTop" @click="toTop" v-show="bool">
      <i
        class="el-icon-top"
        style="color: blue; font-size: larger; font-weight: bolder"
      ></i>
    </div>
     <!-- 文件列表弹窗 -->
    <modals
      ref="modal"
      modal_title="质料汇总"
      @cancellation="cancellation(1)"
      top="4vh"
      :button_show="false"
      modal_width="75%"
    >
      <div class="fl" style="padding-bottom: 10px">
        <div>
          <el-form label-width="100px" class="fx fx-warp">
            <div class="flex header_view">
              <div>
                <span style="color: red">*</span> 表单名称：{{ formName }}
              </div>
            </div>
          </el-form>
        </div>
        <div>
        </div>
      </div>
      <VTable
        :isBorder="true"
        :handleRow="true"
        :Singlerow="true"
        isType=""
        :columns="DJInfocolumns"
        :height="tableHeight2"
        :table-data="queryDJInfoList"
      >
        <template slot="fileName" slot-scope="{ row }">
          <span>{{ row.fileInfo.fileName }}</span>
        </template>
        <template slot="fileType" slot-scope="{ row }">
          <span>{{ row.fileInfo.fileType }}</span>
        </template>
        <template slot="fileSize" slot-scope="{ row }">
          <span>{{ row.fileInfo.fileSize }}</span>
        </template>
        <template slot="fileCreateTime" slot-scope="{ row }">
          <span>{{ row.fileInfo.fileCreateTime }}</span>
        </template>
        <template slot="dataWorker" slot-scope="{ row }">
          <span>{{ row.fileInfo.dataWorker }}</span>
        </template>
        <template slot="action" slot-scope="scope">
          <el-button
            type="danger"
            :disabled="!scope.row.fileInfo.fileName"
            size="mini"
            @click.stop="withdraw(scope, 3)">{{scope.row.fileInfo.fileName.split(".")[1] == "zip" ? "下载" : "预览"}}</el-button>
            <el-button type="danger" v-if="!scope.row.fileInfo.fileName.toLowerCase().endsWith('.zip')"  size="mini" @click.stop="withdraw(scope, 4)" >下载</el-button>
        </template>
      </VTable>
    </modals>
    <!-- 文件查看弹窗 -->
    <modals
      ref="modal2"
      modal_title="文件预览"
      :button_show="false"
      destroy-on-close
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="80%"
    >
    <div>
      <!-- pdf -->
      <div v-if="withdrawdata?.fileInfo?.fileType == 'application/pdf'">
        <iframe
          :src="fileUrl"
          id="iframeBox"
          ref="iframeRef"
          frameborder="0"
          :style="{ height: tableHeight3, width: '100%' }"
        ></iframe>
      </div>
       <div v-else :style="{height: tableHeight3,overflow:'auto'}">
          <FilePreview
          :file-url="fileUrl"
          :file-type="previewFileType"
        />
       </div>
    </div>
    </modals>
  </div>
</template>

<script>
import FilePreview from '@/views/106/Qualitydocumentation/FilePreview.vue';
import VTable from "@/components/Table_Component/Table_Component.vue"; //表格组件
import utils from "@/utils/utils";
import modals from "@/components/modal/modal.vue";
const columnsgpjc = [
  {
    label: "流程号",
    prop: "momprocessnumber",
    slot: "momprocessnumber",
    // width: "156px",
  },
  {
    label: "零件图号",
    prop: "momcompdrawno",
    slot: "momcompdrawno",
    // width: "156px",
  },
  {
    label: "零件名称",
    prop: "momcompname",
    slot: "momcompname",
    // width: "156px",
  },
  {
    label: "材质",
    prop: "mommaterial",
    slot: "mommaterial",
    // width: "156px",
  },
  {
    label: "规格",
    prop: "momspecification",
    slot: "momspecification",
    // width: "156px",
  },
  {
    label: "数量",
    prop: "momnumber",
    slot: "momnumber",
    // width: "156px",
  },
];
export default {
  components: {
    VTable,FilePreview,modals
  },
  data() {
    return {
      childrenData: {},
      childrenData2: {},
      highlightcurrentrow: true, //是否要高亮当前行
      maxheight: "100%", //表格最高宽度,超出出现竖向滚动条
      height: "100%", //固定高度
      tableHeight:'',
      // 主表筛选条件
      formInline: {
        jobnumber: "",
        partsDrawingNumber: "", //部件图号
      },
      tableData: [{
            "momfurnacebatch": null,
            "reporttime": null,
            "result": null,
            "id": "ad3730d8-eee4-40c6-9195-8976c33d0b4f",
            "status": 1,
            "batchno": null,
            "drawing": null,
            "jobnumber": "1525321G",
            "reported": 0,
            "qcname": null,
            "reporter": null,
            "hasarchive": null,
            "year": null,
            "unreport": 1,
            "partdrawing": "1525321G6131MX",
            "month": "2025-10-01",
            "xfqty": 1,
            "totalqty": null
        }], //主表
      // 分页
      isPagination: {
        pageNumber: 1, //页码
        pageSize: 20, //条数
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      mainTablelist: [], //主表选中数据
      bool: false,
      dialogFormVisiblegpcheck: false, //光谱检查编辑模态
      formInline2: {
        //光谱检查查询
        momJobNumber: "",
        momPartDrawNo: "",
      },
      tableData2: [],
      gpjceditcolumns: columnsgpjc, //表头
      handleScrollWrapper: (event) => this.handleScroll(event),
      tableHeight3: "", //文件预览高度
      tableHeight2: "", //文件汇总列表高度
      queryDJInfoList:[], //质检文件汇总列表
      fileUrl: "", //文件预览路径
      previewFileType:'',
      formName: "", //维护输入表单名称
      withdrawdata: {},
       DJInfocolumns: [
        {
          label: "文件名称",
          slot: "fileName",
          align: "center",
        },
        {
          label: "文件类型",
          slot: "fileType",
          align: "center",
        },
        {
          label: "文件大小",
          slot: "fileSize",
          align: "center",
        },
        {
          label: "上传时间",
          slot: "fileCreateTime",
          align: "center",
        },
        {
          label: "上传人",
          slot: "dataWorker",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "200px",
          align: "center",
        },
      ],
    };
  },

  created() {
    this.tableHeight = window.innerHeight - 150+'px'
     this.tableHeight2 = window.innerHeight - 240 + "px";
        this.tableHeight3 = window.innerHeight - 170 + "px";
    this.searchdata(); //筛选
  },
  mounted() {
    window.addEventListener("scroll", this.handleScrollWrapper); //返回顶部
    window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 150+'px'
       this.tableHeight2 = window.innerHeight - 240 + "px";
        this.tableHeight3 = window.innerHeight - 170 + "px";
		})()
	}
    // window.addEventListener('scroll', this.checkBottom);
  },

  methods: {
    // 下载文件方法
    downloadFile(row) {
      // 1. 前置校验
      if (!row?.fileInfo?.attachmentId) {
        this.$message.warning('文件信息不完整，无法下载');
        return;
      }

      // 2. 拼接正确的下载地址（和你接口一致）
      const downloadUrl = this.fileUrl

      // 3. 开启 Loading
      const loadingInstance = this.$Loading.service({
        lock: true,
        text: "正在下载文件...",
        spinner: "el-icon-loading",
        background: "rgba(0, 0, 0, 0.7)",
      });

      // 4. 发起下载请求（核心：携带 Cookie）
      fetch(downloadUrl, {
        method: "GET",
        credentials: "include", // ✅ 关键：自动携带 Cookie（包含 Admin-Token）
        mode: "cors", // ✅ 解决本地跨域问题
      })
        .then((res) => {
          // 5. 校验请求状态
          if (!res.ok) {
            throw new Error(`下载失败：${res.status} ${res.statusText}`);
          }

          // 6. 校验是否返回了 HTML 错误页（你之前的问题根源）
          const contentType = res.headers.get("Content-Type");
          if (contentType?.includes("text/html")) {
            throw new Error("登录已过期或权限不足，请重新登录");
          }

          // 7. 从响应头提取真实文件名（后端返回的更准确）
          let fileName = `${row.fileInfo.fileName}`;
          const disposition = res.headers.get("Content-Disposition");
          if (disposition) {
            const match = disposition.match(/filename="?([^"]+)"?/);
            if (match?.[1]) {
              fileName = decodeURIComponent(match[1]); // 解码中文文件名
            }
          }

          // 8. 转为 Blob 并返回
          return res.blob().then(blob => ({ blob, fileName }));
        })
        .then(({ blob, fileName }) => {
          // 9. 过滤文件名中的非法字符
          const safeFileName = fileName.replace(/[\\/:*?"<>|]/g, "_");

          // 10. 创建下载链接
          const link = document.createElement("a");
          const url = window.URL.createObjectURL(blob);
          link.href = url;
          link.download = safeFileName;

          // 11. 触发下载
          document.body.appendChild(link);
          link.click();

          // 12. 清理资源
          document.body.removeChild(link);
          window.URL.revokeObjectURL(url);

          // 13. 成功提示
          this.$message.success(`「${safeFileName}」下载成功！`);
        })
        .catch((err) => {
          // 14. 友好错误提示
          const errMsg = err.message.includes("401") ? "登录已过期，请重新登录" :
                        err.message.includes("404") ? "文件不存在" :
                        err.message || "文件下载失败，请稍后重试";
          this.$message.error(errMsg);
          console.error("下载错误：", err);
        })
        .finally(() => {
          // 15. 关闭 Loading
          loadingInstance.close();
        });
    },
    previewFile(row) {
      // this.previewFileUrl = row.fileUrl;
      // 统一转小写，避免大小写问题（如 .PNG/.XLSX）
      const fileName = (row.fileInfo.fileName || '').toLowerCase();
      
      // 定义文件类型映射表，方便后续扩展
      const fileTypeMap = {
        xlsx: ['.xlsx', '.xls'],
        docx: ['.docx'],
        pdf: ['.pdf'],
        image: ['.jpg', '.jpeg', '.png', '.gif', '.bmp', '.webp', '.tiff', '.svg']
      };

      // 匹配文件类型
      let fileType = '';
      for (const [type, extensions] of Object.entries(fileTypeMap)) {
        if (extensions.some(ext => fileName.endsWith(ext))) {
          fileType = type;
          break;
        }
      }

      // 判断结果
      if (fileType) {
        this.previewFileType = fileType;
        // this.previewVisible = true;
      } else {
        this.$message.warning('仅支持 XLSX/XLS/DOCX/图片文件预览（JPG/PNG/GIF/PDF等）');
      }
    },
    //  预览 下载
    withdraw(scope, type) {
      this.withdrawdata = scope.row;
        this.fileUrl ="http://" +location.host +"/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +scope.row.fileInfo.attachmentId;
      if (type == 3) {
        if (scope.row.fileInfo.fileName.indexOf(".zip") > -1) {
          this.downloadFile(scope.row);
        } else {
           this.previewFile(scope.row);
          this.$refs.modal2.handchange(true);
        }
      }else{
        this.downloadFile(scope.row);
      }
    },
     //弹窗取消
    cancellation(type) {
      if (type == 1) {
        this.queryDJInfoList = [];
        this.$refs.modal.handchange(false);
      } else if (type == 2) {
        this.$refs.modal2.handchange(false);
      }
    },
    onetableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "background-color: red;color:#fff;font-size:14px;height:30px;";
      }
    },
    twotableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "background-color: orange;color:#fff;font-size:14px;height:30px;";
      }
    },
    threetableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "background-color: green;color:#fff;font-size:14px;height:30px;";
      }
    },
    // 查询附件数据
    async getFileInfo(id) { 
       let loadingInstance = this.$Loading.service();
      let res = await this.$http.get(`/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getFileInfo/`+id);
      this.$nextTick(() => {loadingInstance.close();});
      if (res.status == 200) { 
        if(res.data.code == 200){ 
          if(res.data.result&&res.data.result.length>0){ 
            res.data.result.forEach((item) => {
                  item.fileInfo = item.fileInfo
                    ? JSON.parse(item.fileInfo)
                    : item.fileInfo;
                });
            this.queryDJInfoList=res.data.result
            this.$refs.modal.handchange(true)
          }else{
            this.$message({
              type: "error",
              message: res.data.msg || "附件信息查询数据为空！" + res.data.code,
            })
          }
        }else{
          this.$message.error(res.data.message||"附件信息查询失败！");
        }
      }
    },
    // 查询质料明细
    async ummaryQualityDataDetail106(id) { 
      let loadingInstance = this.$Loading.service();
      let res = await this.$http.get(`/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/summaryQualityDataDetail106/`+id);
      this.$nextTick(() => {loadingInstance.close();});
      if (res.status == 200) { 
        if(res.data.code == 200){ 
          if(res.data.result&&res.data.result.length>0){ 
            setTimeout(() => {
              this.formName=res.data.result[0].formName
              this.getFileInfo(res.data.result[0].id)
            }, 100);
          }else{
            this.$message({
              type: "error",
              message: res.data.msg || "暂无数据可查看！",
            });
          }
        }else{
          this.$message.error(res.data.message||"质料明细查询失败！");
        }
      }
    },
    //获取质料主表 质料明细 附件列表
    async zlEdit(row) {
      let loadingInstance = this.$Loading.service();
      let res = await this.$http.post(`/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/summaryQualityData106`,{
        jobNumber:row.jobnumber,
        partDrawing:row.partdrawing,
        pageNum:1,
        pageSize:50
      });
       this.$nextTick(() => {loadingInstance.close();});
       if(res.status == 200){
        if(res.data.code==200){
          if(res.data.result&&res.data.result.length>0){
            setTimeout(() => {
              this.ummaryQualityDataDetail106(res.data.result[0].id)
            }, 100);
          }else{
            this.$message({
              type: "error",
              message: res.data.msg || "根据工号部件号查询数据为空！" + res.data.code,
            });
          }
        }else{
          this.$message({
            type: "error",
            message: res.data.msg || "根据工号部件号查询失败！" + res.data.code,
          });
        }
       }
      // this.dialogFormVisiblegpcheck = true;
      // this.formInline2 = {
      //   momJobNumber: row.jobnumber,
      //   momPartDrawNo: row.partdrawing,
      // };
      // if (res.status == 200 && res.data) {
      //   this.tableData2 = res.data;
      // }
    },
    //取消
    resettingmodel() {
      this.tableData2 = [];
      this.formInline2 = {};
      this.dialogFormVisiblegpcheck = false;
    },
    //确定
    async savecardmodel() {
      let res = await this.$http.post(
        `/api/dgmompt/dgmomgl/v1.0/spectrumInspect/saveData`,
        {
          inspects: this.tableData2,
        }
      );
      if (res.status == 200) {
        return this.$message.success(res.info);
      } else {
        return this.$message.error(res.info);
      }
    },
    //是否归档
    isguidangbtn(row) {
      const regex = /热处理|涂装|水压/i;
      const regex2 = /光谱/i;

      //  :disabled="(scope.row.reported + scope.row.unreport) != scope.row.reported"
      if (regex.test(row.qcname)) {
        return false;
      } else if (regex2.test(row.qcname) && row.status == 0) {
        return false;
      } else if (row.reported + row.unreport == row.xfqty) {
        return false;
      } else {
        return true;
      }
    },
    //归档撤回
    async ArchiveWithdrawal(row, flag) {
      //1 归档 0撤回

      if (flag == 0) {
        //撤回
        this.$confirm("请确认是否撤回, 是否继续?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(async () => {
            let res = await this.$http.post(
              `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/placeOnFile`,
              {
                jobNumber: row.jobnumber,
                qcName: row.qcname,
                partDrawing: row.partdrawing,
                flag: flag,
              }
            );

            if (res.code == 200 && res.success) {
              return this.$message.success("更新成功！");
            } else {
              this.$message.error("更新失败！");
            }
          })
          .catch(() => {
            this.$message({
              type: "info",
              message: "已取消",
            });
          });
        //placeOnFile

        ///工号
        // private String jobNumber;
        // //部件号
        // private String partDrawing;//.PARTDRAWINGNUMBER
        // //质检点名称
        // private String qcName;
        // //0：撤回:1：归档
        // private String flag;
      } else {
        this.$confirm("请确认是否归档, 是否继续?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(async () => {
          this.$Loading.service();
            let res = await this.$http.post(
              `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/placeOnFile106   `,
              {
                jobNumber: row.jobnumber,
                partDrawing: row.partdrawing,
                qcName: row.qcname,
                flag: flag,
              }
            );
            this.$nextTick(() => {this.$Loading.service().close();});
              if(res.status == 200){
                 if (res.data.code == 200) {
                  return this.$message.success("归档成功！");
                } else {
                  this.$message.error(res.data.message||"归档失败！");
                }
              }
           
          }).catch(() => {
           
          });
      }
    },
    //报表查看
    async reportView(row, num) {
      //第2层
      if (row.qcname && row.id && !num) {
         let loadingInstance = this.$Loading.service();
         let res = await  this.$http.get(
          `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getQcFormUrl/${row.qcname}/3192aa47-9441-44ad-b494-87a3d17d3c9a` //101
        );
        this.$nextTick(() => {loadingInstance.close();});
        if (res.status == 200) {
          if (res.data.code == 200) {
            if (res.data.result.url) {
              window.open(
                `${res.data.result.url}&GZH=${row.jobnumber}&BJTH=${row.partdrawing}`,
                "_blank"
              );
            } else {
              return this.$message.error("请先配置表单地址！");
            }
          } else {
            this.$message.error(
              res.data.message || "查询报表地址失败" + res.data.code
            );
          }
        }
       
      } //第3层
      else if (row.qcname && num) {
        let loadingInstance = this.$Loading.service();
         let res = await  this.$http.get(
          `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getQcFormUrl/${row.qcname}/3192aa47-9441-44ad-b494-87a3d17d3c9a` //101
        );
        this.$nextTick(() => {loadingInstance.close();});
        if (res.status == 200) {
          if (res.data.code == 200) {
            if (res.data.result.url) {
                 window.open(
                    `${res.data.result.url}&GZH=${row.jobnumber}&BJTH=${row.partdrawing}&SCPCH=${row.momfurnacebatch}&LCH=${row.batchno}`,
                    "_blank"
                  );
            } else {
              return this.$message.error("请先配置表单地址！");
            }
          } else {
            this.$message.error(
              res.data.message || "查询报表地址失败" + res.data.code
            );
          }
        }
      } else if (!row.qcname) {
        return this.$message.error("无表单名称！");
      }
    },
    async expandchange(row, expandedRows) {
      this.childrenData[row.id] = [];
      this.childrenData2[row.id] = [];
      const flag = expandedRows.findIndex((item, index) => { return row.id == item.id })
      if (row.firstindex) {
        if (flag != -1) {
          //-1就是没找到，否者返回第一次出现得下标
          // 当前是点击展开而不是折叠
          //调用第二层
          let searchbody = {
            jobNumber: row.jobnumber, //工号
            partNumber: row.partdrawing, //部件号
            qcName: row.qcname, //表单名称
          };
          let loadingInstance = this.$Loading.service();
          let res = await this.$http.post(
            `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getListByGHAndPartNumberTwo106`,
            searchbody
          );
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result.forEach((item) => {
                item.seconedIndex = true;
              });
              this.childrenData[row.id].push(...res.data.result);
              this.tableData.forEach((val, index) => {
                this.childrenData2[val["id"]] = [];
              });
            } else {
              this.$message.error(
                res.data.message || "查询第二层数据失败！" + res.data.code
              );
            }
          }
        }
      } else if (row.seconedIndex) {
        if (flag != -1) {
          //-1就是没找到，否者返回第一次出现得下标
          // 当前是点击展开而不是折叠
          //调用第二层
          let searchbody = {
            jobNumber: row.jobnumber, //工号
            partNumber: row.partdrawing, //部件号
            qcName: row.qcname, //表单名称
          };
         let loadingInstance = this.$Loading.service();
          let res = await this.$http.post(`/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getListByGHAndPartNumberThree106`,searchbody);
          
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.childrenData2[row.id].push(...res.data.result)
            } else {
              this.$message.error(
                res.data.message || "查询第三层数据失败！" + res.data.code
              );
            }
          }
        }
      }
    },

    async searchdata2() {
      this.isPagination.pageNumber = 1;
      this.searchdata();
    },

    //查询带条件初始化加载数据
    async searchdata() {
      let loadingInstance = this.$Loading.service();
      this.formInline=utils.funtrim(this.formInline)
      this.tableData = [];
      let searchbody = {
        jobNumber: this.formInline.jobnumber,
        partNumber: this.formInline.partsDrawingNumber,
        qcName: "",
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let res = await this.$http.post(
        `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getListByGHAndPartNumberOne106`,
        searchbody
      );
       this.$nextTick(() => {loadingInstance.close();});
      if (res.status == 200) {
        if (res.data.code == 200) {
          res.data.result.forEach((item, index) => {
            (item.firstindex = true), (this.childrenData[item["id"]] = []);
          });
          this.tableData = res.data.result;
          this.isPagination.total = res.data.total;
        } else {
          this.$message.error(
            res.data.message || "查询数据失败" + res.data.code
          );
        }
      }
    },

    // 返回顶部
    returnTop() {
      var ksHeight = document.documentElement.offsetHeight;
      var scrollT =
        document.documentElement.scrollTop || document.body.scrollTop;
      var scrollH = document.body.scrollHeight;
      if (ksHeight + scrollT >= scrollH || scrollT > ksHeight) {
        window.scrollBy(0, -ksHeight);
      }
    },
    handleScroll() {
      var scrollT =
        document.documentElement.scrollTop || document.body.scrollTop;
      if (scrollT > 10) {
        this.bool = true;
      } else {
        this.bool = false;
      }
      return this.bool;
    },
    // 返回顶部
    toTop() {
      document.documentElement.scrollTop = 0;
    },

    // 修改显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.searchdata();
    },
    // 页码
    handlePageNumber(val) {
      this.isPagination.pageNumber = val;
      this.searchdata();
    },
    // 主表获取选中的数据
    handleSelectionChange(e) {
      this.mainTablelist = e;
      // console.log(e)
    },

    //主表点击事件
    async rowclick(row) {
      // console.log(row)
    },
    // 重置
    resetting() {
      this.isPagination.pageSize = 10;
      this.isPagination.pageNumber = 1;
      this.formInline =utils.resetForm(this.formInline)
      this.searchdata();
    },
  },
};
</script>

<style scoped>
  .el-table{
    overflow: auto!important;
  }
    .header_view > div {
     margin-right: 15px;
    }
.toTop {
  position: fixed;
  display: inline-block;
  width: 5%;
  bottom: 5rem;
  right: 1rem;
  border-radius: 50%;
  border: 1px solid #ccc;
  height: 2.6rem;
  line-height: 2.6rem;
  text-align: center;
  box-shadow: 2px 2px 6px 4px rgba(57, 66, 100, 0.08);
}

.el-input-number--small {
  width: 100%;
}
</style>
