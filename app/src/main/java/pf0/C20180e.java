package pf0;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.api.C21067h;

/* renamed from: pf0.e */
/* loaded from: classes6.dex */
public final class C20180e {

    /* renamed from: a */
    public final String f59143a;

    /* renamed from: b */
    public final C20181f f59144b;

    /* renamed from: c */
    public final String f59145c;

    /* renamed from: d */
    public final String f59146d;

    /* renamed from: e */
    public final Map f59147e;

    /* renamed from: f */
    public final String f59148f;

    /* renamed from: g */
    public final C21067h f59149g;

    public C20180e(String str, C20181f c20181f, String str2, String str3, Map map, String str4, C21067h c21067h) {
        this.f59143a = str;
        this.f59144b = c20181f;
        this.f59145c = str2;
        this.f59146d = str3;
        this.f59147e = map;
        this.f59148f = str4;
        this.f59149g = c21067h;
    }

    /* renamed from: a */
    public final Map m64641a() {
        return this.f59147e;
    }

    /* renamed from: b */
    public final String m64642b() {
        return this.f59148f;
    }

    /* renamed from: c */
    public final String m64643c() {
        return this.f59146d;
    }

    /* renamed from: d */
    public final String m64644d() {
        return this.f59145c;
    }

    /* renamed from: e */
    public final C21067h m64645e() {
        return this.f59149g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20180e)) {
            return false;
        }
        C20180e c20180e = (C20180e) obj;
        return Intrinsics.areEqual(this.f59143a, c20180e.f59143a) && Intrinsics.areEqual(this.f59144b, c20180e.f59144b) && Intrinsics.areEqual(this.f59145c, c20180e.f59145c) && Intrinsics.areEqual(this.f59146d, c20180e.f59146d) && Intrinsics.areEqual(this.f59147e, c20180e.f59147e) && Intrinsics.areEqual(this.f59148f, c20180e.f59148f) && Intrinsics.areEqual(this.f59149g, c20180e.f59149g);
    }

    /* renamed from: f */
    public final String m64646f() {
        return this.f59143a;
    }

    /* renamed from: g */
    public final C20181f m64647g() {
        return this.f59144b;
    }

    public final int hashCode() {
        int iHashCode = (this.f59144b.hashCode() + (this.f59143a.hashCode() * 31)) * 31;
        String str = this.f59145c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f59146d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.f59147e;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.f59148f;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C21067h c21067h = this.f59149g;
        return iHashCode5 + (c21067h != null ? c21067h.hashCode() : 0);
    }

    public final String toString() {
        return "";
    }
}
