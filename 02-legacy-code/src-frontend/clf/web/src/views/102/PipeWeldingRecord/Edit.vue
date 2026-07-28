<template>
    <div>
        <modals ref="modal" :modal_title="modal_title" style="padding-top: 0" save_title="确 定" @cancellation="cancellation"
            top="4vh" modal_width="90%" @save="saveclick">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="addform" label-width="100px" @submit.native.prevent class="fx fx-warp">
                    <div class="flex header_view" style="padding: 0;margin-bottom: 0;">
                        <div>
                            工号：
                            <el-input :disabled="handleRowClickdata.update" style="width: 160px" v-model="addform.jobNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                        </div>
                        <div>
                            部件图号：
                            <el-input style="width: 160px" :disabled="handleRowClickdata.update" v-model="addform.partsDrawingNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                        </div>
                        <div>
                            制造分厂：{{ addform.manufactureBranch }}
                        </div>
                    </div>
                </el-form>
                <div><el-button size="mini" :disabled="handleRowClickdata.update" @click.stop="addformclick">新增</el-button></div>
            </div>
            <VTable :isBorder="true" isType="" :columns="columns2" ref="multipleTable2" :height="tableHeight"
                :table-data="tableData2">
                 <template slot="weldSeamPosition" slot-scope="{ row }">
                    <el-input style="width: 98%" :disabled="handleRowClickdata.update" v-model="row.weldSeamPosition" clearable placeholder="焊缝位置(编号)"
                        size="mini"></el-input>
                </template>
                <template slot="weldJointNum" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 2, 'weldJointNum')" :data-row="row" maxlength="6"
                        style="width: 96%" :disabled="handleRowClickdata.update" v-model="row.weldJointNum" clearable placeholder="焊接头数"
                        size="mini"></el-input>
                </template>
                 <template slot="weldWireMarkSpec" slot-scope="{ row }">
                    <el-input style="width: 98%" :disabled="handleRowClickdata.update" v-model="row.weldWireMarkSpec" clearable placeholder="牌号规格"
                        size="mini"></el-input>
                </template>
                 <template slot="weldMaterialCheckNo" slot-scope="{ row }">
                    <el-input style="width: 98%" :disabled="handleRowClickdata.update" v-model="row.weldMaterialCheckNo" clearable placeholder="焊材检验编号"
                        size="mini"></el-input>
                </template>
                 <template slot="actualPreheatTemp" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1, 'actualPreheatTemp')" :data-row="row" maxlength="7"
                        style="width: 96%" :disabled="handleRowClickdata.update" v-model="row.actualPreheatTemp" clearable placeholder="实际预温度"
                        size="mini"></el-input>
                </template>
                  <template slot="actualWeldCurrent" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1, 'actualWeldCurrent')" :data-row="row" maxlength="7"
                        style="width: 96%" :disabled="handleRowClickdata.update" v-model="row.actualWeldCurrent" clearable placeholder="实际焊接电流"
                        size="mini"></el-input>
                </template>
                  <template slot="actualWeldVoltage" slot-scope="{ row }">
                    <el-input :disabled="handleRowClickdata.update" @input="(val) => filterNumber(val, row, 1, 'actualWeldVoltage')" :data-row="row" maxlength="7"
                        style="width: 96%" v-model="row.actualWeldVoltage" clearable placeholder="实际焊接电压"
                        size="mini"></el-input>
                </template>
                 <template slot="surfaceQuality" slot-scope="{ row }">
                        <el-radio :disabled="handleRowClickdata.update" v-model="row.surfaceQuality" label="0">符合</el-radio>
                    <el-radio :disabled="handleRowClickdata.update" v-model="row.surfaceQuality" label="1">不符合</el-radio>
                </template>
                 <template slot="welderStampSign" slot-scope="{ row }">
                    <el-input :disabled="handleRowClickdata.update" style="width: 98%" v-model="row.welderStampSign" clearable placeholder="焊工签名"
                        size="mini"></el-input>
                </template>
                <template slot="weldDate" slot-scope="{ row }">
                    <el-date-picker :disabled="handleRowClickdata.update" style="width: 98%" v-model="row.weldDate" size="mini" type="datetime"
                        placeholder="选择日期">
                    </el-date-picker>
                </template>
                <template slot="action" slot-scope="{row}">
                    <el-button size="mini" :disabled="handleRowClickdata.update" @click.stop="deleteclick(row)">删除</el-button>
                </template>
            </VTable>
        </modals>

    </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "Editdetail",
    components: {
        modals,
        VTable,
    },

    data() {
        return {
            modal_title:'',
            handleRowClickdata: {}, //主列表行点击数据
             columns2: [
                {
                    label: '焊缝位置(编号)',
                    width: '150',
                    slot: 'weldSeamPosition',
                    align: "center",
                },
                {
                    label: '焊接头数',
                    width: '150',
                    slot: 'weldJointNum',
                    align: "center"
                },
                {
                    label: '牌号规格',
                    width: '150',
                    slot: 'weldWireMarkSpec',
                    align: "center"
                },
                {
                    label: '焊材检验编号',
                    width: '150',
                    slot: 'weldMaterialCheckNo',
                    align: "center"
                },
                {
                    label: '预热温度(实际施焊)',
                    width: '150',
                    slot: 'actualPreheatTemp',
                    align: "center"
                },
                {
                    label: '电流A(实际施焊)',
                    width: '150',
                    slot: 'actualWeldCurrent',
                    align: "center"
                },
                {
                    label: '电压V(实际施焊)',
                    width: '150',
                    slot: 'actualWeldVoltage',
                    align: "center"
                },
                {
                    label: '焊缝表面质量',
                    width: '160',
                    slot: 'surfaceQuality',
                    align: "center"
                },
                {
                    label: '焊工签名(钢印)',
                    width: '150',
                    slot: 'welderStampSign',
                    align: "center"
                },
                {
                    label: '施焊日期',
                    width: '200',
                    slot: 'weldDate',
                    align: "center"
                },
                {
                    label: '操作',
                    slot: 'action',
                    fixed: 'right',
                    width: '100',
                    align: "center"
                },
            ],
            // 新增、修改提交参数
            tableData2: [],
            addform: {
                id: '',
                jobNumber: '', //工号
                partsDrawingNumber: '', //部件图号
                manufactureBranch: '', //制造分厂
            },
            tableHeight: "",
        };
    },
    computed: {},
    watch: {},
    mounted() {
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
            return (() => {
                this.tableHeight = window.innerHeight - 240 + "px";
            })();
        };
    },
    created() {
        this.tableHeight = window.innerHeight - 240 + "px";
    },
    methods: {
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
        row[prpo] = newVal;

        // 3. 计算结果
        // const num = Number(row.sComponentNum || 0);
        // const hfxs = Number(row.hfxs || 0);
        // row[prpo] = num * hfxs;

        // ==============================================
        // 🔥🔥🔥 终极绝杀：强制整个表格重新渲染
        // ==============================================
        this.tableData2 = JSON.parse(JSON.stringify(this.tableData2));
        },
        // 弹窗删除
        deleteclick(row) {
          this.tableData2.splice(this.tableData2.indexOf(row), 1)
        },
        // 弹窗新增
        addformclick() {
          let datas={
            ids:util.generateuuid(),
            weldDate:'',
            weldSeamPosition:'',
            weldWireMarkSpec:'',
            weldMaterialCheckNo:'',
            actualPreheatTemp:'',
            actualWeldCurrent:'',
            actualWeldVoltage:'',
            surfaceQuality:'0',
            welderStampSign:'',
          }
          this.tableData2.push(datas)
        },
         // 根据当前登录人查询车间信息
        getDefaultCJInfo() {
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo").then((res) => {
            if (res.status == 200) {
                if (res.data.status == 200) {
                if (res.data.data && res.data.data.length > 0) {
                this.addform.manufactureBranch=res.data.data[0].momFactoryName
                } else {
                    this.$message({
                    type: "error",
                    message: "暂无查询到相关车间信息，请先配置人员辅助信息",
                    });
                }
                }
            }
            });
        },
         // 查询明细数据
        getqueryWeldBaseParamList() {
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldBaseParamList",{
            parentId:this.handleRowClickdata.id,
        }).then((res) => {
            if (res.status == 200) {
                if (res.data.status == 200) {
                   this.tableData2=res.data.data||[]
                }else {
                    this.$message({
                    type: "error",
                    message: res.data.info||'查询失败!'+res.data.status,
                    });
                }
            }
            });
        },
        // 1保存
        saveclick(e) {
            if(this.handleRowClickdata.update){
                this.cancellation();return
            }
            if(!this.addform.jobNumber){
                this.$message({ type: "error", message: "请输入工号!" });
                return;
            }
            if(!this.addform.partsDrawingNumber){
                this.$message({ type: "error", message: "请输入部件图号!" });
                return;
            }
             if (this.tableData2.length == 0) {
                this.$message({ type: "error", message: "暂无可保存的数据!" });
                return;
            }
            this.addform = util.funtrim(this.addform);
             let loadingInstance = this.$Loading.service();
             this.tableData2.forEach(item => {
                item.weldDate = item.weldDate ? util.datachange(item.weldDate) : ''
             })
             let datas = {
                id:this.addform.id||'',
                jobNumber: this.addform.jobNumber,
                partsDrawingNumber: this.addform.partsDrawingNumber,
                manufactureBranch: this.addform.manufactureBranch,
                weldBaseParamList:this.tableData2
             }
            this.$http.post("api/dgmompt/dgmomgl/v1.0/Material/addWeldReport",datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.status==200){
                        this.$message({ type: "success", message: '保存成功！'});
                         this.cancellation()
                         this.$emit('saveclick', {});
                    }else{
                        this.$message({ type: "error", message: res.data.info||'保存失败!'+res.data.status});
                    }
                } 
            });
        },
       
        // 初始化
        init(datas) {
            this.$refs.modal.handchange(true);
            this.handleRowClickdata = { ...datas };
            this.addform.id=datas.id||''
            this.addform.jobNumber=datas.jobNumber||''
            this.addform.partsDrawingNumber=datas.partsDrawingNumber||''
            if(datas.update){
                this.modal_title='查看'
            }else{
                this.modal_title=datas.id?'编辑':'新增'
            }
            this.getDefaultCJInfo();
            if(datas.id){
                 this.getqueryWeldBaseParamList();
            }
        },

        // 查看弹窗弹窗取消
        cancellation(e) {
            this.tableData2=[]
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
