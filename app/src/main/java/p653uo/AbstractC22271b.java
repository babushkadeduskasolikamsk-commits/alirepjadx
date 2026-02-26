package p653uo;

import android.content.Context;
import com.fusion.engine.utils.AbstractC8661e;
import com.yandex.mapkit.Animation;
import com.yandex.mapkit.ScreenPoint;
import com.yandex.mapkit.ScreenRect;
import com.yandex.mapkit.geometry.BoundingBox;
import com.yandex.mapkit.geometry.Circle;
import com.yandex.mapkit.geometry.Geometry;
import com.yandex.mapkit.geometry.LinearRing;
import com.yandex.mapkit.geometry.MultiPolygon;
import com.yandex.mapkit.geometry.Point;
import com.yandex.mapkit.geometry.Polygon;
import com.yandex.mapkit.geometry.Polyline;
import com.yandex.mapkit.geometry.geo.XYPoint;
import com.yandex.mapkit.logo.Alignment;
import com.yandex.mapkit.logo.HorizontalAlignment;
import com.yandex.mapkit.logo.VerticalAlignment;
import com.yandex.mapkit.map.CameraPosition;
import com.yandex.mapkit.map.MapType;
import fusion.biz.yandexMap.runtime.attribute.LogoAttribute;
import fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute;
import fusion.biz.yandexMap.runtime.type.GestureFocusPointMode;
import fusion.biz.yandexMap.runtime.type.PointOfView;
import fusion.biz.yandexMap.structure.pojo.CameraAnimationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r90.C20698b;
import r90.C20699c;
import r90.C20700d;
import r90.C20701e;
import r90.C20702f;
import r90.C20703g;
import r90.C20704h;
import r90.C20705i;
import r90.C20706j;
import r90.C20707k;
import r90.C20708l;
import r90.C20710n;

