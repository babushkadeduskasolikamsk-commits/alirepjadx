package com.aliexpress.aer.core.security;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: com.aliexpress.aer.core.security.j */
/* loaded from: classes4.dex */
public final class C5280j implements InterfaceC5272b {

    /* renamed from: d */
    public static final a f18256d = new a(null);

    /* renamed from: a */
    public final Context f18257a;

    /* renamed from: b */
    public final Lazy f18258b;

    /* renamed from: c */
    public final Lazy f18259c;

    /* renamed from: com.aliexpress.aer.core.security.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5280j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18257a = context;
        this.f18258b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.security.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5280j.m21482l(this.f18255a);
            }
        });
        this.f18259c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.security.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5280j.m21481k();
            }
        });
    }

    /* renamed from: h */
    private final KeyStore m21480h() {
        return (KeyStore) this.f18259c.getValue();
    }

    /* renamed from: k */
    public static final KeyStore m21481k() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    /* renamed from: l */
    public static final SharedPreferences m21482l(C5280j c5280j) {
        return c5280j.f18257a.getSharedPreferences("secure_prefs", 0);
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5272b
    /* renamed from: a */
    public String mo21462a(String alias, String ivKey, byte[] encryptedData) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        return m21483e(alias, encryptedData);
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5272b
    /* renamed from: b */
    public byte[] mo21463b(String alias, String ivKey, String text) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        Intrinsics.checkNotNullParameter(text, "text");
        return m21484f(alias, text);
    }

    /* renamed from: e */
    public final String m21483e(String str, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding", "BC");
        cipher.init(2, m21485g(str));
        byte[] bArrDoFinal = cipher.doFinal(Base64.decode(bArr, 0));
        Intrinsics.checkNotNull(bArrDoFinal);
        return new String(bArrDoFinal, Charsets.UTF_8);
    }

    /* renamed from: f */
    public final byte[] m21484f(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding", "BC");
        cipher.init(1, m21485g(str));
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(cipher.doFinal(bytes), 0);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
        return bArrEncode;
    }

    /* renamed from: g */
    public final SecretKey m21485g(String str) {
        String string = m21486i().getString("ENCRYPTED_AES_KEY", null);
        if (string == null) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            string = Base64.encodeToString(m21489n(str, bArr), 0);
            m21486i().edit().putString("ENCRYPTED_AES_KEY", string).apply();
        }
        byte[] bArrDecode = Base64.decode(string, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new SecretKeySpec(m21488m(str, bArrDecode), "AES");
    }

    /* renamed from: i */
    public final SharedPreferences m21486i() {
        return (SharedPreferences) this.f18258b.getValue();
    }

    /* renamed from: j */
    public final KeyStore.PrivateKeyEntry m21487j(String str) throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        if (!m21480h().containsAlias(str)) {
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
            calendar2.add(1, 30);
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(this.f18257a).setAlias(str).setSubject(new X500Principal("CN=" + str)).setSerialNumber(BigInteger.TEN).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            Intrinsics.checkNotNullExpressionValue(keyPairGeneratorSpecBuild, "build(...)");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyPairGenerator, "getInstance(...)");
            keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
            keyPairGenerator.generateKeyPair();
        }
        KeyStore.Entry entry = m21480h().getEntry(str, null);
        Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
        return (KeyStore.PrivateKeyEntry) entry;
    }

    /* renamed from: m */
    public final byte[] m21488m(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        KeyStore.PrivateKeyEntry privateKeyEntryM21487j = m21487j(str);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidOpenSSL");
        cipher.init(2, privateKeyEntryM21487j.getPrivateKey());
        CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bArr), cipher);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i11 = cipherInputStream.read();
            if (i11 == -1) {
                break;
            }
            arrayList.add(Byte.valueOf((byte) i11));
        }
        int size = arrayList.size();
        byte[] bArr2 = new byte[size];
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = arrayList.get(i12);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            bArr2[i12] = ((Number) obj).byteValue();
        }
        return bArr2;
    }

    /* renamed from: n */
    public final byte[] m21489n(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        KeyStore.PrivateKeyEntry privateKeyEntryM21487j = m21487j(str);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidOpenSSL");
        cipher.init(1, privateKeyEntryM21487j.getCertificate().getPublicKey());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipher);
        cipherOutputStream.write(bArr);
        cipherOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
