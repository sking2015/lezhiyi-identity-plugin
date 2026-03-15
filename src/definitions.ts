export interface DeviceIdentityPlugin {
  /**
     * 检查本地是否已经存在 Token 文件
     */
  hasToken(): Promise<{ value: boolean }>;

  /**
   * 获取本地存储的现有 Token（不触发生成逻辑）
   */
  getExistingToken(): Promise<{ token: string }>;

  /**
   * 配合服务器盐值生成新 Token，并返回签名
   * @param options 包含从服务器获取的 salt 字符串
   */
  createNewTokenWithSalt(options: { salt: string }): Promise<{ token: string, sign: string, timestamp: string }>;


  saveToken(): Promise<{ status: string }>
}
