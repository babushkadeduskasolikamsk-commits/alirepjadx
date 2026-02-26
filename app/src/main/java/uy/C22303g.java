package uy;

import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: uy.g */
/* loaded from: classes.dex */
public final class C22303g {

    /* renamed from: a */
    public final AbstractC22301e.b f66339a;

    /* renamed from: b */
    public final AbstractC22301e.b f66340b;

    /* renamed from: c */
    public final AbstractC22301e.b f66341c;

    /* renamed from: d */
    public final AbstractC22301e.b f66342d;

    public C22303g(AbstractC22301e.b bVar, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3, AbstractC22301e.b bVar4) {
        this.f66339a = bVar;
        this.f66340b = bVar2;
        this.f66341c = bVar3;
        this.f66342d = bVar4;
    }

    /* renamed from: a */
    public final AbstractC22301e.b m71182a() {
        return this.f66342d;
    }

    /* renamed from: b */
    public final AbstractC22301e.b m71183b() {
        return this.f66339a;
    }

    /* renamed from: c */
    public final AbstractC22301e.b m71184c() {
        return this.f66341c;
    }

    /* renamed from: d */
    public final AbstractC22301e.b m71185d() {
        return this.f66340b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22303g)) {
            return false;
        }
        C22303g c22303g = (C22303g) obj;
        return Intrinsics.areEqual(this.f66339a, c22303g.f66339a) && Intrinsics.areEqual(this.f66340b, c22303g.f66340b) && Intrinsics.areEqual(this.f66341c, c22303g.f66341c) && Intrinsics.areEqual(this.f66342d, c22303g.f66342d);
    }

    public int hashCode() {
        AbstractC22301e.b bVar = this.f66339a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        AbstractC22301e.b bVar2 = this.f66340b;
        int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        AbstractC22301e.b bVar3 = this.f66341c;
        int iHashCode3 = (iHashCode2 + (bVar3 == null ? 0 : bVar3.hashCode())) * 31;
        AbstractC22301e.b bVar4 = this.f66342d;
        return iHashCode3 + (bVar4 != null ? bVar4.hashCode() : 0);
    }

    public String toString() {
        return "FusionInsets(left=" + this.f66339a + ", top=" + this.f66340b + ", right=" + this.f66341c + ", bottom=" + this.f66342d + ")";
    }
}
