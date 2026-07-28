<template>
  <div>
    <modals ref="modal" :modal_title="modal_title" save_title="确认" @cancellation="cancellation" top="10vh"
      modal_width="30%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div class="flex header_view">
          <div style="width: 100%;"> 部件类型：<span style="color: red;">*</span>
            <el-input style="width: 80%" v-model="detail.momby8" clearable placeholder="材质"
              size="small"></el-input>
          </div>
        </div>
        <div class="flex header_view">
          <div style="width: 100%;"> 零件类型：<span style="color: red;">*</span>
             <el-input @input="(val) => filterNumber(val, '', 1,'longs')"  maxlength="7"
                        style="width: 25%" v-model ="detail.longs" clearable placeholder="长"
                        size="small"></el-input>*
             <el-input @input="(val) => filterNumber(val, '', 1,'widths')"  maxlength="7"
                        style="width: 25%" v-model ="detail.widths" clearable placeholder="宽"  
                        size="small"></el-input>*
             <el-input @input="(val) => filterNumber(val, '', 1,'heights')"  maxlength="7"
                        style="width: 25%" v-model ="detail.heights" clearable placeholder="高"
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
  name: "dischargeNewEdit",
  components: {
    modals,
  },
  data() {
    return {
        handleTableitemData: {},
      modal_title: '',
      detail: {
        momby8: "",
        longs: "",
        widths: '',
        heights: '',
      },
      editRow: null,
    };
  },
  methods: {
    // 初始化弹窗
    init(type, row = null) {
        this.handleTableitemData = {...row};
        this.modal_title = '材质代用';
        this.detail.momby8 = row.momby8||'';
        let yclxx = row.momby9||row.yclxx;
        if(yclxx){
          this.detail.longs = yclxx.split('*')[0];
          this.detail.widths = yclxx.split('*')[1];
          this.detail.heights = yclxx.split('*')[2];
        }
      this.$refs.modal.handchange(true);
    },
     // 输入框处理
      filterNumber(val, row, type, prpo) {
        // 1. 格式化
        let newVal = val + '';
        if (type === 2) {
            newVal = newVal.replace(/[^\d]/g, '');
        } else {
            newVal = newVal.replace(/[^\d.]/g, '');
            if (newVal === '.') newVal = '0.';
            let arr = newVal.split('.');
            if (arr.length > 2) newVal = arr[0] + '.' + arr[1];
            if (arr[1]?.length > 2) newVal = arr[0] + '.' + arr[1].substring(0, 2);
        }
        // 2. 直接赋值
        this.detail[prpo] = newVal;
        //强制整个表格重新渲染
        // this.tableData2 = JSON.parse(JSON.stringify(this.tableData2));
      },
    // 保存
    saveclick() {
      if (this.detail.momby8 == '') {
        this.$message({ type: 'error', message: '请输入材质' }); return
      }
      if (this.detail.longs == '') {
        this.$message({ type: 'error', message: '请输入长' }); return
      }
      if (this.detail.widths == '') {
        this.$message({ type: 'error', message: '请输入宽' }); return
      }
      if (this.detail.heights == '') {
        this.$message({ type: 'error', message: '请输入高' }); return
      }
      let datas = { 
        id:this.handleTableitemData.id,
        momby8: this.detail.momby8,
        momby9: this.detail.longs + '*' + this.detail.widths + '*' + this.detail.heights,
       };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveMaterialSubstitution", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: 'success', message: '保存成功！' });
            this.cancellation();
            this.$emit('saveclick');
          } else {
            this.$message({ type: 'error', message: res.data.msg || '保存失败' });
          }
        }
      });
    },

    // 重置表单
    resetForm() {
        this.detail=util.resetForm(this.detail);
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
