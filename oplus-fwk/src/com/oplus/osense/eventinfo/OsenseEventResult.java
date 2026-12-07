/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.osense.eventinfo;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public class OsenseEventResult implements Parcelable {
    private int mEventType;
    private int mEventStateType;
    private Bundle mExtraData;

    public OsenseEventResult(int eventType, int eventStateType, Bundle extraData) {
        mEventType = eventType;
        mEventStateType = eventStateType;
        mExtraData = extraData;
    }

    public OsenseEventResult(Parcel in) {
        mEventType = in.readInt();
        mEventStateType = in.readInt();
        mExtraData = in.readBundle(getClass().getClassLoader());
    }

    public int getEventStateType() {
        return mEventStateType;
    }

    public int getEventType() {
        return mEventType;
    }

    public Bundle getExtraData() {
        return mExtraData;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(mEventType);
        dest.writeInt(mEventStateType);
        dest.writeBundle(mExtraData);
    }

    public static final Creator<OsenseEventResult> CREATOR = new Creator<OsenseEventResult>() {
        @Override
        public OsenseEventResult createFromParcel(Parcel in) {
            return new OsenseEventResult(in);
        }

        @Override
        public OsenseEventResult[] newArray(int size) {
            return new OsenseEventResult[size];
        }
    };
}
