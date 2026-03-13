import { WebPlugin } from '@capacitor/core';

import type { DeviceIdentityPlugin } from './definitions';

export class DeviceIdentityWeb extends WebPlugin implements DeviceIdentityPlugin {

  private readonly STORAGE_KEY = 'LZY_DEVICE_TOKEN';

  async hasToken(): Promise<{ value: boolean }> {
    const token = localStorage.getItem(this.STORAGE_KEY);
    return { value: !!token };
  }

  async getExistingToken(): Promise<{ token: string }> {
    const token = localStorage.getItem(this.STORAGE_KEY) || "";
    return { token };
  }

  async createNewTokenWithSalt(options: { salt: string }): Promise<{ token: string, sign: string }> {
    console.log("Web 环境：模拟安全生成流程，盐值为:", options.salt);

    // 模拟生成 UUID
    const uuid = "WEB_" + Math.random().toString(36).substring(2, 15);
    localStorage.setItem(this.STORAGE_KEY, uuid);

    // 模拟 MD5 签名逻辑 (Web 端简单拼接即可，仅供测试)
    const mockSign = "web_sign_" + btoa(uuid + options.salt).substring(0, 10);

    return {
      token: uuid,
      sign: mockSign
    };
  }
}