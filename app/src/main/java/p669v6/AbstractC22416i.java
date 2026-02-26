package p669v6;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;
import p486p6.InterfaceC20076k;

/* renamed from: v6.i */
/* loaded from: classes3.dex */
public abstract class AbstractC22416i {

    /* renamed from: a */
    public static final PointF f66612a = new PointF();

    /* renamed from: a */
    public static PointF m71508a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: b */
    public static float m71509b(float f11, float f12, float f13) {
        return Math.max(f12, Math.min(f13, f11));
    }

    /* renamed from: c */
    public static int m71510c(int i11, int i12, int i13) {
        return Math.max(i12, Math.min(i13, i11));
    }

    /* renamed from: d */
    public static boolean m71511d(float f11, float f12, float f13) {
        return f11 >= f12 && f11 <= f13;
    }

    /* renamed from: e */
    public static int m71512e(int i11, int i12) {
        int i13 = i11 / i12;
        return (((i11 ^ i12) >= 0) || i11 % i12 == 0) ? i13 : i13 - 1;
    }

    /* renamed from: f */
    public static int m71513f(float f11, float f12) {
        return m71514g((int) f11, (int) f12);
    }

    /* renamed from: g */
    public static int m71514g(int i11, int i12) {
        return i11 - (i12 * m71512e(i11, i12));
    }

    /* renamed from: h */
    public static void m71515h(ShapeData shapeData, Path path) {
        Path path2;
        path.reset();
        PointF initialPoint = shapeData.getInitialPoint();
        path.moveTo(initialPoint.x, initialPoint.y);
        f66612a.set(initialPoint.x, initialPoint.y);
        int i11 = 0;
        while (i11 < shapeData.getCurves().size()) {
            CubicCurveData cubicCurveData = shapeData.getCurves().get(i11);
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF controlPoint2 = cubicCurveData.getControlPoint2();
            PointF vertex = cubicCurveData.getVertex();
            PointF pointF = f66612a;
            if (controlPoint1.equals(pointF) && controlPoint2.equals(vertex)) {
                path.lineTo(vertex.x, vertex.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, vertex.x, vertex.y);
            }
            pointF.set(vertex.x, vertex.y);
            i11++;
            path = path2;
        }
        Path path3 = path;
        if (shapeData.isClosed()) {
            path3.close();
        }
    }

    /* renamed from: i */
    public static float m71516i(float f11, float f12, float f13) {
        return f11 + (f13 * (f12 - f11));
    }

    /* renamed from: j */
    public static int m71517j(int i11, int i12, float f11) {
        return (int) (i11 + (f11 * (i12 - i11)));
    }

    /* renamed from: k */
    public static void m71518k(KeyPath keyPath, int i11, List list, KeyPath keyPath2, InterfaceC20076k interfaceC20076k) {
        if (keyPath.fullyResolvesTo(interfaceC20076k.getName(), i11)) {
            list.add(keyPath2.addKey(interfaceC20076k.getName()).resolve(interfaceC20076k));
        }
    }
}
