package okhttp3;

import androidx.paging.AbstractC2394o;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.alibaba.wireless.security.SecExceptionCode;
import hc0.AbstractC15097a;
import hc0.AbstractC15098b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kc0.AbstractC17732c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p005a1.AbstractC0051k;

/* renamed from: okhttp3.l */
/* loaded from: classes3.dex */
public final class C19721l {

    /* renamed from: a */
    public final String f58116a;

    /* renamed from: b */
    public final String f58117b;

    /* renamed from: c */
    public final long f58118c;

    /* renamed from: d */
    public final String f58119d;

    /* renamed from: e */
    public final String f58120e;

    /* renamed from: f */
    public final boolean f58121f;

    /* renamed from: g */
    public final boolean f58122g;

    /* renamed from: h */
    public final boolean f58123h;

    /* renamed from: i */
    public final boolean f58124i;

    /* renamed from: n */
    public static final b f58115n = new b(null);

    /* renamed from: j */
    public static final Pattern f58111j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k */
    public static final Pattern f58112k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l */
    public static final Pattern f58113l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m */
    public static final Pattern f58114m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: okhttp3.l$a */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        public String f58125a;

        /* renamed from: b */
        public String f58126b;

        /* renamed from: d */
        public String f58128d;

        /* renamed from: f */
        public boolean f58130f;

        /* renamed from: g */
        public boolean f58131g;

        /* renamed from: h */
        public boolean f58132h;

        /* renamed from: i */
        public boolean f58133i;

        /* renamed from: c */
        public long f58127c = 253402300799999L;

        /* renamed from: e */
        public String f58129e = "/";

