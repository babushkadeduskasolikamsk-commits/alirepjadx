package p326j9;

import kotlin.KotlinVersion;
import kotlin.UByte;

/* renamed from: j9.e */
/* loaded from: classes4.dex */
public abstract class AbstractC17455e {
    /* renamed from: a */
    public static int m57029a(byte[] bArr) {
        if (bArr == null || bArr.length > 4) {
            return 0;
        }
        int length = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            length |= (bArr[i11] & UByte.MAX_VALUE) << (((bArr.length - i11) - 1) * 8);
        }
        return length;
    }

    /* renamed from: b */
    public static int m57030b(byte[] bArr, int i11, int i12) {
        if (bArr == null || i11 < 0 || i12 < 0 || bArr.length < i11 + i12) {
            return 0;
        }
        byte[] bArr2 = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr2[i13] = bArr[i11];
            i11++;
        }
        return m57029a(bArr2);
    }

    /* renamed from: c */
    public static byte[] m57031c(int i11) {
        return new byte[]{(byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE)};
    }

    /* renamed from: d */
    public static byte[] m57032d(int i11) {
        return new byte[]{(byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE), (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE)};
    }

    /* renamed from: e */
    public static byte[] m57033e(int i11) {
        return new byte[]{(byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE), (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE), (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE)};
    }

    /* renamed from: f */
    public static byte[] m57034f(int i11) {
        return new byte[]{(byte) ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE), (byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE), (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE), (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE)};
    }

    /* renamed from: g */
    public static byte[] m57035g(byte[] bArr, int i11, int i12) {
        int i13;
        if (bArr == null || i11 < 0 || i12 < 0 || bArr.length < (i13 = i11 + i12)) {
            return null;
        }
        byte[] bArr2 = new byte[i12];
        for (int i14 = i11; i14 < i13; i14++) {
            bArr2[i14 - i11] = bArr[i14];
        }
        return bArr2;
    }
}
