package z20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import k30.AbstractC17660f;

/* renamed from: z20.d */
/* loaded from: classes5.dex */
public abstract class AbstractC23309d {

    /* renamed from: a */
    public int[] f69387a;

    /* renamed from: b */
    public final int f69388b;

    public AbstractC23309d(byte[] bArr, int i11) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f69387a = AbstractC23306a.m73741e(bArr);
        this.f69388b = i11;
    }

    /* renamed from: a */
    public ByteBuffer m73751a(byte[] bArr, int i11) {
        int[] iArrMo73747b = mo73747b(AbstractC23306a.m73741e(bArr), i11);
        int[] iArr = (int[]) iArrMo73747b.clone();
        AbstractC23306a.m73740d(iArr);
        for (int i12 = 0; i12 < iArrMo73747b.length; i12++) {
            iArrMo73747b[i12] = iArrMo73747b[i12] + iArr[i12];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo73747b, 0, 16);
        return byteBufferOrder;
    }

    /* renamed from: b */
    public abstract int[] mo73747b(int[] iArr, int i11);

    /* renamed from: c */
    public byte[] mo73748c(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m73752f(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* renamed from: d */
    public void mo73749d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        m73752f(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
    }

    /* renamed from: e */
    public abstract int mo73750e();

    /* renamed from: f */
    public final void m73752f(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != mo73750e()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + mo73750e());
        }
        int iRemaining = byteBuffer2.remaining();
        int i11 = iRemaining / 64;
        int i12 = i11 + 1;
        for (int i13 = 0; i13 < i12; i13++) {
            ByteBuffer byteBufferM73751a = m73751a(bArr, this.f69388b + i13);
            if (i13 == i11) {
                AbstractC17660f.m57551c(byteBuffer, byteBuffer2, byteBufferM73751a, iRemaining % 64);
            } else {
                AbstractC17660f.m57551c(byteBuffer, byteBuffer2, byteBufferM73751a, 64);
            }
        }
    }
}
