package com.fusion.nodes.standard;

import com.adjust.sdk.Constants;
import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.attribute.C8815e;
import com.fusion.nodes.attribute.C8817g;
import com.fusion.nodes.attribute.C8819i;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;
import p310iw.InterfaceC16873a;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.C22302f;
import uy.C22303g;

/* renamed from: com.fusion.nodes.standard.p */
/* loaded from: classes.dex */
public abstract class AbstractC8853p {

    /* renamed from: a */
    public int f27566a;

    /* renamed from: b */
    public final String f27567b = "View";

    /* renamed from: c */
    public String f27568c;

    /* renamed from: d */
    public b f27569d;

    /* renamed from: e */
    public C8819i f27570e;

    /* renamed from: f */
    public c f27571f;

    /* renamed from: com.fusion.nodes.standard.p$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC8816f f27572a;

        /* renamed from: b */
        public final InterfaceC8816f f27573b;

        /* renamed from: c */
        public final InterfaceC8816f f27574c;

        /* renamed from: d */
        public final InterfaceC8816f f27575d;

        /* renamed from: e */
        public final InterfaceC8816f f27576e;

        public a(InterfaceC8816f width, InterfaceC8816f height, InterfaceC8816f weight, InterfaceC8816f gravity, InterfaceC8816f margin) {
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(height, "height");
            Intrinsics.checkNotNullParameter(weight, "weight");
            Intrinsics.checkNotNullParameter(gravity, "gravity");
            Intrinsics.checkNotNullParameter(margin, "margin");
            this.f27572a = width;
            this.f27573b = height;
            this.f27574c = weight;
            this.f27575d = gravity;
            this.f27576e = margin;
        }

        /* renamed from: a */
        public final InterfaceC8816f m33375a() {
            return this.f27575d;
        }

        /* renamed from: b */
        public final InterfaceC8816f m33376b() {
            return this.f27573b;
        }

        /* renamed from: c */
        public final InterfaceC8816f m33377c() {
            return this.f27576e;
        }

        /* renamed from: d */
        public final InterfaceC8816f m33378d() {
            return this.f27574c;
        }

