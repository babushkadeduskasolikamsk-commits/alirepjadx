package com.google.firebase;

/* renamed from: com.google.firebase.a */
/* loaded from: classes.dex */
public final class C11925a extends AbstractC12157n {

    /* renamed from: a */
    public final long f36043a;

    /* renamed from: b */
    public final long f36044b;

    /* renamed from: c */
    public final long f36045c;

    public C11925a(long j11, long j12, long j13) {
        this.f36043a = j11;
        this.f36044b = j12;
        this.f36045c = j13;
    }

    @Override // com.google.firebase.AbstractC12157n
    /* renamed from: b */
    public long mo42930b() {
        return this.f36044b;
    }

    @Override // com.google.firebase.AbstractC12157n
    /* renamed from: c */
    public long mo42931c() {
        return this.f36043a;
    }

    @Override // com.google.firebase.AbstractC12157n
    /* renamed from: d */
    public long mo42932d() {
        return this.f36045c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC12157n) {
            AbstractC12157n abstractC12157n = (AbstractC12157n) obj;
            if (this.f36043a == abstractC12157n.mo42931c() && this.f36044b == abstractC12157n.mo42930b() && this.f36045c == abstractC12157n.mo42932d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f36043a;
        long j12 = this.f36044b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f36045c;
        return ((int) (j13 ^ (j13 >>> 32))) ^ i11;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f36043a + ", elapsedRealtime=" + this.f36044b + ", uptimeMillis=" + this.f36045c + "}";
    }
}
