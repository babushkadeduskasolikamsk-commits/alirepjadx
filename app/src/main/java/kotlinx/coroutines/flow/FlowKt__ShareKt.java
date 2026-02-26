package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18514w;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class FlowKt__ShareKt {
    /* renamed from: a */
    public static final InterfaceC18287a1 m58697a(InterfaceC18367v0 interfaceC18367v0) {
        return new C18371x0(interfaceC18367v0, null);
    }

    /* renamed from: b */
    public static final InterfaceC18308h1 m58698b(InterfaceC18369w0 interfaceC18369w0) {
        return new C18373y0(interfaceC18369w0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlinx.coroutines.flow.C18296d1 m58699c(kotlinx.coroutines.flow.InterfaceC18294d r7, int r8) {
        /*
            kotlinx.coroutines.channels.g$b r0 = kotlinx.coroutines.channels.InterfaceC18210g.f53361n0
            int r0 = r0.m58541a()
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof kotlinx.coroutines.flow.internal.ChannelFlow
            if (r1 == 0) goto L3c
            r1 = r7
            kotlinx.coroutines.flow.internal.ChannelFlow r1 = (kotlinx.coroutines.flow.internal.ChannelFlow) r1
            kotlinx.coroutines.flow.d r2 = r1.mo58760k()
            if (r2 == 0) goto L3c
            kotlinx.coroutines.flow.d1 r7 = new kotlinx.coroutines.flow.d1
            int r3 = r1.f53519b
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            kotlinx.coroutines.channels.BufferOverflow r4 = r1.f53520c
            kotlinx.coroutines.channels.BufferOverflow r5 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = 0
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            kotlinx.coroutines.channels.BufferOverflow r8 = r1.f53520c
            kotlin.coroutines.CoroutineContext r1 = r1.f53518a
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            kotlinx.coroutines.flow.d1 r8 = new kotlinx.coroutines.flow.d1
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt.m58699c(kotlinx.coroutines.flow.d, int):kotlinx.coroutines.flow.d1");
    }

    /* renamed from: d */
    public static final InterfaceC18512v1 m58700d(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, InterfaceC18294d interfaceC18294d, InterfaceC18367v0 interfaceC18367v0, InterfaceC18299e1 interfaceC18299e1, Object obj) {
        return AbstractC18380h.m58942c(interfaceC18448n0, coroutineContext, Intrinsics.areEqual(interfaceC18299e1, InterfaceC18299e1.f53512a.m58775a()) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(interfaceC18299e1, interfaceC18294d, interfaceC18367v0, obj, null));
    }

    /* renamed from: e */
    public static final void m58701e(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, InterfaceC18294d interfaceC18294d, InterfaceC18514w interfaceC18514w) {
        AbstractC18431j.m59116d(interfaceC18448n0, coroutineContext, null, new FlowKt__ShareKt$launchSharingDeferred$1(interfaceC18294d, interfaceC18514w, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m58702f(kotlinx.coroutines.flow.InterfaceC18294d r4, kotlinx.coroutines.InterfaceC18448n0 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1 r0 = (kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1 r0 = new kotlinx.coroutines.flow.FlowKt__ShareKt$stateIn$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.d1 r4 = m58699c(r4, r3)
            kotlin.coroutines.CoroutineContext r6 = r5.getCoroutineContext()
            kotlinx.coroutines.v1$b r2 = kotlinx.coroutines.InterfaceC18512v1.f53781m0
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            kotlinx.coroutines.v1 r6 = (kotlinx.coroutines.InterfaceC18512v1) r6
            kotlinx.coroutines.w r6 = kotlinx.coroutines.AbstractC18522y.m59428a(r6)
            kotlin.coroutines.CoroutineContext r2 = r4.f53511d
            kotlinx.coroutines.flow.d r4 = r4.f53508a
            m58701e(r5, r2, r4, r6)
            r0.label = r3
            java.lang.Object r6 = r6.mo59218k(r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.getValue()
            kotlin.ResultKt.throwOnFailure(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt.m58702f(kotlinx.coroutines.flow.d, kotlinx.coroutines.n0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public static final InterfaceC18308h1 m58703g(InterfaceC18294d interfaceC18294d, InterfaceC18448n0 interfaceC18448n0, InterfaceC18299e1 interfaceC18299e1, Object obj) {
        C18296d1 c18296d1M58699c = m58699c(interfaceC18294d, 1);
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(obj);
        return new C18373y0(interfaceC18369w0M58842a, m58700d(interfaceC18448n0, c18296d1M58699c.f53511d, c18296d1M58699c.f53508a, interfaceC18369w0M58842a, interfaceC18299e1, obj));
    }
}
