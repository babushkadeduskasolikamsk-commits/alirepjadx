package com.google.firebase.sessions;

import android.util.Log;
import com.google.firebase.C12096f;
import com.google.firebase.sessions.settings.SessionsSettings;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import l40.InterfaceC18858g;

/* loaded from: classes5.dex */
public final class SessionFirelogPublisherImpl implements InterfaceC12291b0 {

    /* renamed from: g */
    public static final C12280a f36898g = new C12280a(null);

    /* renamed from: h */
    public static final double f36899h = Math.random();

    /* renamed from: b */
    public final C12096f f36900b;

    /* renamed from: c */
    public final InterfaceC18858g f36901c;

    /* renamed from: d */
    public final SessionsSettings f36902d;

    /* renamed from: e */
    public final InterfaceC12302h f36903e;

    /* renamed from: f */
    public final CoroutineContext f36904f;

    /* renamed from: com.google.firebase.sessions.SessionFirelogPublisherImpl$a */
    public static final class C12280a {
        public /* synthetic */ C12280a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12280a() {
        }
    }

    public SessionFirelogPublisherImpl(C12096f firebaseApp, InterfaceC18858g firebaseInstallations, SessionsSettings sessionSettings, InterfaceC12302h eventGDTLogger, CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f36900b = firebaseApp;
        this.f36901c = firebaseInstallations;
        this.f36902d = sessionSettings;
        this.f36903e = eventGDTLogger;
        this.f36904f = backgroundDispatcher;
    }

    @Override // com.google.firebase.sessions.InterfaceC12291b0
    /* renamed from: a */
    public void mo44368a(C12340y sessionDetails) {
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        AbstractC18431j.m59116d(AbstractC18452o0.m59180a(this.f36904f), null, null, new SessionFirelogPublisherImpl$logSession$1(this, sessionDetails, null), 3, null);
    }

    /* renamed from: g */
    public final void m44369g(C12341z c12341z) {
        try {
            this.f36903e.mo44459a(c12341z);
        } catch (RuntimeException e11) {
            Log.e("SessionFirelogPublisher", "Error logging Session Start event to DataTransport: ", e11);
        }
    }

    /* renamed from: h */
    public final boolean m44370h() {
        return f36899h <= this.f36902d.m44502a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m44371i(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.google.firebase.sessions.SessionFirelogPublisherImpl$shouldLogSession$1
            if (r0 == 0) goto L13
            r0 = r5
            com.google.firebase.sessions.SessionFirelogPublisherImpl$shouldLogSession$1 r0 = (com.google.firebase.sessions.SessionFirelogPublisherImpl$shouldLogSession$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.SessionFirelogPublisherImpl$shouldLogSession$1 r0 = new com.google.firebase.sessions.SessionFirelogPublisherImpl$shouldLogSession$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.google.firebase.sessions.SessionFirelogPublisherImpl r0 = (com.google.firebase.sessions.SessionFirelogPublisherImpl) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            com.google.firebase.sessions.settings.SessionsSettings r5 = r4.f36902d
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.m44507f(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            com.google.firebase.sessions.settings.SessionsSettings r5 = r0.f36902d
            boolean r5 = r5.m44504c()
            r1 = 0
            if (r5 != 0) goto L54
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r5
        L54:
            boolean r5 = r0.m44370h()
            if (r5 != 0) goto L5f
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r5
        L5f:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SessionFirelogPublisherImpl.m44371i(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
