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
      modal_width="40%"
      @save="saveclick"
    >
      <div>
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
              <div>
                <span>车间：</span><span style="color: red">*</span>
                <el-select
                  style="width: 90%" size="small"
                  clearable
                  filterable
                  placeholder="请选择车间"
                  v-model="submitdata.workShopId"
                >
                  <el-option
                    v-for="(item, index) in workshopList"
                    :key="index"
                    :label="item.momFactoryName"
                    :value="item.id"
                  ></el-option>
                </el-select>
              </div>
              <div style="width: 100%">
                <span>工序：</span><span style="color: red">*</span>
                <el-select size="small"
                  style="width: 87%"
                  clearable
                  filterable
                  placeholder="请选择工序"
                  remote
                  reserve-keyword
                  :remote-method="remoteMethod"
                  v-model="submitdata.standardProcessId"
                >
                  <el-option
                    v-for="(item, index) in StandardprocessList"
                    :key="index"
                    :label="item.name"
                    :value="item.id"
                  ></el-option>
                </el-select>
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <span>工步：</span> <span style="color: red">*</span>
                <el-input
                  style="width: 87%"
                  v-model="submitdata.stepInformation"
                  clearable
                  placeholder="工步信息"
                  size="small"
                ></el-input>
              </div>
              <div style="width: 100%">
                <span>SOP：</span><span style="color: red">*</span>
                <el-select size="small"
                  style="width: 87%"
                  clearable
                  multiple
                  filterable
                  placeholder="请选择SOP，可多选"
                  v-model="submitdata.sopFileIds"
                >
                  <el-option
                    v-for="(item, index) in sopList"
                    :key="index"
                    :label="item.sopName"
                    :value="item.id"
                  ></el-option>
                </el-select>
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
  name: "SopBindingDialog",
  components: { modals },
  props: {
    workshopList: {
      type: Array,
      default: () => []
    }
  },
  data() {
    return {
      sopList: [],
      StandardprocessList: [],
      disabled: false,
      submitdata: {
        id: "",
        stepInformation: "",
        standardProcessId: "",
        workShopId: "",
        sopFileIds: []
      }
    };
  },
  methods: {
    init(type, row = null) {
      this.submitdata = {
        id: "",
        stepInformation: "",
        standardProcessId: "",
        workShopId: "",
        sopFileIds: []
      };
      if (type === "edit" && row) {
        this.submitdata.id = row.id;
        this.submitdata.stepInformation = row.stepInformation;
        this.submitdata.standardProcessId = row.standardProcessId.standardProcessId;
        this.submitdata.workShopId = row.workShopId;
        this.submitdata.sopFileIds = [row.sopFileId];
      }
      this.get_sopList();
      this.get_Standardprocess();
      this.$refs.modal.handchange(true);
    },
    get_sopList() {
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/sopfilepage_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            this.sopList = res.data.returnValue.result;
          } else {
            this.sopList = [];
          }
        });
    },
    remoteMethod(e) {
      if (e) {
        this.get_Standardprocess(e);
      }
    },
    get_Standardprocess(value) {
      let datas = {
        datalist: [
          {
            Relation: 2,
            name: "momProcessCode",
            value: value || "",
            Compare: 6,
          },
          {
            Relation: 1,
            name: "momProcessName",
            value: value || "",
            Compare: 6,
          },
        ],
        IsUsePagination: true,
        pageNumber: 1,
        pageSize: 100,
      };
      if (!value) {
        datas.datalist = [];
      }
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.name = item.momProcessCode + "/" + item.momProcessName;
            });
            this.StandardprocessList = res.data.returnValue.result;
          } else {
            this.StandardprocessList = [];
          }
        });
    },
    cancellation() {
      this.$refs.modal.handchange(false);
      this.submitdata = {
        id: "",
        stepInformation: "",
        standardProcessId: "",
        workShopId: "",
        sopFileIds: []
      };
    },
    saveclick() {
      if (!this.submitdata.workShopId) {
        this.$message({ type: "error", message: "请选择车间" });
        return;
      }
      if (this.submitdata.standardProcessId == "") {
        this.$message({ type: "error", message: "请选择工序" });
        return;
      }
      if (this.submitdata.stepInformation == "") {
        this.$message({ type: "error", message: "请输入工步信息!" });
        return;
      }
      if (this.submitdata.sopFileIds.length == 0) {
        this.$message({ type: "error", message: "请选择sop!" });
        return;
      }
      this.submitdata.stepInformation = util.trim(this.submitdata.stepInformation);
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/sopInfo", this.submitdata)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status != 500) {
            this.$message({ type: "success", message: "提交成功！" });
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