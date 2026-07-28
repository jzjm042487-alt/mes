import { defineConfig,loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue'
import viteCompression from 'vite-plugin-compression' //gzip
import path from 'path'
import AutoImport from 'unplugin-auto-import/vite'
import Components from 'unplugin-vue-components/vite'
import { ElementPlusResolver } from 'unplugin-vue-components/resolvers'
import basicSsl from '@vitejs/plugin-basic-ssl'
import legacy from '@vitejs/plugin-legacy' //支持旧版浏览器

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
    legacy({
      targets: ['defaults', 'chromeAndroid>=53', 'chrome>=51'],
    }),
  ],
  resolve: {
    alias: {
      "@": path.resolve(__dirname, "./src"), //须在此处和teconfig中同时配置路径别名
    },
  },
  server: {
    host: "0.0.0.0",
    port: 8086,
    https:false,
    proxy: {
      // "/api": { target: "http://10.81.132.33:5200/", changeOrigin: true },
      "/api": { target: "http://192.168.1.4:8010", changeOrigin: true },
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
  base: "/yjy/mobile/", //资源路径
  // MobileHome
  // app_GDHdist  固定焊报工
  // ZPJHZXdist  装配计划报工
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
});

// 预编译语言请执行：npm add -D sass
