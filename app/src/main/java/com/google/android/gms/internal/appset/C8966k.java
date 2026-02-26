package com.google.android.gms.internal.appset;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import i10.C15270j;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import n00.C19275i;
import p478oz.InterfaceC19991a;

/* renamed from: com.google.android.gms.internal.appset.k */
/* loaded from: classes.dex */
public final class C8966k implements InterfaceC19991a {

    /* renamed from: e */
    public static InterfaceC19991a f28565e;

    /* renamed from: a */
    public final Context f28566a;

    /* renamed from: b */
    public boolean f28567b;

    /* renamed from: c */
    public final ScheduledExecutorService f28568c;

    /* renamed from: d */
    public final ExecutorService f28569d;

    public C8966k(Context context) {
        this.f28567b = false;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f28568c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f28569d = Executors.newSingleThreadExecutor();
        this.f28566a = context;
        if (this.f28567b) {
            return;
        }
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new RunnableC8965j(this, null), 0L, 86400L, TimeUnit.SECONDS);
        this.f28567b = true;
    }

    /* renamed from: c */
    public static synchronized InterfaceC19991a m34349c(Context context) {
        try {
            AbstractC13910m.m49336m(context, "Context must not be null");
            if (f28565e == null) {
                f28565e = new C8966k(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28565e;
    }

    /* renamed from: e */
    public static final void m34350e(Context context) {
        if (!m34351f(context).edit().remove(CommonUrlParts.APP_SET_ID).commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
        }
        if (m34351f(context).edit().remove("app_set_id_last_used_time").commit()) {
            return;
        }
        String strValueOf2 = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
    }

    /* renamed from: f */
    public static final SharedPreferences m34351f(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    /* renamed from: h */
    public static final void m34352h(Context context) throws zzk {
        if (m34351f(context).edit().putLong("app_set_id_last_used_time", C19275i.m61918b().currentTimeMillis()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new zzk("Failed to store the app set ID last used time.");
    }

    /* renamed from: a */
    public final long m34353a() {
        long j11 = m34351f(this.f28566a).getLong("app_set_id_last_used_time", -1L);
        if (j11 != -1) {
            return j11 + 33696000000L;
        }
        return -1L;
    }

    /* renamed from: d */
    public final /* synthetic */ void m34354d(C15270j c15270j) throws zzk {
        String string = m34351f(this.f28566a).getString(CommonUrlParts.APP_SET_ID, null);
        long jM34353a = m34353a();
        if (string == null || C19275i.m61918b().currentTimeMillis() > jM34353a) {
            string = UUID.randomUUID().toString();
            try {
                Context context = this.f28566a;
                if (!m34351f(context).edit().putString(CommonUrlParts.APP_SET_ID, string).commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                    throw new zzk("Failed to store the app set ID.");
                }
                m34352h(context);
                Context context2 = this.f28566a;
                if (!m34351f(context2).edit().putLong("app_set_id_creation_time", C19275i.m61918b().currentTimeMillis()).commit()) {
                    String strValueOf2 = String.valueOf(context2.getPackageName());
                    Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                    throw new zzk("Failed to store the app set ID creation time.");
                }
            } catch (zzk e11) {
                c15270j.m53168b(e11);
                return;
            }
        } else {
            try {
                m34352h(this.f28566a);
            } catch (zzk e12) {
                c15270j.m53168b(e12);
                return;
            }
        }
        c15270j.m53169c(new AppSetIdInfo(string, 1));
    }

    @Override // p478oz.InterfaceC19991a
    /* renamed from: g */
    public final Task mo34355g() {
        final C15270j c15270j = new C15270j();
        this.f28569d.execute(new Runnable() { // from class: com.google.android.gms.internal.appset.h
            @Override // java.lang.Runnable
            public final void run() throws zzk {
                this.f28562a.m34354d(c15270j);
            }
        });
        return c15270j.m53167a();
    }
}
