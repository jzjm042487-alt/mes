import axios from 'axios'
import Vue from 'vue';
import { Message,Notification } from 'element-ui'
import Cookies from "js-cookie";
function setToken(token) {
  return Cookies.set('caf_web_session', token)
}
export function getToken() {
  return Cookies.get('caf_web_session') 
}
 setToken('ZWJjOTRlYjgtZjE1NC00YmNiLTlmYTQtNmM0YTQ3Mzg1MDg5');
const instance = axios.create({ 
  baseURL: '/',
  timeout: 5000000,
  withCredentials: true,
  headers: {
    // post: {
      'Content-Type': 'application/json;charset=UTF-8'
    // }
  }
})
// 请求拦截
instance.interceptors.request.use(config => {
  if(!config.headers['Content-Type']){
    config.headers['Content-Type']='multipart/form-data'
  }
  // 自定义header，可添加项目token
  // if (store.state.app.token) {
  //   config.headers.token = store.state.app.token;
  //   config.headers.timestamp = new Date().getTime();
  // }
  // config.headers.setHeader('Content-Type','multipart/form-data')
  return config;
}, error => {
  return Promise.reject(error);
})

// 响应拦截
instance.interceptors.response.use(response => {
  // if (response.status === 200) {
  //   return Promise.resolve(response);
  // } else {
  //   return Promise.reject(response);
  // }
  return response;
}, error => {
  
  if(error.code==='ECONNABORTED'){
    Message.error('网络请求超时！')
  }
  let errorCode=error.response.status
  switch (errorCode) {
    case 404:
       Message.error('访问资源不存在')
      break;
      case 401:
        Message.error('认证失败，无法访问系统资源')
       break;
       case 403:
        Message.error('当前操作没有权限')
       break;
    default:
      Message.error(error.response.data.Message||'接口执行失败!'+error.response.status)
  }
  return error.response;
  // return Promise.reject(error.response);
})

/*
 *封装get方法
 *@param{String} url [请求地址]
 *@param{Object} params 请求参数
 */
export function Get(url, params) {
  return new Promise((resolve, reject) => {
    instance.get(url, {
      params: params
    }).then((res) => {
      resolve(res.data);
    }).catch((error) => {
      reject(error.data);
    })
  })
}

/**
 *封装post方法
 *@param{String} url 请求地址
 *@param{Object} params 请求参数
 */
export function Post(url, params) {
  return new Promise((resolve, reject) => {
    instance.post(url, params).then((res) => {
      resolve(res.data);
    }).catch((error) => {
      reject(error.data);
    })
  })
}

/**
 *封装put方法
 *@param{String} url 请求地址
 *@param{Object} params 请求参数
 */
export function Put(url, params) {
  return new Promise((resolve, reject) => {
    instance.put(url, params).then((res) => {
      resolve(res.data);
    }).catch((error) => {
      reject(error.data);
    })
  })
}

/**
 *封装patch方法
 *@param{String} url 请求地址
 *@param{Object} params 请求参数
 */
export function Patch(url, params) {
  return new Promise((resolve, reject) => {
    instance.put(url, params).then((res) => {
      resolve(res.data);
    }).catch((error) => {
      reject(error.data);
    })
  })
}

/**
 *封装delete方法
 *@param{String} url [请求地址]
 *@param{Object} params [请求参数]
 */
export function Delete(url, params) {
  return new Promise((resolve, reject) => {
    instance.delete(url, {
      params: params
    }).then((res) => {
      resolve(res.data);
    }).catch((error) => {
      reject(error.data);
    })
  })
}
