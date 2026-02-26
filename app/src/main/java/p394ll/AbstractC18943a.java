package p394ll;

import com.aliexpress.aer.login.data.models.SignInType;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ll.a */
/* loaded from: classes4.dex */
public abstract class AbstractC18943a {

    /* renamed from: ll.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f55277a;

        static {
            int[] iArr = new int[SignInType.values().length];
            try {
                iArr[SignInType.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignInType.REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f55277a = iArr;
        }
    }

    /* renamed from: a */
    public static final String m60839a(SignInType signInType) {
        int i11 = signInType == null ? -1 : a.f55277a[signInType.ordinal()];
        if (i11 == -1) {
            return "unknown";
        }
        if (i11 == 1) {
            return "login";
        }
        if (i11 == 2) {
            return "registration";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final String m60840b(LoginVerificationChannel loginVerificationChannel) {
        Intrinsics.checkNotNullParameter(loginVerificationChannel, "<this>");
        String lowerCase = loginVerificationChannel.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase + "_again";
    }

    /* renamed from: c */
    public static final String m60841c(VerificationChannel verificationChannel) {
        String strName;
        if (verificationChannel == null || (strName = verificationChannel.name()) == null) {
            return "";
        }
        String lowerCase = strName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase == null ? "" : lowerCase;
    }

    /* renamed from: d */
    public static final String m60842d(LoginMethod loginMethod) {
        Intrinsics.checkNotNullParameter(loginMethod, "<this>");
        return (!Intrinsics.areEqual(loginMethod, LoginMethod.Email.f19754a) && Intrinsics.areEqual(loginMethod, LoginMethod.Phone.f19755a)) ? "sns_bind_via_phone" : "sns_bind_via_email";
    }

    /* renamed from: e */
    public static final String m60843e(Boolean bool) {
        if (bool == null) {
            return "";
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return "Y";
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return "N";
        }
        throw new NoWhenBranchMatchedException();
    }
}
