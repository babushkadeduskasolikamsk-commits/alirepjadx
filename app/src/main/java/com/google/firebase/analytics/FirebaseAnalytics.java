package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import com.google.android.gms.internal.measurement.C9502r3;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.measurement.internal.InterfaceC10596oa;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.C12101a;
import d00.AbstractC13910m;
import i10.AbstractC15274l;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import o30.C19561a;
import o30.C19563c;
import o30.CallableC19562b;

/* loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* renamed from: c */
    public static volatile FirebaseAnalytics f36049c;

    /* renamed from: a */
    public final C9502r3 f36050a;

    /* renamed from: b */
    public ExecutorService f36051b;

    /* loaded from: classes5.dex */
    public enum ConsentStatus {
        GRANTED,
        DENIED
    }

    /* loaded from: classes5.dex */
    public enum ConsentType {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(C9502r3 c9502r3) {
        AbstractC13910m.m49335l(c9502r3);
        this.f36050a = c9502r3;
    }

    @NonNull
    @RequiresPermission
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f36049c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f36049c == null) {
                        f36049c = new FirebaseAnalytics(C9502r3.m35478p(context, null));
                    }
                } finally {
                }
            }
        }
        return f36049c;
    }

    @Nullable
    @Keep
    public static InterfaceC10596oa getScionFrontendApiImplementation(Context context, @Nullable Bundle bundle) {
        C9502r3 c9502r3M35478p = C9502r3.m35478p(context, bundle);
        if (c9502r3M35478p == null) {
            return null;
        }
        return new C19563c(c9502r3M35478p);
    }

    /* renamed from: a */
    public Task m42949a() {
        try {
            return AbstractC15274l.m53184c(m42952d(), new CallableC19562b(this));
        } catch (RuntimeException e11) {
            this.f36050a.m35488d(5, "Failed to schedule task for getAppInstanceId", null, null, null);
            return AbstractC15274l.m53185d(e11);
        }
    }

    /* renamed from: b */
    public void m42950b(String str, String str2) {
        this.f36050a.m35505v(null, str, str2, false);
    }

    /* renamed from: c */
    public final /* synthetic */ C9502r3 m42951c() {
        return this.f36050a;
    }

    /* renamed from: d */
    public final ExecutorService m42952d() throws Throwable {
        FirebaseAnalytics firebaseAnalytics;
        synchronized (FirebaseAnalytics.class) {
            try {
                try {
                    if (this.f36051b == null) {
                        firebaseAnalytics = this;
                        firebaseAnalytics.f36051b = new C19561a(firebaseAnalytics, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                    } else {
                        firebaseAnalytics = this;
                    }
                    return firebaseAnalytics.f36051b;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) AbstractC15274l.m53183b(C12101a.m43526p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e11) {
            throw new IllegalStateException(e11);
        } catch (ExecutionException e12) {
            throw new IllegalStateException(e12.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @MainThread
    @Deprecated
    public void setCurrentScreen(@NonNull Activity activity, @Nullable @Size String str, @Nullable @Size String str2) {
        this.f36050a.m35509z(zzdf.m36251i(activity), str, str2);
    }
}
