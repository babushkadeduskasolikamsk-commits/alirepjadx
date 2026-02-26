package fusion.biz.yandexMap.runtime.attribute;

import fusion.biz.yandexMap.runtime.type.GestureFocusPointMode;
import fusion.biz.yandexMap.runtime.type.PointOfView;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import r90.C20707k;
import r90.C20708l;

/* renamed from: fusion.biz.yandexMap.runtime.attribute.c */
/* loaded from: classes4.dex */
public final class C14585c {

    /* renamed from: f */
    public static final a f43108f = new a(null);

    /* renamed from: a */
    public final C20708l f43109a;

    /* renamed from: b */
    public final C20707k f43110b;

    /* renamed from: c */
    public final C20707k f43111c;

    /* renamed from: d */
    public final GestureFocusPointMode f43112d;

    /* renamed from: e */
    public final PointOfView f43113e;

    /* renamed from: fusion.biz.yandexMap.runtime.attribute.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C14585c m51251a(Object obj) {
            Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj2 = mapEmptyMap.get("yandexMap_mapWindowConfig_focusRect");
            Object obj3 = mapEmptyMap.get("yandexMap_mapWindowConfig_focusPoint");
            Object obj4 = mapEmptyMap.get("yandexMap_mapWindowConfig_gestureFocusPoint");
            String strM60513h = AbstractC18807q.m60513h(mapEmptyMap.get("yandexMap_mapWindowConfig_gestureFocusPointMode"));
            String strM60513h2 = AbstractC18807q.m60513h(mapEmptyMap.get("yandexMap_mapWindowConfig_pointOfView"));
            C20708l c20708lM66273a = C20708l.f60960c.m66273a(obj2);
            C20707k.a aVar = C20707k.f60957c;
            return new C14585c(c20708lM66273a, aVar.m66270a(obj3), aVar.m66270a(obj4), GestureFocusPointMode.INSTANCE.m51252a(strM60513h), PointOfView.INSTANCE.m51253a(strM60513h2));
        }

        public a() {
        }
    }

    public C14585c(C20708l c20708l, C20707k c20707k, C20707k c20707k2, GestureFocusPointMode gestureFocusPointMode, PointOfView pointOfView) {
        Intrinsics.checkNotNullParameter(gestureFocusPointMode, "gestureFocusPointMode");
        Intrinsics.checkNotNullParameter(pointOfView, "pointOfView");
        this.f43109a = c20708l;
        this.f43110b = c20707k;
        this.f43111c = c20707k2;
        this.f43112d = gestureFocusPointMode;
        this.f43113e = pointOfView;
    }

    /* renamed from: a */
    public final C20707k m51246a() {
        return this.f43110b;
    }

    /* renamed from: b */
    public final C20708l m51247b() {
        return this.f43109a;
    }

    /* renamed from: c */
    public final C20707k m51248c() {
        return this.f43111c;
    }

    /* renamed from: d */
    public final GestureFocusPointMode m51249d() {
        return this.f43112d;
    }

    /* renamed from: e */
    public final PointOfView m51250e() {
        return this.f43113e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14585c)) {
            return false;
        }
        C14585c c14585c = (C14585c) obj;
        return Intrinsics.areEqual(this.f43109a, c14585c.f43109a) && Intrinsics.areEqual(this.f43110b, c14585c.f43110b) && Intrinsics.areEqual(this.f43111c, c14585c.f43111c) && this.f43112d == c14585c.f43112d && this.f43113e == c14585c.f43113e;
    }

    public int hashCode() {
        C20708l c20708l = this.f43109a;
        int iHashCode = (c20708l == null ? 0 : c20708l.hashCode()) * 31;
        C20707k c20707k = this.f43110b;
        int iHashCode2 = (iHashCode + (c20707k == null ? 0 : c20707k.hashCode())) * 31;
        C20707k c20707k2 = this.f43111c;
        return ((((iHashCode2 + (c20707k2 != null ? c20707k2.hashCode() : 0)) * 31) + this.f43112d.hashCode()) * 31) + this.f43113e.hashCode();
    }

    public String toString() {
        return "MapWindowConfigAttribute(focusRect=" + this.f43109a + ", focusPoint=" + this.f43110b + ", gestureFocusPoint=" + this.f43111c + ", gestureFocusPointMode=" + this.f43112d + ", pointOfView=" + this.f43113e + ")";
    }
}
