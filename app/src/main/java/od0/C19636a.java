package od0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: od0.a */
/* loaded from: classes6.dex */
public final class C19636a {

    /* renamed from: a */
    public final int f57591a;

    /* renamed from: b */
    public final int f57592b;

    /* renamed from: c */
    public final String f57593c;

    /* renamed from: d */
    public final String f57594d;

    public C19636a(int i11, int i12, String tag, String deeplink) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.f57591a = i11;
        this.f57592b = i12;
        this.f57593c = tag;
        this.f57594d = deeplink;
    }

    /* renamed from: a */
    public final String m62717a() {
        return this.f57594d;
    }

    /* renamed from: b */
    public final int m62718b() {
        return this.f57591a;
    }

    /* renamed from: c */
    public final String m62719c() {
        return this.f57593c;
    }

    /* renamed from: d */
    public final int m62720d() {
        return this.f57592b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19636a)) {
            return false;
        }
        C19636a c19636a = (C19636a) obj;
        return this.f57591a == c19636a.f57591a && this.f57592b == c19636a.f57592b && Intrinsics.areEqual(this.f57593c, c19636a.f57593c) && Intrinsics.areEqual(this.f57594d, c19636a.f57594d);
    }

    public int hashCode() {
        return (((((this.f57591a * 31) + this.f57592b) * 31) + this.f57593c.hashCode()) * 31) + this.f57594d.hashCode();
    }

    public String toString() {
        return "TabConfig(iconRes=" + this.f57591a + ", titleRes=" + this.f57592b + ", tag=" + this.f57593c + ", deeplink=" + this.f57594d + ")";
    }
}
