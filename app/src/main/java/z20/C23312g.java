package z20;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* renamed from: z20.g */
/* loaded from: classes5.dex */
public class C23312g extends AbstractC23309d {
    public C23312g(byte[] bArr, int i11) {
        super(bArr, i11);
    }

    /* renamed from: g */
    public static int[] m73758g(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        AbstractC23306a.m73739c(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        AbstractC23306a.m73740d(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    @Override // z20.AbstractC23309d
    /* renamed from: b */
    public int[] mo73747b(int[] iArr, int i11) {
        if (iArr.length != mo73750e() / 4) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        AbstractC23306a.m73739c(iArr2, m73758g(this.f69387a, iArr));
        iArr2[12] = i11;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // z20.AbstractC23309d
    /* renamed from: c */
    public /* bridge */ /* synthetic */ byte[] mo73748c(byte[] bArr, ByteBuffer byteBuffer) {
        return super.mo73748c(bArr, byteBuffer);
    }

    @Override // z20.AbstractC23309d
    /* renamed from: d */
    public /* bridge */ /* synthetic */ void mo73749d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        super.mo73749d(byteBuffer, bArr, bArr2);
    }

    @Override // z20.AbstractC23309d
    /* renamed from: e */
    public int mo73750e() {
        return 24;
    }
}
