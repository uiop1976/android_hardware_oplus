/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.bluetooth;

public class BluetoothDevice {
    private final android.bluetooth.BluetoothDevice mDevice;

    public BluetoothDevice(android.bluetooth.BluetoothDevice device) {
        mDevice = device;
    }

    public static boolean isConnected(android.bluetooth.BluetoothDevice device) {
        return device != null && device.isConnected();
    }

    public boolean isConnected() {
        return mDevice != null && mDevice.isConnected();
    }
}
