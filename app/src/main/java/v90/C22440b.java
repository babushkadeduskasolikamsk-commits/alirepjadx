package v90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: v90.b */
/* loaded from: classes4.dex */
public final class C22440b extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f66700g;

    /* renamed from: h */
    public final AbstractC8853p.a f66701h;

    /* renamed from: i */
    public final AbstractC8853p.e f66702i;

    /* renamed from: j */
    public final InterfaceC8816f f66703j;

    /* renamed from: k */
    public final InterfaceC8816f f66704k;

    /* renamed from: l */
    public final InterfaceC8816f f66705l;

    /* renamed from: m */
    public final InterfaceC8816f f66706m;

    /* renamed from: n */
    public final InterfaceC8816f f66707n;

    /* renamed from: o */
    public final String f66708o;

    public C22440b(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f text, InterfaceC8816f textConfig, InterfaceC8816f listenedText, InterfaceC8816f isFocusChanged, InterfaceC8816f isNeedAnimate) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(listenedText, "listenedText");
        Intrinsics.checkNotNullParameter(isFocusChanged, "isFocusChanged");
        Intrinsics.checkNotNullParameter(isNeedAnimate, "isNeedAnimate");
        this.f66700g = viewAttributes;
        this.f66701h = layoutAttributes;
        this.f66702i = tapAttributes;
        this.f66703j = text;
        this.f66704k = textConfig;
        this.f66705l = listenedText;
        this.f66706m = isFocusChanged;
        this.f66707n = isNeedAnimate;
        this.f66708o = "LFInputLabel";
    }

    /* renamed from: B */
    public final InterfaceC8816f m71652B() {
        return this.f66705l;
    }

    /* renamed from: C */
    public final InterfaceC8816f m71653C() {
        return this.f66703j;
    }

    /* renamed from: D */
    public final InterfaceC8816f m71654D() {
        return this.f66704k;
    }

    /* renamed from: E */
    public final InterfaceC8816f m71655E() {
        return this.f66706m;
    }

    /* renamed from: F */
    public final InterfaceC8816f m71656F() {
        return this.f66707n;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f66708o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22440b)) {
            return false;
        }
        C22440b c22440b = (C22440b) obj;
        return Intrinsics.areEqual(this.f66700g, c22440b.f66700g) && Intrinsics.areEqual(this.f66701h, c22440b.f66701h) && Intrinsics.areEqual(this.f66702i, c22440b.f66702i) && Intrinsics.areEqual(this.f66703j, c22440b.f66703j) && Intrinsics.areEqual(this.f66704k, c22440b.f66704k) && Intrinsics.areEqual(this.f66705l, c22440b.f66705l) && Intrinsics.areEqual(this.f66706m, c22440b.f66706m) && Intrinsics.areEqual(this.f66707n, c22440b.f66707n);
    }

    public int hashCode() {
        return (((((((((((((this.f66700g.hashCode() * 31) + this.f66701h.hashCode()) * 31) + this.f66702i.hashCode()) * 31) + this.f66703j.hashCode()) * 31) + this.f66704k.hashCode()) * 31) + this.f66705l.hashCode()) * 31) + this.f66706m.hashCode()) * 31) + this.f66707n.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f66701h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f66702i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f66700g;
    }

    public String toString() {
        return "LFInputLabelNode(viewAttributes=" + this.f66700g + ", layoutAttributes=" + this.f66701h + ", tapAttributes=" + this.f66702i + ", text=" + this.f66703j + ", textConfig=" + this.f66704k + ", listenedText=" + this.f66705l + ", isFocusChanged=" + this.f66706m + ", isNeedAnimate=" + this.f66707n + ")";
    }
}
