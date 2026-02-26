package fusion.p228ds.parser.node.old;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.TextNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.parser.node.old.b */
/* loaded from: classes3.dex */
public final class C14633b extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43366g;

    /* renamed from: h */
    public final AbstractC8853p.a f43367h;

    /* renamed from: i */
    public final AbstractC8853p.e f43368i;

    /* renamed from: j */
    public final InterfaceC8816f f43369j;

    /* renamed from: k */
    public final InterfaceC8816f f43370k;

    /* renamed from: l */
    public final InterfaceC8816f f43371l;

    /* renamed from: m */
    public final InterfaceC8816f f43372m;

    /* renamed from: n */
    public final InterfaceC8816f f43373n;

    /* renamed from: o */
    public final InterfaceC8816f f43374o;

    /* renamed from: p */
    public final TextNode.LineHeightStyle f43375p;

    /* renamed from: q */
    public final InterfaceC8816f f43376q;

    /* renamed from: r */
    public final InterfaceC8816f f43377r;

    /* renamed from: s */
    public final InterfaceC8816f f43378s;

    /* renamed from: t */
    public final InterfaceC8816f f43379t;

    /* renamed from: u */
    public final InterfaceC8816f f43380u;

    /* renamed from: v */
    public final InterfaceC8816f f43381v;

    /* renamed from: w */
    public final InterfaceC8816f f43382w;

    /* renamed from: x */
    public final String f43383x;

    public C14633b(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f text, InterfaceC8816f textConfig, InterfaceC8816f details, InterfaceC8816f detailsConfig, InterfaceC8816f detailsLetterSpacing, InterfaceC8816f lineHeight, TextNode.LineHeightStyle lineHeightStyle, InterfaceC8816f letterSpacing, InterfaceC8816f isInProgress, InterfaceC8816f progress, InterfaceC8816f badge, InterfaceC8816f icon, InterfaceC8816f disabledPalette, InterfaceC8816f pressedPalette) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(detailsConfig, "detailsConfig");
        Intrinsics.checkNotNullParameter(detailsLetterSpacing, "detailsLetterSpacing");
        Intrinsics.checkNotNullParameter(lineHeight, "lineHeight");
        Intrinsics.checkNotNullParameter(lineHeightStyle, "lineHeightStyle");
        Intrinsics.checkNotNullParameter(letterSpacing, "letterSpacing");
        Intrinsics.checkNotNullParameter(isInProgress, "isInProgress");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(disabledPalette, "disabledPalette");
        Intrinsics.checkNotNullParameter(pressedPalette, "pressedPalette");
        this.f43366g = viewAttributes;
        this.f43367h = layoutAttributes;
        this.f43368i = tapAttributes;
        this.f43369j = text;
        this.f43370k = textConfig;
        this.f43371l = details;
        this.f43372m = detailsConfig;
        this.f43373n = detailsLetterSpacing;
        this.f43374o = lineHeight;
        this.f43375p = lineHeightStyle;
        this.f43376q = letterSpacing;
        this.f43377r = isInProgress;
        this.f43378s = progress;
        this.f43379t = badge;
        this.f43380u = icon;
        this.f43381v = disabledPalette;
        this.f43382w = pressedPalette;
        this.f43383x = "OldButton";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51525B() {
        return this.f43379t;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51526C() {
        return this.f43371l;
    }

    /* renamed from: D */
    public final InterfaceC8816f m51527D() {
        return this.f43372m;
    }

    /* renamed from: E */
    public final InterfaceC8816f m51528E() {
        return this.f43373n;
    }

    /* renamed from: F */
    public final InterfaceC8816f m51529F() {
        return this.f43381v;
    }

    /* renamed from: G */
    public final InterfaceC8816f m51530G() {
        return this.f43380u;
    }

    /* renamed from: H */
    public final InterfaceC8816f m51531H() {
        return this.f43376q;
    }

    /* renamed from: I */
    public final InterfaceC8816f m51532I() {
        return this.f43374o;
    }

    /* renamed from: J */
    public final TextNode.LineHeightStyle m51533J() {
        return this.f43375p;
    }

    /* renamed from: K */
    public final InterfaceC8816f m51534K() {
        return this.f43382w;
    }

    /* renamed from: L */
    public final InterfaceC8816f m51535L() {
        return this.f43378s;
    }

    /* renamed from: M */
    public final InterfaceC8816f m51536M() {
        return this.f43369j;
    }

    /* renamed from: N */
    public final InterfaceC8816f m51537N() {
        return this.f43370k;
    }

    /* renamed from: O */
    public final InterfaceC8816f m51538O() {
        return this.f43377r;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43383x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14633b)) {
            return false;
        }
        C14633b c14633b = (C14633b) obj;
        return Intrinsics.areEqual(this.f43366g, c14633b.f43366g) && Intrinsics.areEqual(this.f43367h, c14633b.f43367h) && Intrinsics.areEqual(this.f43368i, c14633b.f43368i) && Intrinsics.areEqual(this.f43369j, c14633b.f43369j) && Intrinsics.areEqual(this.f43370k, c14633b.f43370k) && Intrinsics.areEqual(this.f43371l, c14633b.f43371l) && Intrinsics.areEqual(this.f43372m, c14633b.f43372m) && Intrinsics.areEqual(this.f43373n, c14633b.f43373n) && Intrinsics.areEqual(this.f43374o, c14633b.f43374o) && Intrinsics.areEqual(this.f43375p, c14633b.f43375p) && Intrinsics.areEqual(this.f43376q, c14633b.f43376q) && Intrinsics.areEqual(this.f43377r, c14633b.f43377r) && Intrinsics.areEqual(this.f43378s, c14633b.f43378s) && Intrinsics.areEqual(this.f43379t, c14633b.f43379t) && Intrinsics.areEqual(this.f43380u, c14633b.f43380u) && Intrinsics.areEqual(this.f43381v, c14633b.f43381v) && Intrinsics.areEqual(this.f43382w, c14633b.f43382w);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.f43366g.hashCode() * 31) + this.f43367h.hashCode()) * 31) + this.f43368i.hashCode()) * 31) + this.f43369j.hashCode()) * 31) + this.f43370k.hashCode()) * 31) + this.f43371l.hashCode()) * 31) + this.f43372m.hashCode()) * 31) + this.f43373n.hashCode()) * 31) + this.f43374o.hashCode()) * 31) + this.f43375p.hashCode()) * 31) + this.f43376q.hashCode()) * 31) + this.f43377r.hashCode()) * 31) + this.f43378s.hashCode()) * 31) + this.f43379t.hashCode()) * 31) + this.f43380u.hashCode()) * 31) + this.f43381v.hashCode()) * 31) + this.f43382w.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43367h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43368i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43366g;
    }

    public String toString() {
        return "OldButtonNode(viewAttributes=" + this.f43366g + ", layoutAttributes=" + this.f43367h + ", tapAttributes=" + this.f43368i + ", text=" + this.f43369j + ", textConfig=" + this.f43370k + ", details=" + this.f43371l + ", detailsConfig=" + this.f43372m + ", detailsLetterSpacing=" + this.f43373n + ", lineHeight=" + this.f43374o + ", lineHeightStyle=" + this.f43375p + ", letterSpacing=" + this.f43376q + ", isInProgress=" + this.f43377r + ", progress=" + this.f43378s + ", badge=" + this.f43379t + ", icon=" + this.f43380u + ", disabledPalette=" + this.f43381v + ", pressedPalette=" + this.f43382w + ")";
    }
}
