package androidx.navigation;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.n */
/* loaded from: classes3.dex */
public final class C2259n {

    /* renamed from: a */
    public final boolean f8210a;

    /* renamed from: b */
    public final boolean f8211b;

    /* renamed from: c */
    public final int f8212c;

    /* renamed from: d */
    public final boolean f8213d;

    /* renamed from: e */
    public final boolean f8214e;

    /* renamed from: f */
    public final int f8215f;

    /* renamed from: g */
    public final int f8216g;

    /* renamed from: h */
    public final int f8217h;

    /* renamed from: i */
    public final int f8218i;

    /* renamed from: j */
    public String f8219j;

    /* renamed from: androidx.navigation.n$a */
    public static final class a {

        /* renamed from: a */
        public boolean f8220a;

        /* renamed from: b */
        public boolean f8221b;

        /* renamed from: d */
        public String f8223d;

        /* renamed from: e */
        public boolean f8224e;

        /* renamed from: f */
        public boolean f8225f;

        /* renamed from: c */
        public int f8222c = -1;

        /* renamed from: g */
        public int f8226g = -1;

        /* renamed from: h */
        public int f8227h = -1;

        /* renamed from: i */
        public int f8228i = -1;

        /* renamed from: j */
        public int f8229j = -1;

        /* renamed from: i */
        public static /* synthetic */ a m10832i(a aVar, int i11, boolean z11, boolean z12, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                z12 = false;
            }
            return aVar.m10839g(i11, z11, z12);
        }

        /* renamed from: a */
        public final C2259n m10833a() {
            String str = this.f8223d;
            return str != null ? new C2259n(this.f8220a, this.f8221b, str, this.f8224e, this.f8225f, this.f8226g, this.f8227h, this.f8228i, this.f8229j) : new C2259n(this.f8220a, this.f8221b, this.f8222c, this.f8224e, this.f8225f, this.f8226g, this.f8227h, this.f8228i, this.f8229j);
        }

        /* renamed from: b */
        public final a m10834b(int i11) {
            this.f8226g = i11;
            return this;
        }

        /* renamed from: c */
        public final a m10835c(int i11) {
            this.f8227h = i11;
            return this;
        }

        /* renamed from: d */
        public final a m10836d(boolean z11) {
            this.f8220a = z11;
            return this;
        }

        /* renamed from: e */
        public final a m10837e(int i11) {
            this.f8228i = i11;
            return this;
        }

        /* renamed from: f */
        public final a m10838f(int i11) {
            this.f8229j = i11;
            return this;
        }

        /* renamed from: g */
        public final a m10839g(int i11, boolean z11, boolean z12) {
            this.f8222c = i11;
            this.f8223d = null;
            this.f8224e = z11;
            this.f8225f = z12;
            return this;
        }

        /* renamed from: h */
        public final a m10840h(String str, boolean z11, boolean z12) {
            this.f8223d = str;
            this.f8222c = -1;
            this.f8224e = z11;
            this.f8225f = z12;
            return this;
        }

        /* renamed from: j */
        public final a m10841j(boolean z11) {
            this.f8221b = z11;
            return this;
        }
    }

    public C2259n(boolean z11, boolean z12, int i11, boolean z13, boolean z14, int i12, int i13, int i14, int i15) {
        this.f8210a = z11;
        this.f8211b = z12;
        this.f8212c = i11;
        this.f8213d = z13;
        this.f8214e = z14;
        this.f8215f = i12;
        this.f8216g = i13;
        this.f8217h = i14;
        this.f8218i = i15;
    }

    /* renamed from: a */
    public final int m10822a() {
        return this.f8215f;
    }

    /* renamed from: b */
    public final int m10823b() {
        return this.f8216g;
    }

    /* renamed from: c */
    public final int m10824c() {
        return this.f8217h;
    }

    /* renamed from: d */
    public final int m10825d() {
        return this.f8218i;
    }

    /* renamed from: e */
    public final int m10826e() {
        return this.f8212c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C2259n)) {
            C2259n c2259n = (C2259n) obj;
            if (this.f8210a == c2259n.f8210a && this.f8211b == c2259n.f8211b && this.f8212c == c2259n.f8212c && Intrinsics.areEqual(this.f8219j, c2259n.f8219j) && this.f8213d == c2259n.f8213d && this.f8214e == c2259n.f8214e && this.f8215f == c2259n.f8215f && this.f8216g == c2259n.f8216g && this.f8217h == c2259n.f8217h && this.f8218i == c2259n.f8218i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m10827f() {
        return this.f8219j;
    }

    /* renamed from: g */
    public final boolean m10828g() {
        return this.f8213d;
    }

    /* renamed from: h */
    public final boolean m10829h() {
        return this.f8210a;
    }

    public int hashCode() {
        int i11 = (((((m10829h() ? 1 : 0) * 31) + (m10831j() ? 1 : 0)) * 31) + this.f8212c) * 31;
        String str = this.f8219j;
        return ((((((((((((i11 + (str != null ? str.hashCode() : 0)) * 31) + (m10828g() ? 1 : 0)) * 31) + (m10830i() ? 1 : 0)) * 31) + this.f8215f) * 31) + this.f8216g) * 31) + this.f8217h) * 31) + this.f8218i;
    }

    /* renamed from: i */
    public final boolean m10830i() {
        return this.f8214e;
    }

    /* renamed from: j */
    public final boolean m10831j() {
        return this.f8211b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C2259n.class.getSimpleName());
        sb2.append("(");
        if (this.f8210a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f8211b) {
            sb2.append("restoreState ");
        }
        String str = this.f8219j;
        if ((str != null || this.f8212c != -1) && str != null) {
            sb2.append("popUpTo(");
            String str2 = this.f8219j;
            if (str2 != null) {
                sb2.append(str2);
            } else {
                sb2.append("0x");
                sb2.append(Integer.toHexString(this.f8212c));
            }
            if (this.f8213d) {
                sb2.append(" inclusive");
            }
            if (this.f8214e) {
                sb2.append(" saveState");
            }
            sb2.append(")");
        }
        if (this.f8215f != -1 || this.f8216g != -1 || this.f8217h != -1 || this.f8218i != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(this.f8215f));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(this.f8216g));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(this.f8217h));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(this.f8218i));
            sb2.append(")");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public C2259n(boolean z11, boolean z12, String str, boolean z13, boolean z14, int i11, int i12, int i13, int i14) {
        this(z11, z12, NavDestination.f8109j.m10698a(str).hashCode(), z13, z14, i11, i12, i13, i14);
        this.f8219j = str;
    }
}
