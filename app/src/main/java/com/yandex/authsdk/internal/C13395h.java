package com.yandex.authsdk.internal;

import com.yandex.authsdk.YandexAuthLoginOptions;
import com.yandex.authsdk.YandexAuthOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.authsdk.internal.h */
/* loaded from: classes5.dex */
public final class C13395h {

    /* renamed from: a */
    public final YandexAuthOptions f40090a;

    /* renamed from: b */
    public final YandexAuthLoginOptions f40091b;

    public C13395h(YandexAuthOptions options, YandexAuthLoginOptions loginOptions) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(loginOptions, "loginOptions");
        this.f40090a = options;
        this.f40091b = loginOptions;
    }

    /* renamed from: a */
    public final YandexAuthLoginOptions m47854a() {
        return this.f40091b;
    }

    /* renamed from: b */
    public final YandexAuthOptions m47855b() {
        return this.f40090a;
    }
}
