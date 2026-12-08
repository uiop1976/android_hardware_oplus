/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.view;

import android.graphics.Region;

public class ViewTreeObserver {
    private final android.view.ViewTreeObserver mObserver;

    public ViewTreeObserver(android.view.ViewTreeObserver observer) {
        mObserver = observer;
    }

    public void addOnComputeInternalInsetsListener(OnComputeInternalInsetsListener listener) {}

    public void removeOnComputeInternalInsetsListener(OnComputeInternalInsetsListener listener) {}

    public static class InternalInsetsInfo {
        public static final int TOUCHABLE_INSETS_REGION = 3;
        private final android.view.ViewTreeObserver.InternalInsetsInfo mInfo;

        public InternalInsetsInfo(android.view.ViewTreeObserver.InternalInsetsInfo info) {
            mInfo = info;
        }

        public Region getTouchableRegion() {
            return mInfo != null ? mInfo.touchableRegion : new Region();
        }

        public void setTouchableInsets(int val) {
            if (mInfo != null) {
                mInfo.setTouchableInsets(val);
            }
        }
    }

    public interface OnComputeInternalInsetsListener {
        void onComputeInternalInsets(InternalInsetsInfo info);
    }
}
