package r90;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r90.C20704h;

/* renamed from: r90.b */
/* loaded from: classes4.dex */
public final class C20698b {

    /* renamed from: c */
    public static final a f60926c = new a(null);

    /* renamed from: a */
    public final C20704h f60927a;

    /* renamed from: b */
    public final C20704h f60928b;

    /* renamed from: r90.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20698b m66230a(Object obj) {
            C20704h c20704hM66261a;
            if (!(obj instanceof Map)) {
                return null;
            }
            C20704h.a aVar = C20704h.f60949c;
            Map map = (Map) obj;
            C20704h c20704hM66261a2 = aVar.m66261a(map.get("southWest"));
            if (c20704hM66261a2 == null || (c20704hM66261a = aVar.m66261a(map.get("northEast"))) == null) {
                return null;
            }
            return new C20698b(c20704hM66261a2, c20704hM66261a);
        }

        public a() {
        }
    }

    public C20698b(C20704h southWest, C20704h northEast) {
        Intrinsics.checkNotNullParameter(southWest, "southWest");
        Intrinsics.checkNotNullParameter(northEast, "northEast");
        this.f60927a = southWest;
        this.f60928b = northEast;
    }

    /* renamed from: a */
    public final C20704h m66228a() {
        return this.f60928b;
    }

    /* renamed from: b */
    public final C20704h m66229b() {
        return this.f60927a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20698b)) {
            return false;
        }
        C20698b c20698b = (C20698b) obj;
        return Intrinsics.areEqual(this.f60927a, c20698b.f60927a) && Intrinsics.areEqual(this.f60928b, c20698b.f60928b);
    }

    public int hashCode() {
        return (this.f60927a.hashCode() * 31) + this.f60928b.hashCode();
    }

    public String toString() {
        return "BoundingBox(southWest=" + this.f60927a + ", northEast=" + this.f60928b + ")";
    }
}
