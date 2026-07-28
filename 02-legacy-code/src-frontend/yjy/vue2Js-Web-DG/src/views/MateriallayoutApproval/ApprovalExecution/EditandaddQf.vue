<template>
  <el-dialog destroy-on-close center width="70%" @closed="handleClose" title="切法新增/修改" :visible.sync="innerVisible"
    append-to-body>
    <div class="minform">
      <div>
        <button class="btn  bgcolor" icon="el-icon-search" @click="adddata">添加段</button>
        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" style="margin-left: 10px;"
          @click="showQF">生成切法</button>
      </div>
      <div class="lineform">
        <div> 原料长度:
          <el-select filterable :disabled="momlengthdisabled" v-model="formInline.kcid" placeholder="原料长度"
            @change="getkc">
            <el-option v-for="item in momlengthoptions" :key="item.kcid" :label="item.momlength"
              :value="item.kcid">
            </el-option>
          </el-select>mm
        </div>
        <div> 库存数量： <el-input clearable placeholder="库存数量" disabled v-model="formInline.InventoryQuantity"
            style="width: 140px" @keyup.enter.native="search_click"></el-input>
        </div>
        <div> 下料数： <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"  clearable placeholder="下料数" :min="1" v-model="formInline.momnumber" style="width: 140px"
            type="number"></el-input>
        </div>
      </div>
      <div>
        <VTable :isBorder="true" :columns="columns" :table-data="tableData">
          <template slot="momlength" slot-scope="{row}">
            <el-input @change="getmomstocklength" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"  :min="1" clearable placeholder="入料长度" v-model="row.momlength"
              style="width: 140px" type="number"></el-input>
          </template>
          <template slot="bl" slot-scope="{row}">
            <el-input-number  v-model="row.bl" @change="getmomstocklength" :min="1" label="下料比例"></el-input-number>
          </template>
          <template slot="action" slot-scope="{row}">
            <button class="btn  ERRbgcolor" icon="el-icon-search" @click="deldata(row)">删除</button>

          </template>
        </VTable>
      </div>
       <div> 刀口长度:  <el-input @change="getmomstocklength" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"  :min="1" clearable  v-model="formInline.momblademargin"
              style="width: 140px" type="number"></el-input>
       </div>
      <div class="lineform">
      
        <div>
           剩余长度: <el-input clearable placeholder="剩余长度" v-model="formInline.momstocklength" style="width: 140px" disabled></el-input>
          <el-switch style="padding-left: 10px;" v-model="formInline.momstockdemand"
            inactive-text="余料">
          </el-switch> </div>

      </div>
      <h5>拼法预览：</h5>
      <div>
        <VTable :isBorder="true" v-if="tableData1.length == 1" :columns="columns1" :table-data="tableData1">
        </VTable>
      </div>

    </div>
    <span slot="footer" class="dialog-footer">
      <el-button class="btn  bgcolor" @click="saveclick">完 成</el-button>
      <el-button class="btn  " @click="handleClose">取 消</el-button>

    </span>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  components: {
    VTable,
  },
  props: {
    selectiondata: Object
  },
  data() {
    return {
      selectrow: {},//切法选中数据
      momlengthdisabled: false,//原材料长度禁用状态
      innerVisible: false,//弹框显示
      formInline: {
        momlength: '',//原料长度
        momstocklength: '',//剩余长度
        momnumber: '',//下料数，
        InventoryQuantity: '',//库存数量
        kcid: '',//库存id
        momstockdemand: false,
        momblademargin:0,//刀口
      },
      columns: [
        {
          label: "入料长度mm",
          prop: "momlength",
          align: "center",
          slot: 'momlength',
        },
        {
          label: "下料比例",
          prop: "bl",
          align: "center",
          slot: 'bl',
        },
        {
          label: "操作",
          prop: "momnumber",
          align: "center",
          slot: 'action',
        },
      ],
      columns1: [
        ,
      ],
      tableData: [],//段数
      tableData1: [],//段数
      Remaining: 0,//剩余长度
      momlengthoptions: [],//原料长度的下拉数据

    };
  },
  methods: {
    //完成保存
    saveclick() {
      let flag = false
      this.tableData.map(item => {
        if (!item.momlength) {
          flag = true
        }
      })
      //原料长度
      if (!this.formInline.momlength) {
        return this.$message({
          message: '原料长度未选择',
          type: 'warning'
        });
      }
      //下料数量
      if (!this.formInline.momnumber) {
        return this.$message({
          message: '下料数量未填写',
          type: 'warning'
        });
      }
      //下料数量不能大于库存数量
      if (this.formInline.momnumber > this.formInline.InventoryQuantity) {
        return this.$message({
          message: '下料数量不能大于库存数量',
          type: 'warning'
        });
      }

      if (this.tableData.length == 0) {
        return this.$message({
          message: '无切法数据',
          type: 'warning'
        });
      }
      if (flag) {
        return this.$message({
          message: '入料长度未填写',
          type: 'warning'
        });
      }
      //剩余长度不能为负数
      if (this.formInline.momstocklength < 0) {
        return this.$message({
          message: '剩余长度不能为负数',
          type: 'warning'
        });
      }
      if (this.formInline.momstocklength == 0) {
        this.formInline.momstockdemand = false
      }
      let obj = {
        mompljlbid: this.selectiondata.id,
        mommaterialquality: this.selectiondata.momby1,//材质
        momspecifications: this.selectiondata.momby2,//规格
        momlength: this.formInline.momlength,//原料长度
        momnumber: this.formInline.momnumber,//下料数量
        momstockdemand: this.formInline.momstockdemand ? 1 : 0,//是否余料
        momstocklength: this.formInline.momstocklength,//余料数
        kcid: this.formInline.kcid,
        momblademargin: this.formInline.momblademargin
      }
      //获取段数拼接数据
      let dxstring = []
      this.tableData.map(item => {
        for (var j = 0; j < item.bl; j++) {
          dxstring.push(item.momlength)
        }
      })
      if (this.formInline.momstocklength !== 0) {
        dxstring.push(this.formInline.momstocklength)

      }
      obj['mompipesection'] = dxstring.toString() + ','
      if (this.momlengthdisabled) {
        obj['id'] = this.selectrow.id
        this.editSaveQfData(obj)
      } else {
         this.comsave(obj)
      }

     
    },
    async editSaveQfData(obj) {
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/editSaveQfData', obj)
      console.log(res);
      if (res.code == 200) {
        this.$message({
          message: res.msg,
          type: 'success'

        });
        this.handleClose()
        this.$emit('search_click')
      } else {
        this.$message({
          message: res.msg,
          type: 'warning'
        });
      }
    },
    async comsave(obj) {
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/saveQfData', obj)
      console.log(res);
      if (res.code == 200) {
        this.$message({
          message: res.msg,
          type: 'success'

        });
        this.handleClose()
        this.$emit('search_click')
      } else {
        this.$message({
          message: res.msg,
          type: 'warning'
        });
      }
    },
    //修改原料长度带出库存
    getkc(value) {
      this.momlengthoptions.map(item => {
        if (item.kcid == value) {
          console.log(item.kcid);
          this.formInline.InventoryQuantity = item.momnumber
          this.formInline.kcid = item.kcid
          this.formInline.momlength = item.momlength


        }
      })
      if (this.momlengthdisabled) {
        this.formInline.InventoryQuantity += Number(this.formInline.momnumber)
      }
      this.getmomstocklength()

    },
    //获取原材料库存数据
    async getMaterialData() {
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findRawMaterialData', {
        momby1: this.selectiondata.momby1,
        momby2: this.selectiondata.momby2,
        id: this.selectiondata.id,
      })

      this.momlengthoptions = res.data
      console.log( this.momlengthoptions,this.formInline.kcid);
      this.getkc(this.formInline.kcid)
    },
    //生成切法
    showQF() {
      let flag = false
      this.tableData.map(item => {
        if (!item.momlength) {
          flag = true
        }
      })
      //原料长度
      if (!this.formInline.momlength) {
        return this.$message({
          message: '原料长度未选择',
          type: 'warning'
        });
      }
      //下料数量
      if (!this.formInline.momnumber) {
        return this.$message({
          message: '下料数量未填写',
          type: 'warning'
        });
      }
      //下料数量不能大于库存数量
      if (this.formInline.momnumber > this.formInline.InventoryQuantity) {
        return this.$message({
          message: '下料数量不能大于库存数量',
          type: 'warning'
        });
      }
      if (flag) {
        return this.$message({
          message: '入料长度未填写',
          type: 'warning'
        });
      }
      //剩余长度不能为负数
      if (this.formInline.momstocklength < 0) {
        return this.$message({
          message: '剩余长度不能为负数',
          type: 'warning'
        });
      }
      this.columns1 = [{ "label": "材质", "prop": 'momby1', "align": "center", "with": "200px" },
      { "label": "规格", "prop": "momby2", "align": "center", "with": "200px" },
      { "label": "长度", "prop": "momlength", "align": "center", "with": "200px" },
      { "label": "数量", "prop": "momnumber", "align": "center", "with": "200px" }]

      let dxobj = {
        momby1: this.selectiondata.momby1,
        momby2: this.selectiondata.momby2,
        momlength: this.formInline.momlength,
        momnumber: this.formInline.momnumber,
      }
      let dxstring = []
      this.tableData.map(item => {
        for (var j = 0; j < item.bl; j++) {
          dxstring.push(item.momlength)
        }
      })
      if (this.formInline.momstocklength !== 0) {
        dxstring.push(this.formInline.momstocklength)
      }
      dxstring.map((item, index) => {
        index = Number(index) + 1
        dxobj['d' + index] = item
        this.columns1.push({
          label: '第' + index + '段(mm)',
          prop: 'd' + index,
          align: "center"
        })
      })
      this.tableData1 = [{
        ...dxobj
      }]


    },
    //改变数据计算剩余长度
    getmomstocklength() {
      let sycd = 0
      let num = 0
      this.tableData.map(item => {
        sycd += item.momlength * item.bl
        num+=item.bl
      })
      console.log(this.formInline.momlength , sycd,num*Number(this.formInline.momblademargin) );
      this.formInline.momstocklength = this.formInline.momlength - sycd-num*Number(this.formInline.momblademargin)

    },
    //删除段
    deldata(row) {
      this.tableData = this.tableData.filter(item =>
        item.id !== row.id
      )
      this.getkc(this.formInline.momlength)
    },
    // 增加段
    adddata() {
      const uuid = require('uuid');
      const uniqueId = uuid.v4();
      this.tableData.push({ id: uniqueId, momlength: '', bl: '' })

    },
    //初始数据
    init() {
      this.innerVisible = true
      this.getMaterialData()//获取原材料长度
      this.getmomstocklength()//计算剩余长度

      this.adddata()
      this.adddata()
    },
    async editinit(row) {
      this.selectrow = row
      this.momlengthdisabled = true
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findQfDetailData', {
        id: row.id,
      })
      this.innerVisible = true
      this.getMaterialData()//获取原材料长度
      this.getmomstocklength()//计算剩余长度
      let mompipesection = res.data.mompipesection.split(',')
      if (res.data.momstockdemand == 1) {
        res.data.momstockdemand = true
        mompipesection.length = mompipesection.length - 1
      } else if (res.data.momstockdemand == 0) {

        res.data.momstockdemand = false
      }
console.log(res.data);
      this.formInline = { ...res.data }
      //汇总段数数组
      
      mompipesection.length = mompipesection.length - 1
      let newmompipesection = [...new Set(mompipesection)]
      newmompipesection.map(item => {
        let bl = 0
        mompipesection.forEach(i => {
          if (item == i) {
            bl++
          }
        })
        const uuid = require('uuid');
        const uniqueId = uuid.v4();
        this.tableData.push({
          momlength: item,
          bl,
          id: uniqueId
        })
      })


    },
    //加载数据
    search_click() { },
    //关闭弹框
    handleClose() {
      this.tableData = []
      this.tableData1 = []
      this.formInline = {
        momlength: '',//原料长度
        momstocklength: '',//剩余长度
        momnumber: '',//下料数，
        InventoryQuantity: '',//库存数量
        momblademargin:0
      },
        this.innerVisible = false
      this.momlengthdisabled = false
      // done();
    },

  }
};
</script>
<style scoped lang="less">
.minform {
  display: flex;
  flex-direction: column;

  .lineform {
    display: flex;
    justify-content: space-between;
    padding: 10px 0;
  }
}
</style>