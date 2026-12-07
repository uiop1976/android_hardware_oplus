/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.content.res;

import com.oplus.wrapper.app.WindowConfiguration;

public class Configuration {
    private final android.content.res.Configuration mConfig;

    public Configuration(android.content.res.Configuration config) {
        mConfig = config;
    }

    public static WindowConfiguration getWindowConfiguration(
            android.content.res.Configuration config) {
        return config != null
                ? new WindowConfiguration(config.windowConfiguration)
                : new WindowConfiguration();
    }

    public WindowConfiguration getWindowConfiguration() {
        return getWindowConfiguration(mConfig);
    }
}
