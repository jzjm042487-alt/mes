<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 头部搜索 -->
    <nav class="header-search">
      <el-row class="fx-e-c fx-group mg-btm">
        <el-button type="success" @click="go">路由跳转</el-button>
        <el-button type="success" @click="submitForm">筛选</el-button>
        <button
          class="btn btn-icon fx-c-c btn-secondary"
          title="重置"
          @click="reset"
        >
          <span class="icon iconfont">&#xe6b1;</span>
        </button>
      </el-row>
      <el-form
        :model="formData"
        ref="HeaderSearch"
        label-width="100px"
        :rules="formRules"
      >
        <el-row>
          <el-col :xs="18" :sm="10" :md="8" :lg="6">
            <el-form-item label="用户" prop="name">
              <el-input v-model="formData.name" placeholder="请输入"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="18" :sm="10" :md="8" :lg="6">
            <el-form-item label="年龄" prop="age">
              <el-input v-model="formData.age" placeholder="请输入"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="18" :sm="10" :md="8" :lg="6">
            <el-form-item label="工时" prop="age">
              <el-input
                v-model="formData.age"
                placeholder="请输入"
                :disabled="isBan"
              ></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="18" :sm="10" :md="8" :lg="6">
            <el-form-item label="篇数" prop="age">
              <el-input v-model="formData.age" placeholder="请输入"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="18" :sm="10" :md="8" :lg="6">
            <el-form-item label="年龄时长" prop="time">
              <el-time-select
                v-model="formData.time"
                placeholder="请选择"
              ></el-time-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </nav>
    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>排料管理</h4>
        </div>
        <div class="fx fx-group">
          <button class="btn btn-primary" @click="dialogVisible = true">
            管子排料导入
          </button>
          <button class="btn btn-primary" @click="dialogVisible = true">
            管子排料
          </button>
        </div>
      </div>
      <!-- 表格主体 -->
      <div class="table-body fx-fill">
        <el-table
          style="overflow: auto;height: 90%;"
          :data="tableData"
          :border="true"
          ref="MainTable"
          header-row-class-name="table-title"
          :header-cell-style="cellStyle"
          :row-class-name="tableRowClassName"
          @row-click="selectRow"
        >
          <el-table-column type="selection" width="50" />
          <el-table-column label="用户" prop="name"></el-table-column>
          <el-table-column label="年龄" prop="age"></el-table-column>
        </el-table>
        <el-pagination
          small
          background
          layout="prev, pager, next"
          :total="50"
          class="mt-4"
        />
      </div>
    </main>
    <!-- 弹窗等 -->
    <footer>
      <el-dialog
        v-model="dialogVisible"
        title="弹窗标题"
        :before-close="handleClose"
      >
        <HelloWorld :msg="formData.name" />
        <!-- 此处需要控制弹窗显隐，就把按钮放在父组件中 -->
        <div class="fx-e-c dialog-btns">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="dialogVisible = false">
            确认
          </el-button>
        </div>
      </el-dialog>
    </footer>
  </div>
</template>

<script>
import { MessageBox } from "element-ui";

export default {
  data(){
    return {
      loading: false,
      cellStyle: {
        'backgroundColor': '#F4F4F4',
      },
      tableData: [
        { name: '张三', age: 33, id: 333 },
        { name: '李四', age: 22, id: 334 },

      ],
      selectID: '',
      formData: {
        name: '',
        age: 2,
        time: ''
      },
      formRules: {
        name: { required: true, message: 'Please input name', trigger: 'blur' },
      },
      dialogVisible:false,
    }
  },

  methods: {
    /**
     * 路由跳转
     */
    go: function () {
      this.router.push({ path: '/about', })
    },
    submitForm: async function () {
      await this.HeaderSearch.validate((valid, fields) => {
        if (valid) {
          console.log('submit!')
        } else {
          console.log('error submit!', fields)
        }
      })
    },
    reset: function () {
      this.HeaderSearch.resetFields()/* 访问ref的属性等也需要加value */
    },
    loadData: async function () {
      this.loading = true;
      let res =await this.$post('/api/dgmompt/dgmomgl/v1.0/Material/listAll', { momJobNumber: "", momPartsDrawingNumber: this.search, momfullset: [], dischargeStatus: [] })
      // let res =await this.$axios.post('/api/dgmompt/dgmomgl/v1.0/Material/listAll', { momJobNumber: "", momPartsDrawingNumber: this.search, momfullset: [], dischargeStatus: [] },false)
      this.loading = false;
      this.tableData = res.data;
    },
    /**
 * 行点击
 * @param {object} row 行数据
 */
   selectRow: function(row) {
  this.selectID = row.id;
  this.MainTable.toggleRowSelection(row, true);
},/**
 * 点击行高亮
 */
tableRowClassName:function (e) {
  const { row } = e
  if (row.id === this.selectID) {
    return 'select-bg';
  }
  return '';
},
handleClose: (done) => {
  MessageBox.confirm('有内容未保存，确认关闭弹窗?')
    .then(() => {
      done()
    })
    .catch(() => {
      // catch error
    })
}

  },
computed: {
  isBan: function () {
    return !this.formData.name.length
  },
  MainTable:function () {
    return this.$refs['MainTable']
  },
  HeaderSearch:function () {
    return this.$refs['HeaderSearch']
  }
},
created(){
  this.loadData();
  //  let res =  this.$post('/api/print', {"code":"xx"},{name:'Tom'})
    
},
}
</script>

<style scoped>
.mg-btm {
  margin-bottom: 10px;
}
</style>
