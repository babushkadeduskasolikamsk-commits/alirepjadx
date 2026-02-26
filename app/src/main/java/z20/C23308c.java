package z20;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* renamed from: z20.c */
/* loaded from: classes5.dex */
public class C23308c extends AbstractC23309d {
    public C23308c(byte[] bArr, int i11) {
        super(bArr, i11);
    }

    @Override // z20.AbstractC23309d
    /* renamed from: b */
    public int[] mo73747b(int[] iArr, int i11) {
        if (iArr.length != mo73750e() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        AbstractC23306a.m73739c(iArr2, this.f69387a);
        iArr2[12] = i11;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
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
        return 12;
    }
}
