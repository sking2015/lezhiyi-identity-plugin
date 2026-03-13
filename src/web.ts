import { WebPlugin } from '@capacitor/core';

import type { DeviceIdentityPlugin } from './definitions';

export class DeviceIdentityWeb extends WebPlugin implements DeviceIdentityPlugin {

  // 实现我们在 definitions.ts 中定义的接口
  async getDeviceToken(): Promise<{ value: string }> {
    console.warn('DeviceIdentity: 当前处于 Web 环境，无法获取原生设备指纹。');

    // 在 Web 端，我们可以给一个默认返回值，或者从 localStorage 拿一个凑合用
    const webToken = localStorage.getItem('LZY_WEB_ID') || ('WEB_' + Math.random().toString(36).substring(2));
    if (!localStorage.getItem('LZY_WEB_ID')) {
      localStorage.setItem('LZY_WEB_ID', webToken);
    }

    return { value: webToken };
  }
}