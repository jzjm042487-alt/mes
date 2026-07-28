<template>
  <div id='AddFrom'>
    <div class="modal-bg">
      <div class="fx " style="align-items: baseline;">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h4>弹窗</h4>
      </div>
      <el-form :model="addFrom" ref="addFromRef" label-width="100px" class="fx fx-warp" :rules="formRule">
        <el-form-item label="姓名" prop="name">
          <el-select v-model="addFrom.name" placeholder="请选择" size="mini">
            <el-option v-for="item in nameList" :label="item.name" :key="item.id" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input v-model="addFrom.age" placeholder="请输入" size="mini"></el-input>
        </el-form-item>
        <el-form-item label="出生日期">
          <el-date-picker v-model="addFrom.date" type="date" size="mini" placeholder="选择日期">
          </el-date-picker>
        </el-form-item>

      </el-form>
      <div class="fx-e-c">
        <el-button type="primary" size="mini" @click="save">保存</el-button>
        <el-button type="" size="mini" @click="cancel">取消</el-button>
      </div>

    </div>
  </div>
</template>
<script>
export default {
  components: {},
  //数据================
  props: {
    visible: Boolean,
  },
  data() {
    return {
      nameList: [
        { id: 333, name: "张三1", age: 33, date: "2021-01-11" },
        { id: 444, name: "李四", age: 33, date: "2021-04-21" },
      ],
      addFrom: {
        name: "",
        age: "",
        date: "",
      },
      formRule: {
        name: [{ required: true, message: "姓名必填", trigger: "blur" }],
        age: [
          { required: true, message: "年龄必填", trigger: "blur" },
          {
            pattern: /^[0-9]{1,}$/,
            message: "格式有误",
            trigger: "blur",
          },
        ],
      },
    };
  },
  //函数================
  methods: {
    cancel() {
      this.$emit("update:visible", false);
      Tool.resetFrom(this.addFrom)
    },
    save() {
      this.$refs["addFromRef"].validate((valid) => {
        if (valid) {
          this.$message({
            message: "保存成功！",
            type: "success",
          });
          Tool.resetFrom(this.addFrom);
          this.$emit("update:visible", false);
          this.$parent.loadData()
        } else {
          console.warn("error submit!!");
          return false;
        }
      });
    },
  },
  computed: {},
  //周期================
  created() { },
  mounted() { },
  destroy() { },
};
</script>
<style>
#AddFrom {
  position: fixed;
    top: 0;
    bottom: 0;
    left: 0;
    right: 0;
    z-index: 3;
    background-color: rgba(0,0,0,0.5);
    pointer-events: none;
    height: 100%;
    width: 100%;
}

.modal-bg {
  /* width: 700px; */
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  z-index: 1888;
  background-color: #fff;
  padding: 20px;
  border-radius: 8px;
}
</style>