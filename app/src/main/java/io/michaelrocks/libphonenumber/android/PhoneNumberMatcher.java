package io.michaelrocks.libphonenumber.android;

import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import io.michaelrocks.libphonenumber.android.Phonenumber$PhoneNumber;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public abstract class PhoneNumberMatcher implements Iterator {

    /* renamed from: a */
    public static final Pattern f49191a;

    /* renamed from: f */
    public static final Pattern f49196f;

    /* renamed from: h */
    public static final Pattern f49198h;

    /* renamed from: b */
    public static final Pattern f49192b = Pattern.compile("\\d{1,5}-+\\d{1,5}\\s{0,4}\\(\\d{1,4}");

    /* renamed from: c */
    public static final Pattern f49193c = Pattern.compile("(?:(?:[0-3]?\\d/[01]?\\d)|(?:[01]?\\d/[0-3]?\\d))/(?:[12]\\d)?\\d{2}");

    /* renamed from: d */
    public static final Pattern f49194d = Pattern.compile("[12]\\d{3}[-/]?[01]\\d[-/]?[0-3]\\d +[0-2]\\d$");

    /* renamed from: e */
    public static final Pattern f49195e = Pattern.compile(":[0-5]\\d");

    /* renamed from: g */
    public static final Pattern[] f49197g = {Pattern.compile("/+(.*)"), Pattern.compile("(\\([^(]*)"), Pattern.compile("(?:\\p{Z}-|-\\p{Z})\\p{Z}*(.+)"), Pattern.compile("[‒-―－]\\p{Z}*(.+)"), Pattern.compile("\\.+\\p{Z}*([^.]+)"), Pattern.compile("\\p{Z}+(\\P{Z}+)")};

    public enum State {
        NOT_READY,
        READY,
        DONE
    }

    static {
        String str = "[^(\\[（［)\\]）］]";
        f49196f = Pattern.compile("(?:[(\\[（［])?(?:" + str + "+[)\\]）］])?" + str + "+(?:[(\\[（［]" + str + "+[)\\]）］])" + m55716d(0, 3) + str + "*");
        String strM55716d = m55716d(0, 2);
        String strM55716d2 = m55716d(0, 4);
        String strM55716d3 = m55716d(0, 20);
        String str2 = "[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]" + strM55716d2;
        String str3 = "\\p{Nd}" + m55716d(1, 20);
        String str4 = "[" + ("(\\[（［+＋") + "]";
        f49198h = Pattern.compile(str4);
        f49191a = Pattern.compile("(?:" + str4 + str2 + ")" + strM55716d + str3 + "(?:" + str2 + str3 + ")" + strM55716d3 + "(?:" + PhoneNumberUtil.f49200B + ")?", 66);
    }

    /* renamed from: a */
    public static boolean m55713a(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str) {
        int iIndexOf;
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 < 0 || (iIndexOf = str.indexOf(47, iIndexOf2 + 1)) < 0) {
            return false;
        }
        if ((phonenumber$PhoneNumber.getCountryCodeSource() == Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN || phonenumber$PhoneNumber.getCountryCodeSource() == Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN) && PhoneNumberUtil.m55720S(str.substring(0, iIndexOf2)).equals(Integer.toString(phonenumber$PhoneNumber.getCountryCode()))) {
            return str.substring(iIndexOf + 1).contains("/");
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m55714b(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
        int i11 = 0;
        while (i11 < str.length() - 1) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == 'x' || cCharAt == 'X') {
                int i12 = i11 + 1;
                char cCharAt2 = str.charAt(i12);
                if (cCharAt2 == 'x' || cCharAt2 == 'X') {
                    if (phoneNumberUtil.m55735C(phonenumber$PhoneNumber, str.substring(i12)) != PhoneNumberUtil.MatchType.NSN_MATCH) {
                        return false;
                    }
                    i11 = i12;
                } else if (!PhoneNumberUtil.m55720S(str.substring(i11)).equals(phonenumber$PhoneNumber.getExtension())) {
                    return false;
                }
            }
            i11++;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m55715c(Phonenumber$PhoneNumber phonenumber$PhoneNumber, PhoneNumberUtil phoneNumberUtil) {
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataM55763r;
        if (phonenumber$PhoneNumber.getCountryCodeSource() != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY || (phonemetadata$PhoneMetadataM55763r = phoneNumberUtil.m55763r(phoneNumberUtil.m55768w(phonenumber$PhoneNumber.getCountryCode()))) == null) {
            return true;
        }
        Phonemetadata$NumberFormat phonemetadata$NumberFormatM55757c = phoneNumberUtil.m55757c(phonemetadata$PhoneMetadataM55763r.getNumberFormatList(), phoneNumberUtil.m55765t(phonenumber$PhoneNumber));
        if (phonemetadata$NumberFormatM55757c == null || phonemetadata$NumberFormatM55757c.getNationalPrefixFormattingRule().length() <= 0 || phonemetadata$NumberFormatM55757c.getNationalPrefixOptionalWhenFormatting() || PhoneNumberUtil.m55732o(phonemetadata$NumberFormatM55757c.getNationalPrefixFormattingRule())) {
            return true;
        }
        return phoneNumberUtil.m55747P(new StringBuilder(PhoneNumberUtil.m55720S(phonenumber$PhoneNumber.getRawInput())), phonemetadata$PhoneMetadataM55763r, null);
    }

    /* renamed from: d */
    public static String m55716d(int i11, int i12) {
        if (i11 < 0 || i12 <= 0 || i12 < i11) {
            throw new IllegalArgumentException();
        }
        return "{" + i11 + "," + i12 + "}";
    }
}
