<template>
  <el-select v-model="selectVal" v-if="kv" filterable  :value-key="valuefield"
    placeholder="请搜索选择">
    <el-option v-for="item in showOption" :label="item[labelfield]" :value="item" :disabled="item.disabled">
      <el-button type="primary" link v-if="item.disabled" @click="loadmore">加载更多...</el-button>
    </el-option>
  </el-select>
  <el-select v-model="selectVal" v-else filterable placeholder="请搜索选择" :remote="!!isremote"
    :remote-method="hanldeRemote">
    <el-option v-for="item in showOption" :label="item[labelfield]" :key="item[valuefield]" :value="item[valuefield]"
      :disabled="item.disabled">
      <el-button type="primary" link v-if="item.disabled" @click="loadmore">加载更多...</el-button>
    </el-option>
  </el-select>
</template>
<script setup lang="ts">
import { ref, computed } from "vue";
/*
  ✨ 说明：组件主要用于具备大量选项的select下拉框，进行了数据的缓存截取，避免卡顿
  由于v-model在父组件中，父组件必须提供一个方法来改变select值，形如：@update="(val) => { row.jobnumber = val }"
  父组件可以直接在引入的该组件上绑定属性，由于el-select是根组件，会直接继承这些绑定。
  ✨ 现在ElementPlus已经更新了该类组件
*/
const props = defineProps({
  valuefield: { default: 'id' },
  labelfield: { default: 'label' },
  kv: { type: Boolean, default: false },
  isremote: { type: Function },//远程搜索
  value: { required: true },// 值绑定
  options: { type: Array<any>, required: true },//全部选项
})
const emit = defineEmits<{
  (event: 'update', val: any): void,//更新value
}>()

let len = ref(20);
let initFilter = ref('');//初始的搜索值，防止showOption的get初始时读取FilterResult
let timer: string | number | NodeJS.Timeout | null | undefined = null;

let FilterResult = ref<any[]>([]);
//选中的值
let selectVal = computed({
  get: function () {
    return props.value
  },
  set: function (opts: any) {
    if (opts[props.valuefield] !== 'load') {
      emit("update", opts)
    }
  }
})
// 显示在视图上的选项
let showOption = computed({
  get: () => {
    let arr: any[] = [];
    FilterResult.value = props.options.filter((item: any) => {
      return item[props.labelfield].indexOf(initFilter.value) > -1;
    });
    if (FilterResult.value.length > len.value) {
      arr = FilterResult.value.slice(0, len.value);
      let overOpt: any = { disabled: true };
      overOpt[props.labelfield] = '加载更多...';
      overOpt[props.valuefield] = 'load';
      arr.push(overOpt);
    } else {
      arr = FilterResult.value;
    }
    return arr;
  },
  set: function (val) {

  }
})


function hanldeRemote(val: string) {
  if (val !== "") {
    if (timer) clearTimeout(timer)
    timer = setTimeout(() => {
      len.value = 20;
      props.isremote && props.isremote(val);
    }, 1000)
  }
}

function loadmore() {
  len.value += 10;
}
</script>
<style lang='scss'></style>
