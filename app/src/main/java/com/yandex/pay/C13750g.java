package com.yandex.pay;

import e80.InterfaceC14184a;
import e80.InterfaceC14185b;
import f80.C14455b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import m80.InterfaceC19056a;

/* renamed from: com.yandex.pay.g */
/* loaded from: classes4.dex */
public final class C13750g implements InterfaceC13752i, InterfaceC14185b {

    /* renamed from: a */
    public final InterfaceC19056a f41012a;

    /* renamed from: b */
    public final C13777n f41013b;

    /* renamed from: c */
    public final InterfaceC14184a f41014c;

    public C13750g(InterfaceC19056a sessionComponent) {
        Intrinsics.checkNotNullParameter(sessionComponent, "sessionComponent");
        this.f41012a = sessionComponent;
        this.f41013b = sessionComponent.mo60731a();
        this.f41014c = sessionComponent.mo60734d();
    }

    @Override // com.yandex.pay.InterfaceC13752i
    /* renamed from: a */
    public C13777n mo48903a() {
        return this.f41013b;
    }

    @Override // e80.InterfaceC14185b
    /* renamed from: b */
    public C14455b mo48904b() {
        return this.f41014c.mo47888a();
    }

    @Override // e80.InterfaceC14185b
    /* renamed from: c */
    public Object mo48905c(Continuation continuation) {
        Object objMo47889b = this.f41014c.mo47889b(continuation);
        return objMo47889b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo47889b : Unit.INSTANCE;
    }

    /* renamed from: d */
    public final InterfaceC19056a m48906d() {
        return this.f41012a;
    }
}
