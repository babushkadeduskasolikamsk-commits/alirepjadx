package r90;

import fusion.biz.yandexMap.structure.pojo.CameraAnimationType;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p780yg.AbstractC23211a;

/* renamed from: r90.c */
/* loaded from: classes4.dex */
public final class C20699c {

    /* renamed from: c */
    public static final a f60929c = new a(null);

    /* renamed from: a */
    public final CameraAnimationType f60930a;

    /* renamed from: b */
    public final double f60931b;

    /* renamed from: r90.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20699c m66233a(Object obj) {
            Map map;
            Object obj2;
            String strM60513h;
            Object obj3;
            Double dM60511f;
            CameraAnimationType cameraAnimationType;
            if ((obj instanceof Map) && (obj2 = (map = (Map) obj).get("type")) != null && (strM60513h = AbstractC18807q.m60513h(obj2)) != null && (obj3 = map.get("duration")) != null && (dM60511f = AbstractC18807q.m60511f(obj3)) != null) {
                double dDoubleValue = dM60511f.doubleValue();
                if (Intrinsics.areEqual(strM60513h, "SMOOTH")) {
                    cameraAnimationType = CameraAnimationType.SMOOTH;
                } else if (Intrinsics.areEqual(strM60513h, "LINEAR")) {
                    cameraAnimationType = CameraAnimationType.LINEAR;
                }
                return new C20699c(cameraAnimationType, dDoubleValue);
            }
            return null;
        }

        public a() {
        }
    }

    public C20699c(CameraAnimationType type, double d11) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f60930a = type;
        this.f60931b = d11;
    }

    /* renamed from: a */
    public final double m66231a() {
        return this.f60931b;
    }

    /* renamed from: b */
    public final CameraAnimationType m66232b() {
        return this.f60930a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20699c)) {
            return false;
        }
        C20699c c20699c = (C20699c) obj;
        return this.f60930a == c20699c.f60930a && Double.compare(this.f60931b, c20699c.f60931b) == 0;
    }

    public int hashCode() {
        return (this.f60930a.hashCode() * 31) + AbstractC23211a.m73543a(this.f60931b);
    }

    public String toString() {
        return "CameraAnimation(type=" + this.f60930a + ", duration=" + this.f60931b + ")";
    }
}
