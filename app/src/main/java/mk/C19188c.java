package mk;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: mk.c */
/* loaded from: classes4.dex */
public final class C19188c {

    /* renamed from: a */
    public final String f55926a;

    /* renamed from: b */
    public final String f55927b;

    /* renamed from: c */
    public final String f55928c;

    public C19188c(String str, String str2, String formattedPhone) {
        Intrinsics.checkNotNullParameter(formattedPhone, "formattedPhone");
        this.f55926a = str;
        this.f55927b = str2;
        this.f55928c = formattedPhone;
    }

    /* renamed from: a */
    public final String m61504a() {
        return this.f55926a;
    }

    /* renamed from: b */
    public final String m61505b() {
        return this.f55928c;
    }

    /* renamed from: c */
    public final String m61506c() {
        return this.f55927b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19188c)) {
            return false;
        }
        C19188c c19188c = (C19188c) obj;
        return Intrinsics.areEqual(this.f55926a, c19188c.f55926a) && Intrinsics.areEqual(this.f55927b, c19188c.f55927b) && Intrinsics.areEqual(this.f55928c, c19188c.f55928c);
    }

    public int hashCode() {
        String str = this.f55926a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f55927b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f55928c.hashCode();
    }

    public String toString() {
        return "Phone(countryCode=" + this.f55926a + ", number=" + this.f55927b + ", formattedPhone=" + this.f55928c + ")";
    }
}
