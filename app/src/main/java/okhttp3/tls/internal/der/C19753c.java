package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.tls.internal.der.c */
/* loaded from: classes6.dex */
public final class C19753c {

    /* renamed from: a */
    public final String f58246a;

    /* renamed from: b */
    public final Object f58247b;

    public C19753c(String type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f58246a = type;
        this.f58247b = obj;
    }

    /* renamed from: a */
    public final String m63459a() {
        return this.f58246a;
    }

    /* renamed from: b */
    public final Object m63460b() {
        return this.f58247b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19753c)) {
            return false;
        }
        C19753c c19753c = (C19753c) obj;
        return Intrinsics.areEqual(this.f58246a, c19753c.f58246a) && Intrinsics.areEqual(this.f58247b, c19753c.f58247b);
    }

    public int hashCode() {
        String str = this.f58246a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Object obj = this.f58247b;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "AttributeTypeAndValue(type=" + this.f58246a + ", value=" + this.f58247b + ")";
    }
}
