import { Loading } from "element-ui";

var websock = null;
let baseURL = "";
// if (process.env.NODE_ENV == 'production') {
//     // preview模式 （本地服务器）
//     if (process.env.VUE_APP_PREVIEW === 'true') {
//         // preview 模式 http://192.168.10.2:8882 固定地址
//         baseURL = process.env.VUE_APP_PROD_DOMAIN
//     }
//     // production模式 （云服务器）https  /api nginx代理
//     else {
//         baseURL = process.env.VUE_APP_API_BASE_URL
//     }
// }
// // 开发环境  vue.config.js  /api proxy代理
// else {

//     // baseURL = 'process.env.VUE_APP_API_BASE_URL'
// }
// baseURL = "ws://192.168.101.25:8888";
baseURL = "ws://10.81.132.31:5200";
// var url=process.env.VUE_APP_BASE_API_WEBSOCKET
var url = baseURL;
let rec; //断线重连后，延迟5秒重新创建WebSocket连接  rec用来存储延迟请求的代码
let isConnect = false; //连接标识 避免重复连接
let checkMsg = "heartbeat"; //心跳发送/返回的信息 服务器和客户端收到的信息内容如果如下 就识别为心跳信息 不要做业务处理

var globalCallback = null;

//设置关闭连接
let close = () => {
  websock && websock.close();
};
//心跳设置
var heartCheck = {
  timeout: 20000, //每段时间发送一次心跳包 这里设置为20s
  timeoutObj: null, //延时发送消息对象（启动心跳新建这个对象，收到消息后重置对象）

  start: function () {
    this.timeoutObj = setTimeout(function () {
      if (isConnect) websock.send(checkMsg);
    }, this.timeout);
  },

  reset: function () {
    clearTimeout(this.timeoutObj);
    this.start();
  },
};

/**
 * @ 初始化websocket
 * @param uid 用户id标识
 * @param callback 回调
 * @return
 *  */
function init(uid, callback) {
  if (typeof uid !== "string") {
    throw new Error("ws初始化参数错误！");
  }

  globalCallback = callback || null;

  // globalCallback("服务启动中...");
  websock = isConnect? websock : new WebSocket(url);

  // 关闭
  websock.onclose = function (e) {
    isConnect = false; //断开后修改标识
    console.log("connection closed (" + e.code + ")");
  };
  // 成功
  websock.onopen = function () {
    isConnect = true; //修改标识
    console.log('=>连接成功',);
    // heartCheck.reset();
    typeof uid === "string" && send({ uid });
  };
  if (globalCallback) {
    // 接收消息
    websock.onmessage = function (e) {
    // console.log('接收到=>',e.data);
    globalCallback(e.data);
    };
  }

  // 连接发生错误的回调方法
  websock.onerror = function () {
    isConnect = false; //连接断开修改标识  连接失败!尝试重新连接
    globalCallback && globalCallback("正在处理，请稍后。。。");
    if (isConnect) return;
    rec && clearTimeout(rec);
    rec = setTimeout(function () {
      // 延迟5秒重连  避免过多次过频繁请求重连
      init(uid);
    }, 5000);
  };
}

// 发送消息
function send(data) {
  if (websock.readyState === websock.OPEN) {
    // 数据发送
    websock.send(JSON.stringify(data));
  } else {
    // 若未开启 ，则等待1s后重新调用
    setTimeout(function () {
      send(data);
    }, 1000);
  }
  // if (websock.readyState === websock.CONNECTING)
}

// 将方法暴露出去
export {
  send,
  close, //关闭
  init,
};
