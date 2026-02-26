package g30;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: g30.a */
/* loaded from: classes.dex */
public abstract class AbstractC14716a {
    /* renamed from: a */
    public static byte[] m51829a(byte[] bArr) {
        if (bArr.length >= 16) {
            throw new IllegalArgumentException("x must be smaller than a block.");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
        bArrCopyOf[bArr.length] = ByteCompanionObject.MIN_VALUE;
        return bArrCopyOf;
    }

    /* renamed from: b */
    public static byte[] m51830b(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i11 = 0; i11 < 16; i11++) {
            byte b11 = (byte) ((bArr[i11] << 1) & 254);
            bArr2[i11] = b11;
            if (i11 < 15) {
                bArr2[i11] = (byte) (((byte) ((bArr[i11 + 1] >> 7) & 1)) | b11);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR)) ^ bArr2[15]);
        return bArr2;
    }
}
