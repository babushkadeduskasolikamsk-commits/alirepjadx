package p669v6;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import com.airbnb.lottie.AbstractC3973d;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p486p6.C20086u;
import p509q6.C20374d;

/* renamed from: v6.k */
/* loaded from: classes3.dex */
public abstract class AbstractC22418k {

    /* renamed from: a */
    public static final Matrix f66613a = new Matrix();

    /* renamed from: b */
    public static final ThreadLocal f66614b = new a();

    /* renamed from: c */
    public static final ThreadLocal f66615c = new b();

    /* renamed from: d */
    public static final ThreadLocal f66616d = new c();

    /* renamed from: e */
    public static final ThreadLocal f66617e = new d();

    /* renamed from: f */
    public static final float f66618f = (float) (Math.sqrt(2.0d) / 2.0d);

    /* renamed from: v6.k$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* renamed from: v6.k$b */
    public class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* renamed from: v6.k$c */
    public class c extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* renamed from: v6.k$d */
    public class d extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* renamed from: a */
    public static void m71520a(Path path, float f11, float f12, float f13) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = (PathMeasure) f66614b.get();
        Path path2 = (Path) f66615c.get();
        Path path3 = (Path) f66616d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f11 == 1.0f && f12 == 0.0f) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f12 - f11) - 1.0f) < 0.01d) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f14 = f11 * length;
        float f15 = f12 * length;
        float f16 = f13 * length;
        float fMin = Math.min(f14, f15) + f16;
        float fMax = Math.max(f14, f15) + f16;
        if (fMin >= length && fMax >= length) {
            fMin = AbstractC22416i.m71513f(fMin, length);
            fMax = AbstractC22416i.m71513f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = AbstractC22416i.m71513f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = AbstractC22416i.m71513f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("applyTrimPathIfNeeded");
        }
    }

    /* renamed from: b */
    public static void m71521b(Path path, C20086u c20086u) {
        if (c20086u == null || c20086u.m64429h()) {
            return;
        }
        m71520a(path, ((C20374d) c20086u.m64427f()).m65245r() / 100.0f, ((C20374d) c20086u.m64425d()).m65245r() / 100.0f, ((C20374d) c20086u.m64426e()).m65245r() / 360.0f);
    }

    /* renamed from: c */
    public static void m71522c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static Path m71523d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f11 = pointF.x + pointF3.x;
        float f12 = pointF.y + pointF3.y;
        float f13 = pointF2.x;
        float f14 = f13 + pointF4.x;
        float f15 = pointF2.y;
        path.cubicTo(f11, f12, f14, f15 + pointF4.y, f13, f15);
        return path;
    }

    /* renamed from: e */
    public static float m71524e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public static float m71525f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* renamed from: g */
    public static float m71526g(Matrix matrix) {
        float[] fArr = (float[]) f66617e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f11 = f66618f;
        fArr[2] = f11;
        fArr[3] = f11;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* renamed from: h */
    public static boolean m71527h(Matrix matrix) {
        float[] fArr = (float[]) f66617e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* renamed from: i */
    public static int m71528i(float f11, float f12, float f13, float f14) {
        int i11 = f11 != 0.0f ? (int) (527 * f11) : 17;
        if (f12 != 0.0f) {
            i11 = (int) (i11 * 31 * f12);
        }
        if (f13 != 0.0f) {
            i11 = (int) (i11 * 31 * f13);
        }
        return f14 != 0.0f ? (int) (i11 * 31 * f14) : i11;
    }

    /* renamed from: j */
    public static boolean m71529j(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i11 < i14) {
            return false;
        }
        if (i11 > i14) {
            return true;
        }
        if (i12 < i15) {
            return false;
        }
        return i12 > i15 || i13 >= i16;
    }

    /* renamed from: k */
    public static boolean m71530k(Throwable th2) {
        return (th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException);
    }

    /* renamed from: l */
    public static int m71531l(int i11, int i12) {
        return (int) ((((i11 / 255.0f) * i12) / 255.0f) * 255.0f);
    }

    /* renamed from: m */
    public static Bitmap m71532m(Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* renamed from: n */
    public static void m71533n(Canvas canvas, RectF rectF, Paint paint) {
        m71534o(canvas, rectF, paint, 31);
    }

    /* renamed from: o */
    public static void m71534o(Canvas canvas, RectF rectF, Paint paint, int i11) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("Utils#saveLayer");
        }
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i11);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("Utils#saveLayer");
        }
    }
}
