package p379l1;

import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import kotlin.UByte;
import p351k1.AbstractC17630b;

/* renamed from: l1.c */
/* loaded from: classes3.dex */
public class C18830c {

    /* renamed from: a */
    public final LargeJpegImageQuirk f54909a = (LargeJpegImageQuirk) AbstractC17630b.m57508b(LargeJpegImageQuirk.class);

    /* renamed from: a */
    public static int m60528a(byte[] bArr) {
        byte b11;
        int i11 = 2;
        while (i11 + 4 <= bArr.length && (b11 = bArr[i11]) == -1) {
            int i12 = i11 + 2;
            int i13 = ((bArr[i12] & UByte.MAX_VALUE) << 8) | (bArr[i11 + 3] & UByte.MAX_VALUE);
            if (b11 == -1 && bArr[i11 + 1] == -38) {
                while (true) {
                    int i14 = i12 + 2;
                    if (i14 > bArr.length) {
                        return -1;
                    }
                    if (bArr[i12] == -1 && bArr[i12 + 1] == -39) {
                        return i14;
                    }
                    i12++;
                }
            } else {
                i11 += i13 + 2;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m60529b(byte[] bArr) {
        LargeJpegImageQuirk largeJpegImageQuirk = this.f54909a;
        if (largeJpegImageQuirk == null || !largeJpegImageQuirk.m4563h(bArr)) {
            return bArr.length;
        }
        int iM60528a = m60528a(bArr);
        return iM60528a != -1 ? iM60528a : bArr.length;
    }
}
