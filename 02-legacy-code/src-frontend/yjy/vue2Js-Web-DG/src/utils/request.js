import axios from 'axios'
import { Notification, MessageBox,Message, Loading  } from 'element-ui'
import { tansParams, blobValidate } from "./tool";
import cache from './cache'
import { saveAs } from 'file-saver'
import Cookies from 'js-cookie'
function setToken(token) {
  return Cookies.set('caf_web_session', token)
}
setToken('MTgxOGE1ZGMtNDYzOS00OThiLWFkYTAtNmI4OTRlNzZmMmUz')
const errorCode = {
  '401': '认证失败，无法访问系统资源',
  '403': '当前操作没有权限',
  '404': '访问资源不存在',
  'default': '系统未知错误，请反馈给管理员'
}

let downloadLoadingInstance;
// 是否显示重新登录(401)
export let isRelogin = { show: false };

axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'
axios.defaults.withCredentials=true;

const service = axios.create({
  // 请求URL公共部分
  baseURL: process.env.VUE_APP_BASE_URL,
  timeout: 5000000*60,
});

// request拦截器
service.interceptors.request.use(config => {
  // 是否需要防止数据重复提交
  const isRepeatSubmit = (config.headers || {}).repeatSubmit === false
  // config.headers.Cookie='';
  // get请求映射params参数
  if ((config.method === 'get'||config.method === 'post') && config.params) {
    let url = config.url + '?' + tansParams(config.params);
    url = url.slice(0, -1);
    config.params = {};
    config.url = url;
  }
  // 重复提交 config.method === 'post' || 
  if (!isRepeatSubmit && (config.method === 'put')) {
    const requestObj = {
      url: config.url,
      data: typeof config.data === 'object' ? JSON.stringify(config.data) : config.data,
      time: new Date().getTime()
    }
    const sessionObj = cache.session.getJSON('sessionObj')
    if (sessionObj === undefined || sessionObj === null || sessionObj === '') {
      cache.session.setJSON('sessionObj', requestObj)
    } else {
      const s_url = sessionObj.url;                  // 请求地址
      const s_data = sessionObj.data;                // 请求数据
      const s_time = sessionObj.time;                // 请求时间
      const interval = 0;                         // 间隔时间(ms)，小于此时间视为重复提交
      if (s_data === requestObj.data && requestObj.time - s_time < interval && s_url === requestObj.url) {
        const message = '数据正在处理，请勿操作过快';
        console.warn(`[${s_url}]: ` + message)
        return Promise.reject(new Error(message))
      } else {
        cache.session.setJSON('sessionObj', requestObj)
      }
    }
  }
  return config
}, error => {
    Promise.reject(error)
})

// 响应拦截器
service.interceptors.response.use(res => {
    // 未设置状态码则默认成功状态
  const code = res.data.code || 200;
    // 获取错误信息
    const msg = errorCode[code] || res.data.msg || errorCode['default']
    // 二进制数据则直接返回
    if(res.request.responseType ===  'blob' || res.request.responseType ===  'arraybuffer'){
      return res.data
  }
   if (res.status==204) {
    return res
  } 
  if (code === 401) {
    if (!isRelogin.show) {
      isRelogin.show = true;
      MessageBox.confirm('登录状态已过期，您可以继续留在该页面，或者重新登录', '系统提示', {
        confirmButtonText: '重新登录',
        cancelButtonText: '取消',
        type: 'warning'
      }
      ).then(() => {
        isRelogin.show = false;
      }).catch(() => {
        isRelogin.show = false;
      });
    }
    return Promise.reject('无效的会话，或者会话已过期，请重新登录。')
  } else if (code === 500) {
    Message({
      message: msg,
      type: 'error'
    })
    return Promise.reject(new Error(msg))
  } else if (code == 5000) {
    return res.data
  
    } else if (code !== 200) {
      Notification.error({
        title: msg
      })
      return Promise.reject('error')
   
  } else {
      return res.data
    }
  },
  error => {
    // console.log('err' + error.response.data.Message)
    let { message } = error;
    if (message == "Network Error") {
      message = "后端接口连接异常";
    }else if (message.includes("timeout")) {
      message = "系统接口请求超时";
    }else if (message.includes("Request failed with status code")) {
     if (error.response.data.Message) {
         message = error.response.data.Message
         Message({
          message: message,
          type: 'error',
          duration: 5 * 1000
         })
         return error.response
      } else {
         message = "系统接口" + message.substr(message.length - 3) + "异常";
      }
    }
    Message({
      message: message,
      type: 'error',
      duration: 5 * 1000
    })
    // return error.response.data.Message
    return Promise.reject(error)
  }
)

// 通用下载方法
export function download(url, params, filename, config) {
  downloadLoadingInstance = Loading .service({ text: "正在下载数据，请稍候", spinner: "el-icon-loading", background: "rgba(0, 0, 0, 0.7)", })
  return service.post(url, params, {
    transformRequest: [(params) => { return tansParams(params) }],
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
    responseType: 'blob',
    ...config
  }).then(async (res) => {
    const isLogin = await blobValidate(res);
    if (isLogin) {
      let data = res;
      const blob = new Blob([data])
      saveAs(blob, filename)
    } else {
      const errMsg = errorCode['default']
      Message.error(errMsg);
    }
    downloadLoadingInstance.close();
  }).catch((r) => {
    console.error(r)
    Message.error('下载文件出现错误，请联系管理员！')
    downloadLoadingInstance.close();
  })
}

// 为boolean时，重新赋值前面的参数默认值
function defaultVal(params) {
  return typeof params==='boolean'?{}:params
}

/**
* POST请求
* @param {*} url  BASE_URL后的请求路径
* @param {*} body  post参数
* @param {*} query  get参数
* @param {*} config 请求配置
* @param {*} loading 是否显示加载中，默认true
* @return {*} promise
*/
export function $post(url,body,query={},config={},loading=false) {
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  let res= service.post(url,body,CONFIG);
  const arg=arguments;

  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = Loading.service({text:'加载中...'})
    res.then((res)=>{
      loadingInstance.close();
    }).catch((err)=>{loadingInstance.close()});
  }
  return res;
}

/**
* GET请求
* @param {*} url  BASE_URL后的请求路径
* @param {*} query  get参数
* @param {*} config
* @param {*} loading 是否显示加载中，默认true
* @return {*} promise
*/
export function $get(url,query={},config={},loading=false) {
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  const arg=arguments;

  let res= service.get(url,CONFIG)
  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = Loading.service({text:'加载中...'})
    res.then((res)=>{
      loadingInstance.close();
    }).catch((err)=>{loadingInstance.close()});
  }
  return res;
}
export function $put(url,query={},config={},loading=false) {
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  const arg=arguments;

  let res= service.put(url,CONFIG)
  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = Loading.service({text:'加载中...'})
    res.then((res)=>{
      loadingInstance.close();
    }).catch((err)=>{loadingInstance.close()});
  }
  return res;
}
export default {
  $get,
  $post,
  $put,
  axios:service
}
