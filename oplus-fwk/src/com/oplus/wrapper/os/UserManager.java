/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.os;

public class UserManager {
    private final android.os.UserManager mManager;

    public UserManager(android.os.UserManager manager) {
        mManager = manager;
    }

    public boolean isGuestUser() {
        return mManager != null && mManager.isGuestUser();
    }
}
