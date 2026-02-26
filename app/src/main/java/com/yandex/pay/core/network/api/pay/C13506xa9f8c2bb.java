package com.yandex.pay.core.network.api.pay;

import android.support.v4.media.AbstractC0272a;
import com.yandex.pay.core.network.models.CheckTrxResponseDto;
import com.yandex.pay.core.network.polling.C13679a;
import com.yandex.pay.core.network.polling.PollingKt;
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
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"T", "Lh70/b;", "req", "Lkotlin/Result;", "<anonymous>", "(Lh70/b;)Lkotlin/Result;", "com/yandex/pay/core/network/api/pay/YPayApiImpl$sendPollingRequest$2"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl$sendPollingRequest$2", m58029f = "YPayApiImpl.kt", m58030i = {}, m58031l = {200}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* renamed from: com.yandex.pay.core.network.api.pay.YPayApiImpl$checkTransaction-xehiaaw$$inlined$sendPollingRequest-0E7RQCE$1 */
/* loaded from: classes4.dex */
public final class C13506xa9f8c2bb extends SuspendLambda implements Function2<AbstractC15054b, Continuation<? super Result<? extends CheckTrxResponseDto>>, Object> {
    final /* synthetic */ Function2 $nextPollingStep;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13524a this$0;

    @Metadata(m57990d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¨\u0006\u0002"}, m57991d2 = {"<anonymous>", "T", "com/yandex/pay/core/network/api/pay/YPayApiImpl$sendPollingRequest$2$1"}, m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl$sendPollingRequest$2$1", m58029f = "YPayApiImpl.kt", m58030i = {0}, m58031l = {242}, m58032m = "invokeSuspend", m58033n = {"this_$iv"}, m58034s = {"L$0"})
    @SourceDebugExtension({"SMAP\nYPayApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendPollingRequest$2$1\n+ 2 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl\n+ 3 Serializer.kt\ncom/yandex/pay/core/network/serializer/SerializerKt\n*L\n1#1,241:1\n215#2,11:242\n22#3:253\n14#3,9:254\n*S KotlinDebug\n*F\n+ 1 YPayApiImpl.kt\ncom/yandex/pay/core/network/api/pay/YPayApiImpl$sendPollingRequest$2$1\n*L\n201#1:242,11\n201#1:253\n201#1:254,9\n*E\n"})
    /* renamed from: com.yandex.pay.core.network.api.pay.YPayApiImpl$checkTransaction-xehiaaw$$inlined$sendPollingRequest-0E7RQCE$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super CheckTrxResponseDto>, Object> {
        final /* synthetic */ AbstractC15054b $req;
        Object L$0;
        int label;
        final /* synthetic */ AbstractC13524a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractC13524a abstractC13524a, AbstractC15054b abstractC15054b, Continuation continuation) {
            super(1, continuation);
            this.$req = abstractC15054b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(null, this.$req, continuation);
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
        public final Object invoke(Continuation<? super CheckTrxResponseDto> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13506xa9f8c2bb(Function2 function2, AbstractC13524a abstractC13524a, Continuation continuation) {
        super(2, continuation);
        this.$nextPollingStep = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C13506xa9f8c2bb c13506xa9f8c2bb = new C13506xa9f8c2bb(this.$nextPollingStep, null, continuation);
        c13506xa9f8c2bb.L$0 = obj;
        return c13506xa9f8c2bb;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC15054b abstractC15054b, Continuation<? super Result<? extends CheckTrxResponseDto>> continuation) {
        return ((C13506xa9f8c2bb) create(abstractC15054b, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM48644a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, (AbstractC15054b) this.L$0, null);
            Function2 function2 = this.$nextPollingStep;
            C13679a c13679aM48033d = AbstractC13524a.m48033d(null);
            this.label = 1;
            objM48644a = PollingKt.m48644a(anonymousClass1, function2, c13679aM48033d, this);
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
