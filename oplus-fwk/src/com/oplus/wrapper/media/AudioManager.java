/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.media;

public class AudioManager {
    private final android.media.AudioManager mManager;

    public AudioManager(android.media.AudioManager manager) {
        mManager = manager;
    }

    public static final int STREAM_SYSTEM_ENFORCED = 7;
}
