/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.provider;

import android.content.ContentResolver;

public class Settings {
    public static class System {
        public System() {}

        public static int getIntForUser(ContentResolver cr, String name, int userHandle) {
            try {
                return android.provider.Settings.System.getIntForUser(cr, name, userHandle);
            } catch (android.provider.Settings.SettingNotFoundException e) {
                return 0;
            }
        }

        public static int getIntForUser(
                ContentResolver cr, String name, int def, int userHandle) {
            return android.provider.Settings.System.getIntForUser(cr, name, def, userHandle);
        }
    }
}
