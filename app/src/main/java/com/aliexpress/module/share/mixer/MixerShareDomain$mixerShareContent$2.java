package com.aliexpress.module.share.mixer;

import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p166dt.AbstractC14079b;
import p364kf.C17759a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContent$2", m58029f = "MixerShareDomain.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerShareDomain$mixerShareContent$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC8075c $callback;
    final /* synthetic */ Object $result;
    final /* synthetic */ AbstractC14079b $shareUnit;
    final /* synthetic */ ShareMessage $targetMessage;
    int label;
    final /* synthetic */ MixerShareDomain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerShareDomain$mixerShareContent$2(MixerShareDomain mixerShareDomain, Object obj, ShareMessage shareMessage, AbstractC14079b abstractC14079b, InterfaceC8075c interfaceC8075c, Continuation<? super MixerShareDomain$mixerShareContent$2> continuation) {
        super(2, continuation);
        this.this$0 = mixerShareDomain;
        this.$result = obj;
        this.$targetMessage = shareMessage;
        this.$shareUnit = abstractC14079b;
        this.$callback = interfaceC8075c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerShareDomain$mixerShareContent$2(this.this$0, this.$result, this.$targetMessage, this.$shareUnit, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (C17759a.m57865t0()) {
            MixerShareDomain mixerShareDomain = this.this$0;
            Object obj2 = this.$result;
            mixerShareDomain.m30315h(obj2 instanceof Response ? (Response) obj2 : null, this.$targetMessage, this.$shareUnit, this.$callback);
        } else {
            MixerShareDomain mixerShareDomain2 = this.this$0;
            Object obj3 = this.$result;
            mixerShareDomain2.m30316i(obj3 instanceof BusinessResult ? (BusinessResult) obj3 : null, this.$targetMessage, this.$shareUnit, this.$callback);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerShareDomain$mixerShareContent$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
