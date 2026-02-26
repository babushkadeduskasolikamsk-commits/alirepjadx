package r90;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: r90.k */
/* loaded from: classes4.dex */
public final class C20707k {

    /* renamed from: c */
    public static final a f60957c = new a(null);

    /* renamed from: a */
    public final AbstractC22301e.b f60958a;

    /* renamed from: b */
    public final AbstractC22301e.b f60959b;

    /* renamed from: r90.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20707k m66270a(Object obj) {
            AbstractC22301e.b bVarM33479c;
            if (!(obj instanceof Map)) {
                return null;
            }
            ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
            Map map = (Map) obj;
            AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(map.get("x"));
            if (bVarM33479c2 == null || (bVarM33479c = c8855a.m33479c(map.get("y"))) == null) {
                return null;
            }
            return new C20707k(bVarM33479c2, bVarM33479c);
        }

        public a() {
        }
    }

    public C20707k(AbstractC22301e.b x11, AbstractC22301e.b y11) {
        Intrinsics.checkNotNullParameter(x11, "x");
        Intrinsics.checkNotNullParameter(y11, "y");
        this.f60958a = x11;
        this.f60959b = y11;
    }

    /* renamed from: a */
    public final AbstractC22301e.b m66267a() {
        return this.f60958a;
    }

    /* renamed from: b */
    public final AbstractC22301e.b m66268b() {
        return this.f60959b;
    }

    /* renamed from: c */
    public Map m66269c() {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("x", this.f60958a.toString());
        mapCreateMapBuilder.put("y", this.f60959b.toString());
        return MapsKt.build(mapCreateMapBuilder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20707k)) {
            return false;
        }
        C20707k c20707k = (C20707k) obj;
        return Intrinsics.areEqual(this.f60958a, c20707k.f60958a) && Intrinsics.areEqual(this.f60959b, c20707k.f60959b);
    }

    public int hashCode() {
        return (this.f60958a.hashCode() * 31) + this.f60959b.hashCode();
    }

    public String toString() {
        return "ScreenPoint(x=" + this.f60958a + ", y=" + this.f60959b + ")";
    }
}
