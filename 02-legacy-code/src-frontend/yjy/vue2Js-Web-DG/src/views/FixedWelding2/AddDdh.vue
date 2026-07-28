<template>
  <el-dialog
    top="10px"
    title="固定焊计划新增"
    center
    :visible.sync="dialogVisible"
    width="95%"
    :before-close="handleClose"
  >
    <div v-loading="loading">
      <div class="fx">
        <div class="fx" style="align-items: baseline">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h4>固定焊计划</h4>
        </div>
        <div class="fx" style="padding-left: 10px;">
              <div >工作号：
                <el-input clearable placeholder="工作号" style="width: 140px" @keyup.enter.native="searchdata"
                  v-model="previewdata.jobnumber"></el-input>
              </div>
              <div>部件图号：
                <el-input clearable placeholder="部件图号" style="width: 140px" @keyup.enter.native="searchdata"
                  v-model="previewdata.partsdrawingnumber"></el-input>
              </div>
              <div>计划年度：
                <el-date-picker style="width:120px" v-model="previewdata.searchyear" @change="searchdata" type="year"  placeholder="年度">
              </el-date-picker>
              </div>
              <!-- filterable -->
              <div>计划月度： 
                <el-select style="width:120px" v-model="previewdata.searchmonth" @change="searchdata"  clearable size="mini" placeholder="月度">
                  <el-option  v-for="(item,index) in monthArr" :key="index" :label="item.month" :value="item.id"></el-option>
                </el-select>
              </div>
             <div> <el-button class="btn bgcolor" style="margin-left: 10px;" @click="searchdata" >查询</el-button></div>
        </div>
      </div>
      <VTable
        :height="'35vh'"
        :isBorder="true"
        isType="selection"
        :loading="loading"
        :columns="columns"
        :table-data="tableDatazd"
        @selection-change="handleSelectionChange"
      >
      <template slot="redeliverystatus" slot-scope="{ row }">
              <el-tag type="danger" v-if="row.redeliverystatus==0" effect="dark">未调整</el-tag>
              <el-tag type="success" v-if="row.redeliverystatus==1" effect="dark">已调整</el-tag>
      </template>
        <template slot="momdjhnumber" slot-scope="{ row }">
          <el-input
            v-model="row.momdjhnumber"
            disabled
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            type="number"
            min="1"
            label="对接焊口数"
          ></el-input>
        </template>
        <template slot="momjhfnumber" slot-scope="{ row }">
          <el-input
            v-model="row.momjhfnumber"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            type="number"
            min="1"
            label="角焊缝焊口数"
          ></el-input>
        </template>
        <template slot="momlong" slot-scope="{ row }">
          <el-input v-model="row.momlong" type="number" clearable></el-input>
        </template>
        <template slot="momwidth" slot-scope="{ row }">
          <el-input v-model="row.momwidth" type="number" clearable></el-input>
        </template>
        <template slot="momheight" slot-scope="{ row }">
          <el-input v-model="row.momheight"  type="number" clearable></el-input>
        </template>
        <template slot="remark" slot-scope="{ row }">
          <el-input v-model="row.remark" clearable></el-input>
        </template>
        <template slot="dispatchtype" slot-scope="{ row }">
          <span v-if="row.dispatchtype == 6">工段计划自动生成</span>
        </template>
        <template slot="apscurrentnum" slot-scope="{ row }">
          <span>{{ formatezhf(row) }}</span>
        </template>
        <template slot="djs" slot-scope="{ row }">
          <span>{{ formatedjh(row) }}</span>
        </template>
      </VTable>
      <div class="fx-b-c">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>固定焊计划新增</h4>
        </div>
        <div>   <button
          class="btn bgcolor"
          style="margin-right: 10px"
          v-preventReClick
          icon="el-icon-search"
          @click="addgdhData"
        >
          新增
        </button></div>
      </div>
      <VTable
        :height="'35vh'"
        :isBorder="true"
        :loading="loading"
        :columns="columns1"
        :table-data="tableData"
      >
      <template slot="momdjhnumber" slot-scope="{ row }">
          <el-input style="width: 98%"
            v-model="row.momdjhnumber"
            @change="apscurrentnumchange(row)"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            type="number"
            min="1"
            label="对接焊口数"
          ></el-input>
        </template>
        <!--  @change="apscurrentnumchange(row)" -->
        <template slot="momjhfnumber" slot-scope="{ row }">
          <el-input style="width: 98%"
            v-model="row.momjhfnumber"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            type="number"
            min="1"
            label="角焊缝焊口数"
          ></el-input>
        </template>
        <template slot="momlong" slot-scope="{ row }">
          <el-input style="width: 98%" v-model="row.momlong" type="number" clearable></el-input>
        </template>
        <template slot="momwidth" slot-scope="{ row }">
          <el-input style="width: 98%" v-model="row.momwidth" type="number" clearable></el-input>
        </template>
        <template slot="momheight" slot-scope="{ row }">
          <el-input style="width: 98%" v-model="row.momheight"  type="number" clearable></el-input>
        </template>
        <template slot="mrl"  slot-scope="{ row, index }">
        <el-input 
                clearable
                placeholder="材质"
                style="width: 98%"
                v-model="row.mrl"
              ></el-input>
        </template>
        <template slot="diameter" slot-scope="{ row, index }">
        <el-input
                clearable
                placeholder="外径"
                style="width: 98%"
                v-model="row.diameter"
              ></el-input>
        </template>
        <template slot="wallthick" slot-scope="{ row, index }">
        <el-input
                clearable
                placeholder="壁厚"
                style="width: 98%"
                v-model="row.wallthick"
              ></el-input>
        </template>
        <template slot="jobnumber" slot-scope="{ row, index }">
          <el-select style="width: 98%"
            clearable
            remote
            reserve-keyword
            placeholder="请输入关键词"
            :remote-method="getGH"
            filterable
            v-model="row.jobnumber"
            @change="GHChange(row, index)"
          >
            <el-option
              v-for="(item, indekey) in jobnumberList"
              :key="indekey + 'dd'"
              :label="item.jobnumber"
              :value="item.jobnumber"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="partsdrawingnumber" slot-scope="{ row, index }">
          <el-select v-loading="row.selectloading"
            clearable style="width: 98%"
            placeholder="先选择工号"
            filterable
            v-model="row.partsdrawingnumber"
            @clear="handleClearPartDrawing(row, index)"
            @change="BJTHChange(row, index)"
          >
            <el-option
              v-for="item in row.partsdrawingnumberList"
              :key="item.id"
              :label="item.partsdrawingnumber"
              :value="item.partsdrawingnumber"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="componentgid" slot-scope="{ row, index }">
          <el-select  placeholder="零件图号" style="width: 98%"
            filterable  v-model="row.componentgid"  @change="Partdrawingnumberchange(row)" >
            <el-option
              v-for="item in row.Partdrawingnumberdata"
              :key="item.id"
              :label="item.componentdrawingnumber"
              :value="item.id"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="action" slot-scope="{ row }">
          <button
            class="btn ERRbgcolor"
            icon="el-icon-search"
            @click="deldata(row)"
          >
            删除
          </button>
        </template>
        <template slot="dispatchtype" slot-scope="{ row }">
          <span v-if="row.dispatchtype == 5">固定焊手动生成</span>
        </template>
        <template slot="apscurrentnum" slot-scope="{ row }">
          <span>{{ formatezhf(row) }}</span>
        </template>
        <template slot="djs" slot-scope="{ row }">
          <span>{{ formatedjh(row) }}</span>
        </template>
        <template slot="remark" slot-scope="{ row }">
          <el-input v-model="row.remark" clearable></el-input>
        </template>
      </VTable>
    </div>
    <span slot="footer" class="dialog-footer">
      <el-button class="btn" @click="handleClose">取 消</el-button>
      <el-button class="btn bgcolor" @click="saveclick" :loading="loading">提 交</el-button>
    </span>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  components: {
    VTable,
  },
  data() {
    return {
      dialogVisible: false,
      loading: false,
      jobnumberList: [],
      monthArr:[],
      tableDatazd: [{ apscurrentnum: 101 }],
      columns: [
        
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
          width:'180px'
        },{
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
        },
        {
          label: "项目计划时间",
          prop: "momprojectplan",
          width:'150px',
          align: "center",
        },
        {
          label: "焊口是否调整",
          slot: "redeliverystatus",
          width:'110px',
          align: "center",
        },
        {
          label: " 新增焊口数",
          prop: "addweldsnumbe",
          width:'100px',
          align: "center",
        },
        {
          label: "倒角数",
          prop: "djs",
          align: "center",
          width: "150px",
          slot:'djs'
        },
        {
          label: "对接焊口数",
          prop: "momdjhnumber",
          align: "center",
          width: "130px",
          slot: "momdjhnumber",
        },
        {
          label: "角焊缝焊口数",
          prop: "momjhfnumber",
          align: "center",
          width: "130px",
          slot: "momjhfnumber",
        },
        {
          label: "长",
          prop: "momlong",
          align: "center",
          slot:"momlong",
          width:'100px'
        },
        {
          label: "宽",
          prop: "momwidth",
          align: "center",
          slot:"momwidth",
          width:'100px'
        },
        {
          label: "高",
          prop: "momheight",
          align: "center",
          slot:"momheight",
          width:'100px'
        },
        {
          label: "总焊口数",
          prop: "apscurrentnum",
          align: "center",
          width: "150px",
          slot:'apscurrentnum'
        },
        {
          label: "生成方式",
          prop: "dispatchtype",
          align: "center",
          width: "140px",
          slot:"dispatchtype"
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
          slot:"remark",
          width:'150px'
        },
      ], //表格头
      columns1: [
      
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
           width:'150px',
          slot: "jobnumber",
        },
        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
          width:'150px',
          slot: "partsdrawingnumber",
        },  {
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
           width:'120px',
        },
        {
          label: "项目计划时间",
          prop: "momprojectplan",
          align: "center",
           width:'120px',
        },
        {
          label: "零件图号",
          prop: "componentgid",
          align: "center",
          width: "150px",
          slot:'componentgid'
        },
        {
          label: "总焊口数",
          prop: "apscurrentnum",
          align: "center",
          width: "120px",
          slot:'apscurrentnum'
        },
        {
          label: "对接焊口数",
          prop: "momdjhnumber",
          align: "center",
          width: "130px",
          slot: "momdjhnumber",
        },
        {
          label: "角焊缝焊口数",
          prop: "momjhfnumber",
          align: "center",
          width: "130px",
          slot: "momjhfnumber",
        },
        {
          label: "长",
          prop: "momlong",
          align: "center",
          slot:"momlong",
          width:'100px'
        },
        {
          label: "宽",
          prop: "momwidth",
          align: "center",
          slot:"momwidth",
          width:'100px'
        },
        {
          label: "高",
          prop: "momheight",
          align: "center",
          slot:"momheight",
          width:'100px'
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
          slot:"remark",
          width:'150px'
        },
        {
          label: "材质",
          prop: "mrl",
          align: "center",
          width: "140px",
          slot:'mrl'
        },
        {
          label: "外径",
          prop: "diameter",
          align: "center",
          width: "140px",
          slot:'diameter'
        },
        {
          label: "壁厚",
          prop: "wallthick",
          align: "center",
          width: "140px",
          slot:'wallthick'
        },
        {
          label: "倒角数",
          prop: "djs",
          align: "center",
          width: "120px",
          slot:'djs'
        },
       
       
        {
          label: "生成方式",
          prop: "dispatchtype",
          align: "center",
          width: "140px",
          slot:"dispatchtype"
        },
      
        {
          label: "操作",
          align: "center",
          fixed: "right",
          slot: "action",
        },
      ], //表格头
      tableData: [],
      Selectdata: [],
      previewdata:{
        jobnumber:'',
        partsdrawingnumber:'',
        searchyear:'',
        searchmonth:'',
      },
    };
  },
  watch: {},
  methods: {
    // 清空部件图号
    handleClearPartDrawing(row, index) {
      row.partsdrawingnumber = ''
      row.Partdrawingnumberdata = []
      row.componentgid = ''
      row.momprojectname = ''
      row.momprojectplan = ''
      row.partorderplanid = ''
    },
    // 选择零件图号事件
    Partdrawingnumberchange(row) {
      // 1. 如果没选，直接清空并返回
      if (!row.componentgid) {
        row.componentgidname = ''
        return
      }
      // 2. 🔥 核心：判断 tableData 里是否已经存在 相同的 componentgid
      const isExist = this.tableData.some(item => {
        // 排除自己，只判断其他行
        return item !== row && item.componentgid === row.componentgid
      })

      // 3. 如果重复 → 清空当前选择 + 提示
      if (isExist) {
        this.$message.error('该零件图号已选择，不允许重复选择！')
        row.componentgid = '' // 清空选中值
        row.componentgidname = '' // 清空名称
        return
      }
      // 4. 不重复 → 正常赋值显示名称
      row.Partdrawingnumberdata.forEach(item => {
        if (item.id == row.componentgid) {
          row.componentgidname = item.componentdrawingnumber
        }
      })
    },
    // 根据工号 部件图号 零件图号 获取焊口数
    async getNumberofweldjoints(row) { 
      let res = await this.$post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryTotalButtWelds",{
        jobnumber:row.jobnumber,
        partsdrawingnumber:row.partsdrawingnumber,
        componentdrawingnumber:row.componentgidname,
      });
      let nums=row.momdjhnumber?Number(row.momdjhnumber):0
      if(res.code==200){
        row.totalButtWelds=res.data.totalbuttwelds?Number(res.data.totalbuttwelds)+nums:nums
      }else{
        row.totalButtWelds=nums
      }
    },
      // 获取所有月份  当前年 月
      get_month(){
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      // let currentYear = data.getFullYear();
      this.previewdata.searchyear=data.getTime()
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      // this.previewdata.searchmonth=currentMonth
      data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
      for (var i = 0; i < 12; i++) {
        data.setMonth(data.getMonth()- 1); //每次循环一次 月份值减1
        var m = data.getMonth() + 1;
        m = m;
        dataArr.push(m);
      }
      // 根据月份排序
      dataArr.sort((a, b) => {
         return a - b;
        });
      // 在月份后面拼接 月
      let monthArr=[]
      dataArr.forEach(item=>{ 
        monthArr.push({
          id:item,
          month:item+'月'
        })
      })
      this.monthArr=monthArr
    },
    //删除段
    deldata(row) {
      this.tableData = this.tableData.filter((item) => item.id !== row.id);
    },
    formatezhf(row) {
     let m=0
     m= row.apscurrentnum=Number(row.momdjhnumber ? row.momdjhnumber : 0)+ Number(row.momjhfnumber ? row.momjhfnumber : 0)

     return m
    },
    formatedjh(row) {
     let m=0
    //  + Number(row.momjhfnumber ? row.momjhfnumber : 0)
     m=( Number(row.momdjhnumber ? row.momdjhnumber : 0)) * 2
     return m
    },
    // 请求吕霞的接口 生成任务
    async generateButtwelds(data) { 
      let datas=data.map(item=>{
        return {
          momPartOrderPlanId:item.partorderplanid,
          momComponentDrawingNo:item.componentgidname,
          totalButtWelds:item.totalButtWelds,
        }
      })
      let res = await this.$post("/api/dgmompt/dgmomgl/v1.0/Material/updateAndGenerateButtwelds",datas );
    },
   async saveclick() {
    // if(this.tableData.length==0){
    //   this.$message({message:'请添加数据后再提交！',type: 'error'}); return
    // }
      //校验
      let flag=''
       this.tableData.map(item=>{
          if(!(item.momjhfnumber||item.momdjhnumber)){//判断是否有一个必填
          flag='手动生成数据对接焊，角焊缝必填一个'
          }if(!item.partsdrawingnumber){
            flag='手动生成部件图号必填'
          } if(!item.jobnumber){
            flag='手动生成工号必填'
          }
        })
    this.Selectdata.map(item=>{
        if(!(item.momjhfnumber||item.momdjhnumber)){//判断是否有一个必填
        flag='自动生成数据对接焊，角焊缝必填一个'
        }
    })
    let momdjhnumberlist=[]
    for (let index = 0; index < this.tableData.length; index++) {
      let item = this.tableData[index];
      //  if(!item.componentgid){
      //       this.$message({message:'请选择第'+(index+1)+'行零件图号',type: 'error'}); return
      //   }
        if(item.momjhfnumber){
          
          if(!item.momlong||!item.momwidth||!item.momheight){
            this.$message({message:'长，宽，高，请填写完整', type: 'error'}); return
          }
          if (!item.momlong<0 || !item.momwidth<0 || !item.momheight<0) {
            this.$message({ message: '长，宽，高，不能小于0', type: 'error' }); return
          }
        }
        if(!item.momjhfnumber){
          if(item.momlong||item.momwidth||item.momheight){
            this.$message({message:'角焊缝焊口数未填，长，宽，高，不需要填写',type: 'error'}); return
          }
        }
        if(item.momdjhnumber>0){
          momdjhnumberlist.push(item)
        }
    }
      if (flag) {
                return this.$message({ message: flag, type:'error'});
      }
      let data=[]
      data=this.Selectdata.concat(this.tableData)
      this.$Loading.service();
      let res = await this.$post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/saveWeldingTask",data );
      let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                });
                if(momdjhnumberlist.length){
                  // this.generateButtwelds(momdjhnumberlist)
                }
                
                this.handleClose()
                this.$emit('search_click')
            } else {
                this.$message({
                    message: res.msg,
                    type: 'error'
                });
            }
    },
    apscurrentnumchange1(row, type) {
      row.apscurrentnum=Number(row.momdjhnumber ? row.momdjhnumber : 0)+ Number(row.momjhfnumber ? row.momjhfnumber : 0)
      row.djs = row.apscurrentnum * 2;
      
    },
    apscurrentnumchange(row) {
      row.apscurrentnum =
        Number(row.momjhfnumber ? row.momjhfnumber : 0) + Number(row.momdjhnumber ? row.momdjhnumber : 0);
      row.djs = row.apscurrentnum * 2;
      if(row.momdjhnumber){
           this.getNumberofweldjoints(row)
      }else{
           row.totalButtWelds=0
      }
    },

    async BJTHChange(row, index) {
      row["selectloading"] = true;
      row.componentdrawingnumberList = [];
      row.componentdrawingnumber = "";
      row.momprojectplan = "";
      row.momprojectname = "";
      if (!row.partsdrawingnumber) {
        return (row["selectloading"] = false);
      }
      let data = row.partsdrawingnumberList.filter((item) => {
        return item.partsdrawingnumber == row.partsdrawingnumber;
      });
      row.componentgid=''
      row.partorderplanid=data[0].partorderplanid
      row.momprojectname=data[0].momprojectname
      row.momprojectplan=data[0].momprojectplan
      var indexs = this.tableData[index].partsdrawingnumberList.findIndex(function(item) {
        return item.partsdrawingnumber === row.partsdrawingnumber;
    });
      let res = await this.$post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryComponentNumber",{ssbjid: row.partsdrawingnumberList[indexs].ssbjid});
      this.tableData[index].Partdrawingnumberdata = res.data;
       
      this.$set(this.tableData, index, this.tableData[index]);
      row["selectloading"] = false;
    },
    uniqueById(array) {
        const map = new Map();
        return array.filter(obj => !map.has(obj.partsdrawingnumber) && map.set(obj.partsdrawingnumber, 1));
    },
    //根据工号查询部件图号和其他信息
    async GHChange(row, index) {
      row.partsdrawingnumberList = []; //清空部件图号下拉
      row.Partdrawingnumberdata=[]
      row.partsdrawingnumber = ""; //清空部件图号内容
      row.momprojectplan = "";
      row.momprojectname = "";
       row.componentgid=''
      let res = await this.$post(
        "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryPartNumber",
        {
          jobnumber: row.jobnumber,
        }
      );
      const uniqueArray = this.uniqueById(res.data);
      this.tableData[index].partsdrawingnumberList = uniqueArray;
      this.$set(this.tableData, index, this.tableData[index]);
    },
 
    //获取工号
    async getGH(e) {
        let jobnumber=e?e:''
        let res = await this.$post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryJobNumber",{jobnumber:jobnumber});
        this.jobnumberList = res.data;
    },
    async searchdata(){
      this.loading=true
      let datas={
        jobnumber:this.previewdata.jobnumber,
        partsdrawingnumber:this.previewdata.partsdrawingnumber,
        searchyear:this.previewdata.searchyear,
        searchmonth:this.previewdata.searchmonth+'',
      }
      if(datas.searchyear){
        var data = new Date(datas.searchyear);
        datas.searchyear = data.getFullYear()+'';
      }
       let res = await this.$post("api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findGdPlanList",datas);
      this.tableDatazd=res.data
         this.loading=false
    },
    async init() {
      this.get_month()
      this.dialogVisible = true;
      this.loading=true
      let datas={
        jobnumber:this.previewdata.jobnumber,
        partsdrawingnumber:this.previewdata.partsdrawingnumber,
        searchyear:this.previewdata.searchyear,
        searchmonth:this.previewdata.searchmonth+'',
      }
      if(datas.searchyear){
        var data = new Date(datas.searchyear);
        datas.searchyear = data.getFullYear()+'';
      }
       let res = await this.$post("api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findGdPlanList",datas);
      this.tableDatazd=res.data
     await this.getGH();
         this.loading=false
    },
    async addgdhData() {
      //生成id为删除做识别
      const uuid = require("uuid");
      const uniqueId = uuid.v4();
      this.tableData.push({ id: uniqueId, dispatchtype: 5 ,componentgid:''});
    },
    handleClose() {
      this.tableData = [];
      this.dialogVisible = false;
    }, // 获取选中的ids
    handleSelectionChange(e) {
      this.Selectdata = e;
    },
  },
};

</script>
<style scoped> 
::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px ;
}
</style>
