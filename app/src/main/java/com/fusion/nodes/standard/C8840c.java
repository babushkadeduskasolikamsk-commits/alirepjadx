package com.fusion.nodes.standard;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;
import va0.AbstractC22453h;
import va0.C22471z;

/* renamed from: com.fusion.nodes.standard.c */
/* loaded from: classes4.dex */
public final class C8840c extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27460g;

    /* renamed from: h */
    public final AbstractC8853p.a f27461h;

    /* renamed from: i */
    public final AbstractC8853p.e f27462i;

    /* renamed from: j */
    public final InterfaceC8816f f27463j;

    /* renamed from: k */
    public final InterfaceC8816f f27464k;

    /* renamed from: l */
    public final InterfaceC8816f f27465l;

    /* renamed from: m */
    public final InterfaceC8816f f27466m;

    /* renamed from: n */
    public final C22302f f27467n;

    /* renamed from: o */
    public final String f27468o;

    /* renamed from: com.fusion.nodes.standard.c$a */
    public static final class a {

        /* renamed from: a */
        public final FusionContext f27469a;

        /* renamed from: b */
        public final FusionScope f27470b;

        /* renamed from: c */
        public final C8841d f27471c;

        public a(FusionContext context, FusionScope scope, C8841d usage) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(usage, "usage");
            this.f27469a = context;
            this.f27470b = scope;
            this.f27471c = usage;
        }

        /* renamed from: a */
        public final FusionContext m33283a() {
            return this.f27469a;
        }

        /* renamed from: b */
        public final ViewNodeFactory m33284b() {
            return this.f27471c.m33287a();
        }

        /* renamed from: c */
        public final FusionScope m33285c() {
            return this.f27470b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f27469a, aVar.f27469a) && Intrinsics.areEqual(this.f27470b, aVar.f27470b) && Intrinsics.areEqual(this.f27471c, aVar.f27471c);
        }

        public int hashCode() {
            return (((this.f27469a.hashCode() * 31) + this.f27470b.hashCode()) * 31) + this.f27471c.hashCode();
        }

        public String toString() {
            return "Item(context=" + this.f27469a + ", scope=" + this.f27470b + ", usage=" + this.f27471c + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.c$b */
    public static final class b {

        /* renamed from: a */
        public final List f27472a;

        public b(List items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.f27472a = items;
        }

        /* renamed from: a */
        public final List m33286a() {
            return this.f27472a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f27472a, ((b) obj).f27472a);
        }

        public int hashCode() {
            return this.f27472a.hashCode();
        }

        public String toString() {
            return "Part(items=" + this.f27472a + ")";
        }
    }

    public C8840c(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f parts, InterfaceC8816f maxLinesCount, InterfaceC8816f verticalSpacing, InterfaceC8816f horizontalSpacing, C22302f c22302f) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(maxLinesCount, "maxLinesCount");
        Intrinsics.checkNotNullParameter(verticalSpacing, "verticalSpacing");
        Intrinsics.checkNotNullParameter(horizontalSpacing, "horizontalSpacing");
        this.f27460g = viewAttributes;
        this.f27461h = layoutAttributes;
        this.f27462i = tapAttributes;
        this.f27463j = parts;
        this.f27464k = maxLinesCount;
        this.f27465l = verticalSpacing;
        this.f27466m = horizontalSpacing;
        this.f27467n = c22302f;
        this.f27468o = "FlowRow";
    }

    /* renamed from: B */
    public final void m33278B(int i11) {
        C22302f c22302f = this.f27467n;
        if (c22302f != null) {
            C22471z c22471z = new C22471z();
            AbstractC22453h.m71696b(c22471z, "visibleItemCount", Integer.valueOf(i11));
            c22302f.m71180c(c22471z.m71745a());
        }
    }

    /* renamed from: C */
    public final InterfaceC8816f m33279C() {
        return this.f27466m;
    }

    /* renamed from: D */
    public final InterfaceC8816f m33280D() {
        return this.f27464k;
    }

    /* renamed from: E */
    public final InterfaceC8816f m33281E() {
        return this.f27463j;
    }

    /* renamed from: F */
    public final InterfaceC8816f m33282F() {
        return this.f27465l;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27468o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8840c)) {
            return false;
        }
        C8840c c8840c = (C8840c) obj;
        return Intrinsics.areEqual(this.f27460g, c8840c.f27460g) && Intrinsics.areEqual(this.f27461h, c8840c.f27461h) && Intrinsics.areEqual(this.f27462i, c8840c.f27462i) && Intrinsics.areEqual(this.f27463j, c8840c.f27463j) && Intrinsics.areEqual(this.f27464k, c8840c.f27464k) && Intrinsics.areEqual(this.f27465l, c8840c.f27465l) && Intrinsics.areEqual(this.f27466m, c8840c.f27466m) && Intrinsics.areEqual(this.f27467n, c8840c.f27467n);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f27460g.hashCode() * 31) + this.f27461h.hashCode()) * 31) + this.f27462i.hashCode()) * 31) + this.f27463j.hashCode()) * 31) + this.f27464k.hashCode()) * 31) + this.f27465l.hashCode()) * 31) + this.f27466m.hashCode()) * 31;
        C22302f c22302f = this.f27467n;
        return iHashCode + (c22302f == null ? 0 : c22302f.hashCode());
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27461h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27462i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27460g;
    }

    public String toString() {
        return "FlowRowNode(viewAttributes=" + this.f27460g + ", layoutAttributes=" + this.f27461h + ", tapAttributes=" + this.f27462i + ", parts=" + this.f27463j + ", maxLinesCount=" + this.f27464k + ", verticalSpacing=" + this.f27465l + ", horizontalSpacing=" + this.f27466m + ", visibleItemCount=" + this.f27467n + ")";
    }
}
