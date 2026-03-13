export interface DeviceIdentityPluginPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
