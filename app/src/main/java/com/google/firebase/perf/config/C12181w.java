package com.google.firebase.perf.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.C12096f;
import com.google.firebase.perf.util.C12202e;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import w40.C22673a;

/* renamed from: com.google.firebase.perf.config.w */
/* loaded from: classes.dex */
public class C12181w {

    /* renamed from: c */
    public static final C22673a f36637c = C22673a.m72213e();

    /* renamed from: d */
    public static C12181w f36638d;

    /* renamed from: a */
    public volatile SharedPreferences f36639a;

    /* renamed from: b */
    public final ExecutorService f36640b;

    public C12181w(ExecutorService executorService) {
        this.f36640b = executorService;
    }

    /* renamed from: a */
    public static /* synthetic */ void m43774a(C12181w c12181w, Context context) {
        if (c12181w.f36639a != null || context == null) {
            return;
        }
        c12181w.f36639a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    /* renamed from: e */
    public static synchronized C12181w m43775e() {
        try {
            if (f36638d == null) {
                f36638d = new C12181w(Executors.newSingleThreadExecutor());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36638d;
    }

    /* renamed from: b */
    public C12202e m43776b(String str) {
        if (str == null) {
            f36637c.m72214a("Key is null when getting boolean value on device cache.");
            return C12202e.m43877a();
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return C12202e.m43877a();
            }
        }
        if (!this.f36639a.contains(str)) {
            return C12202e.m43877a();
        }
        try {
            return C12202e.m43879e(Boolean.valueOf(this.f36639a.getBoolean(str, false)));
        } catch (ClassCastException e11) {
            f36637c.m72215b("Key %s from sharedPreferences has type other than long: %s", str, e11.getMessage());
            return C12202e.m43877a();
        }
    }

    /* renamed from: c */
    public C12202e m43777c(String str) {
        if (str == null) {
            f36637c.m72214a("Key is null when getting double value on device cache.");
            return C12202e.m43877a();
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return C12202e.m43877a();
            }
        }
        if (!this.f36639a.contains(str)) {
            return C12202e.m43877a();
        }
        try {
            try {
                return C12202e.m43879e(Double.valueOf(Double.longBitsToDouble(this.f36639a.getLong(str, 0L))));
            } catch (ClassCastException e11) {
                f36637c.m72215b("Key %s from sharedPreferences has type other than double: %s", str, e11.getMessage());
                return C12202e.m43877a();
            }
        } catch (ClassCastException unused) {
            return C12202e.m43879e(Double.valueOf(Float.valueOf(this.f36639a.getFloat(str, 0.0f)).doubleValue()));
        }
    }

    /* renamed from: d */
    public final Context m43778d() {
        try {
            C12096f.m43488m();
            return C12096f.m43488m().m43498l();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public C12202e m43779f(String str) {
        if (str == null) {
            f36637c.m72214a("Key is null when getting long value on device cache.");
            return C12202e.m43877a();
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return C12202e.m43877a();
            }
        }
        if (!this.f36639a.contains(str)) {
            return C12202e.m43877a();
        }
        try {
            return C12202e.m43879e(Long.valueOf(this.f36639a.getLong(str, 0L)));
        } catch (ClassCastException e11) {
            f36637c.m72215b("Key %s from sharedPreferences has type other than long: %s", str, e11.getMessage());
            return C12202e.m43877a();
        }
    }

    /* renamed from: g */
    public C12202e m43780g(String str) {
        if (str == null) {
            f36637c.m72214a("Key is null when getting String value on device cache.");
            return C12202e.m43877a();
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return C12202e.m43877a();
            }
        }
        if (!this.f36639a.contains(str)) {
            return C12202e.m43877a();
        }
        try {
            return C12202e.m43879e(this.f36639a.getString(str, ""));
        } catch (ClassCastException e11) {
            f36637c.m72215b("Key %s from sharedPreferences has type other than String: %s", str, e11.getMessage());
            return C12202e.m43877a();
        }
    }

    /* renamed from: h */
    public synchronized void m43781h(final Context context) {
        if (this.f36639a == null && context != null) {
            this.f36640b.execute(new Runnable() { // from class: com.google.firebase.perf.config.v
                @Override // java.lang.Runnable
                public final void run() {
                    C12181w.m43774a(this.f36635a, context);
                }
            });
        }
    }

    /* renamed from: i */
    public boolean m43782i(String str, double d11) {
        if (str == null) {
            f36637c.m72214a("Key is null when setting double value on device cache.");
            return false;
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return false;
            }
        }
        this.f36639a.edit().putLong(str, Double.doubleToRawLongBits(d11)).apply();
        return true;
    }

    /* renamed from: j */
    public boolean m43783j(String str, long j11) {
        if (str == null) {
            f36637c.m72214a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return false;
            }
        }
        this.f36639a.edit().putLong(str, j11).apply();
        return true;
    }

    /* renamed from: k */
    public boolean m43784k(String str, String str2) {
        if (str == null) {
            f36637c.m72214a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.f36639a.edit().remove(str).apply();
            return true;
        }
        this.f36639a.edit().putString(str, str2).apply();
        return true;
    }

    /* renamed from: l */
    public boolean m43785l(String str, boolean z11) {
        if (str == null) {
            f36637c.m72214a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.f36639a == null) {
            m43781h(m43778d());
            if (this.f36639a == null) {
                return false;
            }
        }
        this.f36639a.edit().putBoolean(str, z11).apply();
        return true;
    }
}
