package com.aliexpress.android.aerYandexMap.view;

import android.content.Context;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import com.aliexpress.android.aerYandexMap.view.YandexMapView;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.yandex.mapkit.Animation;
import com.yandex.mapkit.MapKitFactory;
import com.yandex.mapkit.ScreenPoint;
import com.yandex.mapkit.ScreenRect;
import com.yandex.mapkit.geometry.geo.Projection;
import com.yandex.mapkit.layers.ObjectEvent;
import com.yandex.mapkit.logo.Padding;
import com.yandex.mapkit.map.CameraBounds;
import com.yandex.mapkit.map.CameraListener;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.CameraUpdateReason;
import com.yandex.mapkit.map.Map;
import com.yandex.mapkit.map.MapLoadStatistics;
import com.yandex.mapkit.map.MapLoadedListener;
import com.yandex.mapkit.map.MapWindow;
import com.yandex.mapkit.map.SizeChangedListener;
import com.yandex.mapkit.mapview.MapView;
import com.yandex.mapkit.user_location.UserLocationLayer;
import com.yandex.mapkit.user_location.UserLocationObjectListener;
import com.yandex.mapkit.user_location.UserLocationView;
import fusion.biz.yandexMap.runtime.YandexMapNode;
import fusion.biz.yandexMap.runtime.attribute.C14583a;
import fusion.biz.yandexMap.runtime.attribute.C14584b;
import fusion.biz.yandexMap.runtime.attribute.C14585c;
import fusion.biz.yandexMap.runtime.attribute.LogoAttribute;
import fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p653uo.AbstractC22270a;
import p653uo.AbstractC22271b;
import r90.C20698b;
import r90.C20699c;
import r90.C20700d;
import r90.C20707k;
import r90.C20708l;
import uy.AbstractC22301e;

/* loaded from: classes4.dex */
public final class YandexMapView extends MapView {

    /* renamed from: a */
    public UserLocationLayer f23681a;

    /* renamed from: b */
    public final C7658b f23682b;

    /* renamed from: c */
    public final C7657a f23683c;

    /* renamed from: d */
    public final C7659c f23684d;

    /* renamed from: e */
    public final Lazy f23685e;

    /* renamed from: com.aliexpress.android.aerYandexMap.view.YandexMapView$a */
    public static final class C7657a implements CameraListener {

        /* renamed from: a */
        public WeakReference f23687a;

        /* renamed from: a */
        public final void m29038a(WeakReference weakReference) {
            this.f23687a = weakReference;
        }

        @Override // com.yandex.mapkit.map.CameraListener
        public void onCameraPositionChanged(Map map, CameraPosition cameraPosition, CameraUpdateReason reason, boolean z11) {
            YandexMapNode yandexMapNode;
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
            Intrinsics.checkNotNullParameter(reason, "reason");
            WeakReference weakReference = this.f23687a;
            if (weakReference == null || (yandexMapNode = (YandexMapNode) weakReference.get()) == null) {
                return;
            }
            yandexMapNode.m51204K(AbstractC22270a.m70930b(cameraPosition), AbstractC22270a.m70929a(reason), z11);
        }
    }

    /* renamed from: com.aliexpress.android.aerYandexMap.view.YandexMapView$b */
    public static final class C7658b implements MapLoadedListener {

        /* renamed from: a */
        public WeakReference f23688a;

        /* renamed from: a */
        public final void m29039a(WeakReference weakReference) {
            this.f23688a = weakReference;
        }

        @Override // com.yandex.mapkit.map.MapLoadedListener
        public void onMapLoaded(MapLoadStatistics loadStatistics) {
            YandexMapNode yandexMapNode;
            Intrinsics.checkNotNullParameter(loadStatistics, "loadStatistics");
            WeakReference weakReference = this.f23688a;
            if (weakReference == null || (yandexMapNode = (YandexMapNode) weakReference.get()) == null) {
                return;
            }
            yandexMapNode.m51205L();
        }
    }

    /* renamed from: com.aliexpress.android.aerYandexMap.view.YandexMapView$c */
    public static final class C7659c implements SizeChangedListener {

