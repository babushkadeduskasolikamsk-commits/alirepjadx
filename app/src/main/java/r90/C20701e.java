package r90;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p780yg.AbstractC23211a;

/* renamed from: r90.e */
/* loaded from: classes4.dex */
public final class C20701e {

    /* renamed from: c */
    public static final a f60937c = new a(null);

    /* renamed from: a */
    public final C20704h f60938a;

    /* renamed from: b */
    public final double f60939b;

    /* renamed from: r90.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20701e m66242a(Object obj) {
            Object obj2;
            Double dM60511f;
            if (obj instanceof Map) {
                Map map = (Map) obj;
                C20704h c20704hM66261a = C20704h.f60949c.m66261a(map.get("center"));
                if (c20704hM66261a != null && (obj2 = map.get("radius")) != null && (dM60511f = AbstractC18807q.m60511f(obj2)) != null) {
                    return new C20701e(c20704hM66261a, dM60511f.doubleValue());
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20701e(C20704h center, double d11) {
        Intrinsics.checkNotNullParameter(center, "center");
        this.f60938a = center;
        this.f60939b = d11;
    }

    /* renamed from: a */
    public final C20704h m66240a() {
        return this.f60938a;
    }

    /* renamed from: b */
    public final double m66241b() {
        return this.f60939b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20701e)) {
            return false;
        }
        C20701e c20701e = (C20701e) obj;
        return Intrinsics.areEqual(this.f60938a, c20701e.f60938a) && Double.compare(this.f60939b, c20701e.f60939b) == 0;
    }

    public int hashCode() {
        return (this.f60938a.hashCode() * 31) + AbstractC23211a.m73543a(this.f60939b);
    }

    public String toString() {
        return "Circle(center=" + this.f60938a + ", radius=" + this.f60939b + ")";
    }
}
