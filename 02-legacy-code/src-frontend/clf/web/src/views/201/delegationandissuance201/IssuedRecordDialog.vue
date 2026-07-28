<template>
  <div>
    <!-- PDF下发记录弹窗 -->
    <modals
      ref="IssuedRecordmodal"
      modal_title="PDF下发记录"
      save_title="确认"
      :button_show="false"
      @cancellation="cancellation"
      top="4vh"
      modal_width="50%"
    >
      <VTable
        :isBorder="true"
        isType=""
        :Singlerow="false"
        :handleRow="false"
        :columns="detailcolumns"
        :height="tableHeight2"
        :table-data="IssuedRecordList"
      >
        <template slot="action" slot-scope="{ row }">
          <el-button size="mini" type="primary" @click="pdfissue(row)">PDF下发</el-button>
        </template>
      </VTable>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "IssuedRecordDialog",
  components: {
    modals,
    VTable,
  },
  data() {
    return {
      tableHeight2: "", //PDF下发记录列表高度
      IssuedRecordList: [], //PDF下发记录列表数据
      itemRowClickdata: {},
      detailcolumns: [
        {
          label: "委托编号",
          prop: "entrustNo",
          align: "center",
        },
        {
          label: "操作",
          align: "center",
          width: "140",
          slot: "action",
        },
      ],
    };
  },
  mounted() {
    window.onresize = () => {
      return (() => {
        this.tableHeight2 = window.innerHeight - 160 + "px";
      })();
    };
  },
  created() {
    this.tableHeight2 = window.innerHeight - 160 + "px";
  },
  methods: {
    init(row) {
      this.itemRowClickdata = row;
      this.$refs.IssuedRecordmodal.handchange(true);
      setTimeout(() => {
        this.getIssuedRecord();
      }, 100);
    },
    // 弹窗PDF下发
    pdfissue(row) {
      this.$confirm("确定要下发吗?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/issuePdf101",
              { entrustId: row.entrustId }
            )
            .then((res) => {
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res.status == 200) {
                if (res.data.status == 200) {
                  setTimeout(() => {
                    this.getIssuedRecord();
                  }, 100);
                } else {
                  this.$message({ type: "error", message: res.data.info });
                }
              }
            });
        })
        .catch(() => {});
    },
    // 获取PDF下发记录列表
    getIssuedRecord() {
      let loadingInstance = this.$Loading.service();
      const datas = {
        jobNumber: this.itemRowClickdata.jobNumber,
        partDrawingNumber: this.itemRowClickdata.partDrawingNumber,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/queryPdfIssueRecord",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.IssuedRecordList = res.data.data || [];
          } else {
            this.IssuedRecordList = [];
          }
        });
    },
    // 关闭PDF下发记录弹窗
    cancellation() {
      this.IssuedRecordList = [];
      this.$refs.IssuedRecordmodal.handchange(false);
    },
  },
};
</script>
