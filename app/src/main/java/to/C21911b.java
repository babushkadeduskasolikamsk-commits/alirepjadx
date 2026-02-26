package to;

import android.content.Context;
import android.graphics.PointF;
import com.aliexpress.android.aerYandexMap.view.YandexMapView;
import com.fusion.engine.utils.AbstractC8661e;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.user_location.UserLocationLayer;
import fusion.biz.yandexMap.runtime.InterfaceC14573a;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p653uo.AbstractC22270a;
import r90.C20697a;
import r90.C20700d;

/* renamed from: to.b */
/* loaded from: classes4.dex */
public final class C21911b implements InterfaceC14573a.b {

    /* renamed from: a */
    public final WeakReference f65237a;

    public C21911b(WeakReference mapViewReference) {
        Intrinsics.checkNotNullParameter(mapViewReference, "mapViewReference");
        this.f65237a = mapViewReference;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a.b
    /* renamed from: a */
    public void mo51219a(C20697a anchorNormal, C20697a anchorCourse) {
        YandexMapView yandexMapView;
        Context context;
        Intrinsics.checkNotNullParameter(anchorNormal, "anchorNormal");
        Intrinsics.checkNotNullParameter(anchorCourse, "anchorCourse");
        UserLocationLayer userLocationLayerM69971b = m69971b();
        if (userLocationLayerM69971b != null) {
            if (!userLocationLayerM69971b.isValid()) {
                userLocationLayerM69971b = null;
            }
            if (userLocationLayerM69971b == null || (yandexMapView = (YandexMapView) this.f65237a.get()) == null || (context = yandexMapView.getContext()) == null) {
                return;
            }
            userLocationLayerM69971b.setAnchor(m69972c(anchorNormal, context), m69972c(anchorCourse, context));
        }
    }

    /* renamed from: b */
    public final UserLocationLayer m69971b() {
        YandexMapView yandexMapView = (YandexMapView) this.f65237a.get();
        if (yandexMapView != null) {
            return yandexMapView.getUserLocationLayer$module_aer_yandex_map_release();
        }
        return null;
    }

    /* renamed from: c */
    public final PointF m69972c(C20697a c20697a, Context context) {
        return new PointF(AbstractC8661e.m32804f(c20697a.m66225a(), context), AbstractC8661e.m32804f(c20697a.m66226b(), context));
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a.b
    public C20700d cameraPosition() {
        CameraPosition cameraPosition;
        UserLocationLayer userLocationLayerM69971b = m69971b();
        if (userLocationLayerM69971b != null) {
            if (!userLocationLayerM69971b.isValid()) {
                userLocationLayerM69971b = null;
            }
            if (userLocationLayerM69971b != null && (cameraPosition = userLocationLayerM69971b.cameraPosition()) != null) {
                return AbstractC22270a.m70930b(cameraPosition);
            }
        }
        return null;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a.b
    public Boolean isAnchorEnabled() {
        UserLocationLayer userLocationLayerM69971b = m69971b();
        if (userLocationLayerM69971b != null) {
            if (!userLocationLayerM69971b.isValid()) {
                userLocationLayerM69971b = null;
            }
            if (userLocationLayerM69971b != null) {
                return Boolean.valueOf(userLocationLayerM69971b.isAnchorEnabled());
            }
        }
        return null;
    }

    @Override // fusion.biz.yandexMap.runtime.InterfaceC14573a.b
    public void resetAnchor() {
        UserLocationLayer userLocationLayerM69971b = m69971b();
        if (userLocationLayerM69971b != null) {
            if (!userLocationLayerM69971b.isValid()) {
                userLocationLayerM69971b = null;
            }
            if (userLocationLayerM69971b == null) {
                return;
            }
            userLocationLayerM69971b.resetAnchor();
        }
    }
}
