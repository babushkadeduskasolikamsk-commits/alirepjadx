package com.aliexpress.aer.core.utils.summer;

import ck.AbstractC3706a;
import ki0.C17776a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import p754xq.C23030d;
import summer.state.InterfaceC21636a;
import summer.state.InterfaceC21637b;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public abstract class LoadingViewKt {

    /* renamed from: com.aliexpress.aer.core.utils.summer.LoadingViewKt$a */
    public static final class C5302a implements InterfaceC21636a {

        /* renamed from: a */
        public final /* synthetic */ Object f18361a;

        public C5302a(Object obj) {
            this.f18361a = obj;
        }

        @Override // summer.state.InterfaceC21636a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo21589b(Object obj, Object obj2, KProperty property, Void r42, InterfaceC21637b strategy) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(strategy, "strategy");
        }

        @Override // summer.state.InterfaceC21636a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo21588a(Object obj, Object obj2, KProperty property, KMutableProperty0 kMutableProperty0, Object view, Void r62, InterfaceC21637b strategy) {
            Intrinsics.checkNotNullParameter(property, "property");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            if (obj != this.f18361a) {
                C23030d.m72944c(view, null);
            }
        }
    }

    /* renamed from: a */
    public static final InterfaceC5308f m21583a(AbstractC3706a abstractC3706a, boolean z11) {
        Intrinsics.checkNotNullParameter(abstractC3706a, "<this>");
        return new LoadingViewKt$loadingViewProxy$1(abstractC3706a, z11);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC5308f m21584b(AbstractC3706a abstractC3706a, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m21583a(abstractC3706a, z11);
    }

    /* renamed from: c */
    public static final StateProxy.C21635a m21585c(AbstractC3706a abstractC3706a, Function1 function1, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(abstractC3706a, "<this>");
        return abstractC3706a.mo69295E(function1, obj, new C17776a(), null, new C5302a(obj2));
    }

    /* renamed from: d */
    public static /* synthetic */ StateProxy.C21635a m21586d(AbstractC3706a abstractC3706a, Function1 function1, Object obj, Object obj2, int i11, Object obj3) {
        if ((i11 & 1) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            obj2 = obj;
        }
        return m21585c(abstractC3706a, function1, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, summer.g] */
    /* JADX WARN: Type inference failed for: r5v1, types: [summer.g] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, kotlin.Unit] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m21587e(summer.InterfaceC21632g r5, kotlin.jvm.functions.Function1 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.aliexpress.aer.core.utils.summer.LoadingViewKt$withLoading$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.utils.summer.LoadingViewKt$withLoading$1 r0 = (com.aliexpress.aer.core.utils.summer.LoadingViewKt$withLoading$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.utils.summer.LoadingViewKt$withLoading$1 r0 = new com.aliexpress.aer.core.utils.summer.LoadingViewKt$withLoading$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r5 = r0.L$0
            summer.g r5 = (summer.InterfaceC21632g) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2e
            goto L4f
        L2e:
            r6 = move-exception
            goto L5b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r5.mo19562h()
            com.aliexpress.aer.core.utils.summer.f r7 = (com.aliexpress.aer.core.utils.summer.InterfaceC5308f) r7
            r7.setLoading(r4)
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L4f
            return r1
        L4f:
            java.lang.Object r5 = r5.mo19562h()
            com.aliexpress.aer.core.utils.summer.f r5 = (com.aliexpress.aer.core.utils.summer.InterfaceC5308f) r5
            r5.setLoading(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L5b:
            java.lang.Object r5 = r5.mo19562h()
            com.aliexpress.aer.core.utils.summer.f r5 = (com.aliexpress.aer.core.utils.summer.InterfaceC5308f) r5
            r5.setLoading(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.utils.summer.LoadingViewKt.m21587e(summer.g, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
