package p348jz;

import bz.AbstractC3478i;
import bz.AbstractC3485p;

/* renamed from: jz.b */
/* loaded from: classes.dex */
public final class C17570b extends AbstractC17588k {

    /* renamed from: a */
    public final long f50738a;

    /* renamed from: b */
    public final AbstractC3485p f50739b;

    /* renamed from: c */
    public final AbstractC3478i f50740c;

    public C17570b(long j11, AbstractC3485p abstractC3485p, AbstractC3478i abstractC3478i) {
        this.f50738a = j11;
        if (abstractC3485p == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f50739b = abstractC3485p;
        if (abstractC3478i == null) {
            throw new NullPointerException("Null event");
        }
        this.f50740c = abstractC3478i;
    }

    @Override // p348jz.AbstractC17588k
    /* renamed from: b */
    public AbstractC3478i mo57372b() {
        return this.f50740c;
    }

    @Override // p348jz.AbstractC17588k
    /* renamed from: c */
    public long mo57373c() {
        return this.f50738a;
    }

    @Override // p348jz.AbstractC17588k
    /* renamed from: d */
    public AbstractC3485p mo57374d() {
        return this.f50739b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC17588k) {
            AbstractC17588k abstractC17588k = (AbstractC17588k) obj;
            if (this.f50738a == abstractC17588k.mo57373c() && this.f50739b.equals(abstractC17588k.mo57374d()) && this.f50740c.equals(abstractC17588k.mo57372b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f50738a;
        return this.f50740c.hashCode() ^ ((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f50739b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f50738a + ", transportContext=" + this.f50739b + ", event=" + this.f50740c + "}";
    }
}
