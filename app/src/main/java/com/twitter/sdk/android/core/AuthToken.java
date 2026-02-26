package com.twitter.sdk.android.core;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public abstract class AuthToken {

    @SerializedName("created_at")
    protected final long createdAt;

    public AuthToken() {
        this(System.currentTimeMillis());
    }

    public AuthToken(long j11) {
        this.createdAt = j11;
    }
}
