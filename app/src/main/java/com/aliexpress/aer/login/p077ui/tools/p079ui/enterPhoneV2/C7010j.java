package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3422k;
import p160dl.InterfaceC14063c;
import p483p3.AbstractC20042a;
import uk.InterfaceC22258c;

/* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.j */
/* loaded from: classes4.dex */
public final class C7010j implements C2169q0.b {

    /* renamed from: a */
    public final String f22071a;

    /* renamed from: b */
    public final InterfaceC3422k f22072b;

    /* renamed from: c */
    public final InterfaceC5757b f22073c;

    /* renamed from: d */
    public final InterfaceC22258c f22074d;

    /* renamed from: e */
    public final InterfaceC14063c f22075e;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.j$a */
    public interface a {
        /* renamed from: a */
        C7010j mo26725a(String str);
    }

    public C7010j(String str, InterfaceC3422k navigator, InterfaceC5757b getPhoneMasksRepository, InterfaceC22258c initVerifyRepository, InterfaceC14063c analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(initVerifyRepository, "initVerifyRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f22071a = str;
        this.f22072b = navigator;
        this.f22073c = getPhoneMasksRepository;
        this.f22074d = initVerifyRepository;
        this.f22075e = analytics;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new EnterPhoneV2ViewModel(this.f22071a, this.f22072b, this.f22073c, this.f22074d, this.f22075e);
    }
}
