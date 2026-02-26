package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.Sb */
/* loaded from: classes6.dex */
public final class C15936Sb implements InterfaceC16059Xe {

    /* renamed from: a */
    public volatile String f46850a;

    /* renamed from: a */
    public static String m54228a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    /* renamed from: b */
    public final String m54230b() {
        try {
            FutureTask futureTask = new FutureTask(new CallableC15912Rb(this));
            C16472o4 c16472o4 = C16647v4.m55487h().f48748c;
            if (c16472o4.f48260e == null) {
                synchronized (c16472o4) {
                    try {
                        if (c16472o4.f48260e == null) {
                            c16472o4.f48256a.getClass();
                            c16472o4.f48260e = new Handler(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            c16472o4.f48260e.post(futureTask);
            return (String) futureTask.get(5L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final String m54231c() {
        if (this.f46850a != null) {
            return this.f46850a;
        }
        synchronized (this) {
            try {
                if (this.f46850a == null) {
                    this.f46850a = m54228a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f46850a;
    }

    /* renamed from: d */
    public final boolean m54232d() {
        try {
            if (TextUtils.isEmpty(m54231c())) {
                return false;
            }
            return !m54231c().contains(StringUtils.PROCESS_POSTFIX_DELIMITER);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m54229a(@NonNull String str) {
        try {
            if (!TextUtils.isEmpty(m54231c())) {
                if (m54231c().endsWith(StringUtils.PROCESS_POSTFIX_DELIMITER + str)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
