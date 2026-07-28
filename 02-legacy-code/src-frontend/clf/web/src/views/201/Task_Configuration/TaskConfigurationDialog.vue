<template>
  <div>
    <modals
      ref="modal"
      :modal_title="modal_title"
      :disabled="disabled"
      :button_show="true"
      save_title="保 存"
      @cancellation="cancellation"
      top="18vh"
      modal_width="35%"
      @save="saveclick"
    >
      <div class="flex" style="flex-wrap: wrap;">
        <div class="formview">
          <div>班组名称：<span style="color: red;">*</span></div>
          <el-select size="small" clearable style="width: 85%;" filterable v-model="detaildata.momteamid">
            <el-option v-for="(item, index) in teamsList" :key="index" :label="item.momteamname" :value="item.id">
            </el-option>
          </el-select>
        </div>
        <div class="formview">
          <div>选择车间：<span style="color: red;">*</span></div>
          <el-select size="small" clearable style="width: 85%;" filterable v-model="detaildata.workshopid">
            <el-option v-for="(item, index) in workshopList" :key="index" :label="item.momfactoryshortname" :value="item.id">
            </el-option>
          </el-select>
        </div>
        <div class="formview">
          <div>工序关键字： <span style="color: red;">*</span> </div>
          <el-input type="textarea" :rows="5" style="width: 85%;" clearable v-model="detaildata.momprocedurekeyword"></el-input>
        </div>
        <div class="formview">
          <div></div>
          多个关键字使用中文逗号（，）隔开
        </div>
      </div>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";

export default {
  name: "TaskConfigurationDialog",
  components: {
    modals,
  },
  props: {
    teamsList: {
      type: Array,
      default: () => [],
    },
    workshopList: {
      type: Array,
      default: () => [],
    },
  },
  data() {
    return {
      modal_title: "",
      detaildata: {
        id: "",
        momteamid: "", //班组ID
        momprocedurekeyword: "", //工序关键字
        workshopid: "",
      },
      disabled: false,
    };
  },
  methods: {
    init(type, row = null) {
      this.modal_title = type === "add" ? "任务配置-新增" : "任务配置-修改";
      this.detaildata = {
        id: "",
        momteamid: "",
        momprocedurekeyword: "",
        workshopid: "",
      };
      if (type === "edit" && row) {
        this.detaildata.workshopid = row.workshopid || "";
        this.detaildata.momteamid = row.momteamid || "";
        this.detaildata.momprocedurekeyword = row.momprocedurekeyword || "";
        this.detaildata.id = row.id || "";
      }
      this.$refs.modal.handchange(true);
    },
    cancellation() {
      this.$refs.modal.handchange(false);
      this.detaildata = {
        id: "",
        momteamid: "",
        momprocedurekeyword: "",
        workshopid: "",
      };
    },
    saveclick() {
      if (!this.detaildata.momteamid) {
        this.$message({ type: "error", message: "请选择班组！" });
        return;
      }
      if (!this.detaildata.workshopid) {
        this.$message({ type: "error", message: "请选择车间！" });
        return;
      }
      if (this.detaildata.momprocedurekeyword == "") {
        this.$message({ type: "error", message: "请输入工序关键字!" });
        return;
      }
      this.detaildata = util.funtrim(this.detaildata);
      let datas = { ...this.detaildata };
      if (this.modal_title == "任务配置-修改") {
        datas.id = this.detaildata.id;
      }
      let httpurl =
        this.modal_title == "任务配置-新增"
          ? "/api/dgmompt/dgmomgl/v1.0/Material/addTaskConfiguration"
          : "/api/dgmompt/dgmomgl/v1.0/Material/updateTaskConfiguration";
      let loadingInstance = this.$Loading.service();
      this.$http.post(httpurl, datas).then((res) => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: "提交成功!" });
            this.cancellation();
            this.$emit("saveclick");
          } else {
            this.$message({
              type: "error",
              message: res.data.info || "提交失败！" + res.data.status,
            });
          }
        }
      });
    },
  },
};
</script>

<style scoped>
.formview > div:nth-child(1) {
  width: 120px;
  text-align: right;
}

.formview {
  width: 100%;
  display: flex;
  align-items: center;
  padding-bottom: 30px;
}
</style>