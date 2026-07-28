/*
 * @Author: 程龙飞 2653413667@qq.com
 * @Date: 2024-05-30 10:58:10
 * @LastEditors: 程龙飞 2653413667@qq.com 
 * @LastEditTime: 2026-02-28 16:08:23
 * @FilePath: \web\vue.config.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
const { defineConfig } = require('@vue/cli-service')
const CompressionPlugin = require("compression-webpack-plugin"); //打包压缩插件
const path = require("path");
function resolve(dir) {
  return path.join(__dirname, dir);
}
module.exports = defineConfig({
  publicPath: '/clf/web',
  outputDir: "dist",
  assetsDir: "./static", // 打包后放置静态资源
  lintOnSave: false,
  transpileDependencies: true,//babel转换 
  productionSourceMap: false,

devServer: {
  historyApiFallback: true,
 allowedHosts: "all",
  proxy: {
    '/api': {
      target:'http://10.81.132.33:5200',
      // target:'http://10.81.132.32:5200',
      // target:'http://192.168.1.16:8084',
      //  target:'http://192.168.1.4:8010',
      // target:'http://pcb9286e.natappfree.cc',
      changeOrigin: true, 
      ws: true,
      pathRewrite: {
        '^/api/api': '/api'
      }
  },

  }
},

  css: {
  loaderOptions: {
    sass: {
      sassOptions: { outputStyle: "expanded" },
    },
  },
  },
    configureWebpack: {
    // webconfig修改
    resolve: {
      fallback: {
        // 浏览器环境中，用空对象替代 fs 模块
        fs: false,
        // 若后续还报其他 Node 模块错误（如 path），也添加同样配置
        path: false,
        os: false
      },
      alias: {
        //全局可用的路径缩写
        // api: "@/api",
        // utils: "@/utils",
        "@": resolve("src"),
      },
    },
    // plugins: [new MyAwesomeWebpackPlugin()]
    // plugins: [
    //   // #使用gzip解压缩静态文件
    //   new CompressionPlugin({
    //     cache: false, // 不启用文件缓存
    //     test: /\.(js|css|html)?$/i, // 压缩文件格式
    //     filename: "[path].gz[query]", // 压缩后的文件名
    //     algorithm: "gzip", // 使用gzip压缩
    //     minRatio: 0.8, // 压缩率小于1才会压缩
    //   }),
    // ],
  },
})