const { defineConfig } = require('@vue/cli-service')
const CompressionPlugin = require("compression-webpack-plugin"); //打包压缩插件
const path = require("path");
function resolve(dir) {
  return path.join(__dirname, dir);
}
module.exports = defineConfig({
  publicPath:'./',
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
        // target: 'http://lm68.natapp1.cc', 
        target: 'http://10.81.132.33:5200',
        //  target: 'http://10.81.132.32:5200',
        //  target: 'http://192.168.101.13:5200',
        // target: 'http://fq65g3.natappfree.cc',
        changeOrigin: true,
        ws: true,
        pathRewrite: {
            '^/api/api': '/api'
        }
    }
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