/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.flexiblewindow;

import android.app.Activity;
import android.app.TaskInfo;

public class FlexibleWindowManager {
    private static final FlexibleWindowManager sInstance = new FlexibleWindowManager();

    public FlexibleWindowManager() {}

    public static FlexibleWindowManager getInstance() {
        return sInstance;
    }

    public int getFlexibleWindowState(Activity activity) {
        return 0;
    }

    public int getFlexibleWindowState(TaskInfo taskInfo) {
        return 0;
    }

    public void removeEmbeddedContainerTask(int taskId, int flags) {}
}
