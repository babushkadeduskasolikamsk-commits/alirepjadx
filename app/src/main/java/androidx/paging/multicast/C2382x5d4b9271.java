package androidx.paging.multicast;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.accs.utl.BaseMonitor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: androidx.paging.multicast.SharedFlowProducer$collectionJob$1$invokeSuspend$$inlined$collect$1 */
/* loaded from: classes3.dex */
public final class C2382x5d4b9271 implements InterfaceC18297e {

    /* renamed from: a */
    public final /* synthetic */ SharedFlowProducer$collectionJob$1 f8569a;

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@¨\u0006\u0007"}, m57991d2 = {"emit", "", "T", "value", "continuation", "Lkotlin/coroutines/Continuation;", "", "kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3$emit$1"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.multicast.SharedFlowProducer$collectionJob$1$invokeSuspend$$inlined$collect$1", m58029f = "SharedFlowProducer.kt", m58030i = {0}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, 141}, m58032m = "emit", m58033n = {BaseMonitor.COUNT_ACK}, m58034s = {"L$0"})
    /* renamed from: androidx.paging.multicast.SharedFlowProducer$collectionJob$1$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C2382x5d4b9271.this.emit(null, this);
        }
    }

    public C2382x5d4b9271(SharedFlowProducer$collectionJob$1 sharedFlowProducer$collectionJob$1) {
        this.f8569a = sharedFlowProducer$collectionJob$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r8.mo59218k(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.paging.multicast.C2382x5d4b9271.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.paging.multicast.SharedFlowProducer$collectionJob$1$invokeSuspend$$inlined$collect$1$1 r0 = (androidx.paging.multicast.C2382x5d4b9271.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.multicast.SharedFlowProducer$collectionJob$1$invokeSuspend$$inlined$collect$1$1 r0 = new androidx.paging.multicast.SharedFlowProducer$collectionJob$1$invokeSuspend$$inlined$collect$1$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.w r8 = (kotlinx.coroutines.InterfaceC18514w) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5d
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.w r9 = kotlinx.coroutines.AbstractC18522y.m59429b(r4, r5, r4)
            androidx.paging.multicast.SharedFlowProducer$collectionJob$1 r2 = r7.f8569a
            androidx.paging.multicast.SharedFlowProducer r2 = r2.this$0
            kotlin.jvm.functions.Function2 r2 = androidx.paging.multicast.SharedFlowProducer.m11270b(r2)
            androidx.paging.multicast.ChannelManager$b$b$c r6 = new androidx.paging.multicast.ChannelManager$b$b$c
            r6.<init>(r8, r9)
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r8 = r2.invoke(r6, r0)
            if (r8 != r1) goto L5c
            goto L67
        L5c:
            r8 = r9
        L5d:
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r8 = r8.mo59218k(r0)
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.C2382x5d4b9271.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
