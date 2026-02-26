package androidx.paging;

import androidx.paging.PageFetcherSnapshot$pageEventFlow$1;
import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1 */
/* loaded from: classes3.dex */
public final class C2308x5e48bbd2 implements InterfaceC18297e {

    /* renamed from: a */
    public final /* synthetic */ PageFetcherSnapshot$pageEventFlow$1.C23132 f8389a;

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@¨\u0006\u0007"}, m57991d2 = {"emit", "", "T", "value", "continuation", "Lkotlin/coroutines/Continuation;", "", "kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3$emit$1"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1", m58029f = "PageFetcherSnapshot.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR}, m58032m = "emit", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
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
            return C2308x5e48bbd2.this.emit(null, this);
        }
    }

    public C2308x5e48bbd2(PageFetcherSnapshot$pageEventFlow$1.C23132 c23132) {
        this.f8389a = c23132;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.C2308x5e48bbd2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1 r0 = (androidx.paging.C2308x5e48bbd2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1 r0 = new androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.paging.PageEvent r5 = (androidx.paging.PageEvent) r5
            androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2 r6 = r4.f8389a     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L43
            androidx.paging.k1 r6 = r6.$this_cancelableChannelFlow     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L43
            r0.label = r3     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L43
            java.lang.Object r5 = r6.mo11151B(r5, r0)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L43
            if (r5 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C2308x5e48bbd2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
