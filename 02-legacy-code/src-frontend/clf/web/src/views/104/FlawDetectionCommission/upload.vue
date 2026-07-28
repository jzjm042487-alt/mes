<template>
  <div>
    <modals
      ref="modal"
      modal_title="探伤简图"
      save_title="确 定"
      @cancellation="cancellation"
      top="10vh"
      modal_width="35%"
      @save="saveclick"
    >
      <el-form size="small" label-width="80px">
        <div class="modalupdate">
          <div>
            <span style="padding-right: 10px">
              <span style="color: red">*</span> 简图名称：</span
            >
            <el-input
              style="width: 80%"
              maxlength="30"
              v-model="form.momDiagramName"
              clearable
              placeholder="简图名称"
              size="small"
            ></el-input>
          </div>
          <div style="display: flex; align-items: center">
            <span style="padding-right: 12px">
              <span style="color: red">*</span> 简图上传：</span
            >
            <el-upload
              action
              :limit="1"
              :show-file-list="false"
              :http-request="Uploadtxt"
              :file-list="fileListtxt"
            >
              <el-button size="mini">上传</el-button>
            </el-upload>
            <el-button
              v-if="form.momDiagram"
              style="margin-left: 10px"
              @click="dialogVisible = true"
              size="mini"
              >预览</el-button
            >
          </div>
        </div>
      </el-form>
    </modals>
    <el-dialog :visible.sync="dialogVisible" top="4vh">
      <img class="ImagePreview" :src="form.momDiagram" alt="" />
    </el-dialog>
  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
export default {
  name: "uploadfile",
  components: { modals },
  props: {
  
  },
  data() {
    return {
      dialogVisible: false,
      form: {
        id: "",
        MomPartOrderId: "", 
        momDiagram: "", //简图
        momDiagramName: "", //简图名称
        workShopLd: "", //工厂id
        workShopName: "", //工厂名称
      },
      fileListtxt: [], //上传的文件列表
    };
  },
  methods: {
    init( row) {
    //   this.form = { ...row };
      this.form.MomPartOrderId = row.id;
      this.form.workShopLd = 'a25ba54e-3a09-479b-aaff-d6b4181bce86';
      this.form.workShopName = '104';
      this.getDetail();
      this.$refs.modal.handchange(true);
      
    },
    //点击预览
    momDiagramchange(row) {
      this.dialogVisible = true;
      this.form.momDiagram = row.momDiagram;
    },
    //上传txt按钮
    Uploadtxt(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["png", "jpg", "jpeg"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg格式的文件");
        this.fileListtxt = []; //清空数据
        return;
      }
      const reader = new FileReader();
      // 转换成功回调
      reader.onload = (event) => {
        this.form.momDiagram = event.target?.result; // 保存 Base64 结果
        file.url = this.form.momDiagram;
        this.fileListtxt = []; //清空数据
        this.$message.success("上传成功！");
      };
      // 转换失败回调
      reader.onerror = () => {
        this.fileListtxt = []; //清空数据
        this.$message.error("图片转换 Base64 失败，请重新选择文件");
      };
      // 开始读取文件（转换为 Base64）
      reader.readAsDataURL(file.file);
      return false; // 关闭自动上传，仅执行转换逻辑
    },
    // 查询详情
    getDetail() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/queryFlawDetectionSketch",
        { MomPartOrderId: this.form.MomPartOrderId }
      ).then((res) => {
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.form.id = res.data.result.length > 0 ? res.data.result[0].id : "";
            this.form.momDiagramName = res.data.result.length > 0 ? res.data.result[0].momDiagramName : "";
            this.form.momDiagram = res.data.result.length > 0 ? res.data.result[0].momDiagram : "";
          } else {
            this.$message.error({ message: res.data.message });
          }
        } else {
          this.$message.error("查询失败！");
        }
      });
    },
    // 弹窗保存
    saveclick() {
      if (!this.form.momDiagramName) {
        this.$message.error("请填写简图名称！");
        return;
      }
      if (!this.form.momDiagram) {
        this.$message.error("请上传简图！");
        return;
      }
      let datas = { ...this.form };
     
      let loadingInstance = this.$Loading.service();
      this.$http.post(
          "/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/addOrUpDateFlawDetectionSketch",datas).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message.success({ message: res.data.message });
              this.cancellation();
              this.$emit("saveclick");
            } else {
              this.$message.error({ message: res.data.message });
            }
          } else {
            this.$message.error("保存失败！");
          }
        });
    },
    // 关闭弹窗
    cancellation() {
      this.form = util.resetForm(this.form);
      
      this.$refs.modal.handchange(false);
    },
  },
};
</script>
<style scoped>
.modalupdate > div {
  padding-bottom: 15px;
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}
</style>