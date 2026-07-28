<template>
    <div class="web-body-bg fx-col">
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex" style="padding-top: 0;">
                        <div class="filter-item">
                            SOP名称
                            <el-input
                                v-model="queryVo.sopName"
                                style="width: 160px"
                                clearable
                                placeholder="SOP名称"
                                size="mini"
                                @keyup.enter.native="loadData(1)"
                            />
                        </div>
                        <div class="filter-item">
                            文件号
                            <el-input
                                v-model="queryVo.fileNo"
                                style="width: 160px"
                                clearable
                                placeholder="文件号"
                                size="mini"
                                @keyup.enter.native="loadData(1)"
                            />
                        </div>
                        <div class="filter-item">
                            车间
                            <el-select
                                v-model="queryVo.workShopId"
                                size="mini"
                                style="width: 160px;"
                                clearable
                                filterable
                                placeholder="选择车间"
                                @change="loadData(1)"
                            >
                                <el-option
                                    v-for="item in workshopList"
                                    :key="item.id"
                                    :label="item.momFactoryName"
                                    :value="item.id"
                                />
                            </el-select>
                        </div>
                        <div class="filter-item">
                            文件名称
                            <el-input
                                v-model="queryVo.fileName"
                                style="width: 160px"
                                clearable
                                placeholder="文件名称"
                                size="mini"
                                @keyup.enter.native="loadData(1)"
                            />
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

        <div class="main-table fx-col fx-fill">
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>SOP管理</h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" @click="inspectclick">新增</el-button>
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable
                    ref="multipleTable"
                    :isBorder="true"
                    :columns="columns"
                    :height="tableHeight"
                    :table-data="tableData"
                    :isPagination="isPagination"
                    @selection-change="handleSelectionChange"
                    @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber"
                >
                    <template slot="createdBy" slot-scope="{ row }">
                        <span>{{ (row.momCreateEdit && row.momCreateEdit.createdBy) || '-' }}</span>
                    </template>
                    <template slot="createdOn" slot-scope="{ row }">
                        <span>{{ (row.momCreateEdit && row.momCreateEdit.createdOn) || '-' }}</span>
                    </template>
                    <template slot="action" slot-scope="{ row }">
                        <el-button size="small" @click="datalist_change(row, 3)">预览</el-button>
                        <el-button size="small" @click="datalist_change(row, 1)">编辑</el-button>
                        <el-button
                            size="small"
                            class="btn-delete"
                            @click="datalist_change(row, 2)"
                        >删除</el-button>
                    </template>
                </VTable>
            </div>
        </div>

        <modals
            ref="modal"
            modal_title="SOP维护"
            :disabled="disabled"
            :button_show="true"
            save_title="保 存"
            top="4vh"
            modal_width="35%"
            @cancellation="cancellation"
            @save="saveclick"
        >
            <el-form label-width="100px" class="fx fx-warp">
                <div class="header_view" style="padding-top: 0; width: 100%;">
                    <div style="width: 100%;">
                        <span>车间：</span><span class="required">*</span>
                        <el-select
                            v-model="workShopId"
                            size="small"
                            style="width: 80%;"
                            clearable
                            filterable
                            placeholder="请选择车间"
                        >
                            <el-option
                                v-for="item in workshopList"
                                :key="item.id"
                                :label="item.momFactoryName"
                                :value="item.id"
                            />
                        </el-select>
                    </div>
                    <div class="flex form-row">
                        <span>名称：</span><span class="required">*</span>
                        <el-input
                            v-model="sopName"
                            type="textarea"
                            :rows="3"
                            style="width: 80%;"
                            clearable
                            placeholder="请输入SOP名称"
                            size="small"
                        />
                    </div>
                    <div class="flex form-row">
                        <span>文件号：</span><span class="required">*</span>
                        <el-input
                            v-model="fileNo"
                            style="width: 80%;"
                            clearable
                            placeholder="请输入文件号"
                            size="small"
                        />
                    </div>
                    <div v-if="fileName" class="flex form-row">
                        <span>已选文件：</span>{{ fileName }}
                    </div>
                    <div class="flex form-row">
                        <span>文件：</span><span class="required">*</span>
                        <el-upload
                            action
                            :limit="1"
                            ref="rawmateriauploadref"
                            :show-file-list="false"
                            drag
                            :http-request="Uploadpdf"
                            :file-list="fileListpdf"
                        >
                            <i class="el-icon-upload"></i>
                            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
                            <div slot="tip" class="el-upload__tip">只能上传pdf文件</div>
                        </el-upload>
                    </div>
                </div>
            </el-form>
        </modals>

        <el-dialog
            title="PDF预览"
            center
            append-to-body
            top="4vh"
            width="80%"
            :visible.sync="previewPopup"
            :close-on-click-modal="false"
            @closed="previewPopup = false"
        >
            <iframe :src="fileUrl" frameborder="0" style="width: 100%; height: 75vh" />
        </el-dialog>
    </div>
