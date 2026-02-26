package com.yandex.pay;

import com.yandex.pay.core.network.metrica.Metrica;
import com.yandex.pay.data.network.pay.PayApi;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoDto;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import x80.AbstractC22942d;

@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.PayContractEventsReporter$reportOrderToken$1", m58029f = "PayContractEventsReporter.kt", m58030i = {}, m58031l = {23}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PayContractEventsReporter$reportOrderToken$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $paymentUrl;
    int label;
    final /* synthetic */ PayContractEventsReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayContractEventsReporter$reportOrderToken$1(PayContractEventsReporter payContractEventsReporter, String str, Continuation<? super PayContractEventsReporter$reportOrderToken$1> continuation) {
        super(2, continuation);
        this.this$0 = payContractEventsReporter;
        this.$paymentUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PayContractEventsReporter$reportOrderToken$1(this.this$0, this.$paymentUrl, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            PayApi payApi = this.this$0.f40114a;
            PaymentUrlMetaInfoDto paymentUrlMetaInfoDto = new PaymentUrlMetaInfoDto(this.$paymentUrl);
            this.label = 1;
            obj = payApi.m48806m(paymentUrlMetaInfoDto, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PaymentUrlMetaInfoResponseDto paymentUrlMetaInfoResponseDto = (PaymentUrlMetaInfoResponseDto) obj;
        String orderToken = paymentUrlMetaInfoResponseDto != null ? paymentUrlMetaInfoResponseDto.getOrderToken() : null;
        Metrica metrica = this.this$0.f40115b;
        if (metrica != null) {
            if (orderToken == null) {
                orderToken = "";
            }
            metrica.mo48052d(new AbstractC22942d.a(orderToken));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((PayContractEventsReporter$reportOrderToken$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
