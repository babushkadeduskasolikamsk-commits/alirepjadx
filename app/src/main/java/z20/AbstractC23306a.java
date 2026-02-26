package z20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/* renamed from: z20.a */
/* loaded from: classes5.dex */
public abstract class AbstractC23306a {

    /* renamed from: a */
    public static final int[] f69382a = m73741e(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* renamed from: a */
    public static void m73737a(int[] iArr, int i11, int i12, int i13, int i14) {
        int i15 = iArr[i11] + iArr[i12];
        iArr[i11] = i15;
        int iM73738b = m73738b(i15 ^ iArr[i14], 16);
        iArr[i14] = iM73738b;
        int i16 = iArr[i13] + iM73738b;
        iArr[i13] = i16;
        int iM73738b2 = m73738b(iArr[i12] ^ i16, 12);
        iArr[i12] = iM73738b2;
        int i17 = iArr[i11] + iM73738b2;
        iArr[i11] = i17;
        int iM73738b3 = m73738b(iArr[i14] ^ i17, 8);
        iArr[i14] = iM73738b3;
        int i18 = iArr[i13] + iM73738b3;
        iArr[i13] = i18;
        iArr[i12] = m73738b(iArr[i12] ^ i18, 7);
    }

    /* renamed from: b */
    public static int m73738b(int i11, int i12) {
        return (i11 >>> (-i12)) | (i11 << i12);
    }

    /* renamed from: c */
    public static void m73739c(int[] iArr, int[] iArr2) {
        int[] iArr3 = f69382a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* renamed from: d */
    public static void m73740d(int[] iArr) {
        for (int i11 = 0; i11 < 10; i11++) {
            m73737a(iArr, 0, 4, 8, 12);
            m73737a(iArr, 1, 5, 9, 13);
            m73737a(iArr, 2, 6, 10, 14);
            m73737a(iArr, 3, 7, 11, 15);
            m73737a(iArr, 0, 5, 10, 15);
            m73737a(iArr, 1, 6, 11, 12);
            m73737a(iArr, 2, 7, 8, 13);
            m73737a(iArr, 3, 4, 9, 14);
        }
    }

    /* renamed from: e */
    public static int[] m73741e(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }
}
