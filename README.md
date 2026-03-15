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

* [`hasToken()`](#hastoken)
* [`getExistingToken()`](#getexistingtoken)
* [`createNewTokenWithSalt(...)`](#createnewtokenwithsalt)
* [`saveToken()`](#savetoken)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### hasToken()

```typescript
hasToken() => Promise<{ value: boolean; }>
```

检查本地是否已经存在 Token 文件

**Returns:** <code>Promise&lt;{ value: boolean; }&gt;</code>

--------------------


### getExistingToken()

```typescript
getExistingToken() => Promise<{ token: string; }>
```

获取本地存储的现有 Token（不触发生成逻辑）

**Returns:** <code>Promise&lt;{ token: string; }&gt;</code>

--------------------


### createNewTokenWithSalt(...)

```typescript
createNewTokenWithSalt(options: { salt: string; }) => Promise<{ token: string; sign: string; timestamp: string; }>
```

配合服务器盐值生成新 Token，并返回签名

| Param         | Type                           | Description        |
| ------------- | ------------------------------ | ------------------ |
| **`options`** | <code>{ salt: string; }</code> | 包含从服务器获取的 salt 字符串 |

**Returns:** <code>Promise&lt;{ token: string; sign: string; timestamp: string; }&gt;</code>

--------------------


### saveToken()

```typescript
saveToken() => Promise<{ status: string; }>
```

**Returns:** <code>Promise&lt;{ status: string; }&gt;</code>

--------------------

</docgen-api>
