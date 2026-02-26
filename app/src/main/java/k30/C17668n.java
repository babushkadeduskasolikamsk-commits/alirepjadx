package k30;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import i30.InterfaceC15302a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* renamed from: k30.n */
/* loaded from: classes5.dex */
public final class C17668n implements InterfaceC15302a {

    /* renamed from: e */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f52480e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: a */
    public final ThreadLocal f52481a;

    /* renamed from: b */
    public final String f52482b;

    /* renamed from: c */
    public final Key f52483c;

    /* renamed from: d */
    public final int f52484d;

    /* renamed from: k30.n$a */
    public class a extends ThreadLocal {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() throws InvalidKeyException {
            try {
                Mac mac = (Mac) C17663i.f52469f.m57556a(C17668n.this.f52482b);
                mac.init(C17668n.this.f52483c);
                return mac;
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public C17668n(String str, Key key) throws GeneralSecurityException {
        a aVar = new a();
        this.f52481a = aVar;
        if (!f52480e.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f52482b = str;
        this.f52483c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.f52484d = 20;
                break;
            case "HMACSHA224":
                this.f52484d = 28;
                break;
            case "HMACSHA256":
                this.f52484d = 32;
                break;
            case "HMACSHA384":
                this.f52484d = 48;
                break;
            case "HMACSHA512":
                this.f52484d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + str);
        }
        aVar.get();
    }

    @Override // i30.InterfaceC15302a
    /* renamed from: a */
    public byte[] mo53271a(byte[] bArr, int i11) throws IllegalStateException, InvalidAlgorithmParameterException {
        if (i11 > this.f52484d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) this.f52481a.get()).update(bArr);
        return Arrays.copyOf(((Mac) this.f52481a.get()).doFinal(), i11);
    }
}
