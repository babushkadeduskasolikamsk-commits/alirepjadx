package i40;

import java.util.List;

/* renamed from: i40.a */
/* loaded from: classes5.dex */
public final class C15306a extends AbstractC15315j {

    /* renamed from: a */
    public final String f45301a;

    /* renamed from: b */
    public final List f45302b;

    public C15306a(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f45301a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f45302b = list;
    }

    @Override // i40.AbstractC15315j
    /* renamed from: b */
    public List mo53274b() {
        return this.f45302b;
    }

    @Override // i40.AbstractC15315j
    /* renamed from: c */
    public String mo53275c() {
        return this.f45301a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15315j) {
            AbstractC15315j abstractC15315j = (AbstractC15315j) obj;
            if (this.f45301a.equals(abstractC15315j.mo53275c()) && this.f45302b.equals(abstractC15315j.mo53274b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f45301a.hashCode() ^ 1000003) * 1000003) ^ this.f45302b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f45301a + ", usedDates=" + this.f45302b + "}";
    }
}
