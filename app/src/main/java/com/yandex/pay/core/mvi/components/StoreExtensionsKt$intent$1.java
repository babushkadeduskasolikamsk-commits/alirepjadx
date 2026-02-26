package com.yandex.pay.core.mvi.components;

import android.support.v4.media.AbstractC0272a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "STATE", "SIDE_EFFECT", "Lcom/yandex/pay/core/mvi/components/e;", "", "<anonymous>", "(Lcom/yandex/pay/core/mvi/components/e;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.mvi.components.StoreExtensionsKt$intent$1", m58029f = "storeExtensions.kt", m58030i = {}, m58031l = {26}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class StoreExtensionsKt$intent$1 extends SuspendLambda implements Function2<AbstractC13494e, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<C13492c, Continuation<? super Unit>, Object> $intent;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoreExtensionsKt$intent$1(Function2<? super C13492c, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super StoreExtensionsKt$intent$1> continuation) {
        super(2, continuation);
        this.$intent = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StoreExtensionsKt$intent$1 storeExtensionsKt$intent$1 = new StoreExtensionsKt$intent$1(this.$intent, continuation);
        storeExtensionsKt$intent$1.L$0 = obj;
        return storeExtensionsKt$intent$1;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(AbstractC13494e abstractC13494e, Continuation<? super Unit> continuation) {
        return ((StoreExtensionsKt$intent$1) create(abstractC13494e, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC0272a.m854a(this.L$0);
            Function2<C13492c, Continuation<? super Unit>, Object> function2 = this.$intent;
            C13492c c13492c = new C13492c(null);
            this.label = 1;
            if (function2.invoke(c13492c, this) == coroutine_suspended) {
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
    public /* bridge */ /* synthetic */ Object invoke(AbstractC13494e abstractC13494e, Continuation<? super Unit> continuation) {
        AbstractC0272a.m854a(abstractC13494e);
        return invoke2((AbstractC13494e) null, continuation);
    }
}
