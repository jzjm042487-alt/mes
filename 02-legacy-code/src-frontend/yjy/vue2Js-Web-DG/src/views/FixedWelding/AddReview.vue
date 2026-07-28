<template>
    <el-dialog :title="TKtype == 'sp' ? '任务审批' : '任务新增/修改'" center :visible.sync="dialogVisible" width="95%"
        :before-close="handleClose">
        <div class="fx fx-group" style="padding-left: 10px;" v-show="TKtype == 'add'">
            <button class="btn  bgcolor" @click="addData_click">
                新增
            </button>

        </div>
        <el-container>
            <el-main>
                <VTable :isBorder="true" :columns="columns" :table-data="tableData">
                    <template slot="jobnumber" slot-scope="{row,index}">
                        <span v-if="TKtype == 'sp' || TKtype == 'edit'">{{ row.jobnumber }}</span>
                        <el-select clearable v-else filterable v-model="row.jobnumber" @change="GHChange(row, index)">
                            <el-option v-for="(item, indekey) in jobnumberList" :key="indekey + 'dd'"
                                :label="item.jobnumber" :value="item.jobnumber">
                            </el-option>
                        </el-select>
                    </template>
                    <template slot="partsdrawingnumber" slot-scope="{row,index}">
                        <span v-if="TKtype == 'sp' || TKtype == 'edit'">{{ row.partsdrawingnumber }}</span>
                        <el-select clearable v-else placeholder="先选择工号" filterable v-model="row.partsdrawingnumber"
                            @change="BJTHChange(row, index)">
                            <el-option v-for="item in row.partsdrawingnumberList" :key="item.id"
                                :label="item.partsdrawingnumber" :value="item.partsdrawingnumber">
                            </el-option>
                        </el-select>
                    </template>
                    <template slot="componentdrawingnumber" slot-scope="{row,index}">
                        <span v-if="TKtype == 'sp' || TKtype == 'edit'">{{ row.componentdrawingnumber }}ssss</span>
                        <span style="width: 100px;display: inline-block;" v-else>
                            <InputAndselect :placeholdername="'先选择部件图号'" :selectloading="row.selectloading"
                                ref="inputselect" :optionsAll="row.componentdrawingnumberList" :optionsindex="index"
                                @valInputBlur="(v, b) => valInputBlur(v, b, row)"></InputAndselect>
                        </span>
                    </template>
                    <template slot="material" slot-scope="{row}">
                        <span v-if="TKtype == 'sp'">{{ row.material }}</span>
                        <el-input v-else v-model="row.material" label="材质规格"></el-input>
                        <!-- <span style="width: 100px;display: inline-block;" v-else>
                            <InputAndselectCurrent :form="{name:row.material,value:row.material}" :selectloading=" row.selectloading1 " ref="inputselect2"
                                @valInputBlur=" (v, b) => valInputBlur1(v, b, row) " :optionsAll=" row.ComponentList "
                                :label=" 'mrl' "></InputAndselectCurrent>
                        </span> -->

                    </template>

                    <template slot="diameter" slot-scope="{row}">
                        <span v-if="TKtype == 'sp'">{{ row.diameter }}</span>
                        <el-input v-else v-model="row.diameter" label="外径"></el-input>
                        <!-- <span style="width: 100px;display: inline-block;" v-else>
                            <InputAndselectCurrent :selectloading=" row.selectloading1 " ref="inputselect3"
                                @valInputBlur=" (v, b) => valInputBlur2(v, b, row) " :optionsAll=" row.ComponentList "
                                :label=" 'diameter' "></InputAndselectCurrent>
                        </span> -->
                        <!-- <el-input v-else v-model="row.diameter" label="外径"></el-input> -->
                    </template>
                    <template slot="wallthick" slot-scope="{row}">
                        <span v-if="TKtype == 'sp'">{{ row.wallthick }}</span>
                        <el-input v-else v-model="row.wallthick" label="壁厚"></el-input>

                        <!-- <span style="width: 100px;display: inline-block;" v-else>
                            <InputAndselectCurrent :selectloading=" row.selectloading1 " ref="inputselect4"
                                @valInputBlur=" (v, b) => valInputBlur3(v, b, row) " :optionsAll=" row.ComponentList "
                                :label=" 'wallthick' "></InputAndselectCurrent>
                        </span> -->
                    </template>
                    <template slot="processname" slot-scope="{row,index}">
                        <span v-if="TKtype == 'sp'">{{ row.processname }}</span>
                        <el-select  ref="processnameref"  @change="getroutingdetailid(row, index)" v-else filterable v-model="row.processname">

                            <el-option v-for="( item, indekey ) in  WeldingProcedureList " :key="item.id"
                                :label="item.momprocessname" :value="item.momprocessname">
                            </el-option>
                        </el-select>
                    </template>
                    <template slot="qty" slot-scope="{row}">
                        <span v-if="TKtype == 'sp'">{{ row.qty }}</span>
                        <el-input v-else v-model="row.qty"
                            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" type="number" min="1"
                            label="焊口总数"></el-input>
                    </template>
                    <template slot="qtydj" slot-scope="{row}">
                        <span>{{ row.qty ? row.qty * 2 : '' }}</span>

                    </template>
                    <template slot="remark" slot-scope="{row}">
                        <span v-if="TKtype == 'sp'">{{ row.remark }}</span>
                        <el-input v-else v-model="row.remark" label="备注"></el-input>
                    </template>
                    <template slot="checkstatus" slot-scope="{row}">
                        <el-switch active-color="var(--color)" inactive-color="#ccc" v-model="row.checkstatus">
                        </el-switch>
                    </template>
                    <template slot="reason" slot-scope="{row}">
                        <el-input v-model="row.reason" label="驳回原因"></el-input>
                    </template>
                    <template slot="cz" slot-scope="{row}">
                        <button class="btn  ERRbgcolor" @click="delData_click(row)">删除</button>
                    </template>
                </VTable>
            </el-main>
        </el-container>
        <span slot="footer" class="dialog-footer">
            <el-button class="btn  bgcolor" v-show="TKtype == 'add'" @click="saveclick(0)">提 交</el-button>
            <el-button class="btn  bgcolor" v-show="TKtype == 'sp'" @click="sp_Event">审批保存</el-button>
            <el-button class="btn  bgcolor" v-show="TKtype == 'edit'" @click="editsave(1)">修改保存</el-button>
            <el-button class="btn  " @click="handleClose">取 消</el-button>
        </span>

    </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import InputAndselect from '@/components/InputAndselect/inputSelect.vue'
