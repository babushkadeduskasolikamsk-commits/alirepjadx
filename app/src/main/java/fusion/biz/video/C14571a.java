package fusion.biz.video;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.biz.video.a */
/* loaded from: classes4.dex */
public final class C14571a extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43059g;

    /* renamed from: h */
    public final AbstractC8853p.a f43060h;

    /* renamed from: i */
    public final AbstractC8853p.e f43061i;

    /* renamed from: j */
    public final InterfaceC8816f f43062j;

    /* renamed from: k */
    public final String f43063k;

    public C14571a(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f url) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f43059g = viewAttributes;
        this.f43060h = layoutAttributes;
        this.f43061i = tapAttributes;
        this.f43062j = url;
        this.f43063k = "Video";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51184B() {
        return this.f43062j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43063k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14571a)) {
            return false;
        }
        C14571a c14571a = (C14571a) obj;
        return Intrinsics.areEqual(this.f43059g, c14571a.f43059g) && Intrinsics.areEqual(this.f43060h, c14571a.f43060h) && Intrinsics.areEqual(this.f43061i, c14571a.f43061i) && Intrinsics.areEqual(this.f43062j, c14571a.f43062j);
    }

    public int hashCode() {
        return (((((this.f43059g.hashCode() * 31) + this.f43060h.hashCode()) * 31) + this.f43061i.hashCode()) * 31) + this.f43062j.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43060h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43061i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43059g;
    }

    public String toString() {
        return "VideoNode(viewAttributes=" + this.f43059g + ", layoutAttributes=" + this.f43060h + ", tapAttributes=" + this.f43061i + ", url=" + this.f43062j + ")";
    }
}
