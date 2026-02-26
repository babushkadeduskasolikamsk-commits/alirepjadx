package p554rg;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rg.a */
/* loaded from: classes.dex */
public final class C20809a {

    /* renamed from: a */
    public final List f61572a;

    /* renamed from: b */
    public final List f61573b;

    /* renamed from: c */
    public final List f61574c;

    public C20809a(List schemes, List hostPatterns, List pathPatterns) {
        Intrinsics.checkNotNullParameter(schemes, "schemes");
        Intrinsics.checkNotNullParameter(hostPatterns, "hostPatterns");
        Intrinsics.checkNotNullParameter(pathPatterns, "pathPatterns");
        this.f61572a = schemes;
        this.f61573b = hostPatterns;
        this.f61574c = pathPatterns;
    }

    /* renamed from: a */
    public final List m66653a() {
        return this.f61573b;
    }

    /* renamed from: b */
    public final List m66654b() {
        return this.f61574c;
    }

    /* renamed from: c */
    public final List m66655c() {
        return this.f61572a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20809a)) {
            return false;
        }
        C20809a c20809a = (C20809a) obj;
        return Intrinsics.areEqual(this.f61572a, c20809a.f61572a) && Intrinsics.areEqual(this.f61573b, c20809a.f61573b) && Intrinsics.areEqual(this.f61574c, c20809a.f61574c);
    }

    public int hashCode() {
        return (((this.f61572a.hashCode() * 31) + this.f61573b.hashCode()) * 31) + this.f61574c.hashCode();
    }

    public String toString() {
        return "ComponentFilter(schemes=" + this.f61572a + ", hostPatterns=" + this.f61573b + ", pathPatterns=" + this.f61574c + ")";
    }
}
