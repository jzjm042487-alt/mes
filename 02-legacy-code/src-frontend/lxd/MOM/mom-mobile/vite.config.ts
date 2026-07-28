import { defineConfig } from "vite";
import vue from "@vitejs/plugin-vue";
import viteCompression from "vite-plugin-compression"; //gzip
import path from "path";
import AutoImport from "unplugin-auto-import/vite";
import Components from "unplugin-vue-components/vite";
import { ElementPlusResolver } from "unplugin-vue-components/resolvers";
// import basicSsl from "@vitejs/plugin-basic-ssl";
import legacy from '@vitejs/plugin-legacy' //支持旧版浏览器

const baseUrl = 'http://10.81.132.33:5200';

export default defineConfig({
  define: {
    __VUE_PROD_HYDRATION_MISMATCH_DETAILS__: 'true',
    __VUE_OPTIONS_API__: 'true',
    __VUE_PROD_DEVTOOLS__: 'false',
  },
  plugins: [
    vue(),
    viteCompression({
      verbose: true,
      disable: false,
      threshold: 10240,
      algorithm: "gzip",
      ext: ".gz",
    }),
    AutoImport({
      resolvers: [ElementPlusResolver()],
    }),
    Components({
      resolvers: [ElementPlusResolver()],
    }),
    // basicSsl() /* 调试HTTPS时开启 */,
    legacy({
      // 'edge>=79, firefox>=67, chrome>=64, safari>=12, chromeAndroid>=64, iOS>=12'
      targets: ['defaults', 'chromeAndroid>=53', 'chrome>=51'],
    }),
  ],
  resolve: {
    alias: {
      "@": path.resolve(__dirname, "./src"), //须在此处和teconfig中同时配置路径别名
    },
  },
  base: "/lxd/mobile/inner", //资源路径
  server: {
    host: "0.0.0.0",
    port: 8083,
    // https: false,
    proxy: {
      "/api/runtime/sys/v1.0/": {
        target: baseUrl,
        // target: "http://192.168.101.5:5200",
        // target: "http://192.168.101.13:5200",
        // target: "http://697eee09.r32.cpolar.top",
        changeOrigin: true,
      },
      "/img": {
        target: baseUrl,
        changeOrigin: true,
      },
      "/platform/runtime/sys": {
        target: baseUrl,
        changeOrigin: true,
      },
      "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getTeamGroup": {
        target: baseUrl,
        changeOrigin: true,
      },
      '/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo': {
        target: baseUrl,
        changeOrigin: true,
      },
      '/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryDispatchOrderInfoByApplyId': {
        target: "http://41fb4fa0.r35.cpolar.top",
        changeOrigin: true,
      },
      "/api": {
        target: baseUrl,
        // target: "http://192.168.101.5:5200",
        // target: "http://192.168.1.15:8084",
        // target: "http://v8d2c6f6.natappfree.cc",
        changeOrigin: true,
      },
      // 2.重写路径
      // '/await': {
      //   target: 'http://jsonplaceholder.typicode.com',
      //   changeOrigin: true,
      //   rewrite: (path) => path.replace(/^\/api/, ''),
      // },
      // 4.代理 websockets 或 socket.io 写法：ws://localhost:5173/socket.io -> ws://localhost:5174/socket.io
      // '/socket.io': {
      //   target: 'ws://localhost:5174',
      //   ws: true,
      // },
    },
  },
  build: {
    // outDir:"./lxdAPPdist",
    rollupOptions: {
      output: {
        chunkFileNames: "static/js/[name]-[hash].js",
        entryFileNames: "static/js/[name]-[hash].js",
        assetFileNames: "static/[ext]/[name]-[hash].[ext]",
        manualChunks(id) {
          //拆包
          if (id.includes("node_modules")) {
            return id
              .toString()
              .split("node_modules/")[1]
              .split("/")[0]
              .toString();
          }
        },
      },
    },
  },
  esbuild:{
    drop: ['console','debugger'],
  }
});

// 预编译语言请执行：npm add -D sass
