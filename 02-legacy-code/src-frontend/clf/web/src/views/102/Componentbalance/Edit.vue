<template>
    <div>
        <modals ref="modal" modal_title="整部件外协外委"   style="padding-top: 0" save_title="确 定"  @cancellation="cancellation"
            top="4vh" modal_width="90%" @save="saveclick(1)" >
           <!-- 表格列表 -->
           <VTable :columns="columns" :tableData="tableData" @selection-change="handleSelectionChange" :height="tableHeight">
            <template slot-scope="{row}" slot="outSourcingFactory"> 
                 <el-select
                    style="width: 98%"
                    v-model="row.outSourcingFactory"
                    filterable
                    clearable
                    size="mini"
                    placeholder="协作单位"
                  >
                    <el-option
                      v-for="(item, index) in workshopList" :key="index"
                      :label="item.momFactoryShortName"
                      :value="item.momFactoryName"
                    ></el-option>
                </el-select>
            </template>
            <template slot-scope="{row}" slot="workshop"> 
                 <!-- <el-input  style="width: 98%" v-model="row.workshop" clearable placeholder="出产单位"
                size="mini"></el-input>  -->
                  <el-select
                    style="width: 98%"
                    v-model="row.workshop"
                    filterable
                    clearable
                    size="mini"
                    placeholder="出产单位"
                  >
                    <el-option
                      v-for="(item, index) in workshopList" :key="index"
                      :label="item.momFactoryShortName"
                      :value="item.momFactoryShortName"
                    ></el-option>
                </el-select>
            </template>
            <template slot-scope="{row}" slot="weight"> 
                 <el-input  style="width: 98%" @input="(val) => filterNumber(val, row, 1,'weight')" v-model="row.weight" clearable placeholder="重量(kg)"
                size="mini"></el-input>
            </template>
            <template slot-scope="{row}" slot="groupid"> 
                 <el-select
                    style="width: 98%"
                    v-model="row.groupid"
                    filterable
                    clearable @change="groupidchange(row)"
                    size="mini"
                    placeholder="班组"
                  >
                    <el-option
                      v-for="(item, index) in groupList" :key="index"
                      :label="item.momTeamName"
                      :value="item.id"
                    ></el-option>
                </el-select>
            </template>
            <template slot-scope="{row}" slot="addrecipient"> 
            <el-select
                style="width: 98%"
                v-model="row.addrecipient"
                filterable
                clearable 
                multiple  
                remote 
                reserve-keyword 
                :remote-method="(val) => get_allUser(val, row)"
                size="mini"
                placeholder="添加签收人"
                value-key="id"
            >
                <!-- 使用当前行独立的userOptions，不再全局userList -->
                <el-option
                v-for="(item) in row.userOptions" 
                :key="item.id"
                :label="item.label"
                :value="item"
                ></el-option>
            </el-select>
            </template>
             <template slot-scope="{row}" slot="illustrate"> 
                 <el-input  style="width: 98%" type="textarea" :rows="1" v-model="row.illustrate" clearable placeholder="说明"
                size="mini"></el-input>
            </template>
            <template slot-scope="{row}" slot="remark"> 
                 <el-input  style="width: 98%" type="textarea" :rows="1" v-model="row.remark" clearable placeholder="备注"
                size="mini"></el-input>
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
    name: "detail",
    components: {
        modals,
        VTable,
    },

    data() {
            return {
                userList:[], //用户列表
                handleRowClickdata:{}, //选中的行数据
               workshopList:[], //车间列表
               productionWorkshop:'',  //更换车间选择的值
               tableids:[], //选中的行数据
               groupList:[], //班组列表
               innerHeight:'',
               tableData: [], //表格数据
               columns: [
                {
                  align: 'center',
                  width: '120px',
                  prop: 'productname',
                  label: '项目名称',
                },
                {
                  align: 'center',
                  width: '120px',
                  prop: 'worknumber',
                  label: '工号',
                },
                {
                    align: 'center',
                  prop: 'partslistnumber',
                  width: '120px',
                  label: '部件图号',
                },
                {
                    align: 'center',
                    width: '120px',
                  prop: 'partcnname',
                  label: '产品名称',
                },
                {
                    align: 'center',
                  slot: 'outSourcingFactory',
                  label: '协作单位',
                  width: '160px'
                },
                {
                  align: 'center',
                  slot: 'workshop',
                  width: '160px',
                  label: '出产单位',
                },
                {
                    align: 'center',
                  slot: 'groupid',
                  width: '160px',
                  label: '班组',
                },
                {
                  align: 'center',
                  prop: 'recipientNames',
                  width: '160px',
                  label: '签收人',
                },
                {
                  align: 'center',
                  slot: 'addrecipient',
                  width: '220px',
                  label: '添加签收人',
                },
                {
                  align: 'center',
                  slot: 'weight',
                  width: '160px',
                  label: '重量(kg)',
                }
                ,
                {
                  align: 'center',
                  slot: 'illustrate',
                  width: '160px',
                  label: '说明',
                },
                {
                  align: 'center',
                  slot: 'remark',
                  width: '160px',
                  label: '备注',
                }
              ], //表格列配置
            };
        },
    computed: {},
    watch: {},
    mounted() {
       // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
        return (() => {
            this.tableHeight = window.innerHeight - 220 + 'px'
        })()
        }
    },
    created() {
        this.tableHeight = window.innerHeight - 220 + 'px'
    },
    methods: {
      // 获取班组信息
        get_groupList() {
        let datas = { datalist: [{name:'MomTeamName',value:'外协外委',Compare:6}], IsUsePagination: false };
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/bzgllist_frm/extension/filter",
            this.$axiosdata(datas)).then((res) => {
                if (res.status == 200) {
                    this.groupList = res.data.returnValue.result;
                }
            });
        },
        // 查询班组下的人员
        groupidchange(row) {
            row.recipient = '';
            row.recipientNames = '';
        let datas = {
            FilterConditions: [
            {
                filterField: "ParentID",
                value: row.groupid,
                lbracket: "",
                rbracket: "",
                relation: 0,
                compare: 0,
                expresstype: 0,
            },
            ],
            SortConditions: [],
            IsUsePagination: false,
            Pagination: {
            PageIndex: 1,
            PageSize: 200,
            PageCount: 0,
            TotalCount: 0,
            },
        };
        this.$http.put("/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter=" +
                JSON.stringify(datas),
            { dataChange: [], variableChange: null }
            ).then((res) => {
            if (res.status == 200) {
                row.recipient = res.data.returnValue.result.map(item => item.momEmployeeID.momEmployeeID).join(',');
                row.recipientNames = res.data.returnValue.result.map(item => item.momEmployeeID.momEmployeeID_Name).join(',');
            }
            });
        },
      
        // 新增第二个参数 row
        get_allUser(codeOrName, row) {
            let datas = {
                pageIndex: 1,
                pageSize: 20,
                withPermission: true,
                withAllOrg: true,
                withAllGroup: true,
                notGetCurrentUser: true,
                notGetInit: true,
                authOp: "UserManage",
                showOrgAllPath: true,
                queryMode: "0003",
                codeOrName: codeOrName || ''
            };

        this.$http.get("/api/runtime/sys/v1.0/users?param="+JSON.stringify(datas)).then((res) => {
            if (res.status == 200) {
                if(!row){return;}
                res.data.data.forEach((item) => {
                item.label = item.name + "(" + item.sysOrgName + ")";
            });
            let newList = res.data.data || [];
            const selectedItems = row.addrecipient || [];
            let finalList = [...selectedItems, ...newList];

            const resMap = {};
            finalList = finalList.filter(item => {
                if (!item.id) return false;
                if (!resMap[item.id]) {
                resMap[item.id] = true;
                return true;
                }
                return false;
            });
            // 赋值给当前行独立数组，各行互不干扰
            this.$set(row, 'userOptions', finalList);
            } else {
            this.$set(row, 'userOptions', []);
            }
        });
        },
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
            // row.weldTotalNum = num * hfxs;

            // ==============================================
            // 🔥🔥🔥 终极绝杀：强制整个表格重新渲染
            // ==============================================
            // this.tableData2 = JSON.parse(JSON.stringify(this.tableData2));
        },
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
        // 表格选择事件
        handleSelectionChange(val) {
            this.tableids = val;
        },
        // 保存     1整部件外协 2整部件外委
        saveclick(type){
            let arrlist=JSON.parse(JSON.stringify(this.tableData));
            for (let i = 0; i < arrlist.length; i++) {
            let item = arrlist[i];
            // 1、字段校验，有错直接终止
            if (!item.outSourcingFactory) {
                this.$message({ type: "error", message: "请选择第" + (i + 1) + "行协作单位！" });
                return;
            }
            if (!item.workshop) {
                this.$message({ type: "error", message: "请输入第" + (i + 1) + "行出产单位！" });
                return;
            }
            if (!item.weight) {
                this.$message({ type: "error", message: "请输入第" + (i + 1) + "行重量！" });
                return;
            }

            // 2、当前行内部拼接签收人ID、姓名，赋值给本行字段
            if (Array.isArray(item.addrecipient) && item.addrecipient.length > 0) {
                const newIds = item.addrecipient.map(u => u.id).join(',')
                const newNames = item.addrecipient.map(u => u.name).join(',')
                // 追加模式：原有内容 + 逗号 + 新内容
                item.recipient = item.recipient ? `${item.recipient},${newIds}` : newIds
                item.recipientNames = item.recipientNames ? `${item.recipientNames},${newNames}` : newNames
                } else {
                // 清空场景按需取舍：如果清空选择则清空本行
                // item.recipient = ''
                // item.recipientNames = ''
                }
            }
           this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/wholePartsOutsourcing",arrlist).then((res) => {
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status ==204) {
                    this.$message.success({ message: '操作成功!' });
                    this.cancellation()
                   this.$emit('saveclick', {});
                }
            });
            
        },
       
        // 初始化
        init(datas) {
            this.$refs.modal.handchange(true);
            // 为每条数据添加缺少的字段
            this.tableData = JSON.parse(JSON.stringify(datas)).map(item => ({
                ...item,
                groupid: '', //班组id
                planType: '', //1:外协 2:外委
                // partsOrderId: '', //部件订单ID
                outSourcingFactory: '', //协作单位
                workshop: item.outputvender || '', //出产单位
                // weight: 0.0, //总重
                illustrate:'',//说明
                addrecipient: [], //添加的签收人ID
                recipient: '', //签收人ID(多个用英文逗号隔开)
                recipientNames: '', //签收人名称(多个用英文逗号隔开)
                remark: '' //备注
            }));
            this.get_workshop()
            this.get_groupList()
            this.get_allUser()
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

::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 10px;
}

::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 10px;
}
.formview{
    padding-bottom: 15px;
}
</style>
