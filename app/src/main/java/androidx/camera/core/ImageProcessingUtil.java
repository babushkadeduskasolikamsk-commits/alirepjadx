package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.core.util.AbstractC1614i;
import java.nio.ByteBuffer;
import java.util.Locale;
import p318j1.AbstractC17380a;

@RestrictTo
/* loaded from: classes3.dex */
public abstract class ImageProcessingUtil {

    /* renamed from: a */
    public static int f3371a;

    public enum Result {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    /* renamed from: a */
    public static /* synthetic */ void m3657a(InterfaceC1197x0 interfaceC1197x0, InterfaceC1197x0 interfaceC1197x02, InterfaceC1197x0 interfaceC1197x03) {
        if (interfaceC1197x0 == null || interfaceC1197x02 == null) {
            return;
        }
        interfaceC1197x02.close();
    }

    /* renamed from: b */
    public static /* synthetic */ void m3658b(InterfaceC1197x0 interfaceC1197x0, InterfaceC1197x0 interfaceC1197x02, InterfaceC1197x0 interfaceC1197x03) {
        if (interfaceC1197x0 == null || interfaceC1197x02 == null) {
            return;
        }
        interfaceC1197x02.close();
    }

    /* renamed from: c */
    public static boolean m3659c(InterfaceC1197x0 interfaceC1197x0) {
        if (!m3668l(interfaceC1197x0)) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (m3660d(interfaceC1197x0) != Result.ERROR_CONVERSION) {
            return true;
        }
        AbstractC0967c1.m3808c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    /* renamed from: d */
    public static Result m3660d(InterfaceC1197x0 interfaceC1197x0) {
        int iMo3785r = interfaceC1197x0.mo3785r();
        int iMo3784q = interfaceC1197x0.mo3784q();
        int iMo3787g = interfaceC1197x0.mo3782N0()[0].mo3787g();
        int iMo3787g2 = interfaceC1197x0.mo3782N0()[1].mo3787g();
        int iMo3787g3 = interfaceC1197x0.mo3782N0()[2].mo3787g();
        int iMo3788h = interfaceC1197x0.mo3782N0()[0].mo3788h();
        int iMo3788h2 = interfaceC1197x0.mo3782N0()[1].mo3788h();
        return nativeShiftPixel(interfaceC1197x0.mo3782N0()[0].mo3786f(), iMo3787g, interfaceC1197x0.mo3782N0()[1].mo3786f(), iMo3787g2, interfaceC1197x0.mo3782N0()[2].mo3786f(), iMo3787g3, iMo3788h, iMo3788h2, iMo3785r, iMo3784q, iMo3788h, iMo3788h2, iMo3788h2) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS;
    }

    /* renamed from: e */
    public static InterfaceC1197x0 m3661e(InterfaceC1045j1 interfaceC1045j1, byte[] bArr) {
        AbstractC1614i.m7162a(interfaceC1045j1.mo3827c() == 256);
        AbstractC1614i.m7168g(bArr);
        Surface surface = interfaceC1045j1.getSurface();
        AbstractC1614i.m7168g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
        if (interfaceC1197x0Mo3826b == null) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return interfaceC1197x0Mo3826b;
    }

    /* renamed from: f */
    public static Bitmap m3662f(InterfaceC1197x0 interfaceC1197x0) {
        if (interfaceC1197x0.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int iMo3785r = interfaceC1197x0.mo3785r();
        int iMo3784q = interfaceC1197x0.mo3784q();
        int iMo3787g = interfaceC1197x0.mo3782N0()[0].mo3787g();
        int iMo3787g2 = interfaceC1197x0.mo3782N0()[1].mo3787g();
        int iMo3787g3 = interfaceC1197x0.mo3782N0()[2].mo3787g();
        int iMo3788h = interfaceC1197x0.mo3782N0()[0].mo3788h();
        int iMo3788h2 = interfaceC1197x0.mo3782N0()[1].mo3788h();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC1197x0.mo3782N0()[0].mo3786f(), iMo3787g, interfaceC1197x0.mo3782N0()[1].mo3786f(), iMo3787g2, interfaceC1197x0.mo3782N0()[2].mo3786f(), iMo3787g3, iMo3788h, iMo3788h2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), iMo3785r, iMo3784q) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    /* renamed from: g */
    public static InterfaceC1197x0 m3663g(final InterfaceC1197x0 interfaceC1197x0, InterfaceC1045j1 interfaceC1045j1, ByteBuffer byteBuffer, int i11, boolean z11) {
        if (!m3668l(interfaceC1197x0)) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m3667k(i11)) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (m3664h(interfaceC1197x0, interfaceC1045j1.getSurface(), byteBuffer, i11, z11) == Result.ERROR_CONVERSION) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            AbstractC0967c1.m3806a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f3371a)));
            f3371a++;
        }
        final InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
        if (interfaceC1197x0Mo3826b == null) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        C1183s1 c1183s1 = new C1183s1(interfaceC1197x0Mo3826b);
        c1183s1.m4727a(new AbstractC1199y.a() { // from class: androidx.camera.core.t0
            @Override // androidx.camera.core.AbstractC1199y.a
            /* renamed from: a */
            public final void mo3850a(InterfaceC1197x0 interfaceC1197x02) {
                ImageProcessingUtil.m3658b(interfaceC1197x0Mo3826b, interfaceC1197x0, interfaceC1197x02);
            }
        });
        return c1183s1;
    }

    /* renamed from: h */
    public static Result m3664h(InterfaceC1197x0 interfaceC1197x0, Surface surface, ByteBuffer byteBuffer, int i11, boolean z11) {
        int iMo3785r = interfaceC1197x0.mo3785r();
        int iMo3784q = interfaceC1197x0.mo3784q();
        int iMo3787g = interfaceC1197x0.mo3782N0()[0].mo3787g();
        int iMo3787g2 = interfaceC1197x0.mo3782N0()[1].mo3787g();
        int iMo3787g3 = interfaceC1197x0.mo3782N0()[2].mo3787g();
        int iMo3788h = interfaceC1197x0.mo3782N0()[0].mo3788h();
        int iMo3788h2 = interfaceC1197x0.mo3782N0()[1].mo3788h();
        return nativeConvertAndroid420ToABGR(interfaceC1197x0.mo3782N0()[0].mo3786f(), iMo3787g, interfaceC1197x0.mo3782N0()[1].mo3786f(), iMo3787g2, interfaceC1197x0.mo3782N0()[2].mo3786f(), iMo3787g3, iMo3788h, iMo3788h2, surface, byteBuffer, iMo3785r, iMo3784q, z11 ? iMo3788h : 0, z11 ? iMo3788h2 : 0, z11 ? iMo3788h2 : 0, i11) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS;
    }

    /* renamed from: i */
    public static void m3665i(Bitmap bitmap, ByteBuffer byteBuffer, int i11) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i11, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    /* renamed from: j */
    public static void m3666j(Bitmap bitmap, ByteBuffer byteBuffer, int i11) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i11, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    /* renamed from: k */
    public static boolean m3667k(int i11) {
        return i11 == 0 || i11 == 90 || i11 == 180 || i11 == 270;
    }

    /* renamed from: l */
    public static boolean m3668l(InterfaceC1197x0 interfaceC1197x0) {
        return interfaceC1197x0.getFormat() == 35 && interfaceC1197x0.mo3782N0().length == 3;
    }

    /* renamed from: m */
    public static InterfaceC1197x0 m3669m(final InterfaceC1197x0 interfaceC1197x0, InterfaceC1045j1 interfaceC1045j1, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11) {
        if (!m3668l(interfaceC1197x0)) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!m3667k(i11)) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        Result result = Result.ERROR_CONVERSION;
        if (((Build.VERSION.SDK_INT < 23 || i11 <= 0) ? result : m3670n(interfaceC1197x0, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i11)) == result) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
        if (interfaceC1197x0Mo3826b == null) {
            AbstractC0967c1.m3808c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        C1183s1 c1183s1 = new C1183s1(interfaceC1197x0Mo3826b);
        c1183s1.m4727a(new AbstractC1199y.a() { // from class: androidx.camera.core.u0
            @Override // androidx.camera.core.AbstractC1199y.a
            /* renamed from: a */
            public final void mo3850a(InterfaceC1197x0 interfaceC1197x02) {
                ImageProcessingUtil.m3657a(interfaceC1197x0Mo3826b, interfaceC1197x0, interfaceC1197x02);
            }
        });
        return c1183s1;
    }

    /* renamed from: n */
    public static Result m3670n(InterfaceC1197x0 interfaceC1197x0, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11) {
        int iMo3785r = interfaceC1197x0.mo3785r();
        int iMo3784q = interfaceC1197x0.mo3784q();
        int iMo3787g = interfaceC1197x0.mo3782N0()[0].mo3787g();
        int iMo3787g2 = interfaceC1197x0.mo3782N0()[1].mo3787g();
        int iMo3787g3 = interfaceC1197x0.mo3782N0()[2].mo3787g();
        int iMo3788h = interfaceC1197x0.mo3782N0()[1].mo3788h();
        Image imageM56568b = AbstractC17380a.m56568b(imageWriter);
        if (imageM56568b == null) {
            return Result.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(interfaceC1197x0.mo3782N0()[0].mo3786f(), iMo3787g, interfaceC1197x0.mo3782N0()[1].mo3786f(), iMo3787g2, interfaceC1197x0.mo3782N0()[2].mo3786f(), iMo3787g3, iMo3788h, imageM56568b.getPlanes()[0].getBuffer(), imageM56568b.getPlanes()[0].getRowStride(), imageM56568b.getPlanes()[0].getPixelStride(), imageM56568b.getPlanes()[1].getBuffer(), imageM56568b.getPlanes()[1].getRowStride(), imageM56568b.getPlanes()[1].getPixelStride(), imageM56568b.getPlanes()[2].getBuffer(), imageM56568b.getPlanes()[2].getRowStride(), imageM56568b.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iMo3785r, iMo3784q, i11) != 0) {
            return Result.ERROR_CONVERSION;
        }
        AbstractC17380a.m56570d(imageWriter, imageM56568b);
        return Result.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(@NonNull ByteBuffer byteBuffer, int i11, @NonNull ByteBuffer byteBuffer2, int i12, @NonNull ByteBuffer byteBuffer3, int i13, int i14, int i15, @Nullable Surface surface, @Nullable ByteBuffer byteBuffer4, int i16, int i17, int i18, int i19, int i21, int i22);

    private static native int nativeConvertAndroid420ToBitmap(@NonNull ByteBuffer byteBuffer, int i11, @NonNull ByteBuffer byteBuffer2, int i12, @NonNull ByteBuffer byteBuffer3, int i13, int i14, int i15, @NonNull Bitmap bitmap, int i16, int i17, int i18);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i11, int i12, int i13, int i14, boolean z11);

    private static native int nativeRotateYUV(@NonNull ByteBuffer byteBuffer, int i11, @NonNull ByteBuffer byteBuffer2, int i12, @NonNull ByteBuffer byteBuffer3, int i13, int i14, @NonNull ByteBuffer byteBuffer4, int i15, int i16, @NonNull ByteBuffer byteBuffer5, int i17, int i18, @NonNull ByteBuffer byteBuffer6, int i19, int i21, @NonNull ByteBuffer byteBuffer7, @NonNull ByteBuffer byteBuffer8, @NonNull ByteBuffer byteBuffer9, int i22, int i23, int i24);

    private static native int nativeShiftPixel(@NonNull ByteBuffer byteBuffer, int i11, @NonNull ByteBuffer byteBuffer2, int i12, @NonNull ByteBuffer byteBuffer3, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21);

    private static native int nativeWriteJpegToSurface(@NonNull byte[] bArr, @NonNull Surface surface);

    /* renamed from: o */
    public static boolean m3671o(Surface surface, byte[] bArr) {
        AbstractC1614i.m7168g(bArr);
        AbstractC1614i.m7168g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        AbstractC0967c1.m3808c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
