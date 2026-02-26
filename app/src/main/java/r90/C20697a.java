package r90;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: r90.a */
/* loaded from: classes4.dex */
public final class C20697a {

    /* renamed from: c */
    public static final a f60923c = new a(null);

    /* renamed from: a */
    public final AbstractC22301e.b f60924a;

    /* renamed from: b */
    public final AbstractC22301e.b f60925b;

    /* renamed from: r90.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20697a m66227a(Object obj) {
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
            return new C20697a(bVarM33479c2, bVarM33479c);
        }

        public a() {
        }
    }

    public C20697a(AbstractC22301e.b x11, AbstractC22301e.b y11) {
        Intrinsics.checkNotNullParameter(x11, "x");
        Intrinsics.checkNotNullParameter(y11, "y");
        this.f60924a = x11;
        this.f60925b = y11;
    }

    /* renamed from: a */
    public final AbstractC22301e.b m66225a() {
        return this.f60924a;
    }

    /* renamed from: b */
    public final AbstractC22301e.b m66226b() {
        return this.f60925b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20697a)) {
            return false;
        }
        C20697a c20697a = (C20697a) obj;
        return Intrinsics.areEqual(this.f60924a, c20697a.f60924a) && Intrinsics.areEqual(this.f60925b, c20697a.f60925b);
    }

    public int hashCode() {
        return (this.f60924a.hashCode() * 31) + this.f60925b.hashCode();
    }

    public String toString() {
        return "AnchorPoint(x=" + this.f60924a + ", y=" + this.f60925b + ")";
    }
}
