package com.aliexpress.aer.core.security;

import ai.AbstractC0238b;
import android.content.Context;
import androidx.security.crypto.AbstractC2777b;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import p816zh.C23414c;
import p816zh.C23416e;
import p816zh.InterfaceC23412a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class CypherRepositoryImpl implements InterfaceC5272b {

    /* renamed from: d */
    public static final C5267a f18219d = new C5267a(null);

    /* renamed from: a */
    public final Lazy f18220a;

    /* renamed from: b */
    public final Lazy f18221b;

    /* renamed from: c */
    public final Lazy f18222c;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/security/CypherRepositoryImpl$IvIsNullException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-security_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class IvIsNullException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IvIsNullException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.core.security.CypherRepositoryImpl$a */
    public static final class C5267a {
        public /* synthetic */ C5267a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5267a() {
        }
    }

    public CypherRepositoryImpl(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18220a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.security.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CypherRepositoryImpl.m21459p(context);
            }
        });
        this.f18221b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.security.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CypherRepositoryImpl.m21460q(context);
            }
        });
        this.f18222c = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.security.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CypherRepositoryImpl.m21461r();
            }
        });
    }

    /* renamed from: h */
    public static final String m21457h(CypherRepositoryImpl cypherRepositoryImpl, String str, String str2, byte[] bArr) {
        return cypherRepositoryImpl.m21464i(str, str2, bArr);
    }

    /* renamed from: j */
    public static final byte[] m21458j(CypherRepositoryImpl cypherRepositoryImpl, String str, String str2, String str3) {
        return cypherRepositoryImpl.m21465k(str, str2, str3);
    }

    /* renamed from: p */
    public static final C23416e m21459p(Context context) {
        return new C23416e(context);
    }

    /* renamed from: q */
    public static final C23414c m21460q(Context context) {
        return new C23414c(context);
    }

    /* renamed from: r */
    public static final KeyStore m21461r() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5272b
    /* renamed from: a */
    public String mo21462a(final String alias, final String ivKey, final byte[] encryptedData) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        return (String) AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.core.security.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CypherRepositoryImpl.m21457h(this.f18247a, alias, ivKey, encryptedData);
            }
        }, 2, null).m778c();
    }

    @Override // com.aliexpress.aer.core.security.InterfaceC5272b
    /* renamed from: b */
    public byte[] mo21463b(final String alias, final String ivKey, final String text) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        Intrinsics.checkNotNullParameter(text, "text");
        return (byte[]) AbstractC0238b.m780b(3, 0L, new Function0() { // from class: com.aliexpress.aer.core.security.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CypherRepositoryImpl.m21458j(this.f18251a, alias, ivKey, text);
            }
        }, 2, null).m778c();
    }

    /* renamed from: i */
    public final String m21464i(String str, String str2, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        byte[] bArr2 = m21466l().get(str2);
        if (bArr2 == null) {
            bArr2 = m21467m().get(str2);
            if (bArr2 != null) {
                m21466l().mo74122a(str2, bArr2);
            } else {
                bArr2 = null;
            }
        }
        if (bArr2 != null) {
            cipher.init(2, m21469o(str), new GCMParameterSpec(128, bArr2));
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, Charsets.UTF_8);
        }
        C21415i.m68740b().m68743e(new IvIsNullException("IV from key=" + str2 + " not found"));
        return null;
    }

    /* renamed from: k */
    public final byte[] m21465k(String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, m21469o(str));
        byte[] iv2 = cipher.getIV();
        try {
            Result.Companion companion = Result.INSTANCE;
            InterfaceC23412a interfaceC23412aM21467m = m21467m();
            Intrinsics.checkNotNull(iv2);
            interfaceC23412aM21467m.mo74122a(str2, iv2);
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        InterfaceC23412a interfaceC23412aM21466l = m21466l();
        Intrinsics.checkNotNull(iv2);
        interfaceC23412aM21466l.mo74122a(str2, iv2);
        byte[] bytes = str3.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    /* renamed from: l */
    public final InterfaceC23412a m21466l() {
        return (InterfaceC23412a) this.f18221b.getValue();
    }

    /* renamed from: m */
    public final InterfaceC23412a m21467m() {
        return (InterfaceC23412a) this.f18220a.getValue();
    }

    /* renamed from: n */
    public final KeyStore m21468n() {
        return (KeyStore) this.f18222c.getValue();
    }

    /* renamed from: o */
    public final Key m21469o(String str) throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        if (m21468n().containsAlias(str)) {
            KeyStore.Entry entry = m21468n().getEntry(str, null);
            Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
            SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            Intrinsics.checkNotNull(secretKey);
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(AbstractC2777b.m13106a(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNull(secretKeyGenerateKey);
        return secretKeyGenerateKey;
    }
}