import InputAndselectCurrent from "@/components/InputAndselect/InputAndselectCurrent.vue";
export default {

    components: {
        VTable,
        InputAndselect,
        InputAndselectCurrent
    },
    data() {
        return {
            List: [],
            txtForm: {},
            templateID: {},
            reason: '',
            TKtype: 'add',
            dialogVisible: false,
            columns: [
            ],
            tableData: [],
            jobnumberList: [],//工号list
            WeldingProcedureList: [],//工号list
        }
    },
    watch: {
    },
    methods: {
        //获取工序id
        getroutingdetailid(row, index) {
            this.WeldingProcedureList.filter(item => {
                if (item.momprocessname == row.processname) {
                    this.tableData[index]['routingdetailid'] = item.id
                }
            })
        },
        //编辑保存
        async editsave() {
            let title = ''
            this.tableData = this.tableData.map(item => {

                if (!item.jobnumber) {
                    title = '工号未填写'
                } else if (!item.partsdrawingnumber) {
                    title = '部件图号未填写'

                } else if (!item.componentdrawingnumber) {
                    title = '零件图号未填写'
                } else if (!item.material) {
                    title = '材质未填写'
                } else if (!item.diameter) {
                    title = '外径未填写'
                } else if (!item.wallthick) {
                    title = '壁厚未填写'
                } else if (!item.processname) {
                    title = '焊接工序未选择'
                } else if (!item.qty) {
                    title = '焊口数未填写'
                }
                item.mrl = item.material
                return item
            })
            if (title) {
                return this.$message({
                    message: title,
                    type: 'warning'
                });
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/editSaveWeldingTask',
                this.tableData
            )
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.handleClose()
                this.$emit('search_click')
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        //表格输入框下拉框结合体处理失焦
        // async valInputBlur1(v, b, row) {
        //     row.material = v.value
        // },
        // async valInputBlur2(v, b, row) {
        //     row.diameter = v.value
        // },
        // async valInputBlur3(v, b, row) {
        //     row.wallthick = v.value
        // },
        async valInputBlur(v, b, row) {
            this.tableData[b].material = ''

            this.tableData[b].diameter = ''
            this.tableData[b].wallthick = ''
            this.tableData[b].componentdrawingnumber = v.name
            this.tableData[b].componentgid = v.value

            if (!v.value) {//组件传有id就去查询，没有就不查询赋值
                return
            }

            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/queryComponentInfo',
                { ssbjid: row.ssbjid, componentdrawingnumber: v.componentdrawingnumber }
            )
            // this.$refs.inputselect2.clear()
            // this.$refs.inputselect4.clear()
            // this.$refs.inputselect3.clear()
            // row.ComponentList = res.data
            // this.tableData[b].ComponentList = res.data
            let material = []
            let diameter = []
            let wallthick = []
            res.data.map(item => {
                if (item.mrl) {
                    material.push(item.mrl)
                }
                if (item.diameter) {
                    diameter.push(item.diameter)
                }
                if (item.wallthick) {
                    wallthick.push(item.wallthick)
                }
            })
            this.tableData[b].material = material.toString()

            this.tableData[b].diameter = diameter.toString()
            this.tableData[b].wallthick = wallthick.toString()
            console.log(material, diameter, wallthick);
            let data = this.tableData[b].componentdrawingnumberList.filter(item => {
                return item.id == v.value
            })

            this.tableData[b].partsListId = data[0].partsListId
            this.$set(this.tableData, b, this.tableData[b])
        },
        //审批事件
        async sp_Event() {
            let flag = false
            let data = this.tableData.map(item => {
                if (item.checkstatus && !item.reason) {
                    flag = true
                }
                return {
                    id: item.id,
                    checkstatus: item.checkstatus,
                    reason: item.reason
                }
            })
            if (flag) {
                return this.$message({
                    message: '驳回数据,需要填写驳回原因',
                    type: 'warning'
                });
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/checkWeldingTask',
                data
            )
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.handleClose()
                this.$emit('search_click')
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            // 
        },
        //保存
        async saveclick(i) {
            let title = ''
            let savedata = []
            savedata = this.tableData.map(item => {
                if (!item.jobnumber) {
                    title = '工号未填写'
                } else if (!item.partsdrawingnumber) {
                    title = '部件图号未填写'

                } else if (!item.componentdrawingnumber) {
                    title = '零件图号未填写'
                } else if (!item.material) {
                    title = '材质未填写'
                } else if (!item.diameter) {
                    title = '外径未填写'
                } else if (!item.wallthick) {
                    title = '壁厚未填写'
                } else if (!item.processname) {
                    title = '焊接工序未选择'
                } else if (!item.qty) {
                    title = '焊口数未填写'
                }
                return {
                    partorderplanid: item.partorderplanid,
                    componentgid: item.componentgid,
                    wallthick: item.wallthick,
                    diameter: item.diameter,
                    processname: item.processname,
                    routingdetailid: item.routingdetailid,
                    qty: item.qty,
                    remark: item.remark,
                    mrl: item.material,
                    componentdrawingnumber: item.componentdrawingnumber,
                    jobnumber: item.jobnumber,
                    projectname: item.projectname,
                    partsdrawingnumber: item.partsdrawingnumber,
                    partsdrawingname: item.partsdrawingname

                }
            })
            if (title) {
                return this.$message({
                    message: title,
                    type: 'warning'
                });
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/saveWeldingTask',//新增
                savedata
            )
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.handleClose()
                this.$emit('search_click')
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            // 
        },
        //根据选择部件查询零件图号和其他信息
        // async LJTHChange(row, index) {
        //     let data = row.componentdrawingnumberList.filter(item => {
        //         return item.componentdrawingnumber == row.componentdrawingnumber
        //     })
        //     row.material = data[0].material
        //     row.diameter = data[0].diameter
        //     row.wallthick = data[0].wallthick
        //     row.wallthick = data[0].wallthick
        //     row.partsListId = data[0].partsListId
        //     this.$set(this.tableData, index, this.tableData[index])
        // },
        //根据部件查询零件图号和其他信息
        async BJTHChange(row, index) {
            row['selectloading'] = true

            row.componentdrawingnumberList = []
            row.componentdrawingnumber = ''
            row.material = ''
            row.diameter = ''
            row.wallthick = ''
            // this.$refs.inputselect2.clear()
            // this.$refs.inputselect4.clear()
            // this.$refs.inputselect3.clear()
            row.ComponentList = []
            this.$refs.inputselect.clear()
            if (!row.partsdrawingnumber) {
                return row['selectloading'] = false
            }
            let data = row.partsdrawingnumberList.filter(item => {
                return item.partsdrawingnumber == row.partsdrawingnumber

            })
            row.ssbjid = data[0].ssbjid
            console.log(row.ssbjid, data[0].ssbjid, 'rtwqywuq');
            row.partorderplanid = data[0].id
            row.partsdrawingname = data[0].partsdrawingname
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/queryComponentNumber', {
                ssbjid: data[0].ssbjid
            })
            this.tableData[index].componentdrawingnumberList = res.data
            this.$set(this.tableData, index, this.tableData[index])
            row['selectloading'] = false

        },
        //根据工号查询部件图号和其他信息
        async GHChange(row, index) {
            row.partsdrawingnumberList = []//清空部件图号下拉
            row.partsdrawingnumber = ''//清空部件图号内容
            row.componentdrawingnumberList = []//清空零件图号下拉
            row.componentdrawingnumber = ''//清空零件图号
            row.material = ''//清空材质
            row.diameter = ''//清空外径
            row.wallthick = ''//清空壁厚
            this.$refs.inputselect.clear()//零件图号组件绑定的刷新
            this.jobnumberList.filter(item => {
                if (item.jobnumber == row.jobnumber) {
                    row.projectname = item.projectname
                }
            })
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/queryPartNumber', {
                jobnumber: row.jobnumber
            })
            this.tableData[index].partsdrawingnumberList = res.data
            this.$set(this.tableData, index, this.tableData[index])

        },
        //获取工号
        async getGH() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/queryJobNumber', {})
            console.log(res);
            this.jobnumberList = res.data
        },
        async getWeldingProcedure() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/queryWeldingProcedure', {})
            console.log(res);
            this.WeldingProcedureList = res.data
        },

        addData_click() {
            const uuid = require('uuid');
            const uniqueId = uuid.v4();
            this.tableData.push({
                id: uniqueId, jobnumber: '',
                partsdrawingnumber: '', partsdrawingnumberList: [], componentdrawingnumberList: [],
                componentdrawingnumber: "",
                material: "",
                diameter: "",
                wallthick: "",
                projectname: "",
            })
        },
        delData_click(row) {
            this.tableData = this.tableData.filter(item => {
                return item.id != row.id
            })
        },
        async init(TKtype, data) {
            this.columns = [
                {
                    label: "工号",
                    prop: "jobnumber",
                    align: "center",
                    slot: 'jobnumber'
                },
                {
                    label: "项目名称",
                    prop: "projectname",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "partsdrawingnumber",
                    align: "center",
                    slot: 'partsdrawingnumber',
                    width: '150px',
                },
                {
                    label: "零件图号",
                    prop: "componentdrawingnumber",
                    align: "center",
                    slot: 'componentdrawingnumber',
                    width: '300px',

                },
                {
                    label: "材质",
                    prop: "material",
                    align: "center",
                    slot: 'material',
                    width: '200px',

                },
                {
                    label: "外径",
                    prop: "diameter",
                    align: "center",
                    slot: "diameter"
                },
                {
                    label: "壁厚",
                    prop: "wallthick",
                    align: "center",
                    slot: "wallthick",

                },
                {
                    label: "焊接工序",
                    prop: "processname",
                    align: "center",
                    slot: "processname",
                    width: '160px',
                },
                {
                    label: "焊口总数",
                    prop: "qty",
                    align: "center",
                    slot: "qty",
                },
                {
                    label: "倒角数",
                    prop: "qty",
                    align: "center",
                    slot: "qtydj",
                },
                {
                    label: "备注",
                    prop: "remark",
                    align: "center",
                    slot: "remark"
                },
            ]
            this.dialogVisible = true
            this.TKtype = TKtype

            if (TKtype == 'add') {
                this.getGH()
                this.addData_click()
                // let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/momwzc/weld/order/manager/getWeldInfoByCheckId', {
                // param:row.id
                // })

                // console.log(res);
                this.getWeldingProcedure()
                this.columns.push(
                    {
                        label: "操作",
                        prop: "cz",
                        align: "center",
                        slot: "cz"
                    },)

            } else {
                this.tableData = JSON.parse(JSON.stringify(data))

            }
            if (TKtype == 'sp') {

                this.columns.push(
                    {
                        label: "是否驳回",
                        prop: "checkstatus",
                        align: "center",
                        slot: "checkstatus"
                    },
                    {
                        label: "驳回原因",
                        prop: "reason",
                        align: "center",
                        slot: "reason",
                        width: "200px"

                    },
                )
            }
            this.getWeldingProcedure()
        },
        handleClose() {
            this.tableData = []
            this.dialogVisible = false
        },
    }
}
</script>      
<style>
.filename_box {
    position: relative;
}

.filename_select {
    width: 200px;
}

.filename_input {
    width: 200px;
    position: absolute;
}
</style>