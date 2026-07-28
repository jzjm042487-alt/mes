<template>
    <el-dialog top="4vh" title="焊缝抽检比例维护" :visible.sync="dialogVisible" width="90%" :close-on-click-modal="false" :before-close="handleClose">
        <div v-loading="loadingall">
            <!-- <div class="fx" style="align-items: baseline;">
                <span class="f-title-icon f-text-orna-manage">
                    <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <h4>基础信息</h4>
            </div>
            <el-divider></el-divider> -->
            <el-form :rules="rules" :ref="'formName'" size="mini" :inline="true" :model="formInline">
                <el-form-item label="部件类型:">{{ formInline.momparttype }}
                </el-form-item>
                <el-form-item label="焊缝类型:">{{ formInline.momweldtypename }}
                </el-form-item>
                <el-form-item label="排序顺序:" prop="momordernumber">
                    <el-input style="width: 120px" clearable placeholder="数字类型"
                        oninput="if(!/^[0-9]+$/.test(value)) value=value.replace(/\D/g,'');if(value>100)value=100;if(value<=0)value=null"
                        onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="formInline.momordernumber"></el-input>
                </el-form-item>
                <el-form-item label="焊缝编号:" prop="momweldingcode">
                    <el-input style="width: 120px" clearable placeholder="字母类型" onkeyup="this.value=this.value.replace(/[^a-zA-Z]/g,'')"
                        v-model="formInline.momweldingcode"></el-input>
                </el-form-item>
                <el-form-item label="焊接工序:" prop="momweldprocesses">
                    <el-select clearable filterable v-model="formInline.momweldprocesses" placeholder="焊接工序">
                        <el-option :label="item.momprocessname" :value="item.id" v-for="item in standardProcessList" :key="item.id">
                        </el-option>
                    </el-select>
                </el-form-item>
                <!-- <el-form-item label="重复范围:" prop="momrepeatingrange">
                    <el-radio-group v-model="formInline.momrepeatingrange">
                        <el-radio :label="'部分不可重复'" value="部分不可重复">部分不可重复</el-radio>
                        <el-radio :label="'全局不可重复'" value="全局不可重复">全局不可重复</el-radio>
                    </el-radio-group>
                </el-form-item> -->
                <!-- :disabled="facstandardid==null||facstandardid==''?false:true"  -->
                <el-form-item label="制造标准:" prop="facStandardId">
                    <el-select style="width:280px" v-model="formInline.facStandardId" multiple filterable  clearable placeholder="制造标准">
                        <el-option v-for="item in momLLevelCodeList" :key="item.id" :label="item.momLLevelCode" :value="item.id">
                        </el-option>
                    </el-select>
                </el-form-item>
            </el-form>
            <el-divider></el-divider>
            <div style="display: flex;justify-content: space-between;">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>抽检比例</h4>
                </div>
                <div>
                    <el-button class="btn bgcolor" :disabled="activeName!='1'" :loading="loadingall" @click="synchronous_change">同步</el-button>
                    <el-button class="btn bgcolor" :loading="loadingall" @click="save_click">抽检比例保存</el-button>
                </div>
            </div>
            <el-divider></el-divider>
          <!-- <div style="display: flex;width:100%"> -->
            <el-tabs v-model="activeName" @tab-click="handleClick">
                <el-tab-pane label="免水压" name="0"></el-tab-pane>
                <el-tab-pane label="水压" name="1"></el-tab-pane>
            </el-tabs>
           <div v-if="activeName=='0'">
            <VTable :height="'300px'" :highlightCurrentRow="true" :isBorder="true" @row-click="handleRowClick"
                :loading="loadingBL" :columns="columnsBL" :table-data="tableDataBL1">
                <template slot="nowaterpressure" slot-scope="{row,index}">
                    <span v-if="row.nowaterpressure == 0">是</span>
                    <span v-if="row.nowaterpressure == 1">否</span>
                </template>
                <!-- if(value>100)value=100;if(value<0)value=null -->
                <template slot="selec1" slot-scope="{row,index}">
                    <div @click.stop="stopchange"><el-input v-model="row.momflawdetectionratio" placeholder="请输入数字类型"
                            oninput="if(!/^[0-9]+$/.test(value)) value=value.replace(/\D/g,'');"
                            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                            @change="changeBL(row)" type="number"></el-input></div>
                </template>
                  <template slot="standardid" slot-scope="{row,index}">
                    <div @click.stop="stopchange">
                         <el-select style="width:98%" v-model="row.standardid" filterable @change="standardid_change(row,index)" clearable placeholder="制造标准">
                            <el-option v-for="item in momLLevelCodeList" :key="item.id" :label="item.momLLevelCode" :value="item.id">
                            </el-option>
                        </el-select>
                    </div>
                </template>
                <template slot="selec" slot-scope="{row,index}">
                    <div @click.stop="stopchange">
                        <el-select @change="changeBL(row)" @click.stop="stopchange" filterable clearable v-model="row.momprocessname">
                            <el-option :value="item.id" :label="item.momprocessname" v-for="item in standardProcessList" :key="item.id">
                            </el-option>
                        </el-select>
                    </div>
                </template>
            </VTable>
           </div>
           <div v-if="activeName=='1'">
            <VTable :height="'300px'" :highlightCurrentRow="true" :isBorder="true" @row-click="handleRowClick"
                :loading="loadingBL" :columns="columnsBL" :table-data="tableDataBL2">
                <template slot="nowaterpressure" slot-scope="{row,index}">
                    <span v-if="row.nowaterpressure == 0">是</span>
                    <span v-if="row.nowaterpressure == 1">否</span>
                </template>
                <template slot="selec1" slot-scope="{row,index}">
                    <!-- if(value>100)value=100;if(value<0)value=null -->
                    <div @click.stop="stopchange"><el-input v-model="row.momflawdetectionratio" placeholder="请输入数字类型"
                            oninput="if(!/^[0-9]+$/.test(value)) value=value.replace(/\D/g,'');"
                            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                            @change="changeBL(row)" type="number"></el-input></div>
                </template>
                <template slot="standardid" slot-scope="{row,index}">
                    <div @click.stop="stopchange">
                         <el-select style="width:98%" @change="standardid_change(row,index)" v-model="row.standardid" filterable  clearable placeholder="制造标准">
                            <el-option v-for="item in momLLevelCodeList" :key="item.id" :label="item.momLLevelCode" :value="item.id">
                            </el-option>
                        </el-select>
                    </div>
                </template>
                <template slot="selec" slot-scope="{row,index}">
                    <div @click.stop="stopchange">
                        <el-select @change="changeBL(row)" @click.stop="stopchange" filterable clearable v-model="row.momprocessname">
                            <el-option :value="item.id" :label="item.momprocessname" v-for="item in standardProcessList" :key="item.id">
                            </el-option>
                        </el-select>
                    </div>
                </template>
            </VTable>
           </div>
            <el-divider></el-divider>
            <div style="display: flex;justify-content: space-between;margin-bottom: 10px ;">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>抽检规则</h4>
                </div>
                <div>
                    <el-button type="primary" class="btn  bgcolor" :disabled="!elSelect.id" @click="addRule_click()">新增规则</el-button>
                    <el-button type="primary" class="btn  bgcolor" :disabled="!elSelect.id" @click="saverule_click()">保存规则</el-button>
                </div>
            </div>
            <VTable :isBorder="true" :loading="loadingGZ" height="400px" :columns="columnsGZ" :table-data="samplingRuleList">
                <template slot="option" slot-scope="{row,index}">
                    <el-button type="primary" class="btn" @click="copychange(row)">复制</el-button>
                    <el-button type="danger" class="btn" @click="delCJrule(row,index)">删除</el-button>
                </template>
                <template slot="momdefaultsamplingratio" slot-scope="{row,index}">
                    <el-input clearable placeholder="请输入"
                        oninput="if(!/^[0-9]+$/.test(value)) value=value.replace(/\D/g,'');if(value>100)value=100;if(value<=0)value=null"
                        onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="row.momdefaultsamplingratio"></el-input>
                </template>
                <template slot="momdiameterlowerlimit1" slot-scope="{row,index}">
                    <el-input clearable placeholder="请输入" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="row.momdiameterlowerlimit1"></el-input>
                </template>
                <template slot="momdiameterlowerlimit2" slot-scope="{row,index}">
                    <el-input clearable placeholder="请输入" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="row.momdiameterlowerlimit2"></el-input>
                </template>
                <template slot="momdiameterupperlimit1" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="row.momdiameterupperlimit1"></el-input>
                </template>
                <template slot="momdiameterupperlimit2" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="row.momdiameterupperlimit2"></el-input>
                </template>
                  <template slot="subthicknessmin1" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                        v-model="row.subthicknessmin1"></el-input>
                </template>
                
                <template slot="momgrooveform" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable v-model="row.momgrooveform"></el-input>
                </template>
                <template slot="momweldingmethod" slot-scope="{row,index}">
                    <el-input clearable v-model="row.momweldingmethod"></el-input>
                </template>
                <template slot="mombasematerialid1" slot-scope="{row,index}">
                    <el-cascader :ref="'refSubCat1' + index" :show-all-levels="false" filterable :options="list"
                        v-model="row.mombasematerialid1" @change="handleChange1(row, index)"
                        :props="{ multiple: false, checkStrictly: false, label: 'name', value: 'id', emitPath: false }"
                        clearable></el-cascader>
                </template>
                <template slot="basethicknessmin1" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable 
                        v-model="row.basethicknessmin1"></el-input>
                </template>
                    <template slot="subthicknessmax1" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable 
                        v-model="row.subthicknessmax1"></el-input>
                </template>
                
                <template slot="subthicknessmax2" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable 
                        v-model="row.subthicknessmax2"></el-input>
                </template>
                <template slot="basethicknessmin2" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable 
                        v-model="row.basethicknessmin2"></el-input>
                </template>
                <template slot="" slot-scope="{row,index}">
                    <el-input placeholder="请输入" clearable 
                        v-model="row.subthicknessmax2"></el-input>
                </template>
                <template slot="mombasematerialid2" slot-scope="{row,index}">
                    <el-cascader :ref="'refSubCat2' + index" filterable :show-all-levels="false" :options="list"
                        v-model="row.mombasematerialid2" @change="handleChange2(row, index)"
                        :props="{ multiple: false, checkStrictly: false, label: 'name', value: 'id', emitPath: false }"
                        clearable></el-cascader>
                </template>
            </VTable>
            <el-divider></el-divider>
        </div>
        <!-- <span slot="footer" class="dialog-footer">
            <el-button class="btn   bgcolor" :loading="loadingall" @click="save_click">保存</el-button>
            <el-button class="btn" @click="handleClose" :loading="loadingall">取 消</el-button>
        </span> -->

    </el-dialog>
