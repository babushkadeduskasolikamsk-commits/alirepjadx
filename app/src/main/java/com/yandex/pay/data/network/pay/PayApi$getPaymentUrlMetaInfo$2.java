package com.yandex.pay.data.network.pay;

import com.yandex.pay.core.network.exceptions.NetworkException;
import com.yandex.pay.core.network.models.Payload;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoDto;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto;
import d80.C13985c;
import h70.AbstractC15054b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.InterfaceC18448n0;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import z70.AbstractC23349a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.data.network.pay.PayApi$getPaymentUrlMetaInfo$2", m58029f = "PayApi.kt", m58030i = {0, 0}, m58031l = {74}, m58032m = "invokeSuspend", m58033n = {"this_$iv", "$this$executeRequest$iv"}, m58034s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nPayApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayApi.kt\ncom/yandex/pay/data/network/pay/PayApi$getPaymentUrlMetaInfo$2\n+ 2 BaseApi.kt\ncom/yandex/pay/data/network/common/BaseApi\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Serializer.kt\ncom/yandex/pay/core/network/serializer/SerializerKt\n*L\n1#1,72:1\n29#2,3:73\n33#2,2:77\n35#2,2:81\n1#3:76\n22#4:79\n14#4:80\n*S KotlinDebug\n*F\n+ 1 PayApi.kt\ncom/yandex/pay/data/network/pay/PayApi$getPaymentUrlMetaInfo$2\n*L\n48#1:73,3\n48#1:77,2\n48#1:81,2\n48#1:76\n48#1:79\n48#1:80\n*E\n"})
/* loaded from: classes4.dex */
public final class PayApi$getPaymentUrlMetaInfo$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super PaymentUrlMetaInfoResponseDto>, Object> {
    final /* synthetic */ PaymentUrlMetaInfoDto $paymentUrlMetaInfoDto;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PayApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayApi$getPaymentUrlMetaInfo$2(PaymentUrlMetaInfoDto paymentUrlMetaInfoDto, PayApi payApi, Continuation<? super PayApi$getPaymentUrlMetaInfo$2> continuation) {
        super(2, continuation);
        this.$paymentUrlMetaInfoDto = paymentUrlMetaInfoDto;
        this.this$0 = payApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PayApi$getPaymentUrlMetaInfo$2(this.$paymentUrlMetaInfoDto, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo51943a;
        AbstractC23349a abstractC23349a;
        AbstractC15054b abstractC15054b;
        C19687a0 c19687a0;
        String strM62895k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                C13985c c13985c = new C13985c(this.$paymentUrlMetaInfoDto);
                abstractC23349a = this.this$0;
                this.L$0 = abstractC23349a;
                this.L$1 = c13985c;
                this.label = 1;
                Object objM73893j = abstractC23349a.m73893j(c13985c, this);
                if (objM73893j == coroutine_suspended) {
                    return coroutine_suspended;
                }
                abstractC15054b = c13985c;
                obj = objM73893j;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC15054b = (AbstractC15054b) this.L$1;
                abstractC23349a = (AbstractC23349a) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            c19687a0 = (C19687a0) obj;
        } catch (Throwable unused) {
            objMo51943a = null;
        }
        if (!c19687a0.m62851B0()) {
            throw new NetworkException.BadCodeException(abstractC15054b.mo15060d(), abstractC23349a.m73892i(c19687a0), c19687a0.m62863g());
        }
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        if (abstractC19689b0M62859a == null || (strM62895k = abstractC19689b0M62859a.m62895k()) == null) {
            throw new NetworkException.EmptyBodyException(abstractC15054b.mo15060d(), abstractC23349a.m73892i(c19687a0), null, 4, null);
        }
        objMo51943a = abstractC23349a.f69514a.mo51943a(strM62895k, Reflection.nullableTypeOf(Payload.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(PaymentUrlMetaInfoResponseDto.class))));
        Payload payload = (Payload) objMo51943a;
        if (payload != null) {
            return (PaymentUrlMetaInfoResponseDto) payload.getData();
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super PaymentUrlMetaInfoResponseDto> continuation) {
        return ((PayApi$getPaymentUrlMetaInfo$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
