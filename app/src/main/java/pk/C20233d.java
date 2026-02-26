package pk;

import com.aliexpress.aer.login.tools.mask.PhoneMask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pk.d */
/* loaded from: classes4.dex */
public final class C20233d {

    /* renamed from: a */
    public final String f59519a;

    /* renamed from: b */
    public final PhoneMask f59520b;

    public C20233d(String number, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.f59519a = number;
        this.f59520b = phoneMask;
    }

    /* renamed from: a */
    public final PhoneMask m64768a() {
        return this.f59520b;
    }

    /* renamed from: b */
    public final String m64769b() {
        return this.f59519a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20233d)) {
            return false;
        }
        C20233d c20233d = (C20233d) obj;
        return Intrinsics.areEqual(this.f59519a, c20233d.f59519a) && Intrinsics.areEqual(this.f59520b, c20233d.f59520b);
    }

    public int hashCode() {
        int iHashCode = this.f59519a.hashCode() * 31;
        PhoneMask phoneMask = this.f59520b;
        return iHashCode + (phoneMask == null ? 0 : phoneMask.hashCode());
    }

    public String toString() {
        return "Phone(number=" + this.f59519a + ", mask=" + this.f59520b + ")";
    }
}
