package r90;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kw.AbstractC18807q;
import p780yg.AbstractC23211a;

/* renamed from: r90.n */
/* loaded from: classes4.dex */
public final class C20710n {

    /* renamed from: c */
    public static final a f60968c = new a(null);

    /* renamed from: a */
    public final double f60969a;

    /* renamed from: b */
    public final double f60970b;

    /* renamed from: r90.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20710n m66278a(Object obj) {
            Map map;
            Object obj2;
            Double dM60511f;
            Double dM60511f2;
            if ((obj instanceof Map) && (obj2 = (map = (Map) obj).get("x")) != null && (dM60511f = AbstractC18807q.m60511f(obj2)) != null) {
                double dDoubleValue = dM60511f.doubleValue();
                Object obj3 = map.get("y");
                if (obj3 != null && (dM60511f2 = AbstractC18807q.m60511f(obj3)) != null) {
                    return new C20710n(dDoubleValue, dM60511f2.doubleValue());
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20710n(double d11, double d12) {
        this.f60969a = d11;
        this.f60970b = d12;
    }

    /* renamed from: a */
    public final double m66275a() {
        return this.f60969a;
    }

    /* renamed from: b */
    public final double m66276b() {
        return this.f60970b;
    }

    /* renamed from: c */
    public Map m66277c() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("x", Double.valueOf(this.f60969a));
        mapCreateMapBuilder.put("y", Double.valueOf(this.f60970b));
        return MapsKt.build(mapCreateMapBuilder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20710n)) {
            return false;
        }
        C20710n c20710n = (C20710n) obj;
        return Double.compare(this.f60969a, c20710n.f60969a) == 0 && Double.compare(this.f60970b, c20710n.f60970b) == 0;
    }

    public int hashCode() {
        return (AbstractC23211a.m73543a(this.f60969a) * 31) + AbstractC23211a.m73543a(this.f60970b);
    }

    public String toString() {
        return "XYPoint(x=" + this.f60969a + ", y=" + this.f60970b + ")";
    }
}
