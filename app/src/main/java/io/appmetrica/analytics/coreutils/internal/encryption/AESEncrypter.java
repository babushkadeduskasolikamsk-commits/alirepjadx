package io.appmetrica.analytics.coreutils.internal.encryption;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.crypto.Encrypter;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes5.dex */
public class AESEncrypter implements Encrypter {
    public static final String DEFAULT_ALGORITHM = "AES/CBC/PKCS5Padding";
    public static final int DEFAULT_KEY_LENGTH = 16;
    public static final String TAG = "[AESEncrypter]";

    /* renamed from: a */
    private final String f45734a;

    /* renamed from: b */
    private final byte[] f45735b;

    /* renamed from: c */
    private final byte[] f45736c;

    public AESEncrypter(String str, byte[] bArr, byte[] bArr2) {
        this.f45734a = str;
        this.f45735b = bArr;
        this.f45736c = bArr2;
    }

    @Nullable
    @SuppressLint({"TrulyRandom"})
    public byte[] decrypt(@NonNull byte[] bArr) {
        return decrypt(bArr, 0, bArr.length);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.crypto.Encrypter
    @Nullable
    @SuppressLint({"TrulyRandom"})
    public byte[] encrypt(@NonNull byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f45735b, "AES");
            Cipher cipher = Cipher.getInstance(this.f45734a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(this.f45736c));
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    @VisibleForTesting
    public String getAlgorithm() {
        return this.f45734a;
    }

    @VisibleForTesting
    public byte[] getIV() {
        return this.f45736c;
    }

    @VisibleForTesting
    public byte[] getPassword() {
        return this.f45735b;
    }

    @Nullable
    public byte[] decrypt(@NonNull byte[] bArr, int i11, int i12) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f45735b, "AES");
            Cipher cipher = Cipher.getInstance(this.f45734a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(this.f45736c));
            return cipher.doFinal(bArr, i11, i12);
        } catch (Throwable unused) {
            return null;
        }
    }
}
