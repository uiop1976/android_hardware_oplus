/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

public interface IOplusSplitScreenObserver extends IInterface {
    abstract class Stub extends Binder implements IOplusSplitScreenObserver {
        public Stub() {}

        @Override
        public IBinder asBinder() {
            return this;
        }
    }
}
