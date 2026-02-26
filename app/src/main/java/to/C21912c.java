package to;

import android.content.Context;
import com.aliexpress.android.aerYandexMap.view.YandexMapView;
import com.yandex.mapkit.ScreenPoint;
import com.yandex.mapkit.ScreenRect;
import com.yandex.mapkit.geometry.Geometry;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.Map;
import com.yandex.mapkit.map.MapWindow;
import com.yandex.mapkit.map.VisibleRegion;
import fusion.biz.yandexMap.runtime.InterfaceC14573a;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p653uo.AbstractC22270a;
import p653uo.AbstractC22271b;
import r90.C20699c;
import r90.C20700d;
import r90.C20702f;
import r90.C20704h;
import r90.C20707k;
import r90.C20708l;
import r90.C20709m;

/* renamed from: to.c */
/* loaded from: classes4.dex */
public final class C21912c implements InterfaceC14573a {

    /* renamed from: a */
    public final WeakReference f65238a;

    /* renamed from: b */
    public final InterfaceC14573a.b f65239b;

    /* renamed from: c */
    public final InterfaceC14573a.a f65240c;

    public C21912c(WeakReference mapViewReference) {
        Intrinsics.checkNotNullParameter(mapViewReference, "mapViewReference");
        this.f65238a = mapViewReference;
        this.f65239b = new C21911b(mapViewReference);
        this.f65240c = new C21910a(mapViewReference);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: a */
    public boolean mo51208a(Integer num, String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return false;
        }
        return num != null ? yandexMapViewM69973j.getMapWindow().getMap().setMapStyle(num.intValue(), style) : yandexMapViewM69973j.getMapWindow().getMap().setMapStyle(style);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: b */
    public C20707k mo51209b(C20704h point) {
        ScreenPoint screenPointWorldToScreen;
        Intrinsics.checkNotNullParameter(point, "point");
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null || (screenPointWorldToScreen = yandexMapViewM69973j.getMapWindow().worldToScreen(AbstractC22271b.m70942h(point))) == null) {
            return null;
        }
        Context context = yandexMapViewM69973j.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return AbstractC22270a.m70932d(screenPointWorldToScreen, context);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: c */
    public InterfaceC14573a.a mo51210c() {
        return this.f65240c;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    public C20700d cameraPosition() {
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return null;
        }
        CameraPosition cameraPosition = yandexMapViewM69973j.getMapWindow().getMap().getCameraPosition();
        Intrinsics.checkNotNullExpressionValue(cameraPosition, "getCameraPosition(...)");
        return AbstractC22270a.m70930b(cameraPosition);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: d */
    public C20709m mo51211d(C20700d c20700d) {
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return null;
        }
        CameraPosition cameraPositionM70949o = c20700d != null ? AbstractC22271b.m70949o(c20700d) : null;
        if (cameraPositionM70949o == null) {
            VisibleRegion visibleRegion = yandexMapViewM69973j.getMapWindow().getMap().getVisibleRegion();
            Intrinsics.checkNotNullExpressionValue(visibleRegion, "getVisibleRegion(...)");
            return AbstractC22270a.m70933e(visibleRegion);
        }
        VisibleRegion visibleRegion2 = yandexMapViewM69973j.getMapWindow().getMap().visibleRegion(cameraPositionM70949o);
        Intrinsics.checkNotNullExpressionValue(visibleRegion2, "visibleRegion(...)");
        return AbstractC22270a.m70933e(visibleRegion2);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: e */
    public InterfaceC14573a.b mo51212e() {
        return this.f65239b;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: f */
    public void mo51213f(C20700d cameraPosition, C20699c c20699c, Function1 onMoveFinished) {
        Intrinsics.checkNotNullParameter(cameraPosition, "cameraPosition");
        Intrinsics.checkNotNullParameter(onMoveFinished, "onMoveFinished");
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return;
        }
        yandexMapViewM69973j.m29028d(cameraPosition, c20699c, onMoveFinished);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: g */
    public C20700d mo51214g(C20702f geometry, C20708l c20708l) {
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return null;
        }
        if (c20708l == null) {
            CameraPosition cameraPosition = yandexMapViewM69973j.getMapWindow().getMap().cameraPosition(AbstractC22271b.m70940f(geometry));
            Intrinsics.checkNotNullExpressionValue(cameraPosition, "cameraPosition(...)");
            return AbstractC22270a.m70930b(cameraPosition);
        }
        Map map = yandexMapViewM69973j.getMapWindow().getMap();
        Geometry geometryM70940f = AbstractC22271b.m70940f(geometry);
        Context context = yandexMapViewM69973j.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CameraPosition cameraPosition2 = map.cameraPosition(geometryM70940f, AbstractC22271b.m70937c(c20708l, context));
        Intrinsics.checkNotNullExpressionValue(cameraPosition2, "cameraPosition(...)");
        return AbstractC22270a.m70930b(cameraPosition2);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    public C20709m getFocusRegion() {
        MapWindow mapWindow;
        VisibleRegion focusRegion;
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null || (mapWindow = yandexMapViewM69973j.getMapWindow()) == null || (focusRegion = mapWindow.getFocusRegion()) == null) {
            return null;
        }
        return AbstractC22270a.m70933e(focusRegion);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: h */
    public C20704h mo51215h(C20707k screenPoint) {
        Intrinsics.checkNotNullParameter(screenPoint, "screenPoint");
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return null;
        }
        MapWindow mapWindow = yandexMapViewM69973j.getMapWindow();
        Context context = yandexMapViewM69973j.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Point pointScreenToWorld = mapWindow.screenToWorld(AbstractC22271b.m70936b(screenPoint, context));
        if (pointScreenToWorld != null) {
            return AbstractC22270a.m70931c(pointScreenToWorld);
        }
        return null;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    /* renamed from: i */
    public C20700d mo51216i(C20702f geometry, double d11, double d12, C20708l c20708l) {
        Intrinsics.checkNotNullParameter(geometry, "geometry");
        YandexMapView yandexMapViewM69973j = m69973j();
        ScreenRect screenRectM70937c = null;
        if (yandexMapViewM69973j == null) {
            return null;
        }
        Map map = yandexMapViewM69973j.getMapWindow().getMap();
        Geometry geometryM70940f = AbstractC22271b.m70940f(geometry);
        float f11 = (float) d11;
        float f12 = (float) d12;
        if (c20708l != null) {
            Context context = yandexMapViewM69973j.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            screenRectM70937c = AbstractC22271b.m70937c(c20708l, context);
        }
        CameraPosition cameraPosition = map.cameraPosition(geometryM70940f, f11, f12, screenRectM70937c);
        Intrinsics.checkNotNullExpressionValue(cameraPosition, "cameraPosition(...)");
        return AbstractC22270a.m70930b(cameraPosition);
    }

    /* renamed from: j */
    public final YandexMapView m69973j() {
        return (YandexMapView) this.f65238a.get();
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    public void resetMapStyles() {
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return;
        }
        yandexMapViewM69973j.getMapWindow().getMap().resetMapStyles();
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a
    public void wipe() {
        YandexMapView yandexMapViewM69973j = m69973j();
        if (yandexMapViewM69973j == null) {
            return;
        }
        yandexMapViewM69973j.getMapWindow().getMap().wipe();
    }
}
