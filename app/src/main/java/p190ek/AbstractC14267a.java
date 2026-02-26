package p190ek;

import com.aliexpress.aer.login.data.models.SnsVerifyResponse;
import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mk.C19186a;
import mk.C19187b;
import mk.C19188c;

/* renamed from: ek.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14267a {
    /* renamed from: a */
    public static final String m50347a(long j11) {
        return new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date(j11));
    }

    /* renamed from: b */
    public static final String m50348b(String str) throws ParseException {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault()).parse(str);
            if (date != null) {
                return new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(date);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: c */
    public static final C19186a m50349c(SnsVerifyResponse.Account account) throws ParseException {
        Intrinsics.checkNotNullParameter(account, "<this>");
        long accountId = account.getAccountId();
        String firstName = account.getFirstName();
        String lastName = account.getLastName();
        String avatarUrl = account.getAvatarUrl();
        String email = account.getEmail();
        SnsVerifyResponse.Phone phone = account.getPhone();
        C19187b c19187b = null;
        C19188c c19188c = phone != null ? new C19188c(phone.getCountryCode(), phone.getNumber(), phone.getFormattedPhone()) : null;
        String loginType = account.getLoginType();
        SnsVerifyResponse.LastOrder lastOrder = account.getLastOrder();
        if (lastOrder != null) {
            String strM50348b = m50348b(lastOrder.getCreatedAt());
            Intrinsics.checkNotNullExpressionValue(strM50348b, "formatIsoToDate(...)");
            c19187b = new C19187b(strM50348b, lastOrder.getImageUrls());
        }
        return new C19186a(accountId, firstName, lastName, avatarUrl, email, c19188c, loginType, c19187b);
    }

    /* renamed from: d */
    public static final C19186a m50350d(ProcessStateResponse.Result.Account account) {
        Long longOrNull;
        String strM50347a;
        Intrinsics.checkNotNullParameter(account, "<this>");
        Long accountId = account.getAccountId();
        long jLongValue = accountId != null ? accountId.longValue() : 0L;
        String firstName = account.getFirstName();
        String str = "";
        String str2 = firstName == null ? "" : firstName;
        String lastName = account.getLastName();
        String str3 = lastName == null ? "" : lastName;
        String avatarUrl = account.getAvatarUrl();
        String str4 = avatarUrl == null ? "" : avatarUrl;
        String email = account.getEmail();
        String phone = account.getPhone();
        C19187b c19187b = null;
        C19188c c19188c = phone != null ? new C19188c(null, null, phone) : null;
        ProcessStateResponse.Result.LastOrder lastOrder = account.getLastOrder();
        if (lastOrder != null) {
            String createdAt = lastOrder.getCreatedAt();
            if (createdAt != null && (longOrNull = StringsKt.toLongOrNull(createdAt)) != null && (strM50347a = m50347a(longOrNull.longValue())) != null) {
                str = strM50347a;
            }
            List<String> imageUrls = lastOrder.getImageUrls();
            if (imageUrls == null) {
                imageUrls = CollectionsKt.emptyList();
            }
            c19187b = new C19187b(str, imageUrls);
        }
        return new C19186a(jLongValue, str2, str3, str4, email, c19188c, null, c19187b);
    }
}
