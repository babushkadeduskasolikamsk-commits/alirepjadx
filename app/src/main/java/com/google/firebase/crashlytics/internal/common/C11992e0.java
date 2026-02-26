package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.crashlytics.internal.concurrency.AbstractC12031b;
import i10.C15270j;
import t30.C21734g;

/* renamed from: com.google.firebase.crashlytics.internal.common.e0 */
/* loaded from: classes.dex */
public class C11992e0 {

    /* renamed from: a */
    public final SharedPreferences f36225a;

    /* renamed from: b */
    public final C12096f f36226b;

    /* renamed from: c */
    public final Object f36227c;

    /* renamed from: d */
    public C15270j f36228d;

    /* renamed from: e */
    public boolean f36229e;

    /* renamed from: f */
    public boolean f36230f;

    /* renamed from: g */
    public Boolean f36231g;

    /* renamed from: h */
    public final C15270j f36232h;

    public C11992e0(C12096f c12096f) {
        Object obj = new Object();
        this.f36227c = obj;
        this.f36228d = new C15270j();
        this.f36229e = false;
        this.f36230f = false;
        this.f36232h = new C15270j();
        Context contextM43498l = c12096f.m43498l();
        this.f36226b = c12096f;
        this.f36225a = CommonUtils.m43132q(contextM43498l);
        Boolean boolM43191b = m43191b();
        this.f36231g = boolM43191b == null ? m43190a(contextM43498l) : boolM43191b;
        synchronized (obj) {
            try {
                if (m43193d()) {
                    this.f36228d.m53171e(null);
                    this.f36229e = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public static Boolean m43188g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e11) {
            C21734g.m69545f().m69550e("Could not read data collection permission from manifest", e11);
            return null;
        }
    }

    /* renamed from: i */
    public static void m43189i(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    /* renamed from: a */
    public final Boolean m43190a(Context context) {
        Boolean boolM43188g = m43188g(context);
        if (boolM43188g == null) {
            this.f36230f = false;
            return null;
        }
        this.f36230f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolM43188g));
    }

    /* renamed from: b */
    public final Boolean m43191b() {
        if (!this.f36225a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f36230f = false;
        return Boolean.valueOf(this.f36225a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    /* renamed from: c */
    public void m43192c(boolean z11) {
        if (!z11) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f36232h.m53171e(null);
    }

    /* renamed from: d */
    public synchronized boolean m43193d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f36231g;
            zBooleanValue = bool != null ? bool.booleanValue() : m43194e();
            m43195f(zBooleanValue);
        } catch (Throwable th2) {
            throw th2;
        }
        return zBooleanValue;
    }

    /* renamed from: e */
    public final boolean m43194e() {
        try {
            return this.f36226b.m43503v();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public final void m43195f(boolean z11) {
        C21734g.m69545f().m69547b(String.format("Crashlytics automatic data collection %s by %s.", z11 ? "ENABLED" : "DISABLED", this.f36231g == null ? "global Firebase setting" : this.f36230f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    /* renamed from: h */
    public synchronized void m43196h(Boolean bool) {
        if (bool != null) {
            try {
                this.f36230f = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f36231g = bool != null ? bool : m43190a(this.f36226b.m43498l());
        m43189i(this.f36225a, bool);
        synchronized (this.f36227c) {
            try {
                if (m43193d()) {
                    if (!this.f36229e) {
                        this.f36228d.m53171e(null);
                        this.f36229e = true;
                    }
                } else if (this.f36229e) {
                    this.f36228d = new C15270j();
                    this.f36229e = false;
                }
            } finally {
            }
        }
    }

    /* renamed from: j */
    public Task m43197j() {
        Task taskM53167a;
        synchronized (this.f36227c) {
            taskM53167a = this.f36228d.m53167a();
        }
        return taskM53167a;
    }

    /* renamed from: k */
    public Task m43198k() {
        return AbstractC12031b.m43391b(this.f36232h.m53167a(), m43197j());
    }
}
