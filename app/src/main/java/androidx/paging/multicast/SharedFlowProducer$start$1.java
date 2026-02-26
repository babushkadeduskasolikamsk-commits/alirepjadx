package androidx.paging.multicast;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"T", "Lkotlinx/coroutines/n0;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
@DebugMetadata(m58028c = "androidx.paging.multicast.SharedFlowProducer$start$1", m58029f = "SharedFlowProducer.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_MAX_APP_NUM, 80, 80}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes3.dex */
public final class SharedFlowProducer$start$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SharedFlowProducer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedFlowProducer$start$1(SharedFlowProducer sharedFlowProducer, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sharedFlowProducer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new SharedFlowProducer$start$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((SharedFlowProducer$start$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r6.invoke(r1, r5) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r1.invoke(r3, r5) != r0) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.paging.multicast.SharedFlowProducer] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L25
            if (r1 == r3) goto L21
            if (r1 == r2) goto L19
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            java.lang.Object r0 = r5.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6f
            goto L6f
        L21:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            goto L53
        L25:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L29
            goto L3d
        L29:
            r6 = move-exception
            goto L56
        L2b:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.paging.multicast.SharedFlowProducer r6 = r5.this$0     // Catch: java.lang.Throwable -> L29
            kotlinx.coroutines.v1 r6 = androidx.paging.multicast.SharedFlowProducer.m11269a(r6)     // Catch: java.lang.Throwable -> L29
            r5.label = r4     // Catch: java.lang.Throwable -> L29
            java.lang.Object r6 = r6.mo58242S(r5)     // Catch: java.lang.Throwable -> L29
            if (r6 != r0) goto L3d
            goto L6d
        L3d:
            androidx.paging.multicast.SharedFlowProducer r6 = r5.this$0     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            kotlin.jvm.functions.Function2 r6 = androidx.paging.multicast.SharedFlowProducer.m11270b(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            androidx.paging.multicast.ChannelManager$b$b$b r1 = new androidx.paging.multicast.ChannelManager$b$b$b     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            androidx.paging.multicast.SharedFlowProducer r2 = r5.this$0     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            r1.<init>(r2)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            r5.label = r3     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            java.lang.Object r6 = r6.invoke(r1, r5)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L53
            if (r6 != r0) goto L53
            goto L6d
        L53:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L56:
            androidx.paging.multicast.SharedFlowProducer r1 = r5.this$0     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            kotlin.jvm.functions.Function2 r1 = androidx.paging.multicast.SharedFlowProducer.m11270b(r1)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            androidx.paging.multicast.ChannelManager$b$b$b r3 = new androidx.paging.multicast.ChannelManager$b$b$b     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            androidx.paging.multicast.SharedFlowProducer r4 = r5.this$0     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            r3.<init>(r4)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            r5.L$0 = r6     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            r5.label = r2     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            java.lang.Object r1 = r1.invoke(r3, r5)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L6e
            if (r1 != r0) goto L6e
        L6d:
            return r0
        L6e:
            r0 = r6
        L6f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.multicast.SharedFlowProducer$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
