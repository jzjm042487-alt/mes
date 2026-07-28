<template>
    <el-dialog title="返修报工" center :visible.sync="dialogVisible" width="80%" :before-close="handleClose">

        <el-container>
            <el-main>
                <VTable :isBorder="true" isType="selection" :columns="columns" :table-data="tableData">

                </VTable>
            </el-main>
        </el-container>
        <span slot="footer" class="dialog-footer">
            <el-button class="btn  bgcolor">保存</el-button>
            <el-button class="btn  " @click="handleClose">取 消</el-button>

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
            dialogVisible: false,
            columns: [
            {
                    label: "焊接工步",
                    prop: "momprocessname",
                    align: "center",
                },
                {
                    label: "焊口编号",
                    prop: "weldingnumber",
                    align: "center",
                },
                {
                    label: "报工人",
                    prop: "mompeportingworker",
                    align: "center",
                },
                {
                    label: "报工焊口数",
                    prop: "momcompletedquantno",
                    align: "center",
                },
                {
                    label: "报工时间",
                    prop: "momendtimewg",
                    align: "center",
                },
                {
                    label: "返修人",
                    prop: "reason",
                    align: "center",
                },
                {
                    label: "返修数",
                    prop: "reason",
                    align: "center",
                },
                {
                    label: "返修时间",
                    prop: "reason",
                    align: "center",
                },

            ],
            tableData: []
        }
    },
    methods: {
        handleClose() {
            this.dialogVisible = false
        },
        init(data) {
            this.tableData=JSON.parse(JSON.stringify(data))
            this.dialogVisible = true
        },
    }
}
</script>
