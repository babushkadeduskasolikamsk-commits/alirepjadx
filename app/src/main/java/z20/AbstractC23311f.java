package z20;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;

/* renamed from: z20.f */
/* loaded from: classes5.dex */
public abstract class AbstractC23311f {

    /* renamed from: c */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f69389c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* renamed from: a */
    public final AbstractC23309d f69390a;

    /* renamed from: b */
    public final AbstractC23309d f69391b;

    public AbstractC23311f(byte[] bArr) throws GeneralSecurityException {
        if (!f69389c.isCompatible()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f69390a = mo73755e(bArr, 1);
        this.f69391b = mo73755e(bArr, 0);
    }

    /* renamed from: d */
    public static byte[] m73756d(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i11 = iRemaining % 16;
        int i12 = (i11 == 0 ? iRemaining : (iRemaining + 16) - i11) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i12 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i12);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* renamed from: a */
    public byte[] mo73753a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            AbstractC23314i.m73764f(m73757c(bArr), m73756d(bArr2, byteBuffer), bArr3);
            byteBuffer.position(iPosition);
            return this.f69390a.mo73748c(bArr, byteBuffer);
        } catch (GeneralSecurityException e11) {
            throw new AEADBadTagException(e11.toString());
        }
    }

    /* renamed from: b */
    public void mo73754b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        this.f69390a.mo73749d(byteBuffer, bArr, bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArrM73759a = AbstractC23314i.m73759a(m73757c(bArr), m73756d(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrM73759a);
    }

    /* renamed from: c */
    public final byte[] m73757c(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.f69391b.m73751a(bArr, 0).get(bArr2);
        return bArr2;
    }

    /* renamed from: e */
    public abstract AbstractC23309d mo73755e(byte[] bArr, int i11);
}
