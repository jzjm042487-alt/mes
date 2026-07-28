<template>
    <div>
        <modals ref="modal" modal_title="更改车间" style="padding-top: 0" save_title="确 定" @cancellation="cancellation"
            top="10vh" modal_width="35%" @save="saveclick">
            <div class="fx" style="align-items: center;padding-bottom: 30px;">
           <span style="color: red;">*</span> 更换车间：
            <el-select
                style="width: 80%"
                v-model="productionWorkshop"
                filterable
                clearable
                size="small"
                placeholder="车间"
              >
                <el-option
                  v-for="(item, index) in workshopList" :key="index"
                  :label="item.momFactoryShortName"
                  :value="item.id"
                ></el-option>
              </el-select>
          </div>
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
           workshopList:[], //车间列表
           productionWorkshop:'',  //更换车间选择的值
           tableids:[], //选中的行数据
        };
    },
    computed: {},
    watch: {},
    mounted() {
       
    },
    created() {
        
    },
    methods: {
        // 获取车间数据
        get_workshop() {
            let datas = {
                datalist: [],
                IsUsePagination: false,
            };
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
                if (res.status == 200) {
                    this.workshopList = res.data.returnValue.result;
                } else {
                    this.workshopList = [];
                }
            });
        },
        // 更改车间保存
        saveclick(){
            if(!this.productionWorkshop){
                this.$message({type: "error",message: "请选择车间！"});return
            }
            this.$confirm('确定要更改车间吗?', '温馨提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
            }).then(() => {
                
                let arr = this.tableids.map(item => {
                    return {
                        "ChangeType": "Modify",
                        "ChangeInfo": {
                            "DataId": item.id,
                            "momWorkshopld": this.productionWorkshop // 修正：ld -> Id（拼写错误）
                        }
                    };
                });
                let datas = {
                    "dataChange": arr
                }
            this.$Loading.service();
            this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm",datas).then((res) => {
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                this.$message.success({ message: '保存成功!' });
                this.cancellation()
                 this.$emit('saveclick', {});
                }
            });
            }).catch(() => {

            });
            
        },
       
        // 初始化
        init(datas) {
            this.$refs.modal.handchange(true);
            this.tableids = datas
            this.get_workshop()
        },

        // 查看弹窗弹窗取消
        cancellation(e) {
            this.productionWorkshop=''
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
