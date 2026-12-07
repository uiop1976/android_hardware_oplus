/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.os;

public class Debug {
    public Debug() {}

    public static String getCallers(int depth) {
        return android.os.Debug.getCallers(depth);
    }
}
