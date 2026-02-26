package p204f1;

import p204f1.C14388w;
import p420n1.AbstractC19334y;

/* renamed from: f1.c */
/* loaded from: classes3.dex */
public final class C14345c extends C14388w.a {

    /* renamed from: a */
    public final AbstractC19334y f42459a;

    /* renamed from: b */
    public final int f42460b;

    public C14345c(AbstractC19334y abstractC19334y, int i11) {
        if (abstractC19334y == null) {
            throw new NullPointerException("Null packet");
        }
        this.f42459a = abstractC19334y;
        this.f42460b = i11;
    }

    @Override // p204f1.C14388w.a
    /* renamed from: a */
    public int mo50600a() {
        return this.f42460b;
    }

    @Override // p204f1.C14388w.a
    /* renamed from: b */
    public AbstractC19334y mo50601b() {
        return this.f42459a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14388w.a) {
            C14388w.a aVar = (C14388w.a) obj;
            if (this.f42459a.equals(aVar.mo50601b()) && this.f42460b == aVar.mo50600a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42459a.hashCode() ^ 1000003) * 1000003) ^ this.f42460b;
    }

    public String toString() {
        return "In{packet=" + this.f42459a + ", jpegQuality=" + this.f42460b + "}";
    }
}
