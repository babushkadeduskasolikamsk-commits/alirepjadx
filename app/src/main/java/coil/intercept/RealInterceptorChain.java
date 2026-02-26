package coil.intercept;

import coil.InterfaceC3730b;
import coil.intercept.InterfaceC3779a;
import coil.request.C3795g;
import coil.request.C3797i;
import coil.size.C3813g;
import java.util.List;

/* loaded from: classes3.dex */
public final class RealInterceptorChain implements InterfaceC3779a.a {

    /* renamed from: a */
    public final C3795g f12883a;

    /* renamed from: b */
    public final List f12884b;

    /* renamed from: c */
    public final int f12885c;

    /* renamed from: d */
    public final C3795g f12886d;

    /* renamed from: e */
    public final C3813g f12887e;

    /* renamed from: f */
    public final InterfaceC3730b f12888f;

    /* renamed from: g */
    public final boolean f12889g;

    public RealInterceptorChain(C3795g c3795g, List list, int i11, C3795g c3795g2, C3813g c3813g, InterfaceC3730b interfaceC3730b, boolean z11) {
        this.f12883a = c3795g;
        this.f12884b = list;
        this.f12885c = i11;
        this.f12886d = c3795g2;
        this.f12887e = c3813g;
        this.f12888f = interfaceC3730b;
        this.f12889g = z11;
    }

    /* renamed from: d */
    public static /* synthetic */ RealInterceptorChain m16302d(RealInterceptorChain realInterceptorChain, int i11, C3795g c3795g, C3813g c3813g, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = realInterceptorChain.f12885c;
        }
        if ((i12 & 2) != 0) {
            c3795g = realInterceptorChain.mo16303a();
        }
        if ((i12 & 4) != 0) {
            c3813g = realInterceptorChain.getSize();
        }
        return realInterceptorChain.m16305c(i11, c3795g, c3813g);
    }

    @Override // coil.intercept.InterfaceC3779a.a
    /* renamed from: a */
    public C3795g mo16303a() {
        return this.f12886d;
    }

    /* renamed from: b */
    public final void m16304b(C3795g c3795g, InterfaceC3779a interfaceC3779a) {
        if (c3795g.m16417l() != this.f12883a.m16417l()) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3779a + "' cannot modify the request's context.").toString());
        }
        if (c3795g.m16418m() == C3797i.f13051a) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3779a + "' cannot set the request's data to null.").toString());
        }
        if (c3795g.m16407M() != this.f12883a.m16407M()) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3779a + "' cannot modify the request's target.").toString());
        }
        if (c3795g.m16431z() != this.f12883a.m16431z()) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3779a + "' cannot modify the request's lifecycle.").toString());
        }
        if (c3795g.m16405K() == this.f12883a.m16405K()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interfaceC3779a + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* renamed from: c */
    public final RealInterceptorChain m16305c(int i11, C3795g c3795g, C3813g c3813g) {
        return new RealInterceptorChain(this.f12883a, this.f12884b, i11, c3795g, c3813g, this.f12888f, this.f12889g);
    }

    /* renamed from: e */
    public final InterfaceC3730b m16306e() {
        return this.f12888f;
    }

    /* renamed from: f */
    public final boolean m16307f() {
        return this.f12889g;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m16308g(coil.request.C3795g r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof coil.intercept.RealInterceptorChain$proceed$1
            if (r0 == 0) goto L13
            r0 = r12
            coil.intercept.RealInterceptorChain$proceed$1 r0 = (coil.intercept.RealInterceptorChain$proceed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.intercept.RealInterceptorChain$proceed$1 r0 = new coil.intercept.RealInterceptorChain$proceed$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r11 = r0.L$1
            coil.intercept.a r11 = (coil.intercept.InterfaceC3779a) r11
            java.lang.Object r0 = r0.L$0
            coil.intercept.RealInterceptorChain r0 = (coil.intercept.RealInterceptorChain) r0
            kotlin.ResultKt.throwOnFailure(r12)
            r4 = r10
            goto L75
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            kotlin.ResultKt.throwOnFailure(r12)
            int r12 = r10.f12885c
            if (r12 <= 0) goto L4d
            java.util.List r2 = r10.f12884b
            int r12 = r12 - r3
            java.lang.Object r12 = r2.get(r12)
            coil.intercept.a r12 = (coil.intercept.InterfaceC3779a) r12
            r10.m16304b(r11, r12)
        L4d:
            java.util.List r12 = r10.f12884b
            int r2 = r10.f12885c
            java.lang.Object r12 = r12.get(r2)
            coil.intercept.a r12 = (coil.intercept.InterfaceC3779a) r12
            int r2 = r10.f12885c
            int r5 = r2 + 1
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r10
            r6 = r11
            coil.intercept.RealInterceptorChain r11 = m16302d(r4, r5, r6, r7, r8, r9)
            r0.L$0 = r4
            r0.L$1 = r12
            r0.label = r3
            java.lang.Object r11 = r12.mo16290a(r11, r0)
            if (r11 != r1) goto L71
            return r1
        L71:
            r0 = r12
            r12 = r11
            r11 = r0
            r0 = r4
        L75:
            coil.request.h r12 = (coil.request.AbstractC3796h) r12
            coil.request.g r1 = r12.mo16385b()
            r0.m16304b(r1, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.RealInterceptorChain.m16308g(coil.request.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // coil.intercept.InterfaceC3779a.a
    public C3813g getSize() {
        return this.f12887e;
    }
}
