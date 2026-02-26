package com.yandex.authsdk.internal;

import android.util.Log;
import com.yandex.authsdk.YandexAuthOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.authsdk.internal.d */
/* loaded from: classes5.dex */
public final class C13391d {

    /* renamed from: a */
    public static final C13391d f40075a = new C13391d();

    /* renamed from: a */
    public final void m47837a(YandexAuthOptions options, String tag, String message) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        options.getIsLoggingEnabled();
    }

    /* renamed from: b */
    public final void m47838b(YandexAuthOptions options, String tag, String message, Throwable e11) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(e11, "e");
        if (options.getIsLoggingEnabled()) {
            Log.e(tag, message, e11);
        }
    }
}
