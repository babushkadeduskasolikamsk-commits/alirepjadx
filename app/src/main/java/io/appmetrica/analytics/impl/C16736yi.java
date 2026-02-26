package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.ref.WeakReference;

/* renamed from: io.appmetrica.analytics.impl.yi */
/* loaded from: classes6.dex */
public final class C16736yi implements InterfaceC16392l {

    /* renamed from: g */
    public static volatile C16736yi f48903g;

    /* renamed from: a */
    public final Context f48904a;

    /* renamed from: b */
    public ScreenInfo f48905b;

    /* renamed from: c */
    public WeakReference f48906c = new WeakReference(null);

    /* renamed from: d */
    public final C16557re f48907d;

    /* renamed from: e */
    public final C16711xi f48908e;

    /* renamed from: f */
    public boolean f48909f;

    public C16736yi(Context context, C16557re c16557re, C16711xi c16711xi) {
        this.f48904a = context;
        this.f48907d = c16557re;
        this.f48908e = c16711xi;
        this.f48905b = c16557re.m55349o();
        this.f48909f = c16557re.m55353s();
        C16647v4.m55487h().m55489a().m55096a(this);
    }

    @NonNull
    /* renamed from: a */
    public static C16736yi m55582a(@NonNull Context context) {
        if (f48903g == null) {
            synchronized (C16736yi.class) {
                try {
                    if (f48903g == null) {
                        f48903g = new C16736yi(context, new C16557re(C16099Z6.m54513a(context).m54515a()), new C16711xi());
                    }
                } finally {
                }
            }
        }
        return f48903g;
    }

    /* renamed from: b */
    public final void m55585b(Context context) {
        if (context != null) {
            this.f48908e.getClass();
            ScreenInfo screenInfoM55568a = C16711xi.m55568a(context);
            if (screenInfoM55568a == null || screenInfoM55568a.equals(this.f48905b)) {
                return;
            }
            this.f48905b = screenInfoM55568a;
            this.f48907d.m55318a(screenInfoM55568a);
        }
    }

    @Nullable
    @WorkerThread
    /* renamed from: a */
    public final synchronized ScreenInfo m55583a() {
        try {
            m55585b((Context) this.f48906c.get());
            if (this.f48905b == null) {
                if (AndroidUtils.isApiAchieved(30)) {
                    if (!this.f48909f) {
                        m55585b(this.f48904a);
                        this.f48909f = true;
                        this.f48907d.m55355u();
                    }
                } else {
                    m55585b(this.f48904a);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f48905b;
    }

    @WorkerThread
    /* renamed from: a */
    public final synchronized void m55584a(@NonNull Activity activity) {
        this.f48906c = new WeakReference(activity);
        if (this.f48905b == null) {
            m55585b(activity);
        }
    }
}
