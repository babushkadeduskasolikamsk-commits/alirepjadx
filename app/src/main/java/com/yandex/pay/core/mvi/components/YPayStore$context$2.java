package com.yandex.pay.core.mvi.components;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.InterfaceC18210g;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n"}, m57991d2 = {"<anonymous>", "", "SIDE_EFFECT", "", "sideEffect"}, m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.mvi.components.YPayStore$context$2", m58029f = "YPayStore.kt", m58030i = {}, m58031l = {C16177c9.f47433J}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class YPayStore$context$2 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13496g this$0;

    public YPayStore$context$2(AbstractC13496g abstractC13496g, Continuation<? super YPayStore$context$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        YPayStore$context$2 yPayStore$context$2 = new YPayStore$context$2(null, continuation);
        yPayStore$context$2.L$0 = obj;
        return yPayStore$context$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            InterfaceC18210g interfaceC18210gM48010d = AbstractC13496g.m48010d(null);
            this.label = 1;
            if (interfaceC18210gM48010d.mo11151B(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((YPayStore$context$2) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
