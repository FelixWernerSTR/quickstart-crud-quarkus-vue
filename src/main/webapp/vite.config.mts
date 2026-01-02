import { fileURLToPath, URL } from "node:url";
import vue from "@vitejs/plugin-vue";
import type { UserConfig, ConfigEnv } from "vite";
import pkg from "./package.json";
import dayjs from "dayjs";
import svgLoader from "vite-svg-loader";

const CWD = process.cwd();

const __APP_INFO__ = {
  pkg,
  lastBuildTime: dayjs().format("YYYY-MM-DD HH:mm:ss"),
};

const __APP_VERSION__ = {
  version: process.env.APP_VERSION,
};

// https://vitejs.dev/config/
export default ({ command, mode }: ConfigEnv): UserConfig => {

  return {
    define: {
      __APP_INFO__: JSON.stringify(__APP_INFO__),
      __APP_VERSION__: JSON.stringify(__APP_VERSION__),
    },
    plugins: [
      vue(),
      svgLoader({
        svgoConfig: {
          multipass: true,
          plugins: [{ name: "prefixIds", params: { prefix: "svg-id" } }],
        },
      }),
    ],
    resolve: {
      alias: {
        "@": fileURLToPath(new URL("./src", import.meta.url)),
      },
    },
    build: {
      target: 'baseline-widely-available', //https://vitejs.dev/config/build-options#build-target
      minify: true, // damit der javascriptcode in "dist/selenium" noch lesbar(im debugger) bleibt, kann man auf false setzen, https://vitejs.dev/config/build-options#build-minify
      assetsInlineLimit: 4096, //https://vitejs.dev/config/build-options#build-assetsinlinelimit
    },
    server: {
      //ACHTUNG! diese Ausgaben sind nur auf der vite-Konsole zu sehen!
      proxy: {
        "/api": {
          target: "http://localhost:8085",
          changeOrigin: true,
          configure: (proxy, _options) => {
            proxy.on("error", (err, _req, _res) => {
              console.log("proxy error", err);
            });
            proxy.on("proxyReq", (proxyReq, req, _res) => {
              console.log("Sending Request to the Target(method,host,url):", req.method, proxyReq.host, req.url);
            });
            proxy.on("proxyRes", (proxyRes, req, _res) => {
              console.log("Received Response from the Target(http-code,url):", proxyRes.statusCode, req.url);
            });
          },
        },
      },
    },
  };
};
