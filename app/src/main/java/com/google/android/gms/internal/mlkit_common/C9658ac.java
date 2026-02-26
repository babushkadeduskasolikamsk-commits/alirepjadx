package com.google.android.gms.internal.mlkit_common;

/* renamed from: com.google.android.gms.internal.mlkit_common.ac */
/* loaded from: classes5.dex */
public final class C9658ac extends AbstractC9763hc {

    /* renamed from: a */
    public final String f29532a;

    /* renamed from: b */
    public final boolean f29533b;

    /* renamed from: c */
    public final int f29534c;

    public /* synthetic */ C9658ac(String str, boolean z11, int i11, AbstractC10018zb abstractC10018zb) {
        this.f29532a = str;
        this.f29533b = z11;
        this.f29534c = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9763hc
    /* renamed from: a */
    public final int mo36252a() {
        return this.f29534c;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9763hc
    /* renamed from: b */
    public final String mo36253b() {
        return this.f29532a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9763hc
    /* renamed from: c */
    public final boolean mo36254c() {
        return this.f29533b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9763hc) {
            AbstractC9763hc abstractC9763hc = (AbstractC9763hc) obj;
            if (this.f29532a.equals(abstractC9763hc.mo36253b()) && this.f29533b == abstractC9763hc.mo36254c() && this.f29534c == abstractC9763hc.mo36252a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f29532a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f29533b ? 1237 : 1231)) * 1000003) ^ this.f29534c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f29532a + ", enableFirelog=" + this.f29533b + ", firelogEventType=" + this.f29534c + "}";
    }
}
