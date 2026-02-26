package py;

import com.fusion.C8790l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p536qy.AbstractC20555a;

/* renamed from: py.a */
/* loaded from: classes.dex */
public final class C20302a {

    /* renamed from: a */
    public final AbstractC20555a f59749a;

    /* renamed from: b */
    public final String f59750b;

    /* renamed from: c */
    public final String f59751c;

    /* renamed from: d */
    public final int f59752d;

    /* renamed from: e */
    public final Map f59753e;

    /* renamed from: f */
    public final C8790l f59754f;

    /* renamed from: g */
    public final Map f59755g;

    /* renamed from: h */
    public final Map f59756h;

    /* renamed from: i */
    public final String f59757i;

    public C20302a(AbstractC20555a rootNodeFactory, String moleculeName, String moleculeVersion, int i11, Map constantsCount, C8790l c8790l, Map extraHeaders, Map extensions, String str) {
        Intrinsics.checkNotNullParameter(rootNodeFactory, "rootNodeFactory");
        Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
        Intrinsics.checkNotNullParameter(moleculeVersion, "moleculeVersion");
        Intrinsics.checkNotNullParameter(constantsCount, "constantsCount");
        Intrinsics.checkNotNullParameter(extraHeaders, "extraHeaders");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.f59749a = rootNodeFactory;
        this.f59750b = moleculeName;
        this.f59751c = moleculeVersion;
        this.f59752d = i11;
        this.f59753e = constantsCount;
        this.f59754f = c8790l;
        this.f59755g = extraHeaders;
        this.f59756h = extensions;
        this.f59757i = str;
    }

    /* renamed from: a */
    public final int m64985a() {
        return this.f59752d;
    }

    /* renamed from: b */
    public final Map m64986b() {
        return this.f59756h;
    }

    /* renamed from: c */
    public final Map m64987c() {
        return this.f59755g;
    }

    /* renamed from: d */
    public final String m64988d() {
        return this.f59750b;
    }

    /* renamed from: e */
    public final String m64989e() {
        return this.f59751c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20302a)) {
            return false;
        }
        C20302a c20302a = (C20302a) obj;
        return Intrinsics.areEqual(this.f59749a, c20302a.f59749a) && Intrinsics.areEqual(this.f59750b, c20302a.f59750b) && Intrinsics.areEqual(this.f59751c, c20302a.f59751c) && this.f59752d == c20302a.f59752d && Intrinsics.areEqual(this.f59753e, c20302a.f59753e) && Intrinsics.areEqual(this.f59754f, c20302a.f59754f) && Intrinsics.areEqual(this.f59755g, c20302a.f59755g) && Intrinsics.areEqual(this.f59756h, c20302a.f59756h) && Intrinsics.areEqual(this.f59757i, c20302a.f59757i);
    }

    /* renamed from: f */
    public final AbstractC20555a m64990f() {
        return this.f59749a;
    }

    /* renamed from: g */
    public final C8790l m64991g() {
        return this.f59754f;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f59749a.hashCode() * 31) + this.f59750b.hashCode()) * 31) + this.f59751c.hashCode()) * 31) + this.f59752d) * 31) + this.f59753e.hashCode()) * 31;
        C8790l c8790l = this.f59754f;
        int iHashCode2 = (((((iHashCode + (c8790l == null ? 0 : c8790l.hashCode())) * 31) + this.f59755g.hashCode()) * 31) + this.f59756h.hashCode()) * 31;
        String str = this.f59757i;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FusionMolecule(rootNodeFactory=" + this.f59749a + ", moleculeName=" + this.f59750b + ", moleculeVersion=" + this.f59751c + ", binarySize=" + this.f59752d + ", constantsCount=" + this.f59753e + ", targetFusion=" + this.f59754f + ", extraHeaders=" + this.f59755g + ", extensions=" + this.f59756h + ", moleculeUrl=" + this.f59757i + ")";
    }
}
