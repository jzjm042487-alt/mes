<template>
    <div>
        <modals ref="closemodal" modal_title="关闭" :button_show="true" save_title="确 定" @cancellation="handleCancellation"
            top="10vh" modal_width="35%" @save="handleSave">
            <div>
                <el-form label-width="100px" class="fx fx-warp" @submit.native.prevent>
                    <div style="width: 100%;justify-content: space-between;padding-bottom: 10px;" class="fx">
                        <div class="header_view" style="padding-top: 0;width: 100%;">
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>关闭时间：</span>
                                {{ form.momCloseTime }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>关闭人员：</span>
                                {{ form.momClosePersonName }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>关闭班组：</span>
                                 <el-select @change="changeTeam" size="small" filterable v-model="form.momTeamId"  style="width: 80%" placeholder="请选择">
                                <el-option v-for="(item, index) in TeamList" :key="item.id" :label="item.momTeamName" :value="item.id"></el-option>
                               </el-select>
                            </div>
                             <div class="flex" style="align-items: center;width: 100%;">
                                <span>关闭说明：</span>
                                <el-input maxlength="200" style="width: 80%" size="small" show-word-limit v-model="form.momCloseReason" placeholder="请输入关闭说明" type="textarea" :rows="5"></el-input>
                            </div>
                        </div>
                    </div>
                </el-form>
            </div>
        </modals>
    </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
export default {
    name: "CloseModal",
    components: {
        modals
    },
    props: {
        rowId: {
            type: String,
            default: ''
        }
    },
    data() {
        return {
            form: {
                momTeamId: "", //班组id
                momTeamName: "", //班组名称
                momCloseReason: "", //关闭说明
                momClosePersonName: "", //关闭人名称
                momCloseTime: "", //关闭时间
                momClosePersonId: "", //关闭人id
            },
            TeamList: [] //班组下拉数据
        };
    },
    created() {
        this.form.momCloseTime = util.datachange(new Date());
        this.getDefaultLoginPersonAndTeam();
    },
    methods: {
        // 提问班组改变时，获取班组班组名称
        changeTeam(data) {
            if (data) {
                this.form.momTeamName = this.TeamList.find((item) => item.id == data).momTeamName || "";
            }
        },
        // 根据当前登录人获取信息
        getDefaultLoginPersonAndTeam() {
           this.$http.get("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryTeamData").then((res) => {
                if (res.status == 200) {
                    if(res.data.status == 200){
                        this.TeamList = res.data.allTeams || [];
                        this.form.momTeamId = res.data.userTeams.length > 0 ? res.data.userTeams[0].id || "" : "";
                        this.form.momTeamName = res.data.userTeams.length > 0 ? res.data.userTeams[0].momTeamName || "" : "";
                    }else{
                        this.TeamList =  [];
                        this.form.momTeamId =  "";
                        this.form.momTeamName =  "";
                        this.$message.error(res.data.info || "获取班组失败");
                    }
                }
            });
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam").then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.form.momClosePersonId = res.data.data[0].id;
                        this.form.momClosePersonName = res.data.data[0].employeename;
                    }else{
                        this.form.momClosePersonId = '';
                        this.form.momClosePersonName = '';
                        this.$message.error(res.data.info || "获取当前登录人失败");
                    }
                }
            });
        },
        open() {
            this.$refs.closemodal.handchange(true);
            this.getDefaultLoginPersonAndTeam();
        },
        handleCancellation() {
            this.$refs.closemodal.handchange(false);
            this.form.momCloseReason = "";
            this.$emit('cancellation');
        },
        handleSave() {
            if (this.form.momCloseReason == "") {
                this.$message({ type: "error", message: "请输入关闭说明!" });
                return;
            }
            let datas = {
                ...this.form,
                id: this.rowId
            }
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/closeProblem", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.$message({ type: "success", message: '关闭成功！' });
                        this.handleCancellation();
                        this.$emit('success');
                    } else {
                        this.$message({ type: "error", message: res.data.info || "关闭失败!" + res.data.status });
                    }
                }
            });
        }
    }
};
</script>
<style scoped>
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
</style>