</template>

<script>
import axios from "axios";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/VTable/index.vue";

const FUZZY_FIELDS = ["sopName", "stepInformation", "fileName", "fileNo"];

export default {
    name: "TestHome",
    components: { modals, VTable },
    data() {
        return {
            previewPopup: false,
            fileUrl: "",
            workshopList: [],
            workShopId: "",
            sopName: "",
            attachmentId: "",
            fileName: "",
            fileNo: "",
            handleRowClickdata: {},
            queryVo: {
                fileNo: "",
                workShopId: "",
                sopName: "",
                fileName: "",
            },
            fileListpdf: [],
            tableData: [],
            columns: [
                { label: "SOP名称", prop: "sopName", width: "350", align: "center" },
                { label: "文件名称", prop: "fileName", width: "350", align: "center" },
                { label: "文件号", prop: "fileNo", align: "center" },
                { label: "车间", prop: "workShopIdName", align: "center" },
                { label: "创建人", slot: "createdBy", align: "center" },
                { label: "创建时间", slot: "createdOn", align: "center" },
                { label: "操作", slot: "action", width: "210", align: "center" },
            ],
            tableHeight: "",
            disabled: false,
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
        };
    },
    created() {
        this.updateTableHeight();
        this.get_workshopList();
    },
    mounted() {
        window.addEventListener("resize", this.updateTableHeight);
    },
    beforeDestroy() {
        window.removeEventListener("resize", this.updateTableHeight);
    },
    methods: {
        updateTableHeight() {
            this.tableHeight = window.innerHeight - 170 + "px";
        },
        getWorkshopNameMap() {
            const map = {};
            this.workshopList.forEach((item) => {
                map[item.id] = item.momFactoryName;
            });
            return map;
        },
        resetModalForm() {
            this.handleRowClickdata = {};
            this.workShopId = "";
            this.sopName = "";
            this.attachmentId = "";
            this.fileName = "";
            this.fileNo = "";
            this.fileListpdf = [];
            if (this.$refs.rawmateriauploadref) {
                this.$refs.rawmateriauploadref.clearFiles();
            }
        },
        get_workshopList() {
            const loadingInstance = this.$Loading.service();
            const datas = { datalist: [], IsUsePagination: false };
            this.$http
                .post(
                    "/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter",
                    this.$axiosdata(datas)
                )
                .then((res) => {
                    if (res.status === 200) {
                        this.workshopList = res.data.returnValue.result || [];
                        this.loadData(1);
                    } else {
                        this.workshopList = [];
                    }
                })
                .finally(() => {
                    this.$nextTick(() => loadingInstance.close());
                });
        },
        upload_request(file) {
            const loadingInstance = this.$Loading.service();
            const formData = new FormData();
            formData.append("files", file.file);
            axios
                .post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formData, {
                    headers: { "Content-Type": "multipart/form-data" },
                })
                .then((res) => {
                    if (res.status === 200) {
                        this.fileName = file.file.name;
                        this.attachmentId = res.data;
                        this.$message.success("文件上传成功！");
                    }
                })
                .catch(() => {
                    this.$message.error("文件上传失败！");
                })
                .finally(() => {
                    this.fileListpdf = [];
                    if (this.$refs.rawmateriauploadref) {
                        this.$refs.rawmateriauploadref.clearFiles();
                    }
                    this.$nextTick(() => loadingInstance.close());
                });
        },
        Uploadpdf(file) {
            const ext = file.file.name.split(".").pop().toLowerCase();
            if (ext !== "pdf") {
                this.$message.error("格式错误！请重新选择pdf格式的文件");
                this.fileListpdf = [];
                return;
            }
            this.upload_request(file);
        },
        datalist_change(row, type) {
            if (type === 1) {
                this.handleRowClickdata = row;
                this.workShopId = row.workShopId;
                this.sopName = row.sopName;
                this.attachmentId = row.attachmentId;
                this.fileName = row.fileName;
                this.fileNo = row.fileNo;
                this.$refs.modal.handchange(true);
            } else if (type === 2) {
                this.$confirm("删除后不可恢复，确定要删除吗?", "温馨提示", {
                    confirmButtonText: "确定",
                    cancelButtonText: "取消",
                    type: "warning",
                })
                    .then(() => {
                        const loadingInstance = this.$Loading.service();
                        this.$http
                            .post("/api/dgmompt/dgmomgl/v1.0/sopfilepage_frm/batchdeleteandsave", {
                                ids: [row.id],
                            })
                            .then((res) => {
                                if (res.status !== 500) {
                                    this.$message.success("删除成功！");
                                    if (row.attachmentId) {
                                        this.$http.delete(
                                            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
                                                row.attachmentId
                                        );
                                    }
                                    this.loadData(1);
                                }
                            })
                            .finally(() => {
                                this.$nextTick(() => loadingInstance.close());
                            });
                    })
                    .catch(() => {});
            } else {
                this.fileUrl =
                    "http://" +
                    location.host +
                    "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
                    row.attachmentId;
                this.previewPopup = true;
            }
        },
        cancellation() {
            this.$refs.modal.handchange(false);
            this.resetModalForm();
        },
        saveclick() {
            if (!this.workShopId) {
                this.$message.error("请选择车间");
                return;
            }
            if (!this.sopName) {
                this.$message.error("请输入SOP名称");
                return;
            }
            if (!this.fileNo) {
                this.$message.error("请输入文件号");
                return;
            }
            if (!this.attachmentId) {
                this.$message.error("请上传PDF文件！");
                return;
            }
            this.sopName = util.trim(this.sopName);
            const loadingInstance = this.$Loading.service();
            const datas = {
                id: this.handleRowClickdata.id,
                workShopId: this.workShopId,
                sopName: this.sopName,
                attachmentId: this.attachmentId,
                fileName: this.fileName,
                fileNo: this.fileNo,
            };
            this.$http
                .post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/sopFile", datas)
                .then((res) => {
                    if (res.status !== 500) {
                        this.$message.success("保存成功！");
                        this.cancellation();
                        this.loadData();
                    }
                })
                .finally(() => {
                    this.$nextTick(() => loadingInstance.close());
                });
        },
        buildFilterDatalist() {
            const list = [];
            Object.keys(this.queryVo).forEach((key) => {
                const value = this.queryVo[key];
                if (Array.isArray(value)) {
                    if (value.length > 0) {
                        list.push({
                            name: key,
                            value: value.join(","),
                            Compare: FUZZY_FIELDS.includes(key) ? 6 : 0,
                        });
                    }
                } else if (value) {
                    list.push({
                        name: key,
                        value,
                        Compare: FUZZY_FIELDS.includes(key) ? 6 : 0,
                    });
                }
            });
            return list;
        },
        loadData(resetPage) {
            if (resetPage === 1) {
                this.isPagination.pageNumber = 1;
            }
            const loadingInstance = this.$Loading.service();
            this.queryVo = util.funtrim(this.queryVo);
            const workshopMap = this.getWorkshopNameMap();
            const datas = {
                datalist: this.buildFilterDatalist(),
                IsUsePagination: true,
                pageNumber: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
            };
            this.$http
                .post(
                    "/api/dgmompt/dgmomgl/v1.0/sopfilepage_frm/extension/filter",
                    this.$axiosdata(datas)
                )
                .then((res) => {
                    if (res.status === 200) {
                        const result = res.data.returnValue.result || [];
                        result.forEach((item) => {
                            item.workShopIdName = workshopMap[item.workShopId] || "";
                        });
                        this.tableData = result;
                        this.isPagination.total =
                            res.data.returnValue.pagination.totalCount;
                    } else {
                        this.isPagination.total = 0;
                        this.tableData = [];
                    }
                })
                .finally(() => {
                    this.$nextTick(() => loadingInstance.close());
                });
        },
        inspectclick() {
            this.resetModalForm();
            this.$refs.modal.handchange(true);
        },
        resetForm() {
            this.queryVo = {
                fileNo: "",
                workShopId: "",
                sopName: "",
                fileName: "",
            };
            this.loadData(1);
        },
        handlePageSize(size) {
            this.isPagination.pageSize = size;
            this.loadData(1);
        },
        handlePageNumber(page) {
            this.isPagination.pageNumber = page;
            this.loadData();
        },
        handleSelectionChange() {},
    },
};
</script>

<style scoped>
.filter-item {
    padding-right: 15px;
}

.required {
    color: red;
}

.btn-delete {
    background-color: #f78989;
    border: 1px solid #f78989;
}

.header_view {
    flex-wrap: wrap;
    margin: auto;
    padding-top: 10px;
    padding-bottom: 0;
}

.header_view > div > span {
    font-weight: 600;
}

.header_view > div,
.form-row {
    margin-right: 20px;
    margin-bottom: 15px;
    align-items: center;
    width: 100%;
}

.el-table--mini {
    font-size: 13px;
}

.el-table__empty-text {
    line-height: 200px;
}
</style>
