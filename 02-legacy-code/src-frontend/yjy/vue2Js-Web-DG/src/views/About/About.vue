<template>
  <div>
    <p>这里是路由About页面</p>
    <el-button type="success" @click="go">返回</el-button>
  </div>
</template>
<script>
export default{
  data(){
    return {

    }
  },
  created(){
    console.log('query=>',this.$route.query);
  console.log('params=>',route.params);
  },
  methods:{
    go:function() {
      router.back()
    }
  }
}



</script>