</template>
  
<script>
import TreeSelect from "@/components/TreeSelect.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
import TkiTree from "@/components/tki-tree/tki-tree.vue";
export default {
    components: {
        VTable,
        TreeSelect,
        TkiTree
    },
    data() {
        return {
            momtsnode:'',
            momtsmethod:'',
            activeName: '0',
            loadingall: false,
            changetableDataBL: [],
            elSelect: {},
            momLLevelCodeList:[], //制造标准下拉数据
            rules: {
                // momordernumber: [
                //     { required: true, message: '请输入排序顺序', trigger: 'blur' },
                // ],
                // momweldingcode: [
                //     { required: true, message: '请输入焊缝编号', trigger: 'blur' },
                // ],
                // momweldprocesses: [
                //     { required: true, message: '请选择焊接工序', trigger: 'blur' },
                // ],
                // momrepeatingrange: [
                //     { required: true, message: '请选择重复范围', trigger: 'blur' },
                // ],
                facStandardId: [
                    { required: true, message: '请选择制造标准', trigger: 'blur' },
                ],
            },
            standardProcessList: [],//探伤工序
            array: '',
            list: [
                {
                    id: '1',// ID
                    name: '上海市',// 显示名称
                    children: [
                        {
                            id: '2',// ID
                            name: '嘉定区',// 显示名称
                            children: [
                                {
                                    id: '3',// ID
                                    name: '江桥镇',// 显示名称
                                    content: '嘉定',//描述
                                    pid: '2',//父id
                                },
                                {
                                    id: '4',// ID
                                    name: '安亭镇',// 显示名称
                                    content: '安亭',//描述
                                    pid: '2',//父id
                                }
                            ], //子级字段名
                            content: '嘉定',//描述
                            pid: '1',//父id
                        },
                    ], //子级字段名
                    content: '上海魔都',//描述
                    pid: '0',//父id
                },
                {
                    id: '11',// ID
                    name: '北京市',// 显示名称
                    children: [
                        {
                            id: '12',// ID
                            name: '朝阳区',// 显示名称
                            children: [
                                {
                                    id: '13',// ID
                                    name: '三里屯',// 显示名称
                                    content: '三里屯',//描述
                                    pid: '12',//父id
                                },
                                {
                                    id: '14',// ID
                                    name: '左家庄',// 显示名称
                                    content: '左家庄',//描述
                                    pid: '12',//父id
                                }
                            ], //子级字段名
                            content: '朝阳',//描述
                            pid: '11',//父id
                        },
                    ], //子级字段名
                    content: '北京',//描述
                    pid: '0',//父id
                }
            ],
            facstandardid:'',
            formInline: { momweldprocesses: '', momweldingcode: "", momordernumber: "",facStandardId:'' },//基础数据
            loadingBL: false,//抽检比例加载状态
            columnsBL: [
                {
                    label: "是否免水压",
                    prop: "nowaterpressure",
                    align: "center",
                    with: '200px',
                    slot: "nowaterpressure"
                }, {
                    label: "探伤节点",
                    prop: "momtsnode",
                    align: "center",
                    with: '200px'
                }, {
                    label: "探伤方式",
                    prop: "momtsmethod",
                    align: "center",
                    with: '200px',
                }, {
                    label: "探伤比例",
                    prop: "momflawdetectionratio",
                    align: "center",
                    with: '200px',
                    slot: 'selec1'
                },{
                    label: "检验标准",
                    prop: "standardid",
                    align: "center",
                    with: '200px',
                    slot: 'standardid'
                }, {
                    label: "探伤工序",
                    prop: "momprocessname",
                    align: "center",
                    with: '200px',
                    slot: 'selec'
                },
                // {
                //     label: "操作",
                //     prop: "option",
                //     align: "center",
                //     with: '200px',
                //     slot: "option"
                // },
            ],//抽检比例表头
            tableDataBL: [],//抽检比例总数据
            tableDataBL1:[],
            tableDataBL2:[],
            loadingGZ: false,//抽检规则加载状态
            columnsGZ: [
                {
                    label: "母材材质",
                    prop: "mombasematerialid1",
                    align: "center",
                    width: '170px',
                    slot: 'mombasematerialid1'

                }, {
                    label: "母材壁厚下限",
                    prop: "basethicknessmin1",
                    align: "center",
                    width: '150px',
                    slot: 'basethicknessmin1'
                }, {
                    label: "母材壁厚上限",
                    prop: "subthicknessmax1",
                    align: "center",
                    width: '150px',
                    slot: 'subthicknessmax1'
                }, {
                    label: "子材材质",
                    prop: "mombasematerialid2",
                    align: "center",
                    width: '170px',
                    slot: 'mombasematerialid2'

                }, {
                    label: "子材直径下限",
                    prop: "momdiameterlowerlimit2",
                    align: "center",
                    width: '150px',
                    slot: "momdiameterlowerlimit2"
                }, {
                    label: "子材直径上限",
                    prop: "momdiameterupperlimit2",
                    align: "center",
                    width: '150px',
                    slot: 'momdiameterupperlimit2'
                },
//                 WeldSamplingProportion/addSamplingRule  和   WeldSamplingProportion/updateSamplingRule
// 新增参数-> BASETHICKNESSMIN1:母材1壁厚下限，SUBTHICKNESSMAX1:子材1壁厚下限,BASETHICKNESSMIN2:母材2壁厚上限,SUBTHICKNESSMAX2:母材2壁厚上限
                 {
                    label: "子材壁厚下限",
                    prop: "basethicknessmin2",
                    align: "center",
                    width: '150px',
                    slot: 'basethicknessmin2'
                }, {
                    label: "子材壁厚上限", 
                    prop: "subthicknessmax2",
                    align: "center",
                    width: '150px',
                    slot: "subthicknessmax2"
                }, 
                //   {
                //     label: "母材2壁厚上限",
                //     prop: "basethicknessmin2",
                //     align: "center",
                //     width: '120px',
                //     slot: 'basethicknessmin2'
                // }, {
                //     label: "母材2壁厚上限",
                //     prop: "subthicknessmax2",
                //     align: "center",
                //     width: '120px',
                //     slot: "subthicknessmax2"
                // }, 
                {
                    label: "抽检比例",
                    prop: "momdefaultsamplingratio",
                    align: "center",
                    width: '150px',
                    slot: "momdefaultsamplingratio"
                },
                {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    fixed:'right',
                    width: '160px',
                    slot: "option"
                },
            ],//抽检规则表头
            samplingRuleList: [],//抽检规则数据
            dialogVisible: false,
        };
    },
    methods: {
        // 选择制造标准
        standardid_change(row,index){
            if(row.standardid){
                let name = this.momLLevelCodeList.find(item=>item.id==row.standardid)
                 row.standardname=name.momLevelName
            }else{
                row.standardname=''
            }
        },
        // 同步按钮
        synchronous_change(){
            this.tableDataBL1.forEach(item1=>{
                this.tableDataBL2.forEach(item2=>{
                    if(item1.momtsnode==item2.momtsnode&&item1.momtsmethod==item2.momtsmethod){
                        item1.momflawdetectionratio=item2.momflawdetectionratio
                        item1.momprocessname=item2.momprocessname
                    }
                })
            })
            this.activeName='0'
            this.$message({message: '数据已同步！',type: 'success'});
        },
        // 抽检比例点击复制功能
        copychange(row){
            let datas={
                basethicknessmin1:row.basethicknessmin1,
                basethicknessmin2:row.basethicknessmin2,
                id:'',
                mombasematerialid1:'',
                mombasematerialid2:'',
                momdefaultsamplingratio:row.momdefaultsamplingratio,
                momdiameterlowerlimit1:row.momdiameterlowerlimit1,
                momdiameterlowerlimit2:row.momdiameterlowerlimit2,
                momdiameterupperlimit1:row.momdiameterupperlimit1,
                momdiameterupperlimit2:row.momdiameterupperlimit2,
                subthicknessmin1:row.subthicknessmin1,
                momgrooveform:row.momgrooveform,
                momweldingmethod:row.momweldingmethod,
               subthicknessmax1:row.subthicknessmax1,
                subthicknessmax2:row.subthicknessmax2
            }
           this.samplingRuleList.push(datas)
        },
        handleClick(tab, event) {
            this.elSelect={}
            this.samplingRuleList=[]
        },
        handleChange1(row, index) {
            if (!row.mombasematerialid1) {
                return row.mommaterialpage1 = null
            }
          
            this.list.forEach((item1,indx1)=>{
                item1.children.forEach((item2,index2)=>{
                    item2.children.forEach((item3,index3)=>{
                        if(row.mombasematerialid1==item3.id){
                            row.mommaterialpage1=item3.name
                        }
                   })
                })
            })
            // console.log( row.mommaterialpage1)
            // row.mommaterialpage1 = this.$refs["refSubCat1" + index].getCheckedNodes()[0].label
        },
        handleChange2(row, index) {
            if (!row.mombasematerialid2) {
                return row.mommaterialpage2 = null
            }
            this.list.forEach((item1,indx1)=>{
                item1.children.forEach((item2,index2)=>{
                    item2.children.forEach((item3,index3)=>{
                        if(row.mombasematerialid2==item3.id){
                            row.mommaterialpage2=item3.name
                        }
                   })
                })
            })
            // row.mommaterialpage2 = this.$refs["refSubCat2" + index].getCheckedNodes()[0].label
        },
        changeBL(row) {
            if(this.activeName=='0'){
                this.tableDataBL1.forEach(item => {
                    if (item.id == row.id) {
                        item['eidt'] = true
                    }
                })
            }else{
                this.tableDataBL2.forEach(item => {
                    if (item.id == row.id) {
                        item['eidt'] = true
                    }
                })
            }
           
        },
        async saverule_click() {
            let flag = ''//数据校验
            //保存新增数据
            this.samplingRuleList.forEach(item => {
                // console.log(item.mombasematerialid1);
            })
            // 抽取新增的数据
            let addlist = []
            let editlist = []

            this.samplingRuleList.map(item => {
                if (!item.momdefaultsamplingratio) {//判断抽检比例不能为空
                    flag = '抽检比例必填'
                }
                if (item.momweldingmethod || item.momgrooveform || item.momweldingmethod ||
                    item.momdiameterupperlimit1 || item.momdiameterlowerlimit1 || item.mombasematerialid1 ||
                    item.momdiameterupperlimit2 || item.momdiameterlowerlimit2 || item.mombasematerialid2||
                    item.subthicknessmax2||item.subthicknessmax1||item.subthicknessmin1||item.basethicknessmin1
                    
                    ) {
                    //抽检比例以外的数据需任填一个
                } else {
                    flag = '抽检比例以外的数据需任填一个'
                }
                if (item.id.substr(-4) == '-add') {//校验是否是新增数据
                    addlist.push({
                        momweldingmethod: item.momweldingmethod,
                        momgrooveform: item.momgrooveform,
                        momgrooveform: item.momgrooveform,
                        momdiameterupperlimit1: item.momdiameterupperlimit1,
                        momdiameterlowerlimit1: item.momdiameterlowerlimit1,
                        mombasematerialid1: item.mombasematerialid1,
                        momdiameterupperlimit2: item.momdiameterupperlimit2,
                        momdiameterlowerlimit2: item.momdiameterlowerlimit2,
                        subthicknessmin1:item.subthicknessmin1,
                        subthicknessmax1:item.subthicknessmax1,
                        mombasematerialid2: item.mombasematerialid2,
                        momdefaultsamplingratio: item.momdefaultsamplingratio,
                        momsampratiowjtswh: this.elSelect.id,
                        mommaterialpage1: item.mommaterialpage1,
                        mommaterialpage2: item.mommaterialpage2,
                        basethicknessmin1:item.basethicknessmin1,
                        basethicknessmin2:item.basethicknessmin2,
                        subthicknessmax2:item.subthicknessmax2
                    })
                } else {
                    editlist.push(item)
                }
            })
            if (flag) {
                return this.$message({
                    message: flag,
                    type: 'error'
                });
            }
            this.loadingGZ = await true
            if (addlist.length !== 0) {
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/addSamplingRule', addlist)
                if (res.code == 200) {
                    this.$message({  message: res.msg, type: 'success' });
                } else {
                    this.$message({message: res.msg,type: 'error'});
                }
            }
            if (editlist.length !== 0) {
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/updateSamplingRule', editlist)
                if (res.code == 200) {
                    this.$message({
                        message: res.msg,
                        type: 'success'
                    });
                } else {
                    this.$message({
                        message: res.msg,
                        type: 'error'
                    });
                }
            }
            this.loadingGZ = await false
            this.handleRowClick(this.elSelect)

        },
        stopchange() { },
        async handleRowClick(row) {
            this.loadingGZ = true
            this.elSelect = row
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/querySamplingRule/' + row.id)
            this.list = [res.data.samplingRuleMaterial]
           
            this.samplingRuleList = res.data.samplingRuleList
            this.list[0].id = 242434324323
            this.loadingGZ = false
        },
        save_click() {
            this.$refs['formName'].validate((valid) => {
                if (valid) {
                    this.saveJCXX()
                } else {
                    this.$message({
                        message: '基础数据未填写完整',
                        type: 'warning'
                    });
                    return false;
                }
            });
        },

        async saveJCXX() {
                for (let index = 0; index < this.tableDataBL1.length; index++) {
                    if(this.tableDataBL1[index].momflawdetectionratio!=""&&!this.tableDataBL1[index].momprocessname){
                        this.$message({message: '免水压下第'+Number(index+1)+'条数据的探伤工序不能为空',type: 'error'});return
                    }
                    if(this.tableDataBL1[index].momflawdetectionratio==""&&this.tableDataBL1[index].momprocessname){
                        this.$message({message: '免水压下第'+Number(index+1)+'条数据的探伤比例不能为空',type: 'error'});return
                    }
                }
                for (let index = 0; index < this.tableDataBL2.length; index++) {
                    if(this.tableDataBL2[index].momflawdetectionratio!=""&&!this.tableDataBL2[index].momprocessname){
                        this.$message({message: '水压下第'+Number(index+1)+'条数据的探伤工序不能为空',type: 'error'});return
                    }
                    if(this.tableDataBL2[index].momflawdetectionratio==""&&this.tableDataBL2[index].momprocessname){
                        this.$message({message: '水压下第'+Number(index+1)+'条数据的探伤比例不能为空',type: 'error'});return
                    }
                }
            this.loadingall = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/updateWeldSamplingProportion', {
                id: this.formInline.id,
                momordernumber: this.formInline.momordernumber,
                momrepeatingrange: this.formInline.momrepeatingrange,
                momweldingcode: this.formInline.momweldingcode,
                momweldprocesses: this.formInline.momweldprocesses,
                facstandardid:this.formInline.facStandardId.join(',')
            })
            if (res.code == 200) {
                this.loadingall = true
                this.savePercentageSpotChecks1()//保存抽检规则
            } else {
                this.loadingall = false
                return this.$message({
                    message: res.msg,
                    type: 'error'
                });

            }

        },
        async delCJrule(row,index) {
            if (row.id.substr(-4) == '-add') {
                this.samplingRuleList = this.samplingRuleList.filter(dwitem => dwitem.id !== row.id)

            } else {
                if(row.id){
                    this.$confirm('是否删除已有数据?', '提示', {
                        confirmButtonText: '确定',
                        cancelButtonText: '取消',
                        type: 'warning'
                    }).then(async () => {
                        let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/deleteSamplingRule/' + row.id,)
                        if (res.code == 200) {

                            this.$message({
                                message: res.msg,
                                type: 'success'

                            });
                        } else {
                            this.$message({
                                message: res.msg,
                                type: 'warning'
                            });
                        }
                        this.samplingRuleList = this.samplingRuleList.filter(dwitem => dwitem.id !== row.id)

                    }).catch(() => {
                        this.$message({
                            type: 'info',
                            message: '已取消删除'
                        });
                    });
                }else{
                    this.samplingRuleList.splice(index,1)
                }
            }


        },
        async init(row, type,momLLevelCodeList) {
            if(momLLevelCodeList){
                this.momLLevelCodeList=momLLevelCodeList  
            }
            this.$forceUpdate()
            this.loadingall = true
            // this.formInline= JSON.parse(JSON.stringify(row))
            this.formInline.id=row.id
            this.formInline.momparttype=row.momparttype
            this.formInline.momweldtypename=row.momweldtypename
            this.formInline.momrepeatingrange=row.momrepeatingrange||''
            this.formInline.momweldprocesses=row.momweldprocesses
            this.formInline.momweldingcode=row.momweldingcode
            this.formInline.momordernumber=row.momordernumber
            this.formInline.facStandardId=row.facstandardid?row.facstandardid.split(','):[]
            this.facstandardid=row.facstandardid
            this.dialogVisible = true
            this.getstandardProcessList()
            await this.queryPercentageSpotChecks(row)
            this.loadingall = false

        },
        //打开弹框查询抽检比例
        async queryPercentageSpotChecks(row) {
            this.loadingBL = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/queryPercentageSpotChecks/' + row.id,)
            this.loadingBL = false
            if(res.code==200){
                if(res.data.percentageSpotChecksList){
                    let [tableDataBL1,tableDataBL2]=[[],[]]
                    if(res.data.percentageSpotChecksList['0'].length>0){
                        res.data.percentageSpotChecksList['0'].forEach(item=>{
                            item.momflawdetectionratio=item.momflawdetectionratio==null?"":item.momflawdetectionratio
                            if(item.momtsnode!='水压前'&&item.momtsnode!='水压后'){
                                tableDataBL1.push(item)
                            }
                        })
                    }
                    if(res.data.percentageSpotChecksList['1'].length>0){
                        res.data.percentageSpotChecksList['1'].forEach(item=>{
                              item.momflawdetectionratio=item.momflawdetectionratio==null?"":item.momflawdetectionratio
                            if(item.momtsnode!='水压前'){
                                tableDataBL2.push(item)
                            }
                        })
                    }
                    this.tableDataBL1=tableDataBL1
                    this.tableDataBL2=tableDataBL2
                }else{
                    this.tableDataBL1=[]
                    this.tableDataBL2=[]
                }
            }else{
                this.standardProcessList = []
                this.$message({message: res.msg,type: 'error'});
            }
        },
           //获取工序列表
           async getstandardProcessList() {
            let data = {
                datalist: [],
                IsUsePagination: false,
                pageNumber: 0,
                pageSize: 0,
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter',
                this.$Axiosdata(data))
                res.returnValue.result.forEach(item => {
                   item.momprocessname=item.momProcessName+'/'+item.momProcessCode+'/'+item.momAffiliatedFactory.momAffiliatedFactory_MomFactoryName
                });
            this.standardProcessList =res.returnValue.result

        },
        //没有抽检比例调用新增接口
        async addPercentageSpotChecks(row, type) {
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/addPercentageSpotChecks/' + row.id, [])
            //新增后继续查询
            this.queryPercentageSpotChecks(row)

        },
        //抽检比例调用新增接口保存修改的数据 
        async savePercentageSpotChecks1() {
            this.loadingall = true
            let editlist={
                '0':this.tableDataBL1,
                '1':this.tableDataBL2
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/addPercentageSpotChecks/' + this.formInline.id,
                editlist
            )
            this.loadingall = false
            if (res.code == 200) {
                this.$message({message: res.msg,type: 'success'});
                // this.handleClose()
                // this.$emit('search_click')
            } 
        },
        addRule_click() {
            const uuid = require('uuid');
            const uniqueId = uuid.v4();
            this.samplingRuleList.push({
                id: uniqueId + '-add',
                momweldingmethod: '', 
                momgrooveform: '',
                 momweldingmethod: '',
                momdiameterupperlimit1: '',
                 momdiameterlowerlimit1: '',
                  mombasematerialid1: '',
                momdiameterupperlimit2: '',
                 momdiameterlowerlimit2: '',
                  mombasematerialid2: '',
                momdefaultsamplingratio: '',
                basethicknessmin1:'',
               subthicknessmax1:'',
                basethicknessmin2:'',
                subthicknessmax2:''
            })
        },

        handleClose() {
            this.activeName='0'
            this.formInline= { momweldprocesses: '', momweldingcode: "", momordernumber: "",facStandardId:'' }
            this.dialogVisible = false
            this.tableDataBL = []
            this.elSelect = []
            this.samplingRuleList = []
            this.$refs['formName'].resetFields();
            this.$emit('search_click')
        },
    },
};
</script>
<style scoped>
.el-divider--horizontal {
    margin: 10px 0 !important;
}
</style>