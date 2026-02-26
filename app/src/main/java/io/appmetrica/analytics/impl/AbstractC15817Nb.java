package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;

/* renamed from: io.appmetrica.analytics.impl.Nb */
/* loaded from: classes6.dex */
public abstract class AbstractC15817Nb {

    /* renamed from: c */
    public static volatile String f46583c = "";

    /* renamed from: a */
    public final String f46584a;

    /* renamed from: b */
    public volatile boolean f46585b = false;

    public AbstractC15817Nb(String str) {
        this.f46584a = "[" + AbstractC16391kn.m55068a(str) + "] ";
    }

    @NonNull
    /* renamed from: a */
    public final String m54079a() {
        return StringUtils.ifIsNullToDef(f46583c, "") + StringUtils.ifIsNullToDef(this.f46584a, "");
    }

    /* renamed from: b */
    public final boolean m54089b() {
        return this.f46585b;
    }

    /* renamed from: c */
    public final void m54090c(String str) {
        m54080a(5, str);
    }

    /* renamed from: b */
    public final void m54087b(String str) {
        m54080a(4, str);
    }

    /* renamed from: c */
    public final void m54091c(String str, Object... objArr) {
        m54081a(5, str, objArr);
    }

    /* renamed from: b */
    public final void m54088b(String str, Object... objArr) {
        m54081a(4, str, objArr);
    }

    /* renamed from: a */
    public static void m54078a(Context context) {
        f46583c = "[" + context.getPackageName() + "] : ";
    }

    /* renamed from: a */
    public final void m54086a(boolean z11) {
        this.f46585b = z11;
    }

    /* renamed from: a */
    public final void m54082a(String str) {
        m54080a(6, str);
    }

    /* renamed from: a */
    public final void m54083a(String str, Object... objArr) {
        m54081a(6, str, objArr);
    }

    /* renamed from: a */
    public final void m54080a(int i11, String str) {
        if (this.f46585b) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m54079a());
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            Log.println(i11, "AppMetrica", sb2.toString());
        }
    }

    /* renamed from: a */
    public final void m54081a(int i11, String str, Object... objArr) {
        if (this.f46585b) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m54079a());
            if (str == null) {
                str = "";
            }
            sb2.append(String.format(Locale.US, str, objArr));
            Log.println(i11, "AppMetrica", sb2.toString());
        }
    }

    /* renamed from: a */
    public final void m54085a(Throwable th2, String str, Object... objArr) {
        if (this.f46585b) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m54079a());
            if (str == null) {
                str = "";
            }
            sb2.append(String.format(Locale.US, str, objArr));
            sb2.append("\n");
            sb2.append(Log.getStackTraceString(th2));
            Log.println(6, "AppMetrica", sb2.toString());
        }
    }

    /* renamed from: a */
    public final void m54084a(Throwable th2, String str) {
        if (this.f46585b) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m54079a());
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            sb2.append("\n");
            sb2.append(Log.getStackTraceString(th2));
            Log.println(6, "AppMetrica", sb2.toString());
        }
    }
}
