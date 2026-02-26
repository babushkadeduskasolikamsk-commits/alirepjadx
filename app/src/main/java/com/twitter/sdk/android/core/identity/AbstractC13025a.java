package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import android.content.Intent;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.C13049n;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterSession;

/* renamed from: com.twitter.sdk.android.core.identity.a */
/* loaded from: classes5.dex */
public abstract class AbstractC13025a {

    /* renamed from: a */
    public final int f38621a;

    /* renamed from: b */
    public final TwitterAuthConfig f38622b;

    /* renamed from: c */
    public final AbstractC13014a f38623c;

    public AbstractC13025a(TwitterAuthConfig twitterAuthConfig, AbstractC13014a abstractC13014a, int i11) {
        this.f38622b = twitterAuthConfig;
        this.f38623c = abstractC13014a;
        this.f38621a = i11;
    }

    /* renamed from: a */
    public abstract boolean mo46695a(Activity activity);

    /* renamed from: b */
    public TwitterAuthConfig m46696b() {
        return this.f38622b;
    }

    /* renamed from: c */
    public AbstractC13014a m46697c() {
        return this.f38623c;
    }

    /* renamed from: d */
    public boolean m46698d(int i11, int i12, Intent intent) {
        if (this.f38621a != i11) {
            return false;
        }
        AbstractC13014a abstractC13014aM46697c = m46697c();
        if (abstractC13014aM46697c == null) {
            return true;
        }
        if (i12 == -1) {
            String stringExtra = intent.getStringExtra("tk");
            String stringExtra2 = intent.getStringExtra("ts");
            String stringExtra3 = intent.getStringExtra("screen_name");
            abstractC13014aM46697c.mo18895d(new C13049n(new TwitterSession(new TwitterAuthToken(stringExtra, stringExtra2), intent.getLongExtra(InsAccessToken.USER_ID, 0L), stringExtra3), null));
            return true;
        }
        if (intent == null || !intent.hasExtra("auth_error")) {
            abstractC13014aM46697c.mo18894c(new TwitterAuthException("Authorize failed."));
            return true;
        }
        abstractC13014aM46697c.mo18894c((TwitterAuthException) intent.getSerializableExtra("auth_error"));
        return true;
    }
}
