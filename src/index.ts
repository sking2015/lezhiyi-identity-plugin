import { registerPlugin } from '@capacitor/core';

import type { DeviceIdentityPluginPlugin } from './definitions';

const DeviceIdentityPlugin = registerPlugin<DeviceIdentityPluginPlugin>('DeviceIdentityPlugin', {
  web: () => import('./web').then((m) => new m.DeviceIdentityPluginWeb()),
});

export * from './definitions';
export { DeviceIdentityPlugin };
