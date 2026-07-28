/*
 * @Author: 程龙飞 2653413667@qq.com
 * @Date: 2025-07-30 10:23:28
 * @LastEditors: 程龙飞 2653413667@qq.com
 * @LastEditTime: 2026-01-06 16:42:11
 * @FilePath: \APP\vite.config.ts
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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
    port: 8085,
    https:false,
    proxy: {
      //  "/api": { target: "http://192.168.1.15:8084", changeOrigin: true }, 
         "/api": { target: "http://10.81.132.33:5200", changeOrigin: true },
        //  "/api": { target: "http://10.81.132.32:5200", changeOrigin: true },
      // 4.代理 websockets 或 socket.io 写法：ws://localhost:5173/socket.io -> ws://localhost:5174/socket.io
      // '/socket.io': {
      //   target: 'ws://localhost:5174',
      //   ws: true,
      // },
    },
  },

  base: "/clf/mobile/", //资源路径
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
