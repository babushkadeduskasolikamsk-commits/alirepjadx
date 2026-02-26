package fusion.biz.yandexMap.runtime.attribute;

import androidx.paging.AbstractC2394o;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kw.AbstractC18807q;

/* renamed from: fusion.biz.yandexMap.runtime.attribute.b */
/* loaded from: classes4.dex */
public final class C14584b {

    /* renamed from: f */
    public static final a f43102f = new a(null);

    /* renamed from: a */
    public final boolean f43103a;

    /* renamed from: b */
    public final boolean f43104b;

    /* renamed from: c */
    public final boolean f43105c;

    /* renamed from: d */
    public final boolean f43106d;

    /* renamed from: e */
    public final boolean f43107e;

    /* renamed from: fusion.biz.yandexMap.runtime.attribute.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C14584b m51245a(Object obj) {
            Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj2 = mapEmptyMap.get("yandexMap_gesturesConfig_zoomGesturesEnabled");
            boolean zM60508c = obj2 != null ? AbstractC18807q.m60508c(obj2) : true;
            Object obj3 = mapEmptyMap.get("yandexMap_gesturesConfig_scrollGesturesEnabled");
            boolean zM60508c2 = obj3 != null ? AbstractC18807q.m60508c(obj3) : true;
            Object obj4 = mapEmptyMap.get("yandexMap_gesturesConfig_tiltGesturesEnabled");
            boolean zM60508c3 = obj4 != null ? AbstractC18807q.m60508c(obj4) : true;
            Object obj5 = mapEmptyMap.get("yandexMap_gesturesConfig_rotateGesturesEnabled");
            boolean zM60508c4 = obj5 != null ? AbstractC18807q.m60508c(obj5) : true;
            Object obj6 = mapEmptyMap.get("yandexMap_gesturesConfig_fastTapEnabled");
            return new C14584b(zM60508c, zM60508c2, zM60508c3, zM60508c4, obj6 != null ? AbstractC18807q.m60508c(obj6) : true);
        }

        public a() {
        }
    }

    public C14584b(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f43103a = z11;
        this.f43104b = z12;
        this.f43105c = z13;
        this.f43106d = z14;
        this.f43107e = z15;
    }

    /* renamed from: a */
    public final boolean m51240a() {
        return this.f43107e;
    }

    /* renamed from: b */
    public final boolean m51241b() {
        return this.f43106d;
    }

    /* renamed from: c */
    public final boolean m51242c() {
        return this.f43104b;
    }

    /* renamed from: d */
    public final boolean m51243d() {
        return this.f43105c;
    }

    /* renamed from: e */
    public final boolean m51244e() {
        return this.f43103a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14584b)) {
            return false;
        }
        C14584b c14584b = (C14584b) obj;
        return this.f43103a == c14584b.f43103a && this.f43104b == c14584b.f43104b && this.f43105c == c14584b.f43105c && this.f43106d == c14584b.f43106d && this.f43107e == c14584b.f43107e;
    }

    public int hashCode() {
        return (((((((AbstractC2394o.m11299a(this.f43103a) * 31) + AbstractC2394o.m11299a(this.f43104b)) * 31) + AbstractC2394o.m11299a(this.f43105c)) * 31) + AbstractC2394o.m11299a(this.f43106d)) * 31) + AbstractC2394o.m11299a(this.f43107e);
    }

    public String toString() {
        return "GesturesConfigAttribute(zoomGesturesEnabled=" + this.f43103a + ", scrollGesturesEnabled=" + this.f43104b + ", tiltGesturesEnabled=" + this.f43105c + ", rotateGesturesEnabled=" + this.f43106d + ", fastTapEnabled=" + this.f43107e + ")";
    }
}
