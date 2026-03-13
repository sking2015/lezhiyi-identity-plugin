package com.lezhiyi.identity.plugin;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

// 这里的 name 决定了在 TS 层调用的名字
@CapacitorPlugin(name = "DeviceIdentity")
public class DeviceIdentityPlugin extends Plugin {

// DeviceIdentityPlugin.java

    private String md5(String content) {
        try {
            // 1. 获取 MD5 算法实例
            MessageDigest digest = MessageDigest.getInstance("MD5");
            // 2. 执行加密逻辑
            byte[] messageDigest = digest.digest(content.getBytes(StandardCharsets.UTF_8));

            // 3. 将字节数组转为 16 进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                // 将每一个字节转为 2 位 16 进制数
                String h = Integer.toHexString(0xFF & b);
                while (h.length() < 2) h = "0" + h;
                hexString.append(h);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    // 1. 检查是否存在 Token
    @PluginMethod
    public void hasToken(PluginCall call) {
        SharedPreferences sp = getContext().getSharedPreferences("LZY_ID_STORAGE", Context.MODE_PRIVATE);
        boolean exists = sp.contains("token");
        JSObject ret = new JSObject();
        ret.put("value", exists);
        call.resolve(ret);
    }

    // 2. 获取现有的 Token (仅读取，不生成)
    @PluginMethod
    public void getExistingToken(PluginCall call) {
        SharedPreferences sp = getContext().getSharedPreferences("LZY_ID_STORAGE", Context.MODE_PRIVATE);
        String token = sp.getString("token", "");
        JSObject ret = new JSObject();
        ret.put("token", token);
        call.resolve(ret);
    }

    // 3. 只有在带盐的情况下，才生成并保存新 Token
    @PluginMethod
    public void createNewTokenWithSalt(PluginCall call) {
        String salt = call.getString("salt"); // 来自服务器
        if (salt == null || salt.isEmpty()) {
            call.reject("缺少安全盐值，拒绝生成");
            return;
        }

        // 生成唯一的 UUID
        String uuid = "LZY_" + UUID.randomUUID().toString();

        // 保存到本地
        SharedPreferences sp = getContext().getSharedPreferences("LZY_ID_STORAGE", Context.MODE_PRIVATE);
        sp.edit().putString("token", uuid).apply();

        // 计算初始注册签名：md5(uuid + salt)
        String sign = md5(uuid + ":" + salt);

        JSObject ret = new JSObject();
        ret.put("token", uuid);
        ret.put("sign", sign); // 把签名给 TS，让它去发给服务器
        call.resolve(ret);
    }
}