package v20;

/* renamed from: v20.g */
/* loaded from: classes5.dex */
public final class C22341g extends AbstractC22342h {

    /* renamed from: a */
    public final long f66385a;

    public C22341g(int i11, long j11) {
        this.f66385a = j11;
    }

    @Override // v20.AbstractC22342h
    /* renamed from: a */
    public final int mo71246a() {
        return 3;
    }

    @Override // v20.AbstractC22342h
    /* renamed from: b */
    public final long mo71247b() {
        return this.f66385a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC22342h) {
            AbstractC22342h abstractC22342h = (AbstractC22342h) obj;
            abstractC22342h.mo71246a();
            if (this.f66385a == abstractC22342h.mo71247b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f66385a;
        return (-724379968) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=3, eventTimestamp=" + this.f66385a + "}";
    }
}
