const { defineConfig } = require("@vue/cli-service"); //默认配置
//path
const path = require("path");
function resolve(dir) {
  return path.join(__dirname, dir);
}
const CompressionPlugin = require("compression-webpack-plugin"); //打包压缩插件
const port = process.env.port || process.env.npm_config_port || 8080; // 端口
module.exports = {devServer: {disableHostCheck: true}}
module.exports = defineConfig({
  // 部署dist 根据生产环境（build）or开发环境（dev）部署子路径。
  // WeldsRatioCheckdist焊缝抽检比例//探伤委托
  //PLSPdist排料审批
  // ExtensionPlandist102/接长计划焊缝报工102机焊
  // ExtensionPlandistsy102 /接长计划焊缝报工102手氩
  // ExtensionPlandist103/接长计划焊缝报工103
  // GDHdist固定焊
  //ZPJHdist装配班计划
  //ProjectModelingdist//项目建模
  //AssemblingPlanningdist装配计划编制gzy 
  // /clf/AutomaticWeldingdist自动焊fgm
  // /clf/AutomaticWeldingbjndist自动焊班计划fgm
  //RollingPlandist滚动计划fgm
  //ProductCataloguedist产品目录wj
  //ToolsFixtures_BasisToolsdist工具工装基础数据
  //ToolsFixtures_InoutStoragedist工具工装基础数据

  /* ✨ 注意 */
  //PartSchedulingdist 部件提交排产
  // MaterialPreparationTaskdist 备料任务下发
  //ExtensionPlanDistributedist 接长计划下发
  //BendDistributedist弯管下发  这4个页面有特殊设置，统一打包到   /yjy/web2  路径下，仅打包一次，4个页面都会更新
  publicPath: process.env.NODE_ENV === "production" ? "/yjy/web" : "/",

  assetsDir: "static", // 打包后放置静态资源
  lintOnSave: false,
  transpileDependencies: true,//babel转换
  productionSourceMap: false, //不生产source map，该属性可以让报错指向具体文件，但是打包上线时一定关闭掉
  devServer: {
    historyApiFallback: true,
    allowedHosts: 'all',
    port: port,
    open: false,
    proxy: {
      // '/api':{ target:'http://192.168.1.17:8084'},
      // '/api':{ target:'http://10.81.132.33:5200'},
      //  '/api':{ target:'http://10.81.132.32:5200'},
      // '/api':{ target:'http://107406e3.r33.cpolar.top'},
      '/api':{ target:'http://192.168.1.4:8010'},
      // [process.env.VUE_APP_BASE_API]: {
      //   target: `http://localhost:8080`,
      //   changeOrigin: true,
      //   pathRewrite: {
      //     ["^" + process.env.VUE_APP_BASE_API]: "",
      //   },
      // },
    },
    // disableHostCheck: true,//通过其他设备能访否问本地服务，要开启代理
  },
  css: {
    loaderOptions: {
      sass: {
        sassOptions: { outputStyle: "expanded" },
      },
    },
  },
  // const ScriptExtHtmlWebpackPlugin = require('script-ext-html-webpack-plugin'),
  // configureWebpack: {
  //   optimization: {
  //     runtimeChunk: true,
  //   },
  //   plugins: [
  //     new ScriptExtHtmlWebpackPlugin({
  //       inline: /runtime~.+\.js$/, //正则匹配runtime文件名
  //     }),
  //   ],
  // },

  configureWebpack: {
    // webconfig修改
    resolve: {
      alias: {
        //全局可用的路径缩写
        // api: "@/api",
        // utils: "@/utils",
        "@": resolve("./src"),
      },
    },
    plugins: [
      // #使用gzip解压缩静态文件
      new CompressionPlugin({
        cache: false, // 不启用文件缓存
        test: /\.(js|css|html)?$/i, // 压缩文件格式
        filename: "[path].gz[query]", // 压缩后的文件名
        algorithm: "gzip", // 使用gzip压缩
        minRatio: 0.8, // 压缩率小于1才会压缩
      }),
    ],
  },
  //对内部的webpack进行详细配置
  chainWebpack(config) {
    config.plugins.delete("preload"); // TODO: need test
    config.plugins.delete("prefetch"); // TODO: need test

    // set svg-sprite-loader
    config.module.rule("svg").exclude.add(resolve("src/assets/icons")).end();
    config.module
      .rule("icons")
      .test(/\.svg$/)
      .include.add(resolve("src/assets/icons"))
      .end()
      .use("svg-sprite-loader")
      .loader("svg-sprite-loader")
      .options({
        symbolId: "icon-[name]",
      })
      .end();

    config.when(process.env.NODE_ENV !== "development", (config) => {
      // config
      //   .plugin("ScriptExtHtmlWebpackPlugin")
      //   .after("html")
      //   .use("script-ext-html-webpack-plugin", [
      //     {
      //       // `runtime` must same as runtimeChunk name. default is `runtime`
      //       inline: /runtime\..*\.js$/,
      //     },
      //   ])
      //   .end();
      config.optimization.splitChunks({
        chunks: "all",
        cacheGroups: {
          libs: {
            name: "chunk-libs",
            test: /[\\/]node_modules[\\/]/,
            priority: 10,
            chunks: "initial", // only package third parties that are initially dependent
          },
          elementUI: {
            name: "chunk-elementUI", // split elementUI into a single package
            priority: 20, // the weight needs to be larger than libs and app or it will be packaged into libs or app
            test: /[\\/]node_modules[\\/]_?element-ui(.*)/, // in order to adapt to cnpm
          },
          commons: {
            name: "chunk-commons",
            test: resolve("src/components"), // can customize your rules
            minChunks: 3, //  minimum common number
            priority: 5,
            reuseExistingChunk: true,
          },
        },
      });
      config.optimization.runtimeChunk("single"),
        {
          from: path.resolve(__dirname, "./public/robots.txt"), //防爬虫文件
          to: "./", //到根目录下
        };
    });
  },
});
