package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.tls.internal.der.a */
/* loaded from: classes6.dex */
public final class C19751a {

    /* renamed from: a */
    public final String f58239a;

    /* renamed from: b */
    public final Object f58240b;

    public C19751a(String algorithm, Object obj) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        this.f58239a = algorithm;
        this.f58240b = obj;
    }

    /* renamed from: a */
    public final String m63453a() {
        return this.f58239a;
    }

    /* renamed from: b */
    public final Object m63454b() {
        return this.f58240b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19751a)) {
            return false;
        }
        C19751a c19751a = (C19751a) obj;
        return Intrinsics.areEqual(this.f58239a, c19751a.f58239a) && Intrinsics.areEqual(this.f58240b, c19751a.f58240b);
    }

    public int hashCode() {
        String str = this.f58239a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Object obj = this.f58240b;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "AlgorithmIdentifier(algorithm=" + this.f58239a + ", parameters=" + this.f58240b + ")";
    }
}
