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

@CapacitorPlugin(name = "DeviceIdentity")
public class DeviceIdentityPlugin extends Plugin {

    private final String STORAGE_NAME = "LZY_ID_STORAGE";
    private final String KEY_TOKEN = "token";
    private final String KEY_VERIFIED = "token_verified"; // 标志位：是否已在服务器注册成功

    private String md5(String content) {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] messageDigest = digest.digest(content.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String h = Integer.toHexString(0xFF & b);
                while (h.length() < 2)
                    h = "0" + h;
                hexString.append(h);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    // 1. 检查是否存在且已激活的 Token
    @PluginMethod
    public void hasToken(PluginCall call) {
        SharedPreferences sp = getContext().getSharedPreferences(STORAGE_NAME, Context.MODE_PRIVATE);
        // 只有 token 存在且 verified 为 true 时才返回真
        boolean isVerified = sp.getBoolean(KEY_VERIFIED, false);
        boolean hasToken = sp.contains(KEY_TOKEN) && isVerified;

        JSObject ret = new JSObject();
        ret.put("value", hasToken);
        call.resolve(ret);
    }

    // 2. 获取现有的 Token (仅在已激活时返回)
    @PluginMethod
    public void getExistingToken(PluginCall call) {
        SharedPreferences sp = getContext().getSharedPreferences(STORAGE_NAME, Context.MODE_PRIVATE);
        boolean isVerified = sp.getBoolean(KEY_VERIFIED, false);

        String token = "";
        if (isVerified) {
            token = sp.getString(KEY_TOKEN, "");
        }

        JSObject ret = new JSObject();
        ret.put("token", token);
        call.resolve(ret);
    }

    // 3. 生成预备 Token (此时 verified 设为 false)
    @PluginMethod
    public void createNewTokenWithSalt(PluginCall call) {
        String salt = call.getString("salt");
        if (salt == null || salt.isEmpty()) {
            call.reject("缺少安全盐值");
            return;
        }

        String uuid = "LZY_" + UUID.randomUUID().toString();
        long timestamp = System.currentTimeMillis() / 1000;
        String strTimestamp = String.valueOf(timestamp);

        // 写入本地，但标志位设为 false
        SharedPreferences sp = getContext().getSharedPreferences(STORAGE_NAME, Context.MODE_PRIVATE);
        sp.edit()
                .putString(KEY_TOKEN, uuid)
                .putBoolean(KEY_VERIFIED, false)
                .apply();

        // 计算签名
        String sign = md5(uuid + ":" + salt + ":" + strTimestamp);

        JSObject ret = new JSObject();
        ret.put("token", uuid);
        ret.put("sign", sign);
        ret.put("timestamp", strTimestamp);
        call.resolve(ret);
    }

    // 4. 新增：激活 Token (在服务器返回成功后调用)
    @PluginMethod
    public void saveToken(PluginCall call) {
        SharedPreferences sp = getContext().getSharedPreferences(STORAGE_NAME, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_VERIFIED, true).apply();

        JSObject ret = new JSObject();
        ret.put("status", "success");
        call.resolve(ret);
    }
}