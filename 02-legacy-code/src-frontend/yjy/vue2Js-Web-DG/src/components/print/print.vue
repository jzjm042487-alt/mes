<template>
    <div >
       <!-- 打印弹窗  -->
    <el-dialog title="预览" :visible.sync="printdialog" width="90%" top="4vh" :close-on-click-modal="false"
      :before-close="print_close" center>
      <!-- style="height: 65vh; overflow: auto;" -->
      <div ref="printMe"  v-loading="loading" style="height: 65vh;overflow: auto;" element-loading-text="加载中...">
        <div v-if="printList.length>0" style="page-break-after: always;"  v-for="(itemone,indexone) in printList"  :key="indexone">
         第 {{indexone+1}} 条
          <div class="printMe_view">
            <div class="printMe_header">
              <div class="printMe_headertitle">集箱拼接草图</div>
              <el-table :data="itemone.printMetableData" :header-cell-style="print_tableHeaderColor" border style="width: 100%">
                <el-table-column prop="momjobnumber" align="center" label="工号">
                </el-table-column>
                <el-table-column prop="mompartdrawingno" align="center" label="部件号">
                </el-table-column>
                <el-table-column prop="momcomponentdrawingno" align="center" label="零件号">
                </el-table-column>
                <el-table-column prop="spe" align="center"  label="规格">
                </el-table-column>
                <el-table-column prop="material" align="center"  label="材质">
                </el-table-column>
                <el-table-column prop="qty" align="center"  label="数量">
                </el-table-column>
              </el-table>
              <!-- <div class="printMe_headertitle">简易工艺</div> -->
            </div>
            <div style="width: 100%;display: flex; justify-content: space-between;" class="flex">
              <div class="workout_left_view">
                  <!-- 示意图 -->
                  <div style="padding: 20px 0 0 20px;font-weight: 600">示意图</div>
                  <div class="Schematic_diagram_view">
                    <div style="width: 100%;">
                      <div class="Schematic_diagram">
                        <div class="Schematic_center_view" v-for="(item, index) in itemone.Schematicdata" :key="index"
                          :style="{ width: circumferential_width + '%', 'border-right': (index < itemone.Schematicdata.length - 1 && itemone.Schematicdata.length > 1 ? '' : '#999') }">
                          <div>
                            <!-- 右 -->
                            <div class="topelement" v-if="itemone.circumferential_number == 2"></div>
                            <div class="topelement_num" v-if="itemone.circumferential_number == 2">{{ index + 1
                              }}H 
                                 <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                  <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                  <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                  <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                  <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                  <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                            </div>
                            <!-- 左 -->
                            <div class="topelement2" v-if="itemone.circumferential_number == 1"></div>
                            <div class="topelement_num2" v-if="itemone.circumferential_number == 1">{{ index + 1
                              }}H 
                               <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                  <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                  <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                  <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                  <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                  <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                            </div>
                            <!-- 两端 -->
                            <div class="topelement2" v-if="itemone.circumferential_number == 3"></div>
                            <div class="topelement_num2" v-if="itemone.circumferential_number == 3">{{ index + 1
                              }}H
                                <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                  <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                  <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                  <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                  <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                  <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                            </div>
                            <div class="topelement" v-if="itemone.circumferential_number == 3 && itemone.Schematicdata.length - 1 == index">
                            </div>
                            <div class="topelement_num"
                              v-if="itemone.circumferential_number == 3 && itemone.Schematicdata.length - 1 == index">
                              {{ itemone.Schematicdata.length + 1 }}H 
                              <!-- <div style="text-align: center;"> -->
                                <span 
                                v-if="index == itemone.Schematicdata.length - 1">{{ itemone.seamremarksList[itemone.seamremarksList.length - 1] }}</span>
                              <!-- </div> -->
                            </div>
                            <!-- 无底部焊缝 -->
                            <div class="topelement" v-if="itemone.circumferential_number == 4 && itemone.Schematicdata.length - 1 != index">
                            </div>
                            <div class="topelement_num"
                              v-if="itemone.circumferential_number == 4 && itemone.Schematicdata.length - 1 != index">
                              {{ index + 1 }}H 
                              <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                  <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                  <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                  <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                  <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                  <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                            </div>
                          </div>
                          <div>
                            <div v-if="index != itemone.Schematicdata.length - 1" class="element"></div>
                          </div>
                          <div>
                            <div v-if="itemone.Schematicdata.length == 1" style="bottom:46%" class="element">
                            </div>
                          </div>
                          <div style="padding-top: 10px;">{{ item.name }}</div>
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
                  <div style="width: 95%;margin: auto;border: 1px solid #999;margin-top: 40px;padding-bottom: 1px">
                    <el-table :data="itemone.printMeimport_Data" style="font-size: 13px;" :border="true"  
                                    header-row-class-name="table-title" stripe>
                                    <el-table-column v-for="(item, indexs) in itemone.gp_tableHand" header-align="center"
                                        :label="item.lm" :prop="item.zd" align="center" :key="indexs">
                                    </el-table-column>

                    </el-table>
                  </div>
                  <div style="width: 95%;margin: auto;border: 1px solid #999;margin-top: 20px;padding-bottom: 1px" >
                    <el-table :data="itemone.Operationrecords" :border="true" 
                              header-row-class-name="table-title" stripe>
                              <el-table-column   label="绘制" prop="username" align="center"></el-table-column>
                              <el-table-column label="审核" prop="momapprover" align="center"></el-table-column>
                              <el-table-column  label="操作者" prop="czz" align="center"></el-table-column>
                              <el-table-column  label="绘制日期" prop="datatime" align="center"></el-table-column>
                    </el-table>
                  </div>
              </div>
              <div class="workout_right_view">
                  <div class="processes" v-for="(item,index) in itemone.processesList" :key="index" >{{ index+1 }}.{{item.momprocessname}}</div>
                  <div style="padding-left: 20px" >{{itemone.momnotes}}</div>
                    <!-- 拼接图 -->
                    <div style="text-align: center;padding: 40px 0 10px 0;">{{ itemone.momcodenumber}}</div>
                    <div class="Schematic_diagram_view">
                    <div style="width: 100%;">
                      <div class="Schematic_diagram" style="height: 30px;border-top: none">
                        <div class="Schematic_center_view" style="height: 30px" v-for="(item, index) in itemone.Schematicdata" :key="index"
                          :style="{ width: circumferential_width + '%', 'border-right': (index < itemone.Schematicdata.length - 1 && itemone.Schematicdata.length > 1 ? '' : '#999') }">
                          <div style="border-bottom: 1px solid #fff;height: 0">
                            <!-- 右 -->
                            <div class="topelement" v-if="itemone.circumferential_number == 2"></div>
                            <div class="topelement_num" v-if="itemone.circumferential_number == 2">{{ itemone.MaxCodeList[index]}}A
                                <div>
                                  <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                  <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                  <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                  <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                  <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                  <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                                </div>
                            </div>
                            <!-- 左 -->
                            <div class="topelement2" v-if="itemone.circumferential_number == 1"></div>
                            <div class="topelement_num2" v-if="itemone.circumferential_number == 1">{{ itemone.MaxCodeList[index]}}A 
                               <div>
                                <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                               </div>
                            </div>
                            <!-- 两端 -->
                            <div class="topelement2" v-if="itemone.circumferential_number == 3"></div>
                            <div class="topelement_num2" v-if="itemone.circumferential_number == 3">{{ itemone.MaxCodeList[index]}}A
                               <div>
                                <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                                <span v-if="index == 5">{{ itemone.seamremarksList[5] }}</span>
                               </div>
                            </div>
                            <div class="topelement" v-if="itemone.circumferential_number == 3 && itemone.Schematicdata.length - 1 == index">
                            </div>
                            <div class="topelement_num"
                              v-if="itemone.circumferential_number == 3 && itemone.Schematicdata.length - 1 == index">{{ Number(itemone.MaxCodeList[itemone.MaxCodeList.length-1])+1 }}A 
                             <!-- itemone.MaxCodeList[itemone.MaxCodeList.length-1] -->
                              <div style="text-align: center;">
                                <span 
                                v-if="index == itemone.Schematicdata.length - 1">{{ itemone.seamremarksList[itemone.seamremarksList.length - 1] }}</span>
                              </div>
                            </div>
                            <!-- 无底部焊缝 -->  
                            <div class="topelement" v-if="itemone.circumferential_number == 4 && itemone.Schematicdata.length - 1 != index">
                            </div>
                            <div class="topelement_num"
                              v-if="itemone.circumferential_number == 4 && itemone.Schematicdata.length - 1 != index">
                              {{itemone.MaxCodeList[index] }}A
                               <div>
                                <span v-if="index == 0">{{ itemone.seamremarksList[0] }}</span>
                                <span v-if="index == 1">{{ itemone.seamremarksList[1] }}</span>
                                <span v-if="index == 2">{{ itemone.seamremarksList[2] }}</span>
                                <span v-if="index == 3">{{ itemone.seamremarksList[3] }}</span>
                                <span v-if="index == 4">{{ itemone.seamremarksList[4] }}</span>
                               </div>
                            </div>
                          </div>
                          <!-- <div>
                            <div v-if="index != itemone.Schematicdata.length - 1" class="element"></div>
                          </div>
                          <div>
                            <div v-if="itemone.Schematicdata.length == 1" style="bottom:46%" class="element">
                            </div>
                          </div> -->
                          <div style="height: 18px;">{{ item.name }}</div>
                        </div>
                        <!-- 底部左右线箭头 -->
                        <!-- <div class="Schematic_diagrambottom">
                          <i class="el-icon-back"></i>
                          <div></div>
                          <i class="el-icon-right"></i>
                        </div> -->
                      </div>
                      <!-- <div style="text-align: center;">L</div> -->
                    </div>
                  </div>
                        <!-- <div class="workout_and_view2">
                            <div class="flex workcenter">
                                <div class="workout_and_venter_view" v-for="(item, index) in itemone.Schematicdata" :key="index"
                                    :style="{ width: circumferential_width + '%' }">
                                    <div>{{ item.name }}</div>
                                    <div class="workout_and_shuright"></div>
                                </div>
                            </div>
                            <div class="workout_and_view">
                                <div class="workout_and_shu"></div>
                            </div>
                        </div>
                        <div class="workout_left_header"
                            style="border-bottom: none;justify-content: space-between;width: 100%;padding-top: 40px;">
                            <div class="workout_and" v-if="itemone.circumferential_number == 4"></div>
                            <div class="workout_and" v-else>
                                <div v-if="itemone.circumferential_number == 1 || itemone.circumferential_number == 3">A94711A</div>
                            </div>

                            <div class="workout_and" v-for="(item, index) in itemone.Schematicdata" :key="index">
                                <div>拼
                                </div>
                                <div v-if="itemone.circumferential_number == 1 || itemone.circumferential_number == 3">A9471{{ index + 2
                                    }}A
                                </div>
                                <div v-if="itemone.circumferential_number == 2 || itemone.circumferential_number == 4">A9471{{ index + 1
                                    }}A
                                </div>

                            </div>
                            <div class="workout_and" v-if="itemone.circumferential_number == 4"></div>
                            <div class="workout_and" v-else>
                                <div v-if="itemone.circumferential_number == 2">A9471{{ itemone.Schematicdata.length + 1 }}A</div>
                                <div v-if="itemone.circumferential_number == 3">A9471{{ itemone.Schematicdata.length + 2 }}A</div>
                            </div>
                        </div> -->
              </div>
            </div>
          
          </div>
          <!-- <div style="width: 100%;text-align: right;padding-top:10px">打印日期：{{ printtime }}</div> -->
        </div>
        
        <!-- <div v-if="printList.length==0" style="padding: 100px 0;text-align: center">暂无可打印的数据</div> -->
      </div>
      
      <span slot="footer">
        <el-button type="primary" :disabled="loading" size="small"  @click="print_close(false)">取 消</el-button>
        <!-- <el-button type="primary" :disabled="loading" size="small" @click="printContent">确定打印</el-button> -->
      </span>
    </el-dialog>
    </div>
  </template>
  <script>
  import util from '@/utils/utils';
  export default {
    components: {},
    //数据================
    props: {
      visible: Boolean,
      selectdata: {
        type: Array,
        value: [],
      },
    },
    data() {
      return {
        loading:false,
        printtime:'',  //打印日期
        printList:[],  //最外层数据
            printMeimport_Data: [{
                title1: '-',
                title2: '',
                title3: ''
            }],
      circumferential_width: 100,
      printdialog: false,  //打印弹窗
      };
    },
    //函数================ 
    computed: {
  
    },
    methods: {
        // 查询数据
       async queryPrintDataByPljlbIds(ids){
          this.printList=[]
            this.printtime=util.datachange2(new Date())
           this.loading=true
           let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Material/queryPrintDataByPljlbIds',{ ids:ids})
           this.loading=false
           if(res.status===200){
                    if(res.data){
                        res.data.forEach(item=>{
                            let [numlist, arrlist, arr, gp_tableHand, Schematicdata, import_Data,seamremarksList,weldingseam] = [[100, 50, 33.33, 25, 20, 16.66], [], ['A', 'B', 'C', 'D', 'E', 'F'], [
                {
                    lm: '集箱编号',
                    zd: 'title1'
                }, {
                    lm: 'L',
                    zd: 'title2'
                }
            ], [], [],[],[]]
                            item.gp_tableHand=[]
                            item.printMeimport_Data= [{ title1: '12#', title2: '', title3: '', title4: '' }, {
                                                        title1: '重量(吨)',
                                                        title2: '',
                                                        title3: ''
                                                    }]
                            // 头部表格数据
                            item.printMetableData=[{
                                'momjobnumber':item.momjobnumber,
                                'mompartdrawingno':item.mompartdrawingno,
                                'momcomponentdrawingno':item.momcomponentdrawingno,
                                'spe':item.spe,
                                'material':item.material,
                                'qty':item.qty
                            }]
                            // 底部审核人员 数据
                            item.Operationrecords = [{'username': item.drawworker,'momapprover': item.momapprover,'czz': '', 'datatime': item.drawtime}]
                            // 筒身数据
                            // item.processesList=[]
                            if(item.tsprocessTemplate.detailList){
                                item.processesList=item.tsprocessTemplate.detailList
                            }
                            // 左端 右端 两端
                            item.circumferential_number=Number(item.topseam)
                           
                            // 处理
                            for (let index = 0; index < item.nocount; index++) {
                                arrlist.push({ name: arr[index] })
                                seamremarksList.push('')
                                weldingseam.push({name:Number(index+1)+'H'})
                            }
                             // 判断是否有焊缝备注
                             if(item.leftend){
                                  item.seamremarksList=item.leftend.split(',')
                              }else{
                                item.seamremarksList=[]
                              }
                          
                            item.Schematicdata = arrlist
                            item.Schematicdata_right = arrlist
                            item.circumferential_width = numlist[item.nocount - 1]
                            
                            item.Schematicdata.forEach((element, index) => {
                                Schematicdata.push({
                                    lm: element.name,
                                    zd: 'title' + Number(index + 3)
                                })
                            });

                            item.gp_tableHand = gp_tableHand.concat(Schematicdata)
                            item.gp_tableHand.forEach((itemgp_tableHand, index) => {
                                let data = {}
                                for (let i = 0; i < item.gp_tableHand.length; i++) {
                                    data['title' + Number(i + 1)] = ''
                                }
                                if (index < 2) {
                                    import_Data.push(data)
                                }
                            })
                            import_Data.forEach((item, index) => {
                                if (index == 0) {
                                    item.title1 = '-'
                                }
                                if (index == 1) {
                                    item.title1 = '重量(吨)'
                                }
                            })
                               // 总重量
                               import_Data[1].title2 = item.momtotalweight||""
                        // 分段重量
                        if(item.momweights){
                          item.momweightslist=item.momweights.split(',')
                            if (item.momweightslist.length == 1) {
                                import_Data[1].title3 = item.momweightslist[0]
                            }
                            if (item.momweightslist.length == 2) {
                                import_Data[1].title3 = item.momweightslist[0]
                                import_Data[1].title4 = item.momweightslist[1]
                            }
                            if (item.momweightslist.length == 3) {
                                import_Data[1].title3 = item.momweightslist[0]
                                import_Data[1].title4 = item.momweightslist[1]
                                import_Data[1].title5 = item.momweightslist[2]
                            }
                            if (item.momweightslist.length == 4) {
                                import_Data[1].title3 = item.momweightslist[0]
                                import_Data[1].title4 = item.momweightslist[1]
                                import_Data[1].title5 = item.momweightslist[2]
                                import_Data[1].title6 = item.momweightslist[3]
                            }
                            if (item.momweightslist.length == 5) {
                                import_Data[1].title3 = item.momweightslist[0]
                                import_Data[1].title4 = item.momweightslist[1]
                                import_Data[1].title5 = item.momweightslist[2]
                                import_Data[1].title6 = item.momweightslist[3]
                                import_Data[1].title7 = item.momweightslist[4]
                            }
                            if (item.momweightslist.length == 6) {
                                import_Data[1].title3 = item.momweightslist[0]
                                import_Data[1].title4 = item.momweightslist[1]
                                import_Data[1].title5 = item.momweightslist[2]
                                import_Data[1].title6 = item.momweightslist[3]
                                import_Data[1].title7 = item.momweightslist[4]
                                import_Data[1].title8 = item.momweightslist[5]
                            }
                        }
                             // 总长度
                             import_Data[0].title2 = item.totallength
                            //  集箱编号
                            import_Data[0].title1 = item.momcodenumber
                            if(item.codes){
                                item.codesList=item.codes.split(',')
                                item.MaxCodeList=item.codesList
                            }else{
                              item.MaxCodeList=[]
                            }
                            if(item.lengths){
                            item.lengthslist=item.lengths.split(',')
                            if (item.lengthslist.length == 1) {
                                import_Data[0].title3 = item.lengthslist[0]
                            }
                            if (item.lengthslist.length == 2) {
                                import_Data[0].title3 = item.lengthslist[0]
                                import_Data[0].title4 = item.lengthslist[1]
                            }
                            if (item.lengthslist.length == 3) {
                                import_Data[0].title3 = item.lengthslist[0]
                                import_Data[0].title4 = item.lengthslist[1]
                                import_Data[0].title5 = item.lengthslist[2]
                            }
                            if (item.lengthslist.length == 4) {
                                import_Data[0].title3 = item.lengthslist[0]
                                import_Data[0].title4 = item.lengthslist[1]
                                import_Data[0].title5 = item.lengthslist[2]
                                import_Data[0].title6 = item.lengthslist[3]
                            }
                            if (item.lengthslist.length == 5) {
                                import_Data[0].title3 = item.lengthslist[0]
                                import_Data[0].title4 = item.lengthslist[1]
                                import_Data[0].title5 = item.lengthslist[2]
                                import_Data[0].title6 = item.lengthslist[3]
                                import_Data[0].title7 = item.lengthslist[4]
                            }
                            if (item.lengthslist.length == 6) {
                                import_Data[0].title3 = item.lengthslist[0]
                                import_Data[0].title4 = item.lengthslist[1]
                                import_Data[0].title5 = item.lengthslist[2]
                                import_Data[0].title6 = item.lengthslist[3]
                                import_Data[0].title7 = item.lengthslist[4]
                                import_Data[0].title8 = item.lengthslist[5]
                            }
                             }
                            item.printMeimport_Data = import_Data
                            item.printMeimport_Data=item.printMeimport_Data.concat(this.printMeimport_Data)
                        })
                        this.printList=res.data;return
                       
                    }
                    
                }else{
                    this.$notify.error({ title: '错误',message: res.info||'获取数据失败'});
                }
        },
          // 拼接段数选择
          Splicingsegments_numberchange(e) {
            let [numlist, arrlist, arr, gp_tableHand, Schematicdata, import_Data,seamremarksList,weldingseam] = [[100, 50, 33.33, 25, 20, 16.66], [], ['A', 'B', 'C', 'D', 'E', 'F'], [
                {
                    lm: '集箱编号',
                    zd: 'title1'
                }, {
                    lm: 'L',
                    zd: 'title2'
                }
            ], [], [],[],[]]
            for (let index = 0; index < e; index++) {
                arrlist.push({ name: arr[index] })
                seamremarksList.push('')
                weldingseam.push({name:Number(index+1)+'H'})
            }
            this.circumferential_number=1
            this.weldingseam=weldingseam
            this.seamremarksList=seamremarksList
            this.seamremarksnumber=0 //焊缝备注选择的下标
            this.seamremarks='' //焊缝备注输入字段
            this.Schematicdata = arrlist
            this.Schematicdata_right = arrlist
            this.circumferential_width = numlist[e - 1]
            this.Schematicdata.forEach((element, index) => {
                Schematicdata.push({
                    lm: element.name,
                    zd: 'title' + Number(index + 3)
                })
            });
            gp_tableHand = gp_tableHand.concat(Schematicdata)
            this.gp_tableHand = gp_tableHand
            this.gp_tableHand.forEach((item, index) => {
                let data = {}
                for (let i = 0; i < this.gp_tableHand.length; i++) {
                    data['title' + Number(i + 1)] = ''
                }
                if (index < 2) {
                    import_Data.push(data)
                }
            })
            import_Data.forEach((item, index) => {
                if (index == 0) {
                    item.title1 = '-'
                }
                if (index == 1) {
                    item.title1 = '重量(吨)'
                }
            })
            this.import_Data = import_Data
            this.import_Data[0].title2 = this.Totallength
            this.subsectionnummber = 0
            if(this.selectlistform.layoutstatus==0){
                this.Splicingdata.forEach((item)=>{
                        let nums=e==0?0:e
                        item.momhjmanhour=Number(item.momhjmanhour2)/(this.nos-1)
                        item.momhjmanhour=item.momhjmanhour*Number(this.Splicingsegments_number-1)
                        item.momhjmanhour=item.momhjmanhour.toFixed(2)
                        item.momhjmanhour=Math.ceil(item.momhjmanhour)
                    })
            }else{
                this.Splicingdata.forEach((item)=>{
                        item.momhjmanhour=item.momhjmanhour||0
                        item.momhjmanhour=item.momhjmanhour.toFixed(2)
                        item.momhjmanhour=Math.ceil(item.momhjmanhour)
                    })
            }
         
        },
        // 关闭弹窗
        print_close(e){
            this.printdialog=e==true?true:false
        },
    // 打印弹窗头部表格样式
    print_tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:30px;font-weight: 600;font-size:14px";
      }
    },
    // 确定打印打印功能
    printContent() {
        if(this.printList.length==0){
            this.$message.error({ message: '暂无可打印的数据！' }); return
        }else{
            this.$print(this.$refs.printMe); 
        }
     
    },
    },
    //周期================
    created() {
       
    },
    mounted() {
  
    },
    destroy() { },
  };
  </script>
  <style >
  .workcenter {
    width: 100%;
    position: absolute;
    top: -14px;
    left: 0%;
    height: 80px;
}

