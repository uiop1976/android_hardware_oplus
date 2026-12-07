/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.app;

public class StatusBarManager {
    private final android.app.StatusBarManager mManager;

    public StatusBarManager(android.app.StatusBarManager manager) {
        mManager = manager;
    }

    public static void collapsePanels(android.app.StatusBarManager manager) {
        if (manager != null) {
            manager.collapsePanels();
        }
    }

    public static void expandNotificationsPanel(android.app.StatusBarManager manager) {
        if (manager != null) {
            manager.expandNotificationsPanel();
        }
    }

    public void collapsePanels() {
        if (mManager != null) {
            mManager.collapsePanels();
        }
    }

    public void expandNotificationsPanel() {
        if (mManager != null) {
            mManager.expandNotificationsPanel();
        }
    }
}
