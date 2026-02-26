package com.yandex.authsdk.internal;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthOptions;
import com.yandex.authsdk.YandexAuthToken;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;

/* renamed from: com.yandex.authsdk.internal.b */
/* loaded from: classes5.dex */
public final class C13389b {

    /* renamed from: a */
    public final C13393f f40071a;

    /* renamed from: b */
    public final Function0 f40072b;

    /* renamed from: c */
    public final C13394g f40073c;

    public C13389b(C13393f preferencesHelper, Function0 stateGenerator, C13394g urlCreator) {
        Intrinsics.checkNotNullParameter(preferencesHelper, "preferencesHelper");
        Intrinsics.checkNotNullParameter(stateGenerator, "stateGenerator");
        Intrinsics.checkNotNullParameter(urlCreator, "urlCreator");
        this.f40071a = preferencesHelper;
        this.f40072b = stateGenerator;
        this.f40073c = urlCreator;
    }

    /* renamed from: a */
    public final String m47831a(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object objM47825e = AbstractC13388a.m47825e(intent, "com.yandex.authsdk.EXTRA_OPTIONS", YandexAuthOptions.class);
        Intrinsics.checkNotNull(objM47825e);
        String str = (String) this.f40072b.invoke();
        m47835e(str);
        return this.f40073c.m47853d((YandexAuthOptions) objM47825e, str);
    }

    /* renamed from: b */
    public final boolean m47832b(YandexAuthOptions options, String url) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.startsWith$default(url, this.f40073c.m47851b(options), false, 2, (Object) null);
    }

    /* renamed from: c */
    public final Intent m47833c(Uri data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strM47834d = m47834d();
        Uri uri = Uri.parse("dummy://dummy?" + data.getFragment());
        Intent intent = new Intent();
        String queryParameter = uri.getQueryParameter("state");
        if (TextUtils.isEmpty(queryParameter) || !Intrinsics.areEqual(queryParameter, strM47834d)) {
            intent.putExtra("com.yandex.authsdk.EXTRA_ERROR", new YandexAuthException(YandexAuthException.SECURITY_ERROR));
            return intent;
        }
        String queryParameter2 = uri.getQueryParameter("error");
        if (queryParameter2 != null) {
            intent.putExtra("com.yandex.authsdk.EXTRA_ERROR", new YandexAuthException(queryParameter2));
            return intent;
        }
        String queryParameter3 = uri.getQueryParameter(InsAccessToken.ACCESS_TOKEN);
        String queryParameter4 = uri.getQueryParameter(InsAccessToken.EXPIRES_IN);
        long j11 = queryParameter4 != null ? Long.parseLong(queryParameter4) : LongCompanionObject.MAX_VALUE;
        if (queryParameter3 != null) {
            intent.putExtra("com.yandex.authsdk.EXTRA_TOKEN", new YandexAuthToken(queryParameter3, j11));
        }
        return intent;
    }

    /* renamed from: d */
    public final String m47834d() {
        return this.f40071a.m47848a();
    }

    /* renamed from: e */
    public final void m47835e(String str) {
        this.f40071a.m47849b(str);
    }
}
