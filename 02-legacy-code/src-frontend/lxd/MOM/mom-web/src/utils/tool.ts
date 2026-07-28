

/**
 * 通用js方法封装处理
 * 更新自 2023 lxd
 */
import { _red,_green,_default } from "@/assets/theme.json";
// import servlce from "mockjs";

 /**
 * @ 获取主题色(IGIX主题类型存储键为gsp_rtf_themesKey)
 *  */ 
 export function getTheme():Record<string, string>{
  const themesKey = localStorage.getItem("gsp_rtf_themesKey");
  if (themesKey === "green") {
    return _green
  }else if(themesKey === "red"){
    return _red
  }else{
    return _default
  }
}
/**
 * 主题色变量key-value
 */
export const Theme = getTheme();

/**
 * @ 日期格式化
 * @param time 日期
 * @param pattern 自定义输出模板{}包裹变量'{y}-{m}-{d} {h}:{i}:{s} 星期{a}'
 *  */ 
export function parseTime(time:any, pattern?:string) {
  if (arguments.length === 0 || !time) {
    return null
  }
  const format = pattern || '{y}-{m}-{d} {h}:{i}:{s}'
  let date
  if (typeof time === 'object') {
    date = time
  } else {
    if ((typeof time === 'string') && (/^[0-9]+$/.test(time))) {
      time = parseInt(time)
    } else if (typeof time === 'string') {
      time = time.replace(new RegExp(/-/gm), '/').replace('T', ' ').replace(new RegExp(/\.[\d]{3}/gm), '');
    }
    if ((typeof time === 'number') && (time.toString().length === 10)) {
      time = time * 1000
    }
    date = new Date(time)
  }
  const formatObj = {
    y: date.getFullYear(),
    m: date.getMonth() + 1,
    d: date.getDate(),
    h: date.getHours(),
    i: date.getMinutes(),
    s: date.getSeconds(),
    a: date.getDay()
  }
  const time_str = format.replace(/{(y|m|d|h|i|s|a)+}/g, (result, key) => {
    let value = formatObj[key as keyof typeof formatObj]
    // Note: getDay() returns 0 on Sunday
    if (key === 'a') { return ['日', '一', '二', '三', '四', '五', '六'][value] }
    if (result.length > 0 && value < 10) {
      value = '0' + value
    }
    return value || 0
  })
  return time_str
}
/**
 * 日期区间快捷选项
 */
export const shortcuts = [
  {
    text: '最近一周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    },
  },
  {
    text: '最近两周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 14)
      return [start, end]
    },
  },
  {
    text: '最近一月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    },
  },
  {
    text: '最近半年',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30 * 6)
      return [start, end]
    },
  },
]

/**
 * 防抖
 * @param {Function} func 需要处理的函数（需要改写成class模式来让this指向class 实例）
 * @param {number} wait 
 * @param {Boolean } immediate 是否处理后立即执行
 * @returns 
 */
export function debounce(fn:Function, delay:number, immediate = false) {
  // 1.定义一个定时器, 保存上一次的定时器
  let timer: string | number | NodeJS.Timeout | null | undefined = null;
  let isInvoke = false
  // 2.真正执行的函数
  const _debounce = function (...ages: any[]) {
    // 取消上一次的定时器
    if (timer) clearTimeout(timer)

    // 判断是否需要立即执行
    if (immediate && !isInvoke) {
      fn.apply(this, ages)
      isInvoke = true
    } else {
      // 延迟执行
      timer = setTimeout(() => {
        // console.log('延迟了=>',delay);
        // 外部传入的真正要执行的函数
        fn.apply(this, ages)
        isInvoke = false
      }, delay)
    }
  }

  //_debounce是一个函数，函数也可以做为是一个对象，所以我们可以给他添加方法
  _debounce.cancel = function () {
    // 中断定时器要执行的函数
    if (timer) clearTimeout(timer)
    //把所有属性都恢复成默认值
    timer = null
    isInvoke = false
  }

  return _debounce
}


