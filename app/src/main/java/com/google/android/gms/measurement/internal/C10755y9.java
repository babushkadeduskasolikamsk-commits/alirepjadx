package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdf;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.y9 */
/* loaded from: classes5.dex */
public final class C10755y9 implements Application.ActivityLifecycleCallbacks, InterfaceC10723w9 {

    /* renamed from: a */
    public final /* synthetic */ C10580na f32490a;

    public C10755y9(C10580na c10580na) {
        Objects.requireNonNull(c10580na);
        this.f32490a = c10580na;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10723w9
    /* renamed from: a */
    public final void mo37661a(zzdf zzdfVar) {
        C10433e7 c10433e7 = this.f32490a.f31753a;
        c10433e7.m36880I().m36924x(zzdfVar);
        C10471gd c10471gdM36907z = c10433e7.m36907z();
        C10433e7 c10433e72 = c10471gdM36907z.f31753a;
        c10433e72.mo36888b().m36705t(new RunnableC10758yc(c10471gdM36907z, c10433e72.mo36891e().elapsedRealtime()));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10723w9
    /* renamed from: b */
    public final void mo37662b(zzdf zzdfVar) {
        this.f32490a.f31753a.m36880I().m36926z(zzdfVar);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10723w9
    /* renamed from: c */
    public final void mo37663c(zzdf zzdfVar, Bundle bundle) {
        this.f32490a.f31753a.m36880I().m36925y(zzdfVar, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10723w9
    /* renamed from: d */
    public final void mo37664d(zzdf zzdfVar) {
        C10433e7 c10433e7 = this.f32490a.f31753a;
        C10471gd c10471gdM36907z = c10433e7.m36907z();
        C10433e7 c10433e72 = c10471gdM36907z.f31753a;
        c10433e72.mo36888b().m36705t(new RunnableC10742xc(c10471gdM36907z, c10433e72.mo36891e().elapsedRealtime()));
        c10433e7.m36880I().m36923w(zzdfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    @Override // com.google.android.gms.measurement.internal.InterfaceC10723w9
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo37665e(com.google.android.gms.internal.measurement.zzdf r8, android.os.Bundle r9) throws java.lang.Throwable {
        /*
            r7 = this;
            com.google.android.gms.measurement.internal.na r0 = r7.f32490a     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            com.google.android.gms.measurement.internal.e7 r1 = r0.f31753a     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            com.google.android.gms.measurement.internal.u5 r2 = r1.mo36887a()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            com.google.android.gms.measurement.internal.s5 r2 = r2.m37588w()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            java.lang.String r3 = "onActivityCreated"
            r2.m37556a(r3)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            android.content.Intent r2 = r8.f29501c     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r2 == 0) goto L4c
            android.net.Uri r3 = r2.getData()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r3 == 0) goto L2c
            boolean r4 = r3.isHierarchical()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r4 != 0) goto L22
            goto L2c
        L22:
            r4 = r3
            goto L44
        L24:
            r0 = move-exception
            r2 = r7
            goto Lb6
        L28:
            r0 = move-exception
            r2 = r7
            goto La0
        L2c:
            android.os.Bundle r3 = r2.getExtras()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            r4 = 0
            if (r3 == 0) goto L44
            java.lang.String r5 = "com.android.vending.referral_url"
            java.lang.String r3 = r3.getString(r5)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r5 != 0) goto L44
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            goto L22
        L44:
            if (r4 == 0) goto L4c
            boolean r3 = r4.isHierarchical()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r3 != 0) goto L4e
        L4c:
            r2 = r7
            goto L96
        L4e:
            r1.m36874C()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            java.lang.String r0 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r0 = r2.getStringExtra(r0)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            java.lang.String r2 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com"
            boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r2 != 0) goto L74
            java.lang.String r2 = "https://www.google.com"
            boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r2 != 0) goto L74
            java.lang.String r2 = "android-app://com.google.appcrawler"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r0 == 0) goto L70
            goto L74
        L70:
            java.lang.String r0 = "auto"
        L72:
            r5 = r0
            goto L77
        L74:
            java.lang.String r0 = "gs"
            goto L72
        L77:
            java.lang.String r0 = "referrer"
            java.lang.String r6 = r4.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            if (r9 != 0) goto L82
            r0 = 1
            r3 = 1
            goto L84
        L82:
            r0 = 0
            r3 = 0
        L84:
            com.google.android.gms.measurement.internal.a7 r0 = r1.mo36888b()     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            com.google.android.gms.measurement.internal.x9 r1 = new com.google.android.gms.measurement.internal.x9     // Catch: java.lang.Throwable -> L24 java.lang.RuntimeException -> L28
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L92 java.lang.RuntimeException -> L94
            r0.m36705t(r1)     // Catch: java.lang.Throwable -> L92 java.lang.RuntimeException -> L94
            goto Lb1
        L92:
            r0 = move-exception
            goto Lb6
        L94:
            r0 = move-exception
            goto La0
        L96:
            com.google.android.gms.measurement.internal.e7 r0 = r0.f31753a
        L98:
            com.google.android.gms.measurement.internal.eb r0 = r0.m36880I()
            r0.m36922v(r8, r9)
            return
        La0:
            com.google.android.gms.measurement.internal.na r1 = r2.f32490a     // Catch: java.lang.Throwable -> L92
            com.google.android.gms.measurement.internal.e7 r1 = r1.f31753a     // Catch: java.lang.Throwable -> L92
            com.google.android.gms.measurement.internal.u5 r1 = r1.mo36887a()     // Catch: java.lang.Throwable -> L92
            com.google.android.gms.measurement.internal.s5 r1 = r1.m37580o()     // Catch: java.lang.Throwable -> L92
            java.lang.String r3 = "Throwable caught in onActivityCreated"
            r1.m37557b(r3, r0)     // Catch: java.lang.Throwable -> L92
        Lb1:
            com.google.android.gms.measurement.internal.na r0 = r2.f32490a
            com.google.android.gms.measurement.internal.e7 r0 = r0.f31753a
            goto L98
        Lb6:
            com.google.android.gms.measurement.internal.na r1 = r2.f32490a
            com.google.android.gms.measurement.internal.e7 r1 = r1.f31753a
            com.google.android.gms.measurement.internal.eb r1 = r1.m36880I()
            r1.m36922v(r8, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10755y9.mo37665e(com.google.android.gms.internal.measurement.zzdf, android.os.Bundle):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        mo37665e(zzdf.m36251i(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        mo37662b(zzdf.m36251i(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        mo37661a(zzdf.m36251i(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        mo37664d(zzdf.m36251i(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        mo37663c(zzdf.m36251i(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