.workout_and_venter_view {
    width: 100px;
    position: relative;
    text-align: center;
}

.workout_and_shuright {
    position: absolute;
    /* background-color: #000; */
    border-left: 2px solid #000;
    /* width: 2%; */
    height: 15px;
    right: 0%;
    top: 50%;
    transform: translate(-50%, -50%);
}

.workout_and_shu {
    position: absolute;
    /* background-color: #000; */
    border-left: 2px solid #000;
    /* width: 2px; */
    height: 15px;
    left: 0%;
    top: 50%;
    transform: translate(-50%, -50%);
}

.workout_and_view {
    position: absolute;
    width: 100%;
    border: 1px solid #000;
    margin: auto;
    margin-top: 25px;
    margin-bottom: 20px;

}

.workout_and_view2 {
    position: relative;
    width: 85%;
    margin: auto;
    margin-bottom: 30px;
    margin-top: 20px;
}

.workout_and {
    width: 14%;
    text-align: center;
}
  /* 表格边框 */
  ::v-deep table {
  border-collapse: collapse;
  border: 1px solid black;
}
 
/* 表格内容边框 */
::v-deep td, th {
  border: 1px solid black;
}

.processes{
  font-size: 15px;
  font-weight: 500;
  width: 96%;
  border-bottom: 1px solid #999;
  margin-bottom: 10px
}
.workout_left_headerview1>div>span{
    font-weight: 600
}
.workout_left_headerview1 {
    margin-right: 30px;
    margin-bottom: 15px;
    align-items: center;
}

