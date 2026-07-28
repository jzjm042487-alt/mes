<template>
  <div>
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-select
                style="width: 150px"
                v-model="queryVo.jobNumber"
                clearable
                filterable
                size="mini"
                placeholder="工号"
                remote
                reserve-keyword
                @change="momjobnumberchange"
                :remote-method="momjobnumberremoteMethod"
              >
                <el-option
                  v-for="(item) in momjobnumberDataList"
                  :key="item.momjobnumber"
                  :label="item.momjobnumber"
                  :value="item.momjobnumber"
                ></el-option>
              </el-select>
            </div>

            <div>
              部件图号：
              <el-select
                style="width: 150px"
                v-model="queryVo.partDrawing"
                @change="loadData(1)"
                clearable
                 filterable
                size="mini"
                placeholder="部件图号"
              >
                <el-option
                  v-for="(item) in partsDrawingNumberList"
                  :key="item.mompartsdrawingnumber"
                  :label="item.mompartsdrawingnumber"
                  :value="item.mompartsdrawingnumber"
                ></el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="loadData(1)">筛选</el-button>
            <button
              class="btn btn-secondary btn-icon fx-c-c"
              title="重置"
              @click="resetForm"
            >
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>106质量资料汇总</h4>
        </div>
        <div class="fx fx-group"></div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          isType="checkbox"
          :Singlerow="true"
          :columns="columns1"
          ref="multipleTable1"
          height="32vh"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          @checkbox-change="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="action" slot-scope="{ row }">
            <el-button type="primary" size="mini" @click.stop="itemadd(row)"
              >新增</el-button
            >
          </template>
        </VTable>
        <div
          style="
            width: 100%;
            text-align: left;
            font-weight: 600;
            font-size: 16px;
            padding-bottom: 10px;
          "
        >
          明细
        </div>
        <!-- 
        :isPagination="isPagination2"
          @handlePageSize="sizePageSize"
          @handlePageNumber="currentnumber"
         -->
        <VTable
          :isBorder="true"
          :columns="columns2"
          ref="multipleTable2"
          :height="tableHeight"
          :table-data="material_detail"
        >
          <template slot="action" slot-scope="{ row }">
            <el-button type="primary" size="mini" @click="itemchange(row, 1)"
              >查看/编辑</el-button
            >
            <el-button type="primary" size="mini" @click="itemchange(row, 2)"
              >删除</el-button
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- 文件新增编辑弹窗 -->
    <modals
      ref="modal"
      modal_title="文件维护"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="75%"
      @save="saveclick"
    >
      <div class="fl" style="padding-bottom: 10px">
        <div>
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view">
              <div>
                <span style="color: red">*</span> 表单名称：
                <el-input
                  style="width: 180px"
                  v-model="formName"
                  clearable
                  placeholder="表单名称"
                  size="mini"
                ></el-input>
              </div>
            </div>
          </el-form>
        </div>
        <div>
          <el-button type="danger" size="mini" @click.stop="withdraw('', 1)"
            >新增</el-button
          >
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
          <el-button type="danger" size="mini" @click.stop="withdraw(scope, 2)">
            <el-upload
              style="width: 100%"
              action
              :limit="1"
              ref="rawmateriauploadref"
              :show-file-list="false"
              :http-request="Uploadpdf"
              :file-list="fileListpdf"
              >上传文件
            </el-upload>
          </el-button>
          <el-button
            type="danger"
            :disabled="!scope.row.fileInfo.fileName"
            size="mini"
            @click.stop="withdraw(scope, 3)"
            >{{
              scope.row.fileInfo.fileName.split(".")[1] == "zip"
                ? "下载"
                : "预览"
            }}</el-button
          >
          <el-button type="danger" size="mini" @click.stop="withdraw(scope, 4)"
            >删除</el-button
          >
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
import FilePreview from './FilePreview.vue';
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import axios from "axios";
import VTable from "@/components/Table_Component/Table_Component.vue";
import exportPDF from "@/components/exportPDF/index.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
    exportPDF,FilePreview
  },
  data() {
    return {
      previewFileType:'',
      detailrowitem: {}, //明细当前编辑的这条数据
      fileUrl: "", //文件预览路径
      imigindex: "", //上传文件索引
      formName: "", //维护输入表单名称
      queryDJInfoList: [], //文件维护列表数据
      fileListpdf: [], //上传文件列表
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
          width: "250px",
          align: "center",
        },
      ],
      momjobnumberDataList: [], //工号下拉数据
      partsDrawingNumberList: [], //部件图号下拉数据
      tableHeight3: "", //文件预览高度
      tableHeight2: "", //文件维护列表高度
      tableHeight: "", //列表高度
      handleRowClickdata: {}, //主列表行点击数据
      // 主列表筛选条件
      queryVo: {
        jobNumber: "", //工号
        partDrawing: "", //部件图号
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      material_detail: [],
      columns1: [
        {
          label: "工号",
          prop: "momJobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "momPartsDrawingNumber",
          align: "center",
        },
        {
          label: "项目名称",
          align: "center",
          prop: "momProjectName",
        },
        {
          label: "部件名称",
          align: "center",
          prop: "momPartsDrawingName",
        },
        {
          label: "表单数量",
          align: "center",
          prop: "formNumber",
        },
        {
          label: "操作",
          align: "center",
          width: "100px",
          slot: "action",
        },
      ],
      columns2: [
        {
          label: "工号",
          prop: "momJobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "momPartsDrawingNumber",
          align: "center",
        },
        {
          label: "表单名称",
          prop: "formName",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "190px",
          fixed: "right",
          align: "center",
        },
      ],
      withdrawdata: {},
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 50,
        pageSizeOptions: [50, 100, 150],
        total: 0,
      },
      dataWorker: "", //当前登录人
      // 检验标准明细分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    };
  },
  computed: {},
  watch: {},
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 400 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
        this.tableHeight3 = window.innerHeight - 170 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 400 + "px";
    this.tableHeight2 = window.innerHeight - 260 + "px";
    this.tableHeight3 = window.innerHeight - 170 + "px";
    this.getCurrentUser(); //获取当前登录人
    this.loadData(); //获取主页面数据
    this.getPartOrderDate();
  },

  methods: {
    // 获取当前登录人
    getCurrentUser() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam",
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                this.dataWorker = res.data.data[0].employeename;
              }
            } else {
              this.$message.error(res.data.info || "获取当前登录人失败");
            }
          }
        });
    },
    // 查询对应的文件信息
    getfileinfodata(row) {
      this.detailrowitem = row;
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getFileInfo/" +
            row.id,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result) {
                res.data.result.forEach((item) => {
                  item.ids = item.id || util.generateuuid();
                  item.fileInfo = item.fileInfo
                    ? JSON.parse(item.fileInfo)
                    : item.fileInfo;
                });
              }
              this.queryDJInfoList = res.data.result || [];
              this.$refs.modal.handchange(true);
            } else {
              this.$message.error(res.data.info || "附件信息查询失败");
            }
          }
        });
    },
    // 根据工号查询部件图号
    getqueryDrawingnumberByJobnumber(momjobnumber) {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/queryDrawingnumberByJobnumber",
          {
            momjobnumber: momjobnumber,
          },
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.partsDrawingNumberList = res.data.data || [];
            } else {
              this.$message.error(res.data.info || "根据工号查询部件图号失败");
            }
          }
        });
    },
    // 工号选择事件
    momjobnumberchange(val) {
      this.queryVo.partDrawing = "";
      this.partsDrawingNumberList = [];
      if (val) {
        this.getqueryDrawingnumberByJobnumber(val);
      }
    },
    // 工号下拉搜索
    momjobnumberremoteMethod(val) {
      this.queryVo.partDrawing = "";
      this.partsDrawingNumberList = [];
      if (val) {
        this.getPartOrderDate(val);
      }
    },
    // 查询工号数据
    getPartOrderDate(val) {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryJobnumberList", {
          momjobnumber: val || "",
          limitlength: 100,
          startpage: 1,
        })
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.momjobnumberDataList = res.data.data || [];
            } else {
              this.$message.error(res.data.info || "查询工号数据失败");
            }
          }
        });
    },
    // 上传图片 请求后台接口
    async upload_request(file) {
      let that = this;
      that.$Loading.service();
      const formData = new FormData();
      formData.append("files", file.file);
      axios
        .post(
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload",
          formData,
          {
            headers: {
              //头部参数
              "Content-Type": "multipart/form-data",
            },
          },
        )
        .then(function (res) {
          //请求成功
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileListpdf = []; //清空数据
          that.$refs.rawmateriauploadref.clearFiles();
          if (res.status == 200) {
            that.queryDJInfoList.forEach((item, index) => {
              if (index == that.imigindex) {
                item.fileInfo.dataWorker = that.dataWorker;
                item.fileInfo.fileType = that.previewFile({fileInfo:{fileName:file.file.name}});
                item.fileInfo.fileCreateTime = util.datachange();
                item.fileInfo.attachmentId = res.data;
                item.fileInfo.fileName = file.file.name;
                item.fileInfo.fileSize = file.file.size / 1024 / 1024;
                item.fileInfo.fileSize =
                  item.fileInfo.fileSize.toFixed(2) + "MB";
              }
            });
            that.$message({ message: "文件上传成功！", type: "success" });
          }
        })
        .catch(function (err) {
          that.fileListpdf = []; //清空数据
          that.$message({ message: "文件上传失败！", type: "error" });
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
        });
    },
    //上传图片按钮
    Uploadpdf(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["png", "jpg", "jpeg","webp", "pdf", "xlsx", "docx", "zip"].some(
        (item) => item === types,
      );
      const size = file.file.size / 1024 / 1024 < 50;
      if (!fileType) {
        this.$message.error(
          "格式错误！请重新选择png,jpg,jpeg,webp,pdf,docx,xlsx,zip格式的文件",
        );
        this.fileListpdf = []; //清空数据
        return;
      }
      if (!size) {
        this.$message.error(`文件过大！请重新选择小于50MB的文件`);
        this.fileListpdf = []; //清空数据
        return;
      }
      for (let index = 0; index < this.queryDJInfoList.length; index++) {
        const item = this.queryDJInfoList[index];
        if (item.fileInfo.fileName == file.file.name) {
          this.fileListpdf = []; //清空数据
          this.$message.error("文件名称不能重复！");
          return;
        }
      }
      this.upload_request(file);
    },
    cleanFileName(name) {
      return name.replace(/[\\/:*?"<>|]/g, "_");
    },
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
      const fileName = (row.fileInfo.fileName || '').toLowerCase();
      // 定义文件类型映射表，方便后续扩展
      const fileTypeMap = {
        xlsx: ['.xlsx', '.xls'],
        docx: ['.docx'],
        pdf: ['.pdf'],
        zip: ['.zip'],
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
        return fileType
        // this.previewVisible = true;
      } else {
        this.$message.warning('仅支持 XLSX/XLS/DOCX/图片文件预览（JPG/PNG/GIF/PDF等）');
      }
    },
    // 文件维护弹窗新增 上传 预览 删除
    withdraw(scope, type) {
      if (type == 1) {
        this.queryDJInfoList.push({
          ids: util.generateuuid(),
          fileInfo: {
            dataWorker: "",
            fileName: "",
            fileSize: "",
            attachmentId: "",
            fileCreateTime: "",
          },
        });
      } else if (type == 2) {
        this.imigindex = this.queryDJInfoList.findIndex(
          (item) => item.ids == scope.row.ids,
        );
      } else if (type == 3) {
        this.withdrawdata = scope.row;
        this.fileUrl ="http://" +location.host +"/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +scope.row.fileInfo.attachmentId;
        if (scope.row.fileInfo.fileName.indexOf(".zip") > -1) {
          this.downloadFile(scope.row);
        } else {
           this.previewFile(scope.row);
          this.$refs.modal2.handchange(true);
        }
      } else if (type == 4) {
        let index = this.queryDJInfoList.findIndex(
          (item) => item.ids == scope.row.ids,
        );
        this.queryDJInfoList.splice(index, 1);
      }
    },
    // 子表 编辑 删除
    itemchange(row, type) {
      if (type == 1) {
        this.formName = row.formName;
        this.getfileinfodata(row);
      } else if (type == 2) {
        this.$confirm("此操作将永久删除该数据, 是否继续?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            let datas = {
              id: row.id,
              momDataState: true,
              formName: row.formName,
              orderId: this.handleRowClickdata.id,
              // list:[{
              //   id:row.id,
              //   fileInfo:'',
              //   momDataState:true
              // }]
            };
            let loadingInstance = this.$Loading.service();
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/saveSummaryQualityData106",
                datas,
              )
              .then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status == 200) {
                  if (res.data.code == 200) {
                    let index = this.material_detail.findIndex(
                      (item) => item.id == row.id,
                    );
                    this.material_detail.splice(index, 1);
                    this.handleRowClickdata.formNumber--;
                    this.$message.success(res.data.message || "删除成功！");
                  } else {
                    this.$message.error(
                      res.data.message || "删除失败！" + res.data.code,
                    );
                  }
                }
              });
          })
          .catch(() => {});
      }
    },
    // 主表新增表单
    itemadd(row) {
      this.handleRowClickdata = row;
      this.$refs.modal.handchange(true);
    },
    // 文件维护保存
    saveclick() {
      if (this.formName == "") {
        this.$message.error("表单名称不能为空");
        return;
      }
      if (this.queryDJInfoList.length == 0) {
        this.$message.error("暂无可保存的文件信息");
        return;
      }
      for (let index = 0; index < this.queryDJInfoList.length; index++) {
        const item = this.queryDJInfoList[index];
        if (!item.fileInfo.fileName) {
          this.$message.error("请选择第" + (index + 1) + "行的文件");
          return;
        }
      }
      let list = this.queryDJInfoList.map((item) => {
        return {
          id: item.id || "",
          fileInfo: JSON.stringify(item.fileInfo),
          momDataState: false,
        };
      });
      let datas = {
        id: this.detailrowitem.id || "",
        formName: this.formName,
        orderId: this.handleRowClickdata.id,
        momDataState: false,
        list: list,
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/saveSummaryQualityData106",
          datas,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (!this.detailrowitem.id) {
                this.handleRowClickdata.formNumber++;
              }
              this.$message.success(res.data.message || "保存成功！");
              this.cancellation(1);
              setTimeout(() => {
                this.get_Inspection_standards();
              }, 500);
            } else {
              this.$message.error(res.data.message || "保存失败！");
            }
          }
        });
    },
    //弹窗取消
    cancellation(type) {
      if (type == 1) {
        this.queryDJInfoList = [];
        this.formName = "";
        this.detailrowitem = {};
        this.$refs.modal.handchange(false);
      } else if (type == 2) {
        this.$refs.modal2.handchange(false);
      }
    },
    // 获取通过主表ID查询明细列表
    get_Inspection_standards() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/summaryQualityDataDetail106/" +
            this.handleRowClickdata.id,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result.forEach((item) => {
                item.momPartsDrawingNumber =
                  this.handleRowClickdata.momPartsDrawingNumber;
                item.momJobNumber = this.handleRowClickdata.momJobNumber;
              });
              this.material_detail = res.data.result || [];
            } else {
              this.material_detail = [];
              this.$message.error(res.data.message || "数据查询失败！");
            }
          } else {
            this.material_detail = [];
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      let datas = {
        ...this.queryVo,
        pageNum: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/summaryQualityData106",
          datas,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.material_detail = [];
            if (res.data.code == 200) {
              this.tableData = res.data.result || [];
              this.isPagination.total = res.data.total;
            } else {
              this.isPagination.total = 0;
              this.tableData = [];
            }
          }
        });
    },

    // 主列表行点击事件
    handleRowClick(row) {
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.handleRowClickdata = row;
      this.isPagination2.pageNumber = 1;
      this.get_Inspection_standards();
    },

    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e;
      this.isPagination2.pageNumber = 1;
      this.get_Inspection_standards();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e;
      this.get_Inspection_standards();
    },

    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.loadData(1);
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageNumber = 1;
      this.isPagination.pageSize = e;
      this.loadData(1);
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial !important;
  padding: 15px 15px !important;
}
.header_view {
  flex-wrap: wrap;
  margin: auto;
}

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.bujian_header > div > span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header > div {
  padding-bottom: 15px;
  width: 20%;
}

.bujian_headers {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  justify-content: flex-start;
  margin-bottom: 15px;
}

.bujian_header {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  justify-content: flex-start;
  margin-bottom: 15px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}

.modal_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}

.modal_view > div {
  width: 33%;
  padding-bottom: 14px;
  display: flex;
}
</style>
