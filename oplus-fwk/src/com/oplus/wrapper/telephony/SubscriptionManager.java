/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.telephony;

public class SubscriptionManager {
    private final android.telephony.SubscriptionManager mManager;

    public SubscriptionManager(android.telephony.SubscriptionManager manager) {
        mManager = manager;
    }

    public static int[] getSubId(int slotIndex) {
        return android.telephony.SubscriptionManager.getSubId(slotIndex);
    }
}
