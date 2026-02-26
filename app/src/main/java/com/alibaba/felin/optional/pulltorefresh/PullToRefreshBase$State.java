package com.alibaba.felin.optional.pulltorefresh;

/* loaded from: classes4.dex */
public enum PullToRefreshBase$State {
    RESET(0),
    PULL_TO_REFRESH(1),
    RELEASE_TO_REFRESH(2),
    REFRESHING(8),
    MANUAL_REFRESHING(9),
    OVERSCROLLING(16);

    private int mIntValue;

    PullToRefreshBase$State(int i11) {
        this.mIntValue = i11;
    }

    public static PullToRefreshBase$State mapIntToValue(int i11) {
        for (PullToRefreshBase$State pullToRefreshBase$State : values()) {
            if (i11 == pullToRefreshBase$State.getIntValue()) {
                return pullToRefreshBase$State;
            }
        }
        return RESET;
    }

    public int getIntValue() {
        return this.mIntValue;
    }
}
