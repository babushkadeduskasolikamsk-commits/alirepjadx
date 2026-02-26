package v90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: v90.c */
/* loaded from: classes4.dex */
public final class C22441c extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f66709g;

    /* renamed from: h */
    public final AbstractC8853p.a f66710h;

    /* renamed from: i */
    public final AbstractC8853p.e f66711i;

    /* renamed from: j */
    public final InterfaceC8816f f66712j;

    /* renamed from: k */
    public final InterfaceC8816f f66713k;

    /* renamed from: l */
    public final InterfaceC8816f f66714l;

    /* renamed from: m */
    public final InterfaceC8816f f66715m;

    /* renamed from: n */
    public final String f66716n;

    public C22441c(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f strokeWidth, InterfaceC8816f color, InterfaceC8816f backgroundColor, InterfaceC8816f isStrokeRound) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(strokeWidth, "strokeWidth");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(isStrokeRound, "isStrokeRound");
        this.f66709g = viewAttributes;
        this.f66710h = layoutAttributes;
        this.f66711i = tapAttributes;
        this.f66712j = strokeWidth;
        this.f66713k = color;
        this.f66714l = backgroundColor;
        this.f66715m = isStrokeRound;
        this.f66716n = "LFLoader";
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f66716n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22441c)) {
            return false;
        }
        C22441c c22441c = (C22441c) obj;
        return Intrinsics.areEqual(this.f66709g, c22441c.f66709g) && Intrinsics.areEqual(this.f66710h, c22441c.f66710h) && Intrinsics.areEqual(this.f66711i, c22441c.f66711i) && Intrinsics.areEqual(this.f66712j, c22441c.f66712j) && Intrinsics.areEqual(this.f66713k, c22441c.f66713k) && Intrinsics.areEqual(this.f66714l, c22441c.f66714l) && Intrinsics.areEqual(this.f66715m, c22441c.f66715m);
    }

    public int hashCode() {
        return (((((((((((this.f66709g.hashCode() * 31) + this.f66710h.hashCode()) * 31) + this.f66711i.hashCode()) * 31) + this.f66712j.hashCode()) * 31) + this.f66713k.hashCode()) * 31) + this.f66714l.hashCode()) * 31) + this.f66715m.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f66710h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f66711i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f66709g;
    }

    public String toString() {
        return "LFLoaderNode(viewAttributes=" + this.f66709g + ", layoutAttributes=" + this.f66710h + ", tapAttributes=" + this.f66711i + ", strokeWidth=" + this.f66712j + ", color=" + this.f66713k + ", backgroundColor=" + this.f66714l + ", isStrokeRound=" + this.f66715m + ")";
    }
}