        /* renamed from: a */
        public WeakReference f23689a;

        /* renamed from: c */
        public final /* synthetic */ Context f23691c;

        public C7659c(Context context) {
            this.f23691c = context;
        }

        /* renamed from: a */
        public final void m29040a(WeakReference weakReference) {
            this.f23689a = weakReference;
        }

        @Override // com.yandex.mapkit.map.SizeChangedListener
        public void onMapWindowSizeChanged(MapWindow mapWindow, int i11, int i12) {
            YandexMapNode yandexMapNode;
            Intrinsics.checkNotNullParameter(mapWindow, "mapWindow");
            WeakReference weakReference = this.f23689a;
            if (weakReference == null || (yandexMapNode = (YandexMapNode) weakReference.get()) == null) {
                return;
            }
            YandexMapView.this.m29036m((C14585c) yandexMapNode.m51202I().getValue());
            yandexMapNode.m51206M(new AbstractC22301e.b.C23849b(AbstractC8661e.m32803e(this.f23691c, i11)), new AbstractC22301e.b.C23849b(AbstractC8661e.m32803e(this.f23691c, i12)));
        }
    }

    /* renamed from: com.aliexpress.android.aerYandexMap.view.YandexMapView$d */
    public static final class C7660d implements UserLocationObjectListener {
        @Override // com.yandex.mapkit.user_location.UserLocationObjectListener
        public void onObjectAdded(UserLocationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.getPin().useCompositeIcon().removeAll();
            view.getArrow().useCompositeIcon().removeAll();
            view.getAccuracyCircle().setFillColor(0);
        }

        @Override // com.yandex.mapkit.user_location.UserLocationObjectListener
        public void onObjectRemoved(UserLocationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // com.yandex.mapkit.user_location.UserLocationObjectListener
        public void onObjectUpdated(UserLocationView view, ObjectEvent event) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public YandexMapView(Context context) {
        Lifecycle lifecycleMo1133U1;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C7658b c7658b = new C7658b();
        this.f23682b = c7658b;
        C7657a c7657a = new C7657a();
        this.f23683c = c7657a;
        C7659c c7659c = new C7659c(context);
        this.f23684d = c7659c;
        this.f23685e = LazyKt.lazy(new Function0() { // from class: vo.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return YandexMapView.m29026o();
            }
        });
        MapKitFactory.initialize(context);
        InterfaceC2178v interfaceC2178v = context instanceof InterfaceC2178v ? (InterfaceC2178v) context : null;
        if (interfaceC2178v != null && (lifecycleMo1133U1 = interfaceC2178v.mo1133U1()) != null) {
            lifecycleMo1133U1.mo10257a(new InterfaceC2152i() { // from class: com.aliexpress.android.aerYandexMap.view.YandexMapView.1
                @Override // androidx.view.InterfaceC2152i
                /* renamed from: b */
                public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v2) {
                    AbstractC2150h.m10350a(this, interfaceC2178v2);
                }

                @Override // androidx.view.InterfaceC2152i
                public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v2) {
                    AbstractC2150h.m10351b(this, interfaceC2178v2);
                }

                @Override // androidx.view.InterfaceC2152i
                public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v2) {
                    AbstractC2150h.m10352c(this, interfaceC2178v2);
                }

                @Override // androidx.view.InterfaceC2152i
                public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v2) {
                    AbstractC2150h.m10353d(this, interfaceC2178v2);
                }

                @Override // androidx.view.InterfaceC2152i
                public void onStart(InterfaceC2178v owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    AbstractC2150h.m10354e(this, owner);
                    MapKitFactory.getInstance().onStart();
                    YandexMapView.this.onStart();
                }

