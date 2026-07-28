<template>
  <div style="width: 100%;position: relative;" ref="selectContainer">
    <!-- 选中项展示 -->
    <el-input 
      v-model="selectedUserText" 
      readonly 
      clearable 
      @clear="handleClear"
      @click="toggleDropdown"
      :placeholder="placeholder"
      style="cursor: pointer;"
      type="textarea"  
      :rows="1"  
      autosize  
      ref="selectInput"
    ></el-input>
    <!-- 下拉面板：动态计算top值 -->
    <div 
      class="custom-dropdown" 
      v-show="isDropdownOpen" 
      :style="{ 
        position: 'absolute', 
        top: dropdownTop + 'px', 
        left: 0, 
        right: 0, 
        background: '#fff', 
        border: '1px solid #e5e7eb', 
        borderRadius: '4px', 
        zIndex: 999, 
        maxHeight: '200px', 
        overflowY: 'auto' 
      }"
    >
      <!-- 搜索过滤 -->
      <el-input 
        v-model="searchKeyword" 
        size="small" 
        placeholder="搜索人员" 
        style="margin: 5px;"
      ></el-input>
      
      <!-- 新增：清空全部按钮 -->
      <div 
        class="clear-all-btn"
        @click="handleClearAll"
        style="padding: 6px 12px; color: #ff4d4f; cursor: pointer; font-size: 12px; border-bottom: 1px solid #f0f0f0;"
      >
        清空全部
      </div>
      
      <!-- 选项列表 -->
      <div 
        class="dropdown-item" 
        v-for="item in filteredUserList" 
        :key="item.momEmployeeId"
        @click="toggleUser(item)"
        :class="{ selected: props.modelValue.includes(item.momEmployeeId) }"
        style="padding: 8px 12px;cursor: pointer;"
      >
        {{ item.name }}
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, nextTick, defineProps, defineEmits ,onUnmounted} from "vue";

// 定义Props
const props = defineProps({
  // 选中的人员ID数组（v-model绑定值）
  modelValue: {
    type: Array as () => string[],
    default: () => []
  },
  // 人员列表
  userList: {
    type: Array as () => any[],
    default: () => []
  },
  // 占位符
  placeholder: {
    type: String,
    default: "请选择"
  }
});

// 定义Emits
const emit = defineEmits(['update:modelValue', 'change', 'clear-all']); // 新增clear-all事件

// 响应式数据
const selectInput = ref<any>(null); // 输入框Ref
const selectContainer = ref<any>(null); // 容器Ref
const isDropdownOpen = ref(false); // 下拉显隐
const searchKeyword = ref(''); // 搜索关键词
const dropdownTop = ref(40); // 下拉面板top值

// 计算属性：选中人员文本展示
const selectedUserText = computed(() => {
  const selectedItems = props.userList.filter(item => props.modelValue.includes(item.momEmployeeId));
  return selectedItems.map(item => item.name).join('，') || '';
});

// 计算属性：过滤后的人员列表
const filteredUserList = computed(() => {
  if (!searchKeyword.value) return props.userList;
  return props.userList.filter(item => item.name.toLowerCase().includes(searchKeyword.value.toLowerCase()));
});

// 计算下拉面板位置
const calcDropdownPosition = () => {
  nextTick(() => {
    if (selectInput.value) {
      const inputEl = selectInput.value.$el;
      const realHeight = inputEl.offsetHeight;
      dropdownTop.value = realHeight + 2;
    }
  });
};

// 切换下拉显隐
const toggleDropdown = () => {
  isDropdownOpen.value = !isDropdownOpen.value;
  if (isDropdownOpen.value) {
    calcDropdownPosition();
  }
};

// 输入框清空按钮逻辑（单个清空）
const handleClear = () => {
  emit('update:modelValue', []);
  emit('change', []);
  emit('clear-all'); // 触发清空全部事件
  nextTick(() => {
    if (isDropdownOpen.value) {
      calcDropdownPosition();
    }
  });
};

// 新增：下拉面板清空全部按钮逻辑
const handleClearAll = () => {
  emit('update:modelValue', []);
  emit('change', []);
  emit('clear-all'); // 触发自定义清空事件
  // 清空后保持下拉面板打开（可选：也可以关闭 isDropdownOpen.value = false）
  calcDropdownPosition();
};

// 切换人员选中状态
const toggleUser = (item: any) => {
  const newSelected = [...props.modelValue];
  const index = newSelected.findIndex(id => id === item.momEmployeeId);
  
  if (index > -1) {
    newSelected.splice(index, 1);
  } else {
    newSelected.push(item.momEmployeeId);
  }
  
  emit('update:modelValue', newSelected);
  emit('change', newSelected);
  
  // 重新计算位置
  calcDropdownPosition();
  isDropdownOpen.value = true;
};

// 监听选中值变化，自动调整下拉位置
watch(() => props.modelValue, () => {
  if (isDropdownOpen.value) {
    calcDropdownPosition();
  }
}, { deep: true });

// 监听选中文本变化
watch(selectedUserText, () => {
  if (isDropdownOpen.value) {
    calcDropdownPosition();
  }
});

// 点击外部关闭下拉
const handleOutsideClick = (e: MouseEvent) => {
  if (selectContainer.value && !selectContainer.value.contains(e.target as Node)) {
    isDropdownOpen.value = false;
  }
};

watch(isDropdownOpen, (val) => {
  if (val) {
    document.addEventListener('click', handleOutsideClick);
  } else {
    document.removeEventListener('click', handleOutsideClick);
  }
});

// 组件卸载时移除事件监听
onUnmounted(() => {
  document.removeEventListener('click', handleOutsideClick);
});
</script>

<style scoped>
/* 优化textarea样式 */
:deep(.el-textarea__inner) {
  resize: none !important;
  line-height: 1.4;
  padding: 12px 15px !important;
  border: 1px solid #dcdfe6 !important;
  border-radius: 4px !important;
  min-height: 40px !important;
}

/* 下拉选项样式 */
:deep(.dropdown-item) {
  transition: background-color 0.2s;
}
:deep(.dropdown-item.selected) {
  background-color: #e8f4ff;
  color: var(--el-color-primary);
}
:deep(.dropdown-item:hover) {
  background-color: #f5f7fa;
}

/* 新增：清空全部按钮样式 */
:deep(.clear-all-btn) {
  transition: background-color 0.2s;
}
:deep(.clear-all-btn:hover) {
  background-color: #fff2f0;
}
</style>