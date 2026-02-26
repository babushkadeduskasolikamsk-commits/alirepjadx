package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.UByte;

/* loaded from: classes3.dex */
public final class IncorrectJpegMetadataQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Set f3976a = new HashSet(Arrays.asList("A24"));

    /* renamed from: f */
    public static boolean m4554f() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f3976a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    /* renamed from: h */
    public static boolean m4555h() {
        return m4554f();
    }

    /* renamed from: d */
    public final boolean m4556d(byte[] bArr) {
        byte b11;
        int i11 = 2;
        while (i11 + 4 <= bArr.length && (b11 = bArr[i11]) == -1) {
            if (b11 == -1 && bArr[i11 + 1] == -38) {
                return true;
            }
            i11 += (((bArr[i11 + 2] & UByte.MAX_VALUE) << 8) | (bArr[i11 + 3] & UByte.MAX_VALUE)) + 2;
        }
        return false;
    }

    /* renamed from: e */
    public final int m4557e(byte[] bArr) {
        int i11 = 2;
        while (true) {
            int i12 = i11 + 1;
            if (i12 > bArr.length) {
                return -1;
            }
            if (bArr[i11] == -1 && bArr[i12] == -40) {
                return i11;
            }
            i11 = i12;
        }
    }

    /* renamed from: g */
    public byte[] m4558g(InterfaceC1197x0 interfaceC1197x0) {
        int iM4557e = 0;
        ByteBuffer byteBufferMo3786f = interfaceC1197x0.mo3782N0()[0].mo3786f();
        byte[] bArr = new byte[byteBufferMo3786f.capacity()];
        byteBufferMo3786f.rewind();
        byteBufferMo3786f.get(bArr);
        return (m4556d(bArr) || (iM4557e = m4557e(bArr)) != -1) ? Arrays.copyOfRange(bArr, iM4557e, byteBufferMo3786f.limit()) : bArr;
    }
}
