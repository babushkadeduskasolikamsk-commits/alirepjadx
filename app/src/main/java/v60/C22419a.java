package v60;

import com.google.android.gms.internal.measurement.AbstractC9346i;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: v60.a */
/* loaded from: classes4.dex */
public final class C22419a {

    /* renamed from: a */
    public static final C22419a f66619a = new C22419a();

    /* renamed from: b */
    public static /* synthetic */ String m71539b(C22419a c22419a, Locale locale, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return c22419a.m71540a(locale, str, z11);
    }

    /* renamed from: a */
    public final String m71540a(Locale locale, String value, boolean z11) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(value, "value");
        BigDecimal bigDecimalOrNull = StringsKt.toBigDecimalOrNull(value);
        if (bigDecimalOrNull != null) {
            NumberFormat numberInstance = NumberFormat.getNumberInstance(locale);
            if (f66619a.m71541c(bigDecimalOrNull) || z11) {
                numberInstance.setMaximumFractionDigits(0);
            }
            String str = numberInstance.format(bigDecimalOrNull);
            if (str != null) {
                return str;
            }
        }
        return value;
    }

    /* renamed from: c */
    public final boolean m71541c(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 || bigDecimal.scale() <= 0 || AbstractC9346i.m35020a(bigDecimal).scale() <= 0;
    }
}
