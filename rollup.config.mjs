import { nodeResolve } from '@rollup/plugin-node-resolve';

import commonjs from '@rollup/plugin-commonjs';

export default {
  input: 'dist/esm/index.js',
  output: [
    {
      file: 'dist/plugin.js',
      format: 'iife',
      name: 'capacitorDeviceIdentityPlugin', // 你的插件全局变量名
      globals: {
        '@capacitor/core': 'Capacitor',
        crypto: 'crypto', // 告诉 Rollup，crypto 在浏览器里就叫 crypto (或者全局找不到也没关系)
        buffer: 'Buffer',
      },
      sourcemap: true,
      inlineDynamicImports: true,
    },
    {
      file: 'dist/plugin.cjs.js',
      format: 'cjs',
      sourcemap: true,
      inlineDynamicImports: true,
    },
  ],
  // 关键点：不要把 ts-md5 放在 external 数组里
  external: ['@capacitor/core', 'crypto', 'buffer'],
  plugins: [
    nodeResolve(), // 允许 Rollup 查找 node_modules 中的库
    commonjs(), // 将 CommonJS 模块转换为 ES6
  ],
};
