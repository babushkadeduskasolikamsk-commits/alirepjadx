package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import android.support.v4.media.AbstractC0272a;
import androidx.collection.C1377a;
import com.google.common.base.AbstractC11267o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.g9 */
/* loaded from: classes5.dex */
public final class C9322g9 implements InterfaceC9422m8 {

    /* renamed from: f */
    public static final Map f29065f = new C1377a();

    /* renamed from: a */
    public final SharedPreferences f29066a;

    /* renamed from: b */
    public SharedPreferences.OnSharedPreferenceChangeListener f29067b;

    /* renamed from: d */
    public volatile Map f29069d;

    /* renamed from: c */
    public final Object f29068c = new Object();

    /* renamed from: e */
    public final List f29070e = new ArrayList();

    public C9322g9(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f29066a = sharedPreferences;
    }

    /* renamed from: b */
    public static C9322g9 m34955b(Context context, String str, Runnable runnable) {
        final C9322g9 c9322g9;
        SharedPreferences sharedPreferencesM35039a;
        if (AbstractC9287e8.m34887a() && !str.startsWith("direct_boot:") && !AbstractC9287e8.m34889c(context)) {
            return null;
        }
        synchronized (C9322g9.class) {
            Map map = f29065f;
            c9322g9 = (C9322g9) map.get(str);
            if (c9322g9 == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (AbstractC9287e8.m34887a()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        sharedPreferencesM35039a = AbstractC9364j1.m35039a(context, str.substring(12), 0, AbstractC9297f1.f29034a);
                    } else {
                        sharedPreferencesM35039a = AbstractC9364j1.m35039a(context, str, 0, AbstractC9297f1.f29034a);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    c9322g9 = new C9322g9(sharedPreferencesM35039a, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.f9
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            this.f29046a.m34958d(sharedPreferences, str2);
                        }
                    };
                    c9322g9.f29067b = onSharedPreferenceChangeListener;
                    c9322g9.f29066a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, c9322g9);
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th2;
                }
            }
        }
        return c9322g9;
    }

    /* renamed from: c */
    public static synchronized void m34956c() {
        try {
            Map map = f29065f;
            for (C9322g9 c9322g9 : map.values()) {
                c9322g9.f29066a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) AbstractC11267o.m40615p(c9322g9.f29067b));
            }
            map.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9422m8
    /* renamed from: a */
    public final Object mo34957a(String str) {
        Map<String, ?> map = this.f29069d;
        if (map == null) {
            synchronized (this.f29068c) {
                try {
                    map = this.f29069d;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f29066a.getAll();
                            this.f29069d = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    }
                } finally {
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: d */
    public final /* synthetic */ void m34958d(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f29068c) {
            this.f29069d = null;
            AbstractC9288e9.m34892c();
        }
        synchronized (this) {
            try {
                Iterator it = this.f29070e.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
