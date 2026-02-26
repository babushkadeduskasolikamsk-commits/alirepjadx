package k30;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: k30.a */
/* loaded from: classes5.dex */
public final class C17655a implements InterfaceC17666l {

    /* renamed from: d */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f52424d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: e */
    public static final ThreadLocal f52425e = new a();

    /* renamed from: a */
    public final SecretKeySpec f52426a;

    /* renamed from: b */
    public final int f52427b;

    /* renamed from: c */
    public final int f52428c;

    /* renamed from: k30.a$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) C17663i.f52468e.m57556a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public C17655a(byte[] bArr, int i11) throws GeneralSecurityException {
        if (!f52424d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC17672r.m57578a(bArr.length);
        this.f52426a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f52425e.get()).getBlockSize();
        this.f52428c = blockSize;
        if (i11 < 12 || i11 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f52427b = i11;
    }

    @Override // k30.InterfaceC17666l
    /* renamed from: a */
    public byte[] mo57530a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f52427b;
        if (length < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        int length2 = bArr.length;
        int i12 = this.f52427b;
        byte[] bArr3 = new byte[length2 - i12];
        m57531b(bArr, i12, bArr.length - i12, bArr3, 0, bArr2, false);
        return bArr3;
    }

    /* renamed from: b */
    public final void m57531b(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, byte[] bArr3, boolean z11) throws GeneralSecurityException {
        Cipher cipher = (Cipher) f52425e.get();
        byte[] bArr4 = new byte[this.f52428c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f52427b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z11) {
            cipher.init(1, this.f52426a, ivParameterSpec);
        } else {
            cipher.init(2, this.f52426a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i11, i12, bArr2, i13) != i12) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // k30.InterfaceC17666l
    public byte[] encrypt(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f52427b;
        if (length > Integer.MAX_VALUE - i11) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f52427b));
        }
        byte[] bArr2 = new byte[bArr.length + i11];
        byte[] bArrM57574c = AbstractC17670p.m57574c(i11);
        System.arraycopy(bArrM57574c, 0, bArr2, 0, this.f52427b);
        m57531b(bArr, 0, bArr.length, bArr2, this.f52427b, bArrM57574c, true);
        return bArr2;
    }
}
