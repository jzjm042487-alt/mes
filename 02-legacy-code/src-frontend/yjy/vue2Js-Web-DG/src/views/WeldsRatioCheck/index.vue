
<template>
    <div >
        <div id="spmain">
        <!-- 搜索条件 -->
        <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
            <div>
                <el-form-item label="部件类型">
                    <el-select v-model="formInline.partTypeId" clearable filterable @change="search_click" placeholder="部件类型">
                        <el-option v-for="item in partTypeList" :key="item.id" :label="item.type" :value="item.id">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="焊缝类型">
                    <el-select v-model="formInline.weldTypeId" filterable clearable  @change="search_click" placeholder="焊缝类型">
                        <el-option v-for="item in weldTypeList" :key="item.id" :label="item.momweldtypename" :value="item.id">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="制造标准">
                    <el-select v-model="formInline.facStandardId" filterable clearable  @change="search_click" placeholder="制造标准">
                        <el-option v-for="item in momLLevelCodeList" :key="item.id" :label="item.momLLevelCode" :value="item.id">
                        </el-option>
                    </el-select>
                </el-form-item>
            </div>
            <el-form-item>
                    <button class="btn bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">筛选</button>
                </el-form-item>
        </el-form>
        <!-- 标题 -->
        <div  style="display: flex;justify-content: space-between;">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>部件焊缝类型</h4>
                    </div>
                    <div>
                        <el-button type="primary" class="btn  bgcolor" @click="addData_click">新增</el-button>
                        <el-button type="primary" class="btn  bgcolor" :disabled="Selectdata.length!=1" @click="dataWH_click('edit')">探伤比例维护</el-button>
                        <!-- <el-button type="primary" class="btn  bgcolor" @click="dataWH_click('see')">探伤比例查看</el-button> -->
                    </div>
                </div>   
            </div>
         <div class="maindatasty">
            <div id="spmain" class="bordermain f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <!-- 数据焊缝抽检比例 -->
                <VTable :isBorder="true" isType="selection" height="74vh" :loading="loading" :columns="columns" :table-data="tableData"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @selection-change="handleSelectionChange">
                    <template slot="momstate" slot-scope="{row}">
                        <el-tag v-if="row.momstate == 0" type="success" effect="dark"> 启用</el-tag>
                        <el-tag v-else-if="row.momstate == 1" type="danger" effect="dark">已停用</el-tag>
                        <span v-else>-</span>
                    </template>
                    <template slot="option" slot-scope="{row}">
                        <div>
                        <!-- <el-button type="primary" class="btn  bgcolor" @click.stop="EditData_click(row)">编辑</el-button> -->
                        <el-button type="primary" class="btn  bgcolor"
                            @click.stop="StopOpen_click(`${row.momstate == 0 ? 'stop' : 'open'}`,row)">{{ row.momstate == 0 ? '停用' : '启用' }}</el-button>
                        <el-button type="danger" class="btn" @click.stop="StopOpen_click('del',row)">删除</el-button>
                    </div>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 新增删除部件焊缝类型关联 -->
        <WeldsRatioCheckEdit @search_click="search_click" ref="WeldsRatioCheckEdit"></WeldsRatioCheckEdit>
        <!-- 焊缝抽检比例维护 -->
        <WeldsRatioCheckWh @search_click="search_click" ref="WeldsRatioCheckWh"></WeldsRatioCheckWh>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import WeldsRatioCheckEdit from './WeldsRatioCheckEdit'
