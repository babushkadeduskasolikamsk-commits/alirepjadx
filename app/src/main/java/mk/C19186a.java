package mk;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: mk.a */
/* loaded from: classes4.dex */
public final class C19186a {

    /* renamed from: a */
    public final long f55916a;

    /* renamed from: b */
    public final String f55917b;

    /* renamed from: c */
    public final String f55918c;

    /* renamed from: d */
    public final String f55919d;

    /* renamed from: e */
    public final String f55920e;

    /* renamed from: f */
    public final C19188c f55921f;

    /* renamed from: g */
    public final String f55922g;

    /* renamed from: h */
    public final C19187b f55923h;

    public C19186a(long j11, String firstName, String lastName, String avatarUrl, String str, C19188c c19188c, String str2, C19187b c19187b) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        this.f55916a = j11;
        this.f55917b = firstName;
        this.f55918c = lastName;
        this.f55919d = avatarUrl;
        this.f55920e = str;
        this.f55921f = c19188c;
        this.f55922g = str2;
        this.f55923h = c19187b;
    }

    /* renamed from: a */
    public final long m61494a() {
        return this.f55916a;
    }

    /* renamed from: b */
    public final String m61495b() {
        return this.f55919d;
    }

    /* renamed from: c */
    public final String m61496c() {
        return this.f55920e;
    }

    /* renamed from: d */
    public final String m61497d() {
        return this.f55917b;
    }

    /* renamed from: e */
    public final String m61498e() {
        return this.f55918c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19186a)) {
            return false;
        }
        C19186a c19186a = (C19186a) obj;
        return this.f55916a == c19186a.f55916a && Intrinsics.areEqual(this.f55917b, c19186a.f55917b) && Intrinsics.areEqual(this.f55918c, c19186a.f55918c) && Intrinsics.areEqual(this.f55919d, c19186a.f55919d) && Intrinsics.areEqual(this.f55920e, c19186a.f55920e) && Intrinsics.areEqual(this.f55921f, c19186a.f55921f) && Intrinsics.areEqual(this.f55922g, c19186a.f55922g) && Intrinsics.areEqual(this.f55923h, c19186a.f55923h);
    }

    /* renamed from: f */
    public final C19187b m61499f() {
        return this.f55923h;
    }

    /* renamed from: g */
    public final String m61500g() {
        return this.f55922g;
    }

    /* renamed from: h */
    public final C19188c m61501h() {
        return this.f55921f;
    }

    public int hashCode() {
        int iM126a = ((((((AbstractC0051k.m126a(this.f55916a) * 31) + this.f55917b.hashCode()) * 31) + this.f55918c.hashCode()) * 31) + this.f55919d.hashCode()) * 31;
        String str = this.f55920e;
        int iHashCode = (iM126a + (str == null ? 0 : str.hashCode())) * 31;
        C19188c c19188c = this.f55921f;
        int iHashCode2 = (iHashCode + (c19188c == null ? 0 : c19188c.hashCode())) * 31;
        String str2 = this.f55922g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C19187b c19187b = this.f55923h;
        return iHashCode3 + (c19187b != null ? c19187b.hashCode() : 0);
    }

    public String toString() {
        return "Account(accountId=" + this.f55916a + ", firstName=" + this.f55917b + ", lastName=" + this.f55918c + ", avatarUrl=" + this.f55919d + ", email=" + this.f55920e + ", phone=" + this.f55921f + ", loginType=" + this.f55922g + ", lastOrder=" + this.f55923h + ")";
    }
}
