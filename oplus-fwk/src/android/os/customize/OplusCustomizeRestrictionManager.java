/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package android.os.customize;

import android.content.Context;

public class OplusCustomizeRestrictionManager {
    private static final OplusCustomizeRestrictionManager sInstance =
            new OplusCustomizeRestrictionManager(null);

    public OplusCustomizeRestrictionManager(Context context) {}

    public static OplusCustomizeRestrictionManager getInstance(Context context) {
        return sInstance;
    }

    public boolean getForbidRecordScreenState() {
        return false;
    }
}
