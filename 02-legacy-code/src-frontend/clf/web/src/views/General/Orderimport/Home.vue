<template>
    <div class="home fx-col" style="height: 100vh;" v-loading="loading" element-loading-text="加载中...">
      <div id="page-main" class="main-table fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>订单导入</h4>
          </div>
          <div class="fx fx-group">
            <el-button size="small" v-if="import_Data.length>0" @click="get_submit_List" :disabled="disabled">提交数据</el-button>
             <div style="position: relative;margin-right: 10px;">
              <el-upload
                      action
                      :limit="1"
                      :show-file-list="false"
                      :http-request="getExcelyuancail"
                      :file-list="fileListyuancail">
                      <el-button size="small">点击上传</el-button>
                </el-upload>
              </div>
              <el-button size="small" @click="download">模版下载</el-button>
              <el-button size="small" @click="deletedata" :disabled="selectlist.length>0?false:true">删除</el-button>
          </div>
        </div>
        <!-- 表格主体-->
        <div class="table-body fx-fill">
          <el-table :data="import_Data"  :header-cell-style="tableHeaderColor" :border="true" :height="tableHeight" ref="multipleTable" @filter-change="filterChange"  @row-click="handleRowClick" 
          @selection-change="(e) => handleSelectionChange(e)">
            <el-table-column align="center" type="selection" width="45"></el-table-column>
            <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
            <el-table-column align="center" label="工号" prop="jobNumber" resizable></el-table-column>
            <el-table-column align="center" label="项目名称" width="150px" prop="projectName" resizable></el-table-column>
            <el-table-column align="center" label="部件图号" prop="partsDrawingNumber" resizable></el-table-column>
            <!-- <el-table-column align="center" label="部件名称" width="170px" prop="partsDrawingName" resizable></el-table-column> -->
            <el-table-column align="center" label="项目计划日期" width="170px" prop="projectPlan" resizable>
              <template slot-scope="{row}">
                <el-date-picker
                  style="width: 90%;"
                  v-model="row.projectPlan"
                  format="yyyy-MM-dd"
                  type="date"
                  placeholder="请选择">
                </el-date-picker>
              </template>
            </el-table-column>
            <el-table-column align="center" label="成台日期" prop="towerDate" resizable>
              <template slot-scope="{row}">
                <el-date-picker
                  v-model="row.towerDate"
                  style="width: 90%;"
                  type="date"
                  format="yyyy-MM-dd"
                  placeholder="成台日期">
                </el-date-picker>
              </template>
            </el-table-column>
            <el-table-column prop="type" :label="'状态('+statustitle+')'" align="center" column-key="status" :filter-multiple="false" :filters="stateList">
                    <template slot-scope="scope">
                     <span v-if="scope.row.type==1">新增</span>
                     <span v-if="scope.row.type==2">更新</span>
                    </template>
            </el-table-column>
            <el-table-column align="center" label="项目计划历史日期" width="170px" prop="oldProjectPlan" resizable></el-table-column>
            <el-table-column align="center" label="所属车间" prop="workshop" resizable></el-table-column>
            <el-table-column align="center" label="厂区" prop="areaFactory" resizable></el-table-column>
          </el-table>
        </div>
      </div>
  
    </div>
  </template>
  
  <script>
  import util from '@/utils/utils'
  import {read,utils } from 'xlsx';
  export default {
    name: 'HomeView',
    components: {
    },
    data(){
      return{
        statustitle:'全部',
        stateList: [  // 下拉的数据
            { text: '新增', value: 1 },
            { text: '更新', value: 2 },
          ],
          tableHeight:'',
      loading:false,
      disabled: false,   //按钮禁用
      selectlist:[],   //选中的数据
      tableData: [],
      import_Data:[],     //原材料数据导入暂存数据
      fileListyuancail:[],   //上传文件数据
      import_popup:false,    //原材料导入弹窗
      status:'0',
      statusdata:[{
        value:'0',
        label:'全部'
      },
      {
        value:'1',
        label:'新增'
      },{
        value:'2',
        label:'更新'
      }]
      
    } } ,
    mounted () { 
      // 监听浏览器窗口变化，动态计算表格高度，
      window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 80+'px'
        })()
      }
    },
    computed: {
     
    },
    created () { 
      this.tableHeight = window.innerHeight - 80+'px'
    },
    methods: {
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
        if (rowIndex === 0) {
          return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
        }
      },
      filterChange(val, row, column) {
        this.status=val.status.length==0?'0':val.status[0]
        this.statustitle=val.status.length==0?'全部':this.statusdata[val.status[0]].label
        this.statusdataclick(this.status)
        },
      statusdataclick(e){
        let arr=[]
        this.tableData.forEach(item=>{
            if(e==1){
              if(item.type==1){
                arr.push(item)
              }
            }else if(e==2){
              if(item.type==2){
                arr.push(item)
              }
            }else{
              arr.push(item)
            }
        })
        this.import_Data=arr
      },
      // 删除数据
      deletedata(){
        this.$confirm('确定要删除已选中的数据吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            let arr=[]
            this.import_Data.forEach((item,index)=>{
              this.selectlist.forEach(items=>{
                if(item.id==items.id){
                  this.import_Data.splice(index,this.selectlist.length)
                }
              })
            })
            this.$message.success("数据删除成功！");
          }).catch(() => {
          });
      },
       // 获取导入预览数据
       get_queryQuotaList(datas){
        this.loading=true,
          this.disabled= true,   //按钮禁用
        this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclffbxq_frm/service/preimportorder",{orders:datas}
         ).then((res) => {
          this.loading=false,
          this.disabled= false   //按钮禁用
             if(res.data.returnValue){
              let returnValue=JSON.parse(res.data.returnValue)
              returnValue.forEach(item=>{
                item.id=util.generateuuid()
                item.oldProjectPlan=item.oldProjectPlan||'-'
              })
             
               this.import_Data=returnValue||[]
               this.tableData=returnValue||[]
               this.statustitle='全部'
               this.status='0'
             }else{
             
             }
          });
      },
      // 请求光明接口
      ljqdAndzlqt(){
        let arrlist=[]
          for (let index = 0; index < this.import_Data.length; index++) {
            arrlist.push(this.import_Data[index].partsDrawingNumber)
          }
          this.selectlist=[]
          this.import_Data=[]
        this.$http.post("http://10.81.132.31:6300/yuejun/esbService/esbDgHttpApi/ljqdAndzlqt/"+arrlist.join(','),{}
         ).then((res) => {});
      },
        // 提交数据
        get_submit_List(){
          for (let index = 0; index < this.import_Data.length; index++) {
              if(!this.import_Data[index].projectPlan){
                this.$notify.error({  title: '错误', message: '第'+(index+1)+'行的项目计划日期不能为空！'});return
              }
          }
          this.loading=true,
          this.disabled= true,   //按钮禁用
          this.import_Data.forEach(item=>{
            item.projectPlan=util.datachange2(item.projectPlan)
            item.towerDate=util.datachange2(item.towerDate)
          });
        this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclffbxq_frm/service/importordersave",{orders:this.import_Data}
         ).then((res) => {
            this.loading=false,
            this.disabled= false  
             if(res.status==200){
              this.$message.success({  title: '成功', message: '数据导入成功!'});
               this.ljqdAndzlqt()
              
             }else{
                // this.$notify.error({  title: '错误', message: res.Message});
             }
  
          });
      },
    
      // 订单导入模板下载
      download() {
        window.open("/clf/web/生产管理_数据导入模板.xlsx");
        this.$message.success("模版下载成功！");
      },
      //解析excel
      analysis(file) {
        return new Promise(function (resolve, reject) {
          const reader = new FileReader();
          reader.onload = function (e) {
            const data = e.target.result;
            let datajson = read(data, {
              type: "binary",
            });
            const result = [];
            datajson.SheetNames.forEach((sheetName) => {
              result.push({
                sheetName: sheetName,
                sheet: utils.sheet_to_json(datajson.Sheets[sheetName]),
              });
            });
            resolve(result);
          };
          reader.readAsBinaryString(file.file);
        });
      },
      //导入文件
      getExcelyuancail(file) {
        const types = file.file.name.split("."); //获取文件后缀
        let suffix=''
        types.forEach((item,index)=>{
          suffix=types[types.length-1]
        })
        const fileType = ["xlsx", "xls"].some((item) => item === suffix);
        if (!fileType) {
          this.$message("格式错误！请重新选择");
          this.fileListyuancail = []; //清空数据
          return;
        }
        this.loading=true
        this.analysis(file).then((tableJson) => {
          if (tableJson && tableJson.length > 0) {
            //成功解析出数据
            let dataExcel = tableJson[0];
            const result = dataExcel.sheet.map((obj) => {
              return {
                jobNumber: obj["工号"],
                projectName: obj["项目名称"],
                partsDrawingNumber: obj["部件图号"],
                partsDrawingName: obj["部件名称"],
                projectPlan: obj["项目计划日期"],
                towerDate: obj["成台日期"],
                workshop:obj['所属车间'],
                areaFactory:obj['厂区'],
                virtualware:obj['是否虚拟件'],
              };
            });
            let [MomMaterialQuality2,show,jobNumber,partsDrawingNumber]=['',true,'','']
            for (let index = 0; index < result.length; index++) {
                 jobNumber=result[0].jobNumber
                 result[index].jobNumber=result[index].jobNumber+''
                 partsDrawingNumber=result[0].partsDrawingNumber
                  this.loading=false
                  this.fileListyuancail = []; //清空数据
                  if(result[index].partsDrawingName){
                  this.$message.error("导入表格格式不正确,请下载最新导入模板进行数据导入！");return
                }
                if(!result[index].jobNumber){
                  this.$message.error("表格第"+Number(index+1)+"行的工号字段为空，请重新编辑后导入！");return
                }
                if(!result[index].projectName){
                  this.$message.error("表格第"+Number(index+1)+"行的项目名称字段为空，请重新编辑后导入！");return
                } 
                if(!result[index].partsDrawingNumber){
                  this.$message.error("表格第"+Number(index+1)+"行的部件图号字段为空，请重新编辑后导入！");return
                }
                if(!result[index].projectPlan){
                  this.$message.error("表格第"+Number(index+1)+"行的项目计划日期字段为空，请重新编辑后导入！");return
                }
                if(!isNaN(result[index].projectPlan)&&!isNaN(Date.parse(result[index].projectPlan))){
                  this.$message.error("表格第"+Number(index+1)+"行的项目计划日期格式有误，请重新编辑后导入！");return
                }
                if(result[index].towerDate){
                  if(!isNaN(result[index].towerDate)&&!isNaN(Date.parse(result[index].towerDate))){
                     this.$message.error("表格第"+Number(index+1)+"行的成台日期格式有误，请重新编辑后导入！");return
                  }
                }
                if(!result[index].workshop){
                  this.$message.error("表格第"+Number(index+1)+"行的所属车间字段为空，请重新编辑后导入！");return
                }
                if(index>0){
                  if(result[index].jobNumber==jobNumber&&result[index].partsDrawingNumber==partsDrawingNumber){
                    this.$message.error("导入模版存在重复数据！");return
                  }
                }
               
                // if(result[index].workshop!='101'&&result[index].workshop!='102'&&result[index].workshop!='103'){
                //   this.$message.error("表格第"+Number(index+1)+"行的所属车间字段填写不正确，请重新编辑后导入！");return
                // }
            }
            if(show==true){
              // this.$message.success("数据导入成功！");
              // this.import_Data = result;
              this.fileListyuancail = []; //清空数据
              this.get_queryQuotaList(result);   //获取定额数据
            }
          }else{
            this.fileListyuancail = []; //清空数据
            this.loading=false
            this.$message.error("数据导入失败！");
          }
          setTimeout(() => {
            this.loading=false
          }, 500);
        });
      },
      // 点击当前行选中
       handleRowClick(row, column, event){
        this.$refs.multipleTable.toggleRowSelection(row);
      },
      handleSelectionChange(e){
        this.selectlist=e
      },
    }
  }
  </script>
  <style>
  .el-table-filter__list-item.is-active {
      background-color: var(--color);
      color: #fff;
  }
  .el-table th.el-table__cell>.cell.highlight {
      color: var(--color);
  }
  .el-table-filter__checkbox-group label.el-checkbox {text-align:center!important;}
  .header_view{
     align-items: center;
     width: 99%;
     margin: auto;
     padding-bottom: 20px;
  }
  .header_view>div{
    margin-right:50px ;
  }

  
  .bujian_header > div > span:nth-child(1) {
    font-weight: 500;
    font-size: 16px;
  }
  .bujian_header > div {
    max-width: 46%;
    padding-right: 20px;
  }
  .bujian_header {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    justify-content: flex-start;
    margin-bottom: 15px;
  }
  .el-table--mini{
    font-size: 13px;
  }
  .el-table__empty-text{
    line-height: 200px;
  }

  </style>