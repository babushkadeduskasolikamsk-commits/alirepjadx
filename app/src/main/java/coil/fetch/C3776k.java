package coil.fetch;

import coil.decode.AbstractC3751o;
import coil.decode.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.fetch.k */
/* loaded from: classes3.dex */
public final class C3776k extends AbstractC3772g {

    /* renamed from: a */
    public final AbstractC3751o f12872a;

    /* renamed from: b */
    public final String f12873b;

    /* renamed from: c */
    public final DataSource f12874c;

    public C3776k(AbstractC3751o abstractC3751o, String str, DataSource dataSource) {
        super(null);
        this.f12872a = abstractC3751o;
        this.f12873b = str;
        this.f12874c = dataSource;
    }

    /* renamed from: a */
    public final DataSource m16282a() {
        return this.f12874c;
    }

    /* renamed from: b */
    public final String m16283b() {
        return this.f12873b;
    }

    /* renamed from: c */
    public final AbstractC3751o m16284c() {
        return this.f12872a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3776k)) {
            return false;
        }
        C3776k c3776k = (C3776k) obj;
        return Intrinsics.areEqual(this.f12872a, c3776k.f12872a) && Intrinsics.areEqual(this.f12873b, c3776k.f12873b) && this.f12874c == c3776k.f12874c;
    }

    public int hashCode() {
        int iHashCode = this.f12872a.hashCode() * 31;
        String str = this.f12873b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f12874c.hashCode();
    }
}
