/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

public class OplusRenderNodeAnimator {
    public OplusRenderNodeAnimator() {}

    public static void animateToFinalPosition(Animator animator, float finalPos) {
        if (animator != null) {
            animator.end();
        }
    }

    public static Animator createRtAnimator(IRtAnimationTarget target, View view) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }
}
