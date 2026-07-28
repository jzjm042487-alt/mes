<template>
  <div>
    <modals
      ref="modal"
      :modal_title="modal_title"
      :disabled="disabled"
      :button_show="true"
      save_title="保 存"
      @cancellation="cancellation"
      top="4vh"
      modal_width="55%"
      @save="saveclick"
    >
      <div :style="{ height: tableHeight2 }">
        <el-form label-width="100px" class="fx fx-warp">
          <div
            style="
              width: 100%;
              justify-content: space-between;
              padding-bottom: 10px;
            "
            class="fx"
          >
            <div class="header_view" style="padding-top: 0; width: 100%">
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles">
                    <span style="color: red">*</span><span>程序号：</span>
                  </div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.momProgramNumber"
                    clearable
                    placeholder="程序号"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>加工车间：</span></div>
                  <el-select size="small"
                    style="width: 70%"
                    filterable
                    placeholder="加工车间"
                    v-model="submitdata.workshopId"
                  >
                    <el-option
                      v-for="(item, index) in workshopList"
                      :key="index"
                      :label="item.momFactoryName"
                      :value="item.momFactoryName"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>设备类型：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.momDeviceType"
                    clearable
                    placeholder="设备类型"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>加工设备：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.processingEquipment"
                    clearable
                    placeholder="加工设备"
                    size="small"
                  ></el-input>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>材料牌号：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.materialGrade"
                    clearable
                    placeholder="材料牌号"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>毛坯种类：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.roughMaterialTypes"
                    clearable
                    placeholder="毛坯种类"
                    size="small"
                  ></el-input>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>毛坯尺寸：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.roughMaterialSize"
                    clearable
                    placeholder="毛坯尺寸"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>刀具：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.knife"
                    clearable
                    placeholder="刀具"
                    size="small"
                  ></el-input>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>工装：</span></div>
                  <el-input
                    style="width: 70%"
                    v-model="submitdata.workwear"
                    clearable
                    placeholder="工装"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles">
                    <span style="color: red">*</span><span>零件图号：</span>
                  </div>
                  <el-select size="small"
                    @change="compDrawing_change"
                    style="width: 70%"
                    filterable
                    placeholder="请选择零件图号"
                    v-model="submitdata.compDrawing"
                    remote
                    reserve-keyword
                    :remote-method="get_queryCompDrawing"
                    :loading="compDrawingloading"
                  >
                    <el-option
                      v-for="(item, index) in queryCompDrawingList"
                      :key="index"
                      :label="item.compDrawing"
                      :value="item.compDrawing"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>零件名称：</span></div>
                  <el-input
                    style="width: 70%"
                    disabled
                    v-model="submitdata.compName"
                    clearable
                    placeholder="零件名称"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles">
                    <span>工序编码：</span>
                  </div>
                  <el-select size="small"
                    @change="StandardProcessld_change"
                    style="width: 70%"
                    filterable
                    placeholder="请选择工序编码"
                    v-model="submitdata.standardProcessId"
                    remote
                    reserve-keyword
                    :remote-method="get_ProcessList"
                  >
                    <el-option
                      v-for="(item, index) in ProcessList"
                      :key="index"
                      :label="item.momProcessCode"
                      :value="item.id"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>工序名称：</span></div>
                  <el-input
                    style="width: 70%"
                    disabled
                    v-model="submitdata.processName"
                    clearable
                    placeholder="工序名称"
                    size="small"
                  ></el-input>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles">
                    <span>工序内容：</span>
                  </div>
                  <el-input
                    style="width: 70%"
                    type="textarea"
                    :rows="3"
                    disabled
                    v-model="submitdata.processContent"
                    clearable
                    placeholder="工序内容"
                    size="small"
                  ></el-input>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles"><span>上传附件：</span></div>
                  <div class="fx">
                    <el-upload
                      action
                      :limit="1"
                      ref="rawmateriauploadref1"
                      :show-file-list="false"
                      :http-request="Uploadtxt"
                      :file-list="fileListtxt"
                    >
                      <el-button size="small">上传</el-button>
                    </el-upload>
                    <el-button
                      style="margin: 0 10px"
                      v-if="submitdata.attachmentID"
                      type="primary" size="small"
                      @click="previewAttachment"
                      >预览</el-button
                    >
                  </div>
                  <div style="width: 40%">{{ submitdata.attachmentName }}</div>
                </div>
                <div class="fx" style="width: 50%; align-items: center">
                  <div class="fx titles">
                    <span>上传简图：</span>
                  </div>
                  <div class="fx">
                    <el-upload
                      action
                      :limit="1"
                      ref="rawmateriauploadref2"
                      :show-file-list="false"
                      :http-request="Uploadimg"
                      :file-list="fileListimg"
                    >
                      <el-button size="mini">上传</el-button>
                    </el-upload>
                    <el-button
                      v-if="submitdata.simplifiedDiagramURLId"
                      style="margin-left: 10px"
                      size="mini"
                      @click="previewImage"
                      >预览</el-button
                    >
                  </div>
                </div>
              </div>
              <div style="width: 100%" class="fx">
                <div class="fx" style="width: 100%; align-items: center">
                  <div class="fx titles"><span>备注：</span></div>
                  <el-input
                    style="width: 85%"
                    type="textarea"
                    :rows="3"
                    v-model="submitdata.momNotes"
                    clearable
                    placeholder="备注"
                    size="mini"
                  ></el-input>
                </div>
              </div>
            </div>
          </div>
        </el-form>
      </div>
    </modals>

    <el-dialog
      title="预览"
      top="4vh"
      center
      :visible.sync="image_Preview"
      width="40%"
      :close-on-click-modal="true"
      :show-close="false"
    >
      <img style="max-width: 100%; max-height: 70vh;display: flex;margin: auto;" :src="imgUrl" alt="" />
    </el-dialog>
    <FilePreview
      :visible.sync="previewVisible"
      :file-url="imgUrl"
      :file-name="currentFileName"
    />
  </div>
