package u90;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import uy.AbstractC22301e;

/* renamed from: u90.b */
/* loaded from: classes3.dex */
public final class C22060b {

    /* renamed from: d */
    public static final a f65557d = new a(null);

    /* renamed from: a */
    public final String f65558a;

    /* renamed from: b */
    public final AbstractC22301e f65559b;

    /* renamed from: c */
    public final Long f65560c;

    /* renamed from: u90.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final Object m70331b(Object obj, String str) {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 != null) {
                return AbstractC18807q.m60518m(obj2);
            }
            return null;
        }

        /* renamed from: a */
        public final C22060b m70332a(Object obj) {
            if (!(obj instanceof Map)) {
                return null;
            }
            Object objM70331b = m70331b(obj, "icon_source");
            String string = objM70331b != null ? objM70331b.toString() : null;
            Object obj2 = ((Map) obj).get("icon_size");
            Object objM70331b2 = m70331b(obj, "icon_tint");
            ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
            return new C22060b(string, c8855a.m33478b(obj2), c8855a.m33477a(objM70331b2));
        }

        public a() {
        }
    }

    public C22060b(String str, AbstractC22301e abstractC22301e, Long l11) {
        this.f65558a = str;
        this.f65559b = abstractC22301e;
        this.f65560c = l11;
    }

    /* renamed from: a */
    public final AbstractC22301e m70328a() {
        return this.f65559b;
    }

    /* renamed from: b */
    public final String m70329b() {
        return this.f65558a;
    }

    /* renamed from: c */
    public final Long m70330c() {
        return this.f65560c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22060b)) {
            return false;
        }
        C22060b c22060b = (C22060b) obj;
        return Intrinsics.areEqual(this.f65558a, c22060b.f65558a) && Intrinsics.areEqual(this.f65559b, c22060b.f65559b) && Intrinsics.areEqual(this.f65560c, c22060b.f65560c);
    }

    public int hashCode() {
        String str = this.f65558a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AbstractC22301e abstractC22301e = this.f65559b;
        int iHashCode2 = (iHashCode + (abstractC22301e == null ? 0 : abstractC22301e.hashCode())) * 31;
        Long l11 = this.f65560c;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "ButtonIcon(source=" + this.f65558a + ", size=" + this.f65559b + ", tint=" + this.f65560c + ")";
    }
}
