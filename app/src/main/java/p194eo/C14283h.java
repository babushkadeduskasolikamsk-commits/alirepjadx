package p194eo;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: eo.h */
/* loaded from: classes4.dex */
public final class C14283h {

    /* renamed from: a */
    public final String f42195a;

    /* renamed from: b */
    public final String f42196b;

    /* renamed from: c */
    public final String f42197c;

    /* renamed from: d */
    public final String f42198d;

    public C14283h(String title, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f42195a = title;
        this.f42196b = str;
        this.f42197c = str2;
        this.f42198d = str3;
    }

    /* renamed from: b */
    public static /* synthetic */ C14283h m50419b(C14283h c14283h, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c14283h.f42195a;
        }
        if ((i11 & 2) != 0) {
            str2 = c14283h.f42196b;
        }
        if ((i11 & 4) != 0) {
            str3 = c14283h.f42197c;
        }
        if ((i11 & 8) != 0) {
            str4 = c14283h.f42198d;
        }
        return c14283h.m50420a(str, str2, str3, str4);
    }

    /* renamed from: a */
    public final C14283h m50420a(String title, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new C14283h(title, str, str2, str3);
    }

    /* renamed from: c */
    public final String m50421c() {
        return this.f42196b;
    }

    /* renamed from: d */
    public final String m50422d() {
        return this.f42197c;
    }

    /* renamed from: e */
    public final String m50423e() {
        return this.f42198d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14283h)) {
            return false;
        }
        C14283h c14283h = (C14283h) obj;
        return Intrinsics.areEqual(this.f42195a, c14283h.f42195a) && Intrinsics.areEqual(this.f42196b, c14283h.f42196b) && Intrinsics.areEqual(this.f42197c, c14283h.f42197c) && Intrinsics.areEqual(this.f42198d, c14283h.f42198d);
    }

    /* renamed from: f */
    public final String m50424f() {
        return this.f42195a;
    }

    public int hashCode() {
        int iHashCode = this.f42195a.hashCode() * 31;
        String str = this.f42196b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f42197c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42198d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Share(title=" + this.f42195a + ", content=" + this.f42196b + ", imageUrl=" + this.f42197c + ", link=" + this.f42198d + ")";
    }
}
