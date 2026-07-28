<template>
    <div>
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex " style="padding-top: 0;">
                        <div style="padding-right: 15px;">
                            工号
                            <el-input style="width: 160px" v-model="queryVo.momjobnumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                        </div>
                        <div style="padding-right: 15px;">
                            部件图号
                            <el-input style="width: 160px" v-model="queryVo.mompartsdrawingnumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                        </div>
                        <div style="padding-right: 15px;">
                            项目计划
                            <el-date-picker size="mini" @change="loadData(1)" format="yyyy-MM" v-model="queryVo.momprojectplan" type="month"
                                placeholder="项目计划">
                            </el-date-picker>
                        </div>
                    </div>
                </el-form>
                <div class="solution-header fx-e-c">
                    <div class="fx fx-group flex" style="align-items: center;">
                        <el-button size="small" @click="loadData(1)">筛选</el-button>
                        <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
                            <span class="icon iconfont">&#xe6b1;</span>
                        </button>
                    </div>
                </div>
            </div>
        </div>
        <div class="main-table">
        <!-- 主页表格 -->
        <div >
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>104质量文件上传</h4>
                </div>
                <div class="fx fx-group">
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
                    ref="multipleTable" height="34vh" :table-data="tableData" @selection-change="handleSelectionChange"
                    :isPagination="isPagination" @handleRowClick="handleRowClick" @checkbox-change="handleRowClick"
                    @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber">
                    <template slot="createdBy" slot-scope="{row}">
                        <span>{{ row.momCreateEdit.createdBy || '-' }}</span>
                    </template>
                    <template slot="action" slot-scope="{row}">
                        <el-button size="small" @click.stop="datalist_change(row, 1)">维护</el-button>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 文件详情 -->
        <div class="flex" style="padding-bottom: 15px;width: 98%;margin: auto;justify-content: space-between;">
            <div style=" width: 100%;">
                <div class="table-header fx-b-c" style="padding: 0px">
                    <div class="fx" style="align-items: baseline">
                        <span class="f-title-icon f-text-orna-bill">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>文件详情</h4>
                    </div>
                </div>
                <div v-loading="loading" element-loading-text="加载中...">
                    <el-table :data="material_detail" :border="true" :height="tableHeight" ref="ELTABLE2"
                        :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                        <el-table-column align="center" fixed="left" type="index" width="50"
                            label="序号"></el-table-column>
                        <el-table-column align="center" label="文件名称" prop="momfilename" resizable></el-table-column>
                        <el-table-column align="center" label="文件类型" prop="momfiletype" resizable>
                             <template slot-scope="{row}">
                              <span v-if="row.momfiletype==1">图片</span>
                              <span v-if="row.momfiletype==2">pdf</span>
                              <span v-if="row.momfiletype==3">word</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" label="上传人" prop="momuploader" resizable></el-table-column>
                        <el-table-column align="center" label="上传时间" prop="momuploadtime" resizable></el-table-column>
                        <el-table-column align="center" label="操作" width="150" prop="weldsNumber" resizable>
                            <template slot-scope="{ row }">
                                <el-button size="small" @click="datalist_change(row, 2)">预览</el-button>
                                <el-button size="small" @click="datalist_change(row, 3)">删除</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                </div>
            </div>
        </div>
        </div>
        <!-- 维护 -->
        <modals ref="modal" modal_title="维护" :button_show="true" save_title="保 存" @cancellation="cancellation(1)"
            top="4vh" modal_width="65%" @save="saveclick">
            <div>
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex "
                        style="padding-top: 0;justify-content: space-between;width: 100%;padding-bottom: 10px;">
                        <div class="flex">
                            <div style="padding-right: 15px;">
                                工号：{{ handleRowClickdata.momjobnumber }}
                            </div>
                            <div style="padding-right: 15px;">
                                部件图号：{{ handleRowClickdata.mompartsdrawingnumber }}
                            </div>
                        </div>
                        <div><el-button size="small" @click="Addrow_change">新增行</el-button></div>
                    </div>
                </el-form>
                <div class="draggable">
                    <!--  row-key="id" -->
                    <el-table :data="fileListdata" class="sortable-list" :border="true" :height="tableHeight2"
                        :header-cell-style="tableHeaderColor">
                        <el-table-column align="center" fixed="left" type="index" width="50"
                            label="序号"></el-table-column>
                        <el-table-column align="center" label="文件名称" prop="momfilename" resizable>
                             <template slot-scope="{row}">
                               <el-input style="width: 97%"   v-model.number="row.momfilename"  clearable size="mini"></el-input>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" label="文件类型" prop="momfiletype" resizable>
                            <template slot-scope="{row}">
                              <span v-if="row.momfiletype==1">图片</span>
                              <span v-if="row.momfiletype==2">pdf</span>
                              <span v-if="row.momfiletype==3">word</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" width="210" label="操作" prop="" resizable>
                            <template slot-scope="scope">
                                <div class="flex" @click="UploadIndex_change(scope)">
                                     <el-upload action :limit="1" ref="rawmateriauploadref" style="margin-right: 10px;" :show-file-list="false"
                                        :http-request="UploadImage" :file-list="fileList">
                                        <el-button size="small">上传</el-button>
                                    </el-upload>
                                    <el-button size="small" :disabled="!scope.row.momfileid" @click="detect_change(scope, 1)">预览</el-button>
                                    <el-button size="small" @click="detect_change(scope, 2)">删除</el-button>
                                </div>
                            </template>
                        </el-table-column>
                    </el-table>
                </div>

            </div>
        </modals>
        <!-- 预览图片 -->
        <el-dialog title="预览" top="4vh" center :visible.sync="image_Preview" width="80%" :close-on-click-modal="true"
            :show-close="false">
            <img v-if="momfiletype==1" style="max-width: 100%; max-height: 80vh; object-fit: contain;margin: auto;display: flex;" :src="fileUrl" alt="">
            <div v-if="momfiletype==2||momfiletype==3">
                 <iframe :src="fileUrl" id="iframeBox" ref="iframeRef" frameborder="0"
                style="width: 100%; height: 75vh"></iframe>
            </div>
        </el-dialog>
    </div>
