package com.adjust.sdk;

/* loaded from: classes.dex */
public enum TrackingState {
    OPTED_OUT(1);

    private int value;

    TrackingState(int i11) {
        this.value = i11;
    }

    public int getValue() {
        return this.value;
    }
}
