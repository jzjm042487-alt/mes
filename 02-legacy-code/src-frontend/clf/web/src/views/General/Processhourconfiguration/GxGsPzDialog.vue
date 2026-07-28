<template>
  <div>
    <modals ref="modal" :modal_title="modal_title" save_title="确认" @cancellation="cancellation" top="4vh"
      modal_width="40%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div class="flex header_view">
          <div style="width: 100%;"> 部件类型：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="detail.mombjstyle" clearable placeholder="部件类型"
              size="small"></el-input>
          </div>
        </div>
        <div class="flex header_view">
          <div style="width: 100%;"> 零件类型：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="detail.momljstyle" clearable placeholder="零件类型"
              size="small"></el-input>
          </div>
        </div>
        <div class="flex header_view">
          <div style="width: 100%;"> 工序编码：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="detail.momprocessno" clearable placeholder="工序编码"
              size="small"></el-input>
          </div>
        </div>
        <div class="flex header_view">
          <div style="width: 100%;"> 工序名称：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="detail.momprocessname" clearable placeholder="工序名称"
              size="small"></el-input>
          </div>
        </div>
      </el-form>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
export default {
  name: "GxGsPzDialog",
  components: {
    modals,
  },
  data() {
    return {
      modal_title: '',
      detail: {
        mombjstyle: "",
        momljstyle: "",
        momprocessno: '',
        momprocessname: '',
      },
      editRow: null,
    };
  },
  methods: {
    // 初始化弹窗
    init(type, row = null) {
      if (type === 'add') {
        this.modal_title = '新增';
        this.resetForm();
        this.editRow = null;
      } else {
        this.modal_title = '编辑';
        this.detail.mombjstyle = row.mombjstyle;
        this.detail.momljstyle = row.momljstyle;
        this.detail.momprocessno = row.momprocessno;
        this.detail.momprocessname = row.momprocessname;
        this.editRow = row;
      }
      this.$refs.modal.handchange(true);
    },

    // 保存
    saveclick() {
      if (this.detail.mombjstyle == '') {
        this.$message({ type: 'error', message: '请输入部件类型' }); return
      }
      if (this.detail.momljstyle == '') {
        this.$message({ type: 'error', message: '请输入零件类型' }); return
      }
      if (this.detail.momprocessno == '') {
        this.$message({ type: 'error', message: '请输入工序编码' }); return
      }
      if (this.detail.momprocessname == '') {
        this.$message({ type: 'error', message: '请输入工序名称' }); return
      }
      this.detail = util.funtrim(this.detail);
      let datas = { ...this.detail };
      if (this.modal_title == '编辑' && this.editRow) {
        datas.id = this.editRow.id;
      } else {
        datas.id = '';
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/updateGxGsPzInfo", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '保存成功！' });
            this.cancellation();
            this.$emit('saveclick');
          } else {
            this.$message({ type: 'error', message: res.data.msg || '提交失败' });
          }
        }
      });
    },

    // 重置表单
    resetForm() {
      this.detail.mombjstyle = '';
      this.detail.momljstyle = '';
      this.detail.momprocessno = '';
      this.detail.momprocessname = '';
    },

    // 取消
    cancellation() {
      this.resetForm();
      this.$refs.modal.handchange(false);
    },
  },
};
</script>

<style scoped lang="scss">
.header_view {
  flex-wrap: wrap;
  width: auto;
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}
.header_view > div > span {
  font-weight: 600;
}
.header_view > div {
  margin-right: 20px;
  margin-bottom: 10px;
}
.header_view > div > div {
  text-align: right;
}
</style>
