package com.aliexpress.aer.affiliate.tracker.repository;

import com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$launchTrafficRedirect$1", m58029f = "TrafficRedirectProcessor.kt", m58030i = {}, m58031l = {198, 206}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class TrafficRedirectProcessor$launchTrafficRedirect$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appSrc;
    final /* synthetic */ Function1<TrafficRedirectResponse, Unit> $complete;
    final /* synthetic */ String $referer;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ TrafficRedirectProcessor this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$launchTrafficRedirect$1$1", m58029f = "TrafficRedirectProcessor.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$launchTrafficRedirect$1$1 */
    public static final class C46151 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<TrafficRedirectResponse, Unit> $complete;
        final /* synthetic */ TrafficRedirectResponse $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C46151(Function1<? super TrafficRedirectResponse, Unit> function1, TrafficRedirectResponse trafficRedirectResponse, Continuation<? super C46151> continuation) {
            super(2, continuation);
            this.$complete = function1;
            this.$data = trafficRedirectResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C46151(this.$complete, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<TrafficRedirectResponse, Unit> function1 = this.$complete;
            if (function1 != null) {
                function1.invoke(this.$data);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C46151) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TrafficRedirectProcessor$launchTrafficRedirect$1(TrafficRedirectProcessor trafficRedirectProcessor, String str, String str2, String str3, Function1<? super TrafficRedirectResponse, Unit> function1, Continuation<? super TrafficRedirectProcessor$launchTrafficRedirect$1> continuation) {
        super(2, continuation);
        this.this$0 = trafficRedirectProcessor;
        this.$url = str;
        this.$referer = str2;
        this.$appSrc = str3;
        this.$complete = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrafficRedirectProcessor$launchTrafficRedirect$1(this.this$0, this.$url, this.$referer, this.$appSrc, this.$complete, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r1, r3, r7) != r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6a
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L1f
            goto L39
        L1f:
            goto L53
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor r8 = r7.this$0     // Catch: java.lang.Exception -> L1f
            com.aliexpress.aer.affiliate.tracker.repository.a r8 = com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor.m19318b(r8)     // Catch: java.lang.Exception -> L1f
            java.lang.String r1 = r7.$url     // Catch: java.lang.Exception -> L1f
            java.lang.String r5 = r7.$referer     // Catch: java.lang.Exception -> L1f
            java.lang.String r6 = r7.$appSrc     // Catch: java.lang.Exception -> L1f
            r7.label = r3     // Catch: java.lang.Exception -> L1f
            java.lang.Object r8 = r8.mo19314b(r1, r5, r6, r7)     // Catch: java.lang.Exception -> L1f
            if (r8 != r0) goto L39
            goto L69
        L39:
            com.aliexpress.aer.affiliate.tracker.repository.b r8 = (com.aliexpress.aer.affiliate.tracker.repository.AbstractC4617b) r8     // Catch: java.lang.Exception -> L1f
            boolean r1 = r8 instanceof com.aliexpress.aer.affiliate.tracker.repository.AbstractC4617b.a     // Catch: java.lang.Exception -> L1f
            if (r1 == 0) goto L40
            goto L53
        L40:
            boolean r1 = r8 instanceof com.aliexpress.aer.affiliate.tracker.repository.AbstractC4617b.b     // Catch: java.lang.Exception -> L1f
            if (r1 == 0) goto L4d
            com.aliexpress.aer.affiliate.tracker.repository.b$b r8 = (com.aliexpress.aer.affiliate.tracker.repository.AbstractC4617b.b) r8     // Catch: java.lang.Exception -> L1f
            java.lang.Object r8 = r8.m19339a()     // Catch: java.lang.Exception -> L1f
            com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse r8 = (com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse) r8     // Catch: java.lang.Exception -> L1f
            goto L54
        L4d:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L1f
            r8.<init>()     // Catch: java.lang.Exception -> L1f
            throw r8     // Catch: java.lang.Exception -> L1f
        L53:
            r8 = r4
        L54:
            com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor r1 = r7.this$0
            kotlinx.coroutines.i0 r1 = com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor.m19317a(r1)
            com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$launchTrafficRedirect$1$1 r3 = new com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$launchTrafficRedirect$1$1
            kotlin.jvm.functions.Function1<com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse, kotlin.Unit> r5 = r7.$complete
            r3.<init>(r5, r8, r4)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.AbstractC18380h.m58946g(r1, r3, r7)
            if (r8 != r0) goto L6a
        L69:
            return r0
        L6a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$launchTrafficRedirect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TrafficRedirectProcessor$launchTrafficRedirect$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
