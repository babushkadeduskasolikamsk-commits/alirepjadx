package com.google.android.gms.internal.location;

import b00.C3170k;
import b00.InterfaceC3190p;
import i10.C15270j;

/* renamed from: com.google.android.gms.internal.location.m */
/* loaded from: classes5.dex */
public final class C9184m implements InterfaceC3190p, InterfaceC9200u {

    /* renamed from: a */
    public final InterfaceC9182l f28875a;

    /* renamed from: b */
    public C3170k f28876b;

    /* renamed from: c */
    public boolean f28877c = true;

    /* renamed from: d */
    public final /* synthetic */ C9186n f28878d;

    public C9184m(C9186n c9186n, C3170k c3170k, InterfaceC9182l interfaceC9182l) {
        this.f28878d = c9186n;
        this.f28876b = c3170k;
        this.f28875a = interfaceC9182l;
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9200u
    /* renamed from: a */
    public final synchronized void mo34677a(C3170k c3170k) {
        C3170k c3170k2 = this.f28876b;
        if (c3170k2 != c3170k) {
            c3170k2.m14734a();
            this.f28876b = c3170k;
        }
    }

    @Override // b00.InterfaceC3190p
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) {
        C3170k.a aVarM14735b;
        boolean z11;
        C9209z c9209z = (C9209z) obj;
        C15270j c15270j = (C15270j) obj2;
        synchronized (this) {
            aVarM14735b = this.f28876b.m14735b();
            z11 = this.f28877c;
            this.f28876b.m14734a();
        }
        if (aVarM14735b == null) {
            c15270j.m53169c(Boolean.FALSE);
        } else {
            this.f28875a.mo34669a(c9209z, aVarM14735b, z11, c15270j);
        }
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9200u
    public final synchronized C3170k zza() {
        return this.f28876b;
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9200u
    public final void zzb() {
        C3170k.a aVarM14735b;
        synchronized (this) {
            this.f28877c = false;
            aVarM14735b = this.f28876b.m14735b();
        }
        if (aVarM14735b != null) {
            this.f28878d.m34046o(aVarM14735b, 2441);
        }
    }
}
