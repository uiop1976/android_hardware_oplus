/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.util;

public class StatsEvent {
    public StatsEvent(android.util.StatsEvent event) {}

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public static class Builder {
        public Builder(android.util.StatsEvent.Builder builder) {}

        public StatsEvent build() {
            return new StatsEvent(null);
        }

        public Builder setAtomId(int atomId) {
            return this;
        }

        public Builder usePooledBuffer() {
            return this;
        }

        public Builder writeBoolean(boolean val) {
            return this;
        }

        public Builder writeInt(int val) {
            return this;
        }

        public Builder writeLong(long val) {
            return this;
        }
    }
}
