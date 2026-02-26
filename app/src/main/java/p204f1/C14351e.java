package p204f1;

import p204f1.C14373o0;
import p420n1.C19328t;

/* renamed from: f1.e */
/* loaded from: classes3.dex */
public final class C14351e extends C14373o0.a {

    /* renamed from: a */
    public final C19328t f42469a;

    /* renamed from: b */
    public final C19328t f42470b;

    /* renamed from: c */
    public final int f42471c;

    /* renamed from: d */
    public final int f42472d;

    public C14351e(C19328t c19328t, C19328t c19328t2, int i11, int i12) {
        if (c19328t == null) {
            throw new NullPointerException("Null edge");
        }
        this.f42469a = c19328t;
        if (c19328t2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f42470b = c19328t2;
        this.f42471c = i11;
        this.f42472d = i12;
    }

    @Override // p204f1.C14373o0.a
    /* renamed from: a */
    public C19328t mo50603a() {
        return this.f42469a;
    }

    @Override // p204f1.C14373o0.a
    /* renamed from: b */
    public int mo50604b() {
        return this.f42471c;
    }

    @Override // p204f1.C14373o0.a
    /* renamed from: c */
    public int mo50605c() {
        return this.f42472d;
    }

    @Override // p204f1.C14373o0.a
    /* renamed from: d */
    public C19328t mo50606d() {
        return this.f42470b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14373o0.a) {
            C14373o0.a aVar = (C14373o0.a) obj;
            if (this.f42469a.equals(aVar.mo50603a()) && this.f42470b.equals(aVar.mo50606d()) && this.f42471c == aVar.mo50604b() && this.f42472d == aVar.mo50605c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f42469a.hashCode() ^ 1000003) * 1000003) ^ this.f42470b.hashCode()) * 1000003) ^ this.f42471c) * 1000003) ^ this.f42472d;
    }

    public String toString() {
        return "In{edge=" + this.f42469a + ", postviewEdge=" + this.f42470b + ", inputFormat=" + this.f42471c + ", outputFormat=" + this.f42472d + "}";
    }
}
