package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lru/aliexpress/mixer/experimental/data/dataSources/c;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lru/aliexpress/mixer/experimental/data/dataSources/c;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$load$1$1$1", m58029f = "PreloaderDataSource.kt", m58030i = {}, m58031l = {46}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerTemplatePreloader$load$1$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C20919c>, Object> {
    final /* synthetic */ Function1<Continuation<? super C20919c>, Object> $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MixerTemplatePreloader$load$1$1$1(Function1<? super Continuation<? super C20919c>, ? extends Object> function1, Continuation<? super MixerTemplatePreloader$load$1$1$1> continuation) {
        super(2, continuation);
        this.$request = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerTemplatePreloader$load$1$1$1(this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Function1<Continuation<? super C20919c>, Object> function1 = this.$request;
        this.label = 1;
        Object objInvoke = function1.invoke(this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C20919c> continuation) {
        return ((MixerTemplatePreloader$load$1$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
