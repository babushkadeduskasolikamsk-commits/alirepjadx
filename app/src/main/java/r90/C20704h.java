package r90;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kw.AbstractC18807q;
import p780yg.AbstractC23211a;

/* renamed from: r90.h */
/* loaded from: classes4.dex */
public final class C20704h {

    /* renamed from: c */
    public static final a f60949c = new a(null);

    /* renamed from: a */
    public final double f60950a;

    /* renamed from: b */
    public final double f60951b;

    /* renamed from: r90.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20704h m66261a(Object obj) {
            Map map;
            Object obj2;
            Double dM60511f;
            Double dM60511f2;
            if ((obj instanceof Map) && (obj2 = (map = (Map) obj).get("latitude")) != null && (dM60511f = AbstractC18807q.m60511f(obj2)) != null) {
                double dDoubleValue = dM60511f.doubleValue();
                Object obj3 = map.get("longitude");
                if (obj3 != null && (dM60511f2 = AbstractC18807q.m60511f(obj3)) != null) {
                    return new C20704h(dDoubleValue, dM60511f2.doubleValue());
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20704h(double d11, double d12) {
        this.f60950a = d11;
        this.f60951b = d12;
    }

    /* renamed from: a */
    public final double m66258a() {
        return this.f60950a;
    }

    /* renamed from: b */
    public final double m66259b() {
        return this.f60951b;
    }

    /* renamed from: c */
    public Map m66260c() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("latitude", Double.valueOf(this.f60950a));
        mapCreateMapBuilder.put("longitude", Double.valueOf(this.f60951b));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20704h)) {
            return false;
        }
        C20704h c20704h = (C20704h) obj;
        return Double.compare(this.f60950a, c20704h.f60950a) == 0 && Double.compare(this.f60951b, c20704h.f60951b) == 0;
    }

    public int hashCode() {
        return (AbstractC23211a.m73543a(this.f60950a) * 31) + AbstractC23211a.m73543a(this.f60951b);
    }

    public String toString() {
        return "Point(latitude=" + this.f60950a + ", longitude=" + this.f60951b + ")";
    }
}
