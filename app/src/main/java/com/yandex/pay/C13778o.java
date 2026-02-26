package com.yandex.pay;

import android.content.Context;
import android.os.Build;
import h80.C15062a;
import kotlin.jvm.internal.Intrinsics;
import l80.C18891d;

/* renamed from: com.yandex.pay.o */
/* loaded from: classes3.dex */
public final class C13778o {

    /* renamed from: a */
    public static final C13778o f41077a = new C13778o();

    /* renamed from: b */
    public static Locale f41078b = Locale.SYSTEM;

    /* renamed from: c */
    public static YPayThemeColorScheme f41079c = YPayThemeColorScheme.SYSTEM;

    /* renamed from: d */
    public static final PaymentSessionKey f41080d = new PaymentSessionKey("YandexPaySessionKey");

    /* renamed from: a */
    public final Locale m48992a() {
        return f41078b;
    }

    /* renamed from: b */
    public final YPayThemeColorScheme m48993b() {
        return f41079c;
    }

    /* renamed from: c */
    public final InterfaceC13752i m48994c(Context context, C13779p config, PaymentSessionKey sessionKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        m48995d(context);
        return C15062a.m52611c(C18891d.f55141a.m60740b(context).mo60725b(), sessionKey, config, null, 4, null);
    }

    /* renamed from: d */
    public final void m48995d(Context context) {
        C18891d.f55141a.m60740b(context).mo60724a().m64439a();
    }

    /* renamed from: e */
    public final boolean m48996e() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