                @Override // androidx.view.InterfaceC2152i
                public void onStop(InterfaceC2178v owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    YandexMapView.this.onStop();
                    MapKitFactory.getInstance().onStop();
                    AbstractC2150h.m10355f(this, owner);
                }
            });
        }
        getMapWindow().getMap().setMapLoadedListener(c7658b);
        getMapWindow().getMap().addCameraListener(c7657a);
        getMapWindow().addSizeChangedListener(c7659c);
    }

    /* renamed from: e */
    public static final void m29025e(Function1 function1, boolean z11) {
        function1.invoke(Boolean.valueOf(z11));
    }

    private final C7660d getUserLocationObjectListener() {
        return (C7660d) this.f23685e.getValue();
    }

    /* renamed from: o */
    public static final C7660d m29026o() {
        return new C7660d();
    }

    /* renamed from: c */
    public final void m29027c() {
        UserLocationLayer userLocationLayerCreateUserLocationLayer = MapKitFactory.getInstance().createUserLocationLayer(getMapWindow());
        userLocationLayerCreateUserLocationLayer.setVisible(true);
        userLocationLayerCreateUserLocationLayer.setObjectListener(getUserLocationObjectListener());
        this.f23681a = userLocationLayerCreateUserLocationLayer;
    }

    /* renamed from: d */
    public final void m29028d(C20700d cameraPosition, C20699c c20699c, final Function1 onMoveFinished) {
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        Intrinsics.checkNotNullParameter(onMoveFinished, "onMoveFinished");
        CameraPosition cameraPositionM70949o = AbstractC22271b.m70949o(cameraPosition);
        Animation animationM70935a = c20699c != null ? AbstractC22271b.m70935a(c20699c) : null;
        if (animationM70935a != null) {
            getMapWindow().getMap().move(cameraPositionM70949o, animationM70935a, new Map.CameraCallback() { // from class: vo.a
                @Override // com.yandex.mapkit.map.Map.CameraCallback
                public final void onMoveFinished(boolean z11) {
                    YandexMapView.m29025e(onMoveFinished, z11);
                }
            });
        } else {
            getMapWindow().getMap().move(cameraPositionM70949o);
        }
    }

    /* renamed from: f */
    public final void m29029f(InterfaceC8816f cameraBoundsConfigAttribute) {
        Intrinsics.checkNotNullParameter(cameraBoundsConfigAttribute, "cameraBoundsConfigAttribute");
        if (cameraBoundsConfigAttribute.mo33159c()) {
            C14583a c14583a = (C14583a) cameraBoundsConfigAttribute.getValue();
            getMapWindow().getMap().getCameraBounds().setMinZoomPreference((float) c14583a.m51238c());
            getMapWindow().getMap().getCameraBounds().setMaxZoomPreference((float) c14583a.m51237b());
            CameraBounds cameraBounds = getMapWindow().getMap().getCameraBounds();
            C20698b c20698bM51236a = c14583a.m51236a();
            cameraBounds.setLatLngBounds(c20698bM51236a != null ? AbstractC22271b.m70938d(c20698bM51236a) : null);
        }
    }

    /* renamed from: g */
    public final void m29030g(InterfaceC8816f gesturesConfigAttribute) {
        Intrinsics.checkNotNullParameter(gesturesConfigAttribute, "gesturesConfigAttribute");
        if (gesturesConfigAttribute.mo33159c()) {
            C14584b c14584b = (C14584b) gesturesConfigAttribute.getValue();
            getMapWindow().getMap().setZoomGesturesEnabled(c14584b.m51244e());
            getMapWindow().getMap().setScrollGesturesEnabled(c14584b.m51242c());
            getMapWindow().getMap().setTiltGesturesEnabled(c14584b.m51243d());
            getMapWindow().getMap().setRotateGesturesEnabled(c14584b.m51241b());
            getMapWindow().getMap().setFastTapEnabled(c14584b.m51240a());
        }
    }

    @NotNull
    public final Projection getProjection$module_aer_yandex_map_release() {
        Projection projection = getMapWindow().getMap().projection();
        Intrinsics.checkNotNullExpressionValue(projection, "projection(...)");
        return projection;
    }

    @Nullable
    public final UserLocationLayer getUserLocationLayer$module_aer_yandex_map_release() {
        return this.f23681a;
    }

    /* renamed from: h */
    public final void m29031h(YandexMapNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.f23682b.m29039a(new WeakReference(node));
        this.f23683c.m29038a(new WeakReference(node));
        this.f23684d.m29040a(new WeakReference(node));
    }

    /* renamed from: i */
    public final void m29032i(LogoAttribute logoAttribute) {
        Intrinsics.checkNotNullParameter(logoAttribute, "logoAttribute");
        m29033j(logoAttribute.m51220a());
        m29034k(logoAttribute.m51221b());
    }

    /* renamed from: j */
    public final void m29033j(InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            getMapWindow().getMap().getLogo().setAlignment(AbstractC22271b.m70946l((LogoAttribute.Alignment) interfaceC8816f.getValue()));
        }
    }

    /* renamed from: k */
    public final void m29034k(InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            LogoAttribute.C14579a c14579a = (LogoAttribute.C14579a) interfaceC8816f.getValue();
            AbstractC22301e.b bVarM51228a = c14579a.m51228a();
            int iMo71177a = bVarM51228a != null ? (int) bVarM51228a.mo71177a() : 0;
            AbstractC22301e.b bVarM51229b = c14579a.m51229b();
            getMapWindow().getMap().getLogo().setPadding(new Padding(iMo71177a, bVarM51229b != null ? (int) bVarM51229b.mo71177a() : 0));
        }
    }

    /* renamed from: l */
    public final void m29035l(InterfaceC8816f mapStyleConfigAttribute) {
        MapStyleConfigAttribute mapStyleConfigAttribute2;
        Intrinsics.checkNotNullParameter(mapStyleConfigAttribute, "mapStyleConfigAttribute");
        if (!mapStyleConfigAttribute.mo33159c()) {
            mapStyleConfigAttribute = null;
        }
        if (mapStyleConfigAttribute == null || (mapStyleConfigAttribute2 = (MapStyleConfigAttribute) mapStyleConfigAttribute.getValue()) == null) {
            return;
        }
        getMapWindow().getMap().setNightModeEnabled(mapStyleConfigAttribute2.m51233c());
        getMapWindow().getMap().setMapType(AbstractC22271b.m70951q(mapStyleConfigAttribute2.m51231a()));
        getMapWindow().getMap().set2DMode(mapStyleConfigAttribute2.m51232b());
    }

    /* renamed from: m */
    public final void m29036m(C14585c mapWindowConfig) {
        ScreenRect screenRectM70937c;
        ScreenPoint screenPointM70936b;
        Intrinsics.checkNotNullParameter(mapWindowConfig, "mapWindowConfig");
        MapWindow mapWindow = getMapWindow();
        C20708l c20708lM51247b = mapWindowConfig.m51247b();
        ScreenPoint screenPointM70936b2 = null;
        if (c20708lM51247b != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            screenRectM70937c = AbstractC22271b.m70937c(c20708lM51247b, context);
        } else {
            screenRectM70937c = null;
        }
        mapWindow.setFocusRect(screenRectM70937c);
        MapWindow mapWindow2 = getMapWindow();
        C20707k c20707kM51246a = mapWindowConfig.m51246a();
        if (c20707kM51246a != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            screenPointM70936b = AbstractC22271b.m70936b(c20707kM51246a, context2);
        } else {
            screenPointM70936b = null;
        }
        mapWindow2.setFocusPoint(screenPointM70936b);
        MapWindow mapWindow3 = getMapWindow();
        C20707k c20707kM51248c = mapWindowConfig.m51248c();
        if (c20707kM51248c != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            screenPointM70936b2 = AbstractC22271b.m70936b(c20707kM51248c, context3);
        }
        mapWindow3.setGestureFocusPoint(screenPointM70936b2);
        getMapWindow().setGestureFocusPointMode(AbstractC22271b.m70950p(mapWindowConfig.m51249d()));
        getMapWindow().setPointOfView(AbstractC22271b.m70952r(mapWindowConfig.m51250e()));
    }

    /* renamed from: n */
    public final void m29037n(InterfaceC8816f poiLimitAttr) {
        Intrinsics.checkNotNullParameter(poiLimitAttr, "poiLimitAttr");
        if (poiLimitAttr.mo33159c()) {
            Long l11 = (Long) poiLimitAttr.getValue();
            getMapWindow().getMap().setPoiLimit(l11 != null ? Integer.valueOf((int) l11.longValue()) : null);
        }
    }
}
