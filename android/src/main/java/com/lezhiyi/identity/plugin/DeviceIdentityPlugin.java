package com.lezhiyi.identity.plugin;

import com.getcapacitor.Logger;

public class DeviceIdentityPlugin {

    public String echo(String value) {
        Logger.info("Echo", value);
        return value;
    }
}
