package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC8400d0 {

    /* renamed from: a */
    public static final Paint f25937a = new Paint(6);

    /* renamed from: b */
    public static final Paint f25938b = new Paint(7);

    /* renamed from: c */
    public static final Paint f25939c;

    /* renamed from: d */
    public static final Set f25940d;

    /* renamed from: e */
    public static final Lock f25941e;

    /* renamed from: com.bumptech.glide.load.resource.bitmap.d0$a */
    /* loaded from: classes4.dex */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ int f25942a;

        public a(int i11) {
            this.f25942a = i11;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.AbstractC8400d0.b
        /* renamed from: a */
        public void mo31692a(Canvas canvas, Paint paint, RectF rectF) {
            int i11 = this.f25942a;
            canvas.drawRoundRect(rectF, i11, i11, paint);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.d0$b */
    /* loaded from: classes4.dex */
    public interface b {
        /* renamed from: a */
        void mo31692a(Canvas canvas, Paint paint, RectF rectF);
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.d0$c */
    public static final class c implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j11, TimeUnit timeUnit) {
            return true;
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f25940d = hashSet;
        f25941e = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new c();
        Paint paint = new Paint(7);
        f25939c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public static void m31674a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = f25941e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f25937a);
            m31678e(canvas);
            lock.unlock();
        } catch (Throwable th2) {
            f25941e.unlock();
            throw th2;
        }
    }

    /* renamed from: b */
    public static Bitmap m31675b(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        float width;
        float height;
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i12 > bitmap.getHeight() * i11) {
            width = i12 / bitmap.getHeight();
            width2 = (i11 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i11 / bitmap.getWidth();
            height = (i12 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(i11, i12, m31684k(bitmap));
        m31691r(bitmap, bitmapMo31456c);
        m31674a(bitmap, bitmapMo31456c, matrix);
        return bitmapMo31456c;
    }

    /* renamed from: c */
    public static Bitmap m31676c(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() > i11 || bitmap.getHeight() > i12) {
            Log.isLoggable("TransformationUtils", 2);
            return m31679f(interfaceC8339d, bitmap, i11, i12);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    /* renamed from: d */
    public static Bitmap m31677d(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        int iMin = Math.min(i11, i12);
        float f11 = iMin;
        float f12 = f11 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f11 / width, f11 / height);
        float f13 = width * fMax;
        float f14 = fMax * height;
        float f15 = (f11 - f13) / 2.0f;
        float f16 = (f11 - f14) / 2.0f;
        RectF rectF = new RectF(f15, f16, f13 + f15, f14 + f16);
        Bitmap bitmapM31680g = m31680g(interfaceC8339d, bitmap);
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(iMin, iMin, m31681h(bitmap));
        bitmapMo31456c.setHasAlpha(true);
        Lock lock = f25941e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo31456c);
            canvas.drawCircle(f12, f12, f12, f25938b);
            canvas.drawBitmap(bitmapM31680g, (Rect) null, rectF, f25939c);
            m31678e(canvas);
            lock.unlock();
            if (!bitmapM31680g.equals(bitmap)) {
                interfaceC8339d.mo31455b(bitmapM31680g);
            }
            return bitmapMo31456c;
        } catch (Throwable th2) {
            f25941e.unlock();
            throw th2;
        }
    }

    /* renamed from: e */
    public static void m31678e(Canvas canvas) {
        canvas.setBitmap(null);
    }

    /* renamed from: f */
    public static Bitmap m31679f(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        float fMin = Math.min(i11 / bitmap.getWidth(), i12 / bitmap.getHeight());
        int iRound = Math.round(bitmap.getWidth() * fMin);
        int iRound2 = Math.round(bitmap.getHeight() * fMin);
        if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m31684k(bitmap));
        m31691r(bitmap, bitmapMo31456c);
        if (Log.isLoggable("TransformationUtils", 2)) {
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapMo31456c.getWidth();
            bitmapMo31456c.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        m31674a(bitmap, bitmapMo31456c, matrix);
        return bitmapMo31456c;
    }

    /* renamed from: g */
    public static Bitmap m31680g(InterfaceC8339d interfaceC8339d, Bitmap bitmap) {
        Bitmap.Config configM31681h = m31681h(bitmap);
        if (configM31681h.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(bitmap.getWidth(), bitmap.getHeight(), configM31681h);
        new Canvas(bitmapMo31456c).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo31456c;
    }

    /* renamed from: h */
    public static Bitmap.Config m31681h(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config = Bitmap.Config.RGBA_F16;
            if (config.equals(bitmap.getConfig())) {
                return config;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* renamed from: i */
    public static Lock m31682i() {
        return f25941e;
    }

    /* renamed from: j */
    public static int m31683j(int i11) {
        switch (i11) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* renamed from: k */
    public static Bitmap.Config m31684k(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: l */
    public static void m31685l(int i11, Matrix matrix) {
        switch (i11) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* renamed from: m */
    public static boolean m31686m(int i11) {
        switch (i11) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: n */
    public static Bitmap m31687n(Bitmap bitmap, int i11) {
        Bitmap bitmap2;
        if (i11 == 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.setRotate(i11);
            bitmap2 = bitmap;
            try {
                return Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (Exception e11) {
                e = e11;
                Exception exc = e;
                if (!Log.isLoggable("TransformationUtils", 6)) {
                    return bitmap2;
                }
                Log.e("TransformationUtils", "Exception when trying to orient image", exc);
                return bitmap2;
            }
        } catch (Exception e12) {
            e = e12;
            bitmap2 = bitmap;
        }
    }

    /* renamed from: o */
    public static Bitmap m31688o(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11) {
        if (!m31686m(i11)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m31685l(i11, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(Math.round(rectF.width()), Math.round(rectF.height()), m31684k(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapMo31456c.setHasAlpha(bitmap.hasAlpha());
        m31674a(bitmap, bitmapMo31456c, matrix);
        return bitmapMo31456c;
    }

    /* renamed from: p */
    public static Bitmap m31689p(InterfaceC8339d interfaceC8339d, Bitmap bitmap, int i11) {
        AbstractC21945k.m70050a(i11 > 0, "roundingRadius must be greater than 0.");
        return m31690q(interfaceC8339d, bitmap, new a(i11));
    }

    /* renamed from: q */
    public static Bitmap m31690q(InterfaceC8339d interfaceC8339d, Bitmap bitmap, b bVar) {
        Bitmap.Config configM31681h = m31681h(bitmap);
        Bitmap bitmapM31680g = m31680g(interfaceC8339d, bitmap);
        Bitmap bitmapMo31456c = interfaceC8339d.mo31456c(bitmapM31680g.getWidth(), bitmapM31680g.getHeight(), configM31681h);
        bitmapMo31456c.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM31680g, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo31456c.getWidth(), bitmapMo31456c.getHeight());
        Lock lock = f25941e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo31456c);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            bVar.mo31692a(canvas, paint, rectF);
            m31678e(canvas);
            lock.unlock();
            if (!bitmapM31680g.equals(bitmap)) {
                interfaceC8339d.mo31455b(bitmapM31680g);
            }
            return bitmapMo31456c;
        } catch (Throwable th2) {
            f25941e.unlock();
            throw th2;
        }
    }

    /* renamed from: r */
    public static void m31691r(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
