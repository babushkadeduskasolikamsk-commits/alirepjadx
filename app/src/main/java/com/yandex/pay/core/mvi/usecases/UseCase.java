package com.yandex.pay.core.mvi.usecases;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;

/* loaded from: classes4.dex */
public abstract class UseCase implements InterfaceC13497a {

    /* renamed from: a */
    public final AbstractC18385i0 f40175a;

    public UseCase(AbstractC18385i0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f40175a = dispatcher;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m48013b(UseCase useCase, Object obj, Continuation continuation) {
        return AbstractC18380h.m58946g(useCase.f40175a, new UseCase$execute$2(useCase, obj, null), continuation);
    }

    @Override // com.yandex.pay.core.mvi.usecases.InterfaceC13497a
    /* renamed from: a */
    public Object mo48014a(Object obj, Continuation continuation) {
        return m48013b(this, obj, continuation);
    }

    /* renamed from: c */
    public abstract Object mo48015c(Object obj, Continuation continuation);
}
