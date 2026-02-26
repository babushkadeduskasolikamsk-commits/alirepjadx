package com.twitter.sdk.android.core.internal.oauth;

import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import java.util.Map;

/* renamed from: com.twitter.sdk.android.core.internal.oauth.a */
/* loaded from: classes5.dex */
public class C13037a {
    /* renamed from: a */
    public String m46752a(TwitterAuthConfig twitterAuthConfig, TwitterAuthToken twitterAuthToken, String str, String str2, String str3, Map map) {
        return m46753b(twitterAuthConfig, twitterAuthToken, str, str2, str3, map).m46758e();
    }

    /* renamed from: b */
    public C13038b m46753b(TwitterAuthConfig twitterAuthConfig, TwitterAuthToken twitterAuthToken, String str, String str2, String str3, Map map) {
        return new C13038b(twitterAuthConfig, twitterAuthToken, str, str2, str3, map);
    }
}
