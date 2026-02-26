package fusion.biz.yandexMap.runtime.attribute;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p780yg.AbstractC23211a;
import r90.C20698b;

/* renamed from: fusion.biz.yandexMap.runtime.attribute.a */
/* loaded from: classes4.dex */
public final class C14583a {

    /* renamed from: d */
    public static final a f43098d = new a(null);

    /* renamed from: a */
    public final double f43099a;

    /* renamed from: b */
    public final double f43100b;

    /* renamed from: c */
    public final C20698b f43101c;

    /* renamed from: fusion.biz.yandexMap.runtime.attribute.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C14583a m51239a(Object obj) {
            Double dM60511f;
            Double dM60511f2;
            Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj2 = mapEmptyMap.get("yandexMap_cameraBoundsConfig_minZoom");
            double dDoubleValue = (obj2 == null || (dM60511f2 = AbstractC18807q.m60511f(obj2)) == null) ? 0.0d : dM60511f2.doubleValue();
            Object obj3 = mapEmptyMap.get("yandexMap_cameraBoundsConfig_maxZoom");
            return new C14583a(dDoubleValue, (obj3 == null || (dM60511f = AbstractC18807q.m60511f(obj3)) == null) ? 21.0d : dM60511f.doubleValue(), C20698b.f60926c.m66230a(mapEmptyMap.get("yandexMap_cameraBoundsConfig_latLngBounds")));
        }

        public a() {
        }
    }

    public C14583a(double d11, double d12, C20698b c20698b) {
        this.f43099a = d11;
        this.f43100b = d12;
        this.f43101c = c20698b;
    }

    /* renamed from: a */
    public final C20698b m51236a() {
        return this.f43101c;
    }

    /* renamed from: b */
    public final double m51237b() {
        return this.f43100b;
    }

    /* renamed from: c */
    public final double m51238c() {
        return this.f43099a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14583a)) {
            return false;
        }
        C14583a c14583a = (C14583a) obj;
        return Double.compare(this.f43099a, c14583a.f43099a) == 0 && Double.compare(this.f43100b, c14583a.f43100b) == 0 && Intrinsics.areEqual(this.f43101c, c14583a.f43101c);
    }

    public int hashCode() {
        int iM73543a = ((AbstractC23211a.m73543a(this.f43099a) * 31) + AbstractC23211a.m73543a(this.f43100b)) * 31;
        C20698b c20698b = this.f43101c;
        return iM73543a + (c20698b == null ? 0 : c20698b.hashCode());
    }

    public String toString() {
        return "CameraBoundsConfigAttribute(minZoom=" + this.f43099a + ", maxZoom=" + this.f43100b + ", latLngBounds=" + this.f43101c + ")";
    }
}
