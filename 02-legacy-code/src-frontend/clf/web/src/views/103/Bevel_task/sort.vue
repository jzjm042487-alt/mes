<template>
  <div>
    <modals
      ref="modal"
      modal_title="排序"
      :button_show="true"
      @cancellation="cancellation"
      top="4vh"
      @save="savechange"
      modal_width="85%"
    >
      <div class="fx" style="justify-content: space-between">
        <div
          class="sortleft"
          :style="{ height: tableHeight, overflow: 'auto' }"
        >
          <div
            :class="lengths == item.lengths ? 'sortcenter' : ''"
            v-for="(item, index) in lengthList"
            :key="index"
            @click="lenthchange(item)"
          >
            {{ item.lengths }}
          </div>
        </div>
        <div style="width: 89%">
          <div class="fx-b-c" style="padding-bottom: 10px">
            <div>
              顺序：
              <el-switch
                v-model="isAsc"
                active-value="true"
                inactive-value="false"
                style="margin-right: 16px"
                class="custom-switch"
              ></el-switch>
              <!-- 独立显示状态文本（更清晰） -->
              <span>{{ isAsc == "true" ? "正序" : "反序" }}</span>
            </div>
            <div>
              <el-button type="danger" size="mini" @click="getSortData"
                >排序</el-button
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
            <template slot="status" slot-scope="{ row }">
              <el-tag v-if="row.status == 0" type="info" effect="dark"
                >未派发</el-tag
              >
              <el-tag v-if="row.status == 1" type="warning" effect="dark"
                >部分派发</el-tag
              >
              <el-tag v-if="row.status == 2" type="" effect="dark"
                >已派发</el-tag
              >
              <el-tag v-if="row.status == 3" type="success" effect="dark"
                >已完成</el-tag
              >
            </template>
            <template slot="action" slot-scope="scope">
              <el-button
                type="danger"
                size="mini"
                :disabled="!lengths"
                icon="el-icon-top"
                @click.stop="moveUp(scope.row)"
              ></el-button>
              <el-button
                type="danger"
                size="mini"
                :disabled="!lengths"
                icon="el-icon-bottom"
                @click.stop="moveDown(scope.row)"
              ></el-button>
              <el-button
                type="primary"
                size="mini"
                :disabled="!lengths"
                icon="el-icon-arrow-up"
                @click.stop="moveToTop(scope.row)"
              ></el-button>
              <el-button
                type="primary"
                size="mini"
                :disabled="!lengths"
                icon="el-icon-arrow-down"
                @click.stop="moveToBottom(scope.row)"
              ></el-button>
            </template>
          </VTable>
        </div>
      </div>
    </modals>
  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: { modals, VTable },
  data() {
    return {
      isAsc: "true", //正序 反序
      lengths: "",
      lengthList: [],
      groupedMateriallengths: [],
      handleRowClickdata: {},
      queryDJInfoList: [], //弹窗倒角信息数据
      DJInfocolumns: [{ label: "", prop: "", align: "center" }],
      tableHeight: 0,
      tableHeight2: 0,
    };
  },
  computed: {},
  watch: {},
  mounted() {
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 220 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
      })();
    };
  },
  created() {},
  methods: {
    // 获取表格数据
    getSortData() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/chamferPlanService/getSortData", {
          id: this.handleRowClickdata.id,
          sort: this.isAsc == "true" ? 1 : 0,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
            //    对相同长度的数据进行分组
              const materialGroups = {};
              (res.data.data || []).forEach((item) => {
                const len = String(item.materiallength ?? "");
                if (!materialGroups[len]) {
                  materialGroups[len] = [];
                }
                materialGroups[len].push(item);
              });
              this.lengthList = Object.keys(materialGroups).map((key) => {
                const arr = materialGroups[key];
                arr.forEach((item, idx) => {
                  item.momno = idx + 1;
                });
                return {
                  lengths: arr.length > 0 ? arr[0].materiallength : "",
                  queryDJInfoList: arr,
                };
              });
            //   清空左侧选中的数据
              this.lengths = "";
              // 不更改原数据，只处理 this.lengthList的momno为空
              this.queryDJInfoList = res.data.data.map(item => {
                return {
                    ...item, 
                    momno: '' 
                };
              });
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "查询数据失败！" + res.data.status,
              });
            }
          }
        });
    },
    // 查询表格头部
    getSortMeterHeader() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/chamferPlanService/getSortMeterHeader",
          {
            id: this.handleRowClickdata.id,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.DJInfocolumns = res.data.data.map((item) => {
                return {
                  label: item.lm,
                  prop: item.zd,
                  align: "center",
                    width: item.zd=='mompartno'?"200":"",
                };
              });
              let arr = [
                {
                  label: "操作",
                  slot: "action",
                  align: "center",
                  width: "240",
                },
              ];
              this.DJInfocolumns = this.DJInfocolumns.concat(arr);
              setTimeout(() => {
                this.getSortData();
              }, 100);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "查询表头失败！" + res.data.status,
              });
            }
          }
        });
    },
    // 点击左侧长度
    lenthchange(item) {
      this.lengths = item.lengths + "";
      this.queryDJInfoList = item.queryDJInfoList;
    },
    // 置顶
    moveToTop(index) {
      const rowId = index.id !== undefined ? index.id : index;
      const realIndex = this.queryDJInfoList.findIndex(
        (item) => item.id === rowId
      );
      if (realIndex > 0) {
        const temp = this.queryDJInfoList[realIndex];
        // 先移除该行
        this.queryDJInfoList.splice(realIndex, 1);
        // 再插入到最前面
        this.queryDJInfoList.unshift(temp);
      }
      this.updatemomno();
    },
    // 置底
    moveToBottom(index) {
      const rowId = index.id !== undefined ? index.id : index;
      const realIndex = this.queryDJInfoList.findIndex(
        (item) => item.id === rowId
      );
      if (realIndex !== -1 && realIndex < this.queryDJInfoList.length - 1) {
        const temp = this.queryDJInfoList[realIndex];
        // 先移除该行
        this.queryDJInfoList.splice(realIndex, 1);
        // 再插入到最后面
        this.queryDJInfoList.push(temp);
      }
      this.updatemomno();
    },
    // 上移
    moveUp(index) {
      // 根据id获取下标
      const rowId = index.id !== undefined ? index.id : index;
      const realIndex = this.queryDJInfoList.findIndex(
        (item) => item.id === rowId
      );
      if (realIndex === -1) return;
      index = realIndex;
      if (index > 0) {
        let temp = this.queryDJInfoList[index - 1];
        this.$set(this.queryDJInfoList, index - 1, this.queryDJInfoList[index]);
        this.$set(this.queryDJInfoList, index, temp);
      }
      this.updatemomno();
    },
    // 下移
    moveDown(index) {
      const rowId = index.id !== undefined ? index.id : index;
      const realIndex = this.queryDJInfoList.findIndex(
        (item) => item.id === rowId
      );
      if (realIndex === -1) return;
      index = realIndex;
      if (index < this.queryDJInfoList.length - 1) {
        let temp = this.queryDJInfoList[index + 1];
        this.$set(this.queryDJInfoList, index + 1, this.queryDJInfoList[index]);
        this.$set(this.queryDJInfoList, index, temp);
      }
      this.updatemomno();
    },
    // 更新momno顺序号字段
    updatemomno() {
      this.queryDJInfoList.forEach((item, idx) => {
        item.momno = idx + 1;
      });
    },
    // 初始化
    init(datas) {
      this.handleRowClickdata = { ...datas };
      this.tableHeight = window.innerHeight - 220 + "px";
      this.tableHeight2 = window.innerHeight - 260 + "px";
      this.handchange(true);
      setTimeout(() => {
        this.getSortMeterHeader();
      }, 100);
    },
    //   确定
    savechange() {
      if(this.queryDJInfoList.length==0){
        this.$message({
          type: "error",
          message: "暂无可保存的数据！",
        });return
      }
      // 将lengthList里的数组封装成新的数组
      const dataArr = [];
      this.lengthList.forEach((item) => {
        if (Array.isArray(item.queryDJInfoList)) {
          dataArr.push(...item.queryDJInfoList);
        }
      });
       let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/chamferPlanService/saveSortData",
          dataArr
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({
                type: "success",
                message: "保存成功！",
              });
              this.cancellation();
              this.$emit("saveSortData");
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "保存失败！" + res.data.status,
              });
            }
          }
        });
    },
    handchange(e) {
      this.$refs.modal.handchange(e);
    },
    //弹窗取消
    cancellation() {
      this.lengthList = [];
      this.lengths = "";
      this.queryDJInfoList = [];
      this.isAsc = "true";
      this.handchange(false);
    },
  },
};
</script>
<style scoped>
/* 优化 el-switch 文字在开关里面 */
.switch-inside-label >>> .el-switch__label--left,
.switch-inside-label >>> .el-switch__label--right {
  position: absolute;
  width: 100%;
  left: 0;
  top: 0;
  line-height: 28px;
  text-align: center;
  color: #fff;
  font-size: 13px;
  z-index: 1;
}
.switch-inside-label >>> .el-switch__core {
  position: relative;
}
.switch-inside-label >>> .el-switch__label--left {
  opacity: 1;
}
.switch-inside-label >>> .el-switch__label--right {
  opacity: 1;
}
.sortleft > div {
  cursor: pointer;
  font-size: 14px;
  padding: 10px;
  border-bottom: 1px solid #eee;
}
.sortcenter {
  font-weight: 600;
  color: var(--color);
}
.sortleft {
  width: 10%;
  border: 1px solid #eee;
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}
</style>
