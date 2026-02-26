package com.twitter.sdk.android.core;

import android.text.TextUtils;
import c60.InterfaceC3620d;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class TwitterSession extends Session<TwitterAuthToken> {

    @SerializedName("user_name")
    private final String userName;

    /* renamed from: com.twitter.sdk.android.core.TwitterSession$a */
    public static class C13013a implements InterfaceC3620d {

        /* renamed from: a */
        public final Gson f38593a = new Gson();

        @Override // c60.InterfaceC3620d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TwitterSession mo15757a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return (TwitterSession) this.f38593a.m44585n(str, TwitterSession.class);
            } catch (Exception e11) {
                C13051p.m46776g().mo46667d("Twitter", e11.getMessage());
                return null;
            }
        }

        @Override // c60.InterfaceC3620d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo15758b(TwitterSession twitterSession) {
            if (twitterSession == null || twitterSession.m46650a() == null) {
                return "";
            }
            try {
                return this.f38593a.m44593w(twitterSession);
            } catch (Exception e11) {
                C13051p.m46776g().mo46667d("Twitter", e11.getMessage());
                return "";
            }
        }
    }

    public TwitterSession(TwitterAuthToken twitterAuthToken, long j11, String str) {
        super(twitterAuthToken, j11);
        this.userName = str;
    }

    @Override // com.twitter.sdk.android.core.Session
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        String str = this.userName;
        String str2 = ((TwitterSession) obj).userName;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // com.twitter.sdk.android.core.Session
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.userName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
