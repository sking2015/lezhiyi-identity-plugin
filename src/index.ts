import { registerPlugin } from '@capacitor/core';

import type { DeviceIdentityPlugin } from './definitions';

const DeviceIdentity = registerPlugin<DeviceIdentityPlugin>('DeviceIdentity', {
  web: () => import('./web').then((m) => new m.DeviceIdentityWeb()),
});

export * from './definitions';
export { DeviceIdentity };
