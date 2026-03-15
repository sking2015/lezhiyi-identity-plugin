// web.ts 完整修改版
import { WebPlugin } from '@capacitor/core';
import { md5 } from 'js-md5'; // 修正引入方式，解决红色波浪线报错

import type { DeviceIdentityPlugin } from './definitions';

export class DeviceIdentityWeb extends WebPlugin implements DeviceIdentityPlugin {

  private readonly STORAGE_KEY = 'LZY_DEVICE_TOKEN';
  private readonly VERIFIED_KEY = 'LZY_DEVICE_TOKEN_VERIFIED'; // 激活标志位

  async hasToken(): Promise<{ value: boolean }> {
    const token = localStorage.getItem(this.STORAGE_KEY);
    const verified = localStorage.getItem(this.VERIFIED_KEY) === 'true';
    return { value: !!token && verified };
  }

  async getExistingToken(): Promise<{ token: string }> {
    const saveVerified = localStorage.getItem(this.VERIFIED_KEY);
    const verified = saveVerified === 'true';
    console.log("Web 环境,先看一下VERIFIED_KEY:", saveVerified);
    console.log("Web 环境：取得存在的token,先判断是否经过验证", verified);
    if (!verified) {
      return { token: "" };
    }
    const token = localStorage.getItem(this.STORAGE_KEY) || "";
    return { token: token };
  }

  async createNewTokenWithSalt(options: { salt: string }): Promise<{ token: string, sign: string, timestamp: string }> {
    console.log("Web 环境：模拟安全生成流程");

    const uuid = "WEB_" + Math.random().toString(36).substring(2, 15);
    const timestamp = Math.floor(Date.now() / 1000).toString();

    // 写入本地，初始状态设为 'false'
    localStorage.setItem(this.STORAGE_KEY, uuid);
    localStorage.setItem(this.VERIFIED_KEY, 'false');

    const oriString = `${uuid}:${options.salt}:${timestamp}`;
    console.log("web环境，看下签名原字串:", oriString);

    // 生成签名
    const sign = md5(oriString);

    console.log("看下签名后字串:", sign);

    return {
      token: uuid,
      sign: sign,
      timestamp: timestamp
    };
  }

  // 新增：激活 Token
  async saveToken(): Promise<{ status: string }> {
    localStorage.setItem(this.VERIFIED_KEY, 'true');
    return { status: "success" };
  }
}