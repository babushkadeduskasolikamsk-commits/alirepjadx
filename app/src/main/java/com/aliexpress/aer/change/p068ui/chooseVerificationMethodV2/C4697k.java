package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.change.data.repositories.InterfaceC4634a;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import de.InterfaceC14020h;
import ia0.InterfaceC15348a;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.k */
/* loaded from: classes4.dex */
public final class C4697k implements C2169q0.b {

    /* renamed from: a */
    public final InterfaceC15348a f16967a;

    /* renamed from: b */
    public final InterfaceC15348a f16968b;

    /* renamed from: c */
    public final InterfaceC15348a f16969c;

    /* renamed from: d */
    public final InterfaceC15348a f16970d;

    public C4697k(InterfaceC15348a navigator, InterfaceC15348a initVerifyConfigRepository, InterfaceC15348a initVerifyOldRepository, InterfaceC15348a chooseVerificationMethodV2Analytics) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(initVerifyConfigRepository, "initVerifyConfigRepository");
        Intrinsics.checkNotNullParameter(initVerifyOldRepository, "initVerifyOldRepository");
        Intrinsics.checkNotNullParameter(chooseVerificationMethodV2Analytics, "chooseVerificationMethodV2Analytics");
        this.f16967a = navigator;
        this.f16968b = initVerifyConfigRepository;
        this.f16969c = initVerifyOldRepository;
        this.f16970d = chooseVerificationMethodV2Analytics;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!Intrinsics.areEqual(modelClass, ChooseVerificationMethodV2ViewModel.class)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Object obj = this.f16967a.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Object obj2 = this.f16968b.get();
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        Object obj3 = this.f16969c.get();
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        Object obj4 = this.f16970d.get();
        Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
        return new ChooseVerificationMethodV2ViewModel((InterfaceC14020h) obj, (InterfaceC4634a) obj2, (InterfaceC4635b) obj3, (InterfaceC4687a) obj4);
    }
}
