/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.splitscreen;

import com.oplus.app.IOplusSplitScreenObserver;

public class OplusSplitScreenManager {
    private static final OplusSplitScreenManager sInstance = new OplusSplitScreenManager();

    public OplusSplitScreenManager() {}

    public static OplusSplitScreenManager getInstance() {
        return sInstance;
    }

    public boolean unregisterSplitScreenObserver(IOplusSplitScreenObserver observer) {
        return false;
    }
}
