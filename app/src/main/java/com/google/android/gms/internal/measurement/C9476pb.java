package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;

/* renamed from: com.google.android.gms.internal.measurement.pb */
/* loaded from: classes5.dex */
public final class C9476pb implements InterfaceC9593wb {

    /* renamed from: a */
    public final InterfaceC9408lb f29256a;

    /* renamed from: b */
    public final AbstractC9325gc f29257b;

    /* renamed from: c */
    public final boolean f29258c = false;

    /* renamed from: d */
    public final AbstractC9272da f29259d;

    public C9476pb(AbstractC9325gc abstractC9325gc, AbstractC9272da abstractC9272da, InterfaceC9408lb interfaceC9408lb) {
        this.f29257b = abstractC9325gc;
        this.f29259d = abstractC9272da;
        this.f29256a = interfaceC9408lb;
    }

    /* renamed from: i */
    public static C9476pb m35407i(AbstractC9325gc abstractC9325gc, AbstractC9272da abstractC9272da, InterfaceC9408lb interfaceC9408lb) {
        return new C9476pb(abstractC9325gc, abstractC9272da, interfaceC9408lb);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: a */
    public final int mo35369a(Object obj) {
        int iM35007g = ((AbstractC9458oa) obj).zzc.m35007g();
        if (!this.f29258c) {
            return iM35007g;
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: b */
    public final int mo35370b(Object obj) {
        int iHashCode = ((AbstractC9458oa) obj).zzc.hashCode();
        if (!this.f29258c) {
            return iHashCode;
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: c */
    public final void mo35371c(Object obj, Object obj2) {
        AbstractC9625yb.m36203d(this.f29257b, obj, obj2);
        if (this.f29258c) {
            AbstractC9625yb.m36202c(this.f29259d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: d */
    public final boolean mo35372d(Object obj) {
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: e */
    public final void mo35373e(Object obj) {
        this.f29257b.mo34962b(obj);
        this.f29259d.mo34870a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: f */
    public final void mo35374f(Object obj, InterfaceC9494qc interfaceC9494qc) {
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: g */
    public final void mo35375g(Object obj, byte[] bArr, int i11, int i12, C9406l9 c9406l9) {
        AbstractC9458oa abstractC9458oa = (AbstractC9458oa) obj;
        if (abstractC9458oa.zzc == C9342hc.m35001a()) {
            abstractC9458oa.zzc = C9342hc.m35002b();
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: h */
    public final boolean mo35376h(Object obj, Object obj2) {
        if (!((AbstractC9458oa) obj).zzc.equals(((AbstractC9458oa) obj2).zzc)) {
            return false;
        }
        if (!this.f29258c) {
            return true;
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    public final Object zza() {
        InterfaceC9408lb interfaceC9408lb = this.f29256a;
        return interfaceC9408lb instanceof AbstractC9458oa ? ((AbstractC9458oa) interfaceC9408lb).m35338l() : interfaceC9408lb.mo35148c().mo35115B1();
    }
}
