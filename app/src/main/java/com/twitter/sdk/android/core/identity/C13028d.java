package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import android.content.Intent;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.TwitterAuthConfig;

/* renamed from: com.twitter.sdk.android.core.identity.d */
/* loaded from: classes5.dex */
public class C13028d extends AbstractC13025a {
    public C13028d(TwitterAuthConfig twitterAuthConfig, AbstractC13014a abstractC13014a, int i11) {
        super(twitterAuthConfig, abstractC13014a, i11);
    }

    @Override // com.twitter.sdk.android.core.identity.AbstractC13025a
    /* renamed from: a */
    public boolean mo46695a(Activity activity) {
        activity.startActivityForResult(m46718e(activity), this.f38621a);
        return true;
    }

    /* renamed from: e */
    public Intent m46718e(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) OAuthActivity.class);
        intent.putExtra("auth_config", m46696b());
        return intent;
    }
}