        /* renamed from: a */
        public final C19721l m63198a() {
            String str = this.f58125a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f58126b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j11 = this.f58127c;
            String str3 = this.f58128d;
            if (str3 != null) {
                return new C19721l(str, str2, j11, str3, this.f58129e, this.f58130f, this.f58131g, this.f58132h, this.f58133i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        /* renamed from: b */
        public final a m63199b(String domain) {
            Intrinsics.checkNotNullParameter(domain, "domain");
            return m63200c(domain, false);
        }

        /* renamed from: c */
        public final a m63200c(String str, boolean z11) {
            String strM52728e = AbstractC15097a.m52728e(str);
            if (strM52728e != null) {
                this.f58128d = strM52728e;
                this.f58133i = z11;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        /* renamed from: d */
        public final a m63201d(long j11) {
            if (j11 <= 0) {
                j11 = Long.MIN_VALUE;
            }
            if (j11 > 253402300799999L) {
                j11 = 253402300799999L;
            }
            this.f58127c = j11;
            this.f58132h = true;
            return this;
        }

        /* renamed from: e */
        public final a m63202e(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) name).toString(), name)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.f58125a = name;
            return this;
        }

        /* renamed from: f */
        public final a m63203f(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            if (!StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.f58129e = path;
            return this;
        }

        /* renamed from: g */
        public final a m63204g(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) value).toString(), value)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.f58126b = value;
            return this;
        }
    }

    /* renamed from: okhttp3.l$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final int m63205a(String str, int i11, int i12, boolean z11) {
            while (i11 < i12) {
                char cCharAt = str.charAt(i11);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z11)) {
                    return i11;
                }
                i11++;
            }
            return i12;
        }

        /* renamed from: b */
        public final boolean m63206b(String str, String str2) {
            if (Intrinsics.areEqual(str, str2)) {
                return true;
            }
            return StringsKt.endsWith$default(str, str2, false, 2, (Object) null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !AbstractC15098b.m52758f(str);
        }

        /* renamed from: c */
        public final C19721l m63207c(C19730t url, String setCookie) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            return m63208d(System.currentTimeMillis(), url, setCookie);
        }

        /* renamed from: d */
        public final C19721l m63208d(long j11, C19730t url, String setCookie) throws NumberFormatException {
            long j12;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            int iM52767o = AbstractC15098b.m52767o(setCookie, ';', 0, 0, 6, null);
            int iM52767o2 = AbstractC15098b.m52767o(setCookie, '=', 0, iM52767o, 2, null);
            C19721l c19721l = null;
            if (iM52767o2 == iM52767o) {
                return null;
            }
            String strM52750V = AbstractC15098b.m52750V(setCookie, 0, iM52767o2, 1, null);
            if (strM52750V.length() == 0 || AbstractC15098b.m52774v(strM52750V) != -1) {
                return null;
            }
            String strM52749U = AbstractC15098b.m52749U(setCookie, iM52767o2 + 1, iM52767o);
            if (AbstractC15098b.m52774v(strM52749U) != -1) {
                return null;
            }
            int i11 = iM52767o + 1;
            int length = setCookie.length();
            String strM63210f = null;
            String str = null;
            long jM63212h = -1;
            boolean z11 = false;
            boolean z12 = true;
            boolean z13 = false;
            long jM63211g = 253402300799999L;
            boolean z14 = false;
            while (i11 < length) {
                int iM52765m = AbstractC15098b.m52765m(setCookie, ';', i11, length);
                int iM52765m2 = AbstractC15098b.m52765m(setCookie, '=', i11, iM52765m);
                String strM52749U2 = AbstractC15098b.m52749U(setCookie, i11, iM52765m2);
                String strM52749U3 = iM52765m2 < iM52765m ? AbstractC15098b.m52749U(setCookie, iM52765m2 + 1, iM52765m) : "";
                C19721l c19721l2 = c19721l;
                if (StringsKt.equals(strM52749U2, "expires", true)) {
                    try {
                        jM63211g = m63211g(strM52749U3, 0, strM52749U3.length());
                        z13 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (StringsKt.equals(strM52749U2, "max-age", true)) {
                    jM63212h = m63212h(strM52749U3);
                    z13 = true;
                } else if (StringsKt.equals(strM52749U2, ExperimentCognationPO.TYPE_DOMAIN, true)) {
                    strM63210f = m63210f(strM52749U3);
                    z12 = false;
                } else if (StringsKt.equals(strM52749U2, "path", true)) {
                    str = strM52749U3;
                } else if (StringsKt.equals(strM52749U2, "secure", true)) {
                    z14 = true;
                } else if (StringsKt.equals(strM52749U2, "httponly", true)) {
                    z11 = true;
                }
                i11 = iM52765m + 1;
                c19721l = c19721l2;
            }
            C19721l c19721l3 = c19721l;
            if (jM63212h == Long.MIN_VALUE) {
                j12 = Long.MIN_VALUE;
            } else if (jM63212h != -1) {
                long j13 = j11 + (jM63212h <= 9223372036854775L ? jM63212h * 1000 : LongCompanionObject.MAX_VALUE);
                j12 = (j13 < j11 || j13 > 253402300799999L) ? 253402300799999L : j13;
            } else {
                j12 = jM63211g;
            }
            String strM63298i = url.m63298i();
            if (strM63210f == null) {
                strM63210f = strM63298i;
            } else if (!m63206b(strM63298i, strM63210f)) {
                return c19721l3;
            }
            if (strM63298i.length() != strM63210f.length() && PublicSuffixDatabase.INSTANCE.m63171c().m63165e(strM63210f) == null) {
                return c19721l3;
            }
            String strSubstring = "/";
            if (str == null || !StringsKt.startsWith$default(str, "/", false, 2, (Object) c19721l3)) {
                String strM63294d = url.m63294d();
                int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strM63294d, '/', 0, false, 6, (Object) null);
                if (iLastIndexOf$default != 0) {
                    if (strM63294d == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    strSubstring = strM63294d.substring(0, iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new C19721l(strM52750V, strM52749U, j12, strM63210f, str, z14, z11, z13, z12, null);
        }

        /* renamed from: e */
        public final List m63209e(C19730t url, C19729s headers) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            List listM63269q = headers.m63269q("Set-Cookie");
            int size = listM63269q.size();
            ArrayList arrayList = null;
            for (int i11 = 0; i11 < size; i11++) {
                C19721l c19721lM63207c = m63207c(url, (String) listM63269q.get(i11));
                if (c19721lM63207c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c19721lM63207c);
                }
            }
            if (arrayList == null) {
                return CollectionsKt.emptyList();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        }

        /* renamed from: f */
        public final String m63210f(String str) {
            if (StringsKt.endsWith$default(str, ".", false, 2, (Object) null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strM52728e = AbstractC15097a.m52728e(StringsKt.removePrefix(str, (CharSequence) "."));
            if (strM52728e != null) {
                return strM52728e;
            }
            throw new IllegalArgumentException();
        }

        /* renamed from: g */
        public final long m63211g(String str, int i11, int i12) throws NumberFormatException {
            int iM63205a = m63205a(str, i11, i12, false);
            Matcher matcher = C19721l.f58114m.matcher(str);
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int iIndexOf$default = -1;
            int i16 = -1;
            int i17 = -1;
            while (iM63205a < i12) {
                int iM63205a2 = m63205a(str, iM63205a + 1, i12, true);
                matcher.region(iM63205a, iM63205a2);
                if (i14 == -1 && matcher.usePattern(C19721l.f58114m).matches()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup, "matcher.group(1)");
                    i14 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    Intrinsics.checkNotNullExpressionValue(strGroup2, "matcher.group(2)");
                    i16 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    Intrinsics.checkNotNullExpressionValue(strGroup3, "matcher.group(3)");
                    i17 = Integer.parseInt(strGroup3);
                } else if (i15 == -1 && matcher.usePattern(C19721l.f58113l).matches()) {
                    String strGroup4 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup4, "matcher.group(1)");
                    i15 = Integer.parseInt(strGroup4);
                } else if (iIndexOf$default == -1 && matcher.usePattern(C19721l.f58112k).matches()) {
                    String strGroup5 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(locale, "Locale.US");
                    if (strGroup5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase = strGroup5.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String strPattern = C19721l.f58112k.pattern();
                    Intrinsics.checkNotNullExpressionValue(strPattern, "MONTH_PATTERN.pattern()");
                    iIndexOf$default = StringsKt.indexOf$default((CharSequence) strPattern, lowerCase, 0, false, 6, (Object) null) / 4;
                } else if (i13 == -1 && matcher.usePattern(C19721l.f58111j).matches()) {
                    String strGroup6 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup6, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup6);
                }
                iM63205a = m63205a(str, iM63205a2 + 1, i12, false);
            }
            if (70 <= i13 && 99 >= i13) {
                i13 += SecExceptionCode.SEC_ERROR_AVMP;
            }
            if (i13 >= 0 && 69 >= i13) {
                i13 += 2000;
            }
            if (!(i13 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(iIndexOf$default != -1)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(1 <= i15 && 31 >= i15)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(i14 >= 0 && 23 >= i14)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(i16 >= 0 && 59 >= i16)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!(i17 >= 0 && 59 >= i17)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC15098b.f44680f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i13);
            gregorianCalendar.set(2, iIndexOf$default - 1);
            gregorianCalendar.set(5, i15);
            gregorianCalendar.set(11, i14);
            gregorianCalendar.set(12, i16);
            gregorianCalendar.set(13, i17);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        /* renamed from: h */
        public final long m63212h(String str) throws NumberFormatException {
            try {
                long j11 = Long.parseLong(str);
                if (j11 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j11;
            } catch (NumberFormatException e11) {
                if (!new Regex("-?\\d+").matches(str)) {
                    throw e11;
                }
                if (StringsKt.startsWith$default(str, "-", false, 2, (Object) null)) {
                    return Long.MIN_VALUE;
                }
                return LongCompanionObject.MAX_VALUE;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19721l(String str, String str2, long j11, String str3, String str4, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f58116a = str;
        this.f58117b = str2;
        this.f58118c = j11;
        this.f58119d = str3;
        this.f58120e = str4;
        this.f58121f = z11;
        this.f58122g = z12;
        this.f58123h = z13;
        this.f58124i = z14;
    }

    /* renamed from: e */
    public final long m63193e() {
        return this.f58118c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19721l)) {
            return false;
        }
        C19721l c19721l = (C19721l) obj;
        return Intrinsics.areEqual(c19721l.f58116a, this.f58116a) && Intrinsics.areEqual(c19721l.f58117b, this.f58117b) && c19721l.f58118c == this.f58118c && Intrinsics.areEqual(c19721l.f58119d, this.f58119d) && Intrinsics.areEqual(c19721l.f58120e, this.f58120e) && c19721l.f58121f == this.f58121f && c19721l.f58122g == this.f58122g && c19721l.f58123h == this.f58123h && c19721l.f58124i == this.f58124i;
    }

    /* renamed from: f */
    public final String m63194f() {
        return this.f58116a;
    }

    /* renamed from: g */
    public final String m63195g() {
        return this.f58120e;
    }

    /* renamed from: h */
    public final String m63196h(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f58116a);
        sb2.append('=');
        sb2.append(this.f58117b);
        if (this.f58123h) {
            if (this.f58118c == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(AbstractC17732c.m57706b(new Date(this.f58118c)));
            }
        }
        if (!this.f58124i) {
            sb2.append("; domain=");
            if (z11) {
                sb2.append(".");
            }
            sb2.append(this.f58119d);
        }
        sb2.append("; path=");
        sb2.append(this.f58120e);
        if (this.f58121f) {
            sb2.append("; secure");
        }
        if (this.f58122g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString()");
        return string;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f58116a.hashCode()) * 31) + this.f58117b.hashCode()) * 31) + AbstractC0051k.m126a(this.f58118c)) * 31) + this.f58119d.hashCode()) * 31) + this.f58120e.hashCode()) * 31) + AbstractC2394o.m11299a(this.f58121f)) * 31) + AbstractC2394o.m11299a(this.f58122g)) * 31) + AbstractC2394o.m11299a(this.f58123h)) * 31) + AbstractC2394o.m11299a(this.f58124i);
    }

    /* renamed from: i */
    public final String m63197i() {
        return this.f58117b;
    }

    public String toString() {
        return m63196h(false);
    }

    public /* synthetic */ C19721l(String str, String str2, long j11, String str3, String str4, boolean z11, boolean z12, boolean z13, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j11, str3, str4, z11, z12, z13, z14);
    }
}
