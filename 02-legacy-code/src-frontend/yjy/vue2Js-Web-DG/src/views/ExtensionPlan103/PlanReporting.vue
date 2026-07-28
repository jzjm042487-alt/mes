
<template>
    <div id="bgstyle">
        <el-dialog title="报工" center @closed="handleClose" append-to-body top="20px" :visible.sync="dialogVisible"
            width="94%" :before-close="handleClose">
            <el-container v-loading="loading">
                <el-main>
                    <!-- <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>基础信息</h4>
                    </div> -->
                    <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">

                        <el-form-item label="工号:" style="margin-right:40px ;"> {{ formInline.momjobnumber }}</el-form-item>
                        <el-form-item label="部件图号:" style="margin-right:40px ;">{{ formInline.mompartsdrawingnumber }}
                        </el-form-item>
                        <el-form-item label="零件图号:" style="margin-right:40px ;">{{ formInline.momcomponentdrawingno }}
                        </el-form-item>
                        <el-form-item label="元件图号:" style="margin-right:40px ;">{{ }}
                        </el-form-item>
                        <el-form-item label="派工量:" style="margin-right:40px ;">{{ formInline.momplanquantity
                        }}</el-form-item>
                        <el-form-item label="完成量:" style="margin-right:40px ;"> {{ formInline.momcompletequantity
                        }}</el-form-item>
                        <!-- <el-form-item label="单根焊口数:" style="margin-right:40px ;">
                            {{ this.formInline.momspellingdetail ? this.formInline.momspellingdetail.split('+').length - 1 : ''
                            }}</el-form-item> -->
                        <el-form-item label="单根焊口数:" style="margin-right:40px ;">
                            {{ formInline.momoneweldjunction}}
                        </el-form-item>
                        <el-form-item label="总焊口数:"
                            style="margin-right:40px ;">{{ this.formInline.momspellingdetail ? (this.formInline.momspellingdetail.split('+').length - 1) *
                                formInline.momplanquantity : '' }}
                        </el-form-item>
                    </el-form>
                    <div v-show="formInline.momstatus != 2" class="fx" style="align-items: baseline;justify-content: space-between;">
                       <div style="display: flex;align-items: center;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>焊接报工</h4>
                        <el-button v-show="formInline.momstatus != 2" style="margin-left: 150px;" type="primary"
                            class="btn  bgcolor" @click="cf_click">报工</el-button>
                       </div>
                       <!-- <el-button  type="primary" class="btn  bgcolor" @click="FeedingdialogVisible=true">上料</el-button> -->
                    </div>

                    <div v-show="formInline.momstatus != 2" style="display: flex;justify-content: space-between;">
                        <div>
                            <el-radio-group @change="momweldingdirectionchange" v-model="ruleForm.momweldingdirection" style="padding: 10px;">
                                <el-radio label="正焊" border size="medium">正焊</el-radio>
                                <el-radio label="反焊" border size="medium">反焊</el-radio>
                            </el-radio-group>
                            <el-form :model="ruleForm" :rules="rules" ref="ruleForm">
                                <el-form-item label="头码:" prop="momheadercode" style="display: flex;">
                                    <el-input clearable ref="autoFocus"
                                        style="width: 400px;" v-model="ruleForm.momheadercode" @change="headerblur"
                                        placeholder="请输入内容"></el-input>
                                    <el-button  :autofocus="true" size="mini" type="primary"
                                        class="btn  bgcolor" @click="sctime('momheadercode')">生成</el-button> </el-form-item>
                                <el-form-item label="尾码:" prop="momtailcode" style="display: flex;">
                                     <el-input @change="headerblur" clearable ref="autoFocus1"
                                        style="width: 400px;" v-model="ruleForm.momtailcode" placeholder="请输入内容"></el-input>
                                    <el-button size="mini" type="primary" class="btn  bgcolor"
                                        @click="sctime('momtailcode')">生成</el-button></el-form-item>
                            </el-form>
                        </div>
                    </div>
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>拼法详情</h4>
                    </div>
                    <div class="pfstyle" v-loading="loadingcard">
                        <el-card class="box-card" :key="index + '21'" v-for="(item, index) in CardList"
                            style="width:270px;margin: 0 10px 10px 0;"
                            :style="{ backgroundColor: item.identificationcolor }">
                            <div style="display: flex;">
                                <div style="padding-right: 10px;">
                                    <p>段号:{{ item.momserialnumber }}</p>
                                    <p>材质:{{ item.mommaterial }}</p>
                                    <p>左磨光:{{ item.momleftpolish }}</p>
                                    <p>左缩口:{{ item.momleftnecking }}</p>
                                    <p>左焊口:{{ item.momleftweld }}</p>


                                    <p>左內镗:{{ item.momleftlnsideboring }}</p>
                                    <p>左倒角:{{ item.momleftchamfer }}</p>
                                    <!-- <p>左坡口:</p> -->
                                </div>
                                <div>
                                    <p>规格:{{ item.momspecification }}</p>
                                    <p>长度:{{ item.momlength }}</p>

                                    <p>右磨光:{{ item.momrightpolish }}</p>
                                    <p>右缩口:{{ item.momrightnecking }}</p>
                                    <p>右焊口:{{ item.momrightweld }}</p>
                                    <p>右内镗:{{ item.momrightlnsideboring }}</p>
                                    <p>右倒角:{{ item.momrightchamfer }}</p>
                                    <!-- <p>右坡口:</p> -->

                                </div>
                            </div>
                        </el-card>
                    </div>
                </el-main>
            </el-container>
        </el-dialog>

        <el-dialog title="上料" center @closed="handleCloseFeeding" append-to-body top="20px" :visible.sync="FeedingdialogVisible"
            width="50%" :before-close="handleCloseFeeding">

            <el-container v-loading="loading">
                <el-main>
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>材料条码</h4>
                    </div>
                    <div  style="height: 60vh;">
                        <div>
                            <el-form >
                                <el-form-item label="头码:" style="display: flex;">
                                    <el-input clearable 
                                        style="width: 400px;" v-model="Feedingd.momheadercode" placeholder="请输入内容"></el-input>
                                </el-form-item>
                                <el-form-item label="尾码:" style="display: flex;">
                                     <el-input clearable style="width: 400px;" v-model="Feedingd.momtailcode" placeholder="请输入内容"></el-input>
                                </el-form-item>
                            </el-form>
                        </div>
                        <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>材料详情</h4>
                    </div>
                    </div>
                    <div style="display: flex;justify-content: center;">
                        <el-button  size="mini" type="primary" @click="handleCloseFeeding" class="btn  bgcolor" >取消</el-button> 
                         <el-button  size="mini" type="primary" class="btn  bgcolor" >报工</el-button> 
                    </div>
                </el-main>
            </el-container>
        </el-dialog>

    </div>
