/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.hardware.camera2.impl;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class CameraMetadataNative {
    private final android.hardware.camera2.impl.CameraMetadataNative mMetadata;

    public CameraMetadataNative(android.hardware.camera2.impl.CameraMetadataNative metadata) {
        mMetadata = metadata;
    }

    public long getMetadataPtr() {
        if (mMetadata == null) {
            return 0L;
        }
        try {
            Method m = android.hardware.camera2.impl.CameraMetadataNative.class
                    .getDeclaredMethod("getMetadataPtr");
            m.setAccessible(true);
            Object val = m.invoke(mMetadata);
            if (val instanceof Long) {
                return (Long) val;
            }
        } catch (Throwable ignored) {}
        try {
            Field f = android.hardware.camera2.impl.CameraMetadataNative.class
                    .getDeclaredField("mMetadataPtr");
            f.setAccessible(true);
            return f.getLong(mMetadata);
        } catch (Throwable ignored) {}
        return 0L;
    }
}
