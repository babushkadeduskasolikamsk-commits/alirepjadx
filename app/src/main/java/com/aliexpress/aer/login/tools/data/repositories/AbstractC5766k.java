package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.ReloginInfo;
import com.aliexpress.aer.user.data.models.ReloginConfig;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.k */
/* loaded from: classes4.dex */
public abstract class AbstractC5766k {
    /* renamed from: a */
    public static final String m23255a(String str) {
        if (str == null) {
            return null;
        }
        for (int lastIndex = StringsKt.getLastIndex(str); -1 < lastIndex; lastIndex--) {
            if (str.charAt(lastIndex) == '-') {
                String strSubstring = str.substring(lastIndex + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    /* renamed from: b */
    public static final ReloginInfo m23256b(ReloginConfig reloginConfig) throws IOException {
        String strM23255a;
        String string;
        ReloginInfo.LoginType email;
        ReloginInfo.LoginType sns;
        String accountName;
        String strM23255a2;
        String str = null;
        if (reloginConfig == null || reloginConfig.isEmpty()) {
            return null;
        }
        int loginType = reloginConfig.getLoginType();
        boolean z11 = loginType == 1 || loginType == 2;
        boolean z12 = reloginConfig.getLoginType() == 0;
        boolean z13 = reloginConfig.getLoginType() == 3;
        if (reloginConfig.getCountryNum() == null || !(!StringsKt.isBlank(r6))) {
            String accountName2 = reloginConfig.getAccountName();
            strM23255a = accountName2 != null ? m23255a(accountName2) : null;
        } else {
            strM23255a = reloginConfig.getCountryNum();
        }
        if (strM23255a != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = strM23255a.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = strM23255a.charAt(i11);
                if ('0' <= cCharAt && cCharAt < ':') {
                    sb2.append(cCharAt);
                }
            }
            string = sb2.toString();
        } else {
            string = null;
        }
        if (z12) {
            email = new ReloginInfo.LoginType.Email(reloginConfig.getAccountName());
        } else {
            if (z11) {
                if (string == null || (accountName = reloginConfig.getAccountName()) == null || (strM23255a2 = m23255a(accountName)) == null) {
                    return null;
                }
                sns = new ReloginInfo.LoginType.Phone(string, strM23255a2);
            } else if (!z13 || reloginConfig.getSnsType() == null) {
                email = null;
            } else {
                LoginMethod.Social socialM23272c = AbstractC5773e.m23272c(reloginConfig.getSnsType());
                if (socialM23272c == null) {
                    return null;
                }
                sns = new ReloginInfo.LoginType.Sns(socialM23272c);
            }
            email = sns;
        }
        String firstName = reloginConfig.getFirstName();
        if (firstName == null || firstName.length() <= 0) {
            firstName = null;
        }
        String portraitUrl = reloginConfig.getPortraitUrl();
        if (portraitUrl != null && portraitUrl.length() > 0) {
            str = portraitUrl;
        }
        return new ReloginInfo(email, string, firstName, str);
    }
}
