package r90;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r90.m */
/* loaded from: classes4.dex */
public final class C20709m {

    /* renamed from: e */
    public static final a f60963e = new a(null);

    /* renamed from: a */
    public final C20704h f60964a;

    /* renamed from: b */
    public final C20704h f60965b;

    /* renamed from: c */
    public final C20704h f60966c;

    /* renamed from: d */
    public final C20704h f60967d;

    /* renamed from: r90.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20709m(C20704h topLeft, C20704h topRight, C20704h bottomLeft, C20704h bottomRight) {
        Intrinsics.checkNotNullParameter(topLeft, "topLeft");
        Intrinsics.checkNotNullParameter(topRight, "topRight");
        Intrinsics.checkNotNullParameter(bottomLeft, "bottomLeft");
        Intrinsics.checkNotNullParameter(bottomRight, "bottomRight");
        this.f60964a = topLeft;
        this.f60965b = topRight;
        this.f60966c = bottomLeft;
        this.f60967d = bottomRight;
    }

    /* renamed from: a */
    public Map m66274a() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("topLeft", this.f60964a.m66260c());
        mapCreateMapBuilder.put("topRight", this.f60965b.m66260c());
        mapCreateMapBuilder.put("bottomLeft", this.f60966c.m66260c());
        mapCreateMapBuilder.put("bottomRight", this.f60967d.m66260c());
        return MapsKt.build(mapCreateMapBuilder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20709m)) {
            return false;
        }
        C20709m c20709m = (C20709m) obj;
        return Intrinsics.areEqual(this.f60964a, c20709m.f60964a) && Intrinsics.areEqual(this.f60965b, c20709m.f60965b) && Intrinsics.areEqual(this.f60966c, c20709m.f60966c) && Intrinsics.areEqual(this.f60967d, c20709m.f60967d);
    }

    public int hashCode() {
        return (((((this.f60964a.hashCode() * 31) + this.f60965b.hashCode()) * 31) + this.f60966c.hashCode()) * 31) + this.f60967d.hashCode();
    }

    public String toString() {
        return "VisibleRegion(topLeft=" + this.f60964a + ", topRight=" + this.f60965b + ", bottomLeft=" + this.f60966c + ", bottomRight=" + this.f60967d + ")";
    }
}
