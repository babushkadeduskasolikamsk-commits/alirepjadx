package com.aliexpress.module.share.mixer;

import com.aliexpress.module.share.service.pojo.ShareChannelListResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.module.share.mixer.MixerShareDomain$requestShareChannels$1", m58029f = "MixerShareDomain.kt", m58030i = {}, m58031l = {155, 161}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerShareDomain$requestShareChannels$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<ShareChannelListResult, Unit> $success;
    int label;
    final /* synthetic */ MixerShareDomain this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.module.share.mixer.MixerShareDomain$requestShareChannels$1$1", m58029f = "MixerShareDomain.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.module.share.mixer.MixerShareDomain$requestShareChannels$1$1 */
    public static final class C80721 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShareChannelListResult $legacyModel;
        final /* synthetic */ Function1<ShareChannelListResult, Unit> $success;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C80721(Function1<? super ShareChannelListResult, Unit> function1, ShareChannelListResult shareChannelListResult, Continuation<? super C80721> continuation) {
            super(2, continuation);
            this.$success = function1;
            this.$legacyModel = shareChannelListResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C80721(this.$success, this.$legacyModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$success.invoke(this.$legacyModel);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C80721) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MixerShareDomain$requestShareChannels$1(MixerShareDomain mixerShareDomain, Function1<? super ShareChannelListResult, Unit> function1, Continuation<? super MixerShareDomain$requestShareChannels$1> continuation) {
        super(2, continuation);
        this.this$0 = mixerShareDomain;
        this.$success = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerShareDomain$requestShareChannels$1(this.this$0, this.$success, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r7, r3, r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.framework.manager.shipTo.a r7 = com.aliexpress.framework.manager.shipTo.C7940a.f24493a
            com.aliexpress.framework.manager.shipTo.ShipTo r7 = r7.mo29931b()
            com.aliexpress.framework.manager.shipTo.Country r7 = r7.getCountry()
            java.lang.String r7 = r7.getIsoCode()
            com.aliexpress.module.share.mixer.MixerShareDomain r1 = r6.this$0
            com.aliexpress.module.share.mixer.MixerShareRepository r1 = com.aliexpress.module.share.mixer.MixerShareDomain.m30309c(r1)
            r6.label = r3
            java.lang.Object r7 = r1.m30324d(r7, r6)
            if (r7 != r0) goto L3e
            goto L64
        L3e:
            com.aliexpress.module.share.mixer.GetShareChannelsResponse r7 = (com.aliexpress.module.share.mixer.GetShareChannelsResponse) r7
            if (r7 != 0) goto L45
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L45:
            com.aliexpress.module.share.service.pojo.ShareChannelListResult r1 = new com.aliexpress.module.share.service.pojo.ShareChannelListResult
            r1.<init>()
            java.util.List r7 = r7.getSharingChannels()
            r1.result = r7
            kotlinx.coroutines.c2 r7 = kotlinx.coroutines.C18527z0.m59438c()
            com.aliexpress.module.share.mixer.MixerShareDomain$requestShareChannels$1$1 r3 = new com.aliexpress.module.share.mixer.MixerShareDomain$requestShareChannels$1$1
            kotlin.jvm.functions.Function1<com.aliexpress.module.share.service.pojo.ShareChannelListResult, kotlin.Unit> r4 = r6.$success
            r5 = 0
            r3.<init>(r4, r1, r5)
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.AbstractC18380h.m58946g(r7, r3, r6)
            if (r7 != r0) goto L65
        L64:
            return r0
        L65:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.share.mixer.MixerShareDomain$requestShareChannels$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerShareDomain$requestShareChannels$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
