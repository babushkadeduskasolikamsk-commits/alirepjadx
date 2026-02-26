package k30;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import g30.AbstractC14716a;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.ByteCompanionObject;
import x20.InterfaceC22881d;

/* renamed from: k30.d */
/* loaded from: classes.dex */
public final class C17658d implements InterfaceC22881d {

    /* renamed from: c */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f52438c = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* renamed from: d */
    public static final Collection f52439d = Arrays.asList(64);

    /* renamed from: e */
    public static final byte[] f52440e = new byte[16];

    /* renamed from: f */
    public static final byte[] f52441f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a */
    public final C17667m f52442a;

    /* renamed from: b */
    public final byte[] f52443b;

    public C17658d(byte[] bArr) throws GeneralSecurityException {
        if (!f52438c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f52439d.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f52443b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f52442a = new C17667m(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // x20.InterfaceC22881d
    /* renamed from: a */
    public byte[] mo15681a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) C17663i.f52468e.m57556a("AES/CTR/NoPadding");
        byte[] bArrM57539c = m57539c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrM57539c.clone();
        bArr3[8] = (byte) (bArr3[8] & ByteCompanionObject.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & ByteCompanionObject.MAX_VALUE);
        cipher.init(1, new SecretKeySpec(this.f52443b, "AES"), new IvParameterSpec(bArr3));
        return AbstractC17660f.m57549a(bArrM57539c, cipher.doFinal(bArr));
    }

    @Override // x20.InterfaceC22881d
    /* renamed from: b */
    public byte[] mo15682b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) C17663i.f52468e.m57556a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & ByteCompanionObject.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & ByteCompanionObject.MAX_VALUE);
        cipher.init(2, new SecretKeySpec(this.f52443b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && AbstractC17671q.m57577b()) {
            bArrDoFinal = new byte[0];
        }
        if (AbstractC17660f.m57550b(bArrCopyOfRange, m57539c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    /* renamed from: c */
    public final byte[] m57539c(byte[]... bArr) throws GeneralSecurityException {
        if (bArr.length == 0) {
            return this.f52442a.mo53271a(f52441f, 16);
        }
        byte[] bArrMo53271a = this.f52442a.mo53271a(f52440e, 16);
        for (int i11 = 0; i11 < bArr.length - 1; i11++) {
            byte[] bArr2 = bArr[i11];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrMo53271a = AbstractC17660f.m57553e(AbstractC14716a.m51830b(bArrMo53271a), this.f52442a.mo53271a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.f52442a.mo53271a(bArr3.length >= 16 ? AbstractC17660f.m57554f(bArr3, bArrMo53271a) : AbstractC17660f.m57553e(AbstractC14716a.m51829a(bArr3), AbstractC14716a.m51830b(bArrMo53271a)), 16);
    }
}
