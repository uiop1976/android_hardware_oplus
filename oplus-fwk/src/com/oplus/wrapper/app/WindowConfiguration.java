/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.app;

import android.graphics.Rect;

public class WindowConfiguration {
    private final android.app.WindowConfiguration mConfig;

    public WindowConfiguration() {
        mConfig = null;
    }

    public WindowConfiguration(android.app.WindowConfiguration config) {
        mConfig = config;
    }

    public Rect getAppBounds() {
        return mConfig != null ? mConfig.getAppBounds() : new Rect();
    }
}
