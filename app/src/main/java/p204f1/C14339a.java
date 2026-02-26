package p204f1;

import p204f1.C14360i;
import p420n1.AbstractC19334y;

/* renamed from: f1.a */
/* loaded from: classes3.dex */
public final class C14339a extends C14360i.b {

    /* renamed from: a */
    public final AbstractC19334y f42445a;

    /* renamed from: b */
    public final int f42446b;

    public C14339a(AbstractC19334y abstractC19334y, int i11) {
        if (abstractC19334y == null) {
            throw new NullPointerException("Null packet");
        }
        this.f42445a = abstractC19334y;
        this.f42446b = i11;
    }

    @Override // p204f1.C14360i.b
    /* renamed from: a */
    public int mo50570a() {
        return this.f42446b;
    }

    @Override // p204f1.C14360i.b
    /* renamed from: b */
    public AbstractC19334y mo50571b() {
        return this.f42445a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14360i.b) {
            C14360i.b bVar = (C14360i.b) obj;
            if (this.f42445a.equals(bVar.mo50571b()) && this.f42446b == bVar.mo50570a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f42445a.hashCode() ^ 1000003) * 1000003) ^ this.f42446b;
    }

    public String toString() {
        return "In{packet=" + this.f42445a + ", jpegQuality=" + this.f42446b + "}";
    }
}
