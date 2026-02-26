package p751xn;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xn.e */
/* loaded from: classes4.dex */
public final class C23023e {

    /* renamed from: a */
    public final boolean f68330a;

    /* renamed from: b */
    public final Boolean f68331b;

    /* renamed from: c */
    public final String f68332c;

    /* renamed from: d */
    public final String f68333d;

    public C23023e(boolean z11, Boolean bool, String str, String str2) {
        this.f68330a = z11;
        this.f68331b = bool;
        this.f68332c = str;
        this.f68333d = str2;
    }

    /* renamed from: a */
    public final String m72922a() {
        return this.f68332c;
    }

    /* renamed from: b */
    public final String m72923b() {
        return this.f68333d;
    }

    /* renamed from: c */
    public final boolean m72924c() {
        return this.f68330a;
    }

    /* renamed from: d */
    public final Boolean m72925d() {
        return this.f68331b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23023e)) {
            return false;
        }
        C23023e c23023e = (C23023e) obj;
        return this.f68330a == c23023e.f68330a && Intrinsics.areEqual(this.f68331b, c23023e.f68331b) && Intrinsics.areEqual(this.f68332c, c23023e.f68332c) && Intrinsics.areEqual(this.f68333d, c23023e.f68333d);
    }

    public int hashCode() {
        int iM11299a = AbstractC2394o.m11299a(this.f68330a) * 31;
        Boolean bool = this.f68331b;
        int iHashCode = (iM11299a + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f68332c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f68333d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WrappedPerfWebRequest(isForMainFrame=" + this.f68330a + ", isRedirect=" + this.f68331b + ", originalUrl=" + this.f68332c + ", url=" + this.f68333d + ")";
    }
}
