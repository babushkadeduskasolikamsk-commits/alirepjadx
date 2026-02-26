package jf0;

import hh0.AbstractC15131a;
import io.michaelrocks.libphonenumber.android.NumberParseException;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import io.michaelrocks.libphonenumber.android.Phonenumber$PhoneNumber;
import kotlin.text.StringsKt;
import sf0.C21529a;
import sf0.C21530b;

/* renamed from: jf0.b */
/* loaded from: classes6.dex */
public final class C17499b {

    /* renamed from: a */
    public final PhoneNumberUtil f50575a;

    public C17499b(PhoneNumberUtil phoneNumberUtil) {
        this.f50575a = phoneNumberUtil;
    }

    /* renamed from: a */
    public final C17498a m57204a(C21529a c21529a) {
        String strM69107k;
        try {
            C21530b c21530bM69080a = c21529a.m69080a();
            if (c21530bM69080a != null && (strM69107k = c21530bM69080a.m69107k()) != null && !StringsKt.isBlank(strM69107k)) {
                Phonenumber$PhoneNumber phonenumber$PhoneNumberM55750W = this.f50575a.m55750W(c21530bM69080a.m69107k(), c21530bM69080a.m69106j());
                if (this.f50575a.m55741I(phonenumber$PhoneNumberM55750W)) {
                    return new C17498a(phonenumber$PhoneNumberM55750W.getRawInput());
                }
                return null;
            }
            return null;
        } catch (NumberParseException e11) {
            AbstractC15131a.m52858g("SimCardDataUtils", "error during phone validation process", e11);
            return null;
        } catch (Exception e12) {
            AbstractC15131a.m52858g("SimCardDataUtils", "error during libphonenumber usage", e12);
            return null;
        }
    }
}
