package s90;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;
import p592rx.C21317h;

/* renamed from: s90.a */
/* loaded from: classes3.dex */
public final class C21483a extends AbstractC21312c {

    /* renamed from: A */
    public final ReadOnlyProperty f63687A;

    /* renamed from: B */
    public final ReadOnlyProperty f63688B;

    /* renamed from: C */
    public final ReadOnlyProperty f63689C;

    /* renamed from: D */
    public final ReadOnlyProperty f63690D;

    /* renamed from: E */
    public final ReadOnlyProperty f63691E;

    /* renamed from: F */
    public final ReadOnlyProperty f63692F;

    /* renamed from: f */
    public final C21313d f63693f;

    /* renamed from: g */
    public final ReadOnlyProperty f63694g;

    /* renamed from: h */
    public final ReadOnlyProperty f63695h;

    /* renamed from: i */
    public final ReadOnlyProperty f63696i;

    /* renamed from: j */
    public final ReadOnlyProperty f63697j;

    /* renamed from: k */
    public final ReadOnlyProperty f63698k;

    /* renamed from: l */
    public final ReadOnlyProperty f63699l;

    /* renamed from: m */
    public final ReadOnlyProperty f63700m;

    /* renamed from: n */
    public final ReadOnlyProperty f63701n;

    /* renamed from: o */
    public final ReadOnlyProperty f63702o;

    /* renamed from: p */
    public final ReadOnlyProperty f63703p;

    /* renamed from: q */
    public final ReadOnlyProperty f63704q;

    /* renamed from: r */
    public final ReadOnlyProperty f63705r;

    /* renamed from: s */
    public final ReadOnlyProperty f63706s;

    /* renamed from: t */
    public final ReadOnlyProperty f63707t;

    /* renamed from: u */
    public final ReadOnlyProperty f63708u;

    /* renamed from: v */
    public final ReadOnlyProperty f63709v;

    /* renamed from: w */
    public final ReadOnlyProperty f63710w;

    /* renamed from: x */
    public final ReadOnlyProperty f63711x;

    /* renamed from: y */
    public final ReadOnlyProperty f63712y;

    /* renamed from: z */
    public final ReadOnlyProperty f63713z;

    /* renamed from: H */
    public static final /* synthetic */ KProperty[] f63686H = {Reflection.property1(new PropertyReference1Impl(C21483a.class, "logoAlignment", "getLogoAlignment()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "logoPadding", "getLogoPadding()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "gesturesConfig", "getGesturesConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "mapStyleConfig", "getMapStyleConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "hasUserLocationLayer", "getHasUserLocationLayer()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "poiLimit", "getPoiLimit()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "cameraBoundsConfig", "getCameraBoundsConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "mapWindowConfig", "getMapWindowConfig()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "onMapLoaded", "getOnMapLoaded()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "onCameraPositionChanged", "getOnCameraPositionChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "onMapWindowSizeChanged", "getOnMapWindowSizeChanged()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "move", "getMove()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "setMapStyle", "getSetMapStyle()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "resetMapStyle", "getResetMapStyle()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "wipe", "getWipe()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "visibleRegion", "getVisibleRegion()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "cameraPosition", "getCameraPosition()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "worldToScreen", "getWorldToScreen()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "screenToWorld", "getScreenToWorld()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "getFocusRegion", "getGetFocusRegion()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "userLocationLayerCameraPosition", "getUserLocationLayerCameraPosition()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "userLocationLayerIsAnchorEnabled", "getUserLocationLayerIsAnchorEnabled()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "userLocationLayerSetAnchor", "getUserLocationLayerSetAnchor()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "userLocationLayerResetAnchor", "getUserLocationLayerResetAnchor()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "projectionWorldToXY", "getProjectionWorldToXY()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C21483a.class, "projectionXYToWorld", "getProjectionXYToWorld()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0))};

    /* renamed from: G */
    public static final a f63685G = new a(null);

