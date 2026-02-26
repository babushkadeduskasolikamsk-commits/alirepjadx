package l90;

import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l90.e */
/* loaded from: classes4.dex */
public final class C18901e extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f55191g;

    /* renamed from: h */
    public final AbstractC8853p.a f55192h;

    /* renamed from: i */
    public final AbstractC8853p.e f55193i;

    /* renamed from: j */
    public final String f55194j;

    public C18901e(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        this.f55191g = viewAttributes;
        this.f55192h = layoutAttributes;
        this.f55193i = tapAttributes;
        this.f55194j = "HomepageStories";
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f55194j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18901e)) {
            return false;
        }
        C18901e c18901e = (C18901e) obj;
        return Intrinsics.areEqual(this.f55191g, c18901e.f55191g) && Intrinsics.areEqual(this.f55192h, c18901e.f55192h) && Intrinsics.areEqual(this.f55193i, c18901e.f55193i);
    }

    public int hashCode() {
        return (((this.f55191g.hashCode() * 31) + this.f55192h.hashCode()) * 31) + this.f55193i.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f55192h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f55193i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f55191g;
    }

    public String toString() {
        return "HomepageStoriesNode(viewAttributes=" + this.f55191g + ", layoutAttributes=" + this.f55192h + ", tapAttributes=" + this.f55193i + ")";
    }
}
