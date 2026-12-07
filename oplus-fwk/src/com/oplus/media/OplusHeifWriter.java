/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.media;

import java.io.FileDescriptor;

public class OplusHeifWriter {
    public OplusHeifWriter() {}

    public boolean createPrimaryImage(int w, int h, int rot, int quality,
            int fmt, int colorRange, int colorStandard) {
        return false;
    }

    public void destory() {}

    public boolean processPrimaryImage(byte[] data, byte[] icc, FileDescriptor fd) {
        return false;
    }
}
