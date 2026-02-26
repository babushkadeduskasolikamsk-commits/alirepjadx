package l90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l90.a */
/* loaded from: classes4.dex */
public final class C18897a extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f55151g;

    /* renamed from: h */
    public final AbstractC8853p.a f55152h;

    /* renamed from: i */
    public final AbstractC8853p.e f55153i;

    /* renamed from: j */
    public final InterfaceC8816f f55154j;

    /* renamed from: k */
    public final InterfaceC8816f f55155k;

    /* renamed from: l */
    public final InterfaceC8816f f55156l;

    /* renamed from: m */
    public final InterfaceC8816f f55157m;

    /* renamed from: n */
    public final InterfaceC8816f f55158n;

    /* renamed from: o */
    public final String f55159o;

    public C18897a(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f progress, InterfaceC8816f unfilledColor, InterfaceC8816f filledColor, InterfaceC8816f lineWidth, InterfaceC8816f animationDurationMillis) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(unfilledColor, "unfilledColor");
        Intrinsics.checkNotNullParameter(filledColor, "filledColor");
        Intrinsics.checkNotNullParameter(lineWidth, "lineWidth");
        Intrinsics.checkNotNullParameter(animationDurationMillis, "animationDurationMillis");
        this.f55151g = viewAttributes;
        this.f55152h = layoutAttributes;
        this.f55153i = tapAttributes;
        this.f55154j = progress;
        this.f55155k = unfilledColor;
        this.f55156l = filledColor;
        this.f55157m = lineWidth;
        this.f55158n = animationDurationMillis;
        this.f55159o = "CircleProgressBar";
    }

    /* renamed from: B */
    public final InterfaceC8816f m60745B() {
        return this.f55158n;
    }

    /* renamed from: C */
    public final InterfaceC8816f m60746C() {
        return this.f55156l;
    }

    /* renamed from: D */
    public final InterfaceC8816f m60747D() {
        return this.f55157m;
    }

    /* renamed from: E */
    public final InterfaceC8816f m60748E() {
        return this.f55154j;
    }

    /* renamed from: F */
    public final InterfaceC8816f m60749F() {
        return this.f55155k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f55159o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18897a)) {
            return false;
        }
        C18897a c18897a = (C18897a) obj;
        return Intrinsics.areEqual(this.f55151g, c18897a.f55151g) && Intrinsics.areEqual(this.f55152h, c18897a.f55152h) && Intrinsics.areEqual(this.f55153i, c18897a.f55153i) && Intrinsics.areEqual(this.f55154j, c18897a.f55154j) && Intrinsics.areEqual(this.f55155k, c18897a.f55155k) && Intrinsics.areEqual(this.f55156l, c18897a.f55156l) && Intrinsics.areEqual(this.f55157m, c18897a.f55157m) && Intrinsics.areEqual(this.f55158n, c18897a.f55158n);
    }

    public int hashCode() {
        return (((((((((((((this.f55151g.hashCode() * 31) + this.f55152h.hashCode()) * 31) + this.f55153i.hashCode()) * 31) + this.f55154j.hashCode()) * 31) + this.f55155k.hashCode()) * 31) + this.f55156l.hashCode()) * 31) + this.f55157m.hashCode()) * 31) + this.f55158n.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f55152h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f55153i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f55151g;
    }

    public String toString() {
        return "CircleProgressBarNode(viewAttributes=" + this.f55151g + ", layoutAttributes=" + this.f55152h + ", tapAttributes=" + this.f55153i + ", progress=" + this.f55154j + ", unfilledColor=" + this.f55155k + ", filledColor=" + this.f55156l + ", lineWidth=" + this.f55157m + ", animationDurationMillis=" + this.f55158n + ")";
    }
}
