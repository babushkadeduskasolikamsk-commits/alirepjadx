package e90;

import com.yandex.pay.wigets.button.properties.YPayButtonLocale;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e90.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14195b {

    /* renamed from: e90.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41957a;

        static {
            int[] iArr = new int[YPayButtonLocale.values().length];
            try {
                iArr[YPayButtonLocale.f41126RU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[YPayButtonLocale.f41125EN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[YPayButtonLocale.SYSTEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41957a = iArr;
        }
    }

    /* renamed from: a */
    public static final String m50210a(YPayButtonLocale yPayButtonLocale) {
        Intrinsics.checkNotNullParameter(yPayButtonLocale, "<this>");
        int i11 = a.f41957a[yPayButtonLocale.ordinal()];
        if (i11 == 1) {
            return "ru";
        }
        if (i11 == 2) {
            return "en";
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }
}
