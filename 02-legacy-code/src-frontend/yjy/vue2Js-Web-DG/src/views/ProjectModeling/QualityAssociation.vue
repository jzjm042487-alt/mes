<template >
    <!-- 质检模板关联匹配弹框 -->
    <el-dialog top="20px" title="质检模板关联匹配"  :close-on-click-modal='false' :visible.sync="dialogVisible" width="90%" :before-close="handleClose">
        <div v-loading="saveloding">
            <div class="dialogstyle">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>部件信息</h4>
                </div>
                <el-divider></el-divider>
                <el-form size="mini" :inline="true" :model="formInline">
                    <el-form-item label="工号:">{{ formInline.momJobNumber }}
                    </el-form-item>
                    <el-form-item label="项目名称:">{{ formInline.momProjectName }}
                    </el-form-item>
                    <el-form-item label="部件图号:">{{ formInline.momPartsDrawingNumber }}
                    </el-form-item>
                    <!-- 选择后查询质检表单数据 -->
                    <el-form-item label="制造标准:">
                        <el-select clearable placeholder="制造标准" @change="zzbzchange" filterable v-model="formInline.facStandardId">
                            <el-option :label="item.momLLevelCode" :value="item.id" v-for="item in yjyzzjyfrom"  :key="item.id">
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
                        <h4>质检表单</h4>
                    </div>
                    <el-button type="primary" class="btn  bgcolor" @click="serchZJDW">查询质检点位</el-button>
                    <!-- 质检标准维护后进行提交查询质检点位和其他数据 -->
                </div>
                <el-divider></el-divider>
                <!-- <el-button class="btn  bgcolor">提交</el-button>
                </div> -->
                <!-- 质检表单 -->
                <VTable :isBorder="true" :loading="loadingzj" :columns="columnszj" :table-data="tableDatazj">
                    <template slot="zjdmb" slot-scope="{row}">
                        <el-select clearable v-model="row.qcTemplateId" @change="qcTemplateIdchange">
                            <el-option :label="item.name" :value="item.id" v-for="(item, index) in row.qcTemplateNamelist" :key="item.id">
                            </el-option>
                        </el-select>
                    </template>
                </VTable>
                <el-divider></el-divider>
                <div style="display: flex;justify-content: space-between;">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>质检点位</h4>
                    </div>
                    <!-- <el-button type="primary" class="btn  bgcolor" @click="addZJDW">新增点位</el-button> -->
                </div>
                <el-divider></el-divider>
                <div v-loading="loadingzjdw">
                    <!-- 质检点位tab部件图号为tab名字动态渲染 -->
                    <el-tabs type="card" @tab-click="handleClick" v-model="activeName">
                        <el-tab-pane v-for="(item, index) in zjdwtabs" :label="item.componentNameAndBatchNo" :key="index+'i'"
                            :name="item.componentNameAndBatchNo">
                        </el-tab-pane>
                    </el-tabs>
                    <vxe-table @cell-click="goCellclick" border resizable show-overflow :ref="'xTable'" :height="'300px'"
                        :columns="columnszjdw" :data="tabdata" :edit-config="{ trigger: 'manual', mode: 'row' }">
                        <vxe-column type="seq" width="60" title="序号"></vxe-column>
                        <vxe-column field="serialNumber" title="工序序号" width="100">
                        </vxe-column>
                        <vxe-column field="codeNumber" title="流程号" width="100">
                        </vxe-column>
                        <vxe-column field="processCode" title="工序编码" :edit-render="{}" width="100">
                            <template #default="{ row }">
                                <!-- <vxe-select v-model="row.processCode" multiple transfer>
                            <vxe-option v-for="item in Inspectionstandards" :key="item.value" :value="item.value"
                                :label="item.label"></vxe-option>
                        </vxe-select> -->
                                {{ row.processCode }}
                            </template>
                        </vxe-column>
                        <vxe-column field="processName" title="工序名称" width="100">
                        </vxe-column>
                        <vxe-column field="qcPointType" title="质检类型" width="100">
                            <template slot-scope="{row}">
                                <span v-if="row.qcPointType == 0">H</span>
                                <span v-else-if="row.qcPointType == 1">W</span>
                                <span v-else>-</span>
                            </template>
                        </vxe-column>
                        <vxe-column field="hasMatch" title="状态" width="100">
                            <template slot-scope="{row}">
                                <span v-if="row.hasMatch == '0'">未匹配</span>
                                <span v-else-if="row.hasMatch == '1'">匹配</span>
                                <span v-else>-</span>
                            </template>
                        </vxe-column>
                        <vxe-column field="qcStandardId" title="检验标准" :edit-render="{}" width="150">
                            <template #default="{ row }">
                                <el-select clearable placeholder="检验标准" v-model="row.qcStandardId">
                                    <el-option :label="item.momLLevelCode" :value="item.id" v-for="item in yjyzzjyfromtab" :key="item.id">
                                    </el-option>
                                </el-select>
                            </template>
                        </vxe-column>
                        <vxe-column field="spotQcTemplateId" title="抽检表单" :edit-render="{}" width="150">
                            <template #default="{ row }">
                                <div class="boxflex" style="align-items: center;">
                                    <el-select v-model="row.spotQcTemplateId" filterable clearable size="small"
                                        placeholder="抽检表单">
                                        <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                                            :value="item.value">
                                        </el-option>
                                    </el-select>
                                    <div class="eliconview" @click="viewclick(row.spotQcTemplateId, row, '抽检表单')">
                                        <i class="el-icon-view"></i>
                                    </div>
                                </div>
                            </template>
                        </vxe-column>
                        <vxe-column field="specialQcTemplateId" title="专检表单" :edit-render="{}" width="150">
                            <template #default="{ row }">
                                <div class="boxflex" style="align-items: center;">
                                    <el-select style="width: 150px;" v-model="row.specialQcTemplateId" filterable clearable
                                        size="small" placeholder="专检表单">
                                        <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                                            :value="item.value">
                                        </el-option>
                                    </el-select>

                                    <div class="eliconview" @click="viewclick(row.specialQcTemplateId, row, '专检表单')">
                                        <i class="el-icon-view"></i>
                                    </div>
                                </div>
                            </template>
                        </vxe-column>
                        <vxe-column field="selfQcTemplateId" title="自检表单" :edit-render="{}" width="150">
                            <template #default="{ row }">
                                <div class="boxflex" style="align-items: center;">
                                    <el-select v-model="row.selfQcTemplateId" filterable clearable size="small"
                                        placeholder="自检表单">
                                        <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                                            :value="item.value">
                                        </el-option>
                                    </el-select>
                                    <div class="eliconview" @click="viewclick(row.selfQcTemplateId, row, '自检表单')">
                                        <i class="el-icon-view"></i>
                                    </div>
                                </div>
                            </template>
                        </vxe-column>
                        <vxe-column field="mutualQcTemplateId" title="互检表单" :edit-render="{}" width="150">
                            <template #default="{ row }">
                                <div class="boxflex" style="align-items: center;">
                                    <el-select v-model="row.mutualQcTemplateId" filterable clearable size="small"
                                        placeholder="互检表单">
                                        <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                                            :value="item.value">
                                        </el-option>
                                    </el-select>
                                    <div class="eliconview" @click="viewclick(row.mutualQcTemplateId, row, '互检表单')">
                                        <i class="el-icon-view"></i>
                                    </div>
                                </div>
                            </template>
                        </vxe-column>
                        <vxe-column field="firstQcTemplateId" title="首检表单" :edit-render="{}" width="150">
                            <template #default="{ row }">
                                <div class="boxflex" style="align-items: center;">
                                    <el-select v-model="row.firstQcTemplateId" filterable clearable size="small"
                                        placeholder="首检表单">
                                        <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                                            :value="item.value">
                                        </el-option>
                                    </el-select>
                                    <div class="eliconview" @click="viewclick(row.firstQcTemplateId, row, '首检表单')">
                                        <i class="el-icon-view"></i>
                                    </div>
                                </div>
                            </template>
                        </vxe-column>
                        <vxe-column title="操作" width="100">
                            <template #default="{ row }">
                                <!-- <template v-if="row.eidtflag">
                                    <el-button type="primary" class="btn  bgcolor" @click="saveRowEvent(row)">保存</el-button>
                                    <el-button @click="cancelRowEvent(row)">取消</el-button>
                                </template>
                                <template v-else>
                                    <el-button type="primary" class="btn  bgcolor" @click="editRowEvent(row)">编辑</el-button>
                                </template> -->
                                <template>
                                    <el-button type="danger" class="btn " @click="delZJDW(row)">删除</el-button>
                                </template>

                            </template>
                        </vxe-column>
                    </vxe-table>

                </div>
                <el-divider></el-divider>
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>质检项目</h4>
                </div>
                <el-divider></el-divider>
                <div v-loading="loadingzjxm">
                    <el-form size="mini" :inline="true">
                        <el-form-item label="工序编码:">{{ tableDatazjxm.processCode }}
                        </el-form-item>
                        <el-form-item label="工序名称:">{{ tableDatazjxm.processName }}
                        </el-form-item>
                        <el-form-item label="表单类型:">{{ tableDatazjxm.columntype }}
                        </el-form-item>

                        <el-form-item label="表单名称:">{{ tableDatazjxm.name }}
                        </el-form-item>
                        <el-form-item label="检验标准:">
                            <el-select style="width: 170px" v-model="tableDatazjxm.qcStandardId" @change="tslxListclick"
                                size="mini" placeholder="检验标准">
                                <el-option v-for="item in tslxList" :key="item.value" :label="item.label"
                                    :value="item.value">
                                </el-option>
                            </el-select>
                        </el-form-item>

                    </el-form>
                    <el-table ref="multipleTables" :data="Quality_inspection_itemsdata" border height="300px"
                        :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                        <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
                        </el-table-column>
                        <el-table-column align="center" prop="qcItem" label="项目分组">
                            <template slot-scope="{row}">
                                <span v-if="row.qcItem">{{ row.qcItem.groupName }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" prop="qcItem" label="质检项目">
                            <template slot-scope="{row}">
                                <span v-if="row.qcItem">{{ row.qcItem.name }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" prop="qcItem" label="质检类型">
                            <template slot-scope="{row}">
                                <div v-if="row.qcItem">
                                    <span v-if="row.qcItem.qcType == 1">定性</span>
                                    <span v-if="row.qcItem.qcType == 2">定量</span>
                                    <span v-if="row.qcItem.qcType == 3">自定义</span>
                                    <span v-if="row.qcItem.qcType == null">-</span>
                                </div>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" prop="qcItem" label="控件类型">
                            <template slot-scope="{row}">
                                <div v-if="row.qcItem">
                                    <span v-if="row.qcItem.performType == 1">字符串输入框</span>
                                    <span v-if="row.qcItem.performType == 2">数字输入框</span>
                                    <span v-if="row.qcItem.performType == 3">单选框</span>
                                    <span v-if="row.qcItem.performType == 4">多选框</span>
                                    <span v-if="row.qcItem.performType == 5">文件上传</span>
                                    <span v-if="row.qcItem.performType == null">暂无类型</span>
                                </div>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" prop="resultSetsNum" label="结果组数">
                            <template slot-scope="scope">
                                <span>{{ scope.row.resultSetsNum || '-' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" prop="qcItem" label="技术要求">
                            <template slot-scope="{row}">
                                <span v-if="row.qcItem">{{ row.qcItem.technicalFile || '-' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" prop="qcItem" label="控件值">
                            <template slot-scope="{row}">
                                <span v-if="row.qcItem">{{ row.qcItem.itemValue || '-' }}</span>
                            </template>
                        </el-table-column>
                    </el-table>

                </div>
            </div>
        </div>
        <span slot="footer" class="dialog-footer">
            <el-button class="btn  bgcolor" :loading="saveloding" @click="save_click">保存</el-button>
            <el-button class="btn" @click="handleClose" :loading="saveloding">取 消</el-button>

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
            Quality_inspection_itemsdata: [],
            Inspectionstandards: [],   //模版下拉数据
            activeName: '',
            zjdwtabs: [],
            formInline: { zzbz: "" },
            dialogVisible: false,
            loadingzj: false,
            saveloding: false,
            columnszj: [
                {
                    label: "标准工序模板名称",
                    prop: "processTemplateName",
                    align: "center",
                },
                {
                    label: "质检点模板名称",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
            ],
            tableDatazj: [],
            loadingzjdw: false,
            columnszjdw: [
                {
                    label: "工序序号",
                    prop: "gxxh",
                    align: "center",
                    slot: 'gxxh'
                },
                {
                    label: "工序编码",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "质检类型",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "状态",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "检验标准",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "专检表单",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "自检表单",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "互检表单",
                    prop: "momjobnumber",
                    align: "center",
                    slot: 'zjdmb'
                },
                {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    slot: 'option'
                },
            ],
            tableDatazjxm: {},
            loadingzjxm: false,
            yjyzzjyfrom: [],//制造标准列表
            tabdata: [],//展示表
            yjyzzjyfromtab: [],//检验标准下拉
            tslxList: [], //检验标准数据
        }
    },
    methods: {
        qcTemplateIdchange() {
            if (this.zjdwtabs.length !== 0) {
                this.serchZJDW()
            }
        },
        //保存
        async save_click() {
            if (this.zjdwtabs.length == 0) {
                return this.$message({
                    message: '数据不完整',
                    type: 'warning'
                });
            }
            let facStandardName = ''
            this.yjyzzjyfrom.map(item => {
                if (item.id == this.formInline.facStandardId) {
                    facStandardName = item.momLLevelCode
                }
            })
            let qpmQptQts = []
            this.tableDatazj.map(item => {
                if(item.qcTemplateNamelist){
                    item.qcTemplateNamelist.map(item1 => {
                        if (item1.id == item.qcTemplateId) {
                            item.qcTemplateName = item1.name
                        }
                    })
                }
              
                if (item.qcTemplateId) {
                    qpmQptQts.push({
                        processTemplateId: item.processTemplateId,
                        processTemplateName: item.processTemplateName,
                        qcTemplateId: item.qcTemplateId,
                        qcTemplateName: item.qcTemplateName,
                        id: item.id ? item.id : ''
                    })
                }
            })
            let componentGroups = this.zjdwtabs
            let data = {
                partOrderId: this.formInline.id,
                facStandardId: this.formInline.facStandardId,
                facStandardName: facStandardName,
                qpmQptQts: qpmQptQts,
                componentGroups: componentGroups,
            }
            if (this.formInline.idmin) {
                data['id'] = this.formInline.idmin
            }
            this.saveloding = true
            setTimeout(function () { //使用setTimeout()方法设定定时2000毫秒
                this.saveloding = false
            }, 2000);
            // http://localhost:5200
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/upsertProjectModeling', {
                ...data
            })
            // console.log('提交',res)
            if (res.status != 500) {
                this.$message({
                    message: '质检任务正在生成中，请稍后留意建模状态。',
                    type: 'success'
                });
                this.createConst();
                this.handleClose()
                this.saveloding = false
                setTimeout(() => {
                    this.$emit('search_click',1)
                }, 500);
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
                this.saveloding = false
            }

  
      },
        // 生成弯管常量
        createConst () {
          this.$get(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/mrlAndSpec/${this.formInline.momJobNumber}/${this.formInline.momPartsDrawingNumber}`, {
              }).then((res) => {
                if (Array.isArray(res) && res.length > 0) {
                  const arr = res.map(item => {
                    const i = item.spec.indexOf('×')+1;
                    const j = item.spec.substring(i, item.spec.length)*1;
                    if (j !== NaN) {
                      item.corrosionAllowance = 0.5;
                      item.minWallThickness = Number(j * 0.9 - item.corrosionAllowance).toFixed(2);
                    }
                    return {
                      mrl: item.mrl,
                      spec: item.spec,
                      minWallThickness: 0,
                      corrosionAllowance: 0.5,
                      jobNumber: this.formInline.momJobNumber,
                      partsDrawingNumber: this.formInline.momPartsDrawingNumber,
                      positiveDeviation: 10,
                      negativeDeviation: 10,
                      minWallThickness: item.minWallThickness
                    }
                  });
                  this.$post('/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowWtConfig', arr).then(res => {
                      this.$message({
                        message: '弯管常量已生成',
                        type: 'success'
                    });
                  })
                }
              })
        },
        // 检验标准选择 事件
        tslxListclick(e) {
            this.loadingzjxm = true
            this.tslxListdata.forEach(item => {
                if (e == item.id) {
                    this.Quality_inspection_itemsdata = item.qcItems
                }
            })
            this.loadingzjxm = false
        },
        async viewclick(id, row, column) {
            if (id) {
                this.loadingzjxm = true
                let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/' + id,)
                console.log(res);
                this.tableDatazjxm = { processCode: row.processCode, processName: row.processName, columntype: row.columntype, ...res, columntype: column } //赋值

                let arr = []
                res.qcStandardMains.forEach(item => {
                    arr.push({
                        value: item.id,
                        label: item.qcStandardNames
                    })
                })
                this.tslxList = arr//获取质检下拉数据
                this.tslxListdata = res.qcStandardMains
                if (arr.length > 0) {
                    this.tableDatazjxm.qcStandardId = arr[0].value
                    let arrdata = []
                    res.qcStandardMains.forEach(item => {
                        if (arr[0].value == item.id) {
                            arrdata = item.qcItems
                        }
                    })
                    this.Quality_inspection_itemsdata = arrdata
                }
                this.loadingzjxm = false
            } else {
                return this.$message({
                    message: '无查看模板',
                    type: 'warning'
                });
            }


        },
        // 获取弹窗模版下拉数据
        async get_modal_data() {
            let data = {
                datalist: [],
                IsUsePagination: false,
                pageNumber: 0,
                pageSize: 0,
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter',
                this.$Axiosdata(data)
            )
            let arr = []
            res.returnValue.result.forEach(item => {
                arr.push({
                    value: item.id,
                    label: item.name
                })
            })
            this.Inspectionstandards = arr

        },
        async serchZJDW() {
            let ptqptIds = []
            console.log(this.tableDatazj)
            this.tableDatazj.forEach(item => {
                if (item.qcTemplateId) {
                    // item.qcTemplateNamelist.map(item1 => {
                    //     if (item1.id == item.qcTemplateId) {
                    //         item.qcTemplateName = item1.name
                    //     }
                    // })
                    ptqptIds.push({
                        processTemplateId: item.processTemplateId,
                        qcPointTemplateId: item.qcTemplateId
                    })
                }

            })
            if (ptqptIds.length == 0) {
                this.zjdwtabs = []
                this.tabdata = []
                return this.$message({
                    message: '质检点模板未选择数据',
                    type: 'warning'
                });
            }

            this.loadingzjdw = true
            let data = {
                partOrderId: this.formInline.id,
                facStandardId: this.formInline.facStandardId,
                ptqptIds: ptqptIds
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/queryComponentGroup',
                data
            )
            this.setdatazjdwtabs(res)
        },
        //质检点位的数据进行处理
        setdatazjdwtabs(res) {
            this.zjdwtabs = res//tab
            this.activeName = res.length == 0 ? '' : this.zjdwtabs[0].componentNameAndBatchNo//默认选择第一个tab的名字
            this.handleClick()//根据赋值的tab找到对应的表数据
            this.Quality_inspection_itemsdata = [], this.tableDatazjxm = []//初始化
            this.loadingzjdw = false
        },
        //制造标准选择后 查询质检表单数据
        async zzbzchange(e) {
            if(!e){
                this.tableDatazj=[];return
            }
            this.loadingzj = true
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/qc/fpis/fpisDetail/facStandard/'+this.formInline.id+'/' + this.formInline.facStandardId,
            )
            this.loadingzj = false
            this.tableDatazj = res
            await this.getzjdmb()
            this.closeTK()//清掉联动数据
            this.loadingzj = false

        },
        //根据标准工序模板获取质检点模板名称
        getzjdmb() {
            this.tableDatazj.forEach(async (item, index) => {
                let data = {
                    "entityFilter": {
                        "FilterConditions": [{
                            "FilterField": "processTemplateName",
                            "Compare": 0,
                            "Value": item.processTemplateName,
                            "Relation": 1,
                            "Expresstype": 0,
                            "relation": 0
                        }
                        ],
                        "IsUsePagination": false
                    }
                }
                let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/qcpointtemplatepage_frm/extension/filter', data )
                item.qcTemplateNamelist = JSON.parse(JSON.stringify(res1.returnValue.result))
                        if(item.qcTemplateNamelist&&item.qcTemplateNamelist.length>0){
                            for (let index2 = 0; index2 <  item.qcTemplateNamelist.length; index2++) {
                                if( item.qcTemplateNamelist[index2].defaultTemplate==='1'){
                                    item.qcTemplateId=item.qcTemplateNamelist[index2].id
                                }
                            }
                        }
                     this.$set(this.tableDatazj, index, item)
            })
        },

        goCellclick(row) {
            // console.log(row)
        },
        delZJDW(row) {
            let data = null
            this.tabdata.map((dwitem, index) => {
                if (dwitem.dispatchOrderId) {
                    if (row.dispatchOrderId == dwitem.dispatchOrderId) {
                        data = index
                        return
                    }

                } else {
                    if (row.id == dwitem.id) {
                        data = index
                        return
                    }

                }

            })
            this.tabdata.splice(data, 1);
        },
        //新增质检点位
        addZJDW() {
            //生成id为删除做识别
            const uuid = require('uuid');
            const uniqueId = uuid.v4();
            // 判断当前tab是哪个部件,当前tab对应新增数据
            this.tabdata.push({ id: uniqueId, eidtflag: true })

        },
        handleClose() {
            this.loadingzj = false
            this.dialogVisible = false
            this.closeTK()
        },
        closeTK() {
            this.Quality_inspection_itemsdata = []
            this.zjdwtabs = []
            this.tabdata = []
            this.tableDatazjxm = []
            this.tableDatazj = []
        },
        handleClick() {
            this.loadingzjdw = true
            this.zjdwtabs.map(item => {
                if (item.componentNameAndBatchNo == this.activeName) {
                    this.tabdata = item.qpmDoQts
                }

            })
            this.loadingzjdw = false
        },
        async init(row) {
            this.formInline = JSON.parse(JSON.stringify(row))
            this.dialogVisible = true
            this.get_modal_data()
            //如果已关联数据查询接口
            if (row.hasModelRelation == 1) {
                this.getprojectModeling(row)
            }
            this.getzjyfromdata()
        },
        async getprojectModeling(row) {
            return
            this.saveloding = true
            //   编辑进行查询的接口
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/' + row.qcProjectModelID.qcProjectModelID,
                {})
            this.formInline = { ...row, facStandardId: res.facStandardId, idmin: res.id }
            let res1 = await this.$get('/api/dgmompt/dgmomgl/v1.0/qc/fpis/fpisDetail/facStandard/' +this.formInline.id+'/' + this.formInline.facStandardId,
            )
            this.tableDatazj = res1.map(item => {
                res.qpmQptQts.map(item1 => {
                    if (item.processTemplateId == item1.processTemplateId) {
                        item.id = item1.id
                        item.qcTemplateId = item1.qcTemplateId
                        item.qcTemplateName = item1.qcTemplateName
                        item.qcProjectModelId = item1.qcProjectModelId
                    }
                })
                return item
            })
            await this.getzjdmb()//查询质检点模板
            // this.serchZJDW()
            this.setdatazjdwtabs(res.componentGroups)
            this.saveloding = false
        },
        //获取制造标准检验标准数据
        async getzjyfromdata() {
            let data =
            {
                "entityFilter": {
                    "FilterConditions": [
                        {
                            "FilterField": "MomLevelSort",
                            "Compare": 0,
                            "Value": 0,
                            "Relation": 1,
                            "Lbracket":'(',
                            "Expresstype": 0,
                            "relation": 2
                        }, {
                            "FilterField": "MomLevelSort",
                            "Compare": 0,
                            "Value": 2,
                            "Relation": 1,
                            "Expresstype": 0,
                            "Rbracket":')',
                            "relation": 0
                        }
                    ],
                    "IsUsePagination": false
                }
            }

            let res = await this.$post('api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter',
                data
            )
            this.yjyzzjyfrom = res.returnValue.result
            let data1 =
            {
                "entityFilter": {
                    "FilterConditions": [
                        {
                            "FilterField": "MomLevelSort",
                            "Compare": 0,
                            "Value": 1,
                            "Relation": 1,
                            "Lbracket":'(',
                            "Expresstype": 0,
                            "relation": 2
                        }, {
                            "FilterField": "MomLevelSort",
                            "Compare": 0,
                            "Value": 2,
                            "Relation": 1,
                            "Rbracket":')',
                            "Expresstype": 0,
                            "relation": 0
                        }
                    ],
                    "IsUsePagination": false
                }
            }
            let res1 = await this.$post('api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter',
                data1
            )
            this.yjyzzjyfromtab = res1.returnValue.result
        },
        editRowEvent(row, xTableindex) {
            row.eidtflag = true
        },
        saveRowEvent(row,) {
            row.eidtflag = false
        },
        cancelRowEvent(row) {
            row.eidtflag = false
        }
    }
}
</script>
<style>
.MainHeader {
    display: flex;
    justify-content: space-between
}

.el-dialog__footer {
    text-align: center !important
}

.el-divider--horizontal {
    margin: 6px 0 !important;
}

.dialogstyle {

    height: 600px;
    overflow: auto;
}
</style>
