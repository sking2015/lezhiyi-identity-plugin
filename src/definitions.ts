export interface DeviceIdentityPlugin {
  /**
   * 获取设备唯一的 Token 凭据
   * 返回一个 Promise，包含 value 字符串
   */
  getDeviceToken(): Promise<{ value: string }>;
}
