package com.google.android.gms.internal.auth;

import android.support.v4.media.AbstractC0272a;

/* renamed from: com.google.android.gms.internal.auth.u2 */
/* loaded from: classes5.dex */
public final class C9087u2 implements InterfaceC8983b3 {

    /* renamed from: a */
    public final InterfaceC9062p2 f28748a;

    /* renamed from: b */
    public final AbstractC9007f3 f28749b;

    /* renamed from: c */
    public final AbstractC9056o1 f28750c;

    public C9087u2(AbstractC9007f3 abstractC9007f3, AbstractC9056o1 abstractC9056o1, InterfaceC9062p2 interfaceC9062p2) {
        this.f28749b = abstractC9007f3;
        this.f28750c = abstractC9056o1;
        this.f28748a = interfaceC9062p2;
    }

    /* renamed from: h */
    public static C9087u2 m34580h(AbstractC9007f3 abstractC9007f3, AbstractC9056o1 abstractC9056o1, InterfaceC9062p2 interfaceC9062p2) {
        return new C9087u2(abstractC9007f3, abstractC9056o1, interfaceC9062p2);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: a */
    public final void mo34389a(Object obj) {
        this.f28749b.mo34419e(obj);
        this.f28750c.mo34470b(obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: b */
    public final int mo34390b(Object obj) {
        return this.f28749b.mo34415a(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: c */
    public final boolean mo34391c(Object obj, Object obj2) {
        return this.f28749b.mo34415a(obj).equals(this.f28749b.mo34415a(obj2));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: d */
    public final Object mo34392d() {
        return ((AbstractC9081t1) ((AbstractC9086u1) this.f28748a).mo34579j(5, null, null)).mo34472g();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: e */
    public final void mo34393e(Object obj, byte[] bArr, int i11, int i12, C8975a1 c8975a1) {
        AbstractC9086u1 abstractC9086u1 = (AbstractC9086u1) obj;
        if (abstractC9086u1.zzc == C9013g3.m34426a()) {
            abstractC9086u1.zzc = C9013g3.m34428c();
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: f */
    public final void mo34394f(Object obj, Object obj2) {
        AbstractC8995d3.m34407f(this.f28749b, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: g */
    public final boolean mo34395g(Object obj) {
        this.f28750c.mo34469a(obj);
        throw null;
    }
}
