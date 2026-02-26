package z20;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k30.AbstractC17671q;
import k30.AbstractC17672r;
import k30.C17663i;

/* renamed from: z20.b */
/* loaded from: classes.dex */
public final class C23307b {

    /* renamed from: c */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f69383c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: d */
    public static final ThreadLocal f69384d = new a();

    /* renamed from: a */
    public final SecretKey f69385a;

    /* renamed from: b */
    public final boolean f69386b;

    /* renamed from: z20.b$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) C17663i.f52468e.m57556a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public C23307b(byte[] bArr, boolean z11) throws GeneralSecurityException {
        if (!f69383c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC17672r.m57578a(bArr.length);
        this.f69385a = new SecretKeySpec(bArr, "AES");
        this.f69386b = z11;
    }

    /* renamed from: c */
    public static AlgorithmParameterSpec m73742c(byte[] bArr) {
        return m73743d(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    public static AlgorithmParameterSpec m73743d(byte[] bArr, int i11, int i12) {
        return (!AbstractC17671q.m57577b() || AbstractC17671q.m57576a() > 19) ? new GCMParameterSpec(128, bArr, i11, i12) : new IvParameterSpec(bArr, i11, i12);
    }

    /* renamed from: a */
    public byte[] m73744a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        boolean z11 = this.f69386b;
        if (bArr2.length < (z11 ? 28 : 16)) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (z11 && !ByteBuffer.wrap(bArr).equals(ByteBuffer.wrap(bArr2, 0, 12))) {
            throw new GeneralSecurityException("iv does not match prepended iv");
        }
        AlgorithmParameterSpec algorithmParameterSpecM73742c = m73742c(bArr);
        ThreadLocal threadLocal = f69384d;
        ((Cipher) threadLocal.get()).init(2, this.f69385a, algorithmParameterSpecM73742c);
        if (bArr3 != null && bArr3.length != 0) {
            ((Cipher) threadLocal.get()).updateAAD(bArr3);
        }
        boolean z12 = this.f69386b;
        return ((Cipher) threadLocal.get()).doFinal(bArr2, z12 ? 12 : 0, z12 ? bArr2.length - 12 : bArr2.length);
    }

    /* renamed from: b */
    public byte[] m73745b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr2.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        boolean z11 = this.f69386b;
        byte[] bArr4 = new byte[z11 ? bArr2.length + 28 : bArr2.length + 16];
        if (z11) {
            System.arraycopy(bArr, 0, bArr4, 0, 12);
        }
        AlgorithmParameterSpec algorithmParameterSpecM73742c = m73742c(bArr);
        ThreadLocal threadLocal = f69384d;
        ((Cipher) threadLocal.get()).init(1, this.f69385a, algorithmParameterSpecM73742c);
        if (bArr3 != null && bArr3.length != 0) {
            ((Cipher) threadLocal.get()).updateAAD(bArr3);
        }
        int iDoFinal = ((Cipher) threadLocal.get()).doFinal(bArr2, 0, bArr2.length, bArr4, this.f69386b ? 12 : 0);
        if (iDoFinal == bArr2.length + 16) {
            return bArr4;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr2.length)));
    }
}
