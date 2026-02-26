package com.yandex.pay.core.network.api.pay;

import android.support.v4.media.AbstractC0272a;
import h70.AbstractC15054b;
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

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Lh70/b;", "req", "Lkotlin/Result;", "", "<anonymous>", "(Lh70/b;)Lkotlin/Result;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl$sendRequestNoContent$2", m58029f = "YPayApiImpl.kt", m58030i = {0}, m58031l = {243}, m58032m = "invokeSuspend", m58033n = {"this_$iv"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nYPayApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendRequestNoContent$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl\n+ 4 Serializer.kt\ncom/yandex/pay/core/network/serializer/SerializerKt\n*L\n1#1,241:1\n1#2:242\n229#3,4:243\n225#3:247\n233#3,3:250\n22#4:248\n14#4:249\n*S KotlinDebug\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendRequestNoContent$2\n*L\n192#1:243,4\n192#1:247\n192#1:250,3\n192#1:248\n192#1:249\n*E\n"})
/* loaded from: classes4.dex */
public final class YPayApiImpl$sendRequestNoContent$2 extends SuspendLambda implements Function2<AbstractC15054b, Continuation<? super Result<? extends Unit>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13524a this$0;

    public YPayApiImpl$sendRequestNoContent$2(AbstractC13524a abstractC13524a, Continuation<? super YPayApiImpl$sendRequestNoContent$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        YPayApiImpl$sendRequestNoContent$2 yPayApiImpl$sendRequestNoContent$2 = new YPayApiImpl$sendRequestNoContent$2(null, continuation);
        yPayApiImpl$sendRequestNoContent$2.L$0 = obj;
        return yPayApiImpl$sendRequestNoContent$2;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(AbstractC15054b abstractC15054b, Continuation<? super Result<Unit>> continuation) {
        return ((YPayApiImpl$sendRequestNoContent$2) create(abstractC15054b, continuation)).invokeSuspend(Unit.INSTANCE);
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

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(AbstractC15054b abstractC15054b, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(abstractC15054b, (Continuation<? super Result<Unit>>) continuation);
    }
}
