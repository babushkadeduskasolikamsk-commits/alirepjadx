package cf0;

import android.util.Base64;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ru.aliexpress.payment.android_card_encryption.mmrEC.pojo.ContextInfo;
import ru.aliexpress.payment.android_card_encryption.pojo.CardData;
import va0.AbstractC22453h;
import va0.C22471z;
import ze0.AbstractC23399b;
import ze0.InterfaceC23398a;

/* renamed from: cf0.d */
/* loaded from: classes6.dex */
public final class C3681d implements InterfaceC23398a {

    /* renamed from: e */
    public static final a f12551e = new a(null);

    /* renamed from: a */
    public final String f12552a;

    /* renamed from: b */
    public final String f12553b;

    /* renamed from: c */
    public final C3678a f12554c;

    /* renamed from: d */
    public final String f12555d;

    /* renamed from: cf0.d$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C3681d m15918a(String alias, String rawECKey, ContextInfo contextInfo) {
            Intrinsics.checkNotNullParameter(alias, "alias");
            Intrinsics.checkNotNullParameter(rawECKey, "rawECKey");
            Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
            return new C3681d(alias, rawECKey, new C3678a(new C3679b()), "ENGM::" + contextInfo.getPuid() + Section.SPLIT + contextInfo.getUserId(), null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C3681d(String str, String str2, C3678a c3678a, String str3) {
        this.f12552a = str;
        this.f12553b = str2;
        this.f12554c = c3678a;
        this.f12555d = str3;
    }

    /* renamed from: c */
    private final String m15912c(CardData cardData) {
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "pan", cardData.getNumber());
        AbstractC22453h.m71697c(c22471z, "exp_date", cardData.getExpMonth() + '.' + cardData.getExpYear());
        AbstractC22453h.m71697c(c22471z, "cvv", cardData.getCvv());
        AbstractC22453h.m71697c(c22471z, "cardholder", cardData.getCardHolder());
        return c22471z.m71745a().toString();
    }

    @Override // ze0.InterfaceC23398a
    /* renamed from: a */
    public String mo678a(CardData cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        return mo679b(m15912c(cardData));
    }

    @Override // ze0.InterfaceC23398a
    /* renamed from: b */
    public String mo679b(String message) throws IllegalStateException, BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        Intrinsics.checkNotNullParameter(message, "message");
        PublicKey publicKeyM15915f = m15915f(this.f12553b);
        KeyPair keyPairM15916g = m15916g();
        byte[] hkdfSalt = MessageDigest.getInstance("SHA-256").digest(AbstractC23399b.m74061a(32));
        PrivateKey privateKey = keyPairM15916g.getPrivate();
        Intrinsics.checkNotNullExpressionValue(privateKey, "nativePair.private");
        String str = this.f12555d;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        Intrinsics.checkNotNullExpressionValue(hkdfSalt, "hkdfSalt");
        SecretKey secretKeyM15913d = m15913d(privateKey, publicKeyM15915f, bytes, hkdfSalt);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(AbstractC23399b.m74061a(16));
        String strM15914e = m15914e(secretKeyM15913d, message, ivParameterSpec);
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "alias", this.f12552a);
        AbstractC22453h.m71697c(c22471z, "data", strM15914e);
        AbstractC22453h.m71697c(c22471z, "iv", Base64.encodeToString(ivParameterSpec.getIV(), 2));
        AbstractC22453h.m71697c(c22471z, "ec_key", Base64.encodeToString(keyPairM15916g.getPublic().getEncoded(), 2));
        AbstractC22453h.m71697c(c22471z, "key_data", Base64.encodeToString(hkdfSalt, 2));
        byte[] bytes2 = c22471z.m71745a().toString().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes2, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(result.to…eArray(), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    /* renamed from: d */
    public final SecretKey m15913d(PrivateKey privateKey, PublicKey publicKey, byte[] bArr, byte[] bArr2) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(privateKey);
        keyAgreement.doPhase(publicKey, true);
        SecretKey secretKeyGenerateSecret = keyAgreement.generateSecret("AES");
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateSecret, "generateSecret(KEY_ENCRYPTION_ALGORITHM)");
        return m15917h(secretKeyGenerateSecret, bArr, bArr2);
    }

    /* renamed from: e */
    public final String m15914e(SecretKey secretKey, String str, IvParameterSpec ivParameterSpec) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(\"AES/CBC/PKCS5PADDING\")");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        cipher.init(1, secretKey, ivParameterSpec);
        byte[] bArr = new byte[cipher.getOutputSize(bytes.length)];
        cipher.doFinal(bArr, cipher.update(bytes, 0, bytes.length, bArr, 0));
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(cipherText, Base64.NO_WRAP)");
        return strEncodeToString;
    }

    /* renamed from: f */
    public final PublicKey m15915f(String str) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "getInstance(KEY_GEN_ALGO…licKey, Base64.NO_WRAP)))");
        return publicKeyGeneratePublic;
    }

    /* renamed from: g */
    public final KeyPair m15916g() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "keyPairGenerator.generateKeyPair()");
        return keyPairGenerateKeyPair;
    }

    /* renamed from: h */
    public final SecretKey m15917h(SecretKey secretKey, byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(this.f12554c.m15910a(secretKey, bArr, bArr2, 32), "AES");
    }

    public /* synthetic */ C3681d(String str, String str2, C3678a c3678a, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, c3678a, str3);
    }
}