.workout_left_header {
    display: flex;
    flex-wrap: wrap;
    border-bottom: 1px solid #dfdddd;
}


.topelement_num2 {
  position: absolute;
  top: -27px;
  left: 1px;
  text-decoration: underline;
}

.topelement2 {
  width: 15px;
  border-top: 1px solid #cfcbcb;
  transform: rotate(-45deg);
  position: absolute;
  left: -3px;
  top: -6px;
}
.topelement_num>div,.topelement_num2>div{
  position: absolute;
  left: 0;
  top: -15px;
  width: 60px;
  text-align: left;
  font-size: 13px;
}
.topelement_num {
  position: absolute;
  top: -27px;
  right: -10px;
  text-decoration: underline;
}

.topelement {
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

.Schematic_center_view>div:nth-child(1) {
  width: 100%;
  height: 35px;
  background-color: #f1efef;
  border-bottom: 1px solid #999;
  position: relative;
}

.Schematic_center_view>div:nth-child(2) {
  width: 100%;
  height: 50px;
  border-bottom: 1px solid #999;
  position: relative;
}

.Schematic_center_view {
  /* width: 20%; */
  border-right: 1px solid #999;
  height: 100px;
  position: relative;
  text-align: center;
}

.Schematic_diagrambottom>div {
  width: 100%;
  border-top: 1px solid #999;
}

.Schematic_diagrambottom {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  position: absolute;
  left: 0;
  bottom: 0px;
}

.Schematic_diagram {
  width: 98%;
  height: 140px;
  margin: auto;
  border-top: 1px solid #999;
  border-left: 1px solid #999;
  border-right: 1px solid #999;
  margin-top: 30px;
  position: relative;
  display: flex;
}

.Schematic_diagram_view {
  display: flex;
  justify-content: center;
  height: 170px;
  /* border: 1px solid #f5f4f4; */
  width: 96%;
  margin: auto;
}

.workout_left_view {
  width: 55%;
}

.workout_right_view {
  width: 44%;
  padding-top: 20px;
  font-size: 13px
}

.printMe_headertitle {
  font-size: 17px;
  font-weight: 600;
  width: 12%;
  display: flex;
  align-items: center;
  justify-content: center
}

.printMe_header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-bottom: 2px;
  border-bottom: 1px solid #999
}

.printMe_view {
  width: 100%;
  border: 1px solid #999;
  padding-bottom: 10px;
}
  </style>