</template>

<script>
import axios from "axios";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import FilePreview from "./FilePreview.vue";
export default {
  name: "MachiningBasicDataDialog",
  components: {
    modals,
    FilePreview,
  },
  props: {
    workshopList: {
      type: Array,
      default: () => [],
    },
  },
  data() {
    return {
      currentFileName: "",
      previewVisible: false,
      image_Preview: false,
      imgUrl: "",
      compDrawingloading: false,
      modal_title: "",
      disabled: false,
      tableHeight2: "",
      submitdata: {
        AttachmentSuffixType: "",
        momProgramNumber: "",
        workshopId: "",
        momDeviceType: "",
        processingEquipment: "",
        materialGrade: "",
        roughMaterialTypes: "",
        roughMaterialSize: "",
        knife: "",
        workwear: "",
        compDrawing: "",
        compName: "",
        standardProcessId: "",
        processCode: "",
        processName: "",
        processContent: "",
        attachmentID: "",
        attachmentName: "",
        simplifiedDiagramURLId: "",
        momNotes: "",
      },
      ProcessList: [],
      queryCompDrawingList: [],
      fileListtxt: [],
      fileListimg: [],
    };
  },
  mounted() {
    this.tableHeight2 = window.innerHeight - 210 + "px";
    window.onresize = () => {
      this.tableHeight2 = window.innerHeight - 210 + "px";
    };
  },
  methods: {
    init(type, row = null) {
      this.submitdata = {
        AttachmentSuffixType: "",
        momProgramNumber: "",
        workshopId: "",
        momDeviceType: "",
        processingEquipment: "",
        materialGrade: "",
        roughMaterialTypes: "",
        roughMaterialSize: "",
        knife: "",
        workwear: "",
        compDrawing: "",
        compName: "",
        standardProcessId: "",
        processCode: "",
        processName: "",
        processContent: "",
        attachmentID: "",
        attachmentName: "",
        simplifiedDiagramURLId: "",
        momNotes: "",
      };
      this.ProcessList = [];
      this.queryCompDrawingList = [];

      if (type == "add") {
        this.modal_title = "新增";
        this.get_queryCompDrawing("");
      } else if (type == "edit") {
        this.modal_title = "编辑";
        Object.assign(this.submitdata, row);
        if (row.standardProcessId && typeof row.standardProcessId === 'object') {
          this.submitdata.standardProcessId = row.standardProcessId.standardProcessId;
        }
        if (this.submitdata.compDrawing) {
          this.get_queryCompDrawing(this.submitdata.compDrawing);
        }
        this.submitdata.compDrawing = row.compDrawing + "/" + row.compName;
        if (this.submitdata.processCode) {
          this.get_ProcessList(this.submitdata.processCode);
        }
      }
      this.$refs.modal.handchange(true);
    },
    StandardProcessld_change(e) {
      this.ProcessList.forEach((item) => {
        if (e == item.id) {
          this.submitdata.processCode = item.momProcessCode;
          this.submitdata.processName = item.momProcessName;
          this.submitdata.processContent = item.momProcessContent;
        }
      });
    },
    compDrawing_change(e) {
      this.queryCompDrawingList.forEach((item) => {
        if (e == item.compDrawing) {
          this.submitdata.compName = item.compName;
        }
      });
    },
    previewImage() {
      this.imgUrl = util.imageUrl(this.submitdata.simplifiedDiagramURLId);
      this.image_Preview = true;
    },
    previewAttachment(row = null) {
      this.previewVisible = false;
      
      // 优先使用传入的 row，如果 row 中没有必要字段，则回退使用 submitdata
      let attachmentName = (row && row.attachmentName) || this.submitdata.attachmentName;
      let attachmentID = (row && row.attachmentID) || this.submitdata.attachmentID;
      
      // 检查必要参数
      if (!attachmentName || !attachmentID) {
        this.$message.warning("没有可预览的附件");
        return;
      }
      
      this.currentFileName = attachmentName;
      this.imgUrl = util.imageUrl(attachmentID);
      
      this.$nextTick(() => {
        this.previewVisible = true;
      });
    },
    get_ProcessList(e) {
      let datas = {
        datalist: [{ name: "momProcessCode", value: e, Compare: 6 }],
        IsUsePagination: true,
        pageNumber: 1,
        pageSize: 50,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter",
          this.$axiosdata(datas),
        )
        .then((res) => {
          if (res.status == 200) {
            this.ProcessList = res.data.returnValue.result;
          }
        });
    },
    get_queryCompDrawing(compDrawing) {
      this.compDrawingloading = true;
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/queryCompDrawing",
          {
            pageNum: 1,
            pageSize: 20,
            compDrawing: compDrawing || "",
          },
        )
        .then((res) => {
          this.compDrawingloading = false;
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result) {
                res.data.result.forEach((item) => {
                  item.compDrawing2 = item.compDrawing;
                  item.compDrawing = item.compDrawing + "/" + item.compName;
                });
              }
              this.queryCompDrawingList = res.data.result || [];
            } else {
              this.$message({
                message: res.data.message || "查询零件图号失败" + res.data.code,
                type: "error",
              });
              this.queryCompDrawingList = [];
            }
          }
        });
    },
    async upload_request1(file, type) {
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
              "Content-Type": "multipart/form-data",
            },
          },
        )
        .then(function (res) {
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileListtxt = [];
          that.fileListimg = [];
          that.$refs.rawmateriauploadref1.clearFiles();
          that.$refs.rawmateriauploadref2.clearFiles();
          if (res.status == 200) {
            if (type == 1) {
              that.submitdata.attachmentID = res.data;
              that.submitdata.attachmentName = file.file.name;
            } else {
              that.submitdata.simplifiedDiagramURLId = res.data;
            }
            that.$message({ message: "上传成功！", type: "success" });
          }
        })
        .catch(function (err) {
          that.fileListtxt = [];
          that.fileListimg = [];
          that.$message({ message: "上传失败！", type: "error" });
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
        });
    },
    Uploadtxt(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1];
      const fileType = ["txt", "docx", "pdf"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择txt,docx,pdf格式的文件");
        this.fileListtxt = [];
        return;
      }
      this.submitdata.AttachmentSuffixType = types;
      this.upload_request1(file, 1);
    },
    Uploadimg(file) {
      let name = file.file.name.split(".");
      const isLt = file.file.size / 1024 / 1024 < 5;
      const types = name[name.length - 1];
      const fileType = ["png", "jpg", "jpeg"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg格式的文件");
        this.fileListimg = [];
        return;
      }
      if (!isLt) {
        this.fileListimg = [];
        this.$message.error("文件大小不能超过5MB！");
        return;
      }
      this.upload_request1(file, 2);
    },
    cancellation() {
      this.ProcessList = [];
      this.queryCompDrawingList = [];
      this.$refs.modal.handchange(false);
      this.submitdata = util.resetForm(this.submitdata);
    },
    saveclick() {
      if (!this.submitdata.momProgramNumber) {
        this.$message({ type: "error", message: "请输入程序号" });
        return;
      }
      if (this.submitdata.compDrawing == "") {
        this.$message({ type: "error", message: "请选择零件图号" });
        return;
      }
      this.submitdata = util.funtrim(this.submitdata);
      let datas = { ...this.submitdata };
      datas.compDrawing = datas.compDrawing.split("/")[0];
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/insertOrUpdate",
          datas,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "保存成功！" });
              this.cancellation();
              this.$emit("saveclick");
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "保存失败" + res.data.code,
              });
            }
          }
        });
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}
.titles {
  width: 80px;
  font-weight: 600;
  display: flex;
  justify-content: flex-end;
}
.header_view > div:nth-child(1) {
  width: 100%;
  display: flex;
}
.header_view {
  flex-wrap: wrap;
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}
.header_view > div > span {
  font-weight: 600;
}
.header_view > div {
  margin-right: 20px;
  margin-bottom: 15px;
}
</style>