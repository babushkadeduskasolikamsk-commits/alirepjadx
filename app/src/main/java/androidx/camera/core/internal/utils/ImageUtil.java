package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.utils.C1109h;
import androidx.camera.core.impl.utils.ExifData;
import androidx.core.util.AbstractC1614i;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public abstract class ImageUtil {
    /* renamed from: a */
    public static Rect m4566a(Size size, Rational rational) {
        int i11;
        if (!m4573h(rational)) {
            AbstractC0967c1.m3817l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f11 = width;
        float f12 = height;
        float f13 = f11 / f12;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i12 = 0;
        if (rational.floatValue() > f13) {
            int iRound = Math.round((f11 / numerator) * denominator);
            i11 = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f12 / denominator) * numerator);
            i12 = (width - iRound2) / 2;
            width = iRound2;
            i11 = 0;
        }
        return new Rect(i12, i11, width + i12, height + i11);
    }

    /* renamed from: b */
    public static Bitmap m4567b(InterfaceC1197x0 interfaceC1197x0) {
        int format = interfaceC1197x0.getFormat();
        if (format == 1) {
            return m4569d(interfaceC1197x0);
        }
        if (format == 35) {
            return ImageProcessingUtil.m3662f(interfaceC1197x0);
        }
        if (format == 256 || format == 4101) {
            return m4568c(interfaceC1197x0);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1197x0.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    /* renamed from: c */
    public static Bitmap m4568c(InterfaceC1197x0 interfaceC1197x0) {
        byte[] bArrM4575j = m4575j(interfaceC1197x0);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM4575j, 0, bArrM4575j.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    /* renamed from: d */
    public static Bitmap m4569d(InterfaceC1197x0 interfaceC1197x0) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q(), Bitmap.Config.ARGB_8888);
        interfaceC1197x0.mo3782N0()[0].mo3786f().rewind();
        ImageProcessingUtil.m3666j(bitmapCreateBitmap, interfaceC1197x0.mo3782N0()[0].mo3786f(), interfaceC1197x0.mo3782N0()[0].mo3787g());
        return bitmapCreateBitmap;
    }

    /* renamed from: e */
    public static ByteBuffer m4570e(Bitmap bitmap) {
        AbstractC1614i.m7163b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.m3665i(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    /* renamed from: f */
    public static Rational m4571f(int i11, Rational rational) {
        return (i11 == 90 || i11 == 270) ? m4572g(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    /* renamed from: g */
    public static Rational m4572g(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    /* renamed from: h */
    public static boolean m4573h(Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) ? false : true;
    }

    /* renamed from: i */
    public static boolean m4574i(int i11) {
        return i11 == 256 || i11 == 4101;
    }

    /* renamed from: j */
    public static byte[] m4575j(InterfaceC1197x0 interfaceC1197x0) {
        if (!m4574i(interfaceC1197x0.getFormat())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1197x0.getFormat());
        }
        ByteBuffer byteBufferMo3786f = interfaceC1197x0.mo3782N0()[0].mo3786f();
        byte[] bArr = new byte[byteBufferMo3786f.capacity()];
        byteBufferMo3786f.rewind();
        byteBufferMo3786f.get(bArr);
        return bArr;
    }

    /* renamed from: k */
    public static Bitmap m4576k(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: l */
    public static byte[] m4577l(InterfaceC1197x0 interfaceC1197x0, Rect rect, int i11, int i12) throws CodecFailedException {
        if (interfaceC1197x0.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1197x0.getFormat());
        }
        YuvImage yuvImage = new YuvImage(m4578m(interfaceC1197x0), 17, interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C1109h c1109h = new C1109h(byteArrayOutputStream, ExifData.m4283b(interfaceC1197x0, i12));
        if (rect == null) {
            rect = new Rect(0, 0, interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q());
        }
        if (yuvImage.compressToJpeg(rect, i11, c1109h)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.FailureType.ENCODE_FAILED);
    }

    /* renamed from: m */
    public static byte[] m4578m(InterfaceC1197x0 interfaceC1197x0) {
        InterfaceC1197x0.a aVar = interfaceC1197x0.mo3782N0()[0];
        InterfaceC1197x0.a aVar2 = interfaceC1197x0.mo3782N0()[1];
        InterfaceC1197x0.a aVar3 = interfaceC1197x0.mo3782N0()[2];
        ByteBuffer byteBufferMo3786f = aVar.mo3786f();
        ByteBuffer byteBufferMo3786f2 = aVar2.mo3786f();
        ByteBuffer byteBufferMo3786f3 = aVar3.mo3786f();
        byteBufferMo3786f.rewind();
        byteBufferMo3786f2.rewind();
        byteBufferMo3786f3.rewind();
        int iRemaining = byteBufferMo3786f.remaining();
        byte[] bArr = new byte[((interfaceC1197x0.mo3785r() * interfaceC1197x0.mo3784q()) / 2) + iRemaining];
        int iMo3785r = 0;
        for (int i11 = 0; i11 < interfaceC1197x0.mo3784q(); i11++) {
            byteBufferMo3786f.get(bArr, iMo3785r, interfaceC1197x0.mo3785r());
            iMo3785r += interfaceC1197x0.mo3785r();
            byteBufferMo3786f.position(Math.min(iRemaining, (byteBufferMo3786f.position() - interfaceC1197x0.mo3785r()) + aVar.mo3787g()));
        }
        int iMo3784q = interfaceC1197x0.mo3784q() / 2;
        int iMo3785r2 = interfaceC1197x0.mo3785r() / 2;
        int iMo3787g = aVar3.mo3787g();
        int iMo3787g2 = aVar2.mo3787g();
        int iMo3788h = aVar3.mo3788h();
        int iMo3788h2 = aVar2.mo3788h();
        byte[] bArr2 = new byte[iMo3787g];
        byte[] bArr3 = new byte[iMo3787g2];
        for (int i12 = 0; i12 < iMo3784q; i12++) {
            byteBufferMo3786f3.get(bArr2, 0, Math.min(iMo3787g, byteBufferMo3786f3.remaining()));
            byteBufferMo3786f2.get(bArr3, 0, Math.min(iMo3787g2, byteBufferMo3786f2.remaining()));
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < iMo3785r2; i15++) {
                int i16 = iMo3785r + 1;
                bArr[iMo3785r] = bArr2[i13];
                iMo3785r += 2;
                bArr[i16] = bArr3[i14];
                i13 += iMo3788h;
                i14 += iMo3788h2;
            }
        }
        return bArr;
    }

    public static final class CodecFailedException extends Exception {
        private final FailureType mFailureType;

        public enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        public CodecFailedException(@NonNull String str) {
            super(str);
            this.mFailureType = FailureType.UNKNOWN;
        }

        @NonNull
        public FailureType getFailureType() {
            return this.mFailureType;
        }

        public CodecFailedException(@NonNull String str, @NonNull FailureType failureType) {
            super(str);
            this.mFailureType = failureType;
        }
    }
}
