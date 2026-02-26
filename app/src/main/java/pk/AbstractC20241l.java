package pk;

import com.aliexpress.aer.login.tools.mask.PhoneMask;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: pk.l */
/* loaded from: classes4.dex */
public abstract class AbstractC20241l {
    /* renamed from: a */
    public static final Pair m64791a(String phone, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        StringBuilder sb2 = new StringBuilder();
        int length = phone.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = phone.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        String phoneCodeWithoutPlus = phoneMask != null ? phoneMask.getPhoneCodeWithoutPlus() : null;
        if (phoneCodeWithoutPlus == null || phoneCodeWithoutPlus.length() <= 0 || !StringsKt.startsWith$default(string, phoneCodeWithoutPlus, false, 2, (Object) null)) {
            return new Pair(null, string);
        }
        if (Intrinsics.areEqual(phoneCodeWithoutPlus, "8")) {
            phoneCodeWithoutPlus = "7";
        }
        return new Pair(phoneCodeWithoutPlus, StringsKt.takeLast(string, string.length() - phoneCodeWithoutPlus.length()));
    }
}
