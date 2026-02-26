package z60;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: z60.a */
/* loaded from: classes4.dex */
public final class C23343a {

    /* renamed from: a */
    public static final C23343a f69487a = new C23343a();

    /* renamed from: a */
    public final String m73862a(Currency currency, Locale locale, BigDecimal value, boolean z11) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(value, "value");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(currency);
        if (m73863b(value) || z11) {
            currencyInstance.setMaximumFractionDigits(0);
        }
        String str = currencyInstance.format(value);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: b */
    public final boolean m73863b(BigDecimal bigDecimal) {
        return bigDecimal.remainder(BigDecimal.ONE).compareTo(BigDecimal.ZERO) == 0;
    }
}
