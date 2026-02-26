package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.measurement.C9502r3;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.wc */
/* loaded from: classes5.dex */
public final class C10726wc {

    /* renamed from: a */
    public final Context f32299a;

    public C10726wc(Context context) {
        AbstractC13910m.m49335l(context);
        this.f32299a = context;
    }

    /* renamed from: i */
    public static final void m37666i(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            "onRebind called. action: ".concat(String.valueOf(intent.getAction()));
        }
    }

    /* renamed from: j */
    public static final boolean m37667j(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction()));
        return true;
    }

    /* renamed from: a */
    public final void m37668a() {
        this.f32299a.getClass().getSimpleName().concat(" is starting up.");
    }

    /* renamed from: b */
    public final void m37669b() {
        this.f32299a.getClass().getSimpleName().concat(" is shutting down.");
    }

    /* renamed from: c */
    public final int m37670c(final Intent intent, int i11, final int i12) {
        if (intent == null) {
            return 2;
        }
        Context context = this.f32299a;
        C10433e7 c10433e7M36866O = C10433e7.m36866O(context, null, null);
        final C10687u5 c10687u5Mo36887a = c10433e7M36866O.mo36887a();
        String action = intent.getAction();
        c10433e7M36866O.mo36889c();
        c10687u5Mo36887a.m37588w().m37558c("Local AppMeasurementService called. startId, action", Integer.valueOf(i12), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m37676k(C10472ge.m36964F(context), new Runnable() { // from class: com.google.android.gms.measurement.internal.vc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32258a.m37673f(i12, c10687u5Mo36887a, intent);
                }
            });
        }
        return 2;
    }

    /* renamed from: d */
    public final IBinder m37671d(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC10466g8(C10472ge.m36964F(this.f32299a), null);
        }
        "onBind received unknown action: ".concat(String.valueOf(action));
        return null;
    }

    /* renamed from: e */
    public final boolean m37672e(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        "onStartJob received action: ".concat(String.valueOf(string));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) AbstractC13910m.m49335l(string);
            C10472ge c10472geM36964F = C10472ge.m36964F(this.f32299a);
            final C10687u5 c10687u5Mo36887a = c10472geM36964F.mo36887a();
            c10472geM36964F.mo36889c();
            c10687u5Mo36887a.m37588w().m37557b("Local AppMeasurementJobService called. action", str);
            m37676k(c10472geM36964F, new Runnable() { // from class: com.google.android.gms.measurement.internal.tc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32181a.m37674g(c10687u5Mo36887a, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C9502r3.m35478p(this.f32299a, null).m35481C(new Runnable() { // from class: com.google.android.gms.measurement.internal.uc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f32217a.m37675h(jobParameters);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final /* synthetic */ void m37673f(int i11, C10687u5 c10687u5, Intent intent) {
        Context context = this.f32299a;
        InterfaceC10662sc interfaceC10662sc = (InterfaceC10662sc) context;
        if (interfaceC10662sc.mo36674a(i11)) {
            c10687u5.m37588w().m37557b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i11));
            C10433e7.m36866O(context, null, null).mo36887a().m37588w().m37556a("Completed wakeful intent.");
            interfaceC10662sc.mo36675b(intent);
        }
    }

    /* renamed from: g */
    public final /* synthetic */ void m37674g(C10687u5 c10687u5, JobParameters jobParameters) {
        c10687u5.m37588w().m37556a("AppMeasurementJobService processed last upload request.");
        ((InterfaceC10662sc) this.f32299a).mo36676c(jobParameters, false);
    }

    /* renamed from: h */
    public final /* synthetic */ void m37675h(JobParameters jobParameters) {
        ((InterfaceC10662sc) this.f32299a).mo36676c(jobParameters, false);
    }

    /* renamed from: k */
    public final void m37676k(C10472ge c10472ge, Runnable runnable) {
        c10472ge.mo36888b().m36705t(new RunnableC10646rc(this, c10472ge, runnable));
    }
}
