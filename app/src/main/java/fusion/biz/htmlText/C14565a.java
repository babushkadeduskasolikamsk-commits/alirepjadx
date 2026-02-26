package fusion.biz.htmlText;

import androidx.paging.AbstractC2394o;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.FontStyle;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p796yx.AbstractC23267c;
import uy.AbstractC22301e;

/* renamed from: fusion.biz.htmlText.a */
/* loaded from: classes4.dex */
public final class C14565a extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f42997g;

    /* renamed from: h */
    public final AbstractC8853p.a f42998h;

    /* renamed from: i */
    public final AbstractC8853p.e f42999i;

    /* renamed from: j */
    public final InterfaceC8816f f43000j;

    /* renamed from: k */
    public final InterfaceC8816f f43001k;

    /* renamed from: l */
    public final String f43002l;

    /* renamed from: fusion.biz.htmlText.a$a */
    public static final class a {

        /* renamed from: f */
        public static final C23717a f43003f = new C23717a(null);

        /* renamed from: g */
        public static final a f43004g = new a(Long.valueOf(AbstractC23267c.m73639d("#000000", 0, 2, null)), Long.valueOf(AbstractC23267c.m73639d("#ff0000", 0, 2, null)), false, new AbstractC22301e.b.C23849b(16.0d), FontStyle.Regular);

        /* renamed from: a */
        public final Long f43005a;

        /* renamed from: b */
        public final Long f43006b;

        /* renamed from: c */
        public boolean f43007c;

        /* renamed from: d */
        public final AbstractC22301e.b f43008d;

        /* renamed from: e */
        public final FontStyle f43009e;

        /* renamed from: fusion.biz.htmlText.a$a$a, reason: collision with other inner class name */
        public static final class C23717a {
            public /* synthetic */ C23717a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m51141a() {
                return a.f43004g;
            }

            /* renamed from: b */
            public final a m51142b(Object obj) {
                if (!(obj instanceof Map)) {
                    return m51141a();
                }
                Map map = (Map) obj;
                Object obj2 = map.get("color");
                Object obj3 = map.get("linkColor");
                Object obj4 = map.get("isUnderlineLink");
                Object obj5 = map.get("fontSize");
                Object obj6 = map.get("fontStyle");
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                Long lM33477a = c8855a.m33477a(obj2);
                Long lM33477a2 = c8855a.m33477a(obj3);
                boolean zM60508c = AbstractC18807q.m60508c(obj4);
                AbstractC22301e.b bVarM33479c = c8855a.m33479c(obj5);
                FontStyle.Companion companion = FontStyle.INSTANCE;
                Long lM60512g = AbstractC18807q.m60512g(obj6);
                return new a(lM33477a, lM33477a2, zM60508c, bVarM33479c, companion.m33196a(lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null));
            }

            public C23717a() {
            }
        }

        public a(Long l11, Long l12, boolean z11, AbstractC22301e.b bVar, FontStyle fontStyle) {
            Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
            this.f43005a = l11;
            this.f43006b = l12;
            this.f43007c = z11;
            this.f43008d = bVar;
            this.f43009e = fontStyle;
        }

        /* renamed from: b */
        public final Long m51136b() {
            return this.f43005a;
        }

        /* renamed from: c */
        public final AbstractC22301e.b m51137c() {
            return this.f43008d;
        }

        /* renamed from: d */
        public final FontStyle m51138d() {
            return this.f43009e;
        }

        /* renamed from: e */
        public final Long m51139e() {
            return this.f43006b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f43005a, aVar.f43005a) && Intrinsics.areEqual(this.f43006b, aVar.f43006b) && this.f43007c == aVar.f43007c && Intrinsics.areEqual(this.f43008d, aVar.f43008d) && this.f43009e == aVar.f43009e;
        }

        /* renamed from: f */
        public final boolean m51140f() {
            return this.f43007c;
        }

        public int hashCode() {
            Long l11 = this.f43005a;
            int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
            Long l12 = this.f43006b;
            int iHashCode2 = (((iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31) + AbstractC2394o.m11299a(this.f43007c)) * 31;
            AbstractC22301e.b bVar = this.f43008d;
            return ((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.f43009e.hashCode();
        }

        public String toString() {
            return "Config(color=" + this.f43005a + ", linkColor=" + this.f43006b + ", isUnderlineLink=" + this.f43007c + ", fontSize=" + this.f43008d + ", fontStyle=" + this.f43009e + ")";
        }
    }

    public C14565a(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f text, InterfaceC8816f config) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f42997g = viewAttributes;
        this.f42998h = layoutAttributes;
        this.f42999i = tapAttributes;
        this.f43000j = text;
        this.f43001k = config;
        this.f43002l = "HTMLText";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51133B() {
        return this.f43001k;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51134C() {
        return this.f43000j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43002l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14565a)) {
            return false;
        }
        C14565a c14565a = (C14565a) obj;
        return Intrinsics.areEqual(this.f42997g, c14565a.f42997g) && Intrinsics.areEqual(this.f42998h, c14565a.f42998h) && Intrinsics.areEqual(this.f42999i, c14565a.f42999i) && Intrinsics.areEqual(this.f43000j, c14565a.f43000j) && Intrinsics.areEqual(this.f43001k, c14565a.f43001k);
    }

    public int hashCode() {
        return (((((((this.f42997g.hashCode() * 31) + this.f42998h.hashCode()) * 31) + this.f42999i.hashCode()) * 31) + this.f43000j.hashCode()) * 31) + this.f43001k.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f42998h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f42999i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f42997g;
    }

    public String toString() {
        return "HTMLTextNode(viewAttributes=" + this.f42997g + ", layoutAttributes=" + this.f42998h + ", tapAttributes=" + this.f42999i + ", text=" + this.f43000j + ", config=" + this.f43001k + ")";
    }
}
