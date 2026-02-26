package a30;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k30.AbstractC17670p;
import k30.AbstractC17671q;
import k30.AbstractC17672r;
import k30.C17663i;
import x20.InterfaceC22878a;

/* renamed from: a30.a */
/* loaded from: classes5.dex */
public final class C0107a implements InterfaceC22878a {

    /* renamed from: b */
    public static final ThreadLocal f206b = new a();

    /* renamed from: a */
    public final SecretKey f207a;

    /* renamed from: a30.a$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) C17663i.f52468e.m57556a("AES/GCM-SIV/NoPadding");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public C0107a(byte[] bArr) throws InvalidAlgorithmParameterException {
        AbstractC17672r.m57578a(bArr.length);
        this.f207a = new SecretKeySpec(bArr, "AES");
    }

    /* renamed from: c */
    public static AlgorithmParameterSpec m375c(byte[] bArr) {
        return m376d(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    public static AlgorithmParameterSpec m376d(byte[] bArr, int i11, int i12) throws GeneralSecurityException, ClassNotFoundException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, i11, i12);
        } catch (ClassNotFoundException unused) {
            if (AbstractC17671q.m57577b()) {
                return new IvParameterSpec(bArr, i11, i12);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM57574c = AbstractC17670p.m57574c(12);
        System.arraycopy(bArrM57574c, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecM375c = m375c(bArrM57574c);
        ThreadLocal threadLocal = f206b;
        ((Cipher) threadLocal.get()).init(1, this.f207a, algorithmParameterSpecM375c);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) threadLocal.get()).updateAAD(bArr2);
        }
        int iDoFinal = ((Cipher) threadLocal.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException, ClassNotFoundException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM376d = m376d(bArr, 0, 12);
        ThreadLocal threadLocal = f206b;
        ((Cipher) threadLocal.get()).init(2, this.f207a, algorithmParameterSpecM376d);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) threadLocal.get()).updateAAD(bArr2);
        }
        return ((Cipher) threadLocal.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
