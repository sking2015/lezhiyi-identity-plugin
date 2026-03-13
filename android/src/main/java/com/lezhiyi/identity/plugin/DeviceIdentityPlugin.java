package com.lezhiyi.identity.plugin;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

// 这里的 name 决定了在 TS 层调用的名字
@CapacitorPlugin(name = "DeviceIdentity")
public class DeviceIdentityPlugin extends Plugin {

    @PluginMethod
    public void getDeviceToken(PluginCall call) {
        // 直接在这里写逻辑，或者调用本类的方法
        String token = getOrGenerateToken();

        JSObject ret = new JSObject();
        ret.put("value", token);
        call.resolve(ret);
    }

    private String getOrGenerateToken() {
        SharedPreferences sp = getContext().getSharedPreferences("LZY_ID_STORAGE", Context.MODE_PRIVATE);
        String token = sp.getString("token", "");
        if (token.isEmpty()) {
            token = "LZY_" + UUID.randomUUID().toString();
            sp.edit().putString("token", token).apply();
        }
        return token;
    }
}