</template>
<script>
export default {
    components: {
    },
    data() {
        return {
            // 上料弹窗输入框
            Feedingd:{
                momheadercode:'',
                momtailcode:''
            },

            FeedingdialogVisible:false,
            loading: false,
            loadingcard: false,
            ruleForm: {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '正焊',
            },
            rules: {
                momheadercode: [
                    { required: true, message: '请输入头码', trigger: 'blur' },
                ],
                momtailcode: [
                    { required: true, message: '请输入尾码', trigger: 'blur' },
                ],
            },
            formInline: {},
            dialogVisible: false,
            CardList: [],
        }
    },
    created() {
    },
    mounted() {
       
            
    },
    methods: {
        headerblur() {
            if (this.ruleForm.momheadercode) {
                 this.$refs.autoFocus1.focus();
                } else {
                    this.$refs.autoFocus.focus();
            }
        },//改变
        sctime(value) {
            this.ruleForm[value] = new Date().getTime()
            // console.log(this.ruleForm[value], new Date().getTime(), value);
        },
        momweldingdirectionchange(value) {
            this.searchdata()
        },
        async searchdata() {
            this.loadingcard = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan103/findPfMxListByID', {
                momspellingid: this.formInline.momspellingid,
                momspellingdetail: this.formInline.momspellingdetail, 
                hjfs:this.ruleForm.momweldingdirection=='正焊'?'asc':'desc '


            })

            this.CardList = res.data
            this.loadingcard = false
        },
        // 上料弹窗关闭
        handleCloseFeeding(){
            this.FeedingdialogVisible=false
            this.Feedingd.momheadercode=''
            this.Feedingd.momtailcode=''
        },
        handleClose() {
            this.dialogVisible = false
            this.ruleForm = {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '正焊',
            }
            this.CardList = []
        },
        // 初始化数据
        init(row) {
            this.formInline = JSON.parse(JSON.stringify(row))
            this.dialogVisible = true
            this.searchdata()
            this.$nextTick((_) => { 
                 if (this.ruleForm.momheadercode) {
                 this.$refs.autoFocus1.focus();
                } else {
                    this.$refs.autoFocus.focus();
            }
            })
           
        },
        // 复制功能
        copyToClipboard(text) {
            // 创建一个临时的textarea元素
            var textarea = document.createElement("textarea");
            // 将文本设置为textarea的值
            textarea.value = text;
            // 将textarea添加到DOM中
            document.body.appendChild(textarea);
            // 选中textarea中的文本
            textarea.select();
            // 执行浏览器的复制命令
            document.execCommand("copy");
            // 移除textarea元素
            document.body.removeChild(textarea);
        },
        // 报工按钮
        cf_click() {
            if(!this.ruleForm.momheadercode){
                this.ruleForm.momheadercode=new Date().getTime()+'A'
            }
            if(!this.ruleForm.momtailcode){
                this.ruleForm.momtailcode=new Date().getTime()+'B'
            }
            // this.copyToClipboard('头码：'+this.ruleForm.momheadercode+',尾码：'+this.ruleForm.momtailcode);return
            this.$refs.ruleForm.validate(async (valid) => {
                if (valid) {
                    this.loading = true
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan103/extensionPlanReportWork', {
                        ...this.formInline,
                        ...this.ruleForm

                    })
                    if (res.code == 200) {
                        this.$message({
                            message: res.msg,
                            type: 'success'

                        });
                        this.$emit('search_click')
                        this.saveinitdata()

                    } else {
                        this.loading = false
                        this.$message({
                            message: res.msg,
                            type: 'warning'
                        });
                    }

                } else {
                    console.log('error submit!!');
                    return false;
                }
            });
        },
        async saveinitdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan103/findExtensionPlanList' + '/' + 1 + "/" + 1, {
                id: this.formInline.id
            })
            this.formInline = { ...res.data[0] }
            if (this.formInline.momplanquantity == this.formInline.momcompletequantity) {
                this.handleClose()
                this.$emit('search_click')
            }
            this.ruleForm = {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '正焊',
            }
            this.loading = false
        }
    }
}
</script>
<style>
.bgbtnstyle {
    padding-right: 100px;

}

#spmain {
    padding: 10px
}

.MainHeader {
    display: flex;
    justify-content: space-between
}

.pfstyle {
    display: flex;
    flex-wrap: wrap;
    min-width: 100%;
    min-height: 350px;
}

.bgstyle {
    font-size: 24px;
}</style>