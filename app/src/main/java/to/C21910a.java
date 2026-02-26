package to;

import com.aliexpress.android.aerYandexMap.view.YandexMapView;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.geometry.geo.Projection;
import com.yandex.mapkit.geometry.geo.XYPoint;
import fusion.biz.yandexMap.runtime.InterfaceC14573a;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p653uo.AbstractC22270a;
import p653uo.AbstractC22271b;
import r90.C20704h;
import r90.C20710n;

/* renamed from: to.a */
/* loaded from: classes4.dex */
public final class C21910a implements InterfaceC14573a.a {

    /* renamed from: a */
    public final WeakReference f65236a;

    public C21910a(WeakReference mapViewReference) {
        Intrinsics.checkNotNullParameter(mapViewReference, "mapViewReference");
        this.f65236a = mapViewReference;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a.a
    /* renamed from: a */
    public C20704h mo51217a(C20710n xyPoint, long j11) {
        Point pointXyToWorld;
        Intrinsics.checkNotNullParameter(xyPoint, "xyPoint");
        Projection projectionM69970c = m69970c();
        if (projectionM69970c == null || (pointXyToWorld = projectionM69970c.xyToWorld(AbstractC22271b.m70945k(xyPoint), (int) j11)) == null) {
            return null;
        }
        return AbstractC22270a.m70931c(pointXyToWorld);
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a.a
    /* renamed from: b */
    public C20710n mo51218b(C20704h point, long j11) {
        XYPoint xYPointWorldToXY;
        Intrinsics.checkNotNullParameter(point, "point");
        Projection projectionM69970c = m69970c();
        if (projectionM69970c == null || (xYPointWorldToXY = projectionM69970c.worldToXY(AbstractC22271b.m70942h(point), (int) j11)) == null) {
            return null;
        }
        return AbstractC22270a.m70934f(xYPointWorldToXY);
    }

    /* renamed from: c */
    public final Projection m69970c() {
        YandexMapView yandexMapView = (YandexMapView) this.f65236a.get();
        if (yandexMapView != null) {
            return yandexMapView.getProjection$module_aer_yandex_map_release();
        }
        return null;
    }
}
