<template>
    <div>
        <el-dialog
        :modal-orgend-to-body="false"
        :close-on-press-escape="false"
        :title="modal_title"
        :visible.sync="modal_show"
        :width="modal_width"
        :close-on-click-modal="false"
        :show-close="true"
        :before-close="cancellation"
        :top="top"
        center>
        <slot></slot>
        <span slot="footer" class="dialog-footer" v-if="button_show==true">
            <el-button type="primary" size="mini" :disabled="disabled" @click="cancellation">取 消</el-button>
            <el-button type="primary" size="mini" :disabled="disabled" @click="save">{{save_title}}</el-button>
             <el-button type="primary" v-if="save_title2" size="mini" :disabled="disabled" @click="save2">{{save_title2}}</el-button>
        </span>
    </el-dialog>

    </div>
</template>
<script>
export default {
    name: "modal",
    props: {
        top:{type: String,default: () => '4vh' },
     button_show:{ type: Boolean, default: () => true},
     disabled:{ type: Boolean, default: () => false},
      modal_title: { type: String ,default: () => '提示' }, // 标题
      modal_width: { type: String,default: () => '50%' }, // 宽度
      save_title:{ type: String,default: () => '保 存' },//保存按钮文字
      save_title2:{ type: String,default: () => '' },//保存按钮文字
    },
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
        // 取消
        cancellation(){
            this.$emit('cancellation')
        },
        save2(){
            this.$emit('save2')
        },
        // 保存
        save(){
            this.$emit('save')
        },
    },
}
</script>