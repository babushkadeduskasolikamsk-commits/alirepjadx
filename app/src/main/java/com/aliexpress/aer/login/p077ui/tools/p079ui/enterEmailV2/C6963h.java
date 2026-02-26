package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3419h;
import p160dl.InterfaceC14062b;
import p483p3.AbstractC20042a;
import uk.InterfaceC22258c;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.h */
/* loaded from: classes4.dex */
public final class C6963h implements C2169q0.b {

    /* renamed from: a */
    public final String f21968a;

    /* renamed from: b */
    public final InterfaceC3419h f21969b;

    /* renamed from: c */
    public final InterfaceC22258c f21970c;

    /* renamed from: d */
    public final InterfaceC14062b f21971d;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmailV2.h$a */
    public interface a {
        /* renamed from: a */
        C6963h mo26574a(String str);
    }

    public C6963h(String str, InterfaceC3419h navigator, InterfaceC22258c initVerifyRepository, InterfaceC14062b analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(initVerifyRepository, "initVerifyRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21968a = str;
        this.f21969b = navigator;
        this.f21970c = initVerifyRepository;
        this.f21971d = analytics;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new EnterEmailV2ViewModel(this.f21968a, this.f21969b, this.f21970c, this.f21971d);
    }
}
