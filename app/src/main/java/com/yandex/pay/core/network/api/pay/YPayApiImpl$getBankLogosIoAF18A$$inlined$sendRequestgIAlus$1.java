package com.yandex.pay.core.network.api.pay;

import android.support.v4.media.AbstractC0272a;
import com.yandex.pay.core.network.models.BankLogoDto;
import h70.AbstractC15054b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"T", "Lh70/b;", "req", "Lkotlin/Result;", "<anonymous>", "(Lh70/b;)Lkotlin/Result;", "com/yandex/pay/core/network/api/pay/YPayApiImpl$sendRequest$2"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl$sendRequest$2", m58029f = "YPayApiImpl.kt", m58030i = {0}, m58031l = {243}, m58032m = "invokeSuspend", m58033n = {"this_$iv"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nYPayApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendRequest$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl\n+ 4 Serializer.kt\ncom/yandex/pay/core/network/serializer/SerializerKt\n*L\n1#1,241:1\n1#2:242\n215#3,11:243\n22#4:254\n14#4,9:255\n*S KotlinDebug\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendRequest$2\n*L\n188#1:243,11\n188#1:254\n188#1:255,9\n*E\n"})
/* renamed from: com.yandex.pay.core.network.api.pay.YPayApiImpl$getBankLogos-IoAF18A$$inlined$sendRequest-gIAlu-s$1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class YPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1 extends SuspendLambda implements Function2<AbstractC15054b, Continuation<? super Result<? extends Map<String, ? extends BankLogoDto>>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13524a this$0;

    public YPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1(AbstractC13524a abstractC13524a, Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        YPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1 yPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1 = new YPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1(null, continuation);
        yPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1.L$0 = obj;
        return yPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC15054b abstractC15054b, Continuation<? super Result<? extends Map<String, ? extends BankLogoDto>>> continuation) {
        return ((YPayApiImpl$getBankLogosIoAF18A$$inlined$sendRequestgIAlus$1) create(abstractC15054b, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0272a.m854a(this.L$0);
                ResultKt.throwOnFailure(obj);
                AbstractC0272a.m854a(obj);
                throw null;
            }
            ResultKt.throwOnFailure(obj);
            Result.Companion companion = Result.INSTANCE;
            AbstractC13524a.m48031b(null);
            AbstractC13524a.m48032c(null);
            this.L$0 = null;
            this.label = 1;
            throw null;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m74316boximpl(Result.m74317constructorimpl(ResultKt.createFailure(th2)));
        }
    }
}
