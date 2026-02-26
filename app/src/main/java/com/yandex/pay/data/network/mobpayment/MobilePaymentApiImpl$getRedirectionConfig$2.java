package com.yandex.pay.data.network.mobpayment;

import b80.C3329b;
import com.yandex.pay.core.network.exceptions.NetworkException;
import com.yandex.pay.data.network.mobpayment.models.redirection.RedirectionConfigResponseDto;
import h70.AbstractC15054b;
import io.appmetrica.analytics.impl.C16177c9;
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
import kotlinx.coroutines.InterfaceC18448n0;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import z70.AbstractC23349a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/yandex/pay/data/network/mobpayment/models/redirection/RedirectionConfigResponseDto;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/yandex/pay/data/network/mobpayment/models/redirection/RedirectionConfigResponseDto;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.data.network.mobpayment.MobilePaymentApiImpl$getRedirectionConfig$2", m58029f = "MobilePaymentApiImpl.kt", m58030i = {0, 0}, m58031l = {C16177c9.f47435L}, m58032m = "invokeSuspend", m58033n = {"this_$iv", "$this$executeRequest$iv"}, m58034s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nMobilePaymentApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilePaymentApiImpl.kt\ncom/yandex/pay/data/network/mobpayment/MobilePaymentApiImpl$getRedirectionConfig$2\n+ 2 BaseApi.kt\ncom/yandex/pay/data/network/common/BaseApi\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Serializer.kt\ncom/yandex/pay/core/network/serializer/SerializerKt\n*L\n1#1,33:1\n29#2,3:34\n33#2,2:38\n35#2,2:42\n1#3:37\n22#4:40\n14#4:41\n*S KotlinDebug\n*F\n+ 1 MobilePaymentApiImpl.kt\ncom/yandex/pay/data/network/mobpayment/MobilePaymentApiImpl$getRedirectionConfig$2\n*L\n29#1:34,3\n29#1:38,2\n29#1:42,2\n29#1:37\n29#1:40\n29#1:41\n*E\n"})
/* loaded from: classes4.dex */
public final class MobilePaymentApiImpl$getRedirectionConfig$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super RedirectionConfigResponseDto>, Object> {
    final /* synthetic */ String $merchantId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobilePaymentApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobilePaymentApiImpl$getRedirectionConfig$2(String str, MobilePaymentApiImpl mobilePaymentApiImpl, Continuation<? super MobilePaymentApiImpl$getRedirectionConfig$2> continuation) {
        super(2, continuation);
        this.$merchantId = str;
        this.this$0 = mobilePaymentApiImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobilePaymentApiImpl$getRedirectionConfig$2(this.$merchantId, this.this$0, continuation);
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
                C3329b c3329b = new C3329b(this.$merchantId, this.this$0.f40927e);
                abstractC23349a = this.this$0;
                this.L$0 = abstractC23349a;
                this.L$1 = c3329b;
                this.label = 1;
                Object objM73893j = abstractC23349a.m73893j(c3329b, this);
                if (objM73893j == coroutine_suspended) {
                    return coroutine_suspended;
                }
                abstractC15054b = c3329b;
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
        objMo51943a = abstractC23349a.f69514a.mo51943a(strM62895k, Reflection.nullableTypeOf(RedirectionConfigResponseDto.class));
        return (RedirectionConfigResponseDto) objMo51943a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super RedirectionConfigResponseDto> continuation) {
        return ((MobilePaymentApiImpl$getRedirectionConfig$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
