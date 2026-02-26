package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.N2 */
/* loaded from: classes6.dex */
public final class C15808N2 {

    /* renamed from: a */
    public final EnumC15784M2 f46572a;

    /* renamed from: b */
    public final Boolean f46573b;

    public C15808N2(EnumC15784M2 enumC15784M2, Boolean bool) {
        this.f46572a = enumC15784M2;
        this.f46573b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C15808N2.class == obj.getClass()) {
            C15808N2 c15808n2 = (C15808N2) obj;
            if (this.f46572a != c15808n2.f46572a) {
                return false;
            }
            Boolean bool = this.f46573b;
            if (bool != null) {
                return bool.equals(c15808n2.f46573b);
            }
            if (c15808n2.f46573b == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC15784M2 enumC15784M2 = this.f46572a;
        int iHashCode = (enumC15784M2 != null ? enumC15784M2.hashCode() : 0) * 31;
        Boolean bool = this.f46573b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }
}
