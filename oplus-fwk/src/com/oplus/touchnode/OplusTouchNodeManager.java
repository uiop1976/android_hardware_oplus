/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.touchnode;

public class OplusTouchNodeManager {
    private static final OplusTouchNodeManager sInstance = new OplusTouchNodeManager();

    public OplusTouchNodeManager() {}

    public static OplusTouchNodeManager getInstance() {
        return sInstance;
    }

    public boolean writeNodeFileByDevice(int deviceId, int nodeType, String info) {
        return false;
    }
}
