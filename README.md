# lezhiyi-identity-plugin

Generate a unique identifier for the device.

## Install

To use npm

```bash
npm install lezhiyi-identity-plugin
````

To use yarn

```bash
yarn add lezhiyi-identity-plugin
```

Sync native files

```bash
npx cap sync
```

## API

<docgen-index>

* [`getDeviceToken()`](#getdevicetoken)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### getDeviceToken()

```typescript
getDeviceToken() => Promise<{ value: string; }>
```

获取设备唯一的 Token 凭据
返回一个 Promise，包含 value 字符串

**Returns:** <code>Promise&lt;{ value: string; }&gt;</code>

--------------------

</docgen-api>
