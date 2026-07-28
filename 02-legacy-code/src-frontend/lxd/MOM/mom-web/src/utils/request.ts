import axios from 'axios'
import { ElNotification, ElMessageBox,ElMessage, ElLoading  } from 'element-plus'
import { tansParams, blobValidate } from "./tool";
import cache from './cache'
import { saveAs } from 'file-saver'
import Cookies from 'js-cookie'
import router from '@/router';

let proxyConf: { ip: string; rule: string; g: number; }[] = [];
const MODE = import.meta.env.MODE ;
if (MODE!=="production") {
  if (MODE==="test") {
    proxyConf = cache.local.getJSON("proxyConf")||[];
    const TOKEN = String(cache.session.get("caf_web_session"));
    if (TOKEN) {
      Cookies.set('caf_web_session', TOKEN )
    }
  }else if(MODE==="development"){
    const TOKEN = 'N2ZmODcxZmItNTcxNS00ZGY2LWExZmMtMzY3NGYxN2M2NTkx';
    Cookies.set('caf_web_session', TOKEN )
  }

  router.addRoute({
    path: "/1",
    name: "menu",
    component: () => import("@/views/error/menu.vue"),
    meta: { title: "菜单" },
  })
}

const errorCode = {
  '400': '请求参数错误',
  '401': '登录过期',
  '403': '登录过期,当前操作没有权限',
  '404': '404:访问接口资源不存在',
  '415': '访问资源格式不正确',
  '500': '服务端错误',
  '510': '空指针异常',
  'default': '系统未知错误，请反馈给管理员'
}


let downloadLoadingInstance: { close: () => void; };
// 是否显示重新登录(401)
export let isRelogin = { show: true };

axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'
axios.defaults.withCredentials=true;

const service = axios.create({
  // 请求URL公共部分 
  // baseURL: import.meta.env.VITE_APP_BASE_URL,
  timeout: 600000,
});

// request拦截器
service.interceptors.request.use(config => {
  // 是否需要防止数据重复提交(false则关闭校验)
  const isRepeatSubmit = (config.headers || {}).Repeat === false;
  // 映射params参数
  if (config.method === 'get'||config.method === 'post' && config.params) {
    let url = config.url + '?' + tansParams(config.params);
    url = url.slice(0, -1);
    // console.log('url转换为=>',url);
    config.params = {};
    config.url = url;
  }
  // 重复提交
  if (!isRepeatSubmit && (config.method === 'post' || config.method === 'put')) {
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
      const interval = 500;                         // 间隔时间(ms)，小于此时间视为重复提交
      if (s_data === requestObj.data && requestObj.time - s_time < interval && s_url === requestObj.url) {
        const message = '数据正在处理，请勿操作过快：' + s_url;
        console.warn(`[${s_url}]: ` + message)
        return Promise.reject(new Error(message))
      } else {
        cache.session.setJSON('sessionObj', requestObj)
      }
    }
  }
  return config
}, error => {
    console.log(error)
    Promise.reject(error)
})

// 响应拦截器
service.interceptors.response.use(res => {
    // 未设置状态码则默认成功状态
    const code = res.data.status || res.data.code*1 || 200;
    // 获取错误信息
    const msg =  res.data.info || res.data.msg || errorCode[code as keyof typeof errorCode] || errorCode['default']
    // 二进制数据则直接返回
    if(res.request.responseType ===  'blob' || res.request.responseType ===  'arraybuffer'){
      return res.data
    }
    if (code === 401) {
      if (isRelogin.show) {
        ElMessageBox.confirm('登录状态已过期，您可以继续留在该页面，或者重新登录', '系统提示', {
          confirmButtonText: '重新登录',
          cancelButtonText: '取消',
          type: 'warning'
        }
      ).then(() => {
      }).catch(() => {
      });
    }
      return Promise.reject('无效的会话，或者会话已过期，请重新登录。')
    } else if (code !== 200) {
      ElNotification.error({
        title: msg
      })
      return Promise.reject('error')
    } else {
      return res.data
    }
  },
  error => {
    console.log('err' + error)
    let { message } = error;
    if (message == "Network Error") {
      message = "网络连接异常";
    }
    else if (message.includes("timeout")) {
      message = "系统接口请求超时";
    }
    else if (message.includes("Request failed with status code")) {
      const code = message.substr(message.length - 3);
      message = errorCode[code as keyof typeof errorCode] || errorCode['default'];
    }
    ElMessage({
      message: message,
      type: 'error',
      duration: 5 * 1000
    })
    return Promise.reject(error)
  }
)

