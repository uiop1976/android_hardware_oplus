/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.os.storage;

import android.os.storage.StorageVolume;

public class OplusStorageVolume {
    public OplusStorageVolume(StorageVolume volume) {}

    public int getOplusReadOnlyType() {
        return 0;
    }
}
