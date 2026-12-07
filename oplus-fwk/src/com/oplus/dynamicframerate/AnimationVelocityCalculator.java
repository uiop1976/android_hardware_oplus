/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.dynamicframerate;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.Animation;
import android.view.animation.Transformation;

public class AnimationVelocityCalculator {
    public AnimationVelocityCalculator(ValueAnimator animator) {}

    public AnimationVelocityCalculator(Animation animation) {}

    public float calculator(int type, ValueAnimator animator) {
        return 0.0f;
    }

    public float calculator(Rect rect, Transformation transformation) {
        return 0.0f;
    }
}
