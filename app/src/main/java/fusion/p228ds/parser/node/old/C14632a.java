package fusion.p228ds.parser.node.old;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.parser.node.old.a */
/* loaded from: classes3.dex */
public final class C14632a extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43358g;

    /* renamed from: h */
    public final AbstractC8853p.a f43359h;

    /* renamed from: i */
    public final AbstractC8853p.e f43360i;

    /* renamed from: j */
    public final InterfaceC8816f f43361j;

    /* renamed from: k */
    public final InterfaceC8816f f43362k;

    /* renamed from: l */
    public final InterfaceC8816f f43363l;

    /* renamed from: m */
    public final InterfaceC8816f f43364m;

    /* renamed from: n */
    public final String f43365n;

    public C14632a(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f strokeWidth, InterfaceC8816f color, InterfaceC8816f backgroundColor, InterfaceC8816f isStrokeRound) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(strokeWidth, "strokeWidth");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(isStrokeRound, "isStrokeRound");
        this.f43358g = viewAttributes;
        this.f43359h = layoutAttributes;
        this.f43360i = tapAttributes;
        this.f43361j = strokeWidth;
        this.f43362k = color;
        this.f43363l = backgroundColor;
        this.f43364m = isStrokeRound;
        this.f43365n = "Loader";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51521B() {
        return this.f43363l;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51522C() {
        return this.f43362k;
    }

    /* renamed from: D */
    public final InterfaceC8816f m51523D() {
        return this.f43361j;
    }

    /* renamed from: E */
    public final InterfaceC8816f m51524E() {
        return this.f43364m;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43365n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14632a)) {
            return false;
        }
        C14632a c14632a = (C14632a) obj;
        return Intrinsics.areEqual(this.f43358g, c14632a.f43358g) && Intrinsics.areEqual(this.f43359h, c14632a.f43359h) && Intrinsics.areEqual(this.f43360i, c14632a.f43360i) && Intrinsics.areEqual(this.f43361j, c14632a.f43361j) && Intrinsics.areEqual(this.f43362k, c14632a.f43362k) && Intrinsics.areEqual(this.f43363l, c14632a.f43363l) && Intrinsics.areEqual(this.f43364m, c14632a.f43364m);
    }

    public int hashCode() {
        return (((((((((((this.f43358g.hashCode() * 31) + this.f43359h.hashCode()) * 31) + this.f43360i.hashCode()) * 31) + this.f43361j.hashCode()) * 31) + this.f43362k.hashCode()) * 31) + this.f43363l.hashCode()) * 31) + this.f43364m.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43359h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43360i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43358g;
    }

    public String toString() {
        return "LoaderNode(viewAttributes=" + this.f43358g + ", layoutAttributes=" + this.f43359h + ", tapAttributes=" + this.f43360i + ", strokeWidth=" + this.f43361j + ", color=" + this.f43362k + ", backgroundColor=" + this.f43363l + ", isStrokeRound=" + this.f43364m + ")";
    }
}
