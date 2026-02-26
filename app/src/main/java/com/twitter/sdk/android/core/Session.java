package com.twitter.sdk.android.core;

import com.google.gson.annotations.SerializedName;
import com.twitter.sdk.android.core.AuthToken;

/* loaded from: classes5.dex */
public class Session<T extends AuthToken> {

    @SerializedName("auth_token")
    private final T authToken;

    /* renamed from: id */
    @SerializedName("id")
    private final long f38590id;

    public Session(T t11, long j11) {
        if (t11 == null) {
            throw new IllegalArgumentException("AuthToken must not be null.");
        }
        this.authToken = t11;
        this.f38590id = j11;
    }

    /* renamed from: a */
    public AuthToken m46650a() {
        return this.authToken;
    }

    /* renamed from: b */
    public long m46651b() {
        return this.f38590id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Session session = (Session) obj;
            if (this.f38590id != session.f38590id) {
                return false;
            }
            T t11 = this.authToken;
            T t12 = session.authToken;
            if (t11 != null) {
                return t11.equals(t12);
            }
            if (t12 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t11 = this.authToken;
        int iHashCode = t11 != null ? t11.hashCode() : 0;
        long j11 = this.f38590id;
        return (iHashCode * 31) + ((int) (j11 ^ (j11 >>> 32)));
    }
}
