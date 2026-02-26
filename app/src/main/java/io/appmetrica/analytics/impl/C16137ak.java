package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.ak */
/* loaded from: classes6.dex */
public final class C16137ak {

    /* renamed from: d */
    public static final String f47331d = "SESSION_SLEEP_START";

    /* renamed from: e */
    public static final String f47332e = "SESSION_LAST_EVENT_OFFSET";

    /* renamed from: f */
    public static final String f47333f = "SESSION_ID";

    /* renamed from: g */
    public static final String f47334g = "SESSION_COUNTER_ID";

    /* renamed from: h */
    public static final String f47335h = "SESSION_INIT_TIME";

    /* renamed from: i */
    public static final String f47336i = "SESSION_IS_ALIVE_REPORT_NEEDED";

    /* renamed from: a */
    public final String f47337a;

    /* renamed from: b */
    @NonNull
    protected final C16582se f47338b;

    /* renamed from: c */
    public C16031Wa f47339c;

    public C16137ak(@NonNull C16582se c16582se, @NonNull String str) {
        this.f47338b = c16582se;
        this.f47337a = str;
        C16031Wa c16031Wa = new C16031Wa();
        try {
            String strM55388h = c16582se.m55388h(str);
            if (!TextUtils.isEmpty(strM55388h)) {
                c16031Wa = new C16031Wa(strM55388h);
            }
        } catch (Throwable unused) {
        }
        this.f47339c = c16031Wa;
    }

    /* renamed from: a */
    public final C16137ak m54584a(long j11) {
        m54587a(f47335h, Long.valueOf(j11));
        return this;
    }

    /* renamed from: b */
    public final C16137ak m54588b(long j11) {
        m54587a(f47332e, Long.valueOf(j11));
        return this;
    }

    @Nullable
    /* renamed from: c */
    public final Long m54591c() {
        return this.f47339c.m54383a(f47335h);
    }

    /* renamed from: d */
    public final C16137ak m54592d(long j11) {
        m54587a(f47333f, Long.valueOf(j11));
        return this;
    }

    @Nullable
    /* renamed from: e */
    public final Long m54595e() {
        return this.f47339c.m54383a(f47334g);
    }

    @Nullable
    /* renamed from: f */
    public final Long m54596f() {
        return this.f47339c.m54383a(f47333f);
    }

    @Nullable
    /* renamed from: g */
    public final Long m54597g() {
        return this.f47339c.m54383a(f47331d);
    }

    /* renamed from: h */
    public final boolean m54598h() {
        return this.f47339c.length() > 0;
    }

    @Nullable
    /* renamed from: i */
    public final Boolean m54599i() {
        C16031Wa c16031Wa = this.f47339c;
        c16031Wa.getClass();
        try {
            return Boolean.valueOf(c16031Wa.getBoolean(f47336i));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final C16137ak m54585a(boolean z11) {
        m54587a(f47336i, Boolean.valueOf(z11));
        return this;
    }

    /* renamed from: b */
    public final void m54589b() {
        this.f47338b.m55383e(this.f47337a, this.f47339c.toString());
        this.f47338b.m55441b();
    }

    /* renamed from: c */
    public final C16137ak m54590c(long j11) {
        m54587a(f47334g, Long.valueOf(j11));
        return this;
    }

    @Nullable
    /* renamed from: d */
    public final Long m54593d() {
        return this.f47339c.m54383a(f47332e);
    }

    /* renamed from: e */
    public final C16137ak m54594e(long j11) {
        m54587a(f47331d, Long.valueOf(j11));
        return this;
    }

    /* renamed from: a */
    public final void m54587a(String str, Object obj) {
        try {
            this.f47339c.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m54586a() {
        this.f47339c = new C16031Wa();
        m54589b();
    }
}
