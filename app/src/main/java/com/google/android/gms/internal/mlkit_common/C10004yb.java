package com.google.android.gms.internal.mlkit_common;

/* renamed from: com.google.android.gms.internal.mlkit_common.yb */
/* loaded from: classes5.dex */
public final class C10004yb extends AbstractC9748gc {

    /* renamed from: a */
    public String f30375a;

    /* renamed from: b */
    public boolean f30376b;

    /* renamed from: c */
    public int f30377c;

    /* renamed from: d */
    public byte f30378d;

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9748gc
    /* renamed from: a */
    public final AbstractC9748gc mo36340a(boolean z11) {
        this.f30376b = true;
        this.f30378d = (byte) (1 | this.f30378d);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9748gc
    /* renamed from: b */
    public final AbstractC9748gc mo36341b(int i11) {
        this.f30377c = 1;
        this.f30378d = (byte) (this.f30378d | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9748gc
    /* renamed from: c */
    public final AbstractC9763hc mo36342c() {
        String str;
        if (this.f30378d == 3 && (str = this.f30375a) != null) {
            return new C9658ac(str, this.f30376b, this.f30377c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f30375a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f30378d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f30378d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    /* renamed from: d */
    public final AbstractC9748gc m36446d(String str) {
        this.f30375a = "common";
        return this;
    }
}
