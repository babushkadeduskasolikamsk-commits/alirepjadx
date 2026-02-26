package com.aliexpress.aer.affiliate.tracker.repository;

import com.alibaba.wireless.security.SecExceptionCode;
import fr.InterfaceC14535a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$handleAffiliateRedirect$1", m58029f = "TrafficRedirectProcessor.kt", m58030i = {0, 1}, m58031l = {113, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR, SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR}, m58032m = "invokeSuspend", m58033n = {"currentUrl", "currentUrl"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class TrafficRedirectProcessor$handleAffiliateRedirect$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC14535a $callback;
    final /* synthetic */ String $url;
    Object L$0;
    int label;
    final /* synthetic */ TrafficRedirectProcessor this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$handleAffiliateRedirect$1$1", m58029f = "TrafficRedirectProcessor.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$handleAffiliateRedirect$1$1 */
    public static final class C46131 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC14535a $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C46131(InterfaceC14535a interfaceC14535a, Continuation<? super C46131> continuation) {
            super(2, continuation);
            this.$callback = interfaceC14535a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C46131(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$callback.onError();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C46131) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$handleAffiliateRedirect$1$2", m58029f = "TrafficRedirectProcessor.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$handleAffiliateRedirect$1$2 */
    public static final class C46142 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC14535a $callback;
        final /* synthetic */ Ref.ObjectRef<String> $currentUrl;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ TrafficRedirectProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C46142(Ref.ObjectRef<String> objectRef, String str, TrafficRedirectProcessor trafficRedirectProcessor, InterfaceC14535a interfaceC14535a, Continuation<? super C46142> continuation) {
            super(2, continuation);
            this.$currentUrl = objectRef;
            this.$url = str;
            this.this$0 = trafficRedirectProcessor;
            this.$callback = interfaceC14535a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C46142(this.$currentUrl, this.$url, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$currentUrl.element, this.$url)) {
                TrafficRedirectProcessor.m19319h(this.this$0, null, "Redirect was not received for '" + this.$url + "'", 1, null);
                this.$callback.onError();
            } else {
                this.$callback.mo19312a(this.$currentUrl.element);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C46142) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrafficRedirectProcessor$handleAffiliateRedirect$1(String str, TrafficRedirectProcessor trafficRedirectProcessor, InterfaceC14535a interfaceC14535a, Continuation<? super TrafficRedirectProcessor$handleAffiliateRedirect$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = trafficRedirectProcessor;
        this.$callback = interfaceC14535a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrafficRedirectProcessor$handleAffiliateRedirect$1(this.$url, this.this$0, this.$callback, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0107, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r15, r0, r14) != r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0127, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r15, r8, r14) == r1) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[Catch: Exception -> 0x0033, TRY_ENTER, TryCatch #0 {Exception -> 0x0033, blocks: (B:13:0x002d, B:43:0x00c7, B:23:0x0059, B:25:0x0069, B:28:0x007e, B:30:0x0090, B:32:0x009a, B:34:0x00a0, B:37:0x00aa, B:38:0x00ad, B:39:0x00b2, B:40:0x00b3, B:45:0x00d5, B:47:0x00dd, B:50:0x00e3, B:51:0x00e7, B:52:0x00ec, B:18:0x003b), top: B:63:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090 A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:13:0x002d, B:43:0x00c7, B:23:0x0059, B:25:0x0069, B:28:0x007e, B:30:0x0090, B:32:0x009a, B:34:0x00a0, B:37:0x00aa, B:38:0x00ad, B:39:0x00b2, B:40:0x00b3, B:45:0x00d5, B:47:0x00dd, B:50:0x00e3, B:51:0x00e7, B:52:0x00ec, B:18:0x003b), top: B:63:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5 A[Catch: Exception -> 0x0033, TryCatch #0 {Exception -> 0x0033, blocks: (B:13:0x002d, B:43:0x00c7, B:23:0x0059, B:25:0x0069, B:28:0x007e, B:30:0x0090, B:32:0x009a, B:34:0x00a0, B:37:0x00aa, B:38:0x00ad, B:39:0x00b2, B:40:0x00b3, B:45:0x00d5, B:47:0x00dd, B:50:0x00e3, B:51:0x00e7, B:52:0x00ec, B:18:0x003b), top: B:63:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010d  */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008e -> B:21:0x004d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00aa -> B:21:0x004d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c4 -> B:43:0x00c7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$handleAffiliateRedirect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TrafficRedirectProcessor$handleAffiliateRedirect$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
