<template>
    <div>
     <el-dialog
      title="筒身排料导入"
      :visible.sync="Simplifiedbody"
      width="85%"
      center
      :close-on-click-modal="false"
      :show-close="false"
      top="4vh"
    >
        <div class="searchFrom_header" style="margin: 0;padding-top: 0;">
            <div class="flex" style="font-size: 14px;">
        
            </div>
            <div>
                <div
                    class="flex"
                    style="align-items: center; justify-content: space-between;">
                    <el-button class="btn" size="small">查看排料</el-button>
                    <div style="margin: 0 10px">
                    <el-upload
                        action
                        :limit="1"
                        :show-file-list="false"
                        :http-request="getExcelyuancail"
                        :file-list="fileListyuancail">
                        <el-button class="btn" size="small">点击上传</el-button>
                    </el-upload>
                    </div>
                    
                </div>
            </div>
        </div>
        <VTable
              :isBorder="true"
              :loading="loading"
              :columns="Benddata_columns"
              height="60vh"
              :table-data="Benddata_data"
            >
            <!-- <template  slot="mombendnumber" slot-scope="{ row }">
              <el-input style="width: 100%;"  oninput ="value=value.replace(/[^\d]/g,'')"  v-model="row.mombendnumber" clearable  placeholder="弯数" size="mini"></el-input>
            </template> -->
          
      </VTable>
      <span slot="footer" class="dialog-footer">
        <el-button :disabled="loading" @click="Benddata_close">取 消</el-button>
        <el-button :disabled="loading" type="primary" @click="Benddata_submit">确 定</el-button>
      </span>
    </el-dialog>
    <el-dialog
      title="筒身排料编制"
      :visible.sync="Simplifiedbodyworkout"
      width="85%"
      center
      :close-on-click-modal="false"
      :show-close="false"
      top="4vh"
    >
       <div id="pdfDom" style="width: 100%;padding: 20px;">
          <div style="width: 100%;justify-content: space-between;" class="flex">
              <div class="workout_left_view">
                <!-- 左侧头部 -->
                <div class="workout_left_header">
                    <div class="flex workout_left_headerview1" >
                        <div>工号：</div>
                        <el-input style="width: 150px;" v-model="header.momJobNumber" clearable  placeholder="工号" size="mini"></el-input>
                      </div>
                      <div class="flex workout_left_headerview1" >
                        <div>部件号：</div>
                        <el-input style="width: 150px;" v-model="header.momJobNumber" clearable  placeholder="部件号" size="mini"></el-input>
                      </div>
                      <div class="flex workout_left_headerview1" >
                        <div>部件图号/名称：</div>
                        <el-select  style="width: 250px;" v-model="header.momfullset"  size="mini" placeholder="部件图号/名称">
                            <el-option v-for="item in optionlist" :key="item.value" :label="item.label" :value="item.value">
                            </el-option>
                        </el-select>
                      </div>
                      <div class="flex workout_left_headerview1" >
                        <div>规格：</div>
                        <el-input style="width: 150px;" v-model="header.momJobNumber" clearable  placeholder="规格" size="mini"></el-input>
                      </div>
                      <div class="flex workout_left_headerview1" >
                        <div>材质：</div>
                        <el-input style="width: 150px;" v-model="header.momJobNumber" clearable  placeholder="材质" size="mini"></el-input>
                      </div>
                      <div class="flex workout_left_headerview1" >
                        <div>数量：</div>
                        <el-input style="width: 150px;" type="number" oninput ="value=value.replace(/[^\d]/g,'')" v-model="header.momJobNumber" clearable  placeholder="数量" size="mini"></el-input>
                      </div>
                </div>
                <!-- 示意图 -->
                <div style="padding-top: 10px;">示意图</div>
                <div class="Schematic_diagram_view">
                   <div style="width: 100%;">
                        <div class="Schematic_diagram"  >
                            <div class="Schematic_center_view" v-for="(item,index) in Schematicdata" :key="index" :style="{width: circumferential_width + '%','border-right':(index<Schematicdata.length-1&&Schematicdata.length>1?'':'#999') }">
                                <div>
                                    <!-- 右 -->
                                    <div class="topelement"  v-if="circumferential_number==2"></div>
                                    <div class="topelement_num"  v-if="circumferential_number==2">{{index+1}}H</div>
                                    <!-- 左 -->
                                    <div class="topelement2" v-if="circumferential_number==1"></div>
                                    <div class="topelement_num2"  v-if="circumferential_number==1">{{index+1}}H</div>
                                    <!-- 两端 -->
                                    <div class="topelement2" v-if="circumferential_number==3"></div>
                                    <div class="topelement_num2"  v-if="circumferential_number==3">{{index+1}}H</div>
                                    <div class="topelement" v-if="circumferential_number==3&&Schematicdata.length-1==index"></div>
                                    <div class="topelement_num" v-if="circumferential_number==3&&Schematicdata.length-1==index">{{Schematicdata.length+1}}H</div>
                                    <!-- 无底部焊缝 -->
                                    <div class="topelement"  v-if="circumferential_number==4&&Schematicdata.length-1!=index"></div>
                                    <div class="topelement_num"  v-if="circumferential_number==4&&Schematicdata.length-1!=index">{{index+1}}H</div>
                                </div>
                                <div><div v-if="index!=Schematicdata.length-1" class="element"></div></div>
                                <div><div v-if="Schematicdata.length==1" style="bottom:46%" class="element"></div></div>
                                <div style="padding-top: 10px;">{{item.name}}</div>
                            </div>
                            <!-- 底部左右线箭头 -->
                            <div class="Schematic_diagrambottom">
                                <i class="el-icon-back"></i>
                                <div></div>
                                <i class="el-icon-right"></i>
                            </div>
                        </div>
                        <div style="text-align: center;">L</div>
                   </div>
                </div>
                <!-- 拼接段数 -->
                <div class="workout_left_header">
                    <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                        <div>拼接段数：</div> 
                        <el-radio-group style="padding-top: 8px;" v-model="Splicingsegments_number" @change="Splicingsegments_numberchange">
                            <el-radio v-for="(item,index) in Splicingsegments_numberdata" :key="index" :label="item.value">{{item.name}}</el-radio>
                           
                        </el-radio-group>
                    </div>
                </div>
                  <!-- 端部环缝 -->
                <div class="workout_left_header">
                    <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                        <div>端部环缝：</div> 
                        <el-radio-group style="padding-top: 8px;" v-model="circumferential_number" @change="circumferential_numberchange">
                            <el-radio v-for="(item,index) in circumferential_numberdata" :key="index" :label="item.value">{{item.name}}</el-radio>
                           
                        </el-radio-group>
                    </div>
                </div>
                <!-- 左侧底部 -->
                <div class="workout_left_header">
                    <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                        <div>集箱编号：</div> 
                        <el-input style="width: 130px;" v-model="Containernumber" clearable  placeholder="集箱编号" size="mini"></el-input>
                    </div>
                </div>
                <div class="workout_left_header">
                    <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                        <div>总长：</div> 
                        <el-input style="width: 130px;" @keyup.enter.native="Totallengthkeyup" type="number" v-model="Totallength" oninput ="value=value.replace(/[^\d]/g,'')"  clearable  placeholder="总长" size="mini"></el-input>
                    </div>
                    <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                        <div>分段长度：</div> 
                        <el-select  style="width: 80px;" v-model="subsectionnummber"  size="mini" placeholder="请选择">
                            <el-option v-for="(item,index) in Schematicdata" :key="index" :label="item.name+'版'" :value="index">
                            </el-option>
                        </el-select>
                        <el-input style="width: 130px;" maxlength="5" ref="autoFocus" @keyup.enter.native="subsectionlengthkeyup"  v-model="subsectionlength" oninput ="value=value.replace(/[^\d]/g,'')"  clearable  placeholder="分段长度" size="mini"></el-input>
                    </div>
                </div>
               <el-table :data="import_Data" :border="true" :header-cell-style="tableHeaderColor"  header-row-class-name="table-title" stripe 
                >
                <el-table-column   v-for="(item, index) in gp_tableHand"
                  header-align="center"
                  :label="item.lm"
                  :prop="item.zd"
                  align="center"
                  :key="index">
                </el-table-column>
                
                </el-table>
                <div class="workout_left_header" style="border-bottom: none;">
                      <div style="padding: 10px 0;">操作记录</div>
                </div>
                <el-table :data="Operationrecords" :border="true" :header-cell-style="tableHeaderColor"  header-row-class-name="table-title" stripe 
                        >
                        <el-table-column align="center" type="index" label="序号" width="50">
                        </el-table-column>
                           <el-table-column label="绘制" prop="nowppgd" align="center"></el-table-column>
                           <el-table-column label="审核" prop="momtubecoiltopcode" align="center"></el-table-column>
                           <el-table-column label="操作者" prop="momnos" align="center"></el-table-column>
                           <el-table-column label="绘制日期" prop="momnos" align="center"></el-table-column>
                </el-table>
                
              </div>
              <div class="workout_right_view">
                <div class="workout_left_header">
                      <div class="flex workout_left_headerview1" style="margin-right: 20px;">
                        <div>部门：东方电气技术部</div>
                      </div>
                      <div class="flex workout_left_headerview1" style="margin-right: 20px;">
                        <div>编制：程龙飞</div>
                      </div>
                      <div class="flex workout_left_headerview1" >
                        <div>日期：</div>
                        <el-date-picker style="width: 150px;" v-model="datatime" type="date" placeholder="选择日期"> </el-date-picker>
                      </div>
                </div>
                <!-- 拼接工艺 -->
                <div class="workout_left_header" style="border-bottom: none;">
                      <div style="padding: 10px 0;">拼接工艺</div>
                </div>
                <div class="workout_left_header" style="border-bottom: none;">
                    <div class="flex workout_left_headerview1" >
                            <div>默认工序：</div>
                            <el-select  style="width: 240px;" v-model="Defaultprocess"  size="mini" placeholder="部件图号/名称">
                                <el-option v-for="item in Defaultprocessdata" :key="item.value" :label="item.label" :value="item.value">
                                </el-option>
                            </el-select>
                    </div>
                </div>
                <div class="workout_left_header" style="border-bottom: none;">
                    <div class="flex workout_left_headerview1" >
                            <div>按拼接工艺：</div>
                            <el-checkbox v-model="checked" @change="checkedchange"></el-checkbox>
                    </div>
                </div>
                <el-table :data="Splicingdata" :border="true" :header-cell-style="tableHeaderColor"  header-row-class-name="table-title" stripe 
                        >
                        <el-table-column align="center" type="index" label="序号" width="50"></el-table-column>
                        <el-table-column label="工序" prop="nowppgd" align="center"></el-table-column>
                        <el-table-column label="工时" prop="momtubecoiltopcode" align="center"></el-table-column>
                </el-table>
                <!-- 拼接图 -->
                <div style="text-align: center;padding: 10px;">175#</div>
               
                <div class="workout_and_view2">
                    <div class="flex workcenter" >
                      <div class="workout_and_venter_view" v-for="(item,index) in Schematicdata" :key="index" :style="{width: circumferential_width + '%' }">
                          <div>{{ item.name }}</div>
                          <div class="workout_and_shuright"></div>
                      </div>
                    </div>
                      <div class="workout_and_view">
                        <div class="workout_and_shu"></div>
                    </div>
                   
               
                </div>
                <div class="workout_left_header" style="border-bottom: none;justify-content: space-between;width: 100%;padding-top: 40px;">
                   <div class="workout_and">
                      <div>端</div>
                      <div>A94711A</div>
                   </div>
                   <div class="workout_and">
                      <div>11端</div>
                      <div>A94716A</div>
                   </div>
                   <div class="workout_and">
                      <div>端</div>
                      <div>A94716A</div>
                   </div>
                </div>
              </div>
          </div>
       </div>
      <span slot="footer" class="dialog-footer">
        <el-button :disabled="loading" @click="Benddataworkout_close">取 消</el-button>
        <el-button :disabled="loading" type="primary" @click="Benddataworkout_submit">保 存</el-button>
      </span>
    </el-dialog>
    </div>
  </template>
   
  <script>
  import VTable from "@/components/Table_Component/Table_Component.vue";
  import { downloadPDF } from '@/utils/pdf.js'
  export default {
    components: {
       VTable
    },
    data(){
        return{
            fileListyuancail:[],   //上传文件数据
            Containernumber:'',   //集箱编号
            Schematicdata:[{name:'A'}],  //示意图数据
            Splicingdata:[{},{}],   //右侧table
            checked:false,   //按拼接工艺
            Defaultprocess:'',  //默认工序
            Defaultprocessdata:[ {
                value:1,
                label:'标准工序配置模版'
              }],

            datatime:'',  //日期
            Totallength:'',   //总长
            subsectionlength:'', //分段长度输入框
            Operationrecords:[{

            }],   //操作记录
            gp_tableHand:[{
                lm:'集箱编号',
                zd:'title1'
            },{
                lm:'L',
                zd:'title2'
            },{
                lm:'A',
                zd:'title3'
            }],
            import_Data:[{
                title1:'175#',
                title2:'',
                title3:''
            },{
                title1:'重量',
                title2:'',
                title3:''
            }],
            subsectionnummber:0,
            subsectiondata:[
              {
                value:1,
                label:'A段'
              },
              {
                value:2,
                label:'B段'
              }
            ],
            circumferential_width:100,
            circumferential_number:1,  //端部环缝
            circumferential_numberdata:[{
                value:1,
                name:'左端'
            },{
                value:2,
                name:'右端'
            },{
                value:3,
                name:'两段'
            },{
                value:4,
                name:'无端部焊缝'
            }],

            Splicingsegments_number:1,   //拼接段数据
            Splicingsegments_numberdata:[{
                value:1,
                name:'整段'
            },{
                value:2,
                name:'二段'
            },{
                value:3,
                name:'三段'
            },{
                value:4,
                name:'四段'
            },{
                value:5,
                name:'五段'
            },{
                value:6,
                name:'六段'
            }],
            header:{
                momJobNumber:''
            },
            optionlist:[{
                value: '1',
                label: '51s2421-1-0 筒身中660x60:L168847'
                },
                {
                value: '0',
                label: '51s2421-1-0 筒身中660x60:L168847'
            }],

            Simplifiedbodyworkout:false,   //编制弹窗
            Simplifiedbody:false,  //上传弹窗
            Benddata_data:[{}],
            loading:false,
            Benddata_columns:[
            {
                label: "编号",
                prop: "mombendnumber",
                align: "center",
                slot:'mombendnumber'
                },
                {
                label: "工号",
                align: "center",
                prop: "momstraightlength",
                slot:'momstraightlength'
                },
                {
                label: "部件图号",
                prop: "momcorner",
                align: "center",
                slot:'momcorner'
                },
                {
                label: "利用率",
                prop: "momcurvedangle",
                align: "center",
                slot:'momcurvedangle'
                },
                {
                label: "定额重量",
                prop: "momclr",
                align: "center",
                slot:'momclr'
                },
                {
                label: "定额长度",
                prop: "mompipelength",
                align: "center",
                slot:'mompipelength'
                },
                {
                label: "根数",
                prop: "momouterdiameter",
                align: "center",
                slot:'momouterdiameter'
                },
                {
                label: "材质",
                prop: "momtaillength",
                align: "center",
                slot:'momtaillength'
                },
                {
                label: "材料规格",
                prop: "mompipematerial",
                align: "center",
                slot:'mompipematerial'
                },
                {
                label: "发料总长",
                prop: "momwallthickness",
                align: "center",
                slot:'momwallthickness'
                },
                {
                label: "实际用料",
                prop: "momcompdrawingno",
                align: "center",
                slot:'momcompdrawingno'
                },
               
            ],
        }
    },
    created(){
        this.datatime=new Date();   //日期默认当天
    },
    methods: {
      // 分段长度回车事件
      subsectionlengthkeyup(){
        if(!this.subsectionlength){
          this.$message({  title: '温馨提示', message:'请输入分段长度再回车',  type: 'warning'});return
        }
        if(this.subsectionnummber==0){
          this.import_Data[0].title3=this.subsectionlength
        }
        if(this.subsectionnummber==1){
          this.import_Data[0].title4=this.subsectionlength
        }
        if(this.subsectionnummber==2){
          this.import_Data[0].title5=this.subsectionlength
        }
        if(this.subsectionnummber==3){
          this.import_Data[0].title6=this.subsectionlength
        }
        if(this.subsectionnummber==4){
          this.import_Data[0].title7=this.subsectionlength
        }
        if(this.subsectionnummber==5){
          this.import_Data[0].title8=this.subsectionlength
        }
        this.subsectionlength=''
        if(this.subsectiondata.length==1){
            this.subsectionnummber==''
          }else{
            if(this.gp_tableHand.length-3!=this.subsectionnummber){
              this.subsectionnummber=this.subsectionnummber+1
            }
          }
      },
        // 按拼接工艺按钮事件
        checkedchange(e){
            console.log(e)
        },
        // 总长回车事件
        Totallengthkeyup(){
            if(!this.Totallength){
                this.$message({  title: '温馨提示', message:'请输入总长再回车',  type: 'warning'});return
            }
            this.import_Data[0].title2=this.Totallength
            this.$nextTick((_) => {
                this.$refs.autoFocus.focus();
            })
        },
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:35px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
         // 端部环缝选择
         circumferential_numberchange(e){
            // console.log(e)
        },
        // 拼接段数选择
        Splicingsegments_numberchange(e){
            let [numlist,arrlist,arr,gp_tableHand,Schematicdata,import_Data]=[[100,50,33.33,25,20,16.66],[],['A','B','C','D','E','F'],[
            {
                lm:'集箱编号',
                zd:'title1'
            },{
                lm:'L',
                zd:'title2'
            }
            ],[],[]]
            for (let index = 0; index < e; index++) {
                arrlist.push({name:arr[index]})
            }
            this.Schematicdata=arrlist
            this.circumferential_width=numlist[e-1]
            this.Schematicdata.forEach((element,index) => {
                Schematicdata.push({
                    lm:element.name,
                    zd:'title'+Number(index+3)
                })
            });
            gp_tableHand=gp_tableHand.concat(Schematicdata)
            this.gp_tableHand=gp_tableHand
            this.gp_tableHand.forEach((item,index)=>{
                let data={}
                for (let i = 0; i < this.gp_tableHand.length; i++) {
                    data['title'+Number(i+1)]=''
                }
                if(index<2){
                    import_Data.push(data)
                }
            })
            import_Data.forEach((item,index)=>{
                if(index==0){
                    item.title1='175#'
                }
                if(index==1){
                    item.title1='重量'
                }
            })
            this.import_Data=import_Data
            this.import_Data[0].title2=this.Totallength
            this.subsectionnummber=0
        },
        // 编制弹窗
        Benddataworkout_close(){
            this.Simplifiedbodyworkout=false
        },
        Benddataworkout_submit(){
            //  downloadPDF(document.getElementById('exportpdf'))
            this.htmlToPdf();
            // this.Simplifiedbodyworkout=false
        },
        // 上传弹窗
        Benddata_close(){
            this.Simplifiedbody=false
            this.Simplifiedbodyworkout=false
        },
        Benddata_submit(){
            this.Simplifiedbodyworkout=true
        },
        //上传pdf接口
 
    UploadPdf(res) {
 
 //res拿到base64的pdf

 let pdfBase64Str = res;
 let title = "175#";
 var myfile = this.dataURLtoFile(pdfBase64Str, title + ".pdf"); //调用一下下面的转文件流函数
 const formdata = new FormData();
 formdata.append("file", myfile); // 文件对象
 console.log(formdata);return

 uploadAsync(formdata, this.isLookItem.record.id)

   .then((res) => {

     console.log("上传pdf接口", res);

   })

   .catch((err) => {

     console.log("上传pdf接口", err);

   });

    },
    dataURLtoFile(dataurl, filename) {

    var arr = dataurl.split(","),

    mime = arr[0].match(/:(.*?);/)[1],

    bstr = atob(arr[1]),

    n = bstr.length,

    u8arr = new Uint8Array(n);

    while (n--) {

    u8arr[n] = bstr.charCodeAt(n);

    }

    return new File([u8arr], filename, { type: mime });

    },
    toGetPdf(val, download) {

    this.$nextTick(() => {
    setTimeout(() => {
        window.scrollTo(0, 0);
        let title = "175#";
        this.getPdf(title, download).then((res) => {
            this.UploadPdf(res);
        });
    }, 1000);

    });

    },
    htmlToPdf() {
    this.toGetPdf(true, true);
    const loading = this.$loading({
    lock: true,
    text: "下载中，请稍后",
    spinner: "el-icon-loading",
    background: "rgba(0, 0, 0, 0.7)",
    });
    setTimeout(() => {
    loading.close();
    }, 1000);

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
      const types = file.file.name.split(".")[1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.fileListyuancail = []; //清空数据
        this.$message("格式错误！请重新选择");
        return;
      }
      this.loading=true
      this.analysis(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
              MomMaterialQuality: obj["材质（必填）"],
              MomOutsideDiameter: obj["外径（必填）"],
              MomWallThickness: obj["壁厚（必填）"],
              MomLength: obj["长度（必填）"],
              MomRootNumber: obj["数量（必填）"],
              MomIsUse: obj["是否必用是/否（必填）"],
              momisextended:obj['是否接长是/否（必填）'],
              id:"",
              mompljlbid:""
            };
          });
          let MomMaterialQuality=result[0].MomMaterialQuality+result[0].MomOutsideDiameter+result[0].MomWallThickness
          let [MomMaterialQuality2,show]=['',true]
          for (let index = 0; index < result.length; index++) {
                this.loading=false
                this.fileListyuancail = []; //清空数据
               MomMaterialQuality2=result[index].MomMaterialQuality+result[index].MomOutsideDiameter+result[index].MomWallThickness
              if(MomMaterialQuality!=MomMaterialQuality2){
                show=false
                this.fileListyuancail = []; //清空数据
                this.$message.error("材质或规格不一致，请重新导入！");return
              }
              if(!result[index].MomMaterialQuality){
                this.$message.error("表格第"+Number(index+1)+"行的材质字段为空，请重新编辑后导入！");return
              }
              if(!result[index].MomOutsideDiameter){
                this.$message.error("表格第"+Number(index+1)+"行的外径字段为空，请重新编辑后导入！");return
              } 
              if(!result[index].MomWallThickness){
                this.$message.error("表格第"+Number(index+1)+"行的壁厚字段为空，请重新编辑后导入！");return
              }
              if(!result[index].MomLength){
                this.$message.error("表格第"+Number(index+1)+"行的长度字段为空，请重新编辑后导入！");return
              }
              if(!result[index].MomIsUse){
                this.$message.error("表格第"+Number(index+1)+"行的是否必用字段为空，请重新编辑后导入！");return
              }
              if(!result[index].momisextended){
                this.$message.error("表格第"+Number(index+1)+"行的是否接长字段为空，请重新编辑后导入！");return
              }
          }
          if(show==true){
            this.$message.success("数据导入成功！");
            this.import_Data = result;
            this.fileListyuancail = []; //清空数据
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
    },
  };
  </script>
   
  <style  scoped>
  .workcenter{
    width: 100%;
    position: absolute;
    top: -14px;
    left: 0%;
    height: 80px;
  }
  .workout_and_venter_view{
    width: 100px;
    position: relative;
    text-align: center;
  }
  .workout_and_shuright{
    position: absolute;
    background-color: #000;
    width: 1px;
    height: 15px;
    right: 0%;
    top: 50%;
    transform: translate(-50%,-50%);
  }
  .workout_and_shu{
    position: absolute;
    background-color: #000;
    width: 2px;
    height: 15px;
    left: 0%;
    top: 50%;
    transform: translate(-50%,-50%);
  }
  .workout_and_view{
    position: absolute;
    width: 100%;
    border: 1px solid #000;
    margin: auto;
    margin-top: 25px;
    margin-bottom: 20px;
    
  }
  .workout_and_view2{
    position: relative;
    width: 85%;
    margin: auto;
    margin-bottom: 30px;
    margin-top: 20px;
  }
  .workout_and{
    width: 14%;
    text-align: center;
  }
   .topelement_num2{
    position: absolute;
    top: -27px;
    left: 1px;
    text-decoration: underline;
  }
  .topelement2{
    width: 15px;
    border-top: 1px solid #cfcbcb;
    transform: rotate(-45deg);
    position: absolute;
    left: -3px;
    top: -6px;
  }
  .topelement_num{
    position: absolute;
    top: -27px;
    right: -20px;
    text-decoration: underline;
  }
  .topelement{
    width: 15px;
    border-top: 1px solid #cfcbcb;
    transform: rotate(-45deg);
    position: absolute;
    right: -13px;
    top: -6px;
  }
  .element {
    width: 15px;
    border-top: 1px solid #cfcbcb;
    transform: rotate(45deg);
    position: absolute;
    right: -7px;
    bottom: 0;
    }
  .Schematic_center_view>div:nth-child(1){
    width: 100%;
    height: 35px;
    background-color: #f1efef;
    border-bottom: 1px solid #999;
    position: relative;
  }
  .Schematic_center_view>div:nth-child(2){
    width: 100%;
    height: 35px;
    border-bottom: 1px solid #999;
    position: relative;
  }
  .Schematic_center_view{
    /* width: 20%; */
    border-right: 1px solid #999;
    height: 100px;
    position: relative;
    text-align: center;
  }
  .Schematic_diagrambottom>div{
    width: 100%;
    border-top: 1px solid #999;
  }
  .Schematic_diagrambottom{
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
    position: absolute;
    left: 0;
    bottom: 0px;
  }
  .Schematic_diagram{
    width: 98%;
    height: 120px;
    margin: auto;
    border-top: 1px solid #999;
    border-left: 1px solid #999;
    border-right: 1px solid #999;
    margin-top: 30px;
    position: relative;
    display: flex;
  }
  .Schematic_diagram_view{
    display: flex;
    justify-content: center;
    height: 170px;
    /* border: 1px solid #f5f4f4; */
    width: 96%;
    margin: auto;
  }
  .workout_left_headerview1{
    margin-right: 10px;
    margin-bottom: 15px;
    align-items: center;
  }
  .workout_left_header{
    display: flex;
    flex-wrap: wrap;
    border-bottom: 1px solid #dfdddd;
  }
    .workout_left_view{
        width: 59%;
    }
    .workout_right_view{
        width: 40%;
    }
  </style>