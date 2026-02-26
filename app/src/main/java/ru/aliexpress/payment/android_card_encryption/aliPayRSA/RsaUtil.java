package ru.aliexpress.payment.android_card_encryption.aliPayRSA;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;

/* loaded from: classes6.dex */
public final class RsaUtil {

    /* renamed from: a */
    public static final RsaUtil f62356a = new RsaUtil();

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/payment/android_card_encryption/aliPayRSA/RsaUtil$RSA_CIPHER;", "", "cipherName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCipherName", "()Ljava/lang/String;", "ECB_PKCS1PADDING", "encryption_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    public enum RSA_CIPHER {
        ECB_PKCS1PADDING("RSA/ECB/PKCS1Padding");

        private final String cipherName;

        RSA_CIPHER(String str) {
            this.cipherName = str;
        }

        public final String getCipherName() {
            return this.cipherName;
        }
    }

    /* renamed from: a */
    public final byte[] m67334a(byte[] data, String base64EncodedPublicKey) {
        byte[] byteArray;
        byte[] bArrDoFinal;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(base64EncodedPublicKey, "base64EncodedPublicKey");
        if (base64EncodedPublicKey.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(base64EncodedPublicKey, 2)));
                Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
                cipher.init(1, publicKeyGeneratePublic);
                int length = data.length;
                int i11 = 0;
                int i12 = 0;
                while (length > i11) {
                    int i13 = length - i11;
                    if (i13 > 245) {
                        bArrDoFinal = cipher.doFinal(data, i11, 245);
                        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "{\n                      …ZE)\n                    }");
                    } else {
                        bArrDoFinal = cipher.doFinal(data, i11, i13);
                        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "{\n                      …et)\n                    }");
                    }
                    byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                    i12++;
                    i11 = i12 * 245;
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (Exception e11) {
                e11.printStackTrace();
                byteArray = null;
            }
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return byteArray;
        } finally {
        }
    }
}
