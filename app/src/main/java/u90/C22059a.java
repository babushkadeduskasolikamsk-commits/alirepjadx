package u90;

import com.fusion.nodes.standard.TextNode;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import uy.AbstractC22301e;
import uy.C22303g;

/* renamed from: u90.a */
/* loaded from: classes3.dex */
public final class C22059a {

    /* renamed from: j */
    public static final a f65547j = new a(null);

    /* renamed from: a */
    public final String f65548a;

    /* renamed from: b */
    public final TextNode.C8834a f65549b;

    /* renamed from: c */
    public final AbstractC22301e f65550c;

    /* renamed from: d */
    public final C22303g f65551d;

    /* renamed from: e */
    public final AbstractC22301e f65552e;

    /* renamed from: f */
    public final AbstractC22301e f65553f;

    /* renamed from: g */
    public final AbstractC22301e f65554g;

    /* renamed from: h */
    public final Long f65555h;

    /* renamed from: i */
    public final Boolean f65556i;

    /* renamed from: u90.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final Object m70326b(Object obj, String str) {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 != null) {
                return AbstractC18807q.m60518m(obj2);
            }
            return null;
        }

        /* renamed from: a */
        public final C22059a m70327a(Object obj) {
            Object objM60518m;
            if (!(obj instanceof Map)) {
                return null;
            }
            Object objM70326b = m70326b(obj, "badge_text");
            String string = (objM70326b == null || (objM60518m = AbstractC18807q.m60518m(objM70326b)) == null) ? null : objM60518m.toString();
            TextNode.C8834a c8834aM33270b = TextNode.C8834a.f27436f.m33270b(((Map) obj).get("badge_text_config"));
            Object objM70326b2 = m70326b(obj, "badge_radius");
            Object objM70326b3 = m70326b(obj, "badge_bg_color");
            ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
            AbstractC22301e.b bVarM33479c = c8855a.m33479c(m70326b(obj, "badge_padding_horizontal"));
            AbstractC22301e.b bVarM33479c2 = c8855a.m33479c(m70326b(obj, "badge_padding_vertical"));
            Object objM70326b4 = m70326b(obj, "badge_offset");
            Object objM70326b5 = m70326b(obj, "badge_offset_x");
            Object objM70326b6 = m70326b(obj, "badge_offset_y");
            Object objM70326b7 = m70326b(obj, "badge_show_text");
            return new C22059a(string, c8834aM33270b, c8855a.m33479c(objM70326b2), new C22303g(bVarM33479c, bVarM33479c2, bVarM33479c, bVarM33479c2), c8855a.m33479c(objM70326b4), c8855a.m33479c(objM70326b5), c8855a.m33479c(objM70326b6), c8855a.m33477a(objM70326b3), objM70326b7 != null ? Boolean.valueOf(AbstractC18807q.m60508c(objM70326b7)) : null);
        }

        public a() {
        }
    }

    public C22059a(String str, TextNode.C8834a c8834a, AbstractC22301e abstractC22301e, C22303g padding, AbstractC22301e abstractC22301e2, AbstractC22301e abstractC22301e3, AbstractC22301e abstractC22301e4, Long l11, Boolean bool) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f65548a = str;
        this.f65549b = c8834a;
        this.f65550c = abstractC22301e;
        this.f65551d = padding;
        this.f65552e = abstractC22301e2;
        this.f65553f = abstractC22301e3;
        this.f65554g = abstractC22301e4;
        this.f65555h = l11;
        this.f65556i = bool;
    }

    /* renamed from: a */
    public final Long m70317a() {
        return this.f65555h;
    }

    /* renamed from: b */
    public final TextNode.C8834a m70318b() {
        return this.f65549b;
    }

    /* renamed from: c */
    public final AbstractC22301e m70319c() {
        return this.f65552e;
    }

    /* renamed from: d */
    public final AbstractC22301e m70320d() {
        return this.f65553f;
    }

    /* renamed from: e */
    public final AbstractC22301e m70321e() {
        return this.f65554g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22059a)) {
            return false;
        }
        C22059a c22059a = (C22059a) obj;
        return Intrinsics.areEqual(this.f65548a, c22059a.f65548a) && Intrinsics.areEqual(this.f65549b, c22059a.f65549b) && Intrinsics.areEqual(this.f65550c, c22059a.f65550c) && Intrinsics.areEqual(this.f65551d, c22059a.f65551d) && Intrinsics.areEqual(this.f65552e, c22059a.f65552e) && Intrinsics.areEqual(this.f65553f, c22059a.f65553f) && Intrinsics.areEqual(this.f65554g, c22059a.f65554g) && Intrinsics.areEqual(this.f65555h, c22059a.f65555h) && Intrinsics.areEqual(this.f65556i, c22059a.f65556i);
    }

    /* renamed from: f */
    public final C22303g m70322f() {
        return this.f65551d;
    }

    /* renamed from: g */
    public final AbstractC22301e m70323g() {
        return this.f65550c;
    }

    /* renamed from: h */
    public final Boolean m70324h() {
        return this.f65556i;
    }

    public int hashCode() {
        String str = this.f65548a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextNode.C8834a c8834a = this.f65549b;
        int iHashCode2 = (iHashCode + (c8834a == null ? 0 : c8834a.hashCode())) * 31;
        AbstractC22301e abstractC22301e = this.f65550c;
        int iHashCode3 = (((iHashCode2 + (abstractC22301e == null ? 0 : abstractC22301e.hashCode())) * 31) + this.f65551d.hashCode()) * 31;
        AbstractC22301e abstractC22301e2 = this.f65552e;
        int iHashCode4 = (iHashCode3 + (abstractC22301e2 == null ? 0 : abstractC22301e2.hashCode())) * 31;
        AbstractC22301e abstractC22301e3 = this.f65553f;
        int iHashCode5 = (iHashCode4 + (abstractC22301e3 == null ? 0 : abstractC22301e3.hashCode())) * 31;
        AbstractC22301e abstractC22301e4 = this.f65554g;
        int iHashCode6 = (iHashCode5 + (abstractC22301e4 == null ? 0 : abstractC22301e4.hashCode())) * 31;
        Long l11 = this.f65555h;
        int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool = this.f65556i;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    /* renamed from: i */
    public final String m70325i() {
        return this.f65548a;
    }

    public String toString() {
        return "ButtonBadge(text=" + this.f65548a + ", config=" + this.f65549b + ", radius=" + this.f65550c + ", padding=" + this.f65551d + ", offset=" + this.f65552e + ", offsetX=" + this.f65553f + ", offsetY=" + this.f65554g + ", color=" + this.f65555h + ", showText=" + this.f65556i + ")";
    }
}
