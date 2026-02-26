package com.yandex.pay.button;

import com.yandex.pay.core.mvi.components.AbstractC13493d;
import com.yandex.pay.core.mvi.components.C13492c;
import com.yandex.pay.core.mvi.components.StoreExtensionsKt;
import com.yandex.pay.wigets.button.YPayButtonState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Lcom/yandex/pay/core/mvi/components/c;", "Lcom/yandex/pay/wigets/button/YPayButtonState;", "", "", "<anonymous>", "(Lcom/yandex/pay/core/mvi/components/c;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.button.PayButtonStoreHostImpl$reduceUserInformationState$1", m58029f = "PayButtonStoreHostImpl.kt", m58030i = {}, m58031l = {142}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class PayButtonStoreHostImpl$reduceUserInformationState$1 extends SuspendLambda implements Function2<C13492c, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public PayButtonStoreHostImpl$reduceUserInformationState$1(Continuation<? super PayButtonStoreHostImpl$reduceUserInformationState$1> continuation) {
        super(2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final YPayButtonState invokeSuspend$lambda$0(AbstractC13493d abstractC13493d) {
        return YPayButtonState.m49018b((YPayButtonState) abstractC13493d.m48006a(), YPayButtonState.ContentState.CONTENT, null, null, 6, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PayButtonStoreHostImpl$reduceUserInformationState$1 payButtonStoreHostImpl$reduceUserInformationState$1 = new PayButtonStoreHostImpl$reduceUserInformationState$1(continuation);
        payButtonStoreHostImpl$reduceUserInformationState$1.L$0 = obj;
        return payButtonStoreHostImpl$reduceUserInformationState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C13492c c13492c, Continuation<? super Unit> continuation) {
        return ((PayButtonStoreHostImpl$reduceUserInformationState$1) create(c13492c, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            C13492c c13492c = (C13492c) this.L$0;
            Function1 function1 = new Function1() { // from class: com.yandex.pay.button.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PayButtonStoreHostImpl$reduceUserInformationState$1.invokeSuspend$lambda$0((AbstractC13493d) obj2);
                }
            };
            this.label = 1;
            if (StoreExtensionsKt.m48001c(c13492c, function1, this) == coroutine_suspended) {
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
}
