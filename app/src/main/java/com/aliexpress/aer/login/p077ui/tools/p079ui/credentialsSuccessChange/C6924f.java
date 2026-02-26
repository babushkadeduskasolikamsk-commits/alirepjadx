package com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import ia0.InterfaceC15348a;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3416e;
import p160dl.InterfaceC14061a;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.f */
/* loaded from: classes4.dex */
public final class C6924f extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC3416e f21886d;

    /* renamed from: e */
    public final InterfaceC14061a f21887e;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.f$a */
    public static final class a implements C2169q0.b {

        /* renamed from: a */
        public final InterfaceC15348a f21888a;

        /* renamed from: b */
        public final InterfaceC15348a f21889b;

        public a(InterfaceC15348a navigator, InterfaceC15348a analytics) {
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.f21888a = navigator;
            this.f21889b = analytics;
        }

        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (!Intrinsics.areEqual(modelClass, C6924f.class)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Object obj = this.f21888a.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Object obj2 = this.f21889b.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            return new C6924f((InterfaceC3416e) obj, (InterfaceC14061a) obj2);
        }
    }

    public C6924f(InterfaceC3416e navigator, InterfaceC14061a analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21886d = navigator;
        this.f21887e = analytics;
    }

    /* renamed from: R */
    public final void m26455R() {
        this.f21886d.mo15269h();
    }

    /* renamed from: S */
    public final void m26456S() {
        this.f21887e.mo19579c();
    }
}
