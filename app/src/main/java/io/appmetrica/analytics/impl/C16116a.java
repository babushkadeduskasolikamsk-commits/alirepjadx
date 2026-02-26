package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.a */
/* loaded from: classes6.dex */
public final class C16116a {

    /* renamed from: a */
    public final Context f47267a;

    public C16116a(Context context) {
        this.f47267a = context;
    }

    /* renamed from: a */
    public final byte[] m54542a() {
        try {
            return AbstractC15628Fi.m53809a(new StringBuilder(this.f47267a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    /* renamed from: b */
    public final byte[] m54543b() {
        try {
            return AbstractC15628Fi.m53809a(this.f47267a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
