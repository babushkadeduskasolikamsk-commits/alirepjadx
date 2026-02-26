package af0;

import android.util.Base64;
import com.taobao.orange.OConstant;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.payment.android_card_encryption.aliPayRSA.RsaUtil;
import ru.aliexpress.payment.android_card_encryption.pojo.CardData;
import va0.AbstractC22453h;
import va0.C22471z;
import ze0.InterfaceC23398a;

/* renamed from: af0.a */
/* loaded from: classes6.dex */
public final class C0207a implements InterfaceC23398a {

    /* renamed from: c */
    public static final a f501c = new a(null);

    /* renamed from: a */
    public final String f502a;

    /* renamed from: b */
    public final String f503b;

    /* renamed from: af0.a$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C0207a m681a(String rsaPublicKey, String assetType) {
            Intrinsics.checkNotNullParameter(rsaPublicKey, "rsaPublicKey");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            return new C0207a(rsaPublicKey, assetType, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C0207a(String str, String str2) {
        this.f502a = str;
        this.f503b = str2;
    }

    @Override // ze0.InterfaceC23398a
    /* renamed from: a */
    public String mo678a(CardData cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        return mo679b(m680c(cardData));
    }

    @Override // ze0.InterfaceC23398a
    /* renamed from: b */
    public String mo679b(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Charset charsetForName = Charset.forName(OConstant.UTF_8);
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = message.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrM67334a = RsaUtil.f62356a.m67334a(bytes, this.f502a);
        if (bArrM67334a == null) {
            throw new IllegalStateException();
        }
        String strEncodeToString = Base64.encodeToString(bArrM67334a, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(\n        … Base64.NO_WRAP\n        )");
        return strEncodeToString;
    }

    /* renamed from: c */
    public final String m680c(CardData cardData) {
        C22471z c22471z = new C22471z();
        Pair pairM682a = C0208b.f504a.m682a(cardData.getCardHolder());
        AbstractC22453h.m71697c(c22471z, "cardNo", cardData.getNumber());
        AbstractC22453h.m71697c(c22471z, "cardType", this.f503b);
        String upperCase = cardData.getCardBrand().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        AbstractC22453h.m71697c(c22471z, "cardBrand", upperCase);
        AbstractC22453h.m71697c(c22471z, "cvv2", cardData.getCvv());
        AbstractC22453h.m71697c(c22471z, "expiryYear", cardData.getExpYear());
        AbstractC22453h.m71697c(c22471z, "expiryMonth", cardData.getExpMonth());
        AbstractC22453h.m71697c(c22471z, "persistentCardToken", "");
        AbstractC22453h.m71697c(c22471z, "firstName", (String) pairM682a.getFirst());
        AbstractC22453h.m71697c(c22471z, "lastName", (String) pairM682a.getSecond());
        return c22471z.m71745a().toString();
    }

    public /* synthetic */ C0207a(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }
}
