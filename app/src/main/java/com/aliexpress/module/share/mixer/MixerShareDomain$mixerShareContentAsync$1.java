package com.aliexpress.module.share.mixer;

import com.aliexpress.module.share.service.pojo.message.ShareMessage;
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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.module.share.mixer.MixerShareDomain$mixerShareContentAsync$1", m58029f = "MixerShareDomain.kt", m58030i = {}, m58031l = {143}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerShareDomain$mixerShareContentAsync$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC8075c $callback;
    final /* synthetic */ AbstractC14079b $shareUnit;
    final /* synthetic */ ShareMessage $targetMessage;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ MixerShareDomain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerShareDomain$mixerShareContentAsync$1(MixerShareDomain mixerShareDomain, AbstractC14079b abstractC14079b, InterfaceC8075c interfaceC8075c, ShareMessage shareMessage, String str, Continuation<? super MixerShareDomain$mixerShareContentAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = mixerShareDomain;
        this.$shareUnit = abstractC14079b;
        this.$callback = interfaceC8075c;
        this.$targetMessage = shareMessage;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerShareDomain$mixerShareContentAsync$1(this.this$0, this.$shareUnit, this.$callback, this.$targetMessage, this.$url, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            MixerShareDomain mixerShareDomain = this.this$0;
            AbstractC14079b abstractC14079b = this.$shareUnit;
            InterfaceC8075c interfaceC8075c = this.$callback;
            ShareMessage shareMessage = this.$targetMessage;
            String str = this.$url;
            this.label = 1;
            if (mixerShareDomain.m30317k(abstractC14079b, interfaceC8075c, shareMessage, str, this) == coroutine_suspended) {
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
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerShareDomain$mixerShareContentAsync$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