/* renamed from: uo.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22271b {

    /* renamed from: uo.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f66106a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f66107b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f66108c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f66109d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f66110e;

        /* renamed from: f */
        public static final /* synthetic */ int[] f66111f;

        static {
            int[] iArr = new int[CameraAnimationType.values().length];
            try {
                iArr[CameraAnimationType.SMOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraAnimationType.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f66106a = iArr;
            int[] iArr2 = new int[LogoAttribute.Alignment.Horizontal.values().length];
            try {
                iArr2[LogoAttribute.Alignment.Horizontal.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LogoAttribute.Alignment.Horizontal.Center.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LogoAttribute.Alignment.Horizontal.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f66107b = iArr2;
            int[] iArr3 = new int[LogoAttribute.Alignment.Vertical.values().length];
            try {
                iArr3[LogoAttribute.Alignment.Vertical.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[LogoAttribute.Alignment.Vertical.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f66108c = iArr3;
            int[] iArr4 = new int[MapStyleConfigAttribute.MapType.values().length];
            try {
                iArr4[MapStyleConfigAttribute.MapType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[MapStyleConfigAttribute.MapType.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[MapStyleConfigAttribute.MapType.VECTOR_MAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            f66109d = iArr4;
            int[] iArr5 = new int[PointOfView.values().length];
            try {
                iArr5[PointOfView.ScreenCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr5[PointOfView.AdaptToFocusPointHorizontally.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            f66110e = iArr5;
            int[] iArr6 = new int[GestureFocusPointMode.values().length];
            try {
                iArr6[GestureFocusPointMode.AffectsTapGestures.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr6[GestureFocusPointMode.AffectsAllGestures.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            f66111f = iArr6;
        }
    }

    /* renamed from: a */
    public static final Animation m70935a(C20699c c20699c) {
        Animation.Type type;
        Intrinsics.checkNotNullParameter(c20699c, "<this>");
        int i11 = a.f66106a[c20699c.m66232b().ordinal()];
        if (i11 == 1) {
            type = Animation.Type.SMOOTH;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            type = Animation.Type.LINEAR;
        }
        return new Animation(type, (float) c20699c.m66231a());
    }

    /* renamed from: b */
    public static final ScreenPoint m70936b(C20707k c20707k, Context context) {
        Intrinsics.checkNotNullParameter(c20707k, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new ScreenPoint(AbstractC8661e.m32804f(c20707k.m66267a(), context), AbstractC8661e.m32804f(c20707k.m66268b(), context));
    }

    /* renamed from: c */
    public static final ScreenRect m70937c(C20708l c20708l, Context context) {
        Intrinsics.checkNotNullParameter(c20708l, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new ScreenRect(m70936b(c20708l.m66272b(), context), m70936b(c20708l.m66271a(), context));
    }

    /* renamed from: d */
    public static final BoundingBox m70938d(C20698b c20698b) {
        Intrinsics.checkNotNullParameter(c20698b, "<this>");
        return new BoundingBox(m70942h(c20698b.m66229b()), m70942h(c20698b.m66228a()));
    }

    /* renamed from: e */
    public static final Circle m70939e(C20701e c20701e) {
        Intrinsics.checkNotNullParameter(c20701e, "<this>");
        return new Circle(m70942h(c20701e.m66240a()), (float) c20701e.m66241b());
    }

    /* renamed from: f */
    public static final Geometry m70940f(C20702f c20702f) {
        Intrinsics.checkNotNullParameter(c20702f, "<this>");
        C20704h c20704hM66246d = c20702f.m66246d();
        if (c20704hM66246d != null) {
            Geometry geometryFromPoint = Geometry.fromPoint(m70942h(c20704hM66246d));
            Intrinsics.checkNotNullExpressionValue(geometryFromPoint, "fromPoint(...)");
            return geometryFromPoint;
        }
        C20706j c20706jM66248f = c20702f.m66248f();
        if (c20706jM66248f != null) {
            Geometry geometryFromPolyline = Geometry.fromPolyline(m70944j(c20706jM66248f));
            Intrinsics.checkNotNullExpressionValue(geometryFromPolyline, "fromPolyline(...)");
            return geometryFromPolyline;
        }
        C20705i c20705iM66247e = c20702f.m66247e();
        if (c20705iM66247e != null) {
            Geometry geometryFromPolygon = Geometry.fromPolygon(m70943i(c20705iM66247e));
            Intrinsics.checkNotNullExpressionValue(geometryFromPolygon, "fromPolygon(...)");
            return geometryFromPolygon;
        }
        C20703g c20703gM66245c = c20702f.m66245c();
        if (c20703gM66245c != null) {
            Geometry geometryFromMultiPolygon = Geometry.fromMultiPolygon(m70941g(c20703gM66245c));
            Intrinsics.checkNotNullExpressionValue(geometryFromMultiPolygon, "fromMultiPolygon(...)");
            return geometryFromMultiPolygon;
        }
        C20698b c20698bM66243a = c20702f.m66243a();
        if (c20698bM66243a != null) {
            Geometry geometryFromBoundingBox = Geometry.fromBoundingBox(m70938d(c20698bM66243a));
            Intrinsics.checkNotNullExpressionValue(geometryFromBoundingBox, "fromBoundingBox(...)");
            return geometryFromBoundingBox;
        }
        C20701e c20701eM66244b = c20702f.m66244b();
        if (c20701eM66244b == null) {
            return new Geometry();
        }
        Geometry geometryFromCircle = Geometry.fromCircle(m70939e(c20701eM66244b));
        Intrinsics.checkNotNullExpressionValue(geometryFromCircle, "fromCircle(...)");
        return geometryFromCircle;
    }

    /* renamed from: g */
    public static final MultiPolygon m70941g(C20703g c20703g) {
        Intrinsics.checkNotNullParameter(c20703g, "<this>");
        List listM66256a = c20703g.m66256a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM66256a, 10));
        Iterator it = listM66256a.iterator();
        while (it.hasNext()) {
            arrayList.add(m70943i((C20705i) it.next()));
        }
        return new MultiPolygon(arrayList);
    }

    /* renamed from: h */
    public static final Point m70942h(C20704h c20704h) {
        Intrinsics.checkNotNullParameter(c20704h, "<this>");
        return new Point(c20704h.m66258a(), c20704h.m66259b());
    }

    /* renamed from: i */
    public static final Polygon m70943i(C20705i c20705i) {
        Intrinsics.checkNotNullParameter(c20705i, "<this>");
        LinearRing linearRingM70953s = m70953s(c20705i.m66263b());
        List listM66262a = c20705i.m66262a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM66262a, 10));
        Iterator it = listM66262a.iterator();
        while (it.hasNext()) {
            arrayList.add(m70953s((C20706j) it.next()));
        }
        return new Polygon(linearRingM70953s, arrayList);
    }

    /* renamed from: j */
    public static final Polyline m70944j(C20706j c20706j) {
        Intrinsics.checkNotNullParameter(c20706j, "<this>");
        List listM66265a = c20706j.m66265a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM66265a, 10));
        Iterator it = listM66265a.iterator();
        while (it.hasNext()) {
            arrayList.add(m70942h((C20704h) it.next()));
        }
        return new Polyline(arrayList);
    }

    /* renamed from: k */
    public static final XYPoint m70945k(C20710n c20710n) {
        Intrinsics.checkNotNullParameter(c20710n, "<this>");
        return new XYPoint(c20710n.m66275a(), c20710n.m66276b());
    }

    /* renamed from: l */
    public static final Alignment m70946l(LogoAttribute.Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "<this>");
        return new Alignment(m70947m(alignment.m51222a()), m70948n(alignment.m51223b()));
    }

    /* renamed from: m */
    public static final HorizontalAlignment m70947m(LogoAttribute.Alignment.Horizontal horizontal) {
        Intrinsics.checkNotNullParameter(horizontal, "<this>");
        int i11 = a.f66107b[horizontal.ordinal()];
        if (i11 == 1) {
            return HorizontalAlignment.LEFT;
        }
        if (i11 == 2) {
            return HorizontalAlignment.CENTER;
        }
        if (i11 == 3) {
            return HorizontalAlignment.RIGHT;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: n */
    public static final VerticalAlignment m70948n(LogoAttribute.Alignment.Vertical vertical) {
        Intrinsics.checkNotNullParameter(vertical, "<this>");
        int i11 = a.f66108c[vertical.ordinal()];
        if (i11 == 1) {
            return VerticalAlignment.TOP;
        }
        if (i11 == 2) {
            return VerticalAlignment.BOTTOM;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: o */
    public static final CameraPosition m70949o(C20700d c20700d) {
        Intrinsics.checkNotNullParameter(c20700d, "<this>");
        return new CameraPosition(new Point(c20700d.m66235b().m66258a(), c20700d.m66235b().m66259b()), (float) c20700d.m66237d(), (float) c20700d.m66234a(), (float) c20700d.m66236c());
    }

    /* renamed from: p */
    public static final com.yandex.mapkit.map.GestureFocusPointMode m70950p(GestureFocusPointMode gestureFocusPointMode) {
        Intrinsics.checkNotNullParameter(gestureFocusPointMode, "<this>");
        int i11 = a.f66111f[gestureFocusPointMode.ordinal()];
        if (i11 == 1) {
            return com.yandex.mapkit.map.GestureFocusPointMode.AFFECTS_TAP_GESTURES;
        }
        if (i11 == 2) {
            return com.yandex.mapkit.map.GestureFocusPointMode.AFFECTS_ALL_GESTURES;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: q */
    public static final MapType m70951q(MapStyleConfigAttribute.MapType mapType) {
        Intrinsics.checkNotNullParameter(mapType, "<this>");
        int i11 = a.f66109d[mapType.ordinal()];
        if (i11 == 1) {
            return MapType.NONE;
        }
        if (i11 == 2) {
            return MapType.MAP;
        }
        if (i11 == 3) {
            return MapType.VECTOR_MAP;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: r */
    public static final com.yandex.mapkit.map.PointOfView m70952r(PointOfView pointOfView) {
        Intrinsics.checkNotNullParameter(pointOfView, "<this>");
        int i11 = a.f66110e[pointOfView.ordinal()];
        if (i11 == 1) {
            return com.yandex.mapkit.map.PointOfView.SCREEN_CENTER;
        }
        if (i11 == 2) {
            return com.yandex.mapkit.map.PointOfView.ADAPT_TO_FOCUS_POINT_HORIZONTALLY;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: s */
    public static final LinearRing m70953s(C20706j c20706j) {
        Intrinsics.checkNotNullParameter(c20706j, "<this>");
        List listM66265a = c20706j.m66265a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM66265a, 10));
        Iterator it = listM66265a.iterator();
        while (it.hasNext()) {
            arrayList.add(m70942h((C20704h) it.next()));
        }
        return new LinearRing(arrayList);
    }
}
