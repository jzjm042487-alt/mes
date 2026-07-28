

/**
 * 通用js方法封装处理
 * 更新自 2023 lxd
 */
import { _red,_green,_default,_black } from "@/assets/theme.json";
import { ElMessage } from "element-plus";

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
 * 防抖
 * @param {Function} func 需要处理的函数（需要改写成class模式来让this指向class 实例）
 * @param {number} wait 
 * @param {Boolean } immediate 是否处理后立即执行
 * @returns 
 */
export function debounce(func:Function, wait=200, immediate:boolean) {
  var timeout:any, result:Function;
  function debounced () {
      var context = this, args = arguments;
      if (timeout)  clearTimeout(timeout);
      if (immediate) {
          var callNow = !timeout;
          timeout = setTimeout(function() {
              result = func.apply(context, args)
          }, wait);
          if (callNow) result = func.apply(context, args);
      } else {
          timeout = setTimeout(function() {
              result = func.apply(context, args)
          }, wait);
      }
      return result;
  }
  debounced.cancel = function(){
      clearTimeout(timeout);
      timeout = null;
  }
  return debounced;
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
  return result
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
          newFilteritem.Relation = 0;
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


/**
 * @ 空校验
 *  */ 
export function isEmpty(v:any){
  return v===""||v===undefined||v===null||(Array.isArray(v)&&v.length===0)
}

 /**
 * @ 获取主题色(IGIX主题类型存储键为igix_theme_key)
 *  */ 
 function getTheme():Record<string, string>{
  const themesKey = localStorage.getItem("igix_theme_key");
  if (themesKey === "green") {
    return _green
  }else if(themesKey === "red"){
    return _red
  }else if(themesKey === "default"){
    return _default
  }else{
    return _green
  }
}
export const Theme = getTheme();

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


/* 扫码 */
export function scanQRCode() {
  const WIN:any = window.top;
  if (WIN && WIN.JsBridgeService) {
    if (!WIN.JsBridgeService.scanQRCode) {
      WIN.JsBridgeService.getJsBridgeService();
    }
    return WIN.JsBridgeService.scanQRCode();
  }
  return {subscribe: (cb:Function) => { ElMessage.error('请在APP内打开'); }};
}
/* 其他API
export class JsBridgeService {
    // 拍照
    takePhoto(options: PhotoOptions): Observable<string>
    // 二维码扫描
    scanQRCode(options?): Observable<string>
    // 获取定位信息 
    getLocation(): Observable<LocationInfo>
    // 发送短信
    sendSMS(number: string, content: string): void
    // 打开发送短信页面
    openSendSMS(number: string, content: string): void
    // 打开拨打电话界面
    tel(number: string): void
    // 获取图片
    selectPictureFromAlbum(options: PictureOptions): Observable<string[]>
    // 拍摄视频
    takeVideo(options: VidepOptions): Observable<string>
    // 关闭窗口
    closeWindow(): void
    // 更改标题
    setTitles(title: string): void
    // 选择文件 
    selectFile(options?: FileOptions): Observable<any>
}
*/