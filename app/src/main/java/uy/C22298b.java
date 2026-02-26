package uy;

import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: uy.b */
/* loaded from: classes.dex */
public final class C22298b {

    /* renamed from: a */
    public final AbstractC22301e.b f66311a;

    /* renamed from: b */
    public final Long f66312b;

    /* renamed from: c */
    public final AbstractC22301e.b f66313c;

    /* renamed from: d */
    public final AbstractC22301e.b f66314d;

    public C22298b(AbstractC22301e.b bVar, Long l11, AbstractC22301e.b bVar2, AbstractC22301e.b bVar3) {
        this.f66311a = bVar;
        this.f66312b = l11;
        this.f66313c = bVar2;
        this.f66314d = bVar3;
    }

    /* renamed from: a */
    public final Long m71150a() {
        return this.f66312b;
    }

    /* renamed from: b */
    public final AbstractC22301e.b m71151b() {
        return this.f66314d;
    }

    /* renamed from: c */
    public final AbstractC22301e.b m71152c() {
        return this.f66313c;
    }

    /* renamed from: d */
    public final AbstractC22301e.b m71153d() {
        return this.f66311a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22298b)) {
            return false;
        }
        C22298b c22298b = (C22298b) obj;
        return Intrinsics.areEqual(this.f66311a, c22298b.f66311a) && Intrinsics.areEqual(this.f66312b, c22298b.f66312b) && Intrinsics.areEqual(this.f66313c, c22298b.f66313c) && Intrinsics.areEqual(this.f66314d, c22298b.f66314d);
    }

    public int hashCode() {
        AbstractC22301e.b bVar = this.f66311a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        Long l11 = this.f66312b;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        AbstractC22301e.b bVar2 = this.f66313c;
        int iHashCode3 = (iHashCode2 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        AbstractC22301e.b bVar3 = this.f66314d;
        return iHashCode3 + (bVar3 != null ? bVar3.hashCode() : 0);
    }

    public String toString() {
        return "FusionBorder(width=" + this.f66311a + ", color=" + this.f66312b + ", dashSize=" + this.f66313c + ", dashGap=" + this.f66314d + ")";
    }
}
