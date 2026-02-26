package androidx.paging;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.InterfaceC18297e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1 */
/* loaded from: classes3.dex */
public final class C2298x8e1fc4b5 implements InterfaceC18297e {

    /* renamed from: a */
    public final /* synthetic */ PageFetcher$injectRemoteEvents$1 f8361a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC2372k1 f8362b;

    /* renamed from: c */
    public final /* synthetic */ C2406t f8363c;

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096@¨\u0006\u0007"}, m57991d2 = {"emit", "", "T", "value", "continuation", "Lkotlin/coroutines/Continuation;", "", "kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3$emit$1"}, m57992k = 3, m57993mv = {1, 4, 2})
    @DebugMetadata(m58028c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1", m58029f = "PageFetcher.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, 147, 155}, m58032m = "emit", m58033n = {}, m58034s = {})
    /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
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
            return C2298x8e1fc4b5.this.emit(null, this);
        }
    }

    public C2298x8e1fc4b5(PageFetcher$injectRemoteEvents$1 pageFetcher$injectRemoteEvents$1, InterfaceC2372k1 interfaceC2372k1, C2406t c2406t) {
        this.f8361a = pageFetcher$injectRemoteEvents$1;
        this.f8362b = interfaceC2372k1;
        this.f8363c = c2406t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
    
        if (r1.mo11151B(r4, r2) == r3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
    
        if (r4.mo11151B(r1, r2) == r3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        if (r4.mo11151B(r1, r2) == r3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof androidx.paging.C2298x8e1fc4b5.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r1
            androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1$1 r2 = (androidx.paging.C2298x8e1fc4b5.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1$1 r2 = new androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1$1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 3
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L3d
            if (r4 == r7) goto L38
            if (r4 == r6) goto L38
            if (r4 != r5) goto L30
            goto L38
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lc7
        L3d:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = r17
            androidx.paging.PageEvent r1 = (androidx.paging.PageEvent) r1
            boolean r4 = r1 instanceof androidx.paging.PageEvent.Insert
            if (r4 == 0) goto L82
            androidx.paging.t r4 = r0.f8363c
            r8 = r1
            androidx.paging.PageEvent$Insert r8 = (androidx.paging.PageEvent.Insert) r8
            androidx.paging.d r1 = r8.m11001j()
            androidx.paging.r r1 = r1.m11184f()
            androidx.paging.PageFetcher$injectRemoteEvents$1 r5 = r0.f8361a
            androidx.paging.g1 r5 = r5.$accessor
            kotlinx.coroutines.flow.h1 r5 = r5.getState()
            java.lang.Object r5 = r5.getValue()
            androidx.paging.r r5 = (androidx.paging.C2402r) r5
            r4.m11334f(r1, r5)
            androidx.paging.k1 r1 = r0.f8362b
            androidx.paging.t r4 = r0.f8363c
            androidx.paging.d r13 = r4.m11336h()
            r14 = 15
            r15 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            androidx.paging.PageEvent$Insert r4 = androidx.paging.PageEvent.Insert.m10999i(r8, r9, r10, r11, r12, r13, r14, r15)
            r2.label = r7
            java.lang.Object r1 = r1.mo11151B(r4, r2)
            if (r1 != r3) goto Lc7
            goto Lc6
        L82:
            boolean r4 = r1 instanceof androidx.paging.PageEvent.C2295a
            if (r4 == 0) goto La4
            androidx.paging.t r4 = r0.f8363c
            r5 = r1
            androidx.paging.PageEvent$a r5 = (androidx.paging.PageEvent.C2295a) r5
            androidx.paging.LoadType r5 = r5.m11010g()
            androidx.paging.p$c$a r7 = androidx.paging.AbstractC2397p.c.f8588d
            androidx.paging.p$c r7 = r7.m11310b()
            r8 = 0
            r4.m11335g(r5, r8, r7)
            androidx.paging.k1 r4 = r0.f8362b
            r2.label = r6
            java.lang.Object r1 = r4.mo11151B(r1, r2)
            if (r1 != r3) goto Lc7
            goto Lc6
        La4:
            boolean r4 = r1 instanceof androidx.paging.PageEvent.C2296b
            if (r4 == 0) goto Lc7
            androidx.paging.t r4 = r0.f8363c
            r6 = r1
            androidx.paging.PageEvent$b r6 = (androidx.paging.PageEvent.C2296b) r6
            androidx.paging.LoadType r7 = r6.m11017i()
            boolean r8 = r6.m11015g()
            androidx.paging.p r6 = r6.m11016h()
            r4.m11335g(r7, r8, r6)
            androidx.paging.k1 r4 = r0.f8362b
            r2.label = r5
            java.lang.Object r1 = r4.mo11151B(r1, r2)
            if (r1 != r3) goto Lc7
        Lc6:
            return r3
        Lc7:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C2298x8e1fc4b5.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
