package q50;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import d00.AbstractC13910m;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;

/* renamed from: q50.a */
/* loaded from: classes5.dex */
public class C20368a {

    /* renamed from: a */
    public static final C20368a f59969a = new C20368a();

    /* renamed from: d */
    public static C20368a m65199d() {
        return f59969a;
    }

    /* renamed from: h */
    public static Bitmap m65200h(ByteBuffer byteBuffer, int i11, int i12, int i13) throws MlKitException, IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        byte[] bArrM65203k = m65203k(m65201i(byteBuffer, true).array(), i11, i12);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM65203k, 0, bArrM65203k.length);
        return m65202j(bitmapDecodeByteArray, i13, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    /* renamed from: i */
    public static ByteBuffer m65201i(ByteBuffer byteBuffer, boolean z11) {
        int i11;
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        int i12 = iLimit / 6;
        ByteBuffer byteBufferAllocate = z11 ? ByteBuffer.allocate(iLimit) : ByteBuffer.allocateDirect(iLimit);
        int i13 = 0;
        while (true) {
            i11 = i12 * 4;
            if (i13 >= i11) {
                break;
            }
            byteBufferAllocate.put(i13, byteBuffer.get(i13));
            i13++;
        }
        for (int i14 = 0; i14 < i12 + i12; i14++) {
            byteBufferAllocate.put(i11 + i14, byteBuffer.get(((i14 % 2) * i12) + i11 + (i14 / 2)));
        }
        return byteBufferAllocate;
    }

    /* renamed from: j */
    public static Bitmap m65202j(Bitmap bitmap, int i11, int i12, int i13) {
        if (i11 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i12, i13);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, i12, i13, matrix, true);
    }

    /* renamed from: k */
    public static byte[] m65203k(byte[] bArr, int i11, int i12) throws MlKitException, IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        YuvImage yuvImage = new YuvImage(bArr, 17, i11, i12, null);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, i11, i12), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (IOException e11) {
            throw new MlKitException("Image conversion error from NV21 format", 13, e11);
        }
    }

    /* renamed from: l */
    public static final void m65204l(Image.Plane plane, int i11, int i12, byte[] bArr, int i13, int i14) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int iLimit = ((buffer.limit() + plane.getRowStride()) - 1) / plane.getRowStride();
        if (iLimit == 0) {
            return;
        }
        int i15 = i11 / (i12 / iLimit);
        int rowStride = 0;
        for (int i16 = 0; i16 < iLimit; i16++) {
            int pixelStride = rowStride;
            for (int i17 = 0; i17 < i15; i17++) {
                bArr[i13] = buffer.get(pixelStride);
                i13 += i14;
                pixelStride += plane.getPixelStride();
            }
            rowStride += plane.getRowStride();
        }
    }

    /* renamed from: a */
    public byte[] m65205a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return byteBuffer.array();
        }
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return bArr;
    }

    /* renamed from: b */
    public Bitmap m65206b(Image image, int i11) {
        AbstractC13910m.m49325b(image.getFormat() == 256, "Only JPEG is supported now");
        Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length != 1) {
            throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
        }
        ByteBuffer buffer = planes[0].getBuffer();
        buffer.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[iRemaining];
        buffer.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
        return m65202j(bitmapDecodeByteArray, i11, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    /* renamed from: c */
    public Bitmap m65207c(InputImage inputImage) throws MlKitException {
        int iM44919d = inputImage.m44919d();
        if (iM44919d == -1) {
            return m65202j((Bitmap) AbstractC13910m.m49335l(inputImage.m44917b()), inputImage.m44922g(), inputImage.m44923h(), inputImage.m44920e());
        }
        if (iM44919d == 17) {
            return m65209f((ByteBuffer) AbstractC13910m.m49335l(inputImage.m44918c()), inputImage.m44923h(), inputImage.m44920e(), inputImage.m44922g());
        }
        if (iM44919d == 35) {
            return m65209f(m65210g((Image.Plane[]) AbstractC13910m.m49335l(inputImage.m44921f()), inputImage.m44923h(), inputImage.m44920e()), inputImage.m44923h(), inputImage.m44920e(), inputImage.m44922g());
        }
        if (iM44919d == 842094169) {
            return m65200h((ByteBuffer) AbstractC13910m.m49335l(inputImage.m44918c()), inputImage.m44923h(), inputImage.m44920e(), inputImage.m44922g());
        }
        throw new MlKitException("Unsupported image format", 13);
    }

    /* renamed from: e */
    public Bitmap m65208e(InputImage inputImage) {
        Bitmap bitmapM44917b = inputImage.m44917b();
        return bitmapM44917b != null ? m65202j(bitmapM44917b, inputImage.m44922g(), inputImage.m44923h(), inputImage.m44920e()) : m65207c(inputImage);
    }

    /* renamed from: f */
    public Bitmap m65209f(ByteBuffer byteBuffer, int i11, int i12, int i13) throws MlKitException, IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        byte[] bArrM65203k = m65203k(m65205a(byteBuffer), i11, i12);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM65203k, 0, bArrM65203k.length);
        return m65202j(bitmapDecodeByteArray, i13, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    /* renamed from: g */
    public ByteBuffer m65210g(Image.Plane[] planeArr, int i11, int i12) {
        int i13 = i11 * i12;
        int i14 = i13 / 4;
        byte[] bArr = new byte[i14 + i14 + i13];
        ByteBuffer buffer = planeArr[1].getBuffer();
        ByteBuffer buffer2 = planeArr[2].getBuffer();
        int iPosition = buffer2.position();
        int iLimit = buffer.limit();
        buffer2.position(iPosition + 1);
        buffer.limit(iLimit - 1);
        int i15 = (i13 + i13) / 4;
        boolean z11 = buffer2.remaining() == i15 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(iPosition);
        buffer.limit(iLimit);
        if (z11) {
            planeArr[0].getBuffer().get(bArr, 0, i13);
            ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i13, 1);
            buffer3.get(bArr, i13 + 1, i15 - 1);
        } else {
            m65204l(planeArr[0], i11, i12, bArr, 0, 1);
            m65204l(planeArr[1], i11, i12, bArr, i13 + 1, 2);
            m65204l(planeArr[2], i11, i12, bArr, i13, 2);
        }
        return ByteBuffer.wrap(bArr);
    }
}
