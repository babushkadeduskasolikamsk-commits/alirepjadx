package l90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;
import va0.AbstractC22453h;
import va0.C22471z;

/* renamed from: l90.f */
/* loaded from: classes4.dex */
public final class C18902f extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f55195g;

    /* renamed from: h */
    public final AbstractC8853p.a f55196h;

    /* renamed from: i */
    public final AbstractC8853p.e f55197i;

    /* renamed from: j */
    public final InterfaceC8816f f55198j;

    /* renamed from: k */
    public final InterfaceC8816f f55199k;

    /* renamed from: l */
    public final InterfaceC8816f f55200l;

    /* renamed from: m */
    public final InterfaceC8816f f55201m;

    /* renamed from: n */
    public final InterfaceC8816f f55202n;

    /* renamed from: o */
    public final InterfaceC8816f f55203o;

    /* renamed from: p */
    public final InterfaceC8816f f55204p;

    /* renamed from: q */
    public final C22302f f55205q;

    /* renamed from: r */
    public final C22302f f55206r;

    /* renamed from: s */
    public final C22302f f55207s;

    /* renamed from: t */
    public final String f55208t;

    public C18902f(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f videoUrl, InterfaceC8816f thumbnailUrl, InterfaceC8816f productId, InterfaceC8816f mediaId, InterfaceC8816f isFullScreenProhibited, InterfaceC8816f isMuted, InterfaceC8816f currentPlaybackTime, C22302f c22302f, C22302f c22302f2, C22302f c22302f3) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(isFullScreenProhibited, "isFullScreenProhibited");
        Intrinsics.checkNotNullParameter(isMuted, "isMuted");
        Intrinsics.checkNotNullParameter(currentPlaybackTime, "currentPlaybackTime");
        this.f55195g = viewAttributes;
        this.f55196h = layoutAttributes;
        this.f55197i = tapAttributes;
        this.f55198j = videoUrl;
        this.f55199k = thumbnailUrl;
        this.f55200l = productId;
        this.f55201m = mediaId;
        this.f55202n = isFullScreenProhibited;
        this.f55203o = isMuted;
        this.f55204p = currentPlaybackTime;
        this.f55205q = c22302f;
        this.f55206r = c22302f2;
        this.f55207s = c22302f3;
        this.f55208t = "PdpVideo";
    }

    /* renamed from: B */
    public final void m60756B(boolean z11, double d11, boolean z12) {
        C22302f c22302f = this.f55205q;
        if (c22302f != null) {
            C22471z c22471z = new C22471z();
            AbstractC22453h.m71695a(c22471z, "isPlaying", Boolean.valueOf(z11));
            AbstractC22453h.m71696b(c22471z, "currentPlaybackTime", Double.valueOf(d11));
            AbstractC22453h.m71695a(c22471z, "isMuted", Boolean.valueOf(z12));
            c22302f.m71180c(c22471z.m71745a());
        }
    }

    /* renamed from: C */
    public final void m60757C(boolean z11, double d11) {
        C22302f c22302f = this.f55206r;
        if (c22302f != null) {
            C22471z c22471z = new C22471z();
            AbstractC22453h.m71695a(c22471z, "isMuted", Boolean.valueOf(z11));
            AbstractC22453h.m71696b(c22471z, "currentPlaybackTime", Double.valueOf(d11));
            c22302f.m71180c(c22471z.m71745a());
        }
    }

    /* renamed from: D */
    public final void m60758D(double d11) {
        C22302f c22302f = this.f55207s;
        if (c22302f != null) {
            C22471z c22471z = new C22471z();
            AbstractC22453h.m71696b(c22471z, "currentPlaybackTime", Double.valueOf(d11));
            c22302f.m71180c(c22471z.m71745a());
        }
    }

    /* renamed from: E */
    public final InterfaceC8816f m60759E() {
        return this.f55204p;
    }

    /* renamed from: F */
    public final InterfaceC8816f m60760F() {
        return this.f55199k;
    }

    /* renamed from: G */
    public final InterfaceC8816f m60761G() {
        return this.f55198j;
    }

    /* renamed from: H */
    public final InterfaceC8816f m60762H() {
        return this.f55202n;
    }

    /* renamed from: I */
    public final InterfaceC8816f m60763I() {
        return this.f55203o;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f55208t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18902f)) {
            return false;
        }
        C18902f c18902f = (C18902f) obj;
        return Intrinsics.areEqual(this.f55195g, c18902f.f55195g) && Intrinsics.areEqual(this.f55196h, c18902f.f55196h) && Intrinsics.areEqual(this.f55197i, c18902f.f55197i) && Intrinsics.areEqual(this.f55198j, c18902f.f55198j) && Intrinsics.areEqual(this.f55199k, c18902f.f55199k) && Intrinsics.areEqual(this.f55200l, c18902f.f55200l) && Intrinsics.areEqual(this.f55201m, c18902f.f55201m) && Intrinsics.areEqual(this.f55202n, c18902f.f55202n) && Intrinsics.areEqual(this.f55203o, c18902f.f55203o) && Intrinsics.areEqual(this.f55204p, c18902f.f55204p) && Intrinsics.areEqual(this.f55205q, c18902f.f55205q) && Intrinsics.areEqual(this.f55206r, c18902f.f55206r) && Intrinsics.areEqual(this.f55207s, c18902f.f55207s);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.f55195g.hashCode() * 31) + this.f55196h.hashCode()) * 31) + this.f55197i.hashCode()) * 31) + this.f55198j.hashCode()) * 31) + this.f55199k.hashCode()) * 31) + this.f55200l.hashCode()) * 31) + this.f55201m.hashCode()) * 31) + this.f55202n.hashCode()) * 31) + this.f55203o.hashCode()) * 31) + this.f55204p.hashCode()) * 31;
        C22302f c22302f = this.f55205q;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f55206r;
        int iHashCode3 = (iHashCode2 + (c22302f2 == null ? 0 : c22302f2.hashCode())) * 31;
        C22302f c22302f3 = this.f55207s;
        return iHashCode3 + (c22302f3 != null ? c22302f3.hashCode() : 0);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f55196h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f55197i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f55195g;
    }

    public String toString() {
        return "PdpVideoNode(viewAttributes=" + this.f55195g + ", layoutAttributes=" + this.f55196h + ", tapAttributes=" + this.f55197i + ", videoUrl=" + this.f55198j + ", thumbnailUrl=" + this.f55199k + ", productId=" + this.f55200l + ", mediaId=" + this.f55201m + ", isFullScreenProhibited=" + this.f55202n + ", isMuted=" + this.f55203o + ", currentPlaybackTime=" + this.f55204p + ", onFullScreenButtonTap=" + this.f55205q + ", onMuteButtonTap=" + this.f55206r + ", onPause=" + this.f55207s + ")";
    }
}
