package com.alipay.p087a.p088a.p089a.p090a;

import android.text.format.Time;
import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.alipay.a.a.a.a.f */
/* loaded from: classes4.dex */
public abstract class AbstractC8200f {

    /* renamed from: a */
    public static final Pattern f25251a = Pattern.compile("([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])");

    /* renamed from: b */
    public static final Pattern f25252b = Pattern.compile("[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})");

    /* renamed from: com.alipay.a.a.a.a.f$a */
    public static class a {

        /* renamed from: a */
        public int f25253a;

        /* renamed from: b */
        public int f25254b;

        /* renamed from: c */
        public int f25255c;

        public a(int i11, int i12, int i13) {
            this.f25253a = i11;
            this.f25254b = i12;
            this.f25255c = i13;
        }
    }

    /* renamed from: a */
    public static long m30903a(String str) {
        int iM30905c;
        int iM30906d;
        int iM30904b;
        a aVarM30907e;
        int i11;
        int i12;
        int i13;
        Matcher matcher = f25251a.matcher(str);
        if (matcher.find()) {
            iM30904b = m30904b(matcher.group(1));
            iM30905c = m30905c(matcher.group(2));
            iM30906d = m30906d(matcher.group(3));
            aVarM30907e = m30907e(matcher.group(4));
        } else {
            Matcher matcher2 = f25252b.matcher(str);
            if (!matcher2.find()) {
                throw new IllegalArgumentException();
            }
            iM30905c = m30905c(matcher2.group(1));
            int iM30904b2 = m30904b(matcher2.group(2));
            a aVarM30907e2 = m30907e(matcher2.group(3));
            iM30906d = m30906d(matcher2.group(4));
            iM30904b = iM30904b2;
            aVarM30907e = aVarM30907e2;
        }
        if (iM30906d >= 2038) {
            i11 = 1;
            i12 = 0;
            i13 = 2038;
        } else {
            i11 = iM30904b;
            i12 = iM30905c;
            i13 = iM30906d;
        }
        Time time = new Time("UTC");
        time.set(aVarM30907e.f25255c, aVarM30907e.f25254b, aVarM30907e.f25253a, i11, i12, i13);
        return time.toMillis(false);
    }

    /* renamed from: b */
    public static int m30904b(String str) {
        return str.length() == 2 ? ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0') : str.charAt(0) - '0';
    }

    /* renamed from: c */
    public static int m30905c(String str) {
        int lowerCase = ((Character.toLowerCase(str.charAt(0)) + Character.toLowerCase(str.charAt(1))) + Character.toLowerCase(str.charAt(2))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case C16177c9.f47435L /* 35 */:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static int m30906d(String str) {
        if (str.length() == 2) {
            int iCharAt = ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
            return iCharAt >= 70 ? iCharAt + SecExceptionCode.SEC_ERROR_AVMP : iCharAt + 2000;
        }
        if (str.length() == 3) {
            return ((str.charAt(0) - '0') * 100) + ((str.charAt(1) - '0') * 10) + (str.charAt(2) - '0') + SecExceptionCode.SEC_ERROR_AVMP;
        }
        if (str.length() == 4) {
            return ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
        }
        return 1970;
    }

    /* renamed from: e */
    public static a m30907e(String str) {
        int iCharAt = str.charAt(0) - '0';
        int i11 = 1;
        if (str.charAt(1) != ':') {
            iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            i11 = 2;
        }
        return new a(iCharAt, ((str.charAt(i11 + 1) - '0') * 10) + (str.charAt(i11 + 2) - '0'), ((str.charAt(i11 + 4) - '0') * 10) + (str.charAt(i11 + 5) - '0'));
    }
}
