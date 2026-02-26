package fusion.biz.yandexMap.runtime;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import fusion.biz.yandexMap.runtime.attribute.LogoAttribute;
import fusion.biz.yandexMap.structure.pojo.CameraUpdateReason;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import r90.C20700d;
import uy.AbstractC22301e;
import uy.C22302f;

/* loaded from: classes4.dex */
public final class YandexMapNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43067g;

    /* renamed from: h */
    public final AbstractC8853p.a f43068h;

    /* renamed from: i */
    public final AbstractC8853p.e f43069i;

    /* renamed from: j */
    public final LogoAttribute f43070j;

    /* renamed from: k */
    public final InterfaceC8816f f43071k;

    /* renamed from: l */
    public final InterfaceC8816f f43072l;

    /* renamed from: m */
    public final InterfaceC8816f f43073m;

    /* renamed from: n */
    public final InterfaceC8816f f43074n;

    /* renamed from: o */
    public final InterfaceC8816f f43075o;

    /* renamed from: p */
    public final InterfaceC8816f f43076p;

    /* renamed from: q */
    public final C22302f f43077q;

    /* renamed from: r */
    public final C22302f f43078r;

    /* renamed from: s */
    public final C22302f f43079s;

    /* renamed from: t */
    public final String f43080t;

    public YandexMapNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, LogoAttribute logo, InterfaceC8816f gesturesConfig, InterfaceC8816f mapStyleConfig, InterfaceC8816f hasUserLocationLayer, InterfaceC8816f poiLimit, InterfaceC8816f cameraBoundsConfig, InterfaceC8816f mapWindowConfig, C22302f c22302f, C22302f c22302f2, C22302f c22302f3) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(gesturesConfig, "gesturesConfig");
        Intrinsics.checkNotNullParameter(mapStyleConfig, "mapStyleConfig");
        Intrinsics.checkNotNullParameter(hasUserLocationLayer, "hasUserLocationLayer");
        Intrinsics.checkNotNullParameter(poiLimit, "poiLimit");
        Intrinsics.checkNotNullParameter(cameraBoundsConfig, "cameraBoundsConfig");
        Intrinsics.checkNotNullParameter(mapWindowConfig, "mapWindowConfig");
        this.f43067g = viewAttributes;
        this.f43068h = layoutAttributes;
        this.f43069i = tapAttributes;
        this.f43070j = logo;
        this.f43071k = gesturesConfig;
        this.f43072l = mapStyleConfig;
        this.f43073m = hasUserLocationLayer;
        this.f43074n = poiLimit;
        this.f43075o = cameraBoundsConfig;
        this.f43076p = mapWindowConfig;
        this.f43077q = c22302f;
        this.f43078r = c22302f2;
        this.f43079s = c22302f3;
        this.f43080t = "YandexMap";
    }

    /* renamed from: D */
    public final InterfaceC8816f m51197D() {
        return this.f43075o;
    }

    /* renamed from: E */
    public final InterfaceC8816f m51198E() {
        return this.f43071k;
    }

    /* renamed from: F */
    public final InterfaceC8816f m51199F() {
        return this.f43073m;
    }

    /* renamed from: G */
    public final LogoAttribute m51200G() {
        return this.f43070j;
    }

    /* renamed from: H */
    public final InterfaceC8816f m51201H() {
        return this.f43072l;
    }

    /* renamed from: I */
    public final InterfaceC8816f m51202I() {
        return this.f43076p;
    }

    /* renamed from: J */
    public final InterfaceC8816f m51203J() {
        return this.f43074n;
    }

    /* renamed from: K */
    public final void m51204K(C20700d cameraPosition, CameraUpdateReason reason, boolean z11) {
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("yandexMap_onCameraPositionChanged_cameraPosition", cameraPosition.m66238e());
        mapCreateMapBuilder.put("yandexMap_onCameraPositionChanged_reason", reason.name());
        mapCreateMapBuilder.put("yandexMap_onCameraPositionChanged_isFinished", Boolean.valueOf(z11));
        Map mapBuild = MapsKt.build(mapCreateMapBuilder);
        C22302f c22302f = this.f43078r;
        if (c22302f != null) {
            c22302f.m71180c(mapBuild);
        }
    }

    /* renamed from: L */
    public final void m51205L() {
        AbstractC18431j.m59116d(m33360h().mo32424p(), null, null, new YandexMapNode$onMapLoaded$1(this, null), 3, null);
    }

    /* renamed from: M */
    public final void m51206M(AbstractC22301e.b.C23849b width, AbstractC22301e.b.C23849b height) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("yandexMap_OnMapWindowSizeChanged_width", width);
        mapCreateMapBuilder.put("yandexMap_OnMapWindowSizeChanged_height", height);
        AbstractC18431j.m59116d(m33360h().mo32424p(), null, null, new YandexMapNode$onMapWindowSizeChanged$1(this, MapsKt.build(mapCreateMapBuilder), null), 3, null);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43080t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YandexMapNode)) {
            return false;
        }
        YandexMapNode yandexMapNode = (YandexMapNode) obj;
        return Intrinsics.areEqual(this.f43067g, yandexMapNode.f43067g) && Intrinsics.areEqual(this.f43068h, yandexMapNode.f43068h) && Intrinsics.areEqual(this.f43069i, yandexMapNode.f43069i) && Intrinsics.areEqual(this.f43070j, yandexMapNode.f43070j) && Intrinsics.areEqual(this.f43071k, yandexMapNode.f43071k) && Intrinsics.areEqual(this.f43072l, yandexMapNode.f43072l) && Intrinsics.areEqual(this.f43073m, yandexMapNode.f43073m) && Intrinsics.areEqual(this.f43074n, yandexMapNode.f43074n) && Intrinsics.areEqual(this.f43075o, yandexMapNode.f43075o) && Intrinsics.areEqual(this.f43076p, yandexMapNode.f43076p) && Intrinsics.areEqual(this.f43077q, yandexMapNode.f43077q) && Intrinsics.areEqual(this.f43078r, yandexMapNode.f43078r) && Intrinsics.areEqual(this.f43079s, yandexMapNode.f43079s);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.f43067g.hashCode() * 31) + this.f43068h.hashCode()) * 31) + this.f43069i.hashCode()) * 31) + this.f43070j.hashCode()) * 31) + this.f43071k.hashCode()) * 31) + this.f43072l.hashCode()) * 31) + this.f43073m.hashCode()) * 31) + this.f43074n.hashCode()) * 31) + this.f43075o.hashCode()) * 31) + this.f43076p.hashCode()) * 31;
        C22302f c22302f = this.f43077q;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f43078r;
        int iHashCode3 = (iHashCode2 + (c22302f2 == null ? 0 : c22302f2.hashCode())) * 31;
        C22302f c22302f3 = this.f43079s;
        return iHashCode3 + (c22302f3 != null ? c22302f3.hashCode() : 0);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43068h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43069i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43067g;
    }

    public String toString() {
        return "YandexMapNode(viewAttributes=" + this.f43067g + ", layoutAttributes=" + this.f43068h + ", tapAttributes=" + this.f43069i + ", logo=" + this.f43070j + ", gesturesConfig=" + this.f43071k + ", mapStyleConfig=" + this.f43072l + ", hasUserLocationLayer=" + this.f43073m + ", poiLimit=" + this.f43074n + ", cameraBoundsConfig=" + this.f43075o + ", mapWindowConfig=" + this.f43076p + ", onMapLoaded=" + this.f43077q + ", onCameraPositionChanged=" + this.f43078r + ", onMapWindowSizeChanged=" + this.f43079s + ")";
    }
}
