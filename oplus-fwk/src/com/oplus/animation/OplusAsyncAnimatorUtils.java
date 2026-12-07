/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.animation;

import android.graphics.RenderNode;
import android.view.View;

public class OplusAsyncAnimatorUtils {
    public OplusAsyncAnimatorUtils() {}

    public static boolean setAlpha(RenderNode node, float alpha) {
        if (node != null) {
            node.setAlpha(alpha);
            return true;
        }
        return false;
    }

    public static boolean setAlpha(View view, float alpha) {
        if (view != null) {
            view.setAlpha(alpha);
            return true;
        }
        return false;
    }

    public static boolean setRotation(View view, float rotation) {
        if (view != null) {
            view.setRotation(rotation);
            return true;
        }
        return false;
    }

    public static boolean setScaleX(View view, float scaleX) {
        if (view != null) {
            view.setScaleX(scaleX);
            return true;
        }
        return false;
    }

    public static boolean setScaleY(View view, float scaleY) {
        if (view != null) {
            view.setScaleY(scaleY);
            return true;
        }
        return false;
    }

    public static boolean setTranslationX(RenderNode node, float tx) {
        if (node != null) {
            node.setTranslationX(tx);
            return true;
        }
        return false;
    }

    public static boolean setTranslationX(View view, float tx) {
        if (view != null) {
            view.setTranslationX(tx);
            return true;
        }
        return false;
    }

    public static boolean setTranslationY(RenderNode node, float ty) {
        if (node != null) {
            node.setTranslationY(ty);
            return true;
        }
        return false;
    }

    public static boolean setTranslationY(View view, float ty) {
        if (view != null) {
            view.setTranslationY(ty);
            return true;
        }
        return false;
    }
}
