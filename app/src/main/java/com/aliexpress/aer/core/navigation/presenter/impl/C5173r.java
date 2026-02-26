package com.aliexpress.aer.core.navigation.presenter.impl;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.r */
/* loaded from: classes4.dex */
public final class C5173r implements C2169q0.b {

    /* renamed from: a */
    public final InterfaceC5178m f17990a;

    public C5173r(InterfaceC5178m interfaceC5178m) {
        this.f17990a = interfaceC5178m;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls) {
        return AbstractC2171r0.m10416a(this, cls);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass, AbstractC20042a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new C5172q(this.f17990a);
    }
}