// 通用下载方法
export function download(url: any, filename: any, params: any = {}, config: any = {}) {
  downloadLoadingInstance = ElLoading .service({ text: "正在下载数据，请稍候", spinner: "el-icon-loading", background: "rgba(0, 0, 0, 0.7)", })
  return service.post(url, params, {
    transformRequest: [(params) => { return tansParams(params) }],
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
    responseType: 'blob',
    ...config
  }).then(async (res) => {
    const isLogin = await blobValidate(res);
    if (isLogin) {
      let data:any = res;
      const blob = new Blob([data])
      saveAs(blob, filename)
    } else {
      const errMsg = errorCode['default']
      ElMessage.error(errMsg);
    }
    downloadLoadingInstance.close();
  }).catch((r) => {
    console.error(r)
    ElMessage.error('下载文件出现错误，请联系管理员！')
    downloadLoadingInstance.close();
  })
}

// 末尾为boolean时，认定未loading参数，重新赋值前面的参数默认值
function defaultVal(params:any) {
  return typeof params==='boolean'?{}:params
}
// 为test模式时匹配url进行替换
function test(url:string){
  if(MODE === "test" && proxyConf.length){
    let URL = "";
    proxyConf.some((item:{ ip: string, rule: string ,g: number }) => {
      if ((item.g && url.includes(item.rule))||(!item.g && url.search(item.rule) === 0)) { // 全局匹配
        URL = item.ip + url;
        return true;
      }
    })
    return URL;
  }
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
export function $post(url:string,body:object,query={},config={},loading=true):Promise<any> {

  const URL = test(url) || url;
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  let res= service.post(URL,body,CONFIG);
  const arg=arguments;

  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = ElLoading.service({text:'加载中...'})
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
export function $get(url:string,query={},config={},loading=true):Promise<any> {

  const URL = test(url) || url;
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  const arg=arguments;
  let res= service.get(URL,CONFIG)

  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = ElLoading.service({text:'加载中...'})
    res.then((res)=>{
      loadingInstance.close();
    }).catch((err)=>{loadingInstance.close()});
  }
  return res;
}

/**
* delete请求
* @param {*} url  BASE_URL后的请求路径
* @param {*} query  get参数
* @param {*} config
* @param {*} loading 是否显示加载中，默认true
* @return {*} promise
*/
export function $delete(url:string,query={},config={},loading=true):Promise<any> {

  const URL = test(url) || url;
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  const arg=arguments;
  let res= service.delete(URL,CONFIG)

  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = ElLoading.service({text:'加载中...'})
    res.then((res)=>{
      loadingInstance.close();
    }).catch((err)=>{loadingInstance.close()});
  }
  return res;
}

/**
* put请求
* @param {*} url  BASE_URL后的请求路径
* @param {*} body  put参数
* @param {*} query  get参数
* @param {*} config 请求配置
* @param {*} loading 是否显示加载中，默认true
* @return {*} promise
*/
export function $put(url: string, body: object, query = {}, config = {}, loading = true): Promise<any> {
  const URL = test(url) || url;
  const CONFIG=Object.assign(defaultVal(config),{params:defaultVal(query)});
  const arg=arguments;
  let res= service.put(URL,body,CONFIG)
  if (loading&&arg[arg.length-1]!==false) {
    const loadingInstance = ElLoading.service({text:'加载中...'})
    res.then((res)=>{
      loadingInstance.close();
    }).catch((err)=>{loadingInstance.close()});
  }
  return res;
}




export default service
