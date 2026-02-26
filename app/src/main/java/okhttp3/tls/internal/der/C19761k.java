package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.tls.internal.der.k */
/* loaded from: classes6.dex */
public final class C19761k {

    /* renamed from: a */
    public final String f58277a;

    /* renamed from: b */
    public final boolean f58278b;

    /* renamed from: c */
    public final Object f58279c;

    public C19761k(String id2, boolean z11, Object obj) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f58277a = id2;
        this.f58278b = z11;
        this.f58279c = obj;
    }

    /* renamed from: a */
    public final boolean m63523a() {
        return this.f58278b;
    }

    /* renamed from: b */
    public final String m63524b() {
        return this.f58277a;
    }

    /* renamed from: c */
    public final Object m63525c() {
        return this.f58279c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19761k)) {
            return false;
        }
        C19761k c19761k = (C19761k) obj;
        return Intrinsics.areEqual(this.f58277a, c19761k.f58277a) && this.f58278b == c19761k.f58278b && Intrinsics.areEqual(this.f58279c, c19761k.f58279c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.f58277a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z11 = this.f58278b;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int i12 = (iHashCode + i11) * 31;
        Object obj = this.f58279c;
        return i12 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "Extension(id=" + this.f58277a + ", critical=" + this.f58278b + ", value=" + this.f58279c + ")";
    }
}
