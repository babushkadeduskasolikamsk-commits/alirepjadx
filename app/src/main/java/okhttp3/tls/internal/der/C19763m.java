package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.tls.internal.der.m */
/* loaded from: classes6.dex */
public final class C19763m {

    /* renamed from: a */
    public final C19751a f58283a;

    /* renamed from: b */
    public final C19755e f58284b;

    public C19763m(C19751a algorithm, C19755e subjectPublicKey) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(subjectPublicKey, "subjectPublicKey");
        this.f58283a = algorithm;
        this.f58284b = subjectPublicKey;
    }

    /* renamed from: a */
    public final C19751a m63529a() {
        return this.f58283a;
    }

    /* renamed from: b */
    public final C19755e m63530b() {
        return this.f58284b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19763m)) {
            return false;
        }
        C19763m c19763m = (C19763m) obj;
        return Intrinsics.areEqual(this.f58283a, c19763m.f58283a) && Intrinsics.areEqual(this.f58284b, c19763m.f58284b);
    }

    public int hashCode() {
        C19751a c19751a = this.f58283a;
        int iHashCode = (c19751a != null ? c19751a.hashCode() : 0) * 31;
        C19755e c19755e = this.f58284b;
        return iHashCode + (c19755e != null ? c19755e.hashCode() : 0);
    }

    public String toString() {
        return "SubjectPublicKeyInfo(algorithm=" + this.f58283a + ", subjectPublicKey=" + this.f58284b + ")";
    }
}
