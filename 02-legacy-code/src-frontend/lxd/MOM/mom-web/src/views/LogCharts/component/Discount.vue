<template>
  <div class="free_echart">
    <div class="my_echart" ref="myechart">
    </div>
  </div>
</template>

<script setup lang="ts">
import { $post } from "@/utils/request";
import { ref } from "vue";
import * as $echarts from "echarts";
import { deepClone } from "@/utils/tool";

const emit = defineEmits<{
  (event: 'resize', chart: any): void,
  (event: 'clickItem', e: any): void,
}>();
const props = defineProps({
  apitype: { type: Number, required: true, default: 1 },
  color: { type: String, default: "#ED1C24" },
  title: { type: String, default: '图表' },
})
const myechart = ref();
let myEchart: any = null;//实列

// 初始配置
let option = {
  title: {
    text: props.title,
    left: 20,
    top: 0,
    textStyle: {
      fontSize: 18,
      color: '#333'
    }
  },
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    }
  },
  toolbox: {
    top: '0',
    right: "5%",
    feature: {
      magicType: {
        title: { line: '折线图', bar: '柱状图'},
        type: ['line', 'bar' ],
      },
      // myTool1: {
      //   show: true,
      //   title: '自定义扩展方法1',
      //   icon: 'image:///src/assets/imgs/clear.png',
      //   onclick: function () {
      //     alert('myToolHandler1')
      //   }
      // },
    }
  },
  legend: { show: true },
  grid: {
    top: '10%',
    left: '5%',
    right: '5%',
    bottom: '5%',
    containLabel: true
  },
  yAxis: {
    name:"数量/车间",
    nameLocation:"start",
    type: 'value',
    axisLine: { show: true, lineStyle: { color: '#999' } },
    splitLine: {
      lineStyle: {
        type: 'dashed',
        color: '#ccc'
      }
    },
    axisLabel: {
      color: '#333'
    }
  },
  xAxis: {
    type: 'category',
    axisTick: { show: false },
    axisLabel: {
      color: '#000',
      interval: 0,
      verticalAlign: 'top',
    }
  },
  dataset: {
    source: [{}]
  },
  series: [
    {
      name: props.title,
      type: 'bar',
      label: {
        show: true,
        position: 'top',
      },
      emphasis: {
        focus: 'series'
      },
      itemStyle: {
        color: props.color,
      },
      barMaxWidth: 60
    },
  ]
};

// 加载数据
function loadData(timeRange: string[]): Promise<void|any[]> {
  let query = {
    "searchtime1": timeRange[0], "searchtime2": timeRange[1]
  };
  setTimeout(() => {
    setChart();
    myEchart.showLoading('', {
      text: '加载中',
      textColor: '#333',
      maskColor: 'rgba(255, 255, 255, 1)',
      showSpinner: true
    })
  }, 1);
  return $post('/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/findBjInfoZH/' + props.apitype, query, false).then((res) => {
    let dataSource = [];
    if (res.data.length !== 0) {
      // 格式化数据
      let obj: Record<string, any> = {};
      res.data.forEach((item: any) => {
        if (Object.prototype.hasOwnProperty.call(obj, item.farm)) {
          obj[item.farm]["value"] += 1;
          obj[item.farm]["detaile"].push(deepClone(item));
        } else {
          obj[item.farm] = {
            name: item.farm,
            value: 1,
            detaile: [deepClone(item)]
          }
        }
      })
      for (const key in obj) {
        if (Object.prototype.hasOwnProperty.call(obj, key)) {
          dataSource.push(obj[key]);
        }
      }
      option.dataset.source = dataSource;

      setChart();
      myEchart.hideLoading();
    } else {
      option.dataset.source = [];
      myEchart.showLoading('', {
        text: '暂无数据',
        textColor: '#333',
        maskColor: 'rgba(255, 255, 255, 1)',
        showSpinner: false
      })
    }
    return dataSource
  }).catch(err => { })
}

// 点击图表事件
function clickChart(e: any) {
  emit('clickItem', e);
}

// 初始化
function initChart() {
  myEchart = $echarts.init(myechart.value);
  myEchart.on('click', clickChart);
  emit('resize', myEchart);
}
//应用设置，重新绘图
function setChart() {
  !myEchart && initChart();
  myEchart.setOption(option, true)
}
defineExpose({
  loadData,
})


</script>

<style lang="scss">
.free_echart {
  width: 100%;
  height: 100%;
  position: relative;

  .my_echart {
    width: 100%;
    height: 100%;
  }
}
</style>