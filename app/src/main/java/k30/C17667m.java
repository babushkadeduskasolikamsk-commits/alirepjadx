package k30;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import g30.AbstractC14716a;
import i30.InterfaceC15302a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: k30.m */
/* loaded from: classes.dex */
public final class C17667m implements InterfaceC15302a {

    /* renamed from: d */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f52476d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* renamed from: a */
    public final SecretKey f52477a;

    /* renamed from: b */
    public byte[] f52478b;

    /* renamed from: c */
    public byte[] f52479c;

    public C17667m(byte[] bArr) throws GeneralSecurityException {
        AbstractC17672r.m57578a(bArr.length);
        this.f52477a = new SecretKeySpec(bArr, "AES");
        m57568b();
    }

    /* renamed from: c */
    public static Cipher m57567c() throws GeneralSecurityException {
        if (f52476d.isCompatible()) {
            return (Cipher) C17663i.f52468e.m57556a("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // i30.InterfaceC15302a
    /* renamed from: a */
    public byte[] mo53271a(byte[] bArr, int i11) throws GeneralSecurityException {
        if (i11 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherM57567c = m57567c();
        cipherM57567c.init(1, this.f52477a);
        int iMax = Math.max(1, (int) Math.ceil(bArr.length / 16.0d));
        byte[] bArrM57552d = iMax * 16 == bArr.length ? AbstractC17660f.m57552d(bArr, (iMax - 1) * 16, this.f52478b, 0, 16) : AbstractC17660f.m57553e(AbstractC14716a.m51829a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.f52479c);
        byte[] bArrDoFinal = new byte[16];
        for (int i12 = 0; i12 < iMax - 1; i12++) {
            bArrDoFinal = cipherM57567c.doFinal(AbstractC17660f.m57552d(bArrDoFinal, 0, bArr, i12 * 16, 16));
        }
        return Arrays.copyOf(cipherM57567c.doFinal(AbstractC17660f.m57553e(bArrM57552d, bArrDoFinal)), i11);
    }

    /* renamed from: b */
    public final void m57568b() throws GeneralSecurityException {
        Cipher cipherM57567c = m57567c();
        cipherM57567c.init(1, this.f52477a);
        byte[] bArrM51830b = AbstractC14716a.m51830b(cipherM57567c.doFinal(new byte[16]));
        this.f52478b = bArrM51830b;
        this.f52479c = AbstractC14716a.m51830b(bArrM51830b);
    }
}
