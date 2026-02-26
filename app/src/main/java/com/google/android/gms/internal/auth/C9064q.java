package com.google.android.gms.internal.auth;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.auth.q */
/* loaded from: classes5.dex */
public final class C9064q extends AbstractC9050n0 {

    /* renamed from: a */
    public final Context f28701a;

    /* renamed from: b */
    public final InterfaceC9080t0 f28702b;

    public C9064q(Context context, InterfaceC9080t0 interfaceC9080t0) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.f28701a = context;
        this.f28702b = interfaceC9080t0;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9050n0
    /* renamed from: a */
    public final Context mo34458a() {
        return this.f28701a;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9050n0
    /* renamed from: b */
    public final InterfaceC9080t0 mo34459b() {
        return this.f28702b;
    }

    public final boolean equals(Object obj) {
        InterfaceC9080t0 interfaceC9080t0;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9050n0) {
            AbstractC9050n0 abstractC9050n0 = (AbstractC9050n0) obj;
            if (this.f28701a.equals(abstractC9050n0.mo34458a()) && ((interfaceC9080t0 = this.f28702b) != null ? interfaceC9080t0.equals(abstractC9050n0.mo34459b()) : abstractC9050n0.mo34459b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f28701a.hashCode() ^ 1000003) * 1000003;
        InterfaceC9080t0 interfaceC9080t0 = this.f28702b;
        return iHashCode ^ (interfaceC9080t0 == null ? 0 : interfaceC9080t0.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f28701a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f28702b) + "}";
    }
}
