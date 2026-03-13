import { WebPlugin } from '@capacitor/core';

import type { DeviceIdentityPluginPlugin } from './definitions';

export class DeviceIdentityPluginWeb extends WebPlugin implements DeviceIdentityPluginPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
