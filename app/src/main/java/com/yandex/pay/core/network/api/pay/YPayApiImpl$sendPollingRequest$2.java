package com.yandex.pay.core.network.api.pay;

import android.support.v4.media.AbstractC0272a;
import com.yandex.pay.core.network.polling.C13679a;
import com.yandex.pay.core.network.polling.PollingKt;
import com.yandex.pay.core.network.polling.PollingStep;
import h70.AbstractC15054b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"T", "Lh70/b;", "req", "Lkotlin/Result;", "<anonymous>", "(Lh70/b;)Lkotlin/Result;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl$sendPollingRequest$2", m58029f = "YPayApiImpl.kt", m58030i = {}, m58031l = {200}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class YPayApiImpl$sendPollingRequest$2 extends SuspendLambda implements Function2<AbstractC15054b, Continuation<? super Result<Object>>, Object> {
    final /* synthetic */ Function2<Object, Continuation<? super PollingStep>, Object> $nextPollingStep;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13524a this$0;

    @Metadata(m57990d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n"}, m57991d2 = {"<anonymous>", "T"}, m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl$sendPollingRequest$2$1", m58029f = "YPayApiImpl.kt", m58030i = {0}, m58031l = {242}, m58032m = "invokeSuspend", m58033n = {"this_$iv"}, m58034s = {"L$0"})
    @SourceDebugExtension({"SMAP\nYPayApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendPollingRequest$2$1\n+ 2 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl\n+ 3 Serializer.kt\ncom/yandex/pay/core/network/serializer/SerializerKt\n*L\n1#1,241:1\n215#2,11:242\n22#3:253\n14#3,9:254\n*S KotlinDebug\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendPollingRequest$2$1\n*L\n201#1:242,11\n201#1:253\n201#1:254,9\n*E\n"})
    /* renamed from: com.yandex.pay.core.network.api.pay.YPayApiImpl$sendPollingRequest$2$1 */
    public static final class C135231 extends SuspendLambda implements Function1<Continuation<Object>, Object> {
        final /* synthetic */ AbstractC15054b $req;
        Object L$0;
        int label;
        final /* synthetic */ AbstractC13524a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135231(AbstractC13524a abstractC13524a, AbstractC15054b abstractC15054b, Continuation<? super C135231> continuation) {
            super(1, continuation);
            this.$req = abstractC15054b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            Intrinsics.needClassReification();
            return new C135231(null, this.$req, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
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
            AbstractC13524a.m48031b(null);
            AbstractC13524a.m48032c(null);
            this.L$0 = null;
            this.label = 1;
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((C135231) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public YPayApiImpl$sendPollingRequest$2(Function2<Object, ? super Continuation<? super PollingStep>, ? extends Object> function2, AbstractC13524a abstractC13524a, Continuation<? super YPayApiImpl$sendPollingRequest$2> continuation) {
        super(2, continuation);
        this.$nextPollingStep = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.needClassReification();
        YPayApiImpl$sendPollingRequest$2 yPayApiImpl$sendPollingRequest$2 = new YPayApiImpl$sendPollingRequest$2(this.$nextPollingStep, null, continuation);
        yPayApiImpl$sendPollingRequest$2.L$0 = obj;
        return yPayApiImpl$sendPollingRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC15054b abstractC15054b, Continuation<? super Result<Object>> continuation) {
        return ((YPayApiImpl$sendPollingRequest$2) create(abstractC15054b, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM48644a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC15054b abstractC15054b = (AbstractC15054b) this.L$0;
            Intrinsics.needClassReification();
            C135231 c135231 = new C135231(null, abstractC15054b, null);
            Function2<Object, Continuation<? super PollingStep>, Object> function2 = this.$nextPollingStep;
            C13679a c13679aM48033d = AbstractC13524a.m48033d(null);
            this.label = 1;
            objM48644a = PollingKt.m48644a(c135231, function2, c13679aM48033d, this);
            if (objM48644a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM48644a = ((Result) obj).getValue();
        }
        return Result.m74316boximpl(objM48644a);
    }
}
