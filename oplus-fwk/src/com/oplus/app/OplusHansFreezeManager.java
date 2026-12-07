/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.app;

import android.content.Context;

public class OplusHansFreezeManager {
    private static final OplusHansFreezeManager sInstance = new OplusHansFreezeManager();

    public OplusHansFreezeManager() {}

    public static OplusHansFreezeManager getInstance() {
        return sInstance;
    }

    public int requestFastFreeze(Context context, int uid, String pkg) {
        return 0;
    }
}
