package p445o1;

import p481p1.AbstractC20006e;

/* renamed from: o1.a */
/* loaded from: classes3.dex */
public final class C19539a extends AbstractC19541c {

    /* renamed from: a */
    public final AbstractC20006e f57411a;

    /* renamed from: b */
    public final AbstractC20006e f57412b;

    public C19539a(AbstractC20006e abstractC20006e, AbstractC20006e abstractC20006e2) {
        if (abstractC20006e == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f57411a = abstractC20006e;
        if (abstractC20006e2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f57412b = abstractC20006e2;
    }

    @Override // p445o1.AbstractC19541c
    /* renamed from: a */
    public AbstractC20006e mo62568a() {
        return this.f57411a;
    }

    @Override // p445o1.AbstractC19541c
    /* renamed from: b */
    public AbstractC20006e mo62569b() {
        return this.f57412b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC19541c) {
            AbstractC19541c abstractC19541c = (AbstractC19541c) obj;
            if (this.f57411a.equals(abstractC19541c.mo62568a()) && this.f57412b.equals(abstractC19541c.mo62569b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f57411a.hashCode() ^ 1000003) * 1000003) ^ this.f57412b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f57411a + ", secondaryOutConfig=" + this.f57412b + "}";
    }
}
