<template>
    <el-dialog title="任务报工" center :visible.sync="dialogVisible" width="50%" :before-close="handleClose">
        <el-container>
            <el-main>
                <el-form ref="ruleForm" :inline="true" :model="formInline" label-width="100px"
                    class="demo-form-inline fromstyle">
                    <el-form-item label="工号:">
                        <span>{{ formInline.jobnumber }}</span>
                    </el-form-item>
                    <el-form-item label="部件图号:"> <span>{{ formInline.partsdrawingnumber }}</span>
                    </el-form-item>
                    <el-form-item label="部件名称:">
                        <span>{{ formInline.partsdrawingname }}</span>
                    </el-form-item>
                    <el-form-item label="零件图号:">
                        <span>{{ formInline.componentdrawingnumber }}</span>
                    </el-form-item>
                    <el-form-item label="工序:">
                        <span>{{ formInline.processname }}</span>
                    </el-form-item>
                    <el-form-item label="材质:">
                        <span>{{ formInline.material }}</span>
                    </el-form-item>
                    <el-form-item label="直径:">
                        <span>{{ formInline.diameter }}</span>
                    </el-form-item>

                    <el-form-item label="壁厚:">
                        <span>{{ formInline.wallthick }}</span>
                    </el-form-item>
                    <el-form-item label="焊口总数:">
                        <span>{{ formInline.qty }}</span>
                    </el-form-item>
                    <el-form-item label="报工焊口数:">
                        <span style="color: red;">*</span> <el-input @change="changeValue" style="width:200px;"
                            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" type="number" min="1"
                            :max="formInline.qty" v-model="formInline.hknumber"></el-input>
                    </el-form-item>
                    <el-form-item label="焊接工步:">
                        <span style="color: red;">*</span> <el-select v-model="formInline.processidarr" multiple>
                            <el-option v-for="item in WeldingWorkStepList"
                                :label="`${item.momprocessname}( ${item.gbbgs})`"
                                :value="item.id" :key="item.id"></el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="焊口编号:" v-show="formInline.processname.indexOf('对接焊') !== -1">
                        <span style="color: red;">*</span> <el-input style="width: 100px;" type="number" min="1"
                            v-model="weldingnumber1" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
                            @change="changeValue"></el-input>-
                        <el-input style="width: 100px;" v-model="weldingnumber2" disabled></el-input>
                    </el-form-item>
                    <!-- <el-form-item label="报工人:">
                        <el-select v-model="formInline.processid" placeholder="活动区域">
                            <el-option label="区域一" value="shanghai"></el-option>
                            <el-option label="区域二" value="beijing"></el-option>
                        </el-select>
                    </el-form-item> -->

                </el-form>
            </el-main>
        </el-container>
        <span slot="footer" class="dialog-footer">
            <el-button class="btn  bgcolor" @click="BG_click">报工</el-button>
            <el-button class="btn  " @click="handleClose">取 消</el-button>

        </span>
    </el-dialog>
</template>
<script>
import { t } from 'vxe-table'

export default {

    components: {
    },
    data() {
        return {
            WeldingWorkStepList: [],
            weldingnumber2: null,
            weldingnumber1: null,
            dialogVisible: false,
            formInline: { processname: '' }

        }
    },
    methods: {
        changeValue() {
            if (!this.formInline.hknumber || !this.weldingnumber1) {
                this.formInline.weldingnumber = ''
                return this.weldingnumber2 = null
            }
            if (this.formInline.processname.indexOf('对接焊') !== -1) {
                this.weldingnumber2 = Number(this.formInline.hknumber) + Number(this.weldingnumber1 - 1)
                this.formInline.weldingnumber = this.weldingnumber1 + '-' + this.weldingnumber2
            }


        },
        async BG_click() {
            //  

            if (this.formInline.processidarr.length == 0) {
                return this.$message({
                    message: '焊缝工步必选',
                    type: 'warning'
                });
            }
            this.formInline.processid = this.formInline.processidarr.toString()
            if (this.formInline.hknumber > this.formInline.qty || !this.formInline.hknumber) {
                return this.$message({
                    message: '报工焊口数必填且不大于总焊口数',
                    type: 'warning'
                });
            }
            //选择的工步对应能报工的数量如果超过焊口总数就提示
            let flag = false
            this.formInline.processidarr.map(selectitem => {//循环选中的工步id数组
                this.WeldingWorkStepList.map(arritem => {//工部下拉框数据
                    if (selectitem == arritem.id) {//进行对比id选出选中的id对应的数据可报工数量和填入的报工焊口数进行对比
                        if (arritem.gbbgs < this.formInline.hknumber) {//如果填入的大于可报的就提示就开启
                               flag=true
                            }
                  }
                })
           })
           if (flag) {
                return this.$message({
                    message: '报工焊口数有超过选择的工步可报工数',
                    type: 'warning'
                });
            }

            if (this.formInline.processname.indexOf('对接焊') !== -1) {
                if (this.weldingnumber2 > this.formInline.qty) {
                    return this.$message({
                        message: '起始编号到结束编号不在总焊口数范围',
                        type: 'warning'
                    });
                }
                if (!this.weldingnumber1 || this.weldingnumber1 == 0) {
                    return this.$message({
                        message: '焊口编号必填不为0',
                        type: 'warning'
                    });
                }
                this.saveEvent()
            } else {
                this.saveEvent()
            }


        },
        async saveEvent() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/weldingTaskReport', {
                ...this.formInline
            })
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
        init(row) {
            this.formInline = JSON.parse(JSON.stringify(row))
            this.formInline.weldingnumber = ''
            this.formInline.hknumber = ''
            this.weldingnumber2 = null,
                this.weldingnumber1 = null,
                this.processid = ''
            this.processidarr = ''
            this.dialogVisible = true
            this.getfindWeldingWorkStep()
        },
        async getfindWeldingWorkStep() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/findWeldingWorkStep', {
                routingdetailid: this.formInline.routingdetailid,
                id: this.formInline.id
            })
            res.data.map(item => {
                item.gbbgs=Number(this.formInline.qty) - Number(item.finishednum)
            })
            this.WeldingWorkStepList = res.data
        },
        handleClose() {
            this.dialogVisible = false
        },
    }

}
</script> 
<style lang="less">
.fromstyle {
    .el-form-item__content {
        width: 300px;
    }
}
</style>