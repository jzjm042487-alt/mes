<template>
    <div>
        <modals ref="modal" modal_title="检验标准" style="padding-top: 0" save_title="确 定" @cancellation="cancellation"
            top="4vh" modal_width="40%" @save="saveclick">
               <!-- <div class="table-header fx-b-c" style="padding: 0px 0 12px 0px">
                    <div class="fx" style="align-items: center"></div>
                    <div class="fx fx-group">
                      <el-button size="mini" @click="additem">新增</el-button>
                    </div>
                </div> -->
           <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight"  :table-data="tableData" >
             <template slot="flawType" slot-scope="{ row }">
                {{row.flawType}}
                <!-- <el-select style="width: 98%" size="mini" @change="flawTypechange(row)"   placeholder="请选择探伤方式" v-model="row.flawType">
                  <el-option v-for="item in tsfsList" :key="item.momTsMethod" :label="item.momTsMethodName" :value="item.momTsMethod"> </el-option>
                </el-select> -->
             </template>
             <template slot="standardCode" slot-scope="{ row }">
                 <el-select style="width: 98%" size="mini"   clearable  placeholder="请选择检验标准" v-model="row.standardCode">
                  <el-option v-for="item in row.standardCodeList" :key="item.value" :label="item.label" :value="item.value"> </el-option>
                </el-select>
             </template>
             <!-- <template slot="action" slot-scope="{ row }">
              <el-button size="mini" :disabled="tableData.length==1" @click="itemchange(row)">删除</el-button>
            </template> -->
          </VTable>
        </modals>

    </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "detail",
    components: {
        modals,
        VTable,
    },

    data() {
        return {
             columns: [
                    {
                    label: "探伤方式",
                    slot: "flawType",
                    align: "center",
                    },
                    {
                    label: "检验标准",
                    slot: "standardCode",
                    align: "center",
                    },
                    
                    // {
                    // label: '操作',
                    // slot: 'action',
                    // width: 100,
                    // align: "center"
                    // },
                ],
           workshopList:[], //车间列表
           productionWorkshop:'',  //更换车间选择的值
           tableData:[], //选中的行数据
           tableHeight: '', //表格高度
           tsfsList:[], //探伤方式列表
        };
    },
    computed: {},
    watch: {},
    mounted() {
         // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
          return (() => {
              this.tableHeight = window.innerHeight - 210 + "px";
          })();
        };
    },
    created() {
         this.tableHeight = window.innerHeight - 210 + "px";
    },
    methods: {
        // 选择探伤方式
        flawTypechange(row){
            row.standardCodeList=[]
            row.standardCode=''
            if(!row.flawType){
                return
            }
            let list=this.tsfsList.filter(item=>item.momTsMethod==row.flawType)
            if(list.length>0){
                let arrlist=list[0].momCheckBZCodeValue.split(',')
                arrlist.forEach(item=>{
                    row.standardCodeList.push({
                        "value":item,
                        "label":item
                    })
                })
            }
         
        },
        // 新增行
        additem(){
            this.tableData.push({
                'ids':util.generateuuid(),
                "flawType": "",
                "standardCode": "",
                "standardCodeList": []
            })
        },
        // 删除行
        itemchange(row){
            let index = this.tableData.indexOf(row);
            this.tableData.splice(index, 1);
        },
          // 获取探伤方式下拉数据
          get_tsfsListdata() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
                if (res.status == 200) {
                  this.tsfsList = res.data.returnValue.result
                  this.get_detaildata()
                }
            });
           },
           // 获取维护过的数据
          get_detaildata() {
            let loading = this.$loading({lock: true,});
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedWeldModel/104/flawTypeStandard/"+this.handleRowClickdata.id).then((res) => {
                loading.close()
                if(res.status==200||res.status==204){ 
                        if(!res.data){
                            this.$message({type: "error",message: "请先维护探伤委托！"});return
                        }
                        // 根据flawType的首字母排序
                        res.data.sort((a,b)=>{
                            let fa=(a.flawType||'').charAt(0).toUpperCase()
                            let fb=(b.flawType||'').charAt(0).toUpperCase()
                            if(fa<fb) return -1
                            if(fa>fb) return 1
                            return 0
                        })
                        res.data.forEach(item=>{
                            item.ids=item.id
                            // 根据flawType匹配tsfsList中的momTsMethod，获取对应的momCheckBZCodeValue
                            item.standardCodeList=[]
                            if(item.flawType){
                                let list=this.tsfsList.filter(t=>t.momTsMethod==item.flawType)
                                if(list.length>0){
                                    let arrlist=list[0].momCheckBZCodeValue.split(',')
                                    arrlist.forEach(code=>{
                                        item.standardCodeList.push({
                                            "value":code,
                                            "label":code
                                        })
                                    })
                                }
                            }
                        })
                        this.tableData = res.data || [];
                    }
            });
        },
        // 更改车间保存
        saveclick(){
            if(this.tableData.length==0){
                this.$message({type: "error",message: "暂无可保存的数据"});return
            }
            const existFlawMap = new Map();
            for (let index = 0; index < this.tableData.length; index++) {
            const item = this.tableData[index];
            if (item.flawType == '') {
                this.$message({ type: "error", message: "请选择第" + (index + 1) + "行的探伤方式！" });
                return;
            }
            if (item.standardCode == '') {
                this.$message({ type: "error", message: "请选择第" + (index + 1) + "行的检验标准！" });
                return;
            }
            if (existFlawMap.has(item.flawType)) {
                const firstRow = existFlawMap.get(item.flawType);
                this.$message({
                type: "error",
                message: `探伤方式【${item.flawType}】重复！第${firstRow}行与第${index+1}行不能相同`
                });
                return;
            }
            existFlawMap.set(item.flawType, index + 1);
            }
            let datas=this.tableData.map(item=>{
                return {
                    "id":item.id||'',
                    "flawType":item.flawType,
                    "standardCode":item.standardCode,
                    "partsOrderId":this.handleRowClickdata.id
                }
            })
            this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedWeldModel/104/flawTypeStandard",datas).then((res) => {
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status != 500&&res.status!=403) {
                    this.$message.success({ message: '保存成功!' });
                    this.cancellation()
                    this.$emit('Testingmethodsave', {});
                }
            });
        },
       
        // 初始化
        init(datas) {
            this.handleRowClickdata={...datas}
            this.$refs.modal.handchange(true);
            // this.get_detaildata()
            this.get_tsfsListdata()
        },

        // 查看弹窗弹窗取消
        cancellation(e) {
            this.tableData = []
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
.header_view>div>span{
    font-weight: 600;
}
.header_view>div {
    margin-right: 20px;
    margin-bottom: 10px;
}
.header_view>div>div{
   text-align: right;
}
::v-deep .el-tabs__header {
    margin: 0;
}

/* 穿透 Element 样式，给目标行的单元格加底部内边距 */
::v-deep .el-table .target-row>td {
    padding-top: 15px !important;
    padding-bottom: 15px !important;
    border-top: 1px dashed #5a5656;
    // border-bottom: 1px dashed #5a5656;
}

/* 关键：使用::v-deep 穿透scoped */
.tree-container {
    ::v-deep .el-tree-node.is-current>.el-tree-node__content {
        background-color: var(--color) !important;
        /* 更深的蓝色，可自定义 */
        color: #ffffff !important;
        /* 文字白色，对比更明显 */
        font-weight: bold !important;
        background-clip: content-box;
        /* 可选：防止背景溢出 */
    }

    /* 可选：优化hover样式，保持视觉统一 */
    ::v-deep .el-tree-node__content:hover {
        background-color: #e6f0ff !important;
    }
}

::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 10px;
}

::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 10px;
}

.bujian_header>div>span:nth-child(1) {
    font-weight: 600;
}

.bujian_header>div {
    padding-right: 50px;
    padding-bottom: 5px;
}

.bujian_headers {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    justify-content: flex-start;
    margin-bottom: 15px;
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
</style>