</template>

<script>
import axios from "axios";
import Sortable from 'sortablejs'
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "HomeView",
    components: {
        modals, VTable
    },
    data() {
        return {
            fileUrl:'',
            image_Preview: false,
            fileList: [],
            momfiletype:'',
            material_detail: [],
            fileListdata: [],   //弹窗列表
            handleRowClickdata: {}, //主列表行点击数据
            listindex:'',
            // 组列表筛选条件
            queryVo: {
                momjobnumber: '',  
                mompartsdrawingnumber: "", 
                momprojectplan:''
            },
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据 
            columns: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                },
                {
                    label: '维护文件数',
                    prop: 'documentcount',
                    align: "center",
                },
                {
                    label: '项目计划',
                    prop: 'momprojectplan',
                    align: "center",
                },
                {
                    label: '操作',
                    slot: 'action',
                    width: '100',
                    align: "center"
                },
            ],
            loading: false,
            tableHeight:'',
            tableHeight2:'',
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
        };
    },
    computed: {},
    watch: {

    },
    mounted() {
        window.onresize = () => {
        return (() => {
            this.tableHeight = window.innerHeight - 450 + "px";
            this.tableHeight2 = window.innerHeight - 260 + "px";
        })();
        };
    },
    created() {
        this.tableHeight = window.innerHeight - 450 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
        this.queryVo.momprojectplan=util.datachange()
        this.loadData(); //获取车间数据
    },
    methods: {
        // 获取当前行内的index
        UploadIndex_change(scope){
            this.listindex=scope.$index
        },
        // 上传文件 请求后台接口
        async uploadimg(file) {
            let that = this
            that.$Loading.service();
            const formData = new FormData()
            formData.append('files', file.file)
            axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData,
                {
                    headers: { //头部参数
                        'Content-Type': 'multipart/form-data'
                        // header('Access-Control-Allow-Origin:*')
                    }
                }).then(function (res) { //请求成功
                    let loadingInstance = that.$Loading.service();
                    that.$nextTick(() => { loadingInstance.close(); });
                    that.fileList = []
                    that.$refs.rawmateriauploadref.clearFiles();
                    if (res.status == 200) {
                        that.fileListdata[that.listindex].momfileid = res.data
                        that.fileListdata[that.listindex].momfilename= file.file.name
                         let name = file.file.name.split('.')
                         const types = name[name.length - 1]; //获取文件后缀
                          // 1：图片，2：pdf，3：word
                         if(types=='jpg'||types=='png'){
                            that.fileListdata[that.listindex].momfiletype=1
                         }else if(types=='pdf'){
                            that.fileListdata[that.listindex].momfiletype=2
                         }else if(types=='docx'||types=='doc'){
                            that.fileListdata[that.listindex].momfiletype=3
                         }
                        that.$message({ message: '文件上传成功！', type: 'success' });
                    }
                }).catch(function (err) {
                    let loadingInstance = that.$Loading.service();
                    that.$nextTick(() => { loadingInstance.close(); });
                    that.fileList = []
                    that.$refs.rawmateriauploadref.clearFiles();
                     that.$message({ message: '文件上传失败', type: 'error' });
                })

        },
        //上传文件按钮
        UploadImage(file) {
            let name = file.file.name.split('.')
            const types = name[name.length - 1]; //获取文件后缀
            // 1：图片，2：pdf，3：word
            const fileType = ["jpg", "png", "pdf","doc","docx"].some((item) => item === types);
            if (!fileType) {
                this.fileList = []
                this.$message.error("请选择png,jpg,pdf,docx,doc格式的文件！");
                return;
            }
            this.uploadimg(file)
        },
        // 新增行操作
        Addrow_change() {
            let fileListdata=[{
                "id": "",
                "mompartorderplanid": this.handleRowClickdata.id,
                "momserialnumber": "",
                "momfileid": "",
                "momfilename": "",
                "momfiletype": ""
            }]
            this.fileListdata=this.fileListdata.concat(fileListdata)
        },
        // 预览  删除行操作
        detect_change(scope,type) {
            this.fileUrl=''
            if(type==1){
                 this.momfiletype=scope.row.momfiletype
                if(scope.row.momfiletype==3){
                    this.fileUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + scope.row.momfileid
                    this.image_Preview = true
                    setTimeout(() => {
                        this.image_Preview = false
                         this.$message.success("文件下载成功！");return
                    }, 200);
                }else{
                     this.fileUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + scope.row.momfileid
                     this.image_Preview = true
                }
            }else{
                this.fileListdata.splice(scope.$index, 1)
            }
        },
        // 拖拽排序
        initSort() {
            const el = document.querySelectorAll('.draggable .el-table__body-wrapper > table > tbody')[0]
            const sortable = new Sortable(el, {
                delay: 0,
                onEnd: (evt) => { // 监听拖动结束事件
                    const currRow = this.material_detail.splice(evt.oldIndex, 1)[0]
                    this.material_detail.splice(evt.newIndex, 0, currRow)
                }
            })
        },
        // 获取详情列表数据
        get_queryDataList(e) {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/fileMaintenance/queryDataList", {
                "mompartorderplanid": this.handleRowClickdata.id,
                "limitlength": 100,
                "startpage": 1
            }).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        if(e==1){
                            this.fileListdata=res.data.data||[]
                        }else{
                            this.material_detail=res.data.data||[]
                        }
                    } else {
                        this.material_detail=[]
                        this.$message({ type: "error", message: res.data.info || '获取产品类型失败！' });
                    }
                }
            });
        },
        //主列表 1维护  2预览 3删除 
        datalist_change(row, type) {
            if (type == 1) {
                this.handleRowClickdata=row
                this.$refs.modal.handchange(true);
                this.get_queryDataList(1)
            } else if (type == 2) {
                this.momfiletype=row.momfiletype
                 this.fileUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + row.momfileid
                if(row.momfiletype==3){
                    this.image_Preview = true
                    setTimeout(() => {
                        this.image_Preview = false
                         this.$message.success("文件下载成功！");return
                    }, 200);
                }else{
                     this.image_Preview = true
                }
            }else{
                  this.$confirm('确定要删除吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                   let loadingInstance = this.$Loading.service();
                        this.$http.post("/api/dgmompt/dgmomgl/v1.0/fileMaintenance/deleteFile", {
                            mompartorderplanid:this.handleRowClickdata.id,
                            ids: row.id,
                        }).then((res) => {
                            this.$nextTick(() => { loadingInstance.close(); });
                            if (res.status == 200) {
                                if (res.data.status == 200) {
                                    this.$message({ type: "success", message: '删除成功！' });
                                    let index=this.selectData.findIndex(item=>item.id==this.handleRowClickdata.id)
                                    this.tableData[index].documentcount--
                                    this.get_queryDataList()
                                } else {
                                    this.$message({ type: "error", message: res.data.info||'删除失败' });
                                }
                            }
                        });
                }).catch(() => { });
            }
        },
        //   表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 查看弹窗弹窗取消
        cancellation(e) {
            this.$refs.modal.handchange(false);
            this.fileListdata = []
        },
        // 弹窗确定
        saveclick(e) {
            if (this.fileListdata.length == 0) {
                this.$message({ type: "error", message: "暂无可保存的数据！" }); return;
            }
            for (let index = 0; index < this.fileListdata.length; index++) {
                let item = this.fileListdata[index]
                item.mompartorderplanid=this.handleRowClickdata.id 
                item.momserialnumber=index+1
                if(!item.momfileid){
                    this.$message({ type: "error", message: "请上传第"+(index+1)+'行的文件' }); return;
                }
                item.momfilename = util.trim(item.momfilename);
            }
            let datas = {
                id: this.handleRowClickdata.id,
                fileList:this.fileListdata
            }
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/fileMaintenance/addFile", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                // console.log('提交接口',res)
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.$message({ type: "success", message: '保存成功！' });
                        this.cancellation()
                        setTimeout(() => {
                            this.loadData(1)
                        }, 300);
                    } else {
                        this.$message({ type: "error", message: res.data.info || '保存失败！' });
                    }
                }
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.queryVo = util.funtrim(this.queryVo);
            this.handleRowClickdata = {}
            this.material_detail=[]
           let loadingInstance = this.$Loading.service();
            let datas = this.queryVo
            datas.startpage=this.isPagination.pageNumber
             datas.limitlength=this.isPagination.pageSize
             datas.momprojectplan=datas.momprojectplan?util.FormatTime(datas.momprojectplan,1):''
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/fileMaintenance/queryPartPlanList", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                // console.log('获取列表数据',res)
                if (res.status == 200) {
                    if(res.data.status==200){
                        this.tableData = res.data.data||[]
                        this.isPagination.total = res.data.count
                    }else {
                        this.isPagination.total = 0
                        this.tableData = [];
                    }
                } 
            });
        },
        // 主列表行点击事件
        handleRowClick(row) {
            this.handleRowClickdata = row;
            if (!row.isChecked) {
                this.tableData.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
            this.get_queryDataList()
        },
        // 重置主列表筛选条件
        resetForm() {
            this.queryVo = util.resetForm(this.queryVo)
            this.loadData(1);
        },
        //主列表 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.loadData(1);
        },
        // 主列表 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData();
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            this.selectData = e;
        },
    },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px;
}

.el-table__fixed-right {
    height: 100% !important;
}

.el-tree--highlight-current .el-tree-node.is-current>.el-tree-node__content {
    color: #000;
    background-color: var(--Qcolor);
}

.el-table-filter__list-item.is-active {
    background-color: var(--color);
    color: #fff;
}

.el-table th.el-table__cell>.cell.highlight {
    color: var(--color);
}

.el-table-filter__checkbox-group label.el-checkbox {
    text-align: center !important;
}

.header_view {
    flex-wrap: wrap;
    /* width: 99%; */
    margin: auto;
    padding-top: 10px;
    padding-bottom: 0;
}

.header_view>div>span {
    font-weight: 600;
}

.header_view>div {
    margin-right: 20px;
    margin-bottom: 15px;
}


.el-table--mini {
    font-size: 13px;
}

.el-table__empty-text {
    line-height: 200px;
}
</style>