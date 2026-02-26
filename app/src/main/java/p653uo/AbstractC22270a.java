package p653uo;

import android.content.Context;
import com.fusion.engine.utils.AbstractC8661e;
import com.yandex.mapkit.ScreenPoint;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.geometry.geo.XYPoint;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.CameraUpdateReason;
import com.yandex.mapkit.map.VisibleRegion;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import r90.C20700d;
import r90.C20704h;
import r90.C20707k;
import r90.C20709m;
import r90.C20710n;
import uy.AbstractC22301e;

/* renamed from: uo.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22270a {

    /* renamed from: uo.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f66105a;

        static {
            int[] iArr = new int[CameraUpdateReason.values().length];
            try {
                iArr[CameraUpdateReason.GESTURES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraUpdateReason.APPLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f66105a = iArr;
        }
    }

    /* renamed from: a */
    public static final fusion.biz.yandexMap.structure.pojo.CameraUpdateReason m70929a(CameraUpdateReason cameraUpdateReason) {
        Intrinsics.checkNotNullParameter(cameraUpdateReason, "<this>");
        int i11 = a.f66105a[cameraUpdateReason.ordinal()];
        if (i11 == 1) {
            return fusion.biz.yandexMap.structure.pojo.CameraUpdateReason.Gestures;
        }
        if (i11 == 2) {
            return fusion.biz.yandexMap.structure.pojo.CameraUpdateReason.Application;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final C20700d m70930b(CameraPosition cameraPosition) {
        Intrinsics.checkNotNullParameter(cameraPosition, "<this>");
        return new C20700d(new C20704h(cameraPosition.getTarget().getLatitude(), cameraPosition.getTarget().getLongitude()), cameraPosition.getZoom(), cameraPosition.getAzimuth(), cameraPosition.getTilt());
    }

    /* renamed from: c */
    public static final C20704h m70931c(Point point) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        return new C20704h(point.getLatitude(), point.getLongitude());
    }

    /* renamed from: d */
    public static final C20707k m70932d(ScreenPoint screenPoint, Context context) {
        Intrinsics.checkNotNullParameter(screenPoint, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C20707k(new AbstractC22301e.b.C23849b(AbstractC8661e.m32803e(context, screenPoint.getX())), new AbstractC22301e.b.C23849b(AbstractC8661e.m32803e(context, screenPoint.getY())));
    }

    /* renamed from: e */
    public static final C20709m m70933e(VisibleRegion visibleRegion) {
        Intrinsics.checkNotNullParameter(visibleRegion, "<this>");
        Point topLeft = visibleRegion.getTopLeft();
        Intrinsics.checkNotNullExpressionValue(topLeft, "getTopLeft(...)");
        C20704h c20704hM70931c = m70931c(topLeft);
        Point topRight = visibleRegion.getTopRight();
        Intrinsics.checkNotNullExpressionValue(topRight, "getTopRight(...)");
        C20704h c20704hM70931c2 = m70931c(topRight);
        Point bottomLeft = visibleRegion.getBottomLeft();
        Intrinsics.checkNotNullExpressionValue(bottomLeft, "getBottomLeft(...)");
        C20704h c20704hM70931c3 = m70931c(bottomLeft);
        Point bottomRight = visibleRegion.getBottomRight();
        Intrinsics.checkNotNullExpressionValue(bottomRight, "getBottomRight(...)");
        return new C20709m(c20704hM70931c, c20704hM70931c2, c20704hM70931c3, m70931c(bottomRight));
    }

    /* renamed from: f */
    public static final C20710n m70934f(XYPoint xYPoint) {
        Intrinsics.checkNotNullParameter(xYPoint, "<this>");
        return new C20710n(xYPoint.getX(), xYPoint.getY());
    }
}
