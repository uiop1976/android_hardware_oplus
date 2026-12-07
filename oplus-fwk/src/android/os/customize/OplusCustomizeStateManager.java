/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package android.os.customize;

import android.content.Context;

public class OplusCustomizeStateManager {
    private static final OplusCustomizeStateManager sInstance = new OplusCustomizeStateManager();

    public OplusCustomizeStateManager() {}

    public static OplusCustomizeStateManager getInstance(Context context) {
        return sInstance;
    }
}
