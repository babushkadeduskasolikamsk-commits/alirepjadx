package com.google.firebase.sessions.settings;

import com.google.firebase.AbstractC12115l;
import com.google.firebase.C11927c;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes5.dex */
public final class SessionsSettings {

    /* renamed from: c */
    public static final C12323a f37060c = new C12323a(null);

    /* renamed from: a */
    public final InterfaceC12334i f37061a;

    /* renamed from: b */
    public final InterfaceC12334i f37062b;

    /* renamed from: com.google.firebase.sessions.settings.SessionsSettings$a */
    public static final class C12323a {
        public /* synthetic */ C12323a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final SessionsSettings m44508a() {
            return ((FirebaseSessionsComponent) AbstractC12115l.m43625a(C11927c.f36052a).m43497j(FirebaseSessionsComponent.class)).mo44334b();
        }

        public C12323a() {
        }
    }

    public SessionsSettings(InterfaceC12334i localOverrideSettings, InterfaceC12334i remoteSettings) {
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.f37061a = localOverrideSettings;
        this.f37062b = remoteSettings;
    }

    /* renamed from: a */
    public final double m44502a() {
        Double dMo44495c = this.f37061a.mo44495c();
        if (dMo44495c != null) {
            double dDoubleValue = dMo44495c.doubleValue();
            if (m44505d(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dMo44495c2 = this.f37062b.mo44495c();
        if (dMo44495c2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dMo44495c2.doubleValue();
        if (m44505d(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* renamed from: b */
    public final long m44503b() {
        Duration durationMo44494b = this.f37061a.mo44494b();
        if (durationMo44494b != null) {
            long rawValue = durationMo44494b.getRawValue();
            if (m44506e(rawValue)) {
                return rawValue;
            }
        }
        Duration durationMo44494b2 = this.f37062b.mo44494b();
        if (durationMo44494b2 != null) {
            long rawValue2 = durationMo44494b2.getRawValue();
            if (m44506e(rawValue2)) {
                return rawValue2;
            }
        }
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.toDuration(30, DurationUnit.MINUTES);
    }

    /* renamed from: c */
    public final boolean m44504c() {
        Boolean boolMo44493a = this.f37061a.mo44493a();
        if (boolMo44493a != null) {
            return boolMo44493a.booleanValue();
        }
        Boolean boolMo44493a2 = this.f37062b.mo44493a();
        if (boolMo44493a2 != null) {
            return boolMo44493a2.booleanValue();
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m44505d(double d11) {
        return 0.0d <= d11 && d11 <= 1.0d;
    }

    /* renamed from: e */
    public final boolean m44506e(long j11) {
        return Duration.m75683isPositiveimpl(j11) && Duration.m75678isFiniteimpl(j11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.mo44496d(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m44507f(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1
            if (r0 == 0) goto L13
            r0 = r6
            com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1 r0 = (com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1 r0 = new com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            com.google.firebase.sessions.settings.SessionsSettings r2 = (com.google.firebase.sessions.settings.SessionsSettings) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.firebase.sessions.settings.i r6 = r5.f37061a
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.mo44496d(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            com.google.firebase.sessions.settings.i r6 = r2.f37062b
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.mo44496d(r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SessionsSettings.m44507f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
