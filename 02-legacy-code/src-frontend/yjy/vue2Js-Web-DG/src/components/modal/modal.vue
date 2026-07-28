<template>
    <div>
        <el-dialog
        :title="modal_title"
        :visible.sync="modal_show"
        :width="modal_width"
        :close-on-click-modal="false"
        :show-close="true"
        :before-close="cancellation"
        top="4vh"
        center>
        <slot></slot>
        <span slot="footer" class="dialog-footer">
            <el-button type="primary" v-if="savedraftshow" size="small" @click="savedraft">存草稿</el-button>
            <el-button type="primary" size="small" @click="cancellation">取 消</el-button>
            <el-button type="primary" size="small" @click="save">{{save_title}}</el-button>
        </span>
    </el-dialog>

    </div>
</template>
<script>
export default {
    name: "modal",
    props:['modal_title','modal_width','save_title','savedraftshow'],
    // props: {
    //   modal_show: { type: Boolean, default: () => false }, //弹窗是否开启
    //   modal_title: { type: String ,default: () => '提示' }, // 标题
    //   modal_width: { type: String,default: () => '50%' }, // 宽度
    //   save_title:{ type: String,default: () => '保 存' },//保存按钮文字
    // },
    data(){
        return {
            modal_show:false
        }
    },
    watch: {
       
  },
    mounted(){

    },
  
    methods:{
        handchange(val){
            this.modal_show=val
        },
        // 存草稿
        savedraft(){
            this.$emit('savedraft')
        },
        // 取消
        cancellation(){
            this.$emit('cancellation')
        },
        // 保存
        save(){
            this.$emit('save')
        },
    },
}
</script>