        /* renamed from: e */
        public final InterfaceC8816f m33379e() {
            return this.f27572a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f27572a, aVar.f27572a) && Intrinsics.areEqual(this.f27573b, aVar.f27573b) && Intrinsics.areEqual(this.f27574c, aVar.f27574c) && Intrinsics.areEqual(this.f27575d, aVar.f27575d) && Intrinsics.areEqual(this.f27576e, aVar.f27576e);
        }

        public int hashCode() {
            return (((((((this.f27572a.hashCode() * 31) + this.f27573b.hashCode()) * 31) + this.f27574c.hashCode()) * 31) + this.f27575d.hashCode()) * 31) + this.f27576e.hashCode();
        }

        public String toString() {
            return "LayoutAttributes(width=" + this.f27572a + ", height=" + this.f27573b + ", weight=" + this.f27574c + ", gravity=" + this.f27575d + ", margin=" + this.f27576e + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.p$b */
    public static final class b {

        /* renamed from: a */
        public final C8817g f27577a;

        /* renamed from: b */
        public final ViewNodeFactory f27578b;

        /* renamed from: c */
        public final List f27579c;

        public b(C8817g contextScope, ViewNodeFactory factory, List attributes) {
            Intrinsics.checkNotNullParameter(contextScope, "contextScope");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            this.f27577a = contextScope;
            this.f27578b = factory;
            this.f27579c = attributes;
        }

        /* renamed from: a */
        public final List m33380a() {
            return this.f27579c;
        }

        /* renamed from: b */
        public final C8817g m33381b() {
            return this.f27577a;
        }

        /* renamed from: c */
        public final ViewNodeFactory m33382c() {
            return this.f27578b;
        }
    }

    /* renamed from: com.fusion.nodes.standard.p$c */
    public static final class c {

        /* renamed from: a */
        public final Lazy f27580a;

        /* renamed from: b */
        public final InterfaceC8816f f27581b;

        public c(Lazy id2, InterfaceC8816f key) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f27580a = id2;
            this.f27581b = key;
        }

        /* renamed from: a */
        public final Lazy m33383a() {
            return this.f27580a;
        }

        /* renamed from: b */
        public final InterfaceC8816f m33384b() {
            return this.f27581b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f27580a, cVar.f27580a) && Intrinsics.areEqual(this.f27581b, cVar.f27581b);
        }

        public int hashCode() {
            return (this.f27580a.hashCode() * 31) + this.f27581b.hashCode();
        }

        public String toString() {
            return "StateAttributes(id=" + this.f27580a + ", key=" + this.f27581b + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.p$d */
    public static final class d {

        /* renamed from: a */
        public final long f27582a;

        /* renamed from: b */
        public final String f27583b;

        public d(long j11, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f27582a = j11;
            this.f27583b = key;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f27582a == dVar.f27582a && Intrinsics.areEqual(this.f27583b, dVar.f27583b);
        }

        public int hashCode() {
            return (AbstractC0051k.m126a(this.f27582a) * 31) + this.f27583b.hashCode();
        }

        public String toString() {
            return "StateKey(id=" + this.f27582a + ", key=" + this.f27583b + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.p$e */
    public static final class e {

        /* renamed from: a */
        public final C22302f f27584a;

        /* renamed from: b */
        public final C22302f f27585b;

        /* renamed from: c */
        public final C22302f f27586c;

        public e(C22302f c22302f, C22302f c22302f2, C22302f c22302f3) {
            this.f27584a = c22302f;
            this.f27585b = c22302f2;
            this.f27586c = c22302f3;
        }

        /* renamed from: a */
        public final C22302f m33385a() {
            return this.f27585b;
        }

        /* renamed from: b */
        public final C22302f m33386b() {
            return this.f27586c;
        }

        /* renamed from: c */
        public final C22302f m33387c() {
            return this.f27584a;
        }
    }

    /* renamed from: com.fusion.nodes.standard.p$f */
    public static final class f {

        /* renamed from: a */
        public final InterfaceC8816f f27587a;

        /* renamed from: b */
        public final InterfaceC8816f f27588b;

        /* renamed from: c */
        public final InterfaceC8816f f27589c;

        /* renamed from: d */
        public final InterfaceC8816f f27590d;

        /* renamed from: e */
        public final InterfaceC8816f f27591e;

        /* renamed from: f */
        public final InterfaceC8816f f27592f;

        /* renamed from: g */
        public final InterfaceC8816f f27593g;

        /* renamed from: h */
        public final InterfaceC8816f f27594h;

        /* renamed from: i */
        public final InterfaceC8816f f27595i;

        /* renamed from: j */
        public final InterfaceC8816f f27596j;

        /* renamed from: k */
        public final InterfaceC8816f f27597k;

        /* renamed from: l */
        public final InterfaceC8816f f27598l;

        /* renamed from: m */
        public final InterfaceC8816f f27599m;

        public f(InterfaceC8816f testTag, InterfaceC8816f alpha, InterfaceC8816f padding, InterfaceC8816f background, InterfaceC8816f isEnabled, InterfaceC8816f isVisible, InterfaceC8816f isUsed, InterfaceC8816f semantics, InterfaceC8816f rotation, InterfaceC8816f minWidth, InterfaceC8816f minHeight, InterfaceC8816f maxWidth, InterfaceC8816f maxHeight) {
            Intrinsics.checkNotNullParameter(testTag, "testTag");
            Intrinsics.checkNotNullParameter(alpha, "alpha");
            Intrinsics.checkNotNullParameter(padding, "padding");
            Intrinsics.checkNotNullParameter(background, "background");
            Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
            Intrinsics.checkNotNullParameter(isVisible, "isVisible");
            Intrinsics.checkNotNullParameter(isUsed, "isUsed");
            Intrinsics.checkNotNullParameter(semantics, "semantics");
            Intrinsics.checkNotNullParameter(rotation, "rotation");
            Intrinsics.checkNotNullParameter(minWidth, "minWidth");
            Intrinsics.checkNotNullParameter(minHeight, "minHeight");
            Intrinsics.checkNotNullParameter(maxWidth, "maxWidth");
            Intrinsics.checkNotNullParameter(maxHeight, "maxHeight");
            this.f27587a = testTag;
            this.f27588b = alpha;
            this.f27589c = padding;
            this.f27590d = background;
            this.f27591e = isEnabled;
            this.f27592f = isVisible;
            this.f27593g = isUsed;
            this.f27594h = semantics;
            this.f27595i = rotation;
            this.f27596j = minWidth;
            this.f27597k = minHeight;
            this.f27598l = maxWidth;
            this.f27599m = maxHeight;
        }

        /* renamed from: a */
        public final InterfaceC8816f m33388a() {
            return this.f27588b;
        }

        /* renamed from: b */
        public final InterfaceC8816f m33389b() {
            return this.f27590d;
        }

        /* renamed from: c */
        public final InterfaceC8816f m33390c() {
            return this.f27599m;
        }

        /* renamed from: d */
        public final InterfaceC8816f m33391d() {
            return this.f27598l;
        }

        /* renamed from: e */
        public final InterfaceC8816f m33392e() {
            return this.f27597k;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f27587a, fVar.f27587a) && Intrinsics.areEqual(this.f27588b, fVar.f27588b) && Intrinsics.areEqual(this.f27589c, fVar.f27589c) && Intrinsics.areEqual(this.f27590d, fVar.f27590d) && Intrinsics.areEqual(this.f27591e, fVar.f27591e) && Intrinsics.areEqual(this.f27592f, fVar.f27592f) && Intrinsics.areEqual(this.f27593g, fVar.f27593g) && Intrinsics.areEqual(this.f27594h, fVar.f27594h) && Intrinsics.areEqual(this.f27595i, fVar.f27595i) && Intrinsics.areEqual(this.f27596j, fVar.f27596j) && Intrinsics.areEqual(this.f27597k, fVar.f27597k) && Intrinsics.areEqual(this.f27598l, fVar.f27598l) && Intrinsics.areEqual(this.f27599m, fVar.f27599m);
        }

        /* renamed from: f */
        public final InterfaceC8816f m33393f() {
            return this.f27596j;
        }

        /* renamed from: g */
        public final InterfaceC8816f m33394g() {
            return this.f27589c;
        }

        /* renamed from: h */
        public final InterfaceC8816f m33395h() {
            return this.f27595i;
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.f27587a.hashCode() * 31) + this.f27588b.hashCode()) * 31) + this.f27589c.hashCode()) * 31) + this.f27590d.hashCode()) * 31) + this.f27591e.hashCode()) * 31) + this.f27592f.hashCode()) * 31) + this.f27593g.hashCode()) * 31) + this.f27594h.hashCode()) * 31) + this.f27595i.hashCode()) * 31) + this.f27596j.hashCode()) * 31) + this.f27597k.hashCode()) * 31) + this.f27598l.hashCode()) * 31) + this.f27599m.hashCode();
        }

        /* renamed from: i */
        public final InterfaceC8816f m33396i() {
            return this.f27594h;
        }

        /* renamed from: j */
        public final InterfaceC8816f m33397j() {
            return this.f27591e;
        }

        /* renamed from: k */
        public final InterfaceC8816f m33398k() {
            return this.f27593g;
        }

        /* renamed from: l */
        public final InterfaceC8816f m33399l() {
            return this.f27592f;
        }

        public String toString() {
            return "ViewAttributes(testTag=" + this.f27587a + ", alpha=" + this.f27588b + ", padding=" + this.f27589c + ", background=" + this.f27590d + ", isEnabled=" + this.f27591e + ", isVisible=" + this.f27592f + ", isUsed=" + this.f27593g + ", semantics=" + this.f27594h + ", rotation=" + this.f27595i + ", minWidth=" + this.f27596j + ", minHeight=" + this.f27597k + ", maxWidth=" + this.f27598l + ", maxHeight=" + this.f27599m + ")";
        }
    }

    /* renamed from: A */
    public final void m33353A(FusionContext context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        m33362k().m33381b().m33175e(context, fusionScope);
    }

    /* renamed from: a */
    public final void m33354a(InterfaceC16873a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        d dVarM33364m = m33364m();
        if (dVarM33364m != null) {
            m33360h().m32428u(dVarM33364m, state);
        }
    }

    /* renamed from: b */
    public final void m33355b(Function0 viewUpdater) {
        Intrinsics.checkNotNullParameter(viewUpdater, "viewUpdater");
        m33365o().m33176a(viewUpdater);
    }

    /* renamed from: c */
    public final void m33356c() {
        this.f27566a = UInt.m74412constructorimpl(this.f27566a + 1);
    }

    /* renamed from: d */
    public abstract String mo33036d();

    /* renamed from: e */
    public final InterfaceC16873a m33357e() {
        d dVarM33364m = m33364m();
        if (dVarM33364m != null) {
            return m33360h().m32431x(dVarM33364m);
        }
        return null;
    }

    /* renamed from: f */
    public final String m33358f() {
        return this.f27568c;
    }

    /* renamed from: g */
    public final C22297a m33359g() {
        return (C22297a) mo33039q().m33389b().getValue();
    }

    /* renamed from: h */
    public final FusionContext m33360h() {
        return m33362k().m33381b().m33171a();
    }

    /* renamed from: i */
    public final AbstractC22301e m33361i() {
        return (AbstractC22301e) mo33037j().m33376b().getValue();
    }

    /* renamed from: j */
    public abstract a mo33037j();

    /* renamed from: k */
    public final b m33362k() {
        b bVar = this.f27569d;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Constants.REFERRER_API_META);
        return null;
    }

    /* renamed from: l */
    public final C22303g m33363l() {
        return (C22303g) mo33039q().m33394g().getValue();
    }

    /* renamed from: m */
    public final d m33364m() {
        Lazy lazyM33383a;
        Long l11;
        String str;
        InterfaceC8816f interfaceC8816fM33384b;
        c cVar = this.f27571f;
        if (cVar == null || (lazyM33383a = cVar.m33383a()) == null || (l11 = (Long) lazyM33383a.getValue()) == null) {
            return null;
        }
        long jLongValue = l11.longValue();
        c cVar2 = this.f27571f;
        if (cVar2 == null || (interfaceC8816fM33384b = cVar2.m33384b()) == null || (str = (String) interfaceC8816fM33384b.getValue()) == null) {
            str = "";
        }
        return new d(jLongValue, str);
    }

    /* renamed from: n */
    public abstract e mo33038n();

    /* renamed from: o */
    public final C8819i m33365o() {
        C8819i c8819i = this.f27570e;
        if (c8819i != null) {
            return c8819i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateCallbackHolder");
        return null;
    }

    /* renamed from: p */
    public final int m33366p() {
        return this.f27566a;
    }

    /* renamed from: q */
    public abstract f mo33039q();

    /* renamed from: r */
    public final Double m33367r() {
        return (Double) mo33037j().m33378d().getValue();
    }

    /* renamed from: s */
    public final AbstractC22301e m33368s() {
        return (AbstractC22301e) mo33037j().m33379e().getValue();
    }

    /* renamed from: t */
    public final void m33369t(c cVar) {
        this.f27571f = cVar;
    }

    /* renamed from: u */
    public final boolean m33370u() {
        return !Intrinsics.areEqual(mo33039q().m33397j().getValue(), Boolean.FALSE);
    }

    /* renamed from: v */
    public void mo33226v() {
        Iterator it = m33362k().m33380a().iterator();
        while (it.hasNext()) {
            ((C8815e) it.next()).m33168h();
        }
    }

    /* renamed from: w */
    public final void m33371w(String str) {
        this.f27568c = str;
    }

    /* renamed from: x */
    public final void m33372x(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f27569d = bVar;
    }

    /* renamed from: y */
    public final void m33373y(C8819i c8819i) {
        Intrinsics.checkNotNullParameter(c8819i, "<set-?>");
        this.f27570e = c8819i;
    }

    /* renamed from: z */
    public final boolean m33374z() {
        return m33364m() == null;
    }
}
