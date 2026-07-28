<template>
  <div>
    <el-dialog title="拼法新增/修改" center @closed="handleClose" append-to-body :visible.sync="dialogVisible" width="60%"
      :before-close="handleClose">
      <div class="minform">

        <div class="lineform">
          <button class="btn  bgcolor" icon="el-icon-search" @click="adddata">添加段</button>
          <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" style="margin-left: 10px;"
            @click="SpellingTips('PF')">生成拼法</button>
        </div>
        <el-form :model="formInline" :rules="formInlinerules" size="small" ref="formInline">
          <el-row :gutter="20" class="lineform">
            <el-col :span="8">
              <el-form-item label="工 作 号" prop="momjobnumber" :rules="formInlinerules.momjobnumber">
                <el-select :disabled="momlengthdisabled" clearable @change="momjobnumberChange('noclear')"
                  @clear="clearEvent('gh')" width="100px" filterable v-model="formInline.momjobnumber">
                  <el-option v-for=" (item,index) in momjobnumberList" :key="item.momjobnumber+index" :label="item.momjobnumber"
                    :value="item.momjobnumber">
                  </el-option>
                </el-select>
              </el-form-item>

            </el-col>
            <el-col :span="8">
              <el-form-item prop="mompartsdrawingnumber" label="部件图号">
                <el-select :disabled="!formInline.momjobnumber || momlengthdisabled" @clear="clearEvent('bjth')" clearable
                  placeholder="先选择工号" filterable width="100px" @change="mompartsdrawingnumberChange('noclear')"
                  v-model="formInline.mompartsdrawingnumber">
                  <el-option v-for=" item in PartNumbeList" :key="item.id" :label="item.mompartsdrawingnumber"
                    :value="item.id">
                  </el-option>
                </el-select>
              </el-form-item>

            </el-col>
            <el-col :span="8">
              <el-form-item prop="momcomponentdrawingno" label="零件图号">
                <el-select :disabled="!formInline.mompartsdrawingnumber || momlengthdisabled" @clear="clearEvent('ljth')"
                  clearable filterable width="100px" placeholder="先选择部件图号" v-model="formInline.momcomponentdrawingno"
                  @change="queryComponentXlLength('noclear')">
                  <el-option v-for=" item in momcomponentdrawingnoList" :key="item.id" :label="item.momcomponentdrawingno"
                    :value="item.id">
                  </el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20" class="lineform">
            <el-col :span="8">
              <el-form-item prop="momblankinglength" label="下料长度">
                <el-select clearable filterable :disabled="!formInline.momcomponentdrawingno || momlengthdisabled"
                  @clear="clearEvent('xlcd')" width="100px" v-model="formInline.momblankinglength"
                  @change="momblankinglengthchange('noclear')" placeholder="先选择零件图号">
                  <el-option key="1" v-for=" item in ComponentXlLengthList" :key="item.momblankinglength"
                    :label="item.momblankinglength" :value="item.momblankinglength">
                  </el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item prop="xqs" label="需  求  数">

                <el-input clearable width="100px" placeholder="需 求 数" disabled v-model="formInline.xqs"
                  style="width: 200px" type="number" min="1"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item prop="currentnumber" label="下料数量">
                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable width="100px"
                  placeholder="下料数量" @clear="clearEvent('xlsl')" @change="currentnumberChange('noclear')"
                  v-model="formInline.currentnumber" style="width: 200px" type="number" min="1"></el-input>


              </el-form-item> <span style="color: red;">修改下料数量会清掉维护的段长（因库存变化导致）！</span>
            </el-col>
          </el-row>
        </el-form>
        <el-row>

          <VTable :isBorder="true" :columns="columns" :table-data="tableData">
            <template slot="mommaterialMomspecification" slot-scope="{row,index}">

              <el-select filterable width="100px" :disabled="!formInline.currentnumber" clearable :placeholder="!formInline.currentnumber?'填写下料数量':''"
                 v-model="row.mommaterialMomspecification" @change="materialMomspecificationChange(row,index)">
                <el-option v-for="item in materialMomspecificationList" :key="item.mommaterialMomspecification"
                  :label="item.mommaterialMomspecification" :value="item.mommaterialMomspecification">
                </el-option>
              </el-select>
            </template>
            <template slot="dx" slot-scope="{row}">
              <el-select  filterable width="100px" :disabled="!row.mommaterialMomspecification" 
                @change="getLengthDifference(row)"  clearable  :placeholder="!row.mommaterialMomspecification?'先选择材质规格':''" v-model="row.dx">
                <el-option v-for="item in row.currentnumberList" :key="item.kcid" :label="item.momlength"
                  :value="item.kcid">
                </el-option>
              </el-select>
            </template>
            <template slot="momorientation" slot-scope="{row,index}">
              <el-select :disabled="index !== 0 && index !== tableData.length - 1" width="100px" clearable
                placeholder="方向" @change="changemomorientation(row, index)" v-model="row.momorientation">
                <el-option key="1" label="1" value="1" v-for="item in momorientationoptions" :key="item.value"
                  :label="item.value" :value="item.value">
                </el-option>
              </el-select>
            </template>
            <template slot="momcuttinglength" slot-scope="{row}">
              <el-input :disabled="!row.dx"   @change="momcuttinglengthchange(row)" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" :max="row.dxname"  min="1"   v-model="row.momcuttinglength"
              style="width: 140px" type="number"></el-input>
            </template>
            <template slot="action" slot-scope="{row}">
              <button class="btn  ERRbgcolor"  icon="el-icon-search" @click="deldata(row)">删除</button>

            </template>
          </VTable>
        </el-row>
        <el-row>
          <el-col :span="8">
            <div style="padding-bottom: 10px;"> 刀 口 长度:<el-input @change="getcurrentnumberC" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"  :min="1" clearable  v-model="formInline.momblademargin"
              style="width: 140px" type="number"></el-input>mm
       </div>
            <div> 长  度  差：
              <el-input clearable width="100px" placeholder="长 度 差" v-model="formInline.currentnumberC" style="width: 140px"
                type="number" min="1" disabled></el-input>mm

            </div>
          </el-col>
        </el-row>
        <h5>拼法预览：</h5>
        <div>
          <VTable :isBorder="true" v-if="tableData1.length == 1" :columns="columns1" :table-data="tableData1">


          </VTable>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button class="btn  bgcolor" @click="SpellingTips('completeEvent')">完 成</el-button>
        <el-button class="btn  " @click="handleClose">取 消</el-button>

      </span>
    </el-dialog>
  </div>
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
      momorientationoptions: [
        { value: '上' },
        { value: '下' },
        { value: '左' },
        { value: '右' }
      ],//方向
      formInlinerules: {
        momjobnumber: [
          { required: true, message: '工号未选择', trigger: 'blur' },

        ],
        mompartsdrawingnumber: [{ required: true, message: '部件未选择', trigger: 'blur' }],
        momcomponentdrawingno: [{ required: true, message: '零件图号未选择', trigger: 'blur' }],
        momblankinglength: [{ required: true, message: '下料长度未选择', trigger: 'blur' }],
        currentnumber: [{ required: true, message: '原料数量不能为空', trigger: 'blur' }],
        xqs: [{ required: true, message: '需求数量不能为空', trigger: 'blur' }],
      },
      formInline: {momblademargin:'', momcomponentid: '', currentnumber: '', mompartsdrawingnumber: "", momjobnumber: '', xqs: '', currentnumberC: "", momcomponentdrawingno: '', momblankinglength: "" },
      activeName: 'first',//卡片展示标识
      tableData: [],//表格数据
      tableData1: [],//表格数据
      columns: [
        {
          label: "材质/规格",
          prop: "mommaterialMomspecification",
          align: "center",
          slot: 'mommaterialMomspecification',
          width: '300px'
        },
        {
          label: "段长",
          prop: "dx",
          align: "center",
          slot: 'dx'
        }, {
          label: "方向",
          prop: "momorientation",
          align: "center",
          slot: 'momorientation'

        }, {
          label: "切割长度",
          prop: "momcuttinglength",
          align: "center",
          slot:'momcuttinglength'

        }, {
          label: "操作",
          prop: "action",
          align: "center",
          slot: 'action'
        }
      ],//表格数据
      dialogVisible: false,//弹框显示
      columns1: [],
      momjobnumberList: [],//工号下拉框数据
      PartNumbeList: [],//部件下拉框数据
      momcomponentdrawingnoList: [],//零件下拉框数据
      ComponentXlLengthList: [],//下料长度下拉框数据
      currentnumberList: [],//长度下拉框数据
      materialMomspecificationList: [],//材质规格下拉框数据
      mommaterialMomspecification: '',//规格
      mommaterial: '',//规格
      momspecification: '',//规格
      momlengthdisabled: false
    };
  },
  methods: {
    momcuttinglengthchange(row) {
      if (row.momcuttinglength > row.dxname) {
        row.momcuttinglength=0
      }
     this.getcurrentnumberC()
    },
    async editinit(row) {
      this.dialogVisible = true
      this.selectrow = row
      this.momlengthdisabled = true
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findPfZbAndMxb', {
        id: row.id,
      })
      this.formInline.momjobnumber = res.data.momjobnumber
      this.formInline.mompartsdrawingnumber = res.data.mompartorderplanid
      this.formInline.momcomponentdrawingno = res.data.momcomponentid
      this.formInline.momblankinglength = res.data.momblankinglength
      this.formInline.currentnumber = res.data.momrootnumber
      await this.currentnumberChange('')
      await res.data.dgMomPtLxwlglljpfbmxList.map(item => {

        this.tableData.push({
          ...item,
          mommaterialMomspecification: item.mommaterial + '/' + item.momspecification,
          dx: item.momrawmaterialid,//段长赋值id
          momcuttinglength: item.momcuttinglength,//
        })

      })
      this.getdxlist()
      await this.getGH()//工号
      await this.momjobnumberChange('')//工号改变查询部件图号下拉数据
      await this.mompartsdrawingnumberChange('')//部件图号改变查询零件下拉数据
      await this.queryComponentXlLength('')//零件图号下拉改变
      
      await this.momblankinglengthchange('')//下料长度修改赋值规格材质
      this.formInline.xqs = this.formInline.xqs + res.data.momrootnumber
    await this.getLengthDifference('')

    },
    async getdxlist() {
      this.tableData.map(async (item,index) => {
          let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findPfRawMaterialData', {
            momby1: item.mommaterial,
            momby2: item.momspecification,
            id: this.selectiondata.id,
            currentnumber: this.formInline.currentnumber
          })
        item.currentnumberList = res.data
      this.$set(this.tableData, index, item)
      })
      
  
    },
    async completeEvent() {
      let mompartdrawingno = ''
      let mompartdrawingname = ''
      this.PartNumbeList.map(item => {
        if (item.id == this.formInline.mompartsdrawingnumber) {
          mompartdrawingno = item.mompartsdrawingnumber,
            mompartdrawingname = item.mompartsdrawingname
        }
      })
      let momcomponentdrawingno = ''
      this.momcomponentdrawingnoList.map(item => {
        if (item.id == this.formInline.momcomponentdrawingno) {
          momcomponentdrawingno = item.momcomponentdrawingno
        }
      })
      let obj = {
        momjobnumber: this.formInline.momjobnumber,
        momproductionorderid: this.formInline.mompartsdrawingnumber,
        momblademargin: this.formInline.momblademargin,
        mompartdrawingno: mompartdrawingno,
        mompartdrawingname: mompartdrawingname,
        momcomponentdrawingno: momcomponentdrawingno,
        momrootnumber: this.formInline.currentnumber,
        momblankinglength: this.formInline.momblankinglength,
        momcomponentid: this.formInline.momcomponentid,
        momlldid: this.formInline.momlldid,
        pljlbid: this.selectiondata.id,
        mommaterial: this.selectiondata.momby1,
        momspecification: this.selectiondata.momby2,
        dgMomPtLxwlglljpfbmxList: []

      }
      let arr = this.tableData.map((item, index) => {
        console.log(item.currentnumberList);
        item.currentnumberList.map((i, n) => {
          if (item.dx == i.kcid) {
            item.kcid = i.kcid
            item.dxname = i.momlength
            item.momissurplus = i.momissurplus
          }
        })
        return {
          momserialnumber: index + 1,
          mommaterial: item.mommaterial,
          momspecification: item.momspecification,
          momlength: item.dxname,
          momorientation: item.momorientation,
          kcid: item.kcid,
          momissurplus: item.momissurplus,
          momcuttinglength:item.momcuttinglength
        }
      })
      
      obj['dgMomPtLxwlglljpfbmxList'] = arr
      let api =''
      if (this.momlengthdisabled) {
        api = 'editSavePfData'
        obj['id'] =this.selectrow.id
      } else {
        api='insertSavePfData'
      }
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/'+api, {
        ...obj
      })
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
    //原料数量
    async currentnumberChange(noclear) {
      if (noclear == 'noclear') {
        this.clearEvent('xlsl')
      }

      if (!this.formInline.currentnumber) {
        return
      }
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findPfRawMaterialCzGg', {

        id: this.selectiondata.id,
        currentnumber: this.formInline.currentnumber
      })
      this.materialMomspecificationList = res.data.map(item => {
        return {
          mommaterial: item.mommaterial,
          momspecification: item.momspecification,
          mommaterialMomspecification: item.mommaterial + '/' + item.momspecification,
        }
      })


    },
    async materialMomspecificationChange(row,indexda) {
      row.dx = ''
      if (!row.mommaterialMomspecification) {
        return row.currentnumberList = []
      }
      this.materialMomspecificationList.map(async (item,index) => {
        if (item.mommaterialMomspecification == row.mommaterialMomspecification) {
          row.mommaterial = item.mommaterial
          row.momspecification = item.momspecification
          let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findPfRawMaterialData', {
            momby1: item.mommaterial,
            momby2: item.momspecification,
            id: this.selectiondata.id,
            currentnumber: this.formInline.currentnumber
          })
          this.tableData[indexda].currentnumberList = res.data
          this.$set(this.tableData, indexda, this.tableData[indexda])
      //  this.$set(this.tableData, [index].currentnumberList, res.data)
         
        }
      })
     
    },
    //数据删掉将联动的全部删掉
    clearEvent(flagobjct) {
      if (flagobjct == 'gh') {
        this.formInline.mompartsdrawingnumber = "",
          this.formInline.momcomponentdrawingno = "",
          this.formInline.momblankinglength = "",
          this.formInline.xqs = ""

      } else if (flagobjct == 'bjth') {
        this.formInline.momcomponentdrawingno = "",
          this.formInline.momblankinglength = "",
          this.formInline.xqs = ""
      } else if (flagobjct == 'ljth') {
        this.formInline.momblankinglength = "",
          this.formInline.xqs = ""
      } else if (flagobjct == 'xlcd') {
        this.formInline.xqs = ""
      }
      if (flagobjct == 'xlsl') {
        this.mommaterialMomspecification = ''
        this.momspecification = ''
        this.mommaterial = ''

        this.tableData.map(item => {
          item.mommaterialMomspecification = ''
          item.dx = ''
          item.currentnumberList = []
        })

      }
      this.getLengthDifference('')
    },
    //下料长度修改赋值规格材质
    async momblankinglengthchange() {
      this.ComponentXlLengthList.map(item => {
        if (item.momblankinglength == this.formInline.momblankinglength) {
          // this.mommaterial = item.mommaterial
          // this.momspecification = item.momspecification
          // this.mommaterialMomspecification = item.mommaterial + '/' + item.momspecification
          this.formInline.xqs = item.momdesignnumber - item.momlayoutednumber
          this.formInline.momlldid = item.id
        }
      })
      // this.tableData.map(item => {
      //   item.mommaterial = this.mommaterial
      //   item.momspecification = this.momspecification
      //   item.mommaterialMomspecification = this.mommaterialMomspecification

      // })

      this.getLengthDifference()
    },
    //查询部件号
    async momjobnumberChange(noclear) {
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/queryPartNumber', {
        momproductionorderid: this.selectiondata.momproductionorderid,
        momjobnumber: this.formInline.momjobnumber

      })
      this.PartNumbeList = res.data
      if (noclear == 'noclear') {
        this.clearEvent('gh')
      }
    },
    //查询零件图号
    async mompartsdrawingnumberChange(noclear) {

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/queryComponentNumber', {
        momproductionorderid: this.formInline.mompartsdrawingnumber,
        id: this.selectiondata.id,

      })
      this.momcomponentdrawingnoList = res.data
      if (noclear == 'noclear') {
        this.clearEvent('bjth')
      }
    },
    //查询下料长度
    async queryComponentXlLength(noclear) {
      let momcomponentdrawingno = ''
      let momcomponentid = ''
      this.momcomponentdrawingnoList.map(item => {
        if (item.id == this.formInline.momcomponentdrawingno) {
          momcomponentdrawingno = item.momcomponentdrawingno
          momcomponentid = item.id
          this.formInline.momcomponentid = item.id
        }
      })
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/queryComponentXlLength', {
        momproductionorderid: this.formInline.mompartsdrawingnumber,
        id: this.selectiondata.id,
        momcomponentdrawingno: momcomponentdrawingno,
        momcomponentid: momcomponentid,

      })
      this.ComponentXlLengthList = res.data
      if (noclear == 'noclear') {
        this.clearEvent('ljth')
      }
    },
    //表格段长改变计算出长度差
    getLengthDifference(row) {
      this.tableData.map((item, index) => {
        item.currentnumberList.map((i, n) => {
          if (item.dx == i.kcid) {
            item.kcid = i.kcid
            item.dxname = i.momlength
           
            item.momissurplus = i.momissurplus
            if(row){if (row.id==item.id) {
               item.momcuttinglength = i.momlength
            }}
            
          } else if (!item.dx) {
            item.kcid = ''
            item.dxname = ''
            item.momissurplus = ''
            if (row) {
               if (row.id==item.id) {
               item.momcuttinglength = ''
            }
            }
           
          }
        })
        })
     
     this.getcurrentnumberC()
    },
    getcurrentnumberC() {
      let alldx = 0
      let qfnum=0
      this.tableData.map(item => {
        if (item.momcuttinglength) {
          alldx += Number(item.momcuttinglength)
          // if (item.momcuttinglength != item.dxname) {
          //   qfnum++
          // }
        }
        
      })
      //计算判断是否会有切法,有切法就要减去刀口损耗-qfnum*this.formInline.momblademargin

      this.formInline.currentnumberC = alldx - this.formInline.momblankinglength
    },
    //校验
    SpellingTips(type) {
      this.$refs['formInline'].validate((valid) => {
        if (valid) {
          if (this.formInline.xqs < this.formInline.currentnumber) {
            return this.$message({
              message: '原料数量不能大于需求数量',
              type: 'warning'
            });
          }
          let flag = true
          this.tableData.map((item, index) => {
            if (!item.mommaterialMomspecification) {
              flag = false
            }

            if (index == 0 || index == this.tableData.length - 1) {
              if (!item.momorientation) {
                flag = false
              }

            }
            if (!item.dx) {
              flag = false
            }
            if (!item.momcuttinglength||item.momcuttinglength==0) {
              flag = false
            }
          })
          const newListLength = new Set(this.tableData.map(item => item.dx)).size;
          const listLength = this.tableData.length;
          if (listLength > newListLength) {
            return this.$message({
              message: '段长填写有误',
              type: 'warning'
            });
          }
          if (!flag) {
            return this.$message({
              message: '拼法数据未填写完整',
              type: 'warning'
            });
          }
          if (this.formInline.currentnumberC < 0) {
            this.$confirm(`长度偏差${this.formInline.currentnumberC} mm，是否继续`)
              .then(_ => {
                if (type == 'completeEvent') {
                  this.completeEvent()
                } else {
                  this.showPF()
                }

              })
              .catch(_ => {

              });
          } else {
            if (type == 'completeEvent') {
              this.completeEvent()
            } else {
              this.showPF()
            }

          }
        } else {
          return false;
        }
      });

    },

    showPF() {

      this.columns1 = [{ label: "工号", prop: 'momjobnumber', align: "center", with: "300px" },
      { label: "部件图号", prop: "mompartsdrawingnumber", align: "center", with: "300px" },
      { label: "零件图号", prop: "momcomponentdrawingno", align: "center", with: "300px" },
      { label: "长度", prop: "momblankinglength", align: "center", with: "100px" },
      { label: "数量", prop: "currentnumber", align: "center", with: "100px" }]
      let mompartsdrawingnumber = ''
      this.PartNumbeList.map(item => {
        if (item.id == this.formInline.mompartsdrawingnumber) {
          mompartsdrawingnumber = item.mompartsdrawingnumber
        }
      })
      let momcomponentdrawingno = ''
      this.momcomponentdrawingnoList.map(item => {

        if (item.id == this.formInline.momcomponentdrawingno) {
          momcomponentdrawingno = item.momcomponentdrawingno
        }
      })
      let dxobj = {
        momjobnumber: this.formInline.momjobnumber,
        mompartsdrawingnumber: mompartsdrawingnumber,
        momcomponentdrawingno: momcomponentdrawingno,
        momblankinglength: this.formInline.momblankinglength,
        currentnumber: this.formInline.currentnumber,
      }
      let dxstring = []
      this.tableData.map(item => {
        dxstring.push({
          mommaterialMomspecification: item.mommaterialMomspecification,
          momspecification: item.momspecification,
          mommaterial: item.mommaterial,
          momorientation: item.momorientation,
          ds: item.dxname
        })

      })
      dxstring.map((item, index) => {
        console.log(item);
        index = Number(index) + 1
        dxobj['d' + index] = item.ds
        dxobj['czgg' + index] = item.mommaterialMomspecification
        dxobj['momorientation' + index] = item.momorientation
        this.columns1.push({
          label: '第' + index + '段(mm)',
          prop: 'd' + index,
          align: "center",
          width: '100px'
        })
        this.columns1.push({
          label: '材质/规格' + index,
          prop: 'czgg' + index,
          align: "center",
          width: '100px'
        }),
          this.columns1.push({
            label: '方向' + index,
            prop: 'momorientation' + index,
            align: "center",
            width: '100px'
          })
      })
      console.log(this.tableData1,  this.tableData);
      this.tableData1 = [{
        ...dxobj
      }]
    },
    //方向输入框改变
    changemomorientation(row, index) {
      if (this.tableData.length <= 1) {
        return
      }
      if (index == 0) {
        if (row.momorientation == '上') {
          this.tableData[this.tableData.length - 1].momorientation = '下'
        } else if (row.momorientation == '下') {
          this.tableData[this.tableData.length - 1].momorientation = '上'
        } else if (row.momorientation == '左') {
          this.tableData[this.tableData.length - 1].momorientation = '右'
        } else if (row.momorientation == '右') {
          this.tableData[this.tableData.length - 1].momorientation = '左'
        }
      } else if (index == this.tableData.length - 1) {
        if (row.momorientation == '上') {
          this.tableData[0].momorientation = '下'
        } else if (row.momorientation == '下') {
          this.tableData[0].momorientation = '上'
        } else if (row.momorientation == '左') {
          this.tableData[0].momorientation = '右'
        } else if (row.momorientation == '右') {
          this.tableData[0].momorientation = '左'
        }
      }
    },
    //删除段
    deldata(row) {
      this.tableData = this.tableData.filter(item =>
        item.id !== row.id
      )
      this.getLengthDifference()
    },
    // 增加段
    adddata() {
      const uuid = require('uuid');
      const uniqueId = uuid.v4();
      this.tableData.forEach(item => {
        item.momorientation = ''
      })
      this.tableData.push({
        id: uniqueId,
        mommaterialMomspecification: this.mommaterialMomspecification,
        momspecification: this.momspecification,
        mommaterial: this.mommaterial,
        dx: '', momorientation: '',momcuttinglength:0,
        currentnumberList: []
      })
      //添加数据到倒数第二条
      // this.tableData.splice(this.tableData.length - 1, 0,{ id: uniqueId, mommaterial: this.mommaterial, dx: '', momorientation: '' } )
    },
    //打开弹框
    init() {
      this.dialogVisible = true
      this.adddata()
      this.adddata()
      this.getGH()
    },

    //获取工号下拉数据
    async getGH() {
      // 
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/queryJobNumber', {
        momproductionorderid: this.selectiondata.momproductionorderid

      })
      this.momjobnumberList = res.data
    },
    //加载数据
    search_click() { },
    //关闭弹框
    handleClose() {
      this.formInline = { currentnumber: '', mompartsdrawingnumber: "", momjobnumber: '', xqs: '', currentnumberC: "", momcomponentdrawingno: '', momblankinglength: "" },
        this.mommaterial = ''
      this.mommaterialMomspecification = ''
      this.momspecification = ''
      this.tableData = []
      this.tableData1 = []
      this.dialogVisible = false
      this.momlengthdisabled = false
    },

  }
};
</script>
<style scoped lang="less">
.minform {
  display: flex;
  flex-direction: column;

  .lineform {
    padding: 10px 0;
  }
}
</style>