import WeldsRatioCheckWh from './WeldsRatioCheckWH'
import utils from '@/utils/utils'
import { t } from "vxe-table";
export default {
    components: {
        VTable,
        WeldsRatioCheckEdit,
        WeldsRatioCheckWh
    },
    data() {
        return {
            // 检验标准下拉数据
            momLLevelCodeList:[],
            // 搜索条件
            formInline: { partTypeId: "", weldTypeId: '',facStandardId:'' },//搜索的内容
            // 数据表格加载状态
            loading: false,//表格加载
            // 数据表格表头
            columns: [
                {
                    label: "状态",
                    prop: "momstate",
                    align: "center",
                    slot: 'momstate',
                    width: '90px'
                }, {
                    label: "部件类型",
                    prop: "momparttype",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "焊缝类型",
                    prop: "momweldtypename",
                    align: "center",
                    width: '220px'
                },
                {
                    label: "制造标准",
                    prop: "momllevelcode",
                    align: "center",
                    width: '140px'
                },
                
                {
                    label: "排序序号",
                    prop: "momordernumber",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "焊缝编码",
                    prop: "momweldingcode",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "焊缝工序",
                    prop: "momprocessname",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "重复范围",
                    prop: "momrepeatingrange",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "创建人",
                    prop: "momcreateedit_CREATEDBY",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "创建时间",
                    prop: "momcreateedit_CREATEDON",
                    align: "center",
                    width: '160px'
                },
                {
                    label: "更新人",
                    prop: "momcreateedit_LASTCHANGEDBY",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "更新时间",
                    prop: "momcreateedit_LASTCHANGEDON",
                    align: "center",
                    width: '160px',
                },
                {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    slot: 'option',
                    width: '150px',
                    fixed:'right'

                },
            ],//表格头
            // 数据表格数据//表格数据
            tableData: [],
            //分页
            isPagination: {
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            //多选勾选数据
            Selectdata: [],
            partTypeList: [],
            weldTypeList: [],
        }
    },
    created() {
        //加载数据
        this.get_Manufacturing_standards()
        this.getmindata()
        this.getselecdata()
    },
    methods: {
        async getselecdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/queryPartType',)
            this.partTypeList = res.data.partType
            this.weldTypeList = res.data.weldType
        },
        //停用启用删除
      async  StopOpen_click(type,row) {
            let obj = {id: row.id, momdatastate: 0, momstate:0, }   
            if (type == 'stop') {
                obj.momstate=1
            } else if (type == 'open') {
                obj.momstate=0
            } else if (type == 'del') {
                obj.momdatastate=1
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/updateWeldSamplingProportionStatus',
                {...obj})
                if (res.code == 200) {
                    this.$message({ message: res.msg, type: 'success'});
                    this.search_click()
                } else {
                    this.$message({ message: res.msg, type: 'warning' });
                }
        },
        //新增打开弹框维护
        addData_click() {
            this.$refs.WeldsRatioCheckEdit.init(this.momLLevelCodeList)
        },
        //修改打开弹框维护
        EditData_click(row) {
            this.$refs.WeldsRatioCheckEdit.initedit(row)
        },
        //焊缝抽检比例打开弹框维护
        dataWH_click(type) {
            if (this.Selectdata.length !== 1) {
                return this.$message({
                    message: '请选择一条数据修改',
                    type: 'warning'
                });
            }
            this.$refs.WeldsRatioCheckWh.init(this.Selectdata[0],type,this.momLLevelCodeList)
        },
         // 参数封装方法
      axiosdata(e,f){
        let FilterConditions=[]
        if(e){
          e.datalist.forEach(item=>{
            if(item.Lbracket){
              FilterConditions.push({
                        "FilterField": item.name,   //字段名
                        "Compare": item.Compare,   //默认0  需要模糊查询就传6
                        "Value": item.value,   //参数值
                        "Relation": item.Relation?item.Relation:1,
                        'Lbracket':item.Lbracket,
                        "Expresstype": 0,
                    })
            }else if(item.Rbracket){
              FilterConditions.push({
                        "FilterField": item.name,   //字段名
                        "Compare": item.Compare,   //默认0  需要模糊查询就传6
                        "Value": item.value,   //参数值
                        "Relation": item.Relation?item.Relation:1,
                        'Rbracket':item.Rbracket,
                        "Expresstype": 0,
                    })
            }else{
              FilterConditions.push({
                        "FilterField": item.name,   //字段名
                        "Compare": item.Compare,   //默认0  需要模糊查询就传6
                        "Value": item.value,   //参数值
                        "Relation": item.Relation?item.Relation:1,
                        "Expresstype": 0,
                    })
            }
          
          })
        }
        // relation":0   //如果是最后一个就加上这个
        if(FilterConditions.length>0){
          FilterConditions[FilterConditions.length-1].relation=0
        }
        let datas={
            "entityFilter": {
                "FilterConditions": FilterConditions,
                "SortConditions": f?f:[],
                "IsUsePagination": e?e.IsUsePagination:false,   //是否需要分页
                "Pagination": {
                    "PageIndex": e?e.pageNumber:0,
                    "PageSize": e?e.pageSize:0,
                    "PageCount": 0,
                    "TotalCount": 0
                }
            }
        }
        return datas
      },
        // 获取下拉数据制造标准
        async get_Manufacturing_standards(){
            let data={
            // 手工焊 装配工作中心
            datalist:[
                {name:'MomLevelSort',value:'1',Lbracket:'(', Relation:'2'},
                {name:'MomLevelSort',value:'2',Rbracket:')'}
            ],
            IsUsePagination:false,
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter',this.axiosdata(data))
            // console.log('获取检验标准下拉数据',res)
            if(res.returnValue.result.length>0){
                this.momLLevelCodeList=res.returnValue.result
            }else{
                this.momLLevelCodeList=[]
            }
        },
        //获取主数据
        async getmindata() {
            this.loading=true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/queryWeldSamplingProportion',
                {
                    limitLength: this.isPagination.pageSize,
                    startPage: this.isPagination.pageNumber,
                    ...this.formInline
                })
                if(res.data.weldSamplingProportionList&&res.data.weldSamplingProportionList.length>0){
                    res.data.weldSamplingProportionList.forEach((item,index)=>{
                            if(item.momcreateedit_CREATEDON){
                                item.momcreateedit_CREATEDON=utils.datachange(item.momcreateedit_CREATEDON)
                            }
                            if(item.momcreateedit_LASTCHANGEDON){
                                item.momcreateedit_LASTCHANGEDON=utils.datachange(item.momcreateedit_LASTCHANGEDON)
                            }
                    })
                }
            this.tableData = res.data.weldSamplingProportionList||[]
            this.isPagination.total = res.data.total||0
            this.loading=false
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            this.idsTablelist = e
            let ids = [];
            e.length && e.forEach((item) => {
                ids.push(item.id);
            });
            this.ids = e;
            this.Selectdata = e
        },
        //切换页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.getmindata()
        },
        // 一页显示条数改变一页大小
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        // 搜索
        search_click() {
            this.isPagination.pageNumber = 1
            this.getmindata()
        }
    },


}
</script>
<style scoped lang="less">
#spmain {
    padding: 10px
}

.maindatasty {
     background-color: #f7f7f7; 
    padding: 7px;

    .bordermain {
         background-color: #fff; 
        border-radius: 10px;
        min-height: 700px;
    }
}

.MainHeader {
    font-size: 16px;
    padding: 10px 0 0 10px;
    display: flex;
    justify-content: space-between
}
</style>
