package fusion.biz.example;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.biz.example.a */
/* loaded from: classes4.dex */
public final class C14564a extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f42990g;

    /* renamed from: h */
    public final AbstractC8853p.a f42991h;

    /* renamed from: i */
    public final AbstractC8853p.e f42992i;

    /* renamed from: j */
    public final InterfaceC8816f f42993j;

    /* renamed from: k */
    public final InterfaceC8816f f42994k;

    /* renamed from: l */
    public final String f42995l;

    public C14564a(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f attr1, InterfaceC8816f attr2) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(attr1, "attr1");
        Intrinsics.checkNotNullParameter(attr2, "attr2");
        this.f42990g = viewAttributes;
        this.f42991h = layoutAttributes;
        this.f42992i = tapAttributes;
        this.f42993j = attr1;
        this.f42994k = attr2;
        this.f42995l = "Example";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51130B() {
        return this.f42993j;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51131C() {
        return this.f42994k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f42995l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14564a)) {
            return false;
        }
        C14564a c14564a = (C14564a) obj;
        return Intrinsics.areEqual(this.f42990g, c14564a.f42990g) && Intrinsics.areEqual(this.f42991h, c14564a.f42991h) && Intrinsics.areEqual(this.f42992i, c14564a.f42992i) && Intrinsics.areEqual(this.f42993j, c14564a.f42993j) && Intrinsics.areEqual(this.f42994k, c14564a.f42994k);
    }

    public int hashCode() {
        return (((((((this.f42990g.hashCode() * 31) + this.f42991h.hashCode()) * 31) + this.f42992i.hashCode()) * 31) + this.f42993j.hashCode()) * 31) + this.f42994k.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f42991h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f42992i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f42990g;
    }

    public String toString() {
        return "ExampleNode(viewAttributes=" + this.f42990g + ", layoutAttributes=" + this.f42991h + ", tapAttributes=" + this.f42992i + ", attr1=" + this.f42993j + ", attr2=" + this.f42994k + ")";
    }
}
