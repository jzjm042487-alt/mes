/**====默认的逻辑功能====**/ 
(function (global, factory) {
  typeof exports === 'object' && typeof module !== 'undefined' ? module.exports = factory :
  typeof define === 'function' && define.amd ? define(factory) :
  (global = typeof globalThis !== 'undefined' ? globalThis : global || self, global.Tool = factory);
})(this,(function () {
  var Tool={};
  function extend(to, _from) {
    for (var key in _from) {
        to[key] = _from[key];
    }
    return to;
  }
  function isObject(obj) {
    return obj !== null && typeof obj === 'object';
  }
  function hasProperty(obj,key) {
    return obj.hasOwnProperty(key)
  }
  // 表单相关  
  /**
  * @function 重置表单/为表单赋默认值
  * @param form {object} 要处理的表单
  * @param ignore {object} 特殊处理
  * @return null
  */
  function resetFrom(form,ignore) {
    if(isObject(ignore)){
      for (var key in form) {
        form[key] = hasProperty(ignore,key)?ignore[key]:'';
      }
    }else{
      for (var key in form) {
        form[key] = '';
      }
    }
    }
    /**
 * @ 日期格式化
 * @param time 日期
 * @param pattern 自定义输出模板{}包裹变量'{y}-{m}-{d} {h}:{i}:{s} 星期{a}'
 *  */
     function parseTime(time, pattern) {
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
            let value = formatObj[key]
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
 * @ 深克隆
 * @param object 
 * @return object
 *  */
    function cloneDeep(obj) {
      var objClone = Array.isArray(obj) ? [] : {};
      if (obj && typeof obj === "object") {
          for (let key in obj) {
              if (obj.hasOwnProperty(key)) {
                  if (obj[key] && typeof obj[key] === "object"){
                      objClone[key] = cloneDeep(obj[key]);
                  } else {
                      objClone[key] = obj[key];
                  }
              }
          }
      }
      return objClone;
    }
/**
 * 防抖
 * @param {Function} func 需要处理的函数
 * @param {number} wait 
 * @param {Boolean } immediate 是否处理后立即执行
 * @returns 
 */
function debounce(func, wait=200, immediate) {
  var timeout, result;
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
      cleatTimeout(timeout);
      timeout = null;
  }
  return debounced;
}

/**
* 参数进行编码处理
* @param {*} params  query参数
*/
function tansParams(params) {
  let result = ''
  for (const propName of Object.keys(params)) {
    const value = params[propName];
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
  return result.slice(0,result.length-1)
}
/**
* fetch post 请求
* @param {*} url 
* @param {*} query 
* @param {*} body 
* @returns  promise
*/
function post(url,query,body,config) {
  if (!isObject(query)||!isObject(body)) {
    console.error('post请求的query/body参数必须是一个对象！')
  }
  let CONFIG={
    method: "post",
    headers: {
      "Content-Type": "application/json;charset=utf-8"
    },
    body: JSON.stringify(body)
  }
  if (isObject(config)) {
    CONFIG.headers=Object.assign(CONFIG.headers,config)
  }
  return fetch(url+tansParams(query), CONFIG)
}
/**
* fetch get 请求
* @param {*} url 
* @param {*} query 
* @returns  promise
*/
function get(url,query={}) {
  if (!isObject(query)) {
    console.error('get请求的query参数必须是一个对象！')
  }
  return fetch(url+tansParams(query), {
    method: "get",
    headers: {
      "Content-Type": "application/json;charset=utf-8"
    },
  })
}

  var vca={
      resetFrom,
      parseTime,
      tansParams,
      post,
      get
  }
  extend(Tool,vca)
  return Tool;
})())
