<template>
  <div>
    <modals ref="modal" :modal_title="detail_title" save_title="确认" @cancellation="cancellation" top="4vh"
      modal_width="40%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div class="flex header_view">
          <div style="width: 100%;"> 参数编码：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="updateGxGsPzMxInfo.momcsbm" clearable placeholder="参数编码"
              size="small"></el-input>
          </div>
        </div>
        <div class="flex header_view">
          <div style="width: 100%;"> 参数名称：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="updateGxGsPzMxInfo.momcsmc" clearable placeholder="参数名称"
              size="small"></el-input>
          </div>
        </div>
        <div class="flex header_view" style="align-items: center;">
          <div class="fx" style="width: 100%;"> 参数SQL：<span style="color: red;">*</span>
            <el-input style="width: 80%" type="textarea" :rows="12" v-model="updateGxGsPzMxInfo.momcssql" clearable
              placeholder="参数SQL" size="small"></el-input>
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
  name: "GxGsPzMxDialog",
  components: {
    modals,
  },
  data() {
    return {
      detail_title: '',
      updateGxGsPzMxInfo: {
        momcsbm: '',
        momcsmc: '',
        momcssql: ''
      },
      detaildata: {},
      parentId: '',
    };
  },
  methods: {
    // 初始化弹窗
    init(type, row = null, pid = '') {
      if (type === 'add') {
        this.detail_title = '新增配置明细';
        this.resetForm();
        this.detaildata = {};
      } else {
        this.detail_title = '编辑配置明细';
        this.updateGxGsPzMxInfo.momcsbm = row.momcsbm;
        this.updateGxGsPzMxInfo.momcsmc = row.momcsmc;
        this.updateGxGsPzMxInfo.momcssql = row.momcssql;
        this.detaildata = row;
      }
      this.parentId = pid;
      this.$refs.modal.handchange(true);
    },

    // 保存
    saveclick() {
      if (this.updateGxGsPzMxInfo.momcsbm == '') {
        this.$message({ type: 'error', message: '请输入参数编码' }); return
      }
      if (this.updateGxGsPzMxInfo.momcsmc == '') {
        this.$message({ type: 'error', message: '请输入参数名称' }); return
      }
      if (this.updateGxGsPzMxInfo.momcssql == '') {
        this.$message({ type: 'error', message: '请输入参数SQL' }); return
      }
      this.updateGxGsPzMxInfo = util.funtrim(this.updateGxGsPzMxInfo);
      let datas = { ...this.updateGxGsPzMxInfo };
      datas.pid = this.parentId;
      if (this.detail_title == '编辑配置明细') {
        datas.id = this.detaildata.id;
      } else {
        datas.id = '';
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/updateGxGsPzMxInfo", datas).then((res) => {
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
      this.updateGxGsPzMxInfo.momcsbm = '';
      this.updateGxGsPzMxInfo.momcsmc = '';
      this.updateGxGsPzMxInfo.momcssql = '';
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
