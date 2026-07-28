import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import viteCompression from 'vite-plugin-compression' //gzip
import path from 'path'
import AutoImport from 'unplugin-auto-import/vite'
import Components from 'unplugin-vue-components/vite'
import { ElementPlusResolver } from 'unplugin-vue-components/resolvers'
// import basicSsl from '@vitejs/plugin-basic-ssl'
// import legacy from '@vitejs/plugin-legacy' //支持旧版浏览器

const baseURL = "http://10.81.132.33:5200"

export default defineConfig({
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
    // basicSsl(),/* 调试HTTPS时开启 */
    // legacy({
    //   targets: ['defaults', 'not IE 11'],
    // }),
  ],
  resolve: {
    alias: {
      "@": path.resolve(__dirname, "./src"), //须在此处和teconfig中同时配置路径别名
    },
  },
  server: {
    host: "0.0.0.0",
    port: 8081,
    https:false,
    proxy: {
      '/api/runtime/sys/v1.0/': {
        target: baseURL,
        // target: 'http://192.168.101.5:5200',
        // target: 'http://192.168.101.13:5200',
        // target: "http://t225735u22.vicp.fun",
        changeOrigin: true,
      },
      '/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getTeamNameData': {
        target: baseURL,
        changeOrigin: true,
      },
      '/api/dgmompt/dgmomgl/v1.0/commonInterface/commonInterfaceService/queryCollaborator': {
        target: baseURL,
        changeOrigin: true,
      },
      '/api': {
        target: baseURL,
        // target: 'http://10.81.132.30:6300',
        // target: 'http://192.168.1.13:8084',
        // target: "http://483fb014.r35.cpolar.top",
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
  base: "/lxd/web/", //资源路径
  build: {
    // outDir:"E:/YueJun/local_IGIX/app/web/VuePages/",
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