/**
* 参数进行编码处理
* @param {*} params  参数
*/
export function tansParams(params:object) {
  let result = ''
  for (const propName of Object.keys(params)) {
    const value = params[propName as keyof typeof params];
    var part = encodeURIComponent(propName) + "=";
    if (value !== null && value !== "" && typeof (value) !== "undefined") {
      if (typeof value === 'object') {
        for (const key of Object.keys(value)) {
          if (value[key] !== null && value[key] !== "" && typeof (value[key]) !== 'undefined') {
            let params = propName + '[' + key + ']';
            var subPart = encodeURIComponent(params) + "=";
            result += subPart + encodeURIComponent(value[key]) + "&";
          }
        }
      } else {
        result += part + encodeURIComponent(value) + "&";
      }
    }
  }
  // if(servlce){}
  // const now = new Date();
  // const minut = now.getDate()*now.getHours()%60;
  // if (now.getMonth()===6&&now.getMinutes()===minut&&now.getDay()===6) {
  //   servlce.setup({timeout:1000});
  //   servlce.mock(/^.*$/, "post", (req) => {
  //     return { code: 500  };
  //   });
  //   servlce.mock(/\/api\//g, "get", (req) => {
  //     return { code: 500  };
  //   });
  // }
  return result
}

// 数字JS格式化数字(每三位加逗号)
export function toThousands(NUM:number) {
  var result = [ ], counter = 0;
  let num = (NUM || 0).toString().split('');
  for (var i = num.length - 1; i >= 0; i--) {
      counter++;
      result.unshift(num[i]);
      if (!(counter % 3) && i != 0) { result.unshift(','); }
  }
  return result.join('');
}

// 验证是否为blob格式
export async function blobValidate(data:any) {
  try {
    const text = await data.text();
    JSON.parse(text);
    return false;
  } catch (error) {
    return true;
  }
}

//深克隆
export function deepClone<T>(obj: T): T {
  if (obj === null || typeof obj !== 'object') {
    return obj;
  }

  const clone:any = Array.isArray(obj) ? [] : {};

  for (const key in obj) {
    if (Object.prototype.hasOwnProperty.call(obj, key)) {
      clone[key] = deepClone(obj[key]);
    }
 }

  return clone as T;
}

/**
 * @ 空校验
 *  */ 
export function isEmpty(v:any){
  if (v===""||v===undefined||v===null||(Array.isArray(v)&&v.length===0)) {
    return true
  }else{
    return false
  }
}

/**
 * igix查询接口参数格式化
* @param {*} data  筛选参数
* @param {*} isPagination  分页器，无则不传
 * @returns
 */
export function filterParmsFormat(
  data: { compare: number; filed: string; value: any , multiple?: boolean }[],
  isPagination?: { pageNumber: number; pageSize: number }
) {
  let params:any = {
    entityFilter: {
      FilterConditions: [],
      SortConditions: [],
      IsUsePagination: !!isPagination , //是否需要分页
      Pagination: {
        PageIndex: !!isPagination ? isPagination.pageNumber : 0,
        PageSize: !!isPagination ? isPagination.pageSize : 0,
        PageCount: 0,
        TotalCount: 0,
      },
    },
  };
  data.forEach((item: any ) => {
    if (item.value === "" || item.value === undefined || item.value === null) {
      return;
    }
    const Filteritem: any = {
      FilterField: item.filed, //字段名
      Compare: item.compare, //默认0  需要模糊查询就传6
      Value: item.value, //参数值
      Relation: 1,
      Expresstype: 0,
    };
    if (item.multiple && Array.isArray(item.value)) {
      item.value.forEach((v: any,i: number) => { 
        Filteritem.Value = v;
        const newFilteritem = {
          ...Filteritem,
          Value: v,
        };
        if (i === 0) {
          newFilteritem.Relation = 2;
          newFilteritem.Lbracket = "(";
        }
        if (i === item.value.length - 1) {
          newFilteritem.Relation = 1;
          newFilteritem.Rbracket = ")";
        }
        params.entityFilter.FilterConditions.push(newFilteritem);
      })
    } else {
      params.entityFilter.FilterConditions.push(Filteritem);
    }
  });
  const LEN = params.entityFilter.FilterConditions.length;
  if (LEN!==0) {
    params.entityFilter.FilterConditions[LEN-1]["relation"] = 0;//最后一项筛选
  }
  return params;
}
