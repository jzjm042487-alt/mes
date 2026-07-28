<template>
    <div>
        <modals ref="modal" modal_title="详情" :button_show="false" @cancellation="handleCancellation" top="10vh"
            modal_width="35%">
            <div>
                <el-form label-width="100px" class="fx fx-warp" @submit.native.prevent>
                    <div style="width: 100%;justify-content: space-between;padding-bottom: 10px;" class="fx">
                        <div class="header_view" style="padding-top: 0;width: 100%;">
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>问题分类：</span>{{ data.momCategory }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>问题状态：</span><el-tag size="mini" effect="dark"
                                    :type="data.momStatus == 0 ? 'danger' : 'success'">{{ data.momStatus == 0 ? '待处理' : '已关闭' }}</el-tag>
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>提交时间：</span>{{ data.momQuestionTime }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>提交班组：</span>{{ data.momTeamName }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>提交人员：</span>{{ data.momCreateEditCreatedBy }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>问题描述：</span>{{ data.momDescription }}
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;">
                                <span>问题附件：</span>
                                <el-image v-if="imagesurl" style="width: 100px; height: 100px" :src="imagesurl"
                                    fit="scale-down" :preview-src-list="data.attachmentIds">
                                </el-image>
                                <div v-else>暂无附件</div>
                            </div>
                            <el-divider content-position="left" v-if="data.momStatus==1">关闭信息</el-divider>
                             <div class="flex" style="align-items: center;width: 100%;padding-top: 10px;" v-if="data.momStatus==1">
                                <span>关闭人：</span>
                                <div>
                                    {{data.momClosePersonName}}
                                </div>
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;" v-if="data.momStatus==1">
                                <span>关闭时间：</span>
                                <div>
                                    {{data.momCloseTime}}
                                </div>
                            </div>
                            <div class="flex" style="align-items: center;width: 100%;" v-if="data.momStatus==1">
                                <span>关闭说明：</span>
                                <div>
                                    {{data.momCloseReason}}
                                </div>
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
export default {
    name: "DetailModal",
    components: {
        modals
    },
    props: {
        data: {
            type: Object,
            default: () => ({})
        },
        actionUrl: {
            type: String,
            default: ''
        }
    },
    data() {
        return {
            imagesurl: ''
        };
    },
    watch: {
        data: {
            handler(val) {
                this.init(val);
            },
            immediate: true,
            deep: true
        }
    },
    methods: {
        init(row) {
            if (row && row.attachmentIds && row.attachmentIds.length > 0) {
                this.imagesurl = row.attachmentIds[0]
            } else {
                this.imagesurl = ''
            }
        },
        open() {
            this.$refs.modal.handchange(true);
        },
        handleCancellation() {
            this.$refs.modal.handchange(false);
            this.imagesurl = '';
            this.$emit('cancellation');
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