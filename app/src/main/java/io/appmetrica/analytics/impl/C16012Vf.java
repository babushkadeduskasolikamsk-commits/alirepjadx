package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.Vf */
/* loaded from: classes6.dex */
public final class C16012Vf {

    /* renamed from: a */
    public final Context f46972a;

    /* renamed from: b */
    public final SafePackageManager f46973b;

    /* renamed from: c */
    public final InterfaceC15744Ka f46974c;

    /* renamed from: d */
    public final C16480oc f46975d;

    /* renamed from: e */
    public final long f46976e;

    /* renamed from: f */
    public final String f46977f;

    /* renamed from: g */
    public final String f46978g;

    public C16012Vf(Context context, SafePackageManager safePackageManager, InterfaceC15744Ka interfaceC15744Ka) {
        this.f46972a = context;
        this.f46973b = safePackageManager;
        this.f46974c = interfaceC15744Ka;
        C16480oc c16480oc = new C16480oc(0);
        c16480oc.m55209a(EnumC15773Lf.f46457d, 1);
        c16480oc.m55209a(EnumC15773Lf.f46456c, 2);
        this.f46975d = c16480oc;
        this.f46976e = TimeUnit.DAYS.toSeconds(1L);
        this.f46977f = "com.android.vending";
        this.f46978g = "com.huawei.appmarket";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C15797Mf m54351a(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16012Vf.m54351a(java.util.List):io.appmetrica.analytics.impl.Mf");
    }

    public /* synthetic */ C16012Vf(Context context) {
        this(context, new SafePackageManager(), AbstractC16494p1.m55214a());
    }
}
