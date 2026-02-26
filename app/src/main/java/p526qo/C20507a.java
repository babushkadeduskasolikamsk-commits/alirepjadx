package p526qo;

import af0.C0207a;
import bf0.C3378a;
import cf0.C3681d;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.AliPayTokenizationParams;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.BankCardConfig;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.CardEncryptionKey;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.EncryptionCertificate;
import com.aliexpress.android.aerPaymentService.common.domain.pojo.PaymentChannel;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.payment.android_card_encryption.mmrEC.pojo.ContextInfo;
import ze0.InterfaceC23398a;

/* renamed from: qo.a */
/* loaded from: classes4.dex */
public final class C20507a {

    /* renamed from: a */
    public static final C20507a f60295a = new C20507a();

    /* renamed from: qo.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f60296a;

        static {
            int[] iArr = new int[PaymentChannel.values().length];
            try {
                iArr[PaymentChannel.MMR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentChannel.REDBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentChannel.ALIPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60296a = iArr;
        }
    }

    /* renamed from: a */
    public final InterfaceC23398a m65551a(PaymentChannel paymentChannel, BankCardConfig bankCardConfig, String puid) {
        String name;
        String lowerCase;
        String value;
        String lowerCase2;
        Intrinsics.checkNotNullParameter(bankCardConfig, "bankCardConfig");
        Intrinsics.checkNotNullParameter(puid, "puid");
        int i11 = paymentChannel == null ? -1 : a.f60296a[paymentChannel.ordinal()];
        Object obj = null;
        if (i11 == 1) {
            Iterator<T> it = bankCardConfig.getCardEncryptionKeys().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String type = ((CardEncryptionKey) next).getType();
                if (type != null) {
                    lowerCase = type.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.areEqual(lowerCase, "ec")) {
                    obj = next;
                    break;
                }
            }
            CardEncryptionKey cardEncryptionKey = (CardEncryptionKey) obj;
            if (cardEncryptionKey == null || (name = cardEncryptionKey.getName()) == null) {
                throw new IllegalStateException("No valid keys with EC algorithm");
            }
            String value2 = cardEncryptionKey.getValue();
            if (value2 != null) {
                return C3681d.f12551e.m15918a(name, value2, new ContextInfo(puid, String.valueOf(C7039f.f22165a.m26850i().memberSeq)));
            }
            throw new IllegalStateException("No valid keys with EC algorithm");
        }
        if (i11 == 2) {
            EncryptionCertificate encryptionCertificate = bankCardConfig.getEncryptionCertificate();
            if (encryptionCertificate != null) {
                return C3378a.f11913c.m15199a(encryptionCertificate.getCert(), encryptionCertificate.getFingerprint());
            }
            throw new IllegalStateException("No valid RSA certificate");
        }
        if (i11 != 3) {
            throw new IllegalStateException("Unsupported payment channel");
        }
        Iterator<T> it2 = bankCardConfig.getCardEncryptionKeys().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            String type2 = ((CardEncryptionKey) next2).getType();
            if (type2 != null) {
                lowerCase2 = type2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
            if (Intrinsics.areEqual(lowerCase2, "rsa")) {
                obj = next2;
                break;
            }
        }
        CardEncryptionKey cardEncryptionKey2 = (CardEncryptionKey) obj;
        if (cardEncryptionKey2 == null || (value = cardEncryptionKey2.getValue()) == null) {
            throw new IllegalStateException("No valid keys with RSA algorithm");
        }
        AliPayTokenizationParams aliPayTokenizationParams = bankCardConfig.getAliPayTokenizationParams();
        if (aliPayTokenizationParams != null) {
            return C0207a.f501c.m681a(value, aliPayTokenizationParams.getAssetType());
        }
        throw new IllegalStateException("aliPayTokenizationParams is null");
    }
}
