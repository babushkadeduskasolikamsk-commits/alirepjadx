package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class FlowKt__LimitKt {

    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$a */
    public static final class C18252a implements InterfaceC18294d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18294d f53433a;

        /* renamed from: b */
        public final /* synthetic */ int f53434b;

        public C18252a(InterfaceC18294d interfaceC18294d, int i11) {
            this.f53433a = interfaceC18294d;
            this.f53434b = i11;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18294d
        /* renamed from: a */
        public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
            Object objMo7947a = this.f53433a.mo7947a(new FlowKt__LimitKt$drop$2$1(new Ref.IntRef(), this.f53434b, interfaceC18297e), continuation);
            return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
        }
    }

    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$b */
    public static final class C18253b implements InterfaceC18294d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18294d f53435a;

        /* renamed from: b */
        public final /* synthetic */ Function2 f53436b;

        public C18253b(InterfaceC18294d interfaceC18294d, Function2 function2) {
            this.f53435a = interfaceC18294d;
            this.f53436b = function2;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18294d
        /* renamed from: a */
        public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
            Object objMo7947a = this.f53435a.mo7947a(new FlowKt__LimitKt$dropWhile$1$1(new Ref.BooleanRef(), interfaceC18297e, this.f53436b), continuation);
            return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m58670b(kotlinx.coroutines.flow.InterfaceC18294d r4, kotlin.jvm.functions.Function2 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1 r4 = (kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
            goto L56
        L2d:
            r5 = move-exception
            goto L4c
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1 r6 = new kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1
            r6.<init>(r5)
            r0.L$0 = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4a
            r0.label = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4a
            java.lang.Object r4 = r4.mo7947a(r6, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4a
            if (r4 != r1) goto L56
            return r1
        L4a:
            r5 = move-exception
            r4 = r6
        L4c:
            kotlinx.coroutines.flow.internal.AbstractC18326h.m58873a(r5, r4)
            kotlin.coroutines.CoroutineContext r4 = r0.getContext()
            kotlinx.coroutines.AbstractC18520x1.m59422i(r4)
        L56:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt.m58670b(kotlinx.coroutines.flow.d, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public static final InterfaceC18294d m58671c(InterfaceC18294d interfaceC18294d, int i11) {
        if (i11 >= 0) {
            return new C18252a(interfaceC18294d, i11);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i11).toString());
    }

    /* renamed from: d */
    public static final InterfaceC18294d m58672d(InterfaceC18294d interfaceC18294d, Function2 function2) {
        return new C18253b(interfaceC18294d, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m58673e(kotlinx.coroutines.flow.InterfaceC18297e r4, java.lang.Object r5, java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L41
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlinx.coroutines.flow.internal.AbortFlowException r4 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt.m58673e(kotlinx.coroutines.flow.e, java.lang.Object, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public static final InterfaceC18294d m58674f(InterfaceC18294d interfaceC18294d, Function2 function2) {
        return new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1(interfaceC18294d, function2);
    }
}
