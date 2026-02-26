package com.twitter.sdk.android.core.internal.oauth;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class GuestAuthToken extends OAuth2Token {

    @SerializedName("guest_token")
    private final String guestToken;

    public GuestAuthToken(String str, String str2, String str3) {
        super(str, str2);
        this.guestToken = str3;
    }

    /* renamed from: c */
    public String m46731c() {
        return this.guestToken;
    }

    /* renamed from: d */
    public boolean m46732d() {
        return System.currentTimeMillis() >= this.createdAt + 10800000;
    }

    @Override // com.twitter.sdk.android.core.internal.oauth.OAuth2Token
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        String str = this.guestToken;
        String str2 = ((GuestAuthToken) obj).guestToken;
        return str == null ? str2 == null : str.equals(str2);
    }

    @Override // com.twitter.sdk.android.core.internal.oauth.OAuth2Token
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.guestToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public GuestAuthToken(String str, String str2, String str3, long j11) {
        super(str, str2, j11);
        this.guestToken = str3;
    }
}
