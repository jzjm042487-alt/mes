<template>
  <div>
    <modals
      ref="modal"
      modal_title="SOP维护"
      :disabled="disabled"
      :button_show="true"
      save_title="保 存"
      @cancellation="cancellation"
      top="4vh"
      modal_width="35%"
      @save="saveclick"
    >
      <div>
        <el-form label-width="100px" class="fx fx-warp">
          <div style="width: 100%;justify-content: space-between;padding-bottom: 10px;" class="fx">
            <div class="header_view" style="padding-top: 0;width: 100%;">
              <div style="width: 100%;">
                   <span>车间：</span><span style="color: red;">*</span>
                  <el-select size="small" style="width: 80%;" clearable filterable placeholder="请选择车间"
                      v-model="submitdata.workShopId">
                      <el-option v-for="(item, index) in workshopList" :key="index"
                          :label="item.momFactoryName" :value="item.id"></el-option>
                  </el-select>
              </div>
              <div class="flex" style="align-items: center;width: 100%;">
                  <span>名称：</span> <span style="color: red;">*</span>
                  <el-input type="textarea" :rows="3" style="width: 80%;" v-model="submitdata.sopName" clearable placeholder="请输入SOP名称"
                      size="small"></el-input>
              </div>
              <div class="flex" style="align-items: center;width: 100%;">
                  <span>文件号：</span> <span style="color: red;">*</span>
                  <el-input  style="width: 77.5%;" v-model="submitdata.fileNo" clearable placeholder="请输入文件号"
                      size="small"></el-input>
              </div>
               <div class="flex" style="align-items: center;width: 100%;">
                  <div>{{ submitdata.fileName }}</div>
              </div>
               <div class="flex" style="align-items: center;width: 100%;">
                  <span>文件：</span> <span style="color: red;">*</span>
                 
                  <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false" drag
                      :http-request="Uploadpdf" :file-list="fileListpdf">
                      <i class="el-icon-upload"></i>
                      <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
                      <div class="el-upload__tip" slot="tip">只能上传pdf文件</div>
                  </el-upload>
              </div>
            </div>
          </div>
        </el-form>
      </div>
    </modals>
  </div>
</template>

<script>
import axios from "axios";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
export default {
  name: "SopStatisticsDialog",
  components: { modals },
  props: {
    workshopList: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      fileListpdf: [],
      disabled: false,
      submitdata: {
        id: "",
        workShopId: "",
        sopName: "",
        attachmentId: "",
        fileName: "",
        fileNo: ""
      }
    };
  },
  methods: {
    init(type, row = null) {
      this.fileListpdf = [];
      this.submitdata = {
        id: "",
        workShopId: "",
        sopName: "",
        attachmentId: "",
        fileName: "",
        fileNo: ""
      };
      if (type === "edit" && row) {
        this.submitdata.id = row.id;
        this.submitdata.workShopId = row.workShopId;
        this.submitdata.sopName = row.sopName;
        this.submitdata.attachmentId = row.attachmentId;
        this.submitdata.fileName = row.fileName;
        this.submitdata.fileNo = row.fileNo;
      }
      this.$refs.modal.handchange(true);
    },
    upload_request(file) {
      let that = this
      that.$Loading.service();
      const formData = new FormData()
      formData.append('files', file.file)
      axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData,
          {
              headers: {
                  'Content-Type': 'multipart/form-data'
              }
          }).then(function (res) {
              let loadingInstance = that.$Loading.service();
              that.$nextTick(() => { loadingInstance.close(); });
              that.fileListpdf = [];
              that.$refs.rawmateriauploadref.clearFiles();
              if (res.status == 200) {
                  that.submitdata.fileName = file.file.name
                  that.submitdata.attachmentId = res.data
                  that.$message({ message: '文件上传成功！', type: 'success' });
              }
          }).catch(function (err) {
              that.fileListpdf = [];
              that.$message({ message: '文件上传失败！', type: 'error' });
              let loadingInstance = that.$Loading.service();
              that.$nextTick(() => { loadingInstance.close(); });
          })
    },
    Uploadpdf(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1];
      const fileType = ["pdf"].some((item) => item === types);
      if (!fileType) {
          this.$message.error("格式错误！请重新选择pdf格式的文件");
          this.fileListpdf = [];
          return;
      }
      this.upload_request(file)
    },
    cancellation() {
      this.$refs.modal.handchange(false);
      this.fileListpdf = [];
      this.submitdata = {
        id: "",
        workShopId: "",
        sopName: "",
        attachmentId: "",
        fileName: "",
        fileNo: ""
      };
    },
    saveclick() {
      if (!this.submitdata.workShopId) {
        this.$message({ type: "error", message: "请选择车间" });
        return;
      }
      if (this.submitdata.sopName == "") {
        this.$message({ type: "error", message: "请输入SOP名称" });
        return;
      }
      if (this.submitdata.fileNo == "") {
        this.$message({ type: "error", message: "请输入文件号" });
        return;
      }
      if (this.submitdata.attachmentId == "") {
        this.$message({ type: "error", message: "请上传PDF文件！" });
        return;
      }
      this.submitdata.sopName = util.trim(this.submitdata.sopName);
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/sopFile", this.submitdata).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          this.$message({ type: "success", message: '保存成功！' });
          this.cancellation();
          this.$emit("saveclick");
        }
      });
    }
  }
};
</script>

<style scoped>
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