    /* renamed from: s90.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C21483a(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f63693f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f63686H;
        this.f63694g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f63695h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f63696i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f63697j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f63698k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f63699l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f63700m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f63701n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
        this.f63702o = (ReadOnlyProperty) m68516d(10).provideDelegate(this, kPropertyArr[8]);
        this.f63703p = (ReadOnlyProperty) m68516d(11).provideDelegate(this, kPropertyArr[9]);
        this.f63704q = (ReadOnlyProperty) m68516d(12).provideDelegate(this, kPropertyArr[10]);
        this.f63705r = (ReadOnlyProperty) m68518h(0L).provideDelegate(this, kPropertyArr[11]);
        this.f63706s = (ReadOnlyProperty) m68518h(1L).provideDelegate(this, kPropertyArr[12]);
        this.f63707t = (ReadOnlyProperty) m68518h(2L).provideDelegate(this, kPropertyArr[13]);
        this.f63708u = (ReadOnlyProperty) m68518h(3L).provideDelegate(this, kPropertyArr[14]);
        this.f63709v = (ReadOnlyProperty) m68518h(4L).provideDelegate(this, kPropertyArr[15]);
        this.f63710w = (ReadOnlyProperty) m68518h(5L).provideDelegate(this, kPropertyArr[16]);
        this.f63711x = (ReadOnlyProperty) m68518h(6L).provideDelegate(this, kPropertyArr[17]);
        this.f63712y = (ReadOnlyProperty) m68518h(7L).provideDelegate(this, kPropertyArr[18]);
        this.f63713z = (ReadOnlyProperty) m68518h(8L).provideDelegate(this, kPropertyArr[19]);
        this.f63687A = (ReadOnlyProperty) m68518h(15L).provideDelegate(this, kPropertyArr[20]);
        this.f63688B = (ReadOnlyProperty) m68518h(16L).provideDelegate(this, kPropertyArr[21]);
        this.f63689C = (ReadOnlyProperty) m68518h(17L).provideDelegate(this, kPropertyArr[22]);
        this.f63690D = (ReadOnlyProperty) m68518h(18L).provideDelegate(this, kPropertyArr[23]);
        this.f63691E = (ReadOnlyProperty) m68518h(19L).provideDelegate(this, kPropertyArr[24]);
        this.f63692F = (ReadOnlyProperty) m68518h(20L).provideDelegate(this, kPropertyArr[25]);
    }

    /* renamed from: A */
    public final C21317h m68941A() {
        return (C21317h) this.f63712y.getValue(this, f63686H[18]);
    }

    /* renamed from: B */
    public final C21317h m68942B() {
        return (C21317h) this.f63706s.getValue(this, f63686H[12]);
    }

    /* renamed from: C */
    public final C21317h m68943C() {
        return (C21317h) this.f63687A.getValue(this, f63686H[20]);
    }

    /* renamed from: D */
    public final C21317h m68944D() {
        return (C21317h) this.f63688B.getValue(this, f63686H[21]);
    }

    /* renamed from: E */
    public final C21317h m68945E() {
        return (C21317h) this.f63690D.getValue(this, f63686H[23]);
    }

    /* renamed from: F */
    public final C21317h m68946F() {
        return (C21317h) this.f63689C.getValue(this, f63686H[22]);
    }

    /* renamed from: G */
    public final C21317h m68947G() {
        return (C21317h) this.f63709v.getValue(this, f63686H[15]);
    }

    /* renamed from: H */
    public final C21317h m68948H() {
        return (C21317h) this.f63708u.getValue(this, f63686H[14]);
    }

    /* renamed from: I */
    public final C21317h m68949I() {
        return (C21317h) this.f63711x.getValue(this, f63686H[17]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f63693f;
    }

    /* renamed from: j */
    public final C21316g m68950j() {
        return (C21316g) this.f63700m.getValue(this, f63686H[6]);
    }

    /* renamed from: k */
    public final C21317h m68951k() {
        return (C21317h) this.f63710w.getValue(this, f63686H[16]);
    }

    /* renamed from: l */
    public final C21316g m68952l() {
        return (C21316g) this.f63696i.getValue(this, f63686H[2]);
    }

    /* renamed from: m */
    public final C21317h m68953m() {
        return (C21317h) this.f63713z.getValue(this, f63686H[19]);
    }

    /* renamed from: n */
    public final C21316g m68954n() {
        return (C21316g) this.f63698k.getValue(this, f63686H[4]);
    }

    /* renamed from: o */
    public final C21316g m68955o() {
        return (C21316g) this.f63694g.getValue(this, f63686H[0]);
    }

    /* renamed from: p */
    public final C21316g m68956p() {
        return (C21316g) this.f63695h.getValue(this, f63686H[1]);
    }

    /* renamed from: q */
    public final C21316g m68957q() {
        return (C21316g) this.f63697j.getValue(this, f63686H[3]);
    }

    /* renamed from: r */
    public final C21316g m68958r() {
        return (C21316g) this.f63701n.getValue(this, f63686H[7]);
    }

    /* renamed from: s */
    public final C21317h m68959s() {
        return (C21317h) this.f63705r.getValue(this, f63686H[11]);
    }

    /* renamed from: t */
    public final C21316g m68960t() {
        return (C21316g) this.f63703p.getValue(this, f63686H[9]);
    }

    /* renamed from: u */
    public final C21316g m68961u() {
        return (C21316g) this.f63702o.getValue(this, f63686H[8]);
    }

    /* renamed from: v */
    public final C21316g m68962v() {
        return (C21316g) this.f63704q.getValue(this, f63686H[10]);
    }

    /* renamed from: w */
    public final C21316g m68963w() {
        return (C21316g) this.f63699l.getValue(this, f63686H[5]);
    }

    /* renamed from: x */
    public final C21317h m68964x() {
        return (C21317h) this.f63691E.getValue(this, f63686H[24]);
    }

    /* renamed from: y */
    public final C21317h m68965y() {
        return (C21317h) this.f63692F.getValue(this, f63686H[25]);
    }

    /* renamed from: z */
    public final C21317h m68966z() {
        return (C21317h) this.f63707t.getValue(this, f63686H[13]);
    }
}
