package p667v4;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: v4.d */
/* loaded from: classes.dex */
public final class C22370d {

    /* renamed from: a */
    public final String f66444a;

    /* renamed from: b */
    public final Long f66445b;

    public C22370d(String key, Long l11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f66444a = key;
        this.f66445b = l11;
    }

    /* renamed from: a */
    public final String m71303a() {
        return this.f66444a;
    }

    /* renamed from: b */
    public final Long m71304b() {
        return this.f66445b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22370d)) {
            return false;
        }
        C22370d c22370d = (C22370d) obj;
        return Intrinsics.areEqual(this.f66444a, c22370d.f66444a) && Intrinsics.areEqual(this.f66445b, c22370d.f66445b);
    }

    public int hashCode() {
        int iHashCode = this.f66444a.hashCode() * 31;
        Long l11 = this.f66445b;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public String toString() {
        return "Preference(key=" + this.f66444a + ", value=" + this.f66445b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22370d(String key, boolean z11) {
        this(key, Long.valueOf(z11 ? 1L : 0L));
        Intrinsics.checkNotNullParameter(key, "key");
    }
}
