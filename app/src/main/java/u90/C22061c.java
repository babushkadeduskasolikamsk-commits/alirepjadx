package u90;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p592rx.C21316g;

/* renamed from: u90.c */
/* loaded from: classes3.dex */
public final class C22061c {

    /* renamed from: g */
    public static final a f65561g = new a(null);

    /* renamed from: a */
    public final Long f65562a;

    /* renamed from: b */
    public final Long f65563b;

    /* renamed from: c */
    public final Boolean f65564c;

    /* renamed from: d */
    public final Long f65565d;

    /* renamed from: e */
    public final Long f65566e;

    /* renamed from: f */
    public final Long f65567f;

    /* renamed from: u90.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final Object m70336b(Object obj, C21316g c21316g, Object obj2) {
            Object obj3 = ((Map) obj).get(LFAtomTypes.f43413d.m51550d().m73996j(c21316g, obj2));
            if (obj3 != null) {
                return AbstractC18807q.m60518m(obj3);
            }
            return null;
        }

        /* renamed from: a */
        public final C22061c m70337a(C21316g state, Object obj) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!(obj instanceof Map)) {
                return null;
            }
            Object objM70336b = m70336b(obj, state, AtomTypes.f27163d.m32989u().m65721k());
            Object objM70336b2 = m70336b(obj, state, "color");
            boolean zM60508c = AbstractC18807q.m60508c(((Map) obj).get("isUnderline"));
            Object objM70336b3 = m70336b(obj, state, "icon_tint");
            Object objM70336b4 = m70336b(obj, state, "badge_bg_color");
            Object objM70336b5 = m70336b(obj, state, "badge_text_config");
            ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
            return new C22061c(c8855a.m33477a(objM70336b), c8855a.m33477a(objM70336b2), Boolean.valueOf(zM60508c), c8855a.m33477a(objM70336b3), c8855a.m33477a(objM70336b4), c8855a.m33477a(objM70336b5));
        }

        public a() {
        }
    }

    public C22061c(Long l11, Long l12, Boolean bool, Long l13, Long l14, Long l15) {
        this.f65562a = l11;
        this.f65563b = l12;
        this.f65564c = bool;
        this.f65565d = l13;
        this.f65566e = l14;
        this.f65567f = l15;
    }

    /* renamed from: a */
    public final Long m70333a() {
        return this.f65562a;
    }

    /* renamed from: b */
    public final Long m70334b() {
        return this.f65565d;
    }

    /* renamed from: c */
    public final Long m70335c() {
        return this.f65563b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22061c)) {
            return false;
        }
        C22061c c22061c = (C22061c) obj;
        return Intrinsics.areEqual(this.f65562a, c22061c.f65562a) && Intrinsics.areEqual(this.f65563b, c22061c.f65563b) && Intrinsics.areEqual(this.f65564c, c22061c.f65564c) && Intrinsics.areEqual(this.f65565d, c22061c.f65565d) && Intrinsics.areEqual(this.f65566e, c22061c.f65566e) && Intrinsics.areEqual(this.f65567f, c22061c.f65567f);
    }

    public int hashCode() {
        Long l11 = this.f65562a;
        int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
        Long l12 = this.f65563b;
        int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
        Boolean bool = this.f65564c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l13 = this.f65565d;
        int iHashCode4 = (iHashCode3 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.f65566e;
        int iHashCode5 = (iHashCode4 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.f65567f;
        return iHashCode5 + (l15 != null ? l15.hashCode() : 0);
    }

    public String toString() {
        return "ButtonPalette(backgroundColor=" + this.f65562a + ", textColor=" + this.f65563b + ", isTextUnderline=" + this.f65564c + ", iconTint=" + this.f65565d + ", badgeTint=" + this.f65566e + ", badgeTintTextConfig=" + this.f65567f + ")";
    }
}
