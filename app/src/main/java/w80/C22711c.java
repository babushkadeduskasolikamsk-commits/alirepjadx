package w80;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w80.c */
/* loaded from: classes4.dex */
public final class C22711c {

    /* renamed from: a */
    public final Intent f67481a;

    /* renamed from: b */
    public final String f67482b;

    /* renamed from: c */
    public final int f67483c;

    /* renamed from: d */
    public final int f67484d;

    public C22711c(Intent packageStartIntent, String packageName, int i11, int i12) {
        Intrinsics.checkNotNullParameter(packageStartIntent, "packageStartIntent");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f67481a = packageStartIntent;
        this.f67482b = packageName;
        this.f67483c = i11;
        this.f67484d = i12;
    }

    /* renamed from: a */
    public final String m72313a() {
        return this.f67482b;
    }

    /* renamed from: b */
    public final Intent m72314b() {
        return this.f67481a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22711c)) {
            return false;
        }
        C22711c c22711c = (C22711c) obj;
        return Intrinsics.areEqual(this.f67481a, c22711c.f67481a) && Intrinsics.areEqual(this.f67482b, c22711c.f67482b) && this.f67483c == c22711c.f67483c && this.f67484d == c22711c.f67484d;
    }

    public int hashCode() {
        return (((((this.f67481a.hashCode() * 31) + this.f67482b.hashCode()) * 31) + this.f67483c) * 31) + this.f67484d;
    }

    public String toString() {
        return "PayHostInfo(packageStartIntent=" + this.f67481a + ", packageName=" + this.f67482b + ", paySdkVersion=" + this.f67483c + ", priority=" + this.f67484d + ")";
    }
}
