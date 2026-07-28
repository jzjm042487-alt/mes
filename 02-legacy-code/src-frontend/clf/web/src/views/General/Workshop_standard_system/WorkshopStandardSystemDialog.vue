<template>
  <div>
    <modals
      ref="modal"
      :modal_title="modal_title"
      save_title="保 存"
      @cancellation="cancellation"
      top="10vh"
      modal_width="35%"
      @save="saveclick"
    >
      <div>
        <el-form label-width="100px" class="fx fx-warp">
          <div style="width: 100%;justify-content: space-between;padding-bottom: 10px;" class="fx">
            <div class="header_view" style="padding-top: 0;width: 100%;">
              <div class="flex" style="align-items: center;padding-bottom: 10px;">
                <div style="width: 90px;"><span style="color: red;">*</span><span>标准体系：</span></div>
                <el-input
                  style="width: 80%;"
                  v-model="submitdata.bztx"
                  clearable
                  placeholder="请输入标准体系"
                  size="small"
                ></el-input>
              </div>
              <div class="flex" style="align-items: center;padding-bottom: 10px;">
                <div style="width: 90px;"><span style="color: red;">*</span><span>分厂名称：</span></div>
                <el-input
                  style="width: 80%;"
                  v-model="submitdata.fcmc"
                  clearable
                  placeholder="请输入分厂名称"
                  size="small"
                ></el-input>
              </div>
            </div>
          </div>
        </el-form>
      </div>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";

export default {
  name: "WorkshopStandardSystemDialog",
  components: {
    modals,
  },
  data() {
    return {
      modal_title: "",
      submitdata: {
        id: "",
        bztx: "", //标准体系
        fcmc: "", //分厂名称
        momHasDetails: "0" //明细是否有数据(0:否，1: 是)
      },
    };
  },
  methods: {
    init(type, row = null) {
      if (type === "add") {
        this.modal_title = "新增";
        this.submitdata = {
          id: "",
          bztx: "",
          fcmc: "",
          momHasDetails: "0"
        };
      } else if (type === "edit") {
        this.modal_title = "修改";
        Object.assign(this.submitdata, row);
      }
      this.$refs.modal.handchange(true);
    },
    cancellation() {
      this.$refs.modal.handchange(false);
      this.submitdata = util.resetForm(this.submitdata);
      this.submitdata.momHasDetails = "0";
    },
    saveclick() {
      if (this.submitdata.bztx == "") {
        this.$message({ type: "error", message: "请输入标准体系!" });
        return;
      }
      if (this.submitdata.fcmc == "") {
        this.$message({ type: "error", message: "请输入分厂名称!" });
        return;
      }
      this.submitdata = util.funtrim(this.submitdata);
      let loadingInstance = this.$Loading.service();
      let url = this.submitdata.id ? 'updateMainData' : 'addMainData';
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/standardSystem/" + url, this.submitdata).then((res) => {
        this.$nextTick(() => { loadingInstance.close() });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: "保存成功！" });
            this.cancellation();
            this.$emit("saveclick");
          } else {
            this.$message({ type: "error", message: res.data.info || "保存失败！" + res.status });
          }
        }
      });
    },
  },
};
</script>

<style scoped>
.header_view {
  flex-wrap: wrap;
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view > div {
  margin-right: 20px;
  margin-bottom: 15px;
}
</style>