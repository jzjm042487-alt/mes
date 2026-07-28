<template>
  <div>
    <modals
      ref="modal"
      :modal_title="modal_title"
      save_title="确 定"
      @cancellation="cancellation"
      top="10vh"
      modal_width="40%"
      @save="saveclick"
    >
      <el-form size="small" label-width="80px">
        <div class="modalupdate">
          <div>
            <span style="padding-right: 10px">
              <span style="color: red">*</span>简图名称：</span
            >
            <el-input
              style="width: 70%"
              maxlength="30"
              v-model="form.momDiagramName"
              clearable
              placeholder="简图名称"
              size="small"
            ></el-input>
          </div>
          <div>
            <span style="padding-right: 15px">简图编号：</span>
            <el-input
              style="width: 70%"
              maxlength="30"
              v-model="form.momDiagramCode"
              clearable
              placeholder="简图编号"
              size="small"
            ></el-input>
          </div>
          <div>
            <span style="padding-right: 10px">
              <span style="color: red">*</span>简图类型：</span
            >
            <el-select size="small" style="width: 70%" v-model="form.momDiagramType" placeholder="简图类型">
              <el-option
                v-for="(item, index) in typeList"
                :key="index"
                :label="item.name"
                :value="item.id"
              ></el-option>
            </el-select>
          </div>
          <div>
            <span style="padding-right: 10px">
              <span style="color: red">*</span>工厂名称：</span
            >
            <el-select size="small" style="width: 70%" v-model="form.workShopLd" filterable placeholder="工厂名称">
              <el-option
                v-for="(item, index) in workshopList"
                :key="index"
                :label="item.momFactoryShortName"
                :value="item.id"
              ></el-option>
            </el-select>
          </div>
          <div style="display: flex; align-items: center">
            <span style="padding-right: 10px">
              <span style="color: red">*</span>简图上传：</span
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
  name: "FlawDetectionSketchDialog",
  components: { modals },
  props: {
    workshopList: {
      type: Array,
      default: () => [],
    },
  },
  data() {
    return {
      typeList: [
        { id: 0, name: "坡口形式" },
        { id: 1, name: "焊缝简图" },
      ],
      dialogVisible: false,
      modal_title: "",
      form: {
        id: "",
        momDiagram: "", //简图
        momDiagramCode: "", //简图编号
        momDiagramName: "", //简图名称
        momDiagramType: "", //简图类型
        workShopLd: "", //工厂id
        workShopName: "", //工厂名称
      },
      fileListtxt: [], //上传的文件列表
    };
  },
  methods: {
    init(type, row = null) {
      this.form = {
        id: "",
        momDiagram: "",
        momDiagramCode: "",
        momDiagramName: "",
        momDiagramType: "",
        workShopLd: "",
        workShopName: "",
      };
      if (type == "add") {
        this.modal_title = "新增探伤简图";
        this.form.momDiagramType = 1;
      } else if (type == "edit") {
        this.modal_title = "编辑探伤简图";
        this.form = { ...row };
        this.form.momDiagramType = Number(row.momDiagramType);
      }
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
    // 弹窗保存
    saveclick() {
      if (!this.form.momDiagramName) {
        this.$message.error("请填写简图名称！");
        return;
      }
      if (!this.form.workShopLd) {
        this.$message.error("请填写选择工厂名称！");
        return;
      }
      if (!this.form.momDiagram) {
        this.$message.error("请上传简图！");
        return;
      }
      let datas = { ...this.form };
      this.workshopList.forEach((item) => {
        if (item.id == this.form.workShopLd) {
          datas.workShopName = item.momFactoryShortName;
        }
      });
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/addOrUpDateFlawDetectionSketch",
          datas
        )
        .then((res) => {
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