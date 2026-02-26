package az;

/* renamed from: az.i */
/* loaded from: classes.dex */
public final class C3115i extends AbstractC3122p {

    /* renamed from: a */
    public final long f11344a;

    public C3115i(long j11) {
        this.f11344a = j11;
    }

    @Override // az.AbstractC3122p
    /* renamed from: c */
    public long mo14542c() {
        return this.f11344a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC3122p) && this.f11344a == ((AbstractC3122p) obj).mo14542c();
    }

    public int hashCode() {
        long j11 = this.f11344a;
        return 1000003 ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f11344a + "}";
    }
}
