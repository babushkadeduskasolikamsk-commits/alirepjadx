package bf0;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.cert.X509Certificate;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ru.aliexpress.payment.android_card_encryption.pojo.CardData;
import va0.AbstractC22453h;
import va0.C22471z;
import ze0.AbstractC23399b;
import ze0.InterfaceC23398a;

/* renamed from: bf0.a */
/* loaded from: classes6.dex */
public final class C3378a implements InterfaceC23398a {

    /* renamed from: c */
    public static final a f11913c = new a(null);

    /* renamed from: d */
    public static final Regex f11914d = new Regex("(?s).*-----BEGIN PUBLIC KEY-----\\n(.*)-----END PUBLIC KEY-----.*");

    /* renamed from: e */
    public static final Regex f11915e = new Regex("(?s).*-----BEGIN CERTIFICATE-----\\n(.*)-----END CERTIFICATE-----.*");

    /* renamed from: a */
    public final String f11916a;

    /* renamed from: b */
    public final String f11917b;

    /* renamed from: bf0.a$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C3378a m15199a(String cert, String fingerprint) {
            Intrinsics.checkNotNullParameter(cert, "cert");
            Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
            return new C3378a(cert, fingerprint, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C3378a(String str, String str2) {
        this.f11916a = str;
        this.f11917b = str2;
    }

    /* renamed from: d */
    private final String m15190d(CardData cardData) {
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "$PAN", cardData.getNumber());
        AbstractC22453h.m71697c(c22471z, "MM", cardData.getExpMonth());
        AbstractC22453h.m71697c(c22471z, "YYYY", cardData.getExpYear());
        String cvv = cardData.getCvv();
        if (StringsKt.isBlank(cvv)) {
            cvv = null;
        }
        AbstractC22453h.m71697c(c22471z, "$CVC", cvv);
        String cardHolder = cardData.getCardHolder();
        AbstractC22453h.m71697c(c22471z, "TEXT", StringsKt.isBlank(cardHolder) ? null : cardHolder);
        return c22471z.m71745a().toString();
    }

    /* renamed from: i */
    public static /* synthetic */ PublicKey m15191i(C3378a c3378a, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c3378a.m15196h(str, z11);
    }

    @Override // ze0.InterfaceC23398a
    /* renamed from: a */
    public String mo678a(CardData cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        return mo679b(m15190d(cardData));
    }

    @Override // ze0.InterfaceC23398a
    /* renamed from: b */
    public String mo679b(String message) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, ShortBufferException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(message, "message");
        PublicKey publicKeyM15191i = m15191i(this, this.f11916a, false, 2, null);
        SecretKeySpec secretKeySpecM15194f = m15194f();
        IvParameterSpec ivParameterSpecM15193e = m15193e();
        byte[] encoded = secretKeySpecM15194f.getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "secretKey.encoded");
        Charset charset = Charsets.ISO_8859_1;
        String str = new String(encoded, charset);
        byte[] iv2 = ivParameterSpecM15193e.getIV();
        Intrinsics.checkNotNullExpressionValue(iv2, "initializationVector.iv");
        byte[] bytes = (str + ':' + new String(iv2, charset)).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strM15198k = m15198k(bytes, publicKeyM15191i);
        Charset charset2 = Charsets.UTF_8;
        byte[] bytes2 = message.getBytes(charset2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        String strM15192c = m15192c(bytes2, secretKeySpecM15194f, ivParameterSpecM15193e);
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "aes_token", strM15198k);
        AbstractC22453h.m71697c(c22471z, "card_data", strM15192c);
        AbstractC22453h.m71697c(c22471z, "fingerprint", this.f11917b);
        byte[] bytes3 = c22471z.m71745a().toString().getBytes(charset2);
        Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes3, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(result.to…eArray(), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    /* renamed from: c */
    public final String m15192c(byte[] bArr, SecretKeySpec secretKeySpec, IvParameterSpec ivParameterSpec) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        int length = bArr.length;
        int length2 = secretKeySpec.getEncoded().length;
        byte[] bytes = StringsKt.repeat(" ", length2 - (length % length2)).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrPlus = ArraysKt.plus(bArr, bytes);
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArr2 = new byte[cipher.getOutputSize(bArrPlus.length)];
        cipher.doFinal(bArr2, cipher.update(bArrPlus, 0, bArrPlus.length, bArr2, 0));
        String strEncodeToString = Base64.encodeToString(bArr2, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(cipherText, Base64.NO_WRAP)");
        return strEncodeToString;
    }

    /* renamed from: e */
    public final IvParameterSpec m15193e() {
        return new IvParameterSpec(AbstractC23399b.m74061a(16));
    }

    /* renamed from: f */
    public final SecretKeySpec m15194f() {
        return new SecretKeySpec(AbstractC23399b.m74061a(32), "AES");
    }

    /* renamed from: g */
    public final PublicKey m15195g(String str) {
        PublicKey publicKey = X509Certificate.getInstance(Base64.decode(f11915e.replace(str, "$1"), 2)).getPublicKey();
        Intrinsics.checkNotNullExpressionValue(publicKey, "certificate.publicKey");
        return publicKey;
    }

    /* renamed from: h */
    public final PublicKey m15196h(String str, boolean z11) {
        if (f11914d.matches(str)) {
            return m15197j(str);
        }
        if (f11915e.matches(str)) {
            return m15195g(str);
        }
        if (z11) {
            throw new IllegalStateException("Wrong raw public key/certificate");
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(rawKey, Base64.NO_WRAP)");
        return m15196h(new String(bArrDecode, Charsets.UTF_8), true);
    }

    /* renamed from: j */
    public final PublicKey m15197j(String str) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(f11914d.replace(str, "$1"), 2)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "getInstance(PUB_KEY_ALGO…).generatePublic(keySpec)");
        return publicKeyGeneratePublic;
    }

    /* renamed from: k */
    public final String m15198k(byte[] bArr, PublicKey publicKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, ShortBufferException {
        Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPwithSHA-1andMGF1Padding");
        cipher.init(1, publicKey);
        byte[] bArr2 = new byte[cipher.getOutputSize(bArr.length)];
        cipher.doFinal(bArr2, cipher.update(bArr, 0, bArr.length, bArr2, 0));
        String strEncodeToString = Base64.encodeToString(bArr2, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(cipherText, Base64.NO_WRAP)");
        return strEncodeToString;
    }

    public /* synthetic */ C3378a(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }
}
