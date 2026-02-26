package r90;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p780yg.AbstractC23211a;

/* renamed from: r90.d */
/* loaded from: classes4.dex */
public final class C20700d {

    /* renamed from: e */
    public static final a f60932e = new a(null);

    /* renamed from: a */
    public final C20704h f60933a;

    /* renamed from: b */
    public final double f60934b;

    /* renamed from: c */
    public final double f60935c;

    /* renamed from: d */
    public final double f60936d;

    /* renamed from: r90.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20700d m66239a(Object obj) {
            Object obj2;
            Double dM60511f;
            Double dM60511f2;
            Double dM60511f3;
            if (obj instanceof Map) {
                Map map = (Map) obj;
                C20704h c20704hM66261a = C20704h.f60949c.m66261a(map.get("point"));
                if (c20704hM66261a != null && (obj2 = map.get("zoom")) != null && (dM60511f = AbstractC18807q.m60511f(obj2)) != null) {
                    double dDoubleValue = dM60511f.doubleValue();
                    Object obj3 = map.get("azimuth");
                    if (obj3 != null && (dM60511f2 = AbstractC18807q.m60511f(obj3)) != null) {
                        double dDoubleValue2 = dM60511f2.doubleValue();
                        Object obj4 = map.get("tilt");
                        if (obj4 != null && (dM60511f3 = AbstractC18807q.m60511f(obj4)) != null) {
                            return new C20700d(c20704hM66261a, dDoubleValue, dDoubleValue2, dM60511f3.doubleValue());
                        }
                    }
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20700d(C20704h point, double d11, double d12, double d13) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.f60933a = point;
        this.f60934b = d11;
        this.f60935c = d12;
        this.f60936d = d13;
    }

    /* renamed from: a */
    public final double m66234a() {
        return this.f60935c;
    }

    /* renamed from: b */
    public final C20704h m66235b() {
        return this.f60933a;
    }

    /* renamed from: c */
    public final double m66236c() {
        return this.f60936d;
    }

    /* renamed from: d */
    public final double m66237d() {
        return this.f60934b;
    }

    /* renamed from: e */
    public Map m66238e() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("point", this.f60933a.m66260c());
        mapCreateMapBuilder.put("zoom", Double.valueOf(this.f60934b));
        mapCreateMapBuilder.put("azimuth", Double.valueOf(this.f60935c));
        mapCreateMapBuilder.put("tilt", Double.valueOf(this.f60936d));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20700d)) {
            return false;
        }
        C20700d c20700d = (C20700d) obj;
        return Intrinsics.areEqual(this.f60933a, c20700d.f60933a) && Double.compare(this.f60934b, c20700d.f60934b) == 0 && Double.compare(this.f60935c, c20700d.f60935c) == 0 && Double.compare(this.f60936d, c20700d.f60936d) == 0;
    }

    public int hashCode() {
        return (((((this.f60933a.hashCode() * 31) + AbstractC23211a.m73543a(this.f60934b)) * 31) + AbstractC23211a.m73543a(this.f60935c)) * 31) + AbstractC23211a.m73543a(this.f60936d);
    }

    public String toString() {
        return "CameraPosition(point=" + this.f60933a + ", zoom=" + this.f60934b + ", azimuth=" + this.f60935c + ", tilt=" + this.f60936d + ")";
    }
}
