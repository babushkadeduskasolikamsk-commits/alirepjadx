package k30;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.KotlinVersion;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import x20.InterfaceC22878a;

/* renamed from: k30.b */
/* loaded from: classes5.dex */
public final class C17656b implements InterfaceC22878a {

    /* renamed from: e */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f52429e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;

    /* renamed from: f */
    public static final ThreadLocal f52430f = new a();

    /* renamed from: g */
    public static final ThreadLocal f52431g = new b();

    /* renamed from: a */
    public final byte[] f52432a;

    /* renamed from: b */
    public final byte[] f52433b;

    /* renamed from: c */
    public final SecretKeySpec f52434c;

    /* renamed from: d */
    public final int f52435d;

    /* renamed from: k30.b$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) C17663i.f52468e.m57556a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    /* renamed from: k30.b$b */
    public class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) C17663i.f52468e.m57556a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public C17656b(byte[] bArr, int i11) throws GeneralSecurityException {
        if (!f52429e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i11 != 12 && i11 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f52435d = i11;
        AbstractC17672r.m57578a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f52434c = secretKeySpec;
        Cipher cipher = (Cipher) f52430f.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM57533c = m57533c(cipher.doFinal(new byte[16]));
        this.f52432a = bArrM57533c;
        this.f52433b = m57533c(bArrM57533c);
    }

    /* renamed from: c */
    public static byte[] m57533c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i11 = 0;
        while (i11 < 15) {
            int i12 = i11 + 1;
            bArr2[i11] = (byte) (((bArr[i11] << 1) ^ ((bArr[i12] & UByte.MAX_VALUE) >>> 7)) & KotlinVersion.MAX_COMPONENT_VALUE);
            i11 = i12;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR) ^ (bArr[15] << 1));
        return bArr2;
    }

    /* renamed from: f */
    public static byte[] m57534f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
        }
        return bArr3;
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f52435d;
        if (length > 2147483631 - i11) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i11 + 16];
        byte[] bArrM57574c = AbstractC17670p.m57574c(i11);
        System.arraycopy(bArrM57574c, 0, bArr3, 0, this.f52435d);
        Cipher cipher = (Cipher) f52430f.get();
        cipher.init(1, this.f52434c);
        byte[] bArrM57535d = m57535d(cipher, 0, bArrM57574c, 0, bArrM57574c.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM57535d2 = m57535d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = (Cipher) f52431g.get();
        cipher2.init(1, this.f52434c, new IvParameterSpec(bArrM57535d));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f52435d);
        byte[] bArrM57535d3 = m57535d(cipher, 2, bArr3, this.f52435d, bArr.length);
        int length2 = bArr.length + this.f52435d;
        for (int i12 = 0; i12 < 16; i12++) {
            bArr3[length2 + i12] = (byte) ((bArrM57535d2[i12] ^ bArrM57535d[i12]) ^ bArrM57535d3[i12]);
        }
        return bArr3;
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = (bArr.length - this.f52435d) - 16;
        if (length < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = (Cipher) f52430f.get();
        cipher.init(1, this.f52434c);
        byte[] bArrM57535d = m57535d(cipher, 0, bArr, 0, this.f52435d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM57535d2 = m57535d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrM57535d3 = m57535d(cipher, 2, bArr, this.f52435d, length);
        int length2 = bArr.length - 16;
        byte b11 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            b11 = (byte) (b11 | (((bArr[length2 + i11] ^ bArrM57535d2[i11]) ^ bArrM57535d[i11]) ^ bArrM57535d3[i11]));
        }
        if (b11 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) f52431g.get();
        cipher2.init(1, this.f52434c, new IvParameterSpec(bArrM57535d));
        return cipher2.doFinal(bArr, this.f52435d, length);
    }

    /* renamed from: d */
    public final byte[] m57535d(Cipher cipher, int i11, byte[] bArr, int i12, int i13) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i11;
        if (i13 == 0) {
            return cipher.doFinal(m57534f(bArr2, this.f52432a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i14 = 0;
        while (i13 - i14 > 16) {
            for (int i15 = 0; i15 < 16; i15++) {
                bArrDoFinal[i15] = (byte) (bArrDoFinal[i15] ^ bArr[(i12 + i14) + i15]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i14 += 16;
        }
        return cipher.doFinal(m57534f(bArrDoFinal, m57536e(Arrays.copyOfRange(bArr, i14 + i12, i12 + i13))));
    }

    /* renamed from: e */
    public final byte[] m57536e(byte[] bArr) {
        if (bArr.length == 16) {
            return m57534f(bArr, this.f52432a);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f52433b, 16);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArrCopyOf[i11] = (byte) (bArrCopyOf[i11] ^ bArr[i11]);
        }
        bArrCopyOf[bArr.length] = (byte) (bArrCopyOf[bArr.length] ^ ByteCompanionObject.MIN_VALUE);
        return bArrCopyOf;
    }
}
