package u90;

import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import uy.AbstractC22301e;

/* renamed from: u90.d */
/* loaded from: classes3.dex */
public final class C22062d {

    /* renamed from: f */
    public static final a f65568f = new a(null);

    /* renamed from: a */
    public final AbstractC22301e f65569a;

    /* renamed from: b */
    public final AbstractC22301e f65570b;

    /* renamed from: c */
    public final Long f65571c;

    /* renamed from: d */
    public final Long f65572d;

    /* renamed from: e */
    public final Boolean f65573e;

    /* renamed from: u90.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final Object m70343b(Object obj, String str) {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 != null) {
                return AbstractC18807q.m60518m(obj2);
            }
            return null;
        }

        /* renamed from: a */
        public final C22062d m70344a(Object obj) {
            if (!(obj instanceof Map)) {
                return null;
            }
            Object objM70343b = m70343b(obj, "progress_stroke_width");
            Object objM70343b2 = m70343b(obj, "progress_radius");
            Object objM70343b3 = m70343b(obj, "progress_color");
            Object objM70343b4 = m70343b(obj, "progress_bg_color");
            Object objM70343b5 = m70343b(obj, "is_progress_stroke_round");
            ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
            return new C22062d(c8855a.m33479c(objM70343b), c8855a.m33479c(objM70343b2), c8855a.m33477a(objM70343b3), c8855a.m33477a(objM70343b4), Boolean.valueOf(AbstractC18807q.m60508c(objM70343b5)));
        }

        public a() {
        }
    }

    public C22062d(AbstractC22301e abstractC22301e, AbstractC22301e abstractC22301e2, Long l11, Long l12, Boolean bool) {
        this.f65569a = abstractC22301e;
        this.f65570b = abstractC22301e2;
        this.f65571c = l11;
        this.f65572d = l12;
        this.f65573e = bool;
    }

    /* renamed from: a */
    public final Long m70338a() {
        return this.f65572d;
    }

    /* renamed from: b */
    public final Long m70339b() {
        return this.f65571c;
    }

    /* renamed from: c */
    public final AbstractC22301e m70340c() {
        return this.f65570b;
    }

    /* renamed from: d */
    public final AbstractC22301e m70341d() {
        return this.f65569a;
    }

    /* renamed from: e */
    public final Boolean m70342e() {
        return this.f65573e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22062d)) {
            return false;
        }
        C22062d c22062d = (C22062d) obj;
        return Intrinsics.areEqual(this.f65569a, c22062d.f65569a) && Intrinsics.areEqual(this.f65570b, c22062d.f65570b) && Intrinsics.areEqual(this.f65571c, c22062d.f65571c) && Intrinsics.areEqual(this.f65572d, c22062d.f65572d) && Intrinsics.areEqual(this.f65573e, c22062d.f65573e);
    }

    public int hashCode() {
        AbstractC22301e abstractC22301e = this.f65569a;
        int iHashCode = (abstractC22301e == null ? 0 : abstractC22301e.hashCode()) * 31;
        AbstractC22301e abstractC22301e2 = this.f65570b;
        int iHashCode2 = (iHashCode + (abstractC22301e2 == null ? 0 : abstractC22301e2.hashCode())) * 31;
        Long l11 = this.f65571c;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f65572d;
        int iHashCode4 = (iHashCode3 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Boolean bool = this.f65573e;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "ButtonProgress(strokeWidth=" + this.f65569a + ", radius=" + this.f65570b + ", color=" + this.f65571c + ", backgroundColor=" + this.f65572d + ", isStrokeRound=" + this.f65573e + ")";
    }
}
