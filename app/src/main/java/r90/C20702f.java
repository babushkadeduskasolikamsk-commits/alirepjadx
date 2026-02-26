package r90;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r90.f */
/* loaded from: classes4.dex */
public final class C20702f {

    /* renamed from: g */
    public static final a f60940g = new a(null);

    /* renamed from: a */
    public final C20704h f60941a;

    /* renamed from: b */
    public final C20706j f60942b;

    /* renamed from: c */
    public final C20705i f60943c;

    /* renamed from: d */
    public final C20703g f60944d;

    /* renamed from: e */
    public final C20698b f60945e;

    /* renamed from: f */
    public final C20701e f60946f;

    /* renamed from: r90.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20702f m66249a(C20698b boundingBox) {
            Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
            return new C20702f(null, null, null, null, boundingBox, null, 47, null);
        }

        /* renamed from: b */
        public final C20702f m66250b(C20701e circle) {
            Intrinsics.checkNotNullParameter(circle, "circle");
            return new C20702f(null, null, null, null, null, circle, 31, null);
        }

        /* renamed from: c */
        public final C20702f m66251c(C20703g multiPolygon) {
            Intrinsics.checkNotNullParameter(multiPolygon, "multiPolygon");
            return new C20702f(null, null, null, multiPolygon, null, null, 55, null);
        }

        /* renamed from: d */
        public final C20702f m66252d(C20704h point) {
            Intrinsics.checkNotNullParameter(point, "point");
            return new C20702f(point, null, null, null, null, null, 62, null);
        }

        /* renamed from: e */
        public final C20702f m66253e(C20705i polygon) {
            Intrinsics.checkNotNullParameter(polygon, "polygon");
            return new C20702f(null, null, polygon, null, null, null, 59, null);
        }

        /* renamed from: f */
        public final C20702f m66254f(C20706j polyline) {
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            return new C20702f(null, polyline, null, null, null, null, 61, null);
        }

        /* renamed from: g */
        public final C20702f m66255g(Object obj) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                C20704h c20704hM66261a = C20704h.f60949c.m66261a(map.get("point"));
                if (c20704hM66261a != null) {
                    return C20702f.f60940g.m66252d(c20704hM66261a);
                }
                C20706j c20706jM66266a = C20706j.f60955b.m66266a(map.get("polyline"));
                if (c20706jM66266a != null) {
                    return C20702f.f60940g.m66254f(c20706jM66266a);
                }
                C20705i c20705iM66264a = C20705i.f60952c.m66264a(map.get("polygon"));
                if (c20705iM66264a != null) {
                    return C20702f.f60940g.m66253e(c20705iM66264a);
                }
                C20703g c20703gM66257a = C20703g.f60947b.m66257a(map.get("multiPolygon"));
                if (c20703gM66257a != null) {
                    return C20702f.f60940g.m66251c(c20703gM66257a);
                }
                C20698b c20698bM66230a = C20698b.f60926c.m66230a(map.get("boundingBox"));
                if (c20698bM66230a != null) {
                    return C20702f.f60940g.m66249a(c20698bM66230a);
                }
                C20701e c20701eM66242a = C20701e.f60937c.m66242a(map.get("circle"));
                if (c20701eM66242a != null) {
                    return C20702f.f60940g.m66250b(c20701eM66242a);
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20702f(C20704h c20704h, C20706j c20706j, C20705i c20705i, C20703g c20703g, C20698b c20698b, C20701e c20701e) {
        this.f60941a = c20704h;
        this.f60942b = c20706j;
        this.f60943c = c20705i;
        this.f60944d = c20703g;
        this.f60945e = c20698b;
        this.f60946f = c20701e;
    }

    /* renamed from: a */
    public final C20698b m66243a() {
        return this.f60945e;
    }

    /* renamed from: b */
    public final C20701e m66244b() {
        return this.f60946f;
    }

    /* renamed from: c */
    public final C20703g m66245c() {
        return this.f60944d;
    }

    /* renamed from: d */
    public final C20704h m66246d() {
        return this.f60941a;
    }

    /* renamed from: e */
    public final C20705i m66247e() {
        return this.f60943c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20702f)) {
            return false;
        }
        C20702f c20702f = (C20702f) obj;
        return Intrinsics.areEqual(this.f60941a, c20702f.f60941a) && Intrinsics.areEqual(this.f60942b, c20702f.f60942b) && Intrinsics.areEqual(this.f60943c, c20702f.f60943c) && Intrinsics.areEqual(this.f60944d, c20702f.f60944d) && Intrinsics.areEqual(this.f60945e, c20702f.f60945e) && Intrinsics.areEqual(this.f60946f, c20702f.f60946f);
    }

    /* renamed from: f */
    public final C20706j m66248f() {
        return this.f60942b;
    }

    public int hashCode() {
        C20704h c20704h = this.f60941a;
        int iHashCode = (c20704h != null ? c20704h.hashCode() : 0) * 31;
        C20706j c20706j = this.f60942b;
        int iHashCode2 = (iHashCode + (c20706j != null ? c20706j.hashCode() : 0)) * 31;
        C20705i c20705i = this.f60943c;
        int iHashCode3 = (iHashCode2 + (c20705i != null ? c20705i.hashCode() : 0)) * 31;
        C20703g c20703g = this.f60944d;
        int iHashCode4 = (iHashCode3 + (c20703g != null ? c20703g.hashCode() : 0)) * 31;
        C20698b c20698b = this.f60945e;
        int iHashCode5 = (iHashCode4 + (c20698b != null ? c20698b.hashCode() : 0)) * 31;
        C20701e c20701e = this.f60946f;
        return iHashCode5 + (c20701e != null ? c20701e.hashCode() : 0);
    }

    public /* synthetic */ C20702f(C20704h c20704h, C20706j c20706j, C20705i c20705i, C20703g c20703g, C20698b c20698b, C20701e c20701e, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : c20704h, (i11 & 2) != 0 ? null : c20706j, (i11 & 4) != 0 ? null : c20705i, (i11 & 8) != 0 ? null : c20703g, (i11 & 16) != 0 ? null : c20698b, (i11 & 32) != 0 ? null : c20701e);
